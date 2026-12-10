package androidx.compose.foundation;

import android.view.Surface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1", m151441f = "AndroidExternalSurface.android.kt", m151442l = {132, 137}, m151443m = "invokeSuspend")
final class BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5521l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f5522m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BaseAndroidExternalSurfaceState f5523n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Surface f5524o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f5525p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f5526q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1(BaseAndroidExternalSurfaceState baseAndroidExternalSurfaceState, Surface surface, int i3, int i4, Continuation continuation) {
        super(2, continuation);
        this.f5523n = baseAndroidExternalSurfaceState;
        this.f5524o = surface;
        this.f5525p = i3;
        this.f5526q = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1 baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1 = new BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1(this.f5523n, this.f5524o, this.f5525p, this.f5526q, continuation);
        baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1.f5522m = obj;
        return baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5521l;
        if (i3 != 0) {
            if (i3 == 1) {
                coroutineScope = (CoroutineScope) this.f5522m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        coroutineScope = (CoroutineScope) this.f5522m;
        Job job = this.f5523n.job;
        if (job != null) {
            this.f5522m = coroutineScope;
            this.f5521l = 1;
            if (JobKt.m158528g(job, this) == objF) {
                return objF;
            }
        }
        C0577x6d6f8e47 c0577x6d6f8e47 = new C0577x6d6f8e47(this.f5523n, coroutineScope);
        Function5 function5 = this.f5523n.onSurface;
        if (function5 != null) {
            Surface surface = this.f5524o;
            Integer numM151437e = Boxing.m151437e(this.f5525p);
            Integer numM151437e2 = Boxing.m151437e(this.f5526q);
            this.f5522m = null;
            this.f5521l = 2;
            if (function5.mo15299w(c0577x6d6f8e47, surface, numM151437e, numM151437e2, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
