package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m150671d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class ListenableFutureKt$await$2$2 extends Lambda implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ListenableFuture f48723g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenableFutureKt$await$2$2(ListenableFuture listenableFuture) {
        super(1);
        this.f48723g = listenableFuture;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.f175455a;
    }

    public final void invoke(Throwable th) {
        this.f48723g.cancel(false);
    }
}
