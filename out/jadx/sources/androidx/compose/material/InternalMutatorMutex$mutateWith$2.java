package androidx.compose.material;

import androidx.compose.animation.core.AbstractC0565k;
import androidx.compose.foundation.MutatePriority;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.InternalMutatorMutex$mutateWith$2", m151441f = "InternalMutatorMutex.kt", m151442l = {177, TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class InternalMutatorMutex$mutateWith$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    Object f13346l;

    /* JADX INFO: renamed from: m */
    Object f13347m;

    /* JADX INFO: renamed from: n */
    Object f13348n;

    /* JADX INFO: renamed from: o */
    Object f13349o;

    /* JADX INFO: renamed from: p */
    int f13350p;

    /* JADX INFO: renamed from: q */
    private /* synthetic */ Object f13351q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MutatePriority f13352r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ InternalMutatorMutex f13353s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Function2 f13354t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Object f13355u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalMutatorMutex$mutateWith$2(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, Function2 function2, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f13352r = mutatePriority;
        this.f13353s = internalMutatorMutex;
        this.f13354t = function2;
        this.f13355u = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InternalMutatorMutex$mutateWith$2 internalMutatorMutex$mutateWith$2 = new InternalMutatorMutex$mutateWith$2(this.f13352r, this.f13353s, this.f13354t, this.f13355u, continuation);
        internalMutatorMutex$mutateWith$2.f13351q = obj;
        return internalMutatorMutex$mutateWith$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((InternalMutatorMutex$mutateWith$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        Function2 function2;
        Object obj2;
        InternalMutatorMutex.Mutator mutator;
        InternalMutatorMutex internalMutatorMutex;
        InternalMutatorMutex.Mutator mutator2;
        Throwable th;
        InternalMutatorMutex internalMutatorMutex2;
        Mutex mutex2;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f13350p;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.m150695b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f13351q;
                    MutatePriority mutatePriority = this.f13352r;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.INSTANCE);
                    Intrinsics.m151741g(element);
                    InternalMutatorMutex.Mutator mutator3 = new InternalMutatorMutex.Mutator(mutatePriority, (Job) element);
                    this.f13353s.m9732f(mutator3);
                    mutex = this.f13353s.mutex;
                    function2 = this.f13354t;
                    Object obj3 = this.f13355u;
                    InternalMutatorMutex internalMutatorMutex3 = this.f13353s;
                    this.f13351q = mutator3;
                    this.f13346l = mutex;
                    this.f13347m = function2;
                    this.f13348n = obj3;
                    this.f13349o = internalMutatorMutex3;
                    this.f13350p = 1;
                    if (mutex.mo159705d(null, this) == objF) {
                        return objF;
                    }
                    obj2 = obj3;
                    mutator = mutator3;
                    internalMutatorMutex = internalMutatorMutex3;
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.f13347m;
                        mutex2 = (Mutex) this.f13346l;
                        mutator2 = (InternalMutatorMutex.Mutator) this.f13351q;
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
                    internalMutatorMutex = (InternalMutatorMutex) this.f13349o;
                    obj2 = this.f13348n;
                    function2 = (Function2) this.f13347m;
                    Mutex mutex3 = (Mutex) this.f13346l;
                    mutator = (InternalMutatorMutex.Mutator) this.f13351q;
                    ResultKt.m150695b(obj);
                    mutex = mutex3;
                }
                this.f13351q = mutator;
                this.f13346l = mutex;
                this.f13347m = internalMutatorMutex;
                this.f13348n = null;
                this.f13349o = null;
                this.f13350p = 2;
                Object objInvoke = function2.invoke(obj2, this);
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
