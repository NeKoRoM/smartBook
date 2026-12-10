package spay.sdk.domain.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes12.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0019\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, m150671d2 = {"Lspay/sdk/domain/model/response/ListOfCardsResponseBody;", "Landroid/os/Parcelable;", JsonStorageKeyNames.SESSION_ID_KEY, "", "userInfo", "Lspay/sdk/domain/model/response/UserInfo;", "orderAmount", "Lspay/sdk/domain/model/response/OrderAmount;", "paymentToolInfo", "", "Lspay/sdk/domain/model/response/PaymentToolInfo;", "merchantName", "merchantLogoUrl", "(Ljava/lang/String;Lspay/sdk/domain/model/response/UserInfo;Lspay/sdk/domain/model/response/OrderAmount;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getMerchantLogoUrl", "()Ljava/lang/String;", "getMerchantName", "getOrderAmount", "()Lspay/sdk/domain/model/response/OrderAmount;", "getPaymentToolInfo", "()Ljava/util/List;", "getSessionId", "getUserInfo", "()Lspay/sdk/domain/model/response/UserInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ListOfCardsResponseBody implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ListOfCardsResponseBody> CREATOR = new Creator();

    @Nullable
    private final String merchantLogoUrl;

    @Nullable
    private final String merchantName;

    @Nullable
    private final OrderAmount orderAmount;

    @Nullable
    private final List<PaymentToolInfo> paymentToolInfo;

    @NotNull
    private final String sessionId;

    @NotNull
    private final UserInfo userInfo;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ListOfCardsResponseBody> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ListOfCardsResponseBody createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            String string = parcel.readString();
            UserInfo userInfoCreateFromParcel = UserInfo.CREATOR.createFromParcel(parcel);
            ArrayList arrayList = null;
            OrderAmount orderAmountCreateFromParcel = parcel.readInt() == 0 ? null : OrderAmount.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(PaymentToolInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new ListOfCardsResponseBody(string, userInfoCreateFromParcel, orderAmountCreateFromParcel, arrayList, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ListOfCardsResponseBody[] newArray(int i3) {
            return new ListOfCardsResponseBody[i3];
        }
    }

    public ListOfCardsResponseBody() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ListOfCardsResponseBody(@NotNull String sessionId, @NotNull UserInfo userInfo, @Nullable OrderAmount orderAmount, @Nullable List<PaymentToolInfo> list, @Nullable String str, @Nullable String str2) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(userInfo, "userInfo");
        this.sessionId = sessionId;
        this.userInfo = userInfo;
        this.orderAmount = orderAmount;
        this.paymentToolInfo = list;
        this.merchantName = str;
        this.merchantLogoUrl = str2;
    }

    public /* synthetic */ ListOfCardsResponseBody(String str, UserInfo userInfo, OrderAmount orderAmount, List list, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "-1" : str, (i3 & 2) != 0 ? new UserInfo(null, null, null, 7, null) : userInfo, (i3 & 4) != 0 ? null : orderAmount, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : str2, (i3 & 32) == 0 ? str3 : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListOfCardsResponseBody copy$default(ListOfCardsResponseBody listOfCardsResponseBody, String str, UserInfo userInfo, OrderAmount orderAmount, List list, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = listOfCardsResponseBody.sessionId;
        }
        if ((i3 & 2) != 0) {
            userInfo = listOfCardsResponseBody.userInfo;
        }
        UserInfo userInfo2 = userInfo;
        if ((i3 & 4) != 0) {
            orderAmount = listOfCardsResponseBody.orderAmount;
        }
        OrderAmount orderAmount2 = orderAmount;
        if ((i3 & 8) != 0) {
            list = listOfCardsResponseBody.paymentToolInfo;
        }
        List list2 = list;
        if ((i3 & 16) != 0) {
            str2 = listOfCardsResponseBody.merchantName;
        }
        String str4 = str2;
        if ((i3 & 32) != 0) {
            str3 = listOfCardsResponseBody.merchantLogoUrl;
        }
        return listOfCardsResponseBody.copy(str, userInfo2, orderAmount2, list2, str4, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrderAmount getOrderAmount() {
        return this.orderAmount;
    }

    @Nullable
    public final List<PaymentToolInfo> component4() {
        return this.paymentToolInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    @NotNull
    public final ListOfCardsResponseBody copy(@NotNull String sessionId, @NotNull UserInfo userInfo, @Nullable OrderAmount orderAmount, @Nullable List<PaymentToolInfo> paymentToolInfo, @Nullable String merchantName, @Nullable String merchantLogoUrl) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(userInfo, "userInfo");
        return new ListOfCardsResponseBody(sessionId, userInfo, orderAmount, paymentToolInfo, merchantName, merchantLogoUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListOfCardsResponseBody)) {
            return false;
        }
        ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) other;
        return Intrinsics.m151739e(this.sessionId, listOfCardsResponseBody.sessionId) && Intrinsics.m151739e(this.userInfo, listOfCardsResponseBody.userInfo) && Intrinsics.m151739e(this.orderAmount, listOfCardsResponseBody.orderAmount) && Intrinsics.m151739e(this.paymentToolInfo, listOfCardsResponseBody.paymentToolInfo) && Intrinsics.m151739e(this.merchantName, listOfCardsResponseBody.merchantName) && Intrinsics.m151739e(this.merchantLogoUrl, listOfCardsResponseBody.merchantLogoUrl);
    }

    @Nullable
    public final String getMerchantLogoUrl() {
        return this.merchantLogoUrl;
    }

    @Nullable
    public final String getMerchantName() {
        return this.merchantName;
    }

    @Nullable
    public final OrderAmount getOrderAmount() {
        return this.orderAmount;
    }

    @Nullable
    public final List<PaymentToolInfo> getPaymentToolInfo() {
        return this.paymentToolInfo;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        int iHashCode = (this.userInfo.hashCode() + (this.sessionId.hashCode() * 31)) * 31;
        OrderAmount orderAmount = this.orderAmount;
        int iHashCode2 = (iHashCode + (orderAmount == null ? 0 : orderAmount.hashCode())) * 31;
        List<PaymentToolInfo> list = this.paymentToolInfo;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.merchantName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.merchantLogoUrl;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ListOfCardsResponseBody(sessionId=");
        sb.append(this.sessionId);
        sb.append(", userInfo=");
        sb.append(this.userInfo);
        sb.append(", orderAmount=");
        sb.append(this.orderAmount);
        sb.append(", paymentToolInfo=");
        sb.append(this.paymentToolInfo);
        sb.append(", merchantName=");
        sb.append(this.merchantName);
        sb.append(", merchantLogoUrl=");
        return C0245y.m153a(sb, this.merchantLogoUrl, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.sessionId);
        this.userInfo.writeToParcel(parcel, flags);
        OrderAmount orderAmount = this.orderAmount;
        if (orderAmount == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            orderAmount.writeToParcel(parcel, flags);
        }
        List<PaymentToolInfo> list = this.paymentToolInfo;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<PaymentToolInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        parcel.writeString(this.merchantName);
        parcel.writeString(this.merchantLogoUrl);
    }
}
