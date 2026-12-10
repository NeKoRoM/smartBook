package ru.yoomoney.sdk.kassa.payments.api.model.tokens;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataGooglePayRequest;", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataRequest;", "type", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "paymentMethodToken", "", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Ljava/lang/String;)V", "getPaymentMethodToken", "()Ljava/lang/String;", "getType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentMethodDataGooglePayRequest extends PaymentMethodDataRequest {

    @NotNull
    private final String paymentMethodToken;

    @NotNull
    private final PaymentMethodTypeNetwork type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentMethodDataGooglePayRequest(@JsonProperty("type") @NotNull PaymentMethodTypeNetwork type, @JsonProperty("payment_method_token") @NotNull String paymentMethodToken) {
        super(null);
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(paymentMethodToken, "paymentMethodToken");
        this.type = type;
        this.paymentMethodToken = paymentMethodToken;
    }

    public static /* synthetic */ PaymentMethodDataGooglePayRequest copy$default(PaymentMethodDataGooglePayRequest paymentMethodDataGooglePayRequest, PaymentMethodTypeNetwork paymentMethodTypeNetwork, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            paymentMethodTypeNetwork = paymentMethodDataGooglePayRequest.type;
        }
        if ((i3 & 2) != 0) {
            str = paymentMethodDataGooglePayRequest.paymentMethodToken;
        }
        return paymentMethodDataGooglePayRequest.copy(paymentMethodTypeNetwork, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentMethodTypeNetwork getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentMethodToken() {
        return this.paymentMethodToken;
    }

    @NotNull
    public final PaymentMethodDataGooglePayRequest copy(@JsonProperty("type") @NotNull PaymentMethodTypeNetwork type, @JsonProperty("payment_method_token") @NotNull String paymentMethodToken) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(paymentMethodToken, "paymentMethodToken");
        return new PaymentMethodDataGooglePayRequest(type, paymentMethodToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodDataGooglePayRequest)) {
            return false;
        }
        PaymentMethodDataGooglePayRequest paymentMethodDataGooglePayRequest = (PaymentMethodDataGooglePayRequest) other;
        return this.type == paymentMethodDataGooglePayRequest.type && Intrinsics.m151739e(this.paymentMethodToken, paymentMethodDataGooglePayRequest.paymentMethodToken);
    }

    @JsonProperty("payment_method_token")
    @NotNull
    public final String getPaymentMethodToken() {
        return this.paymentMethodToken;
    }

    @NotNull
    public final PaymentMethodTypeNetwork getType() {
        return this.type;
    }

    public int hashCode() {
        return this.paymentMethodToken.hashCode() + (this.type.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentMethodDataGooglePayRequest(type=");
        sb.append(this.type);
        sb.append(", paymentMethodToken=");
        return C0245y.m153a(sb, this.paymentMethodToken, ')');
    }
}
