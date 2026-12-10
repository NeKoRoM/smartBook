package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class FlowKt__CollectKt$collectIndexed$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181373l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FlowKt__CollectKt$collectIndexed$2 f181374m;

    /* JADX INFO: renamed from: n */
    int f181375n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181373l = obj;
        this.f181375n |= Integer.MIN_VALUE;
        return this.f181374m.emit(null, this);
    }
}
