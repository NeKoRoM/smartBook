package kotlin;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: kotlin.DeepRecursiveScopeImpl$crossFunctionCompletion$$inlined$Continuation$1 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0002\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b¸\u0006\u0000"}, m150671d2 = {"kotlin/coroutines/ContinuationKt$Continuation$1", "Lkotlin/coroutines/Continuation;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class C24790x3ce6e4bb implements Continuation<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ CoroutineContext f175397b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ DeepRecursiveScopeImpl f175398c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function3 f175399d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Continuation f175400f;

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public CoroutineContext getF175397b() {
        return this.f175397b;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        this.f175398c.function = this.f175399d;
        this.f175398c.cont = this.f175400f;
        this.f175398c.result = result;
    }
}
