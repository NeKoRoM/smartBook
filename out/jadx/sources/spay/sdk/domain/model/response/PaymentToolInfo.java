package spay.sdk.domain.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0239x3;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes2.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0019\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006-"}, m150671d2 = {"Lspay/sdk/domain/model/response/PaymentToolInfo;", "Landroid/os/Parcelable;", "productName", "", "paymentId", "", "priorityCard", "", "paymentSourceType", "financialProductId", BankCardViewKt.EXTRA_CARD_NUMBER, "paymentSystemType", "cardLogoUrl", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCardLogoUrl", "()Ljava/lang/String;", "getCardNumber", "getFinancialProductId", "getPaymentId", "()I", "getPaymentSourceType", "getPaymentSystemType", "getPriorityCard", "()Z", "getProductName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentToolInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PaymentToolInfo> CREATOR = new Creator();

    @Nullable
    private final String cardLogoUrl;

    @Nullable
    private final String cardNumber;

    @Nullable
    private final String financialProductId;
    private final int paymentId;

    @NotNull
    private final String paymentSourceType;

    @Nullable
    private final String paymentSystemType;
    private final boolean priorityCard;

    @NotNull
    private final String productName;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<PaymentToolInfo> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PaymentToolInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new PaymentToolInfo(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PaymentToolInfo[] newArray(int i3) {
            return new PaymentToolInfo[i3];
        }
    }

    public PaymentToolInfo(@NotNull String productName, int i3, boolean z2, @NotNull String paymentSourceType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.m151744j(productName, "productName");
        Intrinsics.m151744j(paymentSourceType, "paymentSourceType");
        this.productName = productName;
        this.paymentId = i3;
        this.priorityCard = z2;
        this.paymentSourceType = paymentSourceType;
        this.financialProductId = str;
        this.cardNumber = str2;
        this.paymentSystemType = str3;
        this.cardLogoUrl = str4;
    }

    public /* synthetic */ PaymentToolInfo(String str, int i3, boolean z2, String str2, String str3, String str4, String str5, String str6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i3, z2, str2, (i4 & 16) != 0 ? null : str3, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? null : str5, (i4 & 128) != 0 ? null : str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPaymentId() {
        return this.paymentId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPriorityCard() {
        return this.priorityCard;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentSourceType() {
        return this.paymentSourceType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFinancialProductId() {
        return this.financialProductId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaymentSystemType() {
        return this.paymentSystemType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCardLogoUrl() {
        return this.cardLogoUrl;
    }

    @NotNull
    public final PaymentToolInfo copy(@NotNull String productName, int paymentId, boolean priorityCard, @NotNull String paymentSourceType, @Nullable String financialProductId, @Nullable String cardNumber, @Nullable String paymentSystemType, @Nullable String cardLogoUrl) {
        Intrinsics.m151744j(productName, "productName");
        Intrinsics.m151744j(paymentSourceType, "paymentSourceType");
        return new PaymentToolInfo(productName, paymentId, priorityCard, paymentSourceType, financialProductId, cardNumber, paymentSystemType, cardLogoUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentToolInfo)) {
            return false;
        }
        PaymentToolInfo paymentToolInfo = (PaymentToolInfo) other;
        return Intrinsics.m151739e(this.productName, paymentToolInfo.productName) && this.paymentId == paymentToolInfo.paymentId && this.priorityCard == paymentToolInfo.priorityCard && Intrinsics.m151739e(this.paymentSourceType, paymentToolInfo.paymentSourceType) && Intrinsics.m151739e(this.financialProductId, paymentToolInfo.financialProductId) && Intrinsics.m151739e(this.cardNumber, paymentToolInfo.cardNumber) && Intrinsics.m151739e(this.paymentSystemType, paymentToolInfo.paymentSystemType) && Intrinsics.m151739e(this.cardLogoUrl, paymentToolInfo.cardLogoUrl);
    }

    @Nullable
    public final String getCardLogoUrl() {
        return this.cardLogoUrl;
    }

    @Nullable
    public final String getCardNumber() {
        return this.cardNumber;
    }

    @Nullable
    public final String getFinancialProductId() {
        return this.financialProductId;
    }

    public final int getPaymentId() {
        return this.paymentId;
    }

    @NotNull
    public final String getPaymentSourceType() {
        return this.paymentSourceType;
    }

    @Nullable
    public final String getPaymentSystemType() {
        return this.paymentSystemType;
    }

    public final boolean getPriorityCard() {
        return this.priorityCard;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    public int hashCode() {
        int iHashCode = (this.paymentId + (this.productName.hashCode() * 31)) * 31;
        boolean z2 = this.priorityCard;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iM152a = C0239x3.m152a(this.paymentSourceType, (iHashCode + r2) * 31);
        String str = this.financialProductId;
        int iHashCode2 = (iM152a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cardNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentSystemType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cardLogoUrl;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentToolInfo(productName=");
        sb.append(this.productName);
        sb.append(", paymentId=");
        sb.append(this.paymentId);
        sb.append(", priorityCard=");
        sb.append(this.priorityCard);
        sb.append(", paymentSourceType=");
        sb.append(this.paymentSourceType);
        sb.append(", financialProductId=");
        sb.append(this.financialProductId);
        sb.append(", cardNumber=");
        sb.append(this.cardNumber);
        sb.append(", paymentSystemType=");
        sb.append(this.paymentSystemType);
        sb.append(", cardLogoUrl=");
        return C0245y.m153a(sb, this.cardLogoUrl, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.productName);
        parcel.writeInt(this.paymentId);
        parcel.writeInt(this.priorityCard ? 1 : 0);
        parcel.writeString(this.paymentSourceType);
        parcel.writeString(this.financialProductId);
        parcel.writeString(this.cardNumber);
        parcel.writeString(this.paymentSystemType);
        parcel.writeString(this.cardLogoUrl);
    }
}
