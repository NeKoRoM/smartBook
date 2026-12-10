package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1", m151441f = "Combine.kt", m151442l = {87}, m151443m = "emit")
final class CombineKt$zipImpl$1$1$second$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f182176l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CombineKt$zipImpl$1$1$second$1.C252191 f182177m;

    /* JADX INFO: renamed from: n */
    int f182178n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$zipImpl$1$1$second$1$1$emit$1(CombineKt$zipImpl$1$1$second$1.C252191 c252191, Continuation continuation) {
        super(continuation);
        this.f182177m = c252191;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182176l = obj;
        this.f182178n |= Integer.MIN_VALUE;
        return this.f182177m.emit(null, this);
    }
}
