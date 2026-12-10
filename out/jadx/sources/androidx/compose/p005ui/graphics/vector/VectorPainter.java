package androidx.compose.p005ui.graphics.vector;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R1\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R+\u0010/\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R(\u0010=\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010@\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00138@@@X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b>\u0010\u0018\"\u0004\b?\u0010\u001aR$\u0010F\u001a\u00020A2\u0006\u00108\u001a\u00020A8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010G\u001a\u00020\u00138VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b#\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006H"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/GroupComponent;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "Landroidx/compose/ui/geometry/Size;", "<set-?>", "g", "Landroidx/compose/runtime/MutableState;", CampaignEx.JSON_KEY_AD_Q, "()J", "v", "(J)V", "size", "h", "o", "()Z", "r", "(Z)V", "autoMirror", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "i", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "getVector$ui_release", "()Landroidx/compose/ui/graphics/vector/VectorComponent;", "vector", "", "j", "Landroidx/compose/runtime/MutableIntState;", TtmlNode.TAG_P, "()I", "t", "(I)V", "invalidateCount", "F", "currentAlpha", "l", "Landroidx/compose/ui/graphics/ColorFilter;", "currentColorFilter", "m", "I", "drawCount", "value", "getIntrinsicColorFilter$ui_release", "()Landroidx/compose/ui/graphics/ColorFilter;", "s", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "intrinsicColorFilter", "getViewportSize-NH-jbRc$ui_release", "w", "viewportSize", "", "getName$ui_release", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "name", "intrinsicSize", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorPainter extends Painter {

    /* JADX INFO: renamed from: n */
    public static final int f27333n = 8;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState size = SnapshotStateKt__SnapshotStateKt.m15856e(Size.m17531c(Size.INSTANCE.m17543b()), null, 2, null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableState autoMirror = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final VectorComponent vector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableIntState invalidateCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float currentAlpha;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private ColorFilter currentColorFilter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int drawCount;

    public VectorPainter(GroupComponent groupComponent) {
        VectorComponent vectorComponent = new VectorComponent(groupComponent);
        vectorComponent.m18965o(new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168243invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168243invoke() {
                if (this.f27341g.drawCount == this.f27341g.m19023p()) {
                    VectorPainter vectorPainter = this.f27341g;
                    vectorPainter.m19024t(vectorPainter.m19023p() + 1);
                }
            }
        });
        this.vector = vectorComponent;
        this.invalidateCount = SnapshotIntStateKt.m15798a(0);
        this.currentAlpha = 1.0f;
        this.drawCount = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final int m19023p() {
        return this.invalidateCount.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final void m19024t(int i3) {
        this.invalidateCount.mo15326a(i3);
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: a */
    protected boolean mo18744a(float alpha) {
        this.currentAlpha = alpha;
        return true;
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: b */
    protected boolean mo18745b(ColorFilter colorFilter) {
        this.currentColorFilter = colorFilter;
        return true;
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: i */
    public long getIntrinsicSize() {
        return m19026q();
    }

    @Override // androidx.compose.p005ui.graphics.painter.Painter
    /* JADX INFO: renamed from: k */
    protected void mo18747k(DrawScope drawScope) {
        VectorComponent vectorComponent = this.vector;
        ColorFilter colorFilterM18961k = this.currentColorFilter;
        if (colorFilterM18961k == null) {
            colorFilterM18961k = vectorComponent.m18961k();
        }
        if (m19025o() && drawScope.getLayoutDirection() == LayoutDirection.Rtl) {
            long jMo18411E0 = drawScope.mo18411E0();
            DrawContext drawContext = drawScope.getDrawContext();
            long jMo18439b = drawContext.mo18439b();
            drawContext.mo18442e().mo17556e();
            try {
                drawContext.getTransform().mo18453e(-1.0f, 1.0f, jMo18411E0);
                vectorComponent.m18959i(drawScope, this.currentAlpha, colorFilterM18961k);
                drawContext.mo18442e().mo17567p();
                drawContext.mo18443f(jMo18439b);
            } catch (Throwable th) {
                drawContext.mo18442e().mo17567p();
                drawContext.mo18443f(jMo18439b);
                throw th;
            }
        } else {
            vectorComponent.m18959i(drawScope, this.currentAlpha, colorFilterM18961k);
        }
        this.drawCount = m19023p();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m19025o() {
        return ((Boolean) this.autoMirror.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: q */
    public final long m19026q() {
        return ((Size) this.size.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: r */
    public final void m19027r(boolean z2) {
        this.autoMirror.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: s */
    public final void m19028s(ColorFilter colorFilter) {
        this.vector.m18964n(colorFilter);
    }

    /* JADX INFO: renamed from: u */
    public final void m19029u(String str) {
        this.vector.m18966p(str);
    }

    /* JADX INFO: renamed from: v */
    public final void m19030v(long j3) {
        this.size.setValue(Size.m17531c(j3));
    }

    /* JADX INFO: renamed from: w */
    public final void m19031w(long j3) {
        this.vector.m18967q(j3);
    }
}
