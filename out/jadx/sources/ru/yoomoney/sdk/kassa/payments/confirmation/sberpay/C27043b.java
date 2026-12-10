package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.b */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationBusinessLogic$whenFailed$1$2", m151441f = "SberPayConfirmationBusinessLogic.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST}, m151443m = "invokeSuspend")
public final class C27043b extends SuspendLambda implements Function1<Continuation<? super AbstractC27056m>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191832l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27055l f191833m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27043b(C27055l c27055l, Continuation continuation) {
        super(1, continuation);
        this.f191833m = c27055l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27043b(this.f191833m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27043b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191832l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27055l c27055l = this.f191833m;
            InterfaceC27064u interfaceC27064u = c27055l.f191855f;
            String str = c27055l.f191856g;
            String str2 = c27055l.f191857h;
            this.f191832l = 1;
            obj = interfaceC27064u.mo166934b(str, str2, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
