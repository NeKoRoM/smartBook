package ru.yoomoney.sdk.kassa.payments.api;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.InstrumentType;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentInstrumentYooMoney;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionBankCard;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionGooglePay;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionSBP;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentOptionSberbank;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Unknown;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C27003b extends JsonDeserializer<PaymentOptionResponse> {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.b$a */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f191762a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f191763b;

        static {
            int[] iArr = new int[PaymentMethodTypeNetwork.values().length];
            try {
                iArr[PaymentMethodTypeNetwork.YOO_MONEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentMethodTypeNetwork.BANK_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentMethodTypeNetwork.SBERBANK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentMethodTypeNetwork.GOOGLE_PAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaymentMethodTypeNetwork.SBP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaymentMethodTypeNetwork.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f191762a = iArr;
            int[] iArr2 = new int[InstrumentType.values().length];
            try {
                iArr2[InstrumentType.WALLET.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InstrumentType.LINKED_BANK_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f191763b = iArr2;
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public final Object deserialize(JsonParser jsonParser, DeserializationContext ctxt) {
        ObjectCodec objectCodecMo62029p;
        Class cls;
        Object objMo62077b;
        String str;
        Intrinsics.m151744j(jsonParser, "jsonParser");
        Intrinsics.m151744j(ctxt, "ctxt");
        TreeNode treeNodeM62036s1 = jsonParser.m62036s1();
        Intrinsics.m151743i(treeNodeM62036s1, "jsonParser.readValueAsTree()");
        JsonNode jsonNode = (JsonNode) treeNodeM62036s1;
        ObjectCodec objectCodecMo62029p2 = jsonParser.mo62029p();
        PaymentMethodTypeNetwork paymentMethodTypeNetwork = (PaymentMethodTypeNetwork) objectCodecMo62029p2.mo62077b(jsonNode.mo63165p("payment_method_type"), PaymentMethodTypeNetwork.class);
        int i3 = paymentMethodTypeNetwork == null ? -1 : a.f191762a[paymentMethodTypeNetwork.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                objMo62077b = objectCodecMo62029p2.mo62077b(jsonNode, PaymentOptionBankCard.class);
                str = "codec.treeToValue(node, …tionBankCard::class.java)";
            } else if (i3 == 3) {
                objMo62077b = objectCodecMo62029p2.mo62077b(jsonNode, PaymentOptionSberbank.class);
                str = "codec.treeToValue(node, …tionSberbank::class.java)";
            } else if (i3 == 4) {
                objMo62077b = objectCodecMo62029p2.mo62077b(jsonNode, PaymentOptionGooglePay.class);
                str = "codec.treeToValue(node, …ionGooglePay::class.java)";
            } else {
                if (i3 != 5) {
                    return Unknown.INSTANCE;
                }
                objMo62077b = objectCodecMo62029p2.mo62077b(jsonNode, PaymentOptionSBP.class);
                str = "codec.treeToValue(node, …entOptionSBP::class.java)";
            }
            Intrinsics.m151743i(objMo62077b, str);
            return (PaymentOptionResponse) objMo62077b;
        }
        if (!jsonNode.mo63167u("instrument_type")) {
            Object objMo62077b2 = jsonParser.mo62029p().mo62077b(jsonNode, PaymentInstrumentYooMoney.AbstractYooMoneyWallet.class);
            Intrinsics.m151743i(objMo62077b2, "{\n            jsonParser…et::class.java)\n        }");
            return (PaymentOptionResponse) objMo62077b2;
        }
        InstrumentType instrumentType = (InstrumentType) jsonParser.mo62029p().mo62077b(jsonNode.mo63165p("instrument_type"), InstrumentType.class);
        int i4 = instrumentType != null ? a.f191763b[instrumentType.ordinal()] : -1;
        if (i4 == 1) {
            objectCodecMo62029p = jsonParser.mo62029p();
            cls = PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyWallet.class;
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            objectCodecMo62029p = jsonParser.mo62029p();
            cls = PaymentInstrumentYooMoney.PaymentInstrumentYooMoneyLinkedBankCard.class;
        }
        PaymentInstrumentYooMoney paymentInstrumentYooMoney = (PaymentInstrumentYooMoney) objectCodecMo62029p.mo62077b(jsonNode, cls);
        Intrinsics.m151743i(paymentInstrumentYooMoney, "{\n            val instru…}\n            }\n        }");
        return paymentInstrumentYooMoney;
    }
}
