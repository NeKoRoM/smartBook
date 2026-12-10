package co.touchlab.stately.collections;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"<anonymous>", "R", "K", "V", "invoke", "()Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ConcurrentMutableMap$block$1 extends Lambda implements Function0<Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ConcurrentMutableMap f49804g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f49805h;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableMapWrapper mutableMapWrapper = new MutableMapWrapper(this.f49804g.del);
        Object objInvoke = this.f49805h.invoke(mutableMapWrapper);
        mutableMapWrapper.m42785g(new LinkedHashMap());
        return objInvoke;
    }
}
