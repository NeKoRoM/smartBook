package ru.yoomoney.sdk.kassa.payments.api.model.tokens;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/tokens/CardRequest;", "", "number", "", BankCardViewKt.EXTRA_EXPIRY_YEAR, BankCardViewKt.EXTRA_EXPIRY_MONTH, "csc", "cardType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardType", "()Ljava/lang/String;", "getCsc", "getExpiryMonth", "getExpiryYear", "getNumber", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class CardRequest {

    @Nullable
    private final String cardType;

    @NotNull
    private final String csc;

    @NotNull
    private final String expiryMonth;

    @NotNull
    private final String expiryYear;

    @NotNull
    private final String number;

    public CardRequest(@JsonProperty("number") @NotNull String number, @JsonProperty("expiry_year") @NotNull String expiryYear, @JsonProperty("expiry_month") @NotNull String expiryMonth, @JsonProperty("csc") @NotNull String csc, @JsonProperty("cardholder") @Nullable String str) {
        Intrinsics.m151744j(number, "number");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(csc, "csc");
        this.number = number;
        this.expiryYear = expiryYear;
        this.expiryMonth = expiryMonth;
        this.csc = csc;
        this.cardType = str;
    }

    public static /* synthetic */ CardRequest copy$default(CardRequest cardRequest, String str, String str2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cardRequest.number;
        }
        if ((i3 & 2) != 0) {
            str2 = cardRequest.expiryYear;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            str3 = cardRequest.expiryMonth;
        }
        String str7 = str3;
        if ((i3 & 8) != 0) {
            str4 = cardRequest.csc;
        }
        String str8 = str4;
        if ((i3 & 16) != 0) {
            str5 = cardRequest.cardType;
        }
        return cardRequest.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpiryYear() {
        return this.expiryYear;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCsc() {
        return this.csc;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCardType() {
        return this.cardType;
    }

    @NotNull
    public final CardRequest copy(@JsonProperty("number") @NotNull String number, @JsonProperty("expiry_year") @NotNull String expiryYear, @JsonProperty("expiry_month") @NotNull String expiryMonth, @JsonProperty("csc") @NotNull String csc, @JsonProperty("cardholder") @Nullable String cardType) {
        Intrinsics.m151744j(number, "number");
        Intrinsics.m151744j(expiryYear, "expiryYear");
        Intrinsics.m151744j(expiryMonth, "expiryMonth");
        Intrinsics.m151744j(csc, "csc");
        return new CardRequest(number, expiryYear, expiryMonth, csc, cardType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRequest)) {
            return false;
        }
        CardRequest cardRequest = (CardRequest) other;
        return Intrinsics.m151739e(this.number, cardRequest.number) && Intrinsics.m151739e(this.expiryYear, cardRequest.expiryYear) && Intrinsics.m151739e(this.expiryMonth, cardRequest.expiryMonth) && Intrinsics.m151739e(this.csc, cardRequest.csc) && Intrinsics.m151739e(this.cardType, cardRequest.cardType);
    }

    @Nullable
    public final String getCardType() {
        return this.cardType;
    }

    @NotNull
    public final String getCsc() {
        return this.csc;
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

    @NotNull
    public final String getNumber() {
        return this.number;
    }

    public int hashCode() {
        int iM149a = C0229w3.m149a(this.csc, C0229w3.m149a(this.expiryMonth, C0229w3.m149a(this.expiryYear, this.number.hashCode() * 31, 31), 31), 31);
        String str = this.cardType;
        return iM149a + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("CardRequest(number=");
        sb.append(this.number);
        sb.append(", expiryYear=");
        sb.append(this.expiryYear);
        sb.append(", expiryMonth=");
        sb.append(this.expiryMonth);
        sb.append(", csc=");
        sb.append(this.csc);
        sb.append(", cardType=");
        return C0245y.m153a(sb, this.cardType, ')');
    }
}
