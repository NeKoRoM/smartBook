package ru.yoomoney.sdk.kassa.payments.checkoutParameters;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: loaded from: classes11.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\u0019\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006/"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavedBankCardPaymentParameters;", "Landroid/os/Parcelable;", "amount", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "title", "", "subtitle", "clientApplicationKey", "shopId", "paymentMethodId", "savePaymentMethod", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavePaymentMethod;", "gatewayId", "(Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavePaymentMethod;Ljava/lang/String;)V", "getAmount", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "getClientApplicationKey", "()Ljava/lang/String;", "getGatewayId", "getPaymentMethodId", "getSavePaymentMethod", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavePaymentMethod;", "getShopId", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class SavedBankCardPaymentParameters implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SavedBankCardPaymentParameters> CREATOR = new C27019a();

    @Keep
    @NotNull
    private final Amount amount;

    @Keep
    @NotNull
    private final String clientApplicationKey;

    @Keep
    @Nullable
    private final String gatewayId;

    @Keep
    @NotNull
    private final String paymentMethodId;

    @Keep
    @NotNull
    private final SavePaymentMethod savePaymentMethod;

    @Keep
    @NotNull
    private final String shopId;

    @Keep
    @NotNull
    private final String subtitle;

    @Keep
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavedBankCardPaymentParameters$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C27019a implements Parcelable.Creator<SavedBankCardPaymentParameters> {
        @Override // android.os.Parcelable.Creator
        public final SavedBankCardPaymentParameters createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new SavedBankCardPaymentParameters(Amount.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), SavePaymentMethod.valueOf(parcel.readString()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final SavedBankCardPaymentParameters[] newArray(int i3) {
            return new SavedBankCardPaymentParameters[i3];
        }
    }

    @Keep
    public SavedBankCardPaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull String paymentMethodId, @NotNull SavePaymentMethod savePaymentMethod, @Nullable String str) {
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(paymentMethodId, "paymentMethodId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        this.amount = amount;
        this.title = title;
        this.subtitle = subtitle;
        this.clientApplicationKey = clientApplicationKey;
        this.shopId = shopId;
        this.paymentMethodId = paymentMethodId;
        this.savePaymentMethod = savePaymentMethod;
        this.gatewayId = str;
    }

    public /* synthetic */ SavedBankCardPaymentParameters(Amount amount, String str, String str2, String str3, String str4, String str5, SavePaymentMethod savePaymentMethod, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(amount, str, str2, str3, str4, str5, savePaymentMethod, (i3 & 128) != 0 ? null : str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientApplicationKey() {
        return this.clientApplicationKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SavePaymentMethod getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGatewayId() {
        return this.gatewayId;
    }

    @NotNull
    public final SavedBankCardPaymentParameters copy(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull String paymentMethodId, @NotNull SavePaymentMethod savePaymentMethod, @Nullable String gatewayId) {
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(paymentMethodId, "paymentMethodId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        return new SavedBankCardPaymentParameters(amount, title, subtitle, clientApplicationKey, shopId, paymentMethodId, savePaymentMethod, gatewayId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedBankCardPaymentParameters)) {
            return false;
        }
        SavedBankCardPaymentParameters savedBankCardPaymentParameters = (SavedBankCardPaymentParameters) other;
        return Intrinsics.m151739e(this.amount, savedBankCardPaymentParameters.amount) && Intrinsics.m151739e(this.title, savedBankCardPaymentParameters.title) && Intrinsics.m151739e(this.subtitle, savedBankCardPaymentParameters.subtitle) && Intrinsics.m151739e(this.clientApplicationKey, savedBankCardPaymentParameters.clientApplicationKey) && Intrinsics.m151739e(this.shopId, savedBankCardPaymentParameters.shopId) && Intrinsics.m151739e(this.paymentMethodId, savedBankCardPaymentParameters.paymentMethodId) && this.savePaymentMethod == savedBankCardPaymentParameters.savePaymentMethod && Intrinsics.m151739e(this.gatewayId, savedBankCardPaymentParameters.gatewayId);
    }

    @NotNull
    public final Amount getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getClientApplicationKey() {
        return this.clientApplicationKey;
    }

    @Nullable
    public final String getGatewayId() {
        return this.gatewayId;
    }

    @NotNull
    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    @NotNull
    public final SavePaymentMethod getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    @NotNull
    public final String getShopId() {
        return this.shopId;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = (this.savePaymentMethod.hashCode() + C0229w3.m149a(this.paymentMethodId, C0229w3.m149a(this.shopId, C0229w3.m149a(this.clientApplicationKey, C0229w3.m149a(this.subtitle, C0229w3.m149a(this.title, this.amount.hashCode() * 31, 31), 31), 31), 31), 31)) * 31;
        String str = this.gatewayId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SavedBankCardPaymentParameters(amount=");
        sb.append(this.amount);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", clientApplicationKey=");
        sb.append(this.clientApplicationKey);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(", paymentMethodId=");
        sb.append(this.paymentMethodId);
        sb.append(", savePaymentMethod=");
        sb.append(this.savePaymentMethod);
        sb.append(", gatewayId=");
        return C0245y.m153a(sb, this.gatewayId, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        this.amount.writeToParcel(parcel, flags);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.clientApplicationKey);
        parcel.writeString(this.shopId);
        parcel.writeString(this.paymentMethodId);
        parcel.writeString(this.savePaymentMethod.name());
        parcel.writeString(this.gatewayId);
    }
}
