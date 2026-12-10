package com.kursx.smartbook.store.p223vm;

import com.google.gson.Gson;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.server.response.PaymentResponse;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.store.SendPaymentToken;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.vm.StoreViewModel$createPayment$1", m151441f = "StoreViewModel.kt", m151442l = {86}, m151443m = "invokeSuspend")
final class StoreViewModel$createPayment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f119462l;

    /* JADX INFO: renamed from: m */
    int f119463m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ StoreViewModel f119464n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f119465o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f119466p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PaymentMethodType f119467q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function1 f119468r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function1 f119469s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreViewModel$createPayment$1(StoreViewModel storeViewModel, String str, String str2, PaymentMethodType paymentMethodType, Function1 function1, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.f119464n = storeViewModel;
        this.f119465o = str;
        this.f119466p = str2;
        this.f119467q = paymentMethodType;
        this.f119468r = function1;
        this.f119469s = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StoreViewModel$createPayment$1(this.f119464n, this.f119465o, this.f119466p, this.f119467q, this.f119468r, this.f119469s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StoreViewModel$createPayment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119463m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            HashMap mapM109590T = this.f119464n.m109590T();
            mapM109590T.put(this.f119465o, "prepared");
            Preferences preferences = this.f119464n.prefs;
            SBKey.YOO_KASSA_TOKENS yoo_kassa_tokens = SBKey.YOO_KASSA_TOKENS.f112739c;
            String strM87090v = new Gson().m87090v(mapM109590T);
            Intrinsics.m151743i(strM87090v, "toJson(...)");
            preferences.m104931C(yoo_kassa_tokens, strM87090v);
            SendPaymentToken sendPaymentToken = this.f119464n.sendPaymentToken;
            String str = this.f119465o;
            String str2 = this.f119466p;
            PaymentMethodType paymentMethodType = this.f119467q;
            this.f119462l = mapM109590T;
            this.f119463m = 1;
            Object objMo2346z = sendPaymentToken.mo2346z(str, str2, paymentMethodType, this);
            if (objMo2346z == objF) {
                return objF;
            }
            map = mapM109590T;
            obj = objMo2346z;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (HashMap) this.f119462l;
            ResultKt.m150695b(obj);
        }
        Object value = ((Result) obj).getValue();
        String str3 = this.f119465o;
        StoreViewModel storeViewModel = this.f119464n;
        PaymentMethodType paymentMethodType2 = this.f119467q;
        Function1 function1 = this.f119468r;
        if (Result.m150691i(value)) {
            PaymentResponse paymentResponse = (PaymentResponse) value;
            map.put(str3, paymentResponse.getStatus());
            Preferences preferences2 = storeViewModel.prefs;
            SBKey.YOO_KASSA_TOKENS yoo_kassa_tokens2 = SBKey.YOO_KASSA_TOKENS.f112739c;
            String strM87090v2 = new Gson().m87090v(map);
            Intrinsics.m151743i(strM87090v2, "toJson(...)");
            preferences2.m104931C(yoo_kassa_tokens2, strM87090v2);
            storeViewModel.analytics.mo101014a("YOO_RESULT", TuplesKt.m150704a("type", paymentMethodType2.name()));
            function1.invoke(paymentResponse);
        }
        String str4 = this.f119465o;
        PaymentMethodType paymentMethodType3 = this.f119467q;
        String str5 = this.f119466p;
        Function1 function2 = this.f119469s;
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                map.put(str4, "http_exception");
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, paymentMethodType3.name() + StringUtils.COMMA + str4 + StringUtils.COMMA + str5), null, 2, null);
            } else if (thM150688e instanceof IOException) {
                map.put(str4, "io_exception");
                thM150688e.printStackTrace();
            } else {
                map.put(str4, "exception");
                LoggerKt.m108356c(thM150688e, null, 2, null);
            }
            function2.invoke(thM150688e);
        }
        return Unit.f175455a;
    }
}
