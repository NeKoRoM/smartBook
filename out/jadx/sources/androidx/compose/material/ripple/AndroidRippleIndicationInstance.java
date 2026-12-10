package androidx.compose.material.ripple;

import android.view.ViewGroup;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B;\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0011*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0013J\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010)R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R/\u00107\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010<\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010AR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00110C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010D\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, m150671d2 = {"Landroidx/compose/material/ripple/AndroidRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/compose/material/ripple/RippleHostKey;", "", "bounded", "Landroidx/compose/ui/unit/Dp;", "radius", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/material/ripple/RippleAlpha;", "rippleAlpha", "Landroid/view/ViewGroup;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", CampaignEx.JSON_KEY_AD_K, "()V", "Landroidx/compose/material/ripple/RippleContainer;", "m", "()Landroidx/compose/material/ripple/RippleContainer;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "a", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "interaction", "Lkotlinx/coroutines/CoroutineScope;", "scope", "e", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;Lkotlinx/coroutines/CoroutineScope;)V", "g", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "x1", "Z", "f", "F", "Landroidx/compose/runtime/State;", "h", "i", "Landroid/view/ViewGroup;", "j", "Landroidx/compose/material/ripple/RippleContainer;", "rippleContainer", "Landroidx/compose/material/ripple/RippleHostView;", "<set-?>", "Landroidx/compose/runtime/MutableState;", C13832nb.f102296q, "()Landroidx/compose/material/ripple/RippleHostView;", TtmlNode.TAG_P, "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView", "l", "()Z", "o", "(Z)V", "invalidateTick", "Landroidx/compose/ui/geometry/Size;", "J", "rippleSize", "", "I", "rippleRadius", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "onInvalidateRipple", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Deprecated
@SourceDebugExtension
public final class AndroidRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver, RippleHostKey {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final State color;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final State rippleAlpha;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ViewGroup view;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private RippleContainer rippleContainer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState rippleHostView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableState invalidateTick;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long rippleSize;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int rippleRadius;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function0 onInvalidateRipple;

    private AndroidRippleIndicationInstance(boolean z2, float f3, State state, State state2, ViewGroup viewGroup) {
        super(z2, state2);
        this.bounded = z2;
        this.radius = f3;
        this.color = state;
        this.rippleAlpha = state2;
        this.view = viewGroup;
        this.rippleHostView = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.invalidateTick = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);
        this.rippleSize = Size.INSTANCE.m17543b();
        this.rippleRadius = -1;
        this.onInvalidateRipple = new Function0<Unit>() { // from class: androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168193invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168193invoke() {
                AndroidRippleIndicationInstance androidRippleIndicationInstance = this.f15601g;
                androidRippleIndicationInstance.m10606o(!androidRippleIndicationInstance.m10603l());
            }
        };
    }

    public /* synthetic */ AndroidRippleIndicationInstance(boolean z2, float f3, State state, State state2, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, f3, state, state2, viewGroup);
    }

    /* JADX INFO: renamed from: k */
    private final void m10602k() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            rippleContainer.m10639a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final boolean m10603l() {
        return ((Boolean) this.invalidateTick.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: m */
    private final RippleContainer m10604m() {
        RippleContainer rippleContainer = this.rippleContainer;
        if (rippleContainer != null) {
            Intrinsics.m151741g(rippleContainer);
            return rippleContainer;
        }
        RippleContainer rippleContainerM10681c = Ripple_androidKt.m10681c(this.view);
        this.rippleContainer = rippleContainerM10681c;
        Intrinsics.m151741g(rippleContainerM10681c);
        return rippleContainerM10681c;
    }

    /* JADX INFO: renamed from: n */
    private final RippleHostView m10605n() {
        return (RippleHostView) this.rippleHostView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m10606o(boolean z2) {
        this.invalidateTick.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: p */
    private final void m10607p(RippleHostView rippleHostView) {
        this.rippleHostView.setValue(rippleHostView);
    }

    @Override // androidx.compose.foundation.IndicationInstance
    /* JADX INFO: renamed from: a */
    public void mo4095a(ContentDrawScope contentDrawScope) {
        this.rippleSize = contentDrawScope.mo18415b();
        this.rippleRadius = Float.isNaN(this.radius) ? MathKt.m151831d(RippleAnimationKt.m10637a(contentDrawScope, this.bounded, contentDrawScope.mo18415b())) : contentDrawScope.mo4391b1(this.radius);
        long value = ((Color) this.color.getValue()).getValue();
        float pressedAlpha = ((RippleAlpha) this.rippleAlpha.getValue()).getPressedAlpha();
        contentDrawScope.mo18457J0();
        m10651f(contentDrawScope, this.radius, value);
        Canvas canvasMo18442e = contentDrawScope.getDrawContext().mo18442e();
        m10603l();
        RippleHostView rippleHostViewM10605n = m10605n();
        if (rippleHostViewM10605n != null) {
            rippleHostViewM10605n.m10650f(contentDrawScope.mo18415b(), value, pressedAlpha);
            rippleHostViewM10605n.draw(AndroidCanvas_androidKt.m17580d(canvasMo18442e));
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: b */
    public void mo3050b() {
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: c */
    public void mo3051c() {
        m10602k();
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: d */
    public void mo3052d() {
        m10602k();
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    /* JADX INFO: renamed from: e */
    public void mo10608e(PressInteraction.Press interaction, CoroutineScope scope) {
        RippleHostView rippleHostViewM10640b = m10604m().m10640b(this);
        rippleHostViewM10640b.m10647b(interaction, this.bounded, this.rippleSize, this.rippleRadius, ((Color) this.color.getValue()).getValue(), ((RippleAlpha) this.rippleAlpha.getValue()).getPressedAlpha(), this.onInvalidateRipple);
        m10607p(rippleHostViewM10640b);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    /* JADX INFO: renamed from: g */
    public void mo10609g(PressInteraction.Press interaction) {
        RippleHostView rippleHostViewM10605n = m10605n();
        if (rippleHostViewM10605n != null) {
            rippleHostViewM10605n.m10649e();
        }
    }

    @Override // androidx.compose.material.ripple.RippleHostKey
    /* JADX INFO: renamed from: x1 */
    public void mo10610x1() {
        m10607p(null);
    }
}
