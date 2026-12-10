package androidx.compose.foundation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.CacheDrawScope;
import androidx.compose.p005ui.draw.DrawResult;
import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.CornerRadiusKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.RoundRect;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.PathOperation;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a0\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a.\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a>\u0010\u001d\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001e\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/ui/graphics/Shape;", "shape", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "width", "Landroidx/compose/ui/graphics/Color;", "color", "f", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/Brush;", "brush", "g", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/draw/DrawResult;", "j", "(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/geometry/Offset;", "topLeft", "Landroidx/compose/ui/geometry/Size;", "borderSize", "", "fillArea", "", "strokeWidthPx", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;JJZF)Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/graphics/Path;", "targetPath", "Landroidx/compose/ui/geometry/RoundRect;", "roundedRect", "strokeWidth", "i", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/RoundRect;FZ)Landroidx/compose/ui/graphics/Path;", "widthPx", "h", "(FLandroidx/compose/ui/geometry/RoundRect;)Landroidx/compose/ui/geometry/RoundRect;", "Landroidx/compose/ui/geometry/CornerRadius;", "value", "l", "(JF)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BorderKt {
    /* JADX INFO: renamed from: e */
    public static final Modifier m3907e(Modifier modifier, BorderStroke borderStroke, Shape shape) {
        return m3909g(modifier, borderStroke.getWidth(), borderStroke.getBrush(), shape);
    }

    /* JADX INFO: renamed from: f */
    public static final Modifier m3908f(Modifier modifier, float f3, long j3, Shape shape) {
        return m3909g(modifier, f3, new SolidColor(j3, null), shape);
    }

    /* JADX INFO: renamed from: g */
    public static final Modifier m3909g(Modifier modifier, float f3, Brush brush, Shape shape) {
        return modifier.mo2732j0(new BorderModifierNodeElement(f3, brush, shape, null));
    }

    /* JADX INFO: renamed from: h */
    private static final RoundRect m3910h(float f3, RoundRect roundRect) {
        return new RoundRect(f3, f3, roundRect.m17521j() - f3, roundRect.m17515d() - f3, m3914l(roundRect.getTopLeftCornerRadius(), f3), m3914l(roundRect.getTopRightCornerRadius(), f3), m3914l(roundRect.getBottomRightCornerRadius(), f3), m3914l(roundRect.getBottomLeftCornerRadius(), f3), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Path m3911i(Path path, RoundRect roundRect, float f3, boolean z2) {
        path.reset();
        AbstractC1568q2.m18762d(path, roundRect, null, 2, null);
        if (!z2) {
            Path pathM17686a = AndroidPath_androidKt.m17686a();
            AbstractC1568q2.m18762d(pathM17686a, m3910h(f3, roundRect), null, 2, null);
            path.mo17670o(path, pathM17686a, PathOperation.INSTANCE.m18062a());
        }
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final DrawResult m3912j(CacheDrawScope cacheDrawScope) {
        return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1
            /* JADX INFO: renamed from: b */
            public final void m3915b(ContentDrawScope contentDrawScope) {
                contentDrawScope.mo18457J0();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3915b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final DrawResult m3913k(CacheDrawScope cacheDrawScope, final Brush brush, long j3, long j4, boolean z2, float f3) {
        final long jM17474c = z2 ? Offset.INSTANCE.m17474c() : j3;
        final long jM17120b = z2 ? cacheDrawScope.m17120b() : j4;
        final DrawStyle stroke = z2 ? Fill.f26874a : new Stroke(f3, 0.0f, 0, 0, null, 30, null);
        return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3916b(ContentDrawScope contentDrawScope) {
                contentDrawScope.mo18457J0();
                DrawScope.CC.m18472n(contentDrawScope, brush, jM17474c, jM17120b, 0.0f, stroke, null, 0, 104, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3916b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final long m3914l(long j3, float f3) {
        return CornerRadiusKt.m17434a(Math.max(0.0f, CornerRadius.m17428e(j3) - f3), Math.max(0.0f, CornerRadius.m17429f(j3) - f3));
    }
}
