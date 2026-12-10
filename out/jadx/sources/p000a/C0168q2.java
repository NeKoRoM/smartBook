package p000a;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import spay.sdk.domain.model.FakeBankAuthData;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.SessionIdResponseBody;

/* JADX INFO: renamed from: a.q2 */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.FakeBankAuthBottomSheetViewModel$sendAuthData$1", m151441f = "FakeBankAuthBottomSheetViewModel.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
public final class C0168q2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f921l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0088i2 f922m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0168q2(C0088i2 c0088i2, Continuation continuation) {
        super(2, continuation);
        this.f922m = c0088i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0168q2(this.f922m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0168q2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f921l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C0174q8 c0174q8 = this.f922m.f479h;
            this.f921l = 1;
            Dispatchers.m158454b();
            ContentResponse contentResponseMo83e = c0174q8.f960a.mo83e();
            obj = contentResponseMo83e != null ? (SessionIdResponseBody) contentResponseMo83e.getContent() : null;
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        SessionIdResponseBody sessionIdResponseBody = (SessionIdResponseBody) obj;
        this.f922m.f480i.setValue(new FakeBankAuthData(Boxing.m151433a(true), sessionIdResponseBody != null ? sessionIdResponseBody.getState() : null, sessionIdResponseBody != null ? sessionIdResponseBody.getNonce() : null, "E9604229-C3CC-D584-070A-DE59D36A78C3", null, null, 48, null));
        return Unit.f175455a;
    }
}
