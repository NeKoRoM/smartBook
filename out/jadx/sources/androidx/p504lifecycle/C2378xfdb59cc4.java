package androidx.p504lifecycle;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: renamed from: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "lifecycle-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class C2378xfdb59cc4 implements LifecycleEventObserver {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Lifecycle.State f38394b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Lifecycle f38395c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ CancellableContinuation f38396d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Function0 f38397f;

    @Override // androidx.p504lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Object objM150685b;
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(event, "event");
        if (event != Lifecycle.Event.INSTANCE.m31337c(this.f38394b)) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.f38395c.mo31330d(this);
                CancellableContinuation cancellableContinuation = this.f38396d;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(new LifecycleDestroyedException())));
                return;
            }
            return;
        }
        this.f38395c.mo31330d(this);
        CancellableContinuation cancellableContinuation2 = this.f38396d;
        Function0 function0 = this.f38397f;
        try {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        cancellableContinuation2.resumeWith(objM150685b);
    }
}
