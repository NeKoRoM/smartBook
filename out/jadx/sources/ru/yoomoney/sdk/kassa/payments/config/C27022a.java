package ru.yoomoney.sdk.kassa.payments.config;

import android.content.SharedPreferences;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.api.config.InterfaceC27007c;
import ru.yoomoney.sdk.kassa.payments.api.model.config.GetConfigResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.config.PaymentMethods;
import ru.yoomoney.sdk.kassa.payments.api.model.config.SavePaymentMethodOptionTextsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.config.SberPayParticipantsResponse;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.HostParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27339q;
import ru.yoomoney.sdk.kassa.payments.model.C27382i;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;
import ru.yoomoney.sdk.kassa.payments.model.Config;
import ru.yoomoney.sdk.kassa.payments.model.ConfigPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.SavePaymentMethodOptionTexts;
import ru.yoomoney.sdk.kassa.payments.model.SberPayParticipants;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.config.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C27022a implements InterfaceC27026e {

    /* JADX INFO: renamed from: a */
    public final HostParameters f191781a;

    /* JADX INFO: renamed from: b */
    public final Config f191782b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27007c f191783c;

    /* JADX INFO: renamed from: d */
    public final SharedPreferences f191784d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC27339q f191785e;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.config.a$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.config.ApiConfigRepository", m151441f = "ApiConfigRepository.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "loadConfig-IoAF18A")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27022a f191786l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f191787m;

        /* JADX INFO: renamed from: o */
        public int f191789o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JsonProcessingException {
            this.f191787m = obj;
            this.f191789o |= Integer.MIN_VALUE;
            Object objMo166925a = C27022a.this.mo166925a(this);
            return objMo166925a == IntrinsicsKt.m151432f() ? objMo166925a : Result.m150684a(objMo166925a);
        }
    }

    public C27022a(HostParameters hostParameters, Config getDefaultConfig, InterfaceC27007c configRequestApi, SharedPreferences sp, InterfaceC27339q errorReporter) {
        Intrinsics.m151744j(hostParameters, "hostParameters");
        Intrinsics.m151744j(getDefaultConfig, "getDefaultConfig");
        Intrinsics.m151744j(configRequestApi, "configRequestApi");
        Intrinsics.m151744j(sp, "sp");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        this.f191781a = hostParameters;
        this.f191782b = getDefaultConfig;
        this.f191783c = configRequestApi;
        this.f191784d = sp;
        this.f191785e = errorReporter;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0205  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e
    /* JADX INFO: renamed from: a */
    public final Object mo166925a(Continuation continuation) throws JsonProcessingException {
        a aVar;
        Object objM166916a;
        C27022a c27022a;
        Config configM167031a;
        SberPayParticipants sberPayParticipants;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f191789o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f191789o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f191787m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f191789o;
        String str = "en";
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27007c interfaceC27007c = this.f191783c;
            String it = Locale.getDefault().getLanguage();
            if (Intrinsics.m151739e(it, "ru")) {
                Intrinsics.m151743i(it, "it");
            } else {
                it = "en";
            }
            aVar.f191786l = this;
            aVar.f191789o = 1;
            objM166916a = interfaceC27007c.m166916a(it, aVar);
            if (objM166916a == objF) {
                return objF;
            }
            c27022a = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27022a = aVar.f191786l;
            ResultKt.m150695b(obj);
            objM166916a = ((Result) obj).getValue();
        }
        if (Result.m150691i(objM166916a)) {
            GetConfigResponse getConfigResponse = (GetConfigResponse) objM166916a;
            Intrinsics.m151744j(getConfigResponse, "<this>");
            String yooMoneyLogoUrlLight = getConfigResponse.getConfig().getYooMoneyLogoUrlLight();
            String yooMoneyLogoUrlDark = getConfigResponse.getConfig().getYooMoneyLogoUrlDark();
            List<PaymentMethods> paymentMethods = getConfigResponse.getConfig().getPaymentMethods();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(paymentMethods, 10));
            for (PaymentMethods paymentMethods2 : paymentMethods) {
                Intrinsics.m151744j(paymentMethods2, "<this>");
                arrayList.add(new ConfigPaymentOption(paymentMethods2.getMethod(), paymentMethods2.getTitle(), paymentMethods2.getIconUrl()));
            }
            SavePaymentMethodOptionTextsResponse savePaymentMethodOptionTexts = getConfigResponse.getConfig().getSavePaymentMethodOptionTexts();
            Intrinsics.m151744j(savePaymentMethodOptionTexts, "<this>");
            SavePaymentMethodOptionTexts savePaymentMethodOptionTexts2 = new SavePaymentMethodOptionTexts(savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOnSubtitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOffBindOnSubtitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnBindOnSubtitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnBindOffSubtitle(), savePaymentMethodOptionTexts.getMessageRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOffBindOnSubtitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOnText(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOffTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnBindOffText(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOffBindOnText(), savePaymentMethodOptionTexts.getScreenRecurrentOnSberpayTitle(), savePaymentMethodOptionTexts.getScreenRecurrentOnSberpayText(), savePaymentMethodOptionTexts.getMessageRecurrentOnSBPTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnSBPTitle(), savePaymentMethodOptionTexts.getMessageRecurrentOnSberPayTitle(), savePaymentMethodOptionTexts.getSwitchRecurrentOnSberPayTitle());
            String userAgreementUrl = getConfigResponse.getConfig().getUserAgreementUrl();
            String googlePayGateway = getConfigResponse.getConfig().getGooglePayGateway();
            String yooMoneyApiEndpoint = getConfigResponse.getConfig().getYooMoneyApiEndpoint();
            String yooMoneyPaymentAuthorizationApiEndpoint = getConfigResponse.getConfig().getYooMoneyPaymentAuthorizationApiEndpoint();
            String yooMoneyAuthApiEndpoint = getConfigResponse.getConfig().getYooMoneyAuthApiEndpoint();
            Map<String, String> agentSchemeProviderAgreement = getConfigResponse.getConfig().getAgentSchemeProviderAgreement();
            SberPayParticipantsResponse sberPayParticipants2 = getConfigResponse.getConfig().getSberPayParticipants();
            if (sberPayParticipants2 != null) {
                Intrinsics.m151744j(sberPayParticipants2, "<this>");
                sberPayParticipants = new SberPayParticipants(sberPayParticipants2.isOnlyForParticipants(), sberPayParticipants2.getIds());
            } else {
                sberPayParticipants = null;
            }
            Config config = new Config(yooMoneyLogoUrlLight, yooMoneyLogoUrlDark, arrayList, savePaymentMethodOptionTexts2, userAgreementUrl, googlePayGateway, yooMoneyApiEndpoint, yooMoneyPaymentAuthorizationApiEndpoint, yooMoneyAuthApiEndpoint, agentSchemeProviderAgreement, sberPayParticipants);
            SharedPreferences.Editor editorEdit = c27022a.f191784d.edit();
            StringBuilder sb = new StringBuilder("config_");
            String it2 = Locale.getDefault().getLanguage();
            if (Intrinsics.m151739e(it2, "ru")) {
                Intrinsics.m151743i(it2, "it");
            } else {
                it2 = "en";
            }
            sb.append(it2);
            String string = sb.toString();
            Intrinsics.m151744j(config, "<this>");
            String toJsonObject = JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper().m63244c0(config);
            Intrinsics.m151743i(toJsonObject, "toJsonObject");
            editorEdit.putString(string, toJsonObject).apply();
        }
        Result.Companion companion = Result.INSTANCE;
        SharedPreferences sharedPreferences = c27022a.f191784d;
        StringBuilder sb2 = new StringBuilder("config_");
        String it3 = Locale.getDefault().getLanguage();
        if (Intrinsics.m151739e(it3, "ru")) {
            Intrinsics.m151743i(it3, "it");
            str = it3;
        }
        sb2.append(str);
        String string2 = sharedPreferences.getString(sb2.toString(), null);
        if (string2 != null) {
            try {
                configM167031a = C27382i.m167031a(string2, c27022a.f191781a);
            } catch (Throwable th) {
                c27022a.f191785e.mo167027a(new C27404o0(th));
                configM167031a = c27022a.f191782b;
            }
            if (configM167031a == null) {
                configM167031a = c27022a.f191782b;
            }
        } else {
            configM167031a = c27022a.f191782b;
        }
        return Result.m150685b(configM167031a);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e
    /* JADX INFO: renamed from: a */
    public final Config mo166926a() {
        Config configM167031a;
        SharedPreferences sharedPreferences = this.f191784d;
        StringBuilder sb = new StringBuilder("config_");
        String it = Locale.getDefault().getLanguage();
        if (Intrinsics.m151739e(it, "ru")) {
            Intrinsics.m151743i(it, "it");
        } else {
            it = "en";
        }
        sb.append(it);
        String string = sharedPreferences.getString(sb.toString(), null);
        if (string != null) {
            try {
                configM167031a = C27382i.m167031a(string, this.f191781a);
            } catch (Throwable th) {
                this.f191785e.mo167027a(new C27404o0(th));
                configM167031a = this.f191782b;
            }
            if (configM167031a != null) {
                return configM167031a;
            }
        }
        return this.f191782b;
    }
}
