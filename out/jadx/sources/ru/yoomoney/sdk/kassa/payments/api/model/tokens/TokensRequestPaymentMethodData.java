package ru.yoomoney.sdk.kassa.payments.api.model.tokens;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010 \u001a\u00020\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J^\u0010#\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u00020\u000b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\r\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006*"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentMethodData;", "", "amount", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", YooMoneyAuth.KEY_TMX_SESSION_ID, "", "confirmation", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/ConfirmationRequest;", "savePaymentMethod", "", "paymentMethodData", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataRequest;", "merchantCustomerId", "savePaymentInstrument", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/ConfirmationRequest;Ljava/lang/Boolean;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataRequest;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAmount", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "getConfirmation", "()Lru/yoomoney/sdk/kassa/payments/api/model/tokens/ConfirmationRequest;", "getMerchantCustomerId", "()Ljava/lang/String;", "getPaymentMethodData", "()Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataRequest;", "getSavePaymentInstrument", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSavePaymentMethod", "getTmxSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/ConfirmationRequest;Ljava/lang/Boolean;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataRequest;Ljava/lang/String;Ljava/lang/Boolean;)Lru/yoomoney/sdk/kassa/payments/api/model/tokens/TokensRequestPaymentMethodData;", "equals", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class TokensRequestPaymentMethodData {

    @Nullable
    private final Amount amount;

    @Nullable
    private final ConfirmationRequest confirmation;

    @Nullable
    private final String merchantCustomerId;

    @NotNull
    private final PaymentMethodDataRequest paymentMethodData;

    @Nullable
    private final Boolean savePaymentInstrument;

    @Nullable
    private final Boolean savePaymentMethod;

    @NotNull
    private final String tmxSessionId;

    public TokensRequestPaymentMethodData(@JsonProperty("amount") @Nullable Amount amount, @JsonProperty("tmx_session_id") @NotNull String tmxSessionId, @JsonProperty("confirmation") @Nullable ConfirmationRequest confirmationRequest, @JsonProperty("save_payment_method") @Nullable Boolean bool, @JsonProperty("payment_method_data") @NotNull PaymentMethodDataRequest paymentMethodData, @JsonProperty("merchant_customer_id") @Nullable String str, @JsonProperty("save_payment_instrument") @Nullable Boolean bool2) {
        Intrinsics.m151744j(tmxSessionId, "tmxSessionId");
        Intrinsics.m151744j(paymentMethodData, "paymentMethodData");
        this.amount = amount;
        this.tmxSessionId = tmxSessionId;
        this.confirmation = confirmationRequest;
        this.savePaymentMethod = bool;
        this.paymentMethodData = paymentMethodData;
        this.merchantCustomerId = str;
        this.savePaymentInstrument = bool2;
    }

    public static /* synthetic */ TokensRequestPaymentMethodData copy$default(TokensRequestPaymentMethodData tokensRequestPaymentMethodData, Amount amount, String str, ConfirmationRequest confirmationRequest, Boolean bool, PaymentMethodDataRequest paymentMethodDataRequest, String str2, Boolean bool2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            amount = tokensRequestPaymentMethodData.amount;
        }
        if ((i3 & 2) != 0) {
            str = tokensRequestPaymentMethodData.tmxSessionId;
        }
        String str3 = str;
        if ((i3 & 4) != 0) {
            confirmationRequest = tokensRequestPaymentMethodData.confirmation;
        }
        ConfirmationRequest confirmationRequest2 = confirmationRequest;
        if ((i3 & 8) != 0) {
            bool = tokensRequestPaymentMethodData.savePaymentMethod;
        }
        Boolean bool3 = bool;
        if ((i3 & 16) != 0) {
            paymentMethodDataRequest = tokensRequestPaymentMethodData.paymentMethodData;
        }
        PaymentMethodDataRequest paymentMethodDataRequest2 = paymentMethodDataRequest;
        if ((i3 & 32) != 0) {
            str2 = tokensRequestPaymentMethodData.merchantCustomerId;
        }
        String str4 = str2;
        if ((i3 & 64) != 0) {
            bool2 = tokensRequestPaymentMethodData.savePaymentInstrument;
        }
        return tokensRequestPaymentMethodData.copy(amount, str3, confirmationRequest2, bool3, paymentMethodDataRequest2, str4, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConfirmationRequest getConfirmation() {
        return this.confirmation;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaymentMethodDataRequest getPaymentMethodData() {
        return this.paymentMethodData;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMerchantCustomerId() {
        return this.merchantCustomerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @NotNull
    public final TokensRequestPaymentMethodData copy(@JsonProperty("amount") @Nullable Amount amount, @JsonProperty("tmx_session_id") @NotNull String tmxSessionId, @JsonProperty("confirmation") @Nullable ConfirmationRequest confirmation, @JsonProperty("save_payment_method") @Nullable Boolean savePaymentMethod, @JsonProperty("payment_method_data") @NotNull PaymentMethodDataRequest paymentMethodData, @JsonProperty("merchant_customer_id") @Nullable String merchantCustomerId, @JsonProperty("save_payment_instrument") @Nullable Boolean savePaymentInstrument) {
        Intrinsics.m151744j(tmxSessionId, "tmxSessionId");
        Intrinsics.m151744j(paymentMethodData, "paymentMethodData");
        return new TokensRequestPaymentMethodData(amount, tmxSessionId, confirmation, savePaymentMethod, paymentMethodData, merchantCustomerId, savePaymentInstrument);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokensRequestPaymentMethodData)) {
            return false;
        }
        TokensRequestPaymentMethodData tokensRequestPaymentMethodData = (TokensRequestPaymentMethodData) other;
        return Intrinsics.m151739e(this.amount, tokensRequestPaymentMethodData.amount) && Intrinsics.m151739e(this.tmxSessionId, tokensRequestPaymentMethodData.tmxSessionId) && Intrinsics.m151739e(this.confirmation, tokensRequestPaymentMethodData.confirmation) && Intrinsics.m151739e(this.savePaymentMethod, tokensRequestPaymentMethodData.savePaymentMethod) && Intrinsics.m151739e(this.paymentMethodData, tokensRequestPaymentMethodData.paymentMethodData) && Intrinsics.m151739e(this.merchantCustomerId, tokensRequestPaymentMethodData.merchantCustomerId) && Intrinsics.m151739e(this.savePaymentInstrument, tokensRequestPaymentMethodData.savePaymentInstrument);
    }

    @Nullable
    public final Amount getAmount() {
        return this.amount;
    }

    @Nullable
    public final ConfirmationRequest getConfirmation() {
        return this.confirmation;
    }

    @JsonProperty("merchant_customer_id")
    @Nullable
    public final String getMerchantCustomerId() {
        return this.merchantCustomerId;
    }

    @JsonProperty("payment_method_data")
    @NotNull
    public final PaymentMethodDataRequest getPaymentMethodData() {
        return this.paymentMethodData;
    }

    @JsonProperty("save_payment_instrument")
    @Nullable
    public final Boolean getSavePaymentInstrument() {
        return this.savePaymentInstrument;
    }

    @JsonProperty("save_payment_method")
    @Nullable
    public final Boolean getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    @JsonProperty("tmx_session_id")
    @NotNull
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    public int hashCode() {
        Amount amount = this.amount;
        int iM149a = C0229w3.m149a(this.tmxSessionId, (amount == null ? 0 : amount.hashCode()) * 31, 31);
        ConfirmationRequest confirmationRequest = this.confirmation;
        int iHashCode = (iM149a + (confirmationRequest == null ? 0 : confirmationRequest.hashCode())) * 31;
        Boolean bool = this.savePaymentMethod;
        int iHashCode2 = (this.paymentMethodData.hashCode() + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        String str = this.merchantCustomerId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.savePaymentInstrument;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokensRequestPaymentMethodData(amount=" + this.amount + ", tmxSessionId=" + this.tmxSessionId + ", confirmation=" + this.confirmation + ", savePaymentMethod=" + this.savePaymentMethod + ", paymentMethodData=" + this.paymentMethodData + ", merchantCustomerId=" + this.merchantCustomerId + ", savePaymentInstrument=" + this.savePaymentInstrument + ')';
    }
}
