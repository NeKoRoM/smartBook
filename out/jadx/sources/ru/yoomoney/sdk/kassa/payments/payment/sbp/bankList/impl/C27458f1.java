package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.p400io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Segment;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27009e;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.PaymentDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.sbp.SbpBankInfo;
import ru.yoomoney.sdk.kassa.payments.api.model.sbp.SbpBanksResponse;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27398g;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.C27505a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.PrioritySbpBank;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model.PrioritySbpBanksConfig;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.f1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C27458f1 implements InterfaceC27455e1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27009e f192955a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27004c f192956b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.f1$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListRepositoryImpl", m151441f = "BankListRepository.kt", m151442l = {69}, m151443m = "getPaymentStatus-gIAlu-s")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f192957l;

        /* JADX INFO: renamed from: n */
        public int f192959n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192957l = obj;
            this.f192959n |= Integer.MIN_VALUE;
            Object objMo167062b = C27458f1.this.mo167062b(null, this);
            return objMo167062b == IntrinsicsKt.m151432f() ? objMo167062b : Result.m150684a(objMo167062b);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.f1$b */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListRepositoryImpl", m151441f = "BankListRepository.kt", m151442l = {59}, m151443m = "getPriorityBanks-gIAlu-s")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f192960l;

        /* JADX INFO: renamed from: n */
        public int f192962n;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192960l = obj;
            this.f192962n |= Integer.MIN_VALUE;
            Object objMo167063c = C27458f1.this.mo167063c(null, this);
            return objMo167063c == IntrinsicsKt.m151432f() ? objMo167063c : Result.m150684a(objMo167063c);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.f1$c */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListRepositoryImpl$getPriorityBanks$2", m151441f = "BankListRepository.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends PrioritySbpBank>>>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f192963l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Context f192964m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation continuation) {
            super(2, continuation);
            this.f192964m = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            c cVar = new c(this.f192964m, continuation);
            cVar.f192963l = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM150685b;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            Context context = this.f192964m;
            try {
                Result.Companion companion = Result.INSTANCE;
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.f191461p);
                Intrinsics.m151743i(inputStreamOpenRawResource, "context.resources.openRa…bp_priority_banks_config)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), Segment.SIZE);
                try {
                    String strM151523e = TextStreamsKt.m151523e(bufferedReader);
                    CloseableKt.m151481a(bufferedReader, null);
                    objM150685b = Result.m150685b(((PrioritySbpBanksConfig) JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper().m63231P(strM151523e, PrioritySbpBanksConfig.class)).getBanks());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th3));
            }
            return Result.m150684a(objM150685b);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.f1$d */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListRepositoryImpl", m151441f = "BankListRepository.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "getSbpBanks-gIAlu-s")
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f192965l;

        /* JADX INFO: renamed from: n */
        public int f192967n;

        public d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f192965l = obj;
            this.f192967n |= Integer.MIN_VALUE;
            Object objMo167061a = C27458f1.this.mo167061a(null, this);
            return objMo167061a == IntrinsicsKt.m151432f() ? objMo167061a : Result.m150684a(objMo167061a);
        }
    }

    public C27458f1(InterfaceC27009e sbpApi, InterfaceC27004c paymentsApi) {
        Intrinsics.m151744j(sbpApi, "sbpApi");
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        this.f192955a = sbpApi;
        this.f192956b = paymentsApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27455e1
    /* JADX INFO: renamed from: a */
    public final Object mo167061a(String str, Continuation continuation) {
        d dVar;
        Object objM166922a;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.f192967n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.f192967n = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f192965l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dVar.f192967n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27009e interfaceC27009e = this.f192955a;
            dVar.f192967n = 1;
            objM166922a = interfaceC27009e.m166922a(str, dVar);
            if (objM166922a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166922a = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166922a);
        if (thM150688e != null) {
            return Result.m150685b(ResultKt.m150694a(thM150688e));
        }
        List<SbpBankInfo> banks = ((SbpBanksResponse) objM166922a).getBanks();
        Intrinsics.m151744j(banks, "<this>");
        List<SbpBankInfo> list = banks;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (SbpBankInfo sbpBankInfo : list) {
            arrayList.add(new C27505a(sbpBankInfo.getMemberId(), sbpBankInfo.getNameRus(), sbpBankInfo.getNameEng(), sbpBankInfo.getDeeplink()));
        }
        return Result.m150685b(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27455e1
    /* JADX INFO: renamed from: b */
    public final Object mo167062b(String str, Continuation continuation) {
        a aVar;
        Object objM166907a;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f192959n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f192959n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f192957l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f192959n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27004c interfaceC27004c = this.f192956b;
            aVar.f192959n = 1;
            objM166907a = interfaceC27004c.m166907a(str, aVar);
            if (objM166907a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166907a = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166907a);
        return Result.m150685b(thM150688e == null ? C27398g.m167039a((PaymentDetailsResponse) objM166907a) : ResultKt.m150694a(thM150688e));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27455e1
    /* JADX INFO: renamed from: c */
    public final Object mo167063c(Context context, Continuation continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f192962n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f192962n = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM158288g = bVar.f192960l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f192962n;
        if (i4 == 0) {
            ResultKt.m150695b(objM158288g);
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            c cVar = new c(context, null);
            bVar.f192962n = 1;
            objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, cVar, bVar);
            if (objM158288g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM158288g);
        }
        return ((Result) objM158288g).getValue();
    }
}
