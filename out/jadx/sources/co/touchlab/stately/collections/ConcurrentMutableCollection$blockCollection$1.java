package co.touchlab.stately.collections;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"<anonymous>", "R", "E", "invoke", "()Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ConcurrentMutableCollection$blockCollection$1 extends Lambda implements Function0<Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ConcurrentMutableCollection f49745g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f49746h;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableCollectionWrapper mutableCollectionWrapper = new MutableCollectionWrapper(this.f49745g.del);
        Object objInvoke = this.f49746h.invoke(mutableCollectionWrapper);
        mutableCollectionWrapper.m42778f(null);
        return objInvoke;
    }
}
