package co.touchlab.stately.collections;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"<anonymous>", "R", "E", "invoke", "()Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ConcurrentMutableList$block$1 extends Lambda implements Function0<Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ConcurrentMutableList f49773g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f49774h;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableListWrapper mutableListWrapper = new MutableListWrapper(this.f49773g.del);
        Object objInvoke = this.f49774h.invoke(mutableListWrapper);
        mutableListWrapper.m42780h(new ArrayList());
        return objInvoke;
    }
}
