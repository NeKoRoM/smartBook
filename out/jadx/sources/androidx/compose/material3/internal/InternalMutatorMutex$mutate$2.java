package androidx.compose.material3.internal;

import androidx.compose.animation.core.AbstractC0565k;
import androidx.compose.foundation.MutatePriority;
import com.json.InterfaceC13347c3;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", m151441f = "InternalMutatorMutex.kt", m151442l = {180, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class InternalMutatorMutex$mutate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    Object f22420l;

    /* JADX INFO: renamed from: m */
    Object f22421m;

    /* JADX INFO: renamed from: n */
    Object f22422n;

    /* JADX INFO: renamed from: o */
    int f22423o;

    /* JADX INFO: renamed from: p */
    private /* synthetic */ Object f22424p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutatePriority f22425q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ InternalMutatorMutex f22426r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function1 f22427s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalMutatorMutex$mutate$2(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f22425q = mutatePriority;
        this.f22426r = internalMutatorMutex;
        this.f22427s = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InternalMutatorMutex$mutate$2 internalMutatorMutex$mutate$2 = new InternalMutatorMutex$mutate$2(this.f22425q, this.f22426r, this.f22427s, continuation);
        internalMutatorMutex$mutate$2.f22424p = obj;
        return internalMutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((InternalMutatorMutex$mutate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Function1 function1;
        InternalMutatorMutex.Mutator mutator;
        InternalMutatorMutex internalMutatorMutex;
        InternalMutatorMutex.Mutator mutator2;
        Throwable th;
        InternalMutatorMutex internalMutatorMutex2;
        Mutex mutex2;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f22423o;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f22424p;
                    MutatePriority mutatePriority = this.f22425q;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.INSTANCE);
                    Intrinsics.m151741g(element);
                    InternalMutatorMutex.Mutator mutator3 = new InternalMutatorMutex.Mutator(mutatePriority, (Job) element);
                    this.f22426r.m13801f(mutator3);
                    mutex = this.f22426r.mutex;
                    Function1 function2 = this.f22427s;
                    InternalMutatorMutex internalMutatorMutex3 = this.f22426r;
                    this.f22424p = mutator3;
                    this.f22420l = mutex;
                    this.f22421m = function2;
                    this.f22422n = internalMutatorMutex3;
                    this.f22423o = 1;
                    if (mutex.mo159705d(null, this) == objF) {
                        return objF;
                    }
                    function1 = function2;
                    mutator = mutator3;
                    internalMutatorMutex = internalMutatorMutex3;
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.f22421m;
                        mutex2 = (Mutex) this.f22420l;
                        mutator2 = (InternalMutatorMutex.Mutator) this.f22424p;
                        try {
                            ResultKt.m150695b(obj);
                            AbstractC0565k.m3758a(internalMutatorMutex2.currentMutator, mutator2, null);
                            mutex2.mo159706e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            AbstractC0565k.m3758a(internalMutatorMutex2.currentMutator, mutator2, null);
                            throw th;
                        }
                    }
                    internalMutatorMutex = (InternalMutatorMutex) this.f22422n;
                    function1 = (Function1) this.f22421m;
                    Mutex mutex3 = (Mutex) this.f22420l;
                    mutator = (InternalMutatorMutex.Mutator) this.f22424p;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                }
                this.f22424p = mutator;
                this.f22420l = mutex;
                this.f22421m = internalMutatorMutex;
                this.f22422n = null;
                this.f22423o = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == objF) {
                    return objF;
                }
                internalMutatorMutex2 = internalMutatorMutex;
                mutex2 = mutex;
                obj = objInvoke;
                mutator2 = mutator;
                AbstractC0565k.m3758a(internalMutatorMutex2.currentMutator, mutator2, null);
                mutex2.mo159706e(null);
                return obj;
            } catch (Throwable th3) {
                mutator2 = mutator;
                th = th3;
                internalMutatorMutex2 = internalMutatorMutex;
                AbstractC0565k.m3758a(internalMutatorMutex2.currentMutator, mutator2, null);
                throw th;
            }
        } catch (Throwable th4) {
            r2.mo159706e(null);
            throw th4;
        }
    }
}
