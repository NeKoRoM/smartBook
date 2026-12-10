package p000a;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: a.o3 */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel$checkDevice$1", m151441f = "RedirectActivityViewModel.kt", m151442l = {IronSourceError.ERROR_AD_FORMAT_CAPPED}, m151443m = "invokeSuspend")
public final class C0149o3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f832l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0038d3 f833m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0149o3(C0038d3 c0038d3, Continuation continuation) {
        super(2, continuation);
        this.f833m = c0038d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0149o3(this.f833m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0149o3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f832l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C0008a6 c0008a6 = this.f833m.f267k;
            this.f832l = 1;
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            c0008a6.getClass();
            Object objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, new C0261z5(c0008a6, null), this);
            if (objM158288g != IntrinsicsKt.m151432f()) {
                objM158288g = Unit.f175455a;
            }
            if (objM158288g == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
