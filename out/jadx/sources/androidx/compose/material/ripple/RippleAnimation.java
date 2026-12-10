package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.util.MathHelpersKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0014\u001a\u00020\n*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R+\u0010/\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.R+\u00101\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b&\u0010,\"\u0004\b0\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m150671d2 = {"Landroidx/compose/material/ripple/RippleAnimation;", "", "Landroidx/compose/ui/geometry/Offset;", "origin", "", "radius", "", "bounded", "<init>", "(Landroidx/compose/ui/geometry/Offset;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "()V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "color", "e", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;J)V", "a", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "Z", "Ljava/lang/Float;", "startRadius", "targetCenter", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "animatedAlpha", "animatedRadiusPercent", "animatedCenterPercent", "Lkotlinx/coroutines/CompletableDeferred;", "i", "Lkotlinx/coroutines/CompletableDeferred;", "finishSignalDeferred", "<set-?>", "j", "Landroidx/compose/runtime/MutableState;", "()Z", "l", "(Z)V", "finishedFadingIn", CampaignEx.JSON_KEY_AD_K, "finishRequested", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RippleAnimation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Offset origin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Float startRadius;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Offset targetCenter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Animatable animatedAlpha;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Animatable animatedRadiusPercent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Animatable animatedCenterPercent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CompletableDeferred finishSignalDeferred;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableState finishedFadingIn;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState finishRequested;

    private RippleAnimation(Offset offset, float f3, boolean z2) {
        this.origin = offset;
        this.radius = f3;
        this.bounded = z2;
        this.animatedAlpha = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);
        this.animatedRadiusPercent = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);
        this.animatedCenterPercent = AnimatableKt.m3200b(0.0f, 0.0f, 2, null);
        this.finishSignalDeferred = CompletableDeferredKt.m158360a(null);
        Boolean bool = Boolean.FALSE;
        this.finishedFadingIn = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.finishRequested = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
    }

    public /* synthetic */ RippleAnimation(Offset offset, float f3, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(offset, f3, z2);
    }

    /* JADX INFO: renamed from: f */
    private final Object m10628f(Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new RippleAnimation$fadeIn$2(this, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    private final Object m10629g(Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new RippleAnimation$fadeOut$2(this, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m10630i() {
        return ((Boolean) this.finishRequested.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: j */
    private final boolean m10631j() {
        return ((Boolean) this.finishedFadingIn.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    private final void m10632k(boolean z2) {
        this.finishRequested.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: l */
    private final void m10633l(boolean z2) {
        this.finishedFadingIn.setValue(Boolean.valueOf(z2));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m10634d(Continuation continuation) {
        RippleAnimation$animate$1 rippleAnimation$animate$1;
        RippleAnimation rippleAnimation;
        if (continuation instanceof RippleAnimation$animate$1) {
            rippleAnimation$animate$1 = (RippleAnimation$animate$1) continuation;
            int i3 = rippleAnimation$animate$1.f15648o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rippleAnimation$animate$1.f15648o = i3 - Integer.MIN_VALUE;
            } else {
                rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuation);
            }
        } else {
            rippleAnimation$animate$1 = new RippleAnimation$animate$1(this, continuation);
        }
        Object obj = rippleAnimation$animate$1.f15646m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = rippleAnimation$animate$1.f15648o;
        if (i4 != 0) {
            if (i4 == 1) {
                rippleAnimation = (RippleAnimation) rippleAnimation$animate$1.f15645l;
                ResultKt.m150695b(obj);
            } else if (i4 == 2) {
                rippleAnimation = (RippleAnimation) rippleAnimation$animate$1.f15645l;
                ResultKt.m150695b(obj);
                rippleAnimation$animate$1.f15645l = null;
                rippleAnimation$animate$1.f15648o = 3;
                if (rippleAnimation.m10629g(rippleAnimation$animate$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        rippleAnimation$animate$1.f15645l = this;
        rippleAnimation$animate$1.f15648o = 1;
        if (m10628f(rippleAnimation$animate$1) == objF) {
            return objF;
        }
        rippleAnimation = this;
        rippleAnimation.m10633l(true);
        CompletableDeferred completableDeferred = rippleAnimation.finishSignalDeferred;
        rippleAnimation$animate$1.f15645l = rippleAnimation;
        rippleAnimation$animate$1.f15648o = 2;
        if (completableDeferred.mo158357d(rippleAnimation$animate$1) == objF) {
            return objF;
        }
        rippleAnimation$animate$1.f15645l = null;
        rippleAnimation$animate$1.f15648o = 3;
        if (rippleAnimation.m10629g(rippleAnimation$animate$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public final void m10635e(DrawScope drawScope, long j3) {
        if (this.startRadius == null) {
            this.startRadius = Float.valueOf(RippleAnimationKt.m10638b(drawScope.mo18415b()));
        }
        if (this.origin == null) {
            this.origin = Offset.m17453d(drawScope.mo18411E0());
        }
        if (this.targetCenter == null) {
            this.targetCenter = Offset.m17453d(OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()) / 2.0f, Size.m17535g(drawScope.mo18415b()) / 2.0f));
        }
        float fFloatValue = (!m10630i() || m10631j()) ? ((Number) this.animatedAlpha.m3192m()).floatValue() : 1.0f;
        Float f3 = this.startRadius;
        Intrinsics.m151741g(f3);
        float fM23731b = MathHelpersKt.m23731b(f3.floatValue(), this.radius, ((Number) this.animatedRadiusPercent.m3192m()).floatValue());
        Offset offset = this.origin;
        Intrinsics.m151741g(offset);
        float fM17462m = Offset.m17462m(offset.getPackedValue());
        Offset offset2 = this.targetCenter;
        Intrinsics.m151741g(offset2);
        float fM23731b2 = MathHelpersKt.m23731b(fM17462m, Offset.m17462m(offset2.getPackedValue()), ((Number) this.animatedCenterPercent.m3192m()).floatValue());
        Offset offset3 = this.origin;
        Intrinsics.m151741g(offset3);
        float fM17463n = Offset.m17463n(offset3.getPackedValue());
        Offset offset4 = this.targetCenter;
        Intrinsics.m151741g(offset4);
        long jM17475a = OffsetKt.m17475a(fM23731b2, MathHelpersKt.m23731b(fM17463n, Offset.m17463n(offset4.getPackedValue()), ((Number) this.animatedCenterPercent.m3192m()).floatValue()));
        long jM17826l = Color.m17826l(j3, Color.m17829o(j3) * fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.bounded) {
            DrawScope.CC.m18464f(drawScope, jM17826l, fM23731b, jM17475a, 0.0f, null, null, 0, 120, null);
            return;
        }
        float fM17537i = Size.m17537i(drawScope.mo18415b());
        float fM17535g = Size.m17535g(drawScope.mo18415b());
        int iM17814b = ClipOp.INSTANCE.m17814b();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            drawContext.getTransform().mo18449a(0.0f, 0.0f, fM17537i, fM17535g, iM17814b);
            DrawScope.CC.m18464f(drawScope, jM17826l, fM23731b, jM17475a, 0.0f, null, null, 0, 120, null);
        } finally {
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10636h() {
        m10632k(true);
        this.finishSignalDeferred.mo158355w(Unit.f175455a);
    }
}
