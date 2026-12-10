package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FutureKt$await$2$1 implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ CompletableFuture f182214b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ContinuationHandler f182215c;

    /* JADX INFO: renamed from: b */
    public final void m159364b(Throwable th) {
        this.f182214b.cancel(false);
        this.f182215c.cont = null;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m159364b((Throwable) obj);
        return Unit.f175455a;
    }
}
