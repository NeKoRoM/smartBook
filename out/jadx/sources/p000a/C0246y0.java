package p000a;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: a.y0 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.NoInternetConnectionBottomSheetViewModel$handleTryAgainBtnClick$1", m151441f = "NoInternetConnectionBottomSheetViewModel.kt", m151442l = {C24020c9.f164484K}, m151443m = "invokeSuspend")
public final class C0246y0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f1291l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0126m0 f1292m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0246y0(C0126m0 c0126m0, Continuation continuation) {
        super(2, continuation);
        this.f1292m = c0126m0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0246y0(this.f1292m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0246y0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f1291l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C0066g0 c0066g0 = this.f1292m.f671i;
            if (c0066g0 != null) {
                this.f1291l = 1;
                Function1 function1 = c0066g0.f412b;
                if (function1 != null) {
                    obj = function1.invoke(this);
                    if (obj != IntrinsicsKt.m151432f()) {
                        obj = Unit.f175455a;
                    }
                } else {
                    obj = null;
                }
                if (obj == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Unit.f175455a;
    }
}
