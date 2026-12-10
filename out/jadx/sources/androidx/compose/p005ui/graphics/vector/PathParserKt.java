package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.graphics.Path;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\r\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0013\u001a_\u0010\f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"", "Landroidx/compose/ui/graphics/vector/PathNode;", "Landroidx/compose/ui/graphics/Path;", "target", "c", "(Ljava/util/List;Landroidx/compose/ui/graphics/Path;)Landroidx/compose/ui/graphics/Path;", TtmlNode.TAG_P, "", "x0", "y0", "x1", "y1", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "theta", "", "isMoreThanHalf", "isPositiveArc", "", "(Landroidx/compose/ui/graphics/Path;DDDDDDDZZ)V", "cx", "cy", "e1x", "e1y", "start", "sweep", "(Landroidx/compose/ui/graphics/Path;DDDDDDDDD)V", "", "[F", "getEmptyArray", "()[F", "EmptyArray", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PathParserKt {

    /* JADX INFO: renamed from: a */
    private static final float[] f27245a = new float[0];

    /* JADX INFO: renamed from: a */
    private static final void m18948a(Path path, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d5;
        double d13 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d11 * d13) / 3.141592653589793d));
        double dCos = Math.cos(d9);
        double dSin = Math.sin(d9);
        double dCos2 = Math.cos(d10);
        double dSin2 = Math.sin(d10);
        double d14 = -d12;
        double d15 = d14 * dCos;
        double d16 = d6 * dSin;
        double d17 = (d15 * dSin2) - (d16 * dCos2);
        double d18 = d14 * dSin;
        double d19 = d6 * dCos;
        double d20 = (dSin2 * d18) + (dCos2 * d19);
        double d21 = d11 / ((double) iCeil);
        double d22 = d7;
        double d23 = d10;
        double d24 = d20;
        double d25 = d17;
        int i3 = 0;
        double d26 = d8;
        while (i3 < iCeil) {
            double d27 = d23 + d21;
            double dSin3 = Math.sin(d27);
            double dCos3 = Math.cos(d27);
            int i4 = iCeil;
            double d28 = (d3 + ((d12 * dCos) * dCos3)) - (d16 * dSin3);
            double d29 = d4 + (d12 * dSin * dCos3) + (d19 * dSin3);
            double d30 = (d15 * dSin3) - (d16 * dCos3);
            double d31 = (dSin3 * d18) + (dCos3 * d19);
            double d32 = d27 - d23;
            double dTan = Math.tan(d32 / ((double) 2));
            double dSin4 = (Math.sin(d32) * (Math.sqrt(d13 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            path.mo17658c((float) (d22 + (d25 * dSin4)), (float) (d26 + (d24 * dSin4)), (float) (d28 - (dSin4 * d30)), (float) (d29 - (dSin4 * d31)), (float) d28, (float) d29);
            i3++;
            d21 = d21;
            dSin = dSin;
            d22 = d28;
            d18 = d18;
            d23 = d27;
            d24 = d31;
            d13 = d13;
            d25 = d30;
            dCos = dCos;
            iCeil = i4;
            d26 = d29;
            d12 = d5;
        }
    }

    /* JADX INFO: renamed from: b */
    private static final void m18949b(Path path, double d3, double d4, double d5, double d6, double d7, double d8, double d9, boolean z2, boolean z3) {
        double d10;
        double d11;
        double d12 = (d9 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double d13 = ((d3 * dCos) + (d4 * dSin)) / d7;
        double d14 = (((-d3) * dSin) + (d4 * dCos)) / d8;
        double d15 = ((d5 * dCos) + (d6 * dSin)) / d7;
        double d16 = (((-d5) * dSin) + (d6 * dCos)) / d8;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = 2;
        double d20 = (d13 + d15) / d19;
        double d21 = (d14 + d16) / d19;
        double d22 = (d17 * d17) + (d18 * d18);
        if (d22 == 0.0d) {
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d22) / 1.99999d);
            m18949b(path, d3, d4, d5, d6, d7 * dSqrt, d8 * dSqrt, d9, z2, z3);
            return;
        }
        double dSqrt2 = Math.sqrt(d23);
        double d24 = d17 * dSqrt2;
        double d25 = dSqrt2 * d18;
        if (z2 == z3) {
            d10 = d20 - d25;
            d11 = d21 + d24;
        } else {
            d10 = d20 + d25;
            d11 = d21 - d24;
        }
        double dAtan2 = Math.atan2(d14 - d11, d13 - d10);
        double dAtan3 = Math.atan2(d16 - d11, d15 - d10) - dAtan2;
        if (z3 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d26 = d10 * d7;
        double d27 = d11 * d8;
        m18948a(path, (d26 * dCos) - (d27 * dSin), (d26 * dSin) + (d27 * dCos), d7, d8, d3, d4, d12, dAtan2, dAtan3);
    }

    /* JADX INFO: renamed from: c */
    public static final Path m18950c(List list, Path path) {
        float f3;
        float f4;
        float x2;
        float dy1;
        float dy;
        float x3;
        float y2;
        float dy2;
        float f5;
        float f6;
        float y3;
        float x4;
        float y4;
        float f7;
        float f8;
        List list2 = list;
        Path path2 = path;
        int iMo17664i = path.mo17664i();
        path.rewind();
        path2.mo17668m(iMo17664i);
        PathNode pathNode = list.isEmpty() ? PathNode.Close.f27191c : (PathNode) list2.get(0);
        int size = list.size();
        float f9 = 0.0f;
        float x5 = 0.0f;
        float arcStartY = 0.0f;
        float arcStartX = 0.0f;
        float y5 = 0.0f;
        int i3 = 0;
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i3 < size) {
            PathNode pathNode2 = (PathNode) list2.get(i3);
            if (pathNode2 instanceof PathNode.Close) {
                path.close();
                x5 = f10;
                arcStartX = x5;
                arcStartY = f11;
                y5 = arcStartY;
            } else {
                if (pathNode2 instanceof PathNode.RelativeMoveTo) {
                    PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode2;
                    arcStartX += relativeMoveTo.getDx();
                    y5 += relativeMoveTo.getDy();
                    path2.mo17659d(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                    f10 = arcStartX;
                } else {
                    if (pathNode2 instanceof PathNode.MoveTo) {
                        PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode2;
                        float x6 = moveTo.getX();
                        float y6 = moveTo.getY();
                        path2.mo17656a(moveTo.getX(), moveTo.getY());
                        arcStartX = x6;
                        f10 = arcStartX;
                        y5 = y6;
                    } else {
                        if (pathNode2 instanceof PathNode.RelativeLineTo) {
                            PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode2;
                            path2.mo17671p(relativeLineTo.getDx(), relativeLineTo.getDy());
                            arcStartX += relativeLineTo.getDx();
                            dy2 = relativeLineTo.getDy();
                        } else {
                            if (pathNode2 instanceof PathNode.LineTo) {
                                PathNode.LineTo lineTo = (PathNode.LineTo) pathNode2;
                                path2.mo17657b(lineTo.getX(), lineTo.getY());
                                x3 = lineTo.getX();
                                y2 = lineTo.getY();
                            } else if (pathNode2 instanceof PathNode.RelativeHorizontalTo) {
                                PathNode.RelativeHorizontalTo relativeHorizontalTo = (PathNode.RelativeHorizontalTo) pathNode2;
                                path2.mo17671p(relativeHorizontalTo.getDx(), f9);
                                arcStartX += relativeHorizontalTo.getDx();
                            } else if (pathNode2 instanceof PathNode.HorizontalTo) {
                                PathNode.HorizontalTo horizontalTo = (PathNode.HorizontalTo) pathNode2;
                                path2.mo17657b(horizontalTo.getX(), y5);
                                arcStartX = horizontalTo.getX();
                            } else if (pathNode2 instanceof PathNode.RelativeVerticalTo) {
                                PathNode.RelativeVerticalTo relativeVerticalTo = (PathNode.RelativeVerticalTo) pathNode2;
                                path2.mo17671p(f9, relativeVerticalTo.getDy());
                                dy2 = relativeVerticalTo.getDy();
                            } else if (pathNode2 instanceof PathNode.VerticalTo) {
                                PathNode.VerticalTo verticalTo = (PathNode.VerticalTo) pathNode2;
                                path2.mo17657b(arcStartX, verticalTo.getY());
                                y5 = verticalTo.getY();
                            } else {
                                if (pathNode2 instanceof PathNode.RelativeCurveTo) {
                                    PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode2;
                                    path.mo17660e(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                    x2 = relativeCurveTo.getDx2() + arcStartX;
                                    dy1 = relativeCurveTo.getDy2() + y5;
                                    arcStartX += relativeCurveTo.getDx3();
                                    dy = relativeCurveTo.getDy3();
                                } else {
                                    if (pathNode2 instanceof PathNode.CurveTo) {
                                        PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode2;
                                        path.mo17658c(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                        x2 = curveTo.getX2();
                                        y3 = curveTo.getY2();
                                        x4 = curveTo.getX3();
                                        y4 = curveTo.getY3();
                                    } else if (pathNode2 instanceof PathNode.RelativeReflectiveCurveTo) {
                                        if (pathNode.getIsCurve()) {
                                            f8 = y5 - arcStartY;
                                            f7 = arcStartX - x5;
                                        } else {
                                            f7 = 0.0f;
                                            f8 = 0.0f;
                                        }
                                        PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode2;
                                        path.mo17660e(f7, f8, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                        x2 = relativeReflectiveCurveTo.getDx1() + arcStartX;
                                        dy1 = relativeReflectiveCurveTo.getDy1() + y5;
                                        arcStartX += relativeReflectiveCurveTo.getDx2();
                                        dy = relativeReflectiveCurveTo.getDy2();
                                    } else if (pathNode2 instanceof PathNode.ReflectiveCurveTo) {
                                        if (pathNode.getIsCurve()) {
                                            float f12 = 2;
                                            f6 = (f12 * y5) - arcStartY;
                                            f5 = (arcStartX * f12) - x5;
                                        } else {
                                            f5 = arcStartX;
                                            f6 = y5;
                                        }
                                        PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode2;
                                        path.mo17658c(f5, f6, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                        x2 = reflectiveCurveTo.getX1();
                                        y3 = reflectiveCurveTo.getY1();
                                        x4 = reflectiveCurveTo.getX2();
                                        y4 = reflectiveCurveTo.getY2();
                                    } else if (pathNode2 instanceof PathNode.RelativeQuadTo) {
                                        PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode2;
                                        path2.mo17663h(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                        x5 = relativeQuadTo.getDx1() + arcStartX;
                                        arcStartY = relativeQuadTo.getDy1() + y5;
                                        arcStartX += relativeQuadTo.getDx2();
                                        dy2 = relativeQuadTo.getDy2();
                                    } else if (pathNode2 instanceof PathNode.QuadTo) {
                                        PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode2;
                                        path2.mo17669n(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                        x5 = quadTo.getX1();
                                        arcStartY = quadTo.getY1();
                                        x3 = quadTo.getX2();
                                        y2 = quadTo.getY2();
                                    } else if (pathNode2 instanceof PathNode.RelativeReflectiveQuadTo) {
                                        if (pathNode.getIsQuad()) {
                                            f3 = arcStartX - x5;
                                            f4 = y5 - arcStartY;
                                        } else {
                                            f3 = 0.0f;
                                            f4 = 0.0f;
                                        }
                                        PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode2;
                                        path2.mo17663h(f3, f4, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                        x2 = f3 + arcStartX;
                                        dy1 = f4 + y5;
                                        arcStartX += relativeReflectiveQuadTo.getDx();
                                        dy = relativeReflectiveQuadTo.getDy();
                                    } else if (pathNode2 instanceof PathNode.ReflectiveQuadTo) {
                                        if (pathNode.getIsQuad()) {
                                            float f13 = 2;
                                            arcStartX = (arcStartX * f13) - x5;
                                            y5 = (f13 * y5) - arcStartY;
                                        }
                                        PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode2;
                                        path2.mo17669n(arcStartX, y5, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                        float x7 = reflectiveQuadTo.getX();
                                        arcStartY = y5;
                                        pathNode2 = pathNode2;
                                        i3 = i3;
                                        size = size;
                                        y5 = reflectiveQuadTo.getY();
                                        float f14 = arcStartX;
                                        arcStartX = x7;
                                        x5 = f14;
                                    } else if (pathNode2 instanceof PathNode.RelativeArcTo) {
                                        PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode2;
                                        float arcStartDx = relativeArcTo.getArcStartDx() + arcStartX;
                                        float arcStartDy = relativeArcTo.getArcStartDy() + y5;
                                        pathNode2 = pathNode2;
                                        i3 = i3;
                                        size = size;
                                        m18949b(path, arcStartX, y5, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.getIsMoreThanHalf(), relativeArcTo.getIsPositiveArc());
                                        arcStartY = arcStartDy;
                                        y5 = arcStartY;
                                        x5 = arcStartDx;
                                        arcStartX = x5;
                                    } else {
                                        pathNode2 = pathNode2;
                                        i3 = i3;
                                        size = size;
                                        if (pathNode2 instanceof PathNode.ArcTo) {
                                            PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode2;
                                            m18949b(path, arcStartX, y5, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.getIsMoreThanHalf(), arcTo.getIsPositiveArc());
                                            arcStartX = arcTo.getArcStartX();
                                            arcStartY = arcTo.getArcStartY();
                                            y5 = arcStartY;
                                            x5 = arcStartX;
                                        }
                                    }
                                    arcStartX = x4;
                                    y5 = y4;
                                    arcStartY = y3;
                                    x5 = x2;
                                }
                                y5 += dy;
                                arcStartY = dy1;
                                x5 = x2;
                            }
                            y5 = y2;
                            arcStartX = x3;
                        }
                        y5 += dy2;
                    }
                    i3++;
                    path2 = path;
                    pathNode = pathNode2;
                    size = size;
                    f9 = 0.0f;
                    list2 = list;
                }
                f11 = y5;
            }
            i3++;
            path2 = path;
            pathNode = pathNode2;
            size = size;
            f9 = 0.0f;
            list2 = list;
        }
        return path;
    }
}
