package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class FlowKt__CollectKt$collect$3$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181368l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__CollectKt$collect$3 f181369m;

    /* JADX INFO: renamed from: n */
    int f181370n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181368l = obj;
        this.f181370n |= Integer.MIN_VALUE;
        return this.f181369m.emit(null, this);
    }
}
