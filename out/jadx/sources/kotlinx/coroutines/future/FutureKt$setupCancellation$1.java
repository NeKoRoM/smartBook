package kotlinx.coroutines.future;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FutureKt$setupCancellation$1 implements Function2 {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Job f182216b;

    /* JADX INFO: renamed from: b */
    public final void m159365b(Object obj, Throwable th) {
        Job job = this.f182216b;
        CancellationException cancellationExceptionM158499a = null;
        if (th != null) {
            cancellationExceptionM158499a = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionM158499a == null) {
                cancellationExceptionM158499a = ExceptionsKt.m158499a("CompletableFuture was completed exceptionally", th);
            }
        }
        job.mo148631c(cancellationExceptionM158499a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m159365b(obj, (Throwable) obj2);
        return Unit.f175455a;
    }
}
