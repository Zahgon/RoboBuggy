/* ===========================================================
 * JFreeChart : a free chart library for the Java(tm) platform
 * ===========================================================
 *
 * (C) Copyright 2000-2014, by Object Refinery Limited and Contributors.
 *
 * Project Info:  http://www.jfree.org/jfreechart/index.html
 *
 * This library is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation; either version 2.1 of the License, or
 * (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public
 * License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301,
 * USA.
 *
 * [Oracle and Java are registered trademarks of Oracle and/or its affiliates. 
 * Other names may be trademarks of their respective owners.]
 *
 * -----------------
 * FXGraphics2D.java
 * -----------------
 * (C) Copyright 2014, by Object Refinery Limited and Contributors.
 *
 * Original Author:  David Gilbert (for Object Refinery Limited);
 * Contributor(s):   -;

 * Changes:
 * --------
 * 20-Jun-2014 : Version 1 (DG);
 */
package org.jfree.chart.fx;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.LinearGradientPaint;
import java.awt.MultipleGradientPaint;
import java.awt.Paint;
import java.awt.RadialGradientPaint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Path2D;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ColorModel;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.WritableRaster;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

/**
 * A {@link Graphics2D} implementation that writes to a JavaFX {@link Canvas}.
 * This class is copied directly from the FXGraphics2D project, we keep a local
 * copy to avoid having a dependency to manage.
 *
 * @since 1.0.18
 */
public class FXGraphics2D extends Graphics2D {

    private final GraphicsContext gc;

    private int saveCount = 0;

    private boolean clippingDisabled = false;

    /**
     * Rendering hints (all ignored).
     */
    private final RenderingHints hints;

    private Shape clip;

    private Paint paint = Color.BLACK;

    private Color awtColor = Color.BLACK;

    private Composite composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f);

    private Stroke stroke = new BasicStroke(1.0f);

    /**
     * The width of the stroke to use when the user supplies a
     * BasicStroke with a width of 0.0 (in this case the Java specification
     * says "If width is set to 0.0f, the stroke is rendered as the thinnest
     * possible line for the target device and the antialias hint setting.")
     */
    private double zeroStrokeWidth;

    private Font font = new Font("SansSerif", Font.PLAIN, 12);

    private AffineTransform transform = new AffineTransform();

    /**
     * The background color, presently ignored.
     */
    private Color background = Color.BLACK;

    /**
     * A hidden image used for font metrics.
     */
    private final BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);

    /**
     * An instance that is lazily instantiated in drawLine and then
     * subsequently reused to avoid creating a lot of garbage.
     */
    private Line2D line;

    /**
     * An instance that is lazily instantiated in fillRect and then
     * subsequently reused to avoid creating a lot of garbage.
     */
    Rectangle2D rect;

    /**
     * An instance that is lazily instantiated in draw/fillRoundRect and then
     * subsequently reused to avoid creating a lot of garbage.
     */
    private RoundRectangle2D roundRect;

    /**
     * An instance that is lazily instantiated in draw/fillOval and then
     * subsequently reused to avoid creating a lot of garbage.
     */
    private Ellipse2D oval;

    /**
     * An instance that is lazily instantiated in draw/fillArc and then
     * subsequently reused to avoid creating a lot of garbage.
     */
    private Arc2D arc;

    /**
     * A hidden image used for font metrics.
     */
    private final BufferedImage fmImage = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);

    /**
     * Throws an {@code IllegalArgumentException} if {@code arg} is
     * {@code null}.
     *
     * @param arg  the argument to check.
     * @param name  the name of the
     */
    private static void nullNotPermitted(Object arg, String name) {
        if (arg == null) {
            throw new IllegalArgumentException("Null '" + name + "' argument.");
        }
    }

    /**
     * Creates a new instance that will render to the specified JavaFX
     * {@code GraphicsContext}.
     *
     * @param gc  the graphics context ({@code null} not permitted).
     */
    public FXGraphics2D(GraphicsContext gc) {
        nullNotPermitted(gc, "gc");
        this.gc = gc;
        this.zeroStrokeWidth = 0.5;
        this.hints = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_DEFAULT);
    }

    /**
     * Returns the width to use for the stroke when the AWT stroke
     * specified has a zero width (the default value is {@code 0.5}).
     * <p>In the Java specification for {@code BasicStroke} it states "If width
     * is set to 0.0f, the stroke is rendered as the thinnest possible
     * line for the target device and the antialias hint setting."  We don't
     * have a means to implement that accurately since we must specify a fixed
     * width to the JavaFX canvas - this attribute is the width that is
     * used.</p>
     *
     * @return The width.
     */
    public double getZeroStrokeWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the width to use for the stroke when the current AWT stroke
     * has a width of {@code 0.0}.
     *
     * @param width  the new width (must be 0 or greater).
     */
    public void setZeroStrokeWidth(double width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the flag that controls whether or not clipping is actually
     * applied to the JavaFX canvas.  The default value is currently
     * {@code false} (the clipping is ENABLED) but since it does not always
     * work correctly you have the option to disable it.  See <a href="https://javafx-jira.kenai.com/browse/RT-36891">
     * https://javafx-jira.kenai.com/browse/RT-36891</a> for details (requires
     * an account).
     *
     * @return A boolean.
     *
     * @see #setClippingDisabled(boolean)
     */
    public boolean isClippingDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the flag that controls whether or not clipping is disabled.
     *
     * @param disabled  the new flag value.
     *
     * @see #isClippingDisabled()
     */
    public void setClippingDisabled(boolean disabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method is not implemented yet.
     * @return {@code null}.
     */
    @Override
    public GraphicsConfiguration getDeviceConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new graphics object that is a copy of this graphics object.
     *
     * @return A new graphics object.
     */
    @Override
    public Graphics create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the paint used to draw or fill shapes (or text).  The default
     * value is {@link Color#BLACK}.
     *
     * @return The paint (never {@code null}).
     *
     * @see #setPaint(java.awt.Paint)
     */
    @Override
    public Paint getPaint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the paint used to draw or fill shapes (or text).  If
     * {@code paint} is an instance of {@code Color}, this method will
     * also update the current color attribute (see {@link #getColor()}). If
     * you pass {@code null} to this method, it does nothing (in
     * accordance with the JDK specification).
     * <br><br>
     * Note that this implementation will map {@link Color},
     * {@link GradientPaint}, {@link LinearGradientPaint} and
     * {@link RadialGradientPaint}, other paint implementations are not
     * handled.
     *
     * @param paint  the paint ({@code null} is permitted but ignored).
     *
     * @see #getPaint()
     */
    @Override
    public void setPaint(Paint paint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the foreground color.  This method exists for backwards
     * compatibility in AWT, you should use the {@link #getPaint()} method.
     *
     * @return The foreground color (never <code>null</code>).
     *
     * @see #getPaint()
     */
    @Override
    public Color getColor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the foreground color.  This method exists for backwards
     * compatibility in AWT, you should use the
     * {@link #setPaint(java.awt.Paint)} method.
     *
     * @param c  the color (<code>null</code> permitted but ignored).
     *
     * @see #setPaint(java.awt.Paint)
     */
    @Override
    public void setColor(Color c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a JavaFX color that is equivalent to the specified AWT color.
     *
     * @param c  the color (<code>null</code> not permitted).
     *
     * @return A JavaFX color.
     */
    private javafx.scene.paint.Color awtColorToJavaFX(Color c) {
        return javafx.scene.paint.Color.rgb(c.getRed(), c.getGreen(), c.getBlue(), c.getAlpha() / 255.0);
    }

    /**
     * Returns the background color (the default value is {@link Color#BLACK}).
     * This attribute is used by the {@link #clearRect(int, int, int, int)}
     * method.
     *
     * @return The background color (possibly {@code null}).
     *
     * @see #setBackground(java.awt.Color)
     */
    @Override
    public Color getBackground() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the background color.  This attribute is used by the
     * {@link #clearRect(int, int, int, int)} method.  The reference
     * implementation allows {@code null} for the background color so
     * we allow that too (but for that case, the {@link #clearRect(int, int, int, int)}
     * method will do nothing).
     *
     * @param color  the color ({@code null} permitted).
     *
     * @see #getBackground()
     */
    @Override
    public void setBackground(Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the current composite.
     *
     * @return The current composite (never {@code null}).
     *
     * @see #setComposite(java.awt.Composite)
     */
    @Override
    public Composite getComposite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the composite (only {@code AlphaComposite} is handled).
     *
     * @param comp  the composite ({@code null} not permitted).
     *
     * @see #getComposite()
     */
    @Override
    public void setComposite(Composite comp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the current stroke (this attribute is used when drawing shapes).
     *
     * @return The current stroke (never {@code null}).
     *
     * @see #setStroke(java.awt.Stroke)
     */
    @Override
    public Stroke getStroke() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the stroke that will be used to draw shapes.
     *
     * @param s  the stroke ({@code null} not permitted).
     *
     * @see #getStroke()
     */
    @Override
    public void setStroke(Stroke s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Maps a line cap code from AWT to the corresponding JavaFX StrokeLineCap
     * enum value.
     *
     * @param c  the line cap code.
     *
     * @return A JavaFX line cap value.
     */
    private StrokeLineCap awtToJavaFXLineCap(int c) {
        if (c == BasicStroke.CAP_BUTT) {
            return StrokeLineCap.BUTT;
        } else if (c == BasicStroke.CAP_ROUND) {
            return StrokeLineCap.ROUND;
        } else if (c == BasicStroke.CAP_SQUARE) {
            return StrokeLineCap.SQUARE;
        } else {
            throw new IllegalArgumentException("Unrecognised cap code: " + c);
        }
    }

    /**
     * Maps a line join code from AWT to the corresponding JavaFX
     * StrokeLineJoin enum value.
     *
     * @param c  the line join code.
     *
     * @return A JavaFX line join value.
     */
    private StrokeLineJoin awtToJavaFXLineJoin(int j) {
        if (j == BasicStroke.JOIN_BEVEL) {
            return StrokeLineJoin.BEVEL;
        } else if (j == BasicStroke.JOIN_MITER) {
            return StrokeLineJoin.MITER;
        } else if (j == BasicStroke.JOIN_ROUND) {
            return StrokeLineJoin.ROUND;
        } else {
            throw new IllegalArgumentException("Unrecognised join code: " + j);
        }
    }

    /**
     * Returns the current value for the specified hint.  Note that all hints
     * are currently ignored in this implementation.
     *
     * @param hintKey  the hint key ({@code null} permitted, but the
     *     result will be {@code null} also in that case).
     *
     * @return The current value for the specified hint
     *     (possibly {@code null}).
     *
     * @see #setRenderingHint(java.awt.RenderingHints.Key, java.lang.Object)
     */
    @Override
    public Object getRenderingHint(RenderingHints.Key hintKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the value for a hint.  Note that all hints are currently
     * ignored in this implementation.
     *
     * @param hintKey  the hint key ({@code null} not permitted).
     * @param hintValue  the hint value.
     *
     * @see #getRenderingHint(java.awt.RenderingHints.Key)
     */
    @Override
    public void setRenderingHint(RenderingHints.Key hintKey, Object hintValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a copy of the rendering hints.  Modifying the returned copy
     * will have no impact on the state of this {@code Graphics2D}
     * instance.
     *
     * @return The rendering hints (never {@code null}).
     *
     * @see #setRenderingHints(java.util.Map)
     */
    @Override
    public RenderingHints getRenderingHints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the rendering hints to the specified collection.
     *
     * @param hints  the new set of hints ({@code null} not permitted).
     *
     * @see #getRenderingHints()
     */
    @Override
    public void setRenderingHints(Map<?, ?> hints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds all the supplied rendering hints.
     *
     * @param hints  the hints ({@code null} not permitted).
     */
    @Override
    public void addRenderingHints(Map<?, ?> hints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws the specified shape with the current {@code paint} and
     * {@code stroke}.  There is direct handling for {@code Line2D},
     * {@code Rectangle2D}, {@code Ellipse2D}, {@code Arc2D} and
     * {@code Path2D}. All other shapes are mapped to a path outline and then
     * drawn.
     *
     * @param s  the shape ({@code null} not permitted).
     *
     * @see #fill(java.awt.Shape)
     */
    @Override
    public void draw(Shape s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Maps a shape to a path in the graphics context.
     *
     * @param s  the shape ({@code null} not permitted).
     */
    private void shapeToPath(Shape s) {
        double[] coords = new double[6];
        this.gc.beginPath();
        PathIterator iterator = s.getPathIterator(null);
        while (!iterator.isDone()) {
            int segType = iterator.currentSegment(coords);
            switch(segType) {
                case PathIterator.SEG_MOVETO:
                    this.gc.moveTo(coords[0], coords[1]);
                    break;
                case PathIterator.SEG_LINETO:
                    this.gc.lineTo(coords[0], coords[1]);
                    break;
                case PathIterator.SEG_QUADTO:
                    this.gc.quadraticCurveTo(coords[0], coords[1], coords[2], coords[3]);
                    break;
                case PathIterator.SEG_CUBICTO:
                    this.gc.bezierCurveTo(coords[0], coords[1], coords[2], coords[3], coords[4], coords[5]);
                    break;
                case PathIterator.SEG_CLOSE:
                    this.gc.closePath();
                    break;
                default:
                    throw new RuntimeException("Unrecognised segment type " + segType);
            }
            iterator.next();
        }
    }

    private ArcType intToArcType(int t) {
        if (t == Arc2D.CHORD) {
            return ArcType.CHORD;
        } else if (t == Arc2D.OPEN) {
            return ArcType.OPEN;
        } else if (t == Arc2D.PIE) {
            return ArcType.ROUND;
        }
        throw new IllegalArgumentException("Unrecognised t: " + t);
    }

    /**
     * Fills the specified shape with the current {@code paint}.  There is
     * direct handling for {@code RoundRectangle2D},
     * {@code Rectangle2D}, {@code Ellipse2D} and {@code Arc2D}.
     * All other shapes are mapped to a path outline and then filled.
     *
     * @param s  the shape ({@code null} not permitted).
     *
     * @see #draw(java.awt.Shape)
     */
    @Override
    public void fill(Shape s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the current font used for drawing text.
     *
     * @return The current font (never {@code null}).
     *
     * @see #setFont(java.awt.Font)
     */
    @Override
    public Font getFont() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the font to be used for drawing text.
     *
     * @param font  the font ({@code null} is permitted but ignored).
     *
     * @see #getFont()
     */
    @Override
    public void setFont(Font font) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the font metrics for the specified font.
     *
     * @param f  the font.
     *
     * @return The font metrics.
     */
    @Override
    public FontMetrics getFontMetrics(Font f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the font render context.  The implementation here returns the
     * {@code FontRenderContext} for an image that is maintained
     * internally (as for {@link #getFontMetrics}).
     *
     * @return The font render context.
     */
    @Override
    public FontRenderContext getFontRenderContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws a string at {@code (x, y)}.  The start of the text at the
     * baseline level will be aligned with the {@code (x, y)} point.
     *
     * @param str  the string ({@code null} not permitted).
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     *
     * @see #drawString(java.lang.String, float, float)
     */
    @Override
    public void drawString(String str, int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws a string at {@code (x, y)}. The start of the text at the
     * baseline level will be aligned with the {@code (x, y)} point.
     *
     * @param str  the string ({@code null} not permitted).
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     */
    @Override
    public void drawString(String str, float x, float y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws a string of attributed characters at {@code (x, y)}.  The
     * call is delegated to
     * {@link #drawString(AttributedCharacterIterator, float, float)}.
     *
     * @param iterator  an iterator for the characters.
     * @param x  the x-coordinate.
     * @param y  the x-coordinate.
     */
    @Override
    public void drawString(AttributedCharacterIterator iterator, int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws a string of attributed characters at {@code (x, y)}.
     *
     * @param iterator  an iterator over the characters ({@code null} not
     *     permitted).
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     */
    @Override
    public void drawString(AttributedCharacterIterator iterator, float x, float y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws the specified glyph vector at the location {@code (x, y)}.
     *
     * @param g  the glyph vector ({@code null} not permitted).
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     */
    @Override
    public void drawGlyphVector(GlyphVector g, float x, float y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies the translation {@code (tx, ty)}.  This call is delegated
     * to {@link #translate(double, double)}.
     *
     * @param tx  the x-translation.
     * @param ty  the y-translation.
     *
     * @see #translate(double, double)
     */
    @Override
    public void translate(int tx, int ty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies the translation {@code (tx, ty)}.
     *
     * @param tx  the x-translation.
     * @param ty  the y-translation.
     */
    @Override
    public void translate(double tx, double ty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a rotation (anti-clockwise) about {@code (0, 0)}.
     *
     * @param theta  the rotation angle (in radians).
     */
    @Override
    public void rotate(double theta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a rotation (anti-clockwise) about {@code (x, y)}.
     *
     * @param theta  the rotation angle (in radians).
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     */
    @Override
    public void rotate(double theta, double x, double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a scale transformation.
     *
     * @param sx  the x-scaling factor.
     * @param sy  the y-scaling factor.
     */
    @Override
    public void scale(double sx, double sy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a shear transformation. This is equivalent to the following
     * call to the {@code transform} method:
     * <br><br>
     * <ul><li>
     * {@code transform(AffineTransform.getShearInstance(shx, shy));}
     * </ul>
     *
     * @param shx  the x-shear factor.
     * @param shy  the y-shear factor.
     */
    @Override
    public void shear(double shx, double shy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies this transform to the existing transform by concatenating it.
     *
     * @param t  the transform ({@code null} not permitted).
     */
    @Override
    public void transform(AffineTransform t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a copy of the current transform.
     *
     * @return A copy of the current transform (never {@code null}).
     *
     * @see #setTransform(java.awt.geom.AffineTransform)
     */
    @Override
    public AffineTransform getTransform() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the transform.
     *
     * @param t  the new transform ({@code null} permitted, resets to the
     *     identity transform).
     *
     * @see #getTransform()
     */
    @Override
    public void setTransform(AffineTransform t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} if the rectangle (in device space) intersects
     * with the shape (the interior, if {@code onStroke} is false,
     * otherwise the stroked outline of the shape).
     *
     * @param rect  a rectangle (in device space).
     * @param s the shape.
     * @param onStroke  test the stroked outline only?
     *
     * @return A boolean.
     */
    @Override
    public boolean hit(Rectangle rect, Shape s, boolean onStroke) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Not implemented - the method does nothing.
     */
    @Override
    public void setPaintMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Not implemented - the method does nothing.
     */
    @Override
    public void setXORMode(Color c1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the bounds of the user clipping region.
     *
     * @return The clip bounds (possibly {@code null}).
     *
     * @see #getClip()
     */
    @Override
    public Rectangle getClipBounds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the user clipping region.  The initial default value is
     * {@code null}.
     *
     * @return The user clipping region (possibly {@code null}).
     *
     * @see #setClip(java.awt.Shape)
     */
    @Override
    public Shape getClip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the user clipping region.
     *
     * @param shape  the new user clipping region ({@code null} permitted).
     *
     * @see #getClip()
     */
    @Override
    public void setClip(Shape shape) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reapplyAttributes() {
        setPaint(this.paint);
        setBackground(this.background);
        setStroke(this.stroke);
        setFont(this.font);
        setTransform(this.transform);
    }

    /**
     * Clips to the intersection of the current clipping region and the
     * specified shape.
     *
     * According to the Oracle API specification, this method will accept a
     * {@code null} argument, but there is an open bug report (since 2004)
     * that suggests this is wrong:
     * <p>
     * <a href="http://bugs.sun.com/bugdatabase/view_bug.do?bug_id=6206189">
     * http://bugs.sun.com/bugdatabase/view_bug.do?bug_id=6206189</a>
     *
     * In this implementation, a {@code null} argument is not permitted.
     *
     * @param s  the clip shape ({@code null} not permitted).
     */
    @Override
    public void clip(Shape s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clips to the intersection of the current clipping region and the
     * specified rectangle.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     */
    @Override
    public void clipRect(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the user clipping region to the specified rectangle.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     *
     * @see #getClip()
     */
    @Override
    public void setClip(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws a line from {@code (x1, y1)} to {@code (x2, y2)} using
     * the current {@code paint} and {@code stroke}.
     *
     * @param x1  the x-coordinate of the start point.
     * @param y1  the y-coordinate of the start point.
     * @param x2  the x-coordinate of the end point.
     * @param y2  the x-coordinate of the end point.
     */
    @Override
    public void drawLine(int x1, int y1, int x2, int y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fills the specified rectangle with the current {@code paint}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the rectangle width.
     * @param height  the rectangle height.
     */
    @Override
    public void fillRect(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clears the specified rectangle by filling it with the current
     * background color.  If the background color is {@code null}, this
     * method will do nothing.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     *
     * @see #getBackground()
     */
    @Override
    public void clearRect(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws a rectangle with rounded corners using the current
     * {@code paint} and {@code stroke}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     * @param arcWidth  the arc-width.
     * @param arcHeight  the arc-height.
     *
     * @see #fillRoundRect(int, int, int, int, int, int)
     */
    @Override
    public void drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fills a rectangle with rounded corners using the current {@code paint}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     * @param arcWidth  the arc-width.
     * @param arcHeight  the arc-height.
     *
     * @see #drawRoundRect(int, int, int, int, int, int)
     */
    @Override
    public void fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an oval framed by the rectangle {@code (x, y, width, height)}
     * using the current {@code paint} and {@code stroke}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     *
     * @see #fillOval(int, int, int, int)
     */
    @Override
    public void drawOval(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fills an oval framed by the rectangle {@code (x, y, width, height)}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     *
     * @see #drawOval(int, int, int, int)
     */
    @Override
    public void fillOval(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an arc contained within the rectangle
     * {@code (x, y, width, height)}, starting at {@code startAngle}
     * and continuing through {@code arcAngle} degrees using
     * the current {@code paint} and {@code stroke}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     * @param startAngle  the start angle in degrees, 0 = 3 o'clock.
     * @param arcAngle  the angle (anticlockwise) in degrees.
     *
     * @see #fillArc(int, int, int, int, int, int)
     */
    @Override
    public void drawArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fills an arc contained within the rectangle
     * {@code (x, y, width, height)}, starting at {@code startAngle}
     * and continuing through {@code arcAngle} degrees, using
     * the current {@code paint}.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     * @param startAngle  the start angle in degrees, 0 = 3 o'clock.
     * @param arcAngle  the angle (anticlockwise) in degrees.
     *
     * @see #drawArc(int, int, int, int, int, int)
     */
    @Override
    public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws the specified multi-segment line using the current
     * {@code paint} and {@code stroke}.
     *
     * @param xPoints  the x-points.
     * @param yPoints  the y-points.
     * @param nPoints  the number of points to use for the polyline.
     */
    @Override
    public void drawPolyline(int[] xPoints, int[] yPoints, int nPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws the specified polygon using the current {@code paint} and
     * {@code stroke}.
     *
     * @param xPoints  the x-points.
     * @param yPoints  the y-points.
     * @param nPoints  the number of points to use for the polygon.
     *
     * @see #fillPolygon(int[], int[], int)
     */
    @Override
    public void drawPolygon(int[] xPoints, int[] yPoints, int nPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fills the specified polygon using the current {@code paint}.
     *
     * @param xPoints  the x-points.
     * @param yPoints  the y-points.
     * @param nPoints  the number of points to use for the polygon.
     *
     * @see #drawPolygon(int[], int[], int)
     */
    @Override
    public void fillPolygon(int[] xPoints, int[] yPoints, int nPoints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a polygon from the specified {@code x} and
     * {@code y} coordinate arrays.
     *
     * @param xPoints  the x-points.
     * @param yPoints  the y-points.
     * @param nPoints  the number of points to use for the polyline.
     * @param close  closed?
     *
     * @return A polygon.
     */
    public GeneralPath createPolygon(int[] xPoints, int[] yPoints, int nPoints, boolean close) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an image at the location {@code (x, y)}.  Note that the
     * {@code observer} is ignored.
     *
     * @param img  the image.
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param observer  ignored.
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, int x, int y, ImageObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an image at the location {@code (x, y)}.  Note that the
     * {@code observer} is ignored.
     *
     * @param img  the image.
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width of the target rectangle for the image.
     * @param height  the height of the target rectangle for the image.
     * @param observer  ignored.
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, int x, int y, int width, int height, ImageObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an image at the location {@code (x, y)}.  Note that the
     * {@code observer} is ignored.
     *
     * @param img  the image ({@code null} not permitted).
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param bgcolor  the background color ({@code null} permitted).
     * @param observer  ignored.
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, int x, int y, Color bgcolor, ImageObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an image to the rectangle {@code (x, y, w, h)} (scaling it if
     * required), first filling the background with the specified color.  Note
     * that the {@code observer} is ignored.
     *
     * @param img  the image.
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param w  the width.
     * @param h  the height.
     * @param bgcolor  the background color ({@code null} permitted).
     * @param observer  ignored.
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, int x, int y, int w, int h, Color bgcolor, ImageObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws part of an image (defined by the source rectangle
     * {@code (sx1, sy1, sx2, sy2)}) into the destination rectangle
     * {@code (dx1, dy1, dx2, dy2)}.  Note that the {@code observer}
     * is ignored.
     *
     * @param img  the image.
     * @param dx1  the x-coordinate for the top left of the destination.
     * @param dy1  the y-coordinate for the top left of the destination.
     * @param dx2  the x-coordinate for the bottom right of the destination.
     * @param dy2  the y-coordinate for the bottom right of the destination.
     * @param sx1 the x-coordinate for the top left of the source.
     * @param sy1 the y-coordinate for the top left of the source.
     * @param sx2 the x-coordinate for the bottom right of the source.
     * @param sy2 the y-coordinate for the bottom right of the source.
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, ImageObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws part of an image (defined by the source rectangle
     * {@code (sx1, sy1, sx2, sy2)}) into the destination rectangle
     * {@code (dx1, dy1, dx2, dy2)}.  The destination rectangle is first
     * cleared by filling it with the specified {@code bgcolor}. Note that
     * the {@code observer} is ignored.
     *
     * @param img  the image.
     * @param dx1  the x-coordinate for the top left of the destination.
     * @param dy1  the y-coordinate for the top left of the destination.
     * @param dx2  the x-coordinate for the bottom right of the destination.
     * @param dy2  the y-coordinate for the bottom right of the destination.
     * @param sx1 the x-coordinate for the top left of the source.
     * @param sy1 the y-coordinate for the top left of the source.
     * @param sx2 the x-coordinate for the bottom right of the source.
     * @param sy2 the y-coordinate for the bottom right of the source.
     * @param bgcolor  the background color ({@code null} permitted).
     * @param observer  ignored.
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, int dx1, int dy1, int dx2, int dy2, int sx1, int sy1, int sx2, int sy2, Color bgcolor, ImageObserver observer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void drawRenderedImage(RenderedImage img, AffineTransform xform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a rendered image to a {@code BufferedImage}.  This utility
     * method has come from a forum post by Jim Moore at:
     * <p>
     * <a href="http://www.jguru.com/faq/view.jsp?EID=114602">
     * http://www.jguru.com/faq/view.jsp?EID=114602</a>
     *
     * @param img  the rendered image.
     *
     * @return A buffered image.
     */
    private static BufferedImage convertRenderedImage(RenderedImage img) {
        if (img instanceof BufferedImage) {
            return (BufferedImage) img;
        }
        ColorModel cm = img.getColorModel();
        int width = img.getWidth();
        int height = img.getHeight();
        WritableRaster raster = cm.createCompatibleWritableRaster(width, height);
        boolean isAlphaPremultiplied = cm.isAlphaPremultiplied();
        Hashtable properties = new Hashtable();
        String[] keys = img.getPropertyNames();
        if (keys != null) {
            for (int i = 0; i < keys.length; i++) {
                properties.put(keys[i], img.getProperty(keys[i]));
            }
        }
        BufferedImage result = new BufferedImage(cm, raster, isAlphaPremultiplied, properties);
        img.copyData(raster);
        return result;
    }

    /**
     * Draws the renderable image.
     *
     * @param img  the renderable image.
     * @param xform  the transform.
     */
    @Override
    public void drawRenderableImage(RenderableImage img, AffineTransform xform) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws an image with the specified transform. Note that the
     * {@code observer} is ignored.
     *
     * @param img  the image.
     * @param xform  the transform.
     * @param obs  the image observer (ignored).
     *
     * @return {@code true} if the image is drawn.
     */
    @Override
    public boolean drawImage(Image img, AffineTransform xform, ImageObserver obs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Draws the image resulting from applying the {@code BufferedImageOp}
     * to the specified image at the location {@code (x, y)}.
     *
     * @param img  the image.
     * @param op  the operation.
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     */
    @Override
    public void drawImage(BufferedImage img, BufferedImageOp op, int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Not yet implemented.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width of the area.
     * @param height  the height of the area.
     * @param dx  the delta x.
     * @param dy  the delta y.
     */
    @Override
    public void copyArea(int x, int y, int width, int height, int dx, int dy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method does nothing.
     */
    @Override
    public void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the attributes of the reusable {@link Rectangle2D} object that is
     * used by the {@link FXGraphics2D#drawRect(int, int, int, int)} and
     * {@link FXGraphics2D#fillRect(int, int, int, int)} methods.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     */
    private void setRect(int x, int y, int width, int height) {
        if (this.rect == null) {
            this.rect = new Rectangle2D.Double(x, y, width, height);
        } else {
            this.rect.setRect(x, y, width, height);
        }
    }

    /**
     * Sets the attributes of the reusable {@link RoundRectangle2D} object that
     * is used by the {@link #drawRoundRect(int, int, int, int, int, int)} and
     * {@link #fillRoundRect(int, int, int, int, int, int)} methods.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     * @param arcWidth  the arc width.
     * @param arcHeight  the arc height.
     */
    private void setRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) {
        if (this.roundRect == null) {
            this.roundRect = new RoundRectangle2D.Double(x, y, width, height, arcWidth, arcHeight);
        } else {
            this.roundRect.setRoundRect(x, y, width, height, arcWidth, arcHeight);
        }
    }

    /**
     * Sets the attributes of the reusable {@link Arc2D} object that is used by
     * {@link #drawArc(int, int, int, int, int, int)} and
     * {@link #fillArc(int, int, int, int, int, int)} methods.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     * @param startAngle  the start angle in degrees, 0 = 3 o'clock.
     * @param arcAngle  the angle (anticlockwise) in degrees.
     */
    private void setArc(int x, int y, int width, int height, int startAngle, int arcAngle) {
        if (this.arc == null) {
            this.arc = new Arc2D.Double(x, y, width, height, startAngle, arcAngle, Arc2D.OPEN);
        } else {
            this.arc.setArc(x, y, width, height, startAngle, arcAngle, Arc2D.OPEN);
        }
    }

    /**
     * Sets the attributes of the reusable {@link Ellipse2D} object that is
     * used by the {@link #drawOval(int, int, int, int)} and
     * {@link #fillOval(int, int, int, int)} methods.
     *
     * @param x  the x-coordinate.
     * @param y  the y-coordinate.
     * @param width  the width.
     * @param height  the height.
     */
    private void setOval(int x, int y, int width, int height) {
        if (this.oval == null) {
            this.oval = new Ellipse2D.Double(x, y, width, height);
        } else {
            this.oval.setFrame(x, y, width, height);
        }
    }
}
