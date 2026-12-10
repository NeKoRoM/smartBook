package androidx.compose.p005ui.graphics.drawscope;

import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.FilterQuality;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathEffect;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
@DrawScopeMarker
@Metadata(m150670d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 a2\u00020\u0001:\u0001bJj\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0003\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014Jj\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0003\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JX\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJX\u0010 \u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b \u0010!JN\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b$\u0010%Jv\u0010.\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010*\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020(2\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010-\u001a\u00020,H\u0016ø\u0001\u0000¢\u0006\u0004\b.\u0010/Jb\u00102\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u00101\u001a\u0002002\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b2\u00103Jb\u00104\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0003\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b4\u00105JX\u00108\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u00106\u001a\u00020\u00072\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b8\u00109Jp\u0010>\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b>\u0010?JL\u0010B\u001a\u00020\u00122\u0006\u0010A\u001a\u00020@2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\bB\u0010CJL\u0010D\u001a\u00020\u00122\u0006\u0010A\u001a\u00020@2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\bD\u0010EJp\u0010J\u001a\u00020\u00122\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040F2\u0006\u0010I\u001a\u00020H2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0003\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ9\u0010P\u001a\u00020\u0012*\u00020L2\b\b\u0002\u0010\u001b\u001a\u00020(2\u0017\u0010O\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00120M¢\u0006\u0002\bNH\u0016ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u001e\u0010U\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010R\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u001a\u00107\u001a\u00020\u00048VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u001a\u0010\u001b\u001a\u00020\u001a8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\\\u0010[R\u0014\u0010`\u001a\u00020]8&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006cÀ\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Brush;", "brush", "Landroidx/compose/ui/geometry/Offset;", "start", TtmlNode.END, "", "strokeWidth", "Landroidx/compose/ui/graphics/StrokeCap;", "cap", "Landroidx/compose/ui/graphics/PathEffect;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "", "G1", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/Color;", "color", "n0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "topLeft", "Landroidx/compose/ui/geometry/Size;", "size", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", TtmlNode.TAG_STYLE, "m0", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "q1", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "k0", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/unit/IntOffset;", "srcOffset", "Landroidx/compose/ui/unit/IntSize;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/FilterQuality;", "filterQuality", "K1", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "Landroidx/compose/ui/geometry/CornerRadius;", "cornerRadius", "z1", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "d1", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "radius", TtmlNode.CENTER, "r0", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "startAngle", "sweepAngle", "", "useCenter", "v0", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/Path;", "path", "o0", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "b0", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "", "points", "Landroidx/compose/ui/graphics/PointMode;", "pointMode", "F1", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "A0", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;JLkotlin/jvm/functions/Function1;)V", "offset", "offsetSize-PENXr5M", "(JJ)J", "offsetSize", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "C0", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "drawContext", "E0", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "b8", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface DrawScope extends Density {

    /* JADX INFO: renamed from: b8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f26869a;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.drawscope.DrawScope$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
        static {
            Companion companion = DrawScope.INSTANCE;
        }

        /* JADX INFO: renamed from: a */
        public static long m18459a(DrawScope drawScope) {
            return SizeKt.m17545b(drawScope.mo18410C0().mo18439b());
        }

        /* JADX INFO: renamed from: b */
        public static long m18460b(DrawScope drawScope) {
            return drawScope.mo18410C0().mo18439b();
        }

        /* JADX INFO: renamed from: c */
        public static void m18461c(final DrawScope drawScope, GraphicsLayer graphicsLayer, long j3, final Function1 function1) {
            graphicsLayer.m18555B(drawScope, drawScope.getLayoutDirection(), j3, new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.drawscope.DrawScope$record$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m18479b(DrawScope drawScope2) {
                    DrawScope drawScope3 = drawScope;
                    Density density = drawScope2.mo18410C0().getDensity();
                    LayoutDirection layoutDirection = drawScope2.mo18410C0().getLayoutDirection();
                    Canvas canvasMo18442e = drawScope2.mo18410C0().mo18442e();
                    long jMo18439b = drawScope2.mo18410C0().mo18439b();
                    GraphicsLayer graphicsLayerMo18444g = drawScope2.mo18410C0().mo18444g();
                    Function1 function2 = function1;
                    Density density2 = drawScope3.mo18410C0().getDensity();
                    LayoutDirection layoutDirection2 = drawScope3.mo18410C0().getLayoutDirection();
                    Canvas canvasMo18442e2 = drawScope3.mo18410C0().mo18442e();
                    long jMo18439b2 = drawScope3.mo18410C0().mo18439b();
                    GraphicsLayer graphicsLayerMo18444g2 = drawScope3.mo18410C0().mo18444g();
                    DrawContext drawContextMo18410C0 = drawScope3.mo18410C0();
                    drawContextMo18410C0.mo18440c(density);
                    drawContextMo18410C0.mo18438a(layoutDirection);
                    drawContextMo18410C0.mo18446i(canvasMo18442e);
                    drawContextMo18410C0.mo18443f(jMo18439b);
                    drawContextMo18410C0.mo18445h(graphicsLayerMo18444g);
                    canvasMo18442e.mo17556e();
                    try {
                        function2.invoke(drawScope3);
                    } finally {
                        canvasMo18442e.mo17567p();
                        DrawContext drawContextMo18410C1 = drawScope3.mo18410C0();
                        drawContextMo18410C1.mo18440c(density2);
                        drawContextMo18410C1.mo18438a(layoutDirection2);
                        drawContextMo18410C1.mo18446i(canvasMo18442e2);
                        drawContextMo18410C1.mo18443f(jMo18439b2);
                        drawContextMo18410C1.mo18445h(graphicsLayerMo18444g2);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m18479b((DrawScope) obj);
                    return Unit.f175455a;
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public static long m18462d(DrawScope drawScope, long j3, long j4) {
            return SizeKt.m17544a(Size.m17537i(j3) - Offset.m17462m(j4), Size.m17535g(j3) - Offset.m17463n(j4));
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m18463e(DrawScope drawScope, long j3, float f3, float f4, boolean z2, long j4, long j5, float f5, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
            }
            long jM17474c = (i4 & 16) != 0 ? Offset.INSTANCE.m17474c() : j4;
            drawScope.mo18424v0(j3, f3, f4, z2, jM17474c, (i4 & 32) != 0 ? m18462d(drawScope, drawScope.mo18415b(), jM17474c) : j5, (i4 & 64) != 0 ? 1.0f : f5, (i4 & 128) != 0 ? Fill.f26874a : drawStyle, (i4 & 256) != 0 ? null : colorFilter, (i4 & 512) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m18464f(DrawScope drawScope, long j3, float f3, long j4, float f4, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
            }
            drawScope.mo18423r0(j3, (i4 & 2) != 0 ? Size.m17536h(drawScope.mo18415b()) / 2.0f : f3, (i4 & 4) != 0 ? drawScope.mo18411E0() : j4, (i4 & 8) != 0 ? 1.0f : f4, (i4 & 16) != 0 ? Fill.f26874a : drawStyle, (i4 & 32) != 0 ? null : colorFilter, (i4 & 64) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m18465g(DrawScope drawScope, ImageBitmap imageBitmap, long j3, long j4, long j5, long j6, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
            }
            long jM23609a = (i5 & 2) != 0 ? IntOffset.INSTANCE.m23609a() : j3;
            long jM23642a = (i5 & 4) != 0 ? IntSizeKt.m23642a(imageBitmap.getWidth(), imageBitmap.getHeight()) : j4;
            drawScope.mo18414K1(imageBitmap, jM23609a, jM23642a, (i5 & 8) != 0 ? IntOffset.INSTANCE.m23609a() : j5, (i5 & 16) != 0 ? jM23642a : j6, (i5 & 32) != 0 ? 1.0f : f3, (i5 & 64) != 0 ? Fill.f26874a : drawStyle, (i5 & 128) != 0 ? null : colorFilter, (i5 & 256) != 0 ? DrawScope.INSTANCE.m18477a() : i3, (i5 & 512) != 0 ? DrawScope.INSTANCE.m18478b() : i4);
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m18466h(DrawScope drawScope, ImageBitmap imageBitmap, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
            }
            drawScope.mo18418k0(imageBitmap, (i4 & 2) != 0 ? Offset.INSTANCE.m17474c() : j3, (i4 & 4) != 0 ? 1.0f : f3, (i4 & 8) != 0 ? Fill.f26874a : drawStyle, (i4 & 16) != 0 ? null : colorFilter, (i4 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: i */
        public static /* synthetic */ void m18467i(DrawScope drawScope, Brush brush, long j3, long j4, float f3, int i3, PathEffect pathEffect, float f4, ColorFilter colorFilter, int i4, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
            }
            drawScope.mo18413G1(brush, j3, j4, (i5 & 8) != 0 ? 0.0f : f3, (i5 & 16) != 0 ? Stroke.INSTANCE.m18486a() : i3, (i5 & 32) != 0 ? null : pathEffect, (i5 & 64) != 0 ? 1.0f : f4, (i5 & 128) != 0 ? null : colorFilter, (i5 & 256) != 0 ? DrawScope.INSTANCE.m18477a() : i4);
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ void m18468j(DrawScope drawScope, long j3, long j4, long j5, float f3, int i3, PathEffect pathEffect, float f4, ColorFilter colorFilter, int i4, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
            }
            drawScope.mo18420n0(j3, j4, j5, (i5 & 8) != 0 ? 0.0f : f3, (i5 & 16) != 0 ? Stroke.INSTANCE.m18486a() : i3, (i5 & 32) != 0 ? null : pathEffect, (i5 & 64) != 0 ? 1.0f : f4, (i5 & 128) != 0 ? null : colorFilter, (i5 & 256) != 0 ? DrawScope.INSTANCE.m18477a() : i4);
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m18469k(DrawScope drawScope, Path path, Brush brush, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
            }
            float f4 = (i4 & 4) != 0 ? 1.0f : f3;
            if ((i4 & 8) != 0) {
                drawStyle = Fill.f26874a;
            }
            DrawStyle drawStyle2 = drawStyle;
            if ((i4 & 16) != 0) {
                colorFilter = null;
            }
            ColorFilter colorFilter2 = colorFilter;
            if ((i4 & 32) != 0) {
                i3 = DrawScope.INSTANCE.m18477a();
            }
            drawScope.mo18416b0(path, brush, f4, drawStyle2, colorFilter2, i3);
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ void m18470l(DrawScope drawScope, Path path, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
            }
            drawScope.mo18421o0(path, j3, (i4 & 4) != 0 ? 1.0f : f3, (i4 & 8) != 0 ? Fill.f26874a : drawStyle, (i4 & 16) != 0 ? null : colorFilter, (i4 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: m */
        public static /* synthetic */ void m18471m(DrawScope drawScope, List list, int i3, long j3, float f3, int i4, PathEffect pathEffect, float f4, ColorFilter colorFilter, int i5, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8");
            }
            drawScope.mo18412F1(list, i3, j3, (i6 & 8) != 0 ? 0.0f : f3, (i6 & 16) != 0 ? StrokeCap.INSTANCE.m18176a() : i4, (i6 & 32) != 0 ? null : pathEffect, (i6 & 64) != 0 ? 1.0f : f4, (i6 & 128) != 0 ? null : colorFilter, (i6 & 256) != 0 ? DrawScope.INSTANCE.m18477a() : i5);
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m18472n(DrawScope drawScope, Brush brush, long j3, long j4, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
            }
            long jM17474c = (i4 & 2) != 0 ? Offset.INSTANCE.m17474c() : j3;
            drawScope.mo18419m0(brush, jM17474c, (i4 & 4) != 0 ? m18462d(drawScope, drawScope.mo18415b(), jM17474c) : j4, (i4 & 8) != 0 ? 1.0f : f3, (i4 & 16) != 0 ? Fill.f26874a : drawStyle, (i4 & 32) != 0 ? null : colorFilter, (i4 & 64) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: o */
        public static /* synthetic */ void m18473o(DrawScope drawScope, long j3, long j4, long j5, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
            }
            long jM17474c = (i4 & 2) != 0 ? Offset.INSTANCE.m17474c() : j4;
            drawScope.mo18422q1(j3, jM17474c, (i4 & 4) != 0 ? m18462d(drawScope, drawScope.mo18415b(), jM17474c) : j5, (i4 & 8) != 0 ? 1.0f : f3, (i4 & 16) != 0 ? Fill.f26874a : drawStyle, (i4 & 32) != 0 ? null : colorFilter, (i4 & 64) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: p */
        public static /* synthetic */ void m18474p(DrawScope drawScope, Brush brush, long j3, long j4, long j5, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
            }
            long jM17474c = (i4 & 2) != 0 ? Offset.INSTANCE.m17474c() : j3;
            drawScope.mo18425z1(brush, jM17474c, (i4 & 4) != 0 ? m18462d(drawScope, drawScope.mo18415b(), jM17474c) : j4, (i4 & 8) != 0 ? CornerRadius.INSTANCE.m17433a() : j5, (i4 & 16) != 0 ? 1.0f : f3, (i4 & 32) != 0 ? Fill.f26874a : drawStyle, (i4 & 64) != 0 ? null : colorFilter, (i4 & 128) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m18475q(DrawScope drawScope, long j3, long j4, long j5, long j6, DrawStyle drawStyle, float f3, ColorFilter colorFilter, int i3, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
            }
            long jM17474c = (i4 & 2) != 0 ? Offset.INSTANCE.m17474c() : j4;
            drawScope.mo18417d1(j3, jM17474c, (i4 & 4) != 0 ? m18462d(drawScope, drawScope.mo18415b(), jM17474c) : j5, (i4 & 8) != 0 ? CornerRadius.INSTANCE.m17433a() : j6, (i4 & 16) != 0 ? Fill.f26874a : drawStyle, (i4 & 32) != 0 ? 1.0f : f3, (i4 & 64) != 0 ? null : colorFilter, (i4 & 128) != 0 ? DrawScope.INSTANCE.m18477a() : i3);
        }

        /* JADX INFO: renamed from: r */
        public static /* synthetic */ void m18476r(DrawScope drawScope, GraphicsLayer graphicsLayer, long j3, Function1 function1, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
            }
            if ((i3 & 1) != 0) {
                j3 = IntSizeKt.m23645d(drawScope.mo18415b());
            }
            drawScope.mo18408A0(graphicsLayer, j3, function1);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/BlendMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "a", "()I", "DefaultBlendMode", "Landroidx/compose/ui/graphics/FilterQuality;", "c", "DefaultFilterQuality", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f26869a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final int DefaultBlendMode = BlendMode.INSTANCE.m17755B();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final int DefaultFilterQuality = FilterQuality.INSTANCE.m17894a();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final int m18477a() {
            return DefaultBlendMode;
        }

        /* JADX INFO: renamed from: b */
        public final int m18478b() {
            return DefaultFilterQuality;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: A0 */
    void mo18408A0(GraphicsLayer graphicsLayer, long j3, Function1 function1);

    /* JADX INFO: renamed from: C0 */
    DrawContext mo18410C0();

    /* JADX INFO: renamed from: E0 */
    long mo18411E0();

    /* JADX INFO: renamed from: F1 */
    void mo18412F1(List points, int pointMode, long color, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: G1 */
    void mo18413G1(Brush brush, long start, long end, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: K1 */
    void mo18414K1(ImageBitmap image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode, int filterQuality);

    /* JADX INFO: renamed from: b */
    long mo18415b();

    /* JADX INFO: renamed from: b0 */
    void mo18416b0(Path path, Brush brush, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: d1 */
    void mo18417d1(long color, long topLeft, long size, long cornerRadius, DrawStyle style, float alpha, ColorFilter colorFilter, int blendMode);

    LayoutDirection getLayoutDirection();

    /* JADX INFO: renamed from: k0 */
    void mo18418k0(ImageBitmap image, long topLeft, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: m0 */
    void mo18419m0(Brush brush, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: n0 */
    void mo18420n0(long color, long start, long end, float strokeWidth, int cap, PathEffect pathEffect, float alpha, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: o0 */
    void mo18421o0(Path path, long color, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: q1 */
    void mo18422q1(long color, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: r0 */
    void mo18423r0(long color, float radius, long center, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: v0 */
    void mo18424v0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);

    /* JADX INFO: renamed from: z1 */
    void mo18425z1(Brush brush, long topLeft, long size, long cornerRadius, float alpha, DrawStyle style, ColorFilter colorFilter, int blendMode);
}
