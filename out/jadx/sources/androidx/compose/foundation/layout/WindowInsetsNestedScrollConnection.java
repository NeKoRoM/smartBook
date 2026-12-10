package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.Velocity;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u000fJ\"\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J*\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0019H\u0096@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u00102\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010\u000fJ\u0017\u00104\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b6\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010MR\u0016\u0010P\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010RR \u0010V\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010U\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006W"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroid/view/WindowInsetsAnimationControlListener;", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "windowInsets", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/compose/foundation/layout/SideCalculator;", "sideCalculator", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;Landroid/view/View;Landroidx/compose/foundation/layout/SideCalculator;Landroidx/compose/ui/unit/Density;)V", "", "m", "()V", "Landroid/view/WindowInsetsAnimationController;", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "available", "", "scrollAmount", C13832nb.f102296q, "(JF)J", "Landroidx/compose/ui/unit/Velocity;", "flingAmount", "", "towardShown", CampaignEx.JSON_KEY_AD_K, "(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inset", "h", "(F)V", "i", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "controller", "", "types", "onReady", "(Landroid/view/WindowInsetsAnimationController;I)V", "j", "onFinished", "(Landroid/view/WindowInsetsAnimationController;)V", "onCancelled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "getWindowInsets", "()Landroidx/compose/foundation/layout/AndroidWindowInsets;", "c", "Landroid/view/View;", "getView", "()Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/SideCalculator;", "getSideCalculator", "()Landroidx/compose/foundation/layout/SideCalculator;", "f", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "g", "Landroid/view/WindowInsetsAnimationController;", "animationController", "Z", "isControllerRequested", "Landroid/os/CancellationSignal;", "Landroid/os/CancellationSignal;", "cancellationSignal", "F", "partialConsumption", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "animationJob", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class WindowInsetsNestedScrollConnection implements NestedScrollConnection, WindowInsetsAnimationControlListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidWindowInsets windowInsets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SideCalculator sideCalculator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private WindowInsetsAnimationController animationController;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isControllerRequested;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final CancellationSignal cancellationSignal = new CancellationSignal();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float partialConsumption;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Job animationJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private CancellableContinuation continuation;

    public WindowInsetsNestedScrollConnection(AndroidWindowInsets androidWindowInsets, View view, SideCalculator sideCalculator, Density density) {
        this.windowInsets = androidWindowInsets;
        this.view = view;
        this.sideCalculator = sideCalculator;
        this.density = density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m5567h(float inset) {
        WindowInsetsAnimationController windowInsetsAnimationController = this.animationController;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.setInsetsAndAlpha(this.sideCalculator.mo5442e(windowInsetsAnimationController.getCurrentInsets(), Math.round(inset)), 1.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m5568i() {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.animationController;
        if (windowInsetsAnimationController2 != null && windowInsetsAnimationController2.isReady() && (windowInsetsAnimationController = this.animationController) != null) {
            windowInsetsAnimationController.finish(this.windowInsets.m5017g());
        }
        this.animationController = null;
        CancellableContinuation cancellableContinuation = this.continuation;
        if (cancellableContinuation != null) {
            cancellableContinuation.mo158305x(null, new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$animationEnded$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                }
            });
        }
        this.continuation = null;
        Job job = this.animationJob;
        if (job != null) {
            job.mo148631c(new WindowInsetsAnimationCancelledException());
        }
        this.animationJob = null;
        this.partialConsumption = 0.0f;
        this.isControllerRequested = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: k */
    public final Object m5569k(long j3, float f3, boolean z2, Continuation continuation) {
        WindowInsetsNestedScrollConnection$fling$1 windowInsetsNestedScrollConnection$fling$1;
        long j4;
        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection;
        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection2;
        Ref.FloatRef floatRef;
        long j5;
        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection3;
        long j6;
        float f4 = f3;
        if (continuation instanceof WindowInsetsNestedScrollConnection$fling$1) {
            windowInsetsNestedScrollConnection$fling$1 = (WindowInsetsNestedScrollConnection$fling$1) continuation;
            int i3 = windowInsetsNestedScrollConnection$fling$1.f7849r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                windowInsetsNestedScrollConnection$fling$1.f7849r = i3 - Integer.MIN_VALUE;
            } else {
                windowInsetsNestedScrollConnection$fling$1 = new WindowInsetsNestedScrollConnection$fling$1(this, continuation);
            }
        } else {
            windowInsetsNestedScrollConnection$fling$1 = new WindowInsetsNestedScrollConnection$fling$1(this, continuation);
        }
        Object obj = windowInsetsNestedScrollConnection$fling$1.f7847p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = windowInsetsNestedScrollConnection$fling$1.f7849r;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Job job = this.animationJob;
            if (job != null) {
                job.mo148631c(new WindowInsetsAnimationCancelledException());
            }
            this.animationJob = null;
            this.partialConsumption = 0.0f;
            if ((f4 == 0.0f && !z2) || (this.animationController == null && this.windowInsets.m5017g() == z2)) {
                return Velocity.m23685b(Velocity.INSTANCE.m23699a());
            }
            windowInsetsNestedScrollConnection$fling$1.f7843l = this;
            windowInsetsNestedScrollConnection$fling$1.f7845n = j3;
            windowInsetsNestedScrollConnection$fling$1.f7846o = f4;
            windowInsetsNestedScrollConnection$fling$1.f7849r = 1;
            Object objM5570l = m5570l(windowInsetsNestedScrollConnection$fling$1);
            if (objM5570l == objF) {
                return objF;
            }
            j4 = j3;
            obj = objM5570l;
            windowInsetsNestedScrollConnection = this;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    j5 = windowInsetsNestedScrollConnection$fling$1.f7845n;
                    floatRef = (Ref.FloatRef) windowInsetsNestedScrollConnection$fling$1.f7844m;
                    windowInsetsNestedScrollConnection2 = (WindowInsetsNestedScrollConnection) windowInsetsNestedScrollConnection$fling$1.f7843l;
                    ResultKt.m150695b(obj);
                    return Velocity.m23685b(windowInsetsNestedScrollConnection2.sideCalculator.mo5444g(j5, floatRef.f175966b));
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = windowInsetsNestedScrollConnection$fling$1.f7845n;
                windowInsetsNestedScrollConnection3 = (WindowInsetsNestedScrollConnection) windowInsetsNestedScrollConnection$fling$1.f7843l;
                ResultKt.m150695b(obj);
                return Velocity.m23685b(windowInsetsNestedScrollConnection3.sideCalculator.mo5444g(j6, 0.0f));
            }
            f4 = windowInsetsNestedScrollConnection$fling$1.f7846o;
            j4 = windowInsetsNestedScrollConnection$fling$1.f7845n;
            windowInsetsNestedScrollConnection = (WindowInsetsNestedScrollConnection) windowInsetsNestedScrollConnection$fling$1.f7843l;
            ResultKt.m150695b(obj);
        }
        WindowInsetsAnimationController windowInsetsAnimationControllerM5689a = AbstractC0729j.m5689a(obj);
        if (windowInsetsAnimationControllerM5689a == null) {
            return Velocity.m23685b(Velocity.INSTANCE.m23699a());
        }
        int iMo5443f = windowInsetsNestedScrollConnection.sideCalculator.mo5443f(windowInsetsAnimationControllerM5689a.getHiddenStateInsets());
        int iMo5443f2 = windowInsetsNestedScrollConnection.sideCalculator.mo5443f(windowInsetsAnimationControllerM5689a.getShownStateInsets());
        int iMo5443f3 = windowInsetsNestedScrollConnection.sideCalculator.mo5443f(windowInsetsAnimationControllerM5689a.getCurrentInsets());
        if ((f4 <= 0.0f && iMo5443f3 == iMo5443f) || (f4 >= 0.0f && iMo5443f3 == iMo5443f2)) {
            windowInsetsAnimationControllerM5689a.finish(iMo5443f3 == iMo5443f2);
            windowInsetsNestedScrollConnection.animationController = null;
            return Velocity.m23685b(Velocity.INSTANCE.m23699a());
        }
        SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = new SplineBasedFloatDecayAnimationSpec(windowInsetsNestedScrollConnection.density);
        float fM5505f = iMo5443f3 + splineBasedFloatDecayAnimationSpec.m5505f(f4);
        float f5 = iMo5443f;
        boolean z3 = (fM5505f - f5) / ((float) (iMo5443f2 - iMo5443f)) > 0.5f;
        int i5 = z3 ? iMo5443f2 : iMo5443f;
        if (fM5505f <= iMo5443f2 && fM5505f >= f5) {
            WindowInsetsNestedScrollConnection$fling$3 windowInsetsNestedScrollConnection$fling$3 = new WindowInsetsNestedScrollConnection$fling$3(windowInsetsNestedScrollConnection, iMo5443f3, i5, f4, windowInsetsAnimationControllerM5689a, z3, null);
            windowInsetsNestedScrollConnection$fling$1.f7843l = windowInsetsNestedScrollConnection;
            windowInsetsNestedScrollConnection$fling$1.f7845n = j4;
            windowInsetsNestedScrollConnection$fling$1.f7849r = 3;
            if (CoroutineScopeKt.m158413g(windowInsetsNestedScrollConnection$fling$3, windowInsetsNestedScrollConnection$fling$1) == objF) {
                return objF;
            }
            windowInsetsNestedScrollConnection3 = windowInsetsNestedScrollConnection;
            j6 = j4;
            return Velocity.m23685b(windowInsetsNestedScrollConnection3.sideCalculator.mo5444g(j6, 0.0f));
        }
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        WindowInsetsNestedScrollConnection$fling$2 windowInsetsNestedScrollConnection$fling$2 = new WindowInsetsNestedScrollConnection$fling$2(windowInsetsNestedScrollConnection, iMo5443f3, f4, splineBasedFloatDecayAnimationSpec, iMo5443f, iMo5443f2, floatRef2, windowInsetsAnimationControllerM5689a, z3, null);
        windowInsetsNestedScrollConnection$fling$1.f7843l = windowInsetsNestedScrollConnection;
        windowInsetsNestedScrollConnection$fling$1.f7844m = floatRef2;
        windowInsetsNestedScrollConnection$fling$1.f7845n = j4;
        windowInsetsNestedScrollConnection$fling$1.f7849r = 2;
        if (CoroutineScopeKt.m158413g(windowInsetsNestedScrollConnection$fling$2, windowInsetsNestedScrollConnection$fling$1) == objF) {
            return objF;
        }
        windowInsetsNestedScrollConnection2 = windowInsetsNestedScrollConnection;
        floatRef = floatRef2;
        j5 = j4;
        return Velocity.m23685b(windowInsetsNestedScrollConnection2.sideCalculator.mo5444g(j5, floatRef.f175966b));
    }

    /* JADX INFO: renamed from: l */
    private final Object m5570l(Continuation continuation) {
        Object objM158345v = this.animationController;
        if (objM158345v == null) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
            cancellableContinuationImpl.m158328C();
            this.continuation = cancellableContinuationImpl;
            m5571m();
            objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
        }
        return objM158345v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m5571m() {
        if (this.isControllerRequested) {
            return;
        }
        this.isControllerRequested = true;
        WindowInsetsController windowInsetsController = this.view.getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.controlWindowInsetsAnimation(this.windowInsets.getType(), -1L, null, this.cancellationSignal, AbstractC0735p.m5695a(this));
        }
    }

    /* JADX INFO: renamed from: n */
    private final long m5572n(long available, float scrollAmount) {
        Job job = this.animationJob;
        if (job != null) {
            job.mo148631c(new WindowInsetsAnimationCancelledException());
            this.animationJob = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.animationController;
        if (scrollAmount != 0.0f) {
            if (this.windowInsets.m5017g() != (scrollAmount > 0.0f) || windowInsetsAnimationController != null) {
                if (windowInsetsAnimationController == null) {
                    this.partialConsumption = 0.0f;
                    m5571m();
                    return this.sideCalculator.mo5440c(available);
                }
                int iMo5443f = this.sideCalculator.mo5443f(windowInsetsAnimationController.getHiddenStateInsets());
                int iMo5443f2 = this.sideCalculator.mo5443f(windowInsetsAnimationController.getShownStateInsets());
                Insets currentInsets = windowInsetsAnimationController.getCurrentInsets();
                int iMo5443f3 = this.sideCalculator.mo5443f(currentInsets);
                if (iMo5443f3 == (scrollAmount > 0.0f ? iMo5443f2 : iMo5443f)) {
                    this.partialConsumption = 0.0f;
                    return Offset.INSTANCE.m17474c();
                }
                float f3 = iMo5443f3 + scrollAmount + this.partialConsumption;
                int iM = RangesKt.m151912m(Math.round(f3), iMo5443f, iMo5443f2);
                this.partialConsumption = f3 - Math.round(f3);
                if (iM != iMo5443f3) {
                    windowInsetsAnimationController.setInsetsAndAlpha(this.sideCalculator.mo5442e(currentInsets, iM), 1.0f, 0.0f);
                }
                return this.sideCalculator.mo5440c(available);
            }
        }
        return Offset.INSTANCE.m17474c();
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        return m5572n(available, this.sideCalculator.mo5439b(Offset.m17462m(available), Offset.m17463n(available)));
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        return m5569k(j3, this.sideCalculator.mo5439b(Velocity.m23691h(j3), Velocity.m23692i(j3)), false, continuation);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        return m5569k(j4, this.sideCalculator.mo5438a(Velocity.m23691h(j4), Velocity.m23692i(j4)), true, continuation);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        return m5572n(available, this.sideCalculator.mo5438a(Offset.m17462m(available), Offset.m17463n(available)));
    }

    /* JADX INFO: renamed from: j */
    public final void m5573j() {
        CancellableContinuation cancellableContinuation = this.continuation;
        if (cancellableContinuation != null) {
            cancellableContinuation.mo158305x(null, new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$dispose$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                }
            });
        }
        Job job = this.animationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.animationController;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.finish(!Intrinsics.m151739e(windowInsetsAnimationController.getCurrentInsets(), windowInsetsAnimationController.getHiddenStateInsets()));
        }
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onCancelled(WindowInsetsAnimationController controller) {
        m5568i();
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onFinished(WindowInsetsAnimationController controller) {
        m5568i();
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onReady(WindowInsetsAnimationController controller, int types) {
        this.animationController = controller;
        this.isControllerRequested = false;
        CancellableContinuation cancellableContinuation = this.continuation;
        if (cancellableContinuation != null) {
            cancellableContinuation.mo158305x(controller, new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.f175455a;
                }

                public final void invoke(Throwable th) {
                }
            });
        }
        this.continuation = null;
    }
}
