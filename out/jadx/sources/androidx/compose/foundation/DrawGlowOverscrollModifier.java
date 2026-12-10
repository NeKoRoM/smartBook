package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.platform.InspectorValueInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B8\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0017\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001c\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J'\u0010\u001e\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J6\u0010$\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00112\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u000b*\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m150671d2 = {"Landroidx/compose/foundation/DrawGlowOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/EdgeEffectWrapper;", "edgeEffectWrapper", "Landroidx/compose/foundation/OverscrollConfiguration;", "overscrollConfig", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;Landroidx/compose/foundation/EdgeEffectWrapper;Landroidx/compose/foundation/OverscrollConfiguration;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroid/widget/EdgeEffect;", TtmlNode.LEFT, "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "f", TtmlNode.RIGHT, "e", "bottom", "c", "", "rotationDegrees", "Landroidx/compose/ui/geometry/Offset;", "offset", "edgeEffect", "g", "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/EdgeEffectWrapper;", "Landroidx/compose/foundation/OverscrollConfiguration;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DrawGlowOverscrollModifier extends InspectorValueInfo implements DrawModifier {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AndroidEdgeEffectOverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EdgeEffectWrapper edgeEffectWrapper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final OverscrollConfiguration overscrollConfig;

    public DrawGlowOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, EdgeEffectWrapper edgeEffectWrapper, OverscrollConfiguration overscrollConfiguration, Function1 function1) {
        super(function1);
        this.overscrollEffect = androidEdgeEffectOverscrollEffect;
        this.edgeEffectWrapper = edgeEffectWrapper;
        this.overscrollConfig = overscrollConfiguration;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m4002c(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        return m4006g(180.0f, OffsetKt.m17475a(-Size.m17537i(drawScope.mo18415b()), (-Size.m17535g(drawScope.mo18415b())) + drawScope.mo4383D1(this.overscrollConfig.getDrawPadding().getBottom())), edgeEffect, canvas);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m4003d(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        return m4006g(270.0f, OffsetKt.m17475a(-Size.m17535g(drawScope.mo18415b()), drawScope.mo4383D1(this.overscrollConfig.getDrawPadding().mo5308b(drawScope.getLayoutDirection()))), edgeEffect, canvas);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m4004e(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        return m4006g(90.0f, OffsetKt.m17475a(0.0f, (-MathKt.m151831d(Size.m17537i(drawScope.mo18415b()))) + drawScope.mo4383D1(this.overscrollConfig.getDrawPadding().mo5309c(drawScope.getLayoutDirection()))), edgeEffect, canvas);
    }

    /* JADX INFO: renamed from: f */
    private final boolean m4005f(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        return m4006g(0.0f, OffsetKt.m17475a(0.0f, drawScope.mo4383D1(this.overscrollConfig.getDrawPadding().getTop())), edgeEffect, canvas);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m4006g(float rotationDegrees, long offset, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        canvas.translate(Offset.m17462m(offset), Offset.m17463n(offset));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
        return AbstractC1436b.m17024b(this, obj, function2);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ boolean mo2731c0(Function1 function1) {
        return AbstractC1436b.m17023a(this, function1);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
        return AbstractC1435a.m16988a(this, modifier);
    }

    @Override // androidx.compose.p005ui.draw.DrawModifier
    /* JADX INFO: renamed from: t */
    public void mo4007t(ContentDrawScope contentDrawScope) {
        this.overscrollEffect.m3814r(contentDrawScope.mo18415b());
        if (Size.m17539k(contentDrawScope.mo18415b())) {
            contentDrawScope.mo18457J0();
            return;
        }
        contentDrawScope.mo18457J0();
        this.overscrollEffect.getRedrawSignal().getValue();
        Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(contentDrawScope.getDrawContext().mo18442e());
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        boolean zM4003d = edgeEffectWrapper.m4041r() ? m4003d(contentDrawScope, edgeEffectWrapper.m4032h(), canvasM17580d) : false;
        if (edgeEffectWrapper.m4047y()) {
            zM4003d = m4005f(contentDrawScope, edgeEffectWrapper.m4036l(), canvasM17580d) || zM4003d;
        }
        if (edgeEffectWrapper.m4044u()) {
            zM4003d = m4004e(contentDrawScope, edgeEffectWrapper.m4034j(), canvasM17580d) || zM4003d;
        }
        if (edgeEffectWrapper.m4038o()) {
            zM4003d = m4002c(contentDrawScope, edgeEffectWrapper.m4030f(), canvasM17580d) || zM4003d;
        }
        if (zM4003d) {
            this.overscrollEffect.m3813k();
        }
    }
}
