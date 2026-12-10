package androidx.compose.foundation;

import androidx.compose.animation.core.AbstractC0565k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.MutatorMutex$mutate$2", m151441f = "MutatorMutex.kt", m151442l = {214, WebSocketProtocol.PAYLOAD_SHORT}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    Object f5950l;

    /* JADX INFO: renamed from: m */
    Object f5951m;

    /* JADX INFO: renamed from: n */
    Object f5952n;

    /* JADX INFO: renamed from: o */
    int f5953o;

    /* JADX INFO: renamed from: p */
    private /* synthetic */ Object f5954p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutatePriority f5955q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MutatorMutex f5956r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function1 f5957s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MutatorMutex$mutate$2(MutatePriority mutatePriority, MutatorMutex mutatorMutex, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f5955q = mutatePriority;
        this.f5956r = mutatorMutex;
        this.f5957s = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.f5955q, this.f5956r, this.f5957s, continuation);
        mutatorMutex$mutate$2.f5954p = obj;
        return mutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MutatorMutex$mutate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Function1 function1;
        MutatorMutex.Mutator mutator;
        MutatorMutex mutatorMutex;
        MutatorMutex.Mutator mutator2;
        Throwable th;
        MutatorMutex mutatorMutex2;
        Mutex mutex2;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f5953o;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f5954p;
                    MutatePriority mutatePriority = this.f5955q;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.INSTANCE);
                    Intrinsics.m151741g(element);
                    MutatorMutex.Mutator mutator3 = new MutatorMutex.Mutator(mutatePriority, (Job) element);
                    this.f5956r.m4176g(mutator3);
                    mutex = this.f5956r.mutex;
                    Function1 function2 = this.f5957s;
                    MutatorMutex mutatorMutex3 = this.f5956r;
                    this.f5954p = mutator3;
                    this.f5950l = mutex;
                    this.f5951m = function2;
                    this.f5952n = mutatorMutex3;
                    this.f5953o = 1;
                    if (mutex.mo159705d(null, this) == objF) {
                        return objF;
                    }
                    function1 = function2;
                    mutator = mutator3;
                    mutatorMutex = mutatorMutex3;
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutatorMutex2 = (MutatorMutex) this.f5951m;
                        mutex2 = (Mutex) this.f5950l;
                        mutator2 = (MutatorMutex.Mutator) this.f5954p;
                        try {
                            ResultKt.m150695b(obj);
                            AbstractC0565k.m3758a(mutatorMutex2.currentMutator, mutator2, null);
                            mutex2.mo159706e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            AbstractC0565k.m3758a(mutatorMutex2.currentMutator, mutator2, null);
                            throw th;
                        }
                    }
                    mutatorMutex = (MutatorMutex) this.f5952n;
                    function1 = (Function1) this.f5951m;
                    Mutex mutex3 = (Mutex) this.f5950l;
                    mutator = (MutatorMutex.Mutator) this.f5954p;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                }
                this.f5954p = mutator;
                this.f5950l = mutex;
                this.f5951m = mutatorMutex;
                this.f5952n = null;
                this.f5953o = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == objF) {
                    return objF;
                }
                mutatorMutex2 = mutatorMutex;
                mutex2 = mutex;
                obj = objInvoke;
                mutator2 = mutator;
                AbstractC0565k.m3758a(mutatorMutex2.currentMutator, mutator2, null);
                mutex2.mo159706e(null);
                return obj;
            } catch (Throwable th3) {
                mutator2 = mutator;
                th = th3;
                mutatorMutex2 = mutatorMutex;
                AbstractC0565k.m3758a(mutatorMutex2.currentMutator, mutator2, null);
                throw th;
            }
        } catch (Throwable th4) {
            r2.mo159706e(null);
            throw th4;
        }
    }
}
