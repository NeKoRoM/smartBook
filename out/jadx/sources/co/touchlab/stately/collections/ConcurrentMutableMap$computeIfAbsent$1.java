package co.touchlab.stately.collections;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"<anonymous>", "V", "K", "invoke", "()Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ConcurrentMutableMap$computeIfAbsent$1 extends Lambda implements Function0<Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ConcurrentMutableMap f49807g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Object f49808h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function1 f49809i;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj = this.f49807g.del.get(this.f49808h);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.f49809i.invoke(this.f49808h);
        this.f49807g.del.put(this.f49808h, objInvoke);
        return objInvoke;
    }
}
