package ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\t\u001a\u00020\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/PaymentMethodBankCardResponse;", "Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/PaymentMethodResponse;", "type", "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "id", "", "saved", "", "title", "cscRequired", "card", "Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/CardInfoResponse;", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;Ljava/lang/String;ZLjava/lang/String;ZLru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/CardInfoResponse;)V", "getCard", "()Lru/yoomoney/sdk/kassa/payments/api/model/paymentmethod/CardInfoResponse;", "getCscRequired", "()Z", "getId", "()Ljava/lang/String;", "getSaved", "getTitle", "getType", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/PaymentMethodTypeNetwork;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentMethodBankCardResponse extends PaymentMethodResponse {

    @Nullable
    private final CardInfoResponse card;
    private final boolean cscRequired;

    @NotNull
    private final String id;
    private final boolean saved;

    @Nullable
    private final String title;

    @NotNull
    private final PaymentMethodTypeNetwork type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentMethodBankCardResponse(@JsonProperty("type") @NotNull PaymentMethodTypeNetwork type, @JsonProperty("id") @NotNull String id, @JsonProperty("saved") boolean z2, @JsonProperty("title") @Nullable String str, @JsonProperty("csc_required") boolean z3, @JsonProperty("card") @Nullable CardInfoResponse cardInfoResponse) {
        super(null);
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(id, "id");
        this.type = type;
        this.id = id;
        this.saved = z2;
        this.title = str;
        this.cscRequired = z3;
        this.card = cardInfoResponse;
    }

    public static /* synthetic */ PaymentMethodBankCardResponse copy$default(PaymentMethodBankCardResponse paymentMethodBankCardResponse, PaymentMethodTypeNetwork paymentMethodTypeNetwork, String str, boolean z2, String str2, boolean z3, CardInfoResponse cardInfoResponse, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            paymentMethodTypeNetwork = paymentMethodBankCardResponse.type;
        }
        if ((i3 & 2) != 0) {
            str = paymentMethodBankCardResponse.id;
        }
        String str3 = str;
        if ((i3 & 4) != 0) {
            z2 = paymentMethodBankCardResponse.saved;
        }
        boolean z4 = z2;
        if ((i3 & 8) != 0) {
            str2 = paymentMethodBankCardResponse.title;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            z3 = paymentMethodBankCardResponse.cscRequired;
        }
        boolean z5 = z3;
        if ((i3 & 32) != 0) {
            cardInfoResponse = paymentMethodBankCardResponse.card;
        }
        return paymentMethodBankCardResponse.copy(paymentMethodTypeNetwork, str3, z4, str4, z5, cardInfoResponse);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentMethodTypeNetwork getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSaved() {
        return this.saved;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCscRequired() {
        return this.cscRequired;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CardInfoResponse getCard() {
        return this.card;
    }

    @NotNull
    public final PaymentMethodBankCardResponse copy(@JsonProperty("type") @NotNull PaymentMethodTypeNetwork type, @JsonProperty("id") @NotNull String id, @JsonProperty("saved") boolean saved, @JsonProperty("title") @Nullable String title, @JsonProperty("csc_required") boolean cscRequired, @JsonProperty("card") @Nullable CardInfoResponse card) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(id, "id");
        return new PaymentMethodBankCardResponse(type, id, saved, title, cscRequired, card);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodBankCardResponse)) {
            return false;
        }
        PaymentMethodBankCardResponse paymentMethodBankCardResponse = (PaymentMethodBankCardResponse) other;
        return this.type == paymentMethodBankCardResponse.type && Intrinsics.m151739e(this.id, paymentMethodBankCardResponse.id) && this.saved == paymentMethodBankCardResponse.saved && Intrinsics.m151739e(this.title, paymentMethodBankCardResponse.title) && this.cscRequired == paymentMethodBankCardResponse.cscRequired && Intrinsics.m151739e(this.card, paymentMethodBankCardResponse.card);
    }

    @Nullable
    public final CardInfoResponse getCard() {
        return this.card;
    }

    @JsonProperty("csc_required")
    public final boolean getCscRequired() {
        return this.cscRequired;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getSaved() {
        return this.saved;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final PaymentMethodTypeNetwork getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iM149a = C0229w3.m149a(this.id, this.type.hashCode() * 31, 31);
        boolean z2 = this.saved;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iM149a + r2) * 31;
        String str = this.title;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z3 = this.cscRequired;
        int i4 = (iHashCode + (z3 ? 1 : z3)) * 31;
        CardInfoResponse cardInfoResponse = this.card;
        return i4 + (cardInfoResponse != null ? cardInfoResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentMethodBankCardResponse(type=" + this.type + ", id=" + this.id + ", saved=" + this.saved + ", title=" + this.title + ", cscRequired=" + this.cscRequired + ", card=" + this.card + ')';
    }
}
