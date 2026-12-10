package spay.sdk.domain.model;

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

/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001f"}, m150671d2 = {"Lspay/sdk/domain/model/PaymentModel;", "Landroid/os/Parcelable;", "authorization", "", "orderId", "paymentToken", "merchantLogin", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthorization", "()Ljava/lang/String;", "getMerchantLogin", "getOrderId", "getPaymentToken", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PaymentModel> CREATOR = new Creator();

    @NotNull
    private final String authorization;

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final String orderId;

    @NotNull
    private final String paymentToken;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<PaymentModel> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PaymentModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new PaymentModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PaymentModel[] newArray(int i3) {
            return new PaymentModel[i3];
        }
    }

    public PaymentModel(@NotNull String authorization, @NotNull String orderId, @NotNull String paymentToken, @Nullable String str) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(orderId, "orderId");
        Intrinsics.m151744j(paymentToken, "paymentToken");
        this.authorization = authorization;
        this.orderId = orderId;
        this.paymentToken = paymentToken;
        this.merchantLogin = str;
    }

    public /* synthetic */ PaymentModel(String str, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i3 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ PaymentModel copy$default(PaymentModel paymentModel, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paymentModel.authorization;
        }
        if ((i3 & 2) != 0) {
            str2 = paymentModel.orderId;
        }
        if ((i3 & 4) != 0) {
            str3 = paymentModel.paymentToken;
        }
        if ((i3 & 8) != 0) {
            str4 = paymentModel.merchantLogin;
        }
        return paymentModel.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthorization() {
        return this.authorization;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    public final PaymentModel copy(@NotNull String authorization, @NotNull String orderId, @NotNull String paymentToken, @Nullable String merchantLogin) {
        Intrinsics.m151744j(authorization, "authorization");
        Intrinsics.m151744j(orderId, "orderId");
        Intrinsics.m151744j(paymentToken, "paymentToken");
        return new PaymentModel(authorization, orderId, paymentToken, merchantLogin);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentModel)) {
            return false;
        }
        PaymentModel paymentModel = (PaymentModel) other;
        return Intrinsics.m151739e(this.authorization, paymentModel.authorization) && Intrinsics.m151739e(this.orderId, paymentModel.orderId) && Intrinsics.m151739e(this.paymentToken, paymentModel.paymentToken) && Intrinsics.m151739e(this.merchantLogin, paymentModel.merchantLogin);
    }

    @NotNull
    public final String getAuthorization() {
        return this.authorization;
    }

    @Nullable
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    public int hashCode() {
        int iM152a = C0239x3.m152a(this.paymentToken, C0239x3.m152a(this.orderId, this.authorization.hashCode() * 31));
        String str = this.merchantLogin;
        return iM152a + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentModel(authorization=");
        sb.append(this.authorization);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", paymentToken=");
        sb.append(this.paymentToken);
        sb.append(", merchantLogin=");
        return C0245y.m153a(sb, this.merchantLogin, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.authorization);
        parcel.writeString(this.orderId);
        parcel.writeString(this.paymentToken);
        parcel.writeString(this.merchantLogin);
    }
}
