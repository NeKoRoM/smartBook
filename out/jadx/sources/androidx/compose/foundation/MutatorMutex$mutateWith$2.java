package androidx.compose.foundation;

import androidx.compose.animation.core.AbstractC0565k;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", m151441f = "MutatorMutex.kt", m151442l = {214, 167}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class MutatorMutex$mutateWith$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    Object f5958l;

    /* JADX INFO: renamed from: m */
    Object f5959m;

    /* JADX INFO: renamed from: n */
    Object f5960n;

    /* JADX INFO: renamed from: o */
    Object f5961o;

    /* JADX INFO: renamed from: p */
    int f5962p;

    /* JADX INFO: renamed from: q */
    private /* synthetic */ Object f5963q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MutatePriority f5964r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ MutatorMutex f5965s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Function2 f5966t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Object f5967u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MutatorMutex$mutateWith$2(MutatePriority mutatePriority, MutatorMutex mutatorMutex, Function2 function2, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f5964r = mutatePriority;
        this.f5965s = mutatorMutex;
        this.f5966t = function2;
        this.f5967u = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutatorMutex$mutateWith$2 mutatorMutex$mutateWith$2 = new MutatorMutex$mutateWith$2(this.f5964r, this.f5965s, this.f5966t, this.f5967u, continuation);
        mutatorMutex$mutateWith$2.f5963q = obj;
        return mutatorMutex$mutateWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((MutatorMutex$mutateWith$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Function2 function2;
        Object obj2;
        MutatorMutex.Mutator mutator;
        MutatorMutex mutatorMutex;
        MutatorMutex.Mutator mutator2;
        Throwable th;
        MutatorMutex mutatorMutex2;
        Mutex mutex2;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f5962p;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f5963q;
                    MutatePriority mutatePriority = this.f5964r;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.INSTANCE);
                    Intrinsics.m151741g(element);
                    MutatorMutex.Mutator mutator3 = new MutatorMutex.Mutator(mutatePriority, (Job) element);
                    this.f5965s.m4176g(mutator3);
                    mutex = this.f5965s.mutex;
                    function2 = this.f5966t;
                    Object obj3 = this.f5967u;
                    MutatorMutex mutatorMutex3 = this.f5965s;
                    this.f5963q = mutator3;
                    this.f5958l = mutex;
                    this.f5959m = function2;
                    this.f5960n = obj3;
                    this.f5961o = mutatorMutex3;
                    this.f5962p = 1;
                    if (mutex.mo159705d(null, this) == objF) {
                        return objF;
                    }
                    obj2 = obj3;
                    mutator = mutator3;
                    mutatorMutex = mutatorMutex3;
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutatorMutex2 = (MutatorMutex) this.f5959m;
                        mutex2 = (Mutex) this.f5958l;
                        mutator2 = (MutatorMutex.Mutator) this.f5963q;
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
                    mutatorMutex = (MutatorMutex) this.f5961o;
                    obj2 = this.f5960n;
                    function2 = (Function2) this.f5959m;
                    Mutex mutex3 = (Mutex) this.f5958l;
                    mutator = (MutatorMutex.Mutator) this.f5963q;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                }
                this.f5963q = mutator;
                this.f5958l = mutex;
                this.f5959m = mutatorMutex;
                this.f5960n = null;
                this.f5961o = null;
                this.f5962p = 2;
                Object objInvoke = function2.invoke(obj2, this);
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
