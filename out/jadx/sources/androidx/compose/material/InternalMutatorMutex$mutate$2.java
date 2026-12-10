package androidx.compose.material;

import androidx.compose.animation.core.AbstractC0565k;
import androidx.compose.foundation.MutatePriority;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.InternalMutatorMutex$mutate$2", m151441f = "InternalMutatorMutex.kt", m151442l = {177, 99}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class InternalMutatorMutex$mutate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    Object f13338l;

    /* JADX INFO: renamed from: m */
    Object f13339m;

    /* JADX INFO: renamed from: n */
    Object f13340n;

    /* JADX INFO: renamed from: o */
    int f13341o;

    /* JADX INFO: renamed from: p */
    private /* synthetic */ Object f13342p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ MutatePriority f13343q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ InternalMutatorMutex f13344r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function1 f13345s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalMutatorMutex$mutate$2(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f13343q = mutatePriority;
        this.f13344r = internalMutatorMutex;
        this.f13345s = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InternalMutatorMutex$mutate$2 internalMutatorMutex$mutate$2 = new InternalMutatorMutex$mutate$2(this.f13343q, this.f13344r, this.f13345s, continuation);
        internalMutatorMutex$mutate$2.f13342p = obj;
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
        ?? r2 = this.f13341o;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f13342p;
                    MutatePriority mutatePriority = this.f13343q;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.INSTANCE);
                    Intrinsics.m151741g(element);
                    InternalMutatorMutex.Mutator mutator3 = new InternalMutatorMutex.Mutator(mutatePriority, (Job) element);
                    this.f13344r.m9732f(mutator3);
                    mutex = this.f13344r.mutex;
                    Function1 function2 = this.f13345s;
                    InternalMutatorMutex internalMutatorMutex3 = this.f13344r;
                    this.f13342p = mutator3;
                    this.f13338l = mutex;
                    this.f13339m = function2;
                    this.f13340n = internalMutatorMutex3;
                    this.f13341o = 1;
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
                        internalMutatorMutex2 = (InternalMutatorMutex) this.f13339m;
                        mutex2 = (Mutex) this.f13338l;
                        mutator2 = (InternalMutatorMutex.Mutator) this.f13342p;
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
                    internalMutatorMutex = (InternalMutatorMutex) this.f13340n;
                    function1 = (Function1) this.f13339m;
                    Mutex mutex3 = (Mutex) this.f13338l;
                    mutator = (InternalMutatorMutex.Mutator) this.f13342p;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                }
                this.f13342p = mutator;
                this.f13338l = mutex;
                this.f13339m = internalMutatorMutex;
                this.f13340n = null;
                this.f13341o = 2;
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
