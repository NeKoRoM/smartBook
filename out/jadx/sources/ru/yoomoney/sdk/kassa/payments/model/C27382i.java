package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.JacksonBaseObjectMapperKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.HostParameters;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.i */
/* JADX INFO: loaded from: classes7.dex */
public final class C27382i {
    /* JADX INFO: renamed from: a */
    public static final Config m167031a(String str, HostParameters hostParameters) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(hostParameters, "hostParameters");
        Config config = (Config) JacksonBaseObjectMapperKt.getJacksonBaseObjectMapper().m63231P(str, Config.class);
        if (hostParameters.getIsDevHost()) {
            Intrinsics.m151743i(config, "config");
            return config.copy((1599 & 1) != 0 ? config.yooMoneyLogoUrlLight : null, (1599 & 2) != 0 ? config.yooMoneyLogoUrlDark : null, (1599 & 4) != 0 ? config.paymentMethods : null, (1599 & 8) != 0 ? config.savePaymentMethodOptionTexts : null, (1599 & 16) != 0 ? config.userAgreementUrl : null, (1599 & 32) != 0 ? config.googlePayGateway : null, (1599 & 64) != 0 ? config.yooMoneyApiEndpoint : hostParameters.getHost(), (1599 & 128) != 0 ? config.yooMoneyPaymentAuthorizationApiEndpoint : hostParameters.getPaymentAuthorizationHost(), (1599 & 256) != 0 ? config.yooMoneyAuthApiEndpoint : hostParameters.getAuthHost(), (1599 & 512) != 0 ? config.agentSchemeProviderAgreement : null, (1599 & 1024) != 0 ? config.sberPayParticipants : null);
        }
        Intrinsics.m151743i(config, "{\n        config\n    }");
        return config;
    }
}
