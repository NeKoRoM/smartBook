package androidx.p504lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m150671d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2 extends Lambda implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CoroutineDispatcher f38389g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Lifecycle f38390h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ C2378xfdb59cc4 f38391i;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.f175455a;
    }

    public final void invoke(Throwable th) {
        CoroutineDispatcher coroutineDispatcher = this.f38389g;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f175698b;
        if (!coroutineDispatcher.mo31394s0(emptyCoroutineContext)) {
            this.f38390h.mo31330d(this.f38391i);
            return;
        }
        CoroutineDispatcher coroutineDispatcher2 = this.f38389g;
        final Lifecycle lifecycle = this.f38390h;
        final C2378xfdb59cc4 c2378xfdb59cc4 = this.f38391i;
        coroutineDispatcher2.mo21117Q(emptyCoroutineContext, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$invoke$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                lifecycle.mo31330d(c2378xfdb59cc4);
            }
        });
    }
}
