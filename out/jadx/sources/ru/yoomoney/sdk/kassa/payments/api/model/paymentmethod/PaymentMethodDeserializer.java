package ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/PaymentMethodDeserializer;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/PaymentMethodResponse;", "()V", "deserialize", "jsonParser", "Lcom/fasterxml/jackson/core/JsonParser;", "deserializationContext", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PaymentMethodDeserializer extends JsonDeserializer<PaymentMethodResponse> {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentMethodTypeNetwork.values().length];
            try {
                iArr[PaymentMethodTypeNetwork.BANK_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    @NotNull
    public PaymentMethodResponse deserialize(@NotNull JsonParser jsonParser, @Nullable DeserializationContext deserializationContext) {
        Intrinsics.m151744j(jsonParser, "jsonParser");
        TreeNode treeNodeM62036s1 = jsonParser.m62036s1();
        Intrinsics.m151743i(treeNodeM62036s1, "jsonParser.readValueAsTree()");
        JsonNode jsonNode = (JsonNode) treeNodeM62036s1;
        ObjectCodec objectCodecMo62029p = jsonParser.mo62029p();
        PaymentMethodTypeNetwork paymentMethodTypeNetwork = (PaymentMethodTypeNetwork) objectCodecMo62029p.mo62077b(jsonNode.mo63165p("type"), PaymentMethodTypeNetwork.class);
        if ((paymentMethodTypeNetwork == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paymentMethodTypeNetwork.ordinal()]) != 1) {
            return Unknown.INSTANCE;
        }
        Object objMo62077b = objectCodecMo62029p.mo62077b(jsonNode, PaymentMethodBankCardResponse.class);
        Intrinsics.m151743i(objMo62077b, "codec.treeToValue(node, …CardResponse::class.java)");
        return (PaymentMethodResponse) objMo62077b;
    }
}
