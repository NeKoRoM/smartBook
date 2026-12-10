package ru.yoomoney.sdk.kassa.payments.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod.PaymentMethodDeserializer;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod.PaymentMethodResponse;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"jacksonBaseObjectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "getJacksonBaseObjectMapper", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class JacksonBaseObjectMapperKt {

    @NotNull
    private static final ObjectMapper jacksonBaseObjectMapper;

    static {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.m63240Y(JsonInclude.Include.NON_NULL);
        objectMapper.m63218C(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE);
        objectMapper.m63260u(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.m64863g(PaymentOptionResponse.class, new C27003b());
        simpleModule.m64863g(PaymentMethodResponse.class, new PaymentMethodDeserializer());
        objectMapper.m63234S(simpleModule);
        jacksonBaseObjectMapper = ExtensionsKt.m65718d(objectMapper);
    }

    @NotNull
    public static final ObjectMapper getJacksonBaseObjectMapper() {
        return jacksonBaseObjectMapper;
    }
}
