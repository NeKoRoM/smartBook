package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.y */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationVmFactory$create$1$1$2", m151441f = "SberPayConfirmationVmFactory.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
public final class C27068y extends SuspendLambda implements Function1<Continuation<? super AbstractC27056m>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191917l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27066w f191918m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27068y(C27066w c27066w, Continuation continuation) {
        super(1, continuation);
        this.f191918m = c27066w;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27068y(this.f191918m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27068y) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191917l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27066w c27066w = this.f191918m;
            InterfaceC27064u interfaceC27064u = c27066w.f191908d;
            C27066w.b bVar = c27066w.f191909e;
            String str = bVar.f191910a;
            String str2 = bVar.f191911b;
            this.f191917l = 1;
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
