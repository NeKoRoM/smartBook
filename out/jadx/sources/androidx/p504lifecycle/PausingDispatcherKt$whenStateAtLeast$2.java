package androidx.p504lifecycle;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", m151441f = "PausingDispatcher.jvm.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_AUCTION_SUCCESS}, m151443m = "invokeSuspend")
final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f38261l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f38262m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Lifecycle f38263n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Lifecycle.State f38264o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function2 f38265p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PausingDispatcherKt$whenStateAtLeast$2(Lifecycle lifecycle, Lifecycle.State state, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f38263n = lifecycle;
        this.f38264o = state;
        this.f38265p = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.f38263n, this.f38264o, this.f38265p, continuation);
        pausingDispatcherKt$whenStateAtLeast$2.f38262m = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        LifecycleController lifecycleController;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f38261l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lifecycleController = (LifecycleController) this.f38262m;
            try {
                ResultKt.m150695b(obj);
                lifecycleController.m31342b();
                return obj;
            } catch (Throwable th) {
                th = th;
                lifecycleController.m31342b();
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        Job job = (Job) ((CoroutineScope) this.f38262m).getCoroutineContext().get(Job.INSTANCE);
        if (job == null) {
            throw new IllegalStateException("when[State] methods should have a parent job");
        }
        PausingDispatcher pausingDispatcher = new PausingDispatcher();
        LifecycleController lifecycleController2 = new LifecycleController(this.f38263n, this.f38264o, pausingDispatcher.dispatchQueue, job);
        try {
            Function2 function2 = this.f38265p;
            this.f38262m = lifecycleController2;
            this.f38261l = 1;
            obj = BuildersKt.m158288g(pausingDispatcher, function2, this);
            if (obj == objF) {
                return objF;
            }
            lifecycleController = lifecycleController2;
            lifecycleController.m31342b();
            return obj;
        } catch (Throwable th2) {
            th = th2;
            lifecycleController = lifecycleController2;
            lifecycleController.m31342b();
            throw th;
        }
    }
}
