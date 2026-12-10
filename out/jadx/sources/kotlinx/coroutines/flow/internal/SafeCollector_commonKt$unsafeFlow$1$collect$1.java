package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class SafeCollector_commonKt$unsafeFlow$1$collect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f182200l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SafeCollector_commonKt$unsafeFlow$1 f182201m;

    /* JADX INFO: renamed from: n */
    int f182202n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182200l = obj;
        this.f182202n |= Integer.MIN_VALUE;
        return this.f182201m.collect(null, this);
    }
}
