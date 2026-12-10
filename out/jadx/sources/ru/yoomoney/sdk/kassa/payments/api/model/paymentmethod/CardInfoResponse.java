package ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.BankCardType;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/CardInfoResponse;", "", "first6", "", "last4", BankCardViewKt.EXTRA_EXPIRY_YEAR, BankCardViewKt.EXTRA_EXPIRY_MONTH, "cardType", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;", "source", "Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/BankCardSourceResponse;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/BankCardSourceResponse;)V", "getCardType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/BankCardType;", "getExpiryMonth", "()Ljava/lang/String;", "getExpiryYear", "getFirst6", "getLast4", "getSource", "()Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/BankCardSourceResponse;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class CardInfoResponse {

    @NotNull
    private final BankCardType cardType;

    @NotNull
    private final String expiryMonth;

    @NotNull
    private final String expiryYear;

    @Nullable
    private final String first6;

    @NotNull
    private final String last4;

    @Nullable
    private final BankCardSourceResponse source;

    public CardInfoResponse(@JsonProperty("first6") @Nullable String str, @JsonProperty("last4") @NotNull String last4, @JsonProperty("expiry_year") @NotNull String expiryYear, @JsonProperty("expiry_month") @NotNull String expiryMonth, @JsonProperty("card_type") @NotNull BankCardType cardType, @JsonProperty("source") @Nullable BankCardSourceResponse bankCardSourceResponse) {
        Intrinsics.m151744j(last4, "last4");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(cardType, "cardType");
        this.first6 = str;
        this.last4 = last4;
        this.expiryYear = expiryYear;
        this.expiryMonth = expiryMonth;
        this.cardType = cardType;
        this.source = bankCardSourceResponse;
    }

    public static /* synthetic */ CardInfoResponse copy$default(CardInfoResponse cardInfoResponse, String str, String str2, String str3, String str4, BankCardType bankCardType, BankCardSourceResponse bankCardSourceResponse, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cardInfoResponse.first6;
        }
        if ((i3 & 2) != 0) {
            str2 = cardInfoResponse.last4;
        }
        String str5 = str2;
        if ((i3 & 4) != 0) {
            str3 = cardInfoResponse.expiryYear;
        }
        String str6 = str3;
        if ((i3 & 8) != 0) {
            str4 = cardInfoResponse.expiryMonth;
        }
        String str7 = str4;
        if ((i3 & 16) != 0) {
            bankCardType = cardInfoResponse.cardType;
        }
        BankCardType bankCardType2 = bankCardType;
        if ((i3 & 32) != 0) {
            bankCardSourceResponse = cardInfoResponse.source;
        }
        return cardInfoResponse.copy(str, str5, str6, str7, bankCardType2, bankCardSourceResponse);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirst6() {
        return this.first6;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLast4() {
        return this.last4;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpiryYear() {
        return this.expiryYear;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BankCardType getCardType() {
        return this.cardType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BankCardSourceResponse getSource() {
        return this.source;
    }

    @NotNull
    public final CardInfoResponse copy(@JsonProperty("first6") @Nullable String first6, @JsonProperty("last4") @NotNull String last4, @JsonProperty("expiry_year") @NotNull String expiryYear, @JsonProperty("expiry_month") @NotNull String expiryMonth, @JsonProperty("card_type") @NotNull BankCardType cardType, @JsonProperty("source") @Nullable BankCardSourceResponse source) {
        Intrinsics.m151744j(last4, "last4");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(cardType, "cardType");
        return new CardInfoResponse(first6, last4, expiryYear, expiryMonth, cardType, source);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInfoResponse)) {
            return false;
        }
        CardInfoResponse cardInfoResponse = (CardInfoResponse) other;
        return Intrinsics.m151739e(this.first6, cardInfoResponse.first6) && Intrinsics.m151739e(this.last4, cardInfoResponse.last4) && Intrinsics.m151739e(this.expiryYear, cardInfoResponse.expiryYear) && Intrinsics.m151739e(this.expiryMonth, cardInfoResponse.expiryMonth) && this.cardType == cardInfoResponse.cardType && this.source == cardInfoResponse.source;
    }

    @JsonProperty("card_type")
    @NotNull
    public final BankCardType getCardType() {
        return this.cardType;
    }

    @JsonProperty("expiry_month")
    @NotNull
    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    @JsonProperty("expiry_year")
    @NotNull
    public final String getExpiryYear() {
        return this.expiryYear;
    }

    @Nullable
    public final String getFirst6() {
        return this.first6;
    }

    @NotNull
    public final String getLast4() {
        return this.last4;
    }

    @Nullable
    public final BankCardSourceResponse getSource() {
        return this.source;
    }

    public int hashCode() {
        String str = this.first6;
        int iHashCode = (this.cardType.hashCode() + C0229w3.m149a(this.expiryMonth, C0229w3.m149a(this.expiryYear, C0229w3.m149a(this.last4, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31)) * 31;
        BankCardSourceResponse bankCardSourceResponse = this.source;
        return iHashCode + (bankCardSourceResponse != null ? bankCardSourceResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardInfoResponse(first6=" + this.first6 + ", last4=" + this.last4 + ", expiryYear=" + this.expiryYear + ", expiryMonth=" + this.expiryMonth + ", cardType=" + this.cardType + ", source=" + this.source + ')';
    }
}
