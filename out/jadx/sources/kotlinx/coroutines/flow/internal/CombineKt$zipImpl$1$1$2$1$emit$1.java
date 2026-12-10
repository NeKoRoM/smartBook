package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1", m151441f = "Combine.kt", m151442l = {125}, m151443m = "emit")
final class CombineKt$zipImpl$1$1$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f182169l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CombineKt$zipImpl$1$1.C252182.AnonymousClass1 f182170m;

    /* JADX INFO: renamed from: n */
    int f182171n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$zipImpl$1$1$2$1$emit$1(CombineKt$zipImpl$1$1.C252182.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(continuation);
        this.f182170m = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182169l = obj;
        this.f182171n |= Integer.MIN_VALUE;
        return this.f182170m.emit(null, this);
    }
}
