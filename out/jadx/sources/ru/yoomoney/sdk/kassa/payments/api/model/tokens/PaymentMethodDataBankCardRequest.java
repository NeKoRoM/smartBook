package ru.yoomoney.sdk.kassa.payments.api.model.tokens;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataBankCardRequest;", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/PaymentMethodDataRequest;", "type", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "card", "Lru/yoomoney/sdk/kassa/payments/api/model/tokens/CardRequest;", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Lru/yoomoney/sdk/kassa/payments/api/model/tokens/CardRequest;)V", "getCard", "()Lru/yoomoney/sdk/kassa/payments/api/model/tokens/CardRequest;", "getType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentMethodDataBankCardRequest extends PaymentMethodDataRequest {

    @Nullable
    private final CardRequest card;

    @NotNull
    private final PaymentMethodTypeNetwork type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentMethodDataBankCardRequest(@JsonProperty("type") @NotNull PaymentMethodTypeNetwork type, @JsonProperty("card") @Nullable CardRequest cardRequest) {
        super(null);
        Intrinsics.m151744j(type, "type");
        this.type = type;
        this.card = cardRequest;
    }

    public static /* synthetic */ PaymentMethodDataBankCardRequest copy$default(PaymentMethodDataBankCardRequest paymentMethodDataBankCardRequest, PaymentMethodTypeNetwork paymentMethodTypeNetwork, CardRequest cardRequest, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            paymentMethodTypeNetwork = paymentMethodDataBankCardRequest.type;
        }
        if ((i3 & 2) != 0) {
            cardRequest = paymentMethodDataBankCardRequest.card;
        }
        return paymentMethodDataBankCardRequest.copy(paymentMethodTypeNetwork, cardRequest);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentMethodTypeNetwork getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CardRequest getCard() {
        return this.card;
    }

    @NotNull
    public final PaymentMethodDataBankCardRequest copy(@JsonProperty("type") @NotNull PaymentMethodTypeNetwork type, @JsonProperty("card") @Nullable CardRequest card) {
        Intrinsics.m151744j(type, "type");
        return new PaymentMethodDataBankCardRequest(type, card);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodDataBankCardRequest)) {
            return false;
        }
        PaymentMethodDataBankCardRequest paymentMethodDataBankCardRequest = (PaymentMethodDataBankCardRequest) other;
        return this.type == paymentMethodDataBankCardRequest.type && Intrinsics.m151739e(this.card, paymentMethodDataBankCardRequest.card);
    }

    @Nullable
    public final CardRequest getCard() {
        return this.card;
    }

    @NotNull
    public final PaymentMethodTypeNetwork getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        CardRequest cardRequest = this.card;
        return iHashCode + (cardRequest == null ? 0 : cardRequest.hashCode());
    }

    @NotNull
    public String toString() {
        return "PaymentMethodDataBankCardRequest(type=" + this.type + ", card=" + this.card + ')';
    }
}
