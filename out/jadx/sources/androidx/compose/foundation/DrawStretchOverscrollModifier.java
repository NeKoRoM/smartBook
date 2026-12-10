package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.platform.InspectorValueInfo;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J#\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J#\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J+\u0010\"\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00122\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020\t*\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0014\u0010.\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Landroidx/compose/foundation/DrawStretchOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/EdgeEffectWrapper;", "edgeEffectWrapper", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;Landroidx/compose/foundation/EdgeEffectWrapper;Lkotlin/jvm/functions/Function1;)V", "", "j", "()Z", "i", "Landroid/widget/EdgeEffect;", TtmlNode.LEFT, "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "canvas", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "top", "f", TtmlNode.RIGHT, "e", "bottom", "c", "", "rotationDegrees", "edgeEffect", "g", "(FLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/EdgeEffectWrapper;", "Landroid/graphics/RenderNode;", "Landroid/graphics/RenderNode;", "_renderNode", "h", "()Landroid/graphics/RenderNode;", "renderNode", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DrawStretchOverscrollModifier extends InspectorValueInfo implements DrawModifier {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AndroidEdgeEffectOverscrollEffect overscrollEffect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EdgeEffectWrapper edgeEffectWrapper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private RenderNode _renderNode;

    public DrawStretchOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, EdgeEffectWrapper edgeEffectWrapper, Function1 function1) {
        super(function1);
        this.overscrollEffect = androidEdgeEffectOverscrollEffect;
        this.edgeEffectWrapper = edgeEffectWrapper;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m4008c(EdgeEffect bottom, Canvas canvas) {
        return m4012g(180.0f, bottom, canvas);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m4009d(EdgeEffect left, Canvas canvas) {
        return m4012g(270.0f, left, canvas);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m4010e(EdgeEffect right, Canvas canvas) {
        return m4012g(90.0f, right, canvas);
    }

    /* JADX INFO: renamed from: f */
    private final boolean m4011f(EdgeEffect top, Canvas canvas) {
        return m4012g(0.0f, top, canvas);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m4012g(float rotationDegrees, EdgeEffect edgeEffect, Canvas canvas) {
        if (rotationDegrees == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(rotationDegrees);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX INFO: renamed from: h */
    private final RenderNode m4013h() {
        RenderNode renderNode = this._renderNode;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeM4410a = AbstractC0611f.m4410a("AndroidEdgeEffectOverscrollEffect");
        this._renderNode = renderNodeM4410a;
        return renderNodeM4410a;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m4014i() {
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        return edgeEffectWrapper.m4041r() || edgeEffectWrapper.m4042s() || edgeEffectWrapper.m4044u() || edgeEffectWrapper.m4045v();
    }

    /* JADX INFO: renamed from: j */
    private final boolean m4015j() {
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        return edgeEffectWrapper.m4047y() || edgeEffectWrapper.m4048z() || edgeEffectWrapper.m4038o() || edgeEffectWrapper.m4039p();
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
        boolean zM4009d;
        this.overscrollEffect.m3814r(contentDrawScope.mo18415b());
        if (Size.m17539k(contentDrawScope.mo18415b())) {
            contentDrawScope.mo18457J0();
            return;
        }
        this.overscrollEffect.getRedrawSignal().getValue();
        float fMo4383D1 = contentDrawScope.mo4383D1(ClipScrollableContainerKt.m3979b());
        Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(contentDrawScope.getDrawContext().mo18442e());
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        boolean zM4015j = m4015j();
        boolean zM4014i = m4014i();
        if (zM4015j && zM4014i) {
            m4013h().setPosition(0, 0, canvasM17580d.getWidth(), canvasM17580d.getHeight());
        } else if (zM4015j) {
            m4013h().setPosition(0, 0, canvasM17580d.getWidth() + (MathKt.m151831d(fMo4383D1) * 2), canvasM17580d.getHeight());
        } else {
            if (!zM4014i) {
                contentDrawScope.mo18457J0();
                return;
            }
            m4013h().setPosition(0, 0, canvasM17580d.getWidth(), canvasM17580d.getHeight() + (MathKt.m151831d(fMo4383D1) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = m4013h().beginRecording();
        if (edgeEffectWrapper.m4042s()) {
            EdgeEffect edgeEffectM4033i = edgeEffectWrapper.m4033i();
            m4010e(edgeEffectM4033i, recordingCanvasBeginRecording);
            edgeEffectM4033i.finish();
        }
        if (edgeEffectWrapper.m4041r()) {
            EdgeEffect edgeEffectM4032h = edgeEffectWrapper.m4032h();
            zM4009d = m4009d(edgeEffectM4032h, recordingCanvasBeginRecording);
            if (edgeEffectWrapper.m4043t()) {
                float fM17463n = Offset.m17463n(this.overscrollEffect.m3811i());
                EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.f5772a;
                edgeEffectCompat.m4019d(edgeEffectWrapper.m4033i(), edgeEffectCompat.m4017b(edgeEffectM4032h), 1 - fM17463n);
            }
        } else {
            zM4009d = false;
        }
        if (edgeEffectWrapper.m4048z()) {
            EdgeEffect edgeEffectM4037m = edgeEffectWrapper.m4037m();
            m4008c(edgeEffectM4037m, recordingCanvasBeginRecording);
            edgeEffectM4037m.finish();
        }
        if (edgeEffectWrapper.m4047y()) {
            EdgeEffect edgeEffectM4036l = edgeEffectWrapper.m4036l();
            zM4009d = m4011f(edgeEffectM4036l, recordingCanvasBeginRecording) || zM4009d;
            if (edgeEffectWrapper.m4028A()) {
                float fM17462m = Offset.m17462m(this.overscrollEffect.m3811i());
                EdgeEffectCompat edgeEffectCompat2 = EdgeEffectCompat.f5772a;
                edgeEffectCompat2.m4019d(edgeEffectWrapper.m4037m(), edgeEffectCompat2.m4017b(edgeEffectM4036l), fM17462m);
            }
        }
        if (edgeEffectWrapper.m4045v()) {
            EdgeEffect edgeEffectM4035k = edgeEffectWrapper.m4035k();
            m4009d(edgeEffectM4035k, recordingCanvasBeginRecording);
            edgeEffectM4035k.finish();
        }
        if (edgeEffectWrapper.m4044u()) {
            EdgeEffect edgeEffectM4034j = edgeEffectWrapper.m4034j();
            zM4009d = m4010e(edgeEffectM4034j, recordingCanvasBeginRecording) || zM4009d;
            if (edgeEffectWrapper.m4046w()) {
                float fM17463n2 = Offset.m17463n(this.overscrollEffect.m3811i());
                EdgeEffectCompat edgeEffectCompat3 = EdgeEffectCompat.f5772a;
                edgeEffectCompat3.m4019d(edgeEffectWrapper.m4035k(), edgeEffectCompat3.m4017b(edgeEffectM4034j), fM17463n2);
            }
        }
        if (edgeEffectWrapper.m4039p()) {
            EdgeEffect edgeEffectM4031g = edgeEffectWrapper.m4031g();
            m4011f(edgeEffectM4031g, recordingCanvasBeginRecording);
            edgeEffectM4031g.finish();
        }
        if (edgeEffectWrapper.m4038o()) {
            EdgeEffect edgeEffectM4030f = edgeEffectWrapper.m4030f();
            boolean z2 = m4008c(edgeEffectM4030f, recordingCanvasBeginRecording) || zM4009d;
            if (edgeEffectWrapper.m4040q()) {
                float fM17462m2 = Offset.m17462m(this.overscrollEffect.m3811i());
                EdgeEffectCompat edgeEffectCompat4 = EdgeEffectCompat.f5772a;
                edgeEffectCompat4.m4019d(edgeEffectWrapper.m4031g(), edgeEffectCompat4.m4017b(edgeEffectM4030f), 1 - fM17462m2);
            }
            zM4009d = z2;
        }
        if (zM4009d) {
            this.overscrollEffect.m3813k();
        }
        float f3 = zM4014i ? 0.0f : fMo4383D1;
        if (zM4015j) {
            fMo4383D1 = 0.0f;
        }
        LayoutDirection layoutDirection = contentDrawScope.getLayoutDirection();
        androidx.compose.p005ui.graphics.Canvas canvasM17578b = AndroidCanvas_androidKt.m17578b(recordingCanvasBeginRecording);
        long jMo18415b = contentDrawScope.mo18415b();
        Density density = contentDrawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = contentDrawScope.getDrawContext().getLayoutDirection();
        androidx.compose.p005ui.graphics.Canvas canvasMo18442e = contentDrawScope.getDrawContext().mo18442e();
        long jMo18439b = contentDrawScope.getDrawContext().mo18439b();
        GraphicsLayer graphicsLayer = contentDrawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = contentDrawScope.getDrawContext();
        drawContext.mo18440c(contentDrawScope);
        drawContext.mo18438a(layoutDirection);
        drawContext.mo18446i(canvasM17578b);
        drawContext.mo18443f(jMo18415b);
        drawContext.mo18445h(null);
        canvasM17578b.mo17556e();
        try {
            contentDrawScope.getDrawContext().getTransform().mo18450b(f3, fMo4383D1);
            try {
                contentDrawScope.mo18457J0();
                float f4 = -f3;
                float f5 = -fMo4383D1;
                contentDrawScope.getDrawContext().getTransform().mo18450b(f4, f5);
                canvasM17578b.mo17567p();
                DrawContext drawContext2 = contentDrawScope.getDrawContext();
                drawContext2.mo18440c(density);
                drawContext2.mo18438a(layoutDirection2);
                drawContext2.mo18446i(canvasMo18442e);
                drawContext2.mo18443f(jMo18439b);
                drawContext2.mo18445h(graphicsLayer);
                m4013h().endRecording();
                int iSave = canvasM17580d.save();
                canvasM17580d.translate(f4, f5);
                canvasM17580d.drawRenderNode(m4013h());
                canvasM17580d.restoreToCount(iSave);
            } catch (Throwable th) {
                contentDrawScope.getDrawContext().getTransform().mo18450b(-f3, -fMo4383D1);
                throw th;
            }
        } catch (Throwable th2) {
            canvasM17578b.mo17567p();
            DrawContext drawContext3 = contentDrawScope.getDrawContext();
            drawContext3.mo18440c(density);
            drawContext3.mo18438a(layoutDirection2);
            drawContext3.mo18446i(canvasMo18442e);
            drawContext3.mo18443f(jMo18439b);
            drawContext3.mo18445h(graphicsLayer);
            throw th2;
        }
    }
}
