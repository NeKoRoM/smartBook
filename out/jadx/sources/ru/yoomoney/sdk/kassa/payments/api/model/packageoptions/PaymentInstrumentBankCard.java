package ru.yoomoney.sdk.kassa.payments.api.model.packageoptions;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u00020\t8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentInstrumentBankCard;", "", "paymentInstrumentId", "", "last4", "first6", "cscRequired", "", "cardType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;)V", "getCardType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;", "getCscRequired", "()Z", "getFirst6", "()Ljava/lang/String;", "getLast4", "getPaymentInstrumentId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentInstrumentBankCard {

    @NotNull
    private final BankCardType cardType;
    private final boolean cscRequired;

    @Nullable
    private final String first6;

    @NotNull
    private final String last4;

    @NotNull
    private final String paymentInstrumentId;

    public PaymentInstrumentBankCard(@JsonProperty("payment_instrument_id") @NotNull String paymentInstrumentId, @JsonProperty("last4") @NotNull String last4, @JsonProperty("first6") @Nullable String str, @JsonProperty("csc_required") boolean z2, @JsonProperty("card_type") @NotNull BankCardType cardType) {
        Intrinsics.m151744j(paymentInstrumentId, "paymentInstrumentId");
        Intrinsics.m151744j(last4, "last4");
        Intrinsics.m151744j(cardType, "cardType");
        this.paymentInstrumentId = paymentInstrumentId;
        this.last4 = last4;
        this.first6 = str;
        this.cscRequired = z2;
        this.cardType = cardType;
    }

    public static /* synthetic */ PaymentInstrumentBankCard copy$default(PaymentInstrumentBankCard paymentInstrumentBankCard, String str, String str2, String str3, boolean z2, BankCardType bankCardType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paymentInstrumentBankCard.paymentInstrumentId;
        }
        if ((i3 & 2) != 0) {
            str2 = paymentInstrumentBankCard.last4;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            str3 = paymentInstrumentBankCard.first6;
        }
        String str5 = str3;
        if ((i3 & 8) != 0) {
            z2 = paymentInstrumentBankCard.cscRequired;
        }
        boolean z3 = z2;
        if ((i3 & 16) != 0) {
            bankCardType = paymentInstrumentBankCard.cardType;
        }
        return paymentInstrumentBankCard.copy(str, str4, str5, z3, bankCardType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLast4() {
        return this.last4;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirst6() {
        return this.first6;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCscRequired() {
        return this.cscRequired;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BankCardType getCardType() {
        return this.cardType;
    }

    @NotNull
    public final PaymentInstrumentBankCard copy(@JsonProperty("payment_instrument_id") @NotNull String paymentInstrumentId, @JsonProperty("last4") @NotNull String last4, @JsonProperty("first6") @Nullable String first6, @JsonProperty("csc_required") boolean cscRequired, @JsonProperty("card_type") @NotNull BankCardType cardType) {
        Intrinsics.m151744j(paymentInstrumentId, "paymentInstrumentId");
        Intrinsics.m151744j(last4, "last4");
        Intrinsics.m151744j(cardType, "cardType");
        return new PaymentInstrumentBankCard(paymentInstrumentId, last4, first6, cscRequired, cardType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentInstrumentBankCard)) {
            return false;
        }
        PaymentInstrumentBankCard paymentInstrumentBankCard = (PaymentInstrumentBankCard) other;
        return Intrinsics.m151739e(this.paymentInstrumentId, paymentInstrumentBankCard.paymentInstrumentId) && Intrinsics.m151739e(this.last4, paymentInstrumentBankCard.last4) && Intrinsics.m151739e(this.first6, paymentInstrumentBankCard.first6) && this.cscRequired == paymentInstrumentBankCard.cscRequired && this.cardType == paymentInstrumentBankCard.cardType;
    }

    @JsonProperty("card_type")
    @NotNull
    public final BankCardType getCardType() {
        return this.cardType;
    }

    @JsonProperty("csc_required")
    public final boolean getCscRequired() {
        return this.cscRequired;
    }

    @Nullable
    public final String getFirst6() {
        return this.first6;
    }

    @NotNull
    public final String getLast4() {
        return this.last4;
    }

    @JsonProperty("payment_instrument_id")
    @NotNull
    public final String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        int iM149a = C0229w3.m149a(this.last4, this.paymentInstrumentId.hashCode() * 31, 31);
        String str = this.first6;
        int iHashCode = (iM149a + (str == null ? 0 : str.hashCode())) * 31;
        boolean z2 = this.cscRequired;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return this.cardType.hashCode() + ((iHashCode + r2) * 31);
    }

    @NotNull
    public String toString() {
        return "PaymentInstrumentBankCard(paymentInstrumentId=" + this.paymentInstrumentId + ", last4=" + this.last4 + ", first6=" + this.first6 + ", cscRequired=" + this.cscRequired + ", cardType=" + this.cardType + ')';
    }
}
