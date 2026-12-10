package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", m151441f = "Combine.kt", m151442l = {29, 30}, m151443m = "emit")
final class CombineKt$combineInternal$2$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f182134l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CombineKt$combineInternal$2.C252161.AnonymousClass1 f182135m;

    /* JADX INFO: renamed from: n */
    int f182136n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$combineInternal$2$1$1$emit$1(CombineKt$combineInternal$2.C252161.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(continuation);
        this.f182135m = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182134l = obj;
        this.f182136n |= Integer.MIN_VALUE;
        return this.f182135m.emit(null, this);
    }
}
