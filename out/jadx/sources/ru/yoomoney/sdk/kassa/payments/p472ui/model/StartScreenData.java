package ru.yoomoney.sdk.kassa.payments.p472ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "Landroid/os/Parcelable;", "()V", "BaseScreenData", "SBPConfirmationData", "SberPayConfirmationData", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData$BaseScreenData;", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData$SBPConfirmationData;", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData$SberPayConfirmationData;", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class StartScreenData implements Parcelable {

    /* JADX INFO: loaded from: classes11.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData$BaseScreenData;", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "paymentMethodType", "", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "paymentMethodId", "", "(Ljava/util/Set;Ljava/lang/String;)V", "getPaymentMethodId", "()Ljava/lang/String;", "getPaymentMethodType", "()Ljava/util/Set;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class BaseScreenData extends StartScreenData {

        @NotNull
        public static final Parcelable.Creator<BaseScreenData> CREATOR = new Creator();

        @Nullable
        private final String paymentMethodId;

        @NotNull
        private final Set<PaymentMethodType> paymentMethodType;

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<BaseScreenData> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final BaseScreenData createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet.add(PaymentMethodType.valueOf(parcel.readString()));
                }
                return new BaseScreenData(linkedHashSet, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public final BaseScreenData[] newArray(int i3) {
                return new BaseScreenData[i3];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public BaseScreenData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BaseScreenData(@NotNull Set<? extends PaymentMethodType> paymentMethodType, @Nullable String str) {
            super(null);
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            this.paymentMethodType = paymentMethodType;
            this.paymentMethodId = str;
        }

        public /* synthetic */ BaseScreenData(Set set, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? SetsKt.m151242e() : set, (i3 & 2) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BaseScreenData copy$default(BaseScreenData baseScreenData, Set set, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                set = baseScreenData.paymentMethodType;
            }
            if ((i3 & 2) != 0) {
                str = baseScreenData.paymentMethodId;
            }
            return baseScreenData.copy(set, str);
        }

        @NotNull
        public final Set<PaymentMethodType> component1() {
            return this.paymentMethodType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPaymentMethodId() {
            return this.paymentMethodId;
        }

        @NotNull
        public final BaseScreenData copy(@NotNull Set<? extends PaymentMethodType> paymentMethodType, @Nullable String paymentMethodId) {
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            return new BaseScreenData(paymentMethodType, paymentMethodId);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BaseScreenData)) {
                return false;
            }
            BaseScreenData baseScreenData = (BaseScreenData) other;
            return Intrinsics.m151739e(this.paymentMethodType, baseScreenData.paymentMethodType) && Intrinsics.m151739e(this.paymentMethodId, baseScreenData.paymentMethodId);
        }

        @Nullable
        public final String getPaymentMethodId() {
            return this.paymentMethodId;
        }

        @NotNull
        public final Set<PaymentMethodType> getPaymentMethodType() {
            return this.paymentMethodType;
        }

        public int hashCode() {
            int iHashCode = this.paymentMethodType.hashCode() * 31;
            String str = this.paymentMethodId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("BaseScreenData(paymentMethodType=");
            sb.append(this.paymentMethodType);
            sb.append(", paymentMethodId=");
            return C0245y.m153a(sb, this.paymentMethodId, ')');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            Set<PaymentMethodType> set = this.paymentMethodType;
            parcel.writeInt(set.size());
            Iterator<PaymentMethodType> it = set.iterator();
            while (it.hasNext()) {
                parcel.writeString(it.next().name());
            }
            parcel.writeString(this.paymentMethodId);
        }
    }

    @Parcelize
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData$SBPConfirmationData;", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "confirmationData", "", "(Ljava/lang/String;)V", "getConfirmationData", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class SBPConfirmationData extends StartScreenData {

        @NotNull
        public static final Parcelable.Creator<SBPConfirmationData> CREATOR = new Creator();

        @NotNull
        private final String confirmationData;

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<SBPConfirmationData> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SBPConfirmationData createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                return new SBPConfirmationData(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SBPConfirmationData[] newArray(int i3) {
                return new SBPConfirmationData[i3];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SBPConfirmationData(@NotNull String confirmationData) {
            super(null);
            Intrinsics.m151744j(confirmationData, "confirmationData");
            this.confirmationData = confirmationData;
        }

        public static /* synthetic */ SBPConfirmationData copy$default(SBPConfirmationData sBPConfirmationData, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = sBPConfirmationData.confirmationData;
            }
            return sBPConfirmationData.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConfirmationData() {
            return this.confirmationData;
        }

        @NotNull
        public final SBPConfirmationData copy(@NotNull String confirmationData) {
            Intrinsics.m151744j(confirmationData, "confirmationData");
            return new SBPConfirmationData(confirmationData);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SBPConfirmationData) && Intrinsics.m151739e(this.confirmationData, ((SBPConfirmationData) other).confirmationData);
        }

        @NotNull
        public final String getConfirmationData() {
            return this.confirmationData;
        }

        public int hashCode() {
            return this.confirmationData.hashCode();
        }

        @NotNull
        public String toString() {
            return C0245y.m153a(new StringBuilder("SBPConfirmationData(confirmationData="), this.confirmationData, ')');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeString(this.confirmationData);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData$SberPayConfirmationData;", "Lru/yoomoney/sdk/kassa/payments/ui/model/StartScreenData;", "confirmationData", "", "shopId", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfirmationData", "()Ljava/lang/String;", "getShopId", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class SberPayConfirmationData extends StartScreenData {

        @NotNull
        public static final Parcelable.Creator<SberPayConfirmationData> CREATOR = new Creator();

        @NotNull
        private final String confirmationData;

        @NotNull
        private final String shopId;

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<SberPayConfirmationData> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SberPayConfirmationData createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                return new SberPayConfirmationData(parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            public final SberPayConfirmationData[] newArray(int i3) {
                return new SberPayConfirmationData[i3];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SberPayConfirmationData(@NotNull String confirmationData, @NotNull String shopId) {
            super(null);
            Intrinsics.m151744j(confirmationData, "confirmationData");
            Intrinsics.m151744j(shopId, "shopId");
            this.confirmationData = confirmationData;
            this.shopId = shopId;
        }

        public static /* synthetic */ SberPayConfirmationData copy$default(SberPayConfirmationData sberPayConfirmationData, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = sberPayConfirmationData.confirmationData;
            }
            if ((i3 & 2) != 0) {
                str2 = sberPayConfirmationData.shopId;
            }
            return sberPayConfirmationData.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConfirmationData() {
            return this.confirmationData;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShopId() {
            return this.shopId;
        }

        @NotNull
        public final SberPayConfirmationData copy(@NotNull String confirmationData, @NotNull String shopId) {
            Intrinsics.m151744j(confirmationData, "confirmationData");
            Intrinsics.m151744j(shopId, "shopId");
            return new SberPayConfirmationData(confirmationData, shopId);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SberPayConfirmationData)) {
                return false;
            }
            SberPayConfirmationData sberPayConfirmationData = (SberPayConfirmationData) other;
            return Intrinsics.m151739e(this.confirmationData, sberPayConfirmationData.confirmationData) && Intrinsics.m151739e(this.shopId, sberPayConfirmationData.shopId);
        }

        @NotNull
        public final String getConfirmationData() {
            return this.confirmationData;
        }

        @NotNull
        public final String getShopId() {
            return this.shopId;
        }

        public int hashCode() {
            return this.shopId.hashCode() + (this.confirmationData.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("SberPayConfirmationData(confirmationData=");
            sb.append(this.confirmationData);
            sb.append(", shopId=");
            return C0245y.m153a(sb, this.shopId, ')');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeString(this.confirmationData);
            parcel.writeString(this.shopId);
        }
    }

    private StartScreenData() {
    }

    public /* synthetic */ StartScreenData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
