package androidx.compose.p005ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.p504lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: renamed from: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", m151441f = "WindowRecomposer.android.kt", m151442l = {396}, m151443m = "invokeSuspend")
final class C1692x149b840a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f29358l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f29359m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Ref.ObjectRef f29360n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Recomposer f29361o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LifecycleOwner f29362p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ C1691xff837ba9 f29363q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ View f29364r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1692x149b840a(Ref.ObjectRef objectRef, Recomposer recomposer, LifecycleOwner lifecycleOwner, C1691xff837ba9 c1691xff837ba9, View view, Continuation continuation) {
        super(2, continuation);
        this.f29360n = objectRef;
        this.f29361o = recomposer;
        this.f29362p = lifecycleOwner;
        this.f29363q = c1691xff837ba9;
        this.f29364r = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C1692x149b840a c1692x149b840a = new C1692x149b840a(this.f29360n, this.f29361o, this.f29362p, this.f29363q, this.f29364r, continuation);
        c1692x149b840a.f29359m = obj;
        return c1692x149b840a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C1692x149b840a) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job job;
        Job jobM158294d;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f29358l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            job = (Job) this.f29359m;
            try {
                ResultKt.m150695b(obj);
                if (job != null) {
                    Job.DefaultImpls.m158513a(job, null, 1, null);
                }
                this.f29362p.getLifecycle().mo31330d(this.f29363q);
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                if (job != null) {
                    Job.DefaultImpls.m158513a(job, null, 1, null);
                }
                this.f29362p.getLifecycle().mo31330d(this.f29363q);
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f29359m;
        try {
            MotionDurationScaleImpl motionDurationScaleImpl = (MotionDurationScaleImpl) this.f29360n.f175969b;
            if (motionDurationScaleImpl != null) {
                StateFlow stateFlowM21460e = WindowRecomposer_androidKt.m21460e(this.f29364r.getContext().getApplicationContext());
                motionDurationScaleImpl.m21312f(((Number) stateFlowM21460e.getValue()).floatValue());
                jobM158294d = BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C1693x93d788e4(stateFlowM21460e, motionDurationScaleImpl, null), 3, null);
            } else {
                jobM158294d = null;
            }
            try {
                Recomposer recomposer = this.f29361o;
                this.f29359m = jobM158294d;
                this.f29358l = 1;
                if (recomposer.m15497L0(this) == objF) {
                    return objF;
                }
                job = jobM158294d;
                if (job != null) {
                    Job.DefaultImpls.m158513a(job, null, 1, null);
                }
                this.f29362p.getLifecycle().mo31330d(this.f29363q);
                return Unit.f175455a;
            } catch (Throwable th2) {
                job = jobM158294d;
                th = th2;
                if (job != null) {
                    Job.DefaultImpls.m158513a(job, null, 1, null);
                }
                this.f29362p.getLifecycle().mo31330d(this.f29363q);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            job = null;
        }
    }
}
