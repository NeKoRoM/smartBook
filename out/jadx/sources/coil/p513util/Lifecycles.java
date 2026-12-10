package coil.p513util;

import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: renamed from: coil.util.-Lifecycles, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0081@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/lifecycle/Lifecycle;", "", "a", "(Landroidx/lifecycle/Lifecycle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleObserver;", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/LifecycleObserver;)V", "coil-base_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class Lifecycles {
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m43329a(Lifecycle lifecycle, Continuation continuation) throws Throwable {
        Lifecycles$awaitStarted$1 lifecycles$awaitStarted$1;
        Lifecycle lifecycle2;
        Ref.ObjectRef objectRef;
        Throwable th;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuation instanceof Lifecycles$awaitStarted$1) {
            lifecycles$awaitStarted$1 = (Lifecycles$awaitStarted$1) continuation;
            int i3 = lifecycles$awaitStarted$1.f50474o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lifecycles$awaitStarted$1.f50474o = i3 - Integer.MIN_VALUE;
            } else {
                lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuation);
            }
        } else {
            lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuation);
        }
        Object obj = lifecycles$awaitStarted$1.f50473n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = lifecycles$awaitStarted$1.f50474o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) lifecycles$awaitStarted$1.f50472m;
            lifecycle2 = (Lifecycle) lifecycles$awaitStarted$1.f50471l;
            try {
                ResultKt.m150695b(obj);
                lifecycleObserver2 = (LifecycleObserver) objectRef.f175969b;
                if (lifecycleObserver2 != null) {
                    lifecycle2.mo31330d(lifecycleObserver2);
                }
                return Unit.f175455a;
            } catch (Throwable th2) {
                th = th2;
                lifecycleObserver = (LifecycleObserver) objectRef.f175969b;
                if (lifecycleObserver != null) {
                    lifecycle2.mo31330d(lifecycleObserver);
                }
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        if (lifecycle.getState().m31339b(Lifecycle.State.STARTED)) {
            return Unit.f175455a;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            lifecycles$awaitStarted$1.f50471l = lifecycle;
            lifecycles$awaitStarted$1.f50472m = objectRef2;
            lifecycles$awaitStarted$1.f50474o = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(lifecycles$awaitStarted$1), 1);
            cancellableContinuationImpl.m158328C();
            DefaultLifecycleObserver defaultLifecycleObserver = new DefaultLifecycleObserver() { // from class: coil.util.-Lifecycles$awaitStarted$2$1
                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: K */
                public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31504f(this, lifecycleOwner);
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: g */
                public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31502d(this, lifecycleOwner);
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: i */
                public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31501c(this, lifecycleOwner);
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: p */
                public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31500b(this, lifecycleOwner);
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: q */
                public void mo17053q(LifecycleOwner owner) {
                    CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(Unit.f175455a));
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: r */
                public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31499a(this, lifecycleOwner);
                }
            };
            objectRef2.f175969b = defaultLifecycleObserver;
            Intrinsics.m151741g(defaultLifecycleObserver);
            lifecycle.mo31327a(defaultLifecycleObserver);
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(lifecycles$awaitStarted$1);
            }
            if (objM158345v == objF) {
                return objF;
            }
            lifecycle2 = lifecycle;
            objectRef = objectRef2;
            lifecycleObserver2 = (LifecycleObserver) objectRef.f175969b;
            if (lifecycleObserver2 != null) {
                lifecycle2.mo31330d(lifecycleObserver2);
            }
            return Unit.f175455a;
        } catch (Throwable th3) {
            lifecycle2 = lifecycle;
            objectRef = objectRef2;
            th = th3;
            lifecycleObserver = (LifecycleObserver) objectRef.f175969b;
            if (lifecycleObserver != null) {
                lifecycle2.mo31330d(lifecycleObserver);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m43330b(Lifecycle lifecycle, LifecycleObserver lifecycleObserver) {
        lifecycle.mo31330d(lifecycleObserver);
        lifecycle.mo31327a(lifecycleObserver);
    }
}
