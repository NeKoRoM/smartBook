package ru.yoomoney.sdk.kassa.payments.checkoutParameters;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.json.mediationsdk.metadata.C13781a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.utils.C27874i;

/* JADX INFO: loaded from: classes3.dex */
@Parcelize
@Keep
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0012HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u009b\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u00106\u001a\u000207HÖ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u000207HÖ\u0001J\t\u0010=\u001a\u00020\u0005HÖ\u0001J\u0019\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u000207HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006C"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentParameters;", "Landroid/os/Parcelable;", "amount", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "title", "", "subtitle", "clientApplicationKey", "shopId", "savePaymentMethod", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavePaymentMethod;", "paymentMethodTypes", "", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "gatewayId", "customReturnUrl", "userPhoneNumber", "googlePayParameters", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/GooglePayParameters;", "authCenterClientId", "customerId", "(Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavePaymentMethod;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/GooglePayParameters;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/Amount;", "getAuthCenterClientId", "()Ljava/lang/String;", "getClientApplicationKey", "getCustomReturnUrl", "getCustomerId", "getGatewayId", "getGooglePayParameters", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/GooglePayParameters;", "getPaymentMethodTypes", "()Ljava/util/Set;", "getSavePaymentMethod", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/SavePaymentMethod;", "getShopId", "getSubtitle", "getTitle", "getUserPhoneNumber", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class PaymentParameters implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PaymentParameters> CREATOR = new C27018a();

    @Keep
    @NotNull
    private final Amount amount;

    @Keep
    @Nullable
    private final String authCenterClientId;

    @Keep
    @NotNull
    private final String clientApplicationKey;

    @Keep
    @Nullable
    private final String customReturnUrl;

    @Keep
    @Nullable
    private final String customerId;

    @Keep
    @Nullable
    private final String gatewayId;

    @Keep
    @NotNull
    private final GooglePayParameters googlePayParameters;

    @Keep
    @NotNull
    private final Set<PaymentMethodType> paymentMethodTypes;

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

    @Keep
    @Nullable
    private final String userPhoneNumber;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C27018a implements Parcelable.Creator<PaymentParameters> {
        @Override // android.os.Parcelable.Creator
        public final PaymentParameters createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            Amount amountCreateFromParcel = Amount.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            SavePaymentMethod savePaymentMethodValueOf = SavePaymentMethod.valueOf(parcel.readString());
            int i3 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
            int i4 = 0;
            while (true) {
                String string5 = parcel.readString();
                if (i4 == i3) {
                    return new PaymentParameters(amountCreateFromParcel, string, string2, string3, string4, savePaymentMethodValueOf, linkedHashSet, string5, parcel.readString(), parcel.readString(), GooglePayParameters.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
                }
                linkedHashSet.add(PaymentMethodType.valueOf(string5));
                i4++;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final PaymentParameters[] newArray(int i3) {
            return new PaymentParameters[i3];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, null, null, null, null, null, null, null, 8128, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, null, null, null, null, null, null, 8064, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String str) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, str, null, null, null, null, null, 7936, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String str, @Nullable String str2) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, str, str2, null, null, null, null, 7680, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, str, str2, str3, null, null, null, 7168, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull GooglePayParameters googlePayParameters) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, str, str2, str3, googlePayParameters, null, null, 6144, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
        Intrinsics.m151744j(googlePayParameters, "googlePayParameters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull GooglePayParameters googlePayParameters, @Nullable String str4) {
        this(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, str, str2, str3, googlePayParameters, str4, null, 4096, null);
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
        Intrinsics.m151744j(googlePayParameters, "googlePayParameters");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @Keep
    public PaymentParameters(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull GooglePayParameters googlePayParameters, @Nullable String str4, @Nullable String str5) {
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
        Intrinsics.m151744j(googlePayParameters, "googlePayParameters");
        this.amount = amount;
        this.title = title;
        this.subtitle = subtitle;
        this.clientApplicationKey = clientApplicationKey;
        this.shopId = shopId;
        this.savePaymentMethod = savePaymentMethod;
        this.paymentMethodTypes = paymentMethodTypes;
        this.gatewayId = str;
        this.customReturnUrl = str2;
        this.userPhoneNumber = str3;
        this.googlePayParameters = googlePayParameters;
        this.authCenterClientId = str4;
        this.customerId = str5;
    }

    public /* synthetic */ PaymentParameters(Amount amount, String str, String str2, String str3, String str4, SavePaymentMethod savePaymentMethod, Set set, String str5, String str6, String str7, GooglePayParameters googlePayParameters, String str8, String str9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(amount, str, str2, str3, str4, savePaymentMethod, (i3 & 64) != 0 ? C27874i.m167200a() : set, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : str6, (i3 & 512) != 0 ? null : str7, (i3 & 1024) != 0 ? new GooglePayParameters(null, 1, null) : googlePayParameters, (i3 & C13781a.f101803n) != 0 ? null : str8, (i3 & 4096) != 0 ? null : str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUserPhoneNumber() {
        return this.userPhoneNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final GooglePayParameters getGooglePayParameters() {
        return this.googlePayParameters;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAuthCenterClientId() {
        return this.authCenterClientId;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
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
    public final SavePaymentMethod getSavePaymentMethod() {
        return this.savePaymentMethod;
    }

    @NotNull
    public final Set<PaymentMethodType> component7() {
        return this.paymentMethodTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGatewayId() {
        return this.gatewayId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCustomReturnUrl() {
        return this.customReturnUrl;
    }

    @NotNull
    public final PaymentParameters copy(@NotNull Amount amount, @NotNull String title, @NotNull String subtitle, @NotNull String clientApplicationKey, @NotNull String shopId, @NotNull SavePaymentMethod savePaymentMethod, @NotNull Set<? extends PaymentMethodType> paymentMethodTypes, @Nullable String gatewayId, @Nullable String customReturnUrl, @Nullable String userPhoneNumber, @NotNull GooglePayParameters googlePayParameters, @Nullable String authCenterClientId, @Nullable String customerId) {
        Intrinsics.m151744j(amount, "amount");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(subtitle, "subtitle");
        Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(savePaymentMethod, "savePaymentMethod");
        Intrinsics.m151744j(paymentMethodTypes, "paymentMethodTypes");
        Intrinsics.m151744j(googlePayParameters, "googlePayParameters");
        return new PaymentParameters(amount, title, subtitle, clientApplicationKey, shopId, savePaymentMethod, paymentMethodTypes, gatewayId, customReturnUrl, userPhoneNumber, googlePayParameters, authCenterClientId, customerId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentParameters)) {
            return false;
        }
        PaymentParameters paymentParameters = (PaymentParameters) other;
        return Intrinsics.m151739e(this.amount, paymentParameters.amount) && Intrinsics.m151739e(this.title, paymentParameters.title) && Intrinsics.m151739e(this.subtitle, paymentParameters.subtitle) && Intrinsics.m151739e(this.clientApplicationKey, paymentParameters.clientApplicationKey) && Intrinsics.m151739e(this.shopId, paymentParameters.shopId) && this.savePaymentMethod == paymentParameters.savePaymentMethod && Intrinsics.m151739e(this.paymentMethodTypes, paymentParameters.paymentMethodTypes) && Intrinsics.m151739e(this.gatewayId, paymentParameters.gatewayId) && Intrinsics.m151739e(this.customReturnUrl, paymentParameters.customReturnUrl) && Intrinsics.m151739e(this.userPhoneNumber, paymentParameters.userPhoneNumber) && Intrinsics.m151739e(this.googlePayParameters, paymentParameters.googlePayParameters) && Intrinsics.m151739e(this.authCenterClientId, paymentParameters.authCenterClientId) && Intrinsics.m151739e(this.customerId, paymentParameters.customerId);
    }

    @NotNull
    public final Amount getAmount() {
        return this.amount;
    }

    @Nullable
    public final String getAuthCenterClientId() {
        return this.authCenterClientId;
    }

    @NotNull
    public final String getClientApplicationKey() {
        return this.clientApplicationKey;
    }

    @Nullable
    public final String getCustomReturnUrl() {
        return this.customReturnUrl;
    }

    @Nullable
    public final String getCustomerId() {
        return this.customerId;
    }

    @Nullable
    public final String getGatewayId() {
        return this.gatewayId;
    }

    @NotNull
    public final GooglePayParameters getGooglePayParameters() {
        return this.googlePayParameters;
    }

    @NotNull
    public final Set<PaymentMethodType> getPaymentMethodTypes() {
        return this.paymentMethodTypes;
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

    @Nullable
    public final String getUserPhoneNumber() {
        return this.userPhoneNumber;
    }

    public int hashCode() {
        int iHashCode = (this.paymentMethodTypes.hashCode() + ((this.savePaymentMethod.hashCode() + C0229w3.m149a(this.shopId, C0229w3.m149a(this.clientApplicationKey, C0229w3.m149a(this.subtitle, C0229w3.m149a(this.title, this.amount.hashCode() * 31, 31), 31), 31), 31)) * 31)) * 31;
        String str = this.gatewayId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.customReturnUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userPhoneNumber;
        int iHashCode4 = (this.googlePayParameters.hashCode() + ((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.authCenterClientId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.customerId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentParameters(amount=" + this.amount + ", title=" + this.title + ", subtitle=" + this.subtitle + ", clientApplicationKey=" + this.clientApplicationKey + ", shopId=" + this.shopId + ", savePaymentMethod=" + this.savePaymentMethod + ", paymentMethodTypes=" + this.paymentMethodTypes + ", gatewayId=" + this.gatewayId + ", customReturnUrl=" + this.customReturnUrl + ", userPhoneNumber=" + this.userPhoneNumber + ", googlePayParameters=" + this.googlePayParameters + ", authCenterClientId=" + this.authCenterClientId + ", customerId=" + this.customerId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        this.amount.writeToParcel(parcel, flags);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.clientApplicationKey);
        parcel.writeString(this.shopId);
        parcel.writeString(this.savePaymentMethod.name());
        Set<PaymentMethodType> set = this.paymentMethodTypes;
        parcel.writeInt(set.size());
        Iterator<PaymentMethodType> it = set.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next().name());
        }
        parcel.writeString(this.gatewayId);
        parcel.writeString(this.customReturnUrl);
        parcel.writeString(this.userPhoneNumber);
        this.googlePayParameters.writeToParcel(parcel, flags);
        parcel.writeString(this.authCenterClientId);
        parcel.writeString(this.customerId);
    }
}
