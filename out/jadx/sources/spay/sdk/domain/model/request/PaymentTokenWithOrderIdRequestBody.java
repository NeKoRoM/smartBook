package spay.sdk.domain.model.request;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0225w;
import p000a.C0239x3;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, m150671d2 = {"Lspay/sdk/domain/model/request/PaymentTokenWithOrderIdRequestBody;", "", JsonStorageKeyNames.SESSION_ID_KEY, "", "deviceInfo", "paymentId", "", "merchantLogin", "orderId", "isBnplEnabled", "", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Z)V", "getDeviceInfo", "()Ljava/lang/String;", "()Z", "getMerchantLogin", "getOrderId", "getPaymentId", "()I", "getSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentTokenWithOrderIdRequestBody {

    @NotNull
    private final String deviceInfo;
    private final boolean isBnplEnabled;

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final String orderId;
    private final int paymentId;

    @NotNull
    private final String sessionId;

    public PaymentTokenWithOrderIdRequestBody(@NotNull String sessionId, @NotNull String deviceInfo, int i3, @Nullable String str, @NotNull String orderId, boolean z2) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(deviceInfo, "deviceInfo");
        Intrinsics.m151744j(orderId, "orderId");
        this.sessionId = sessionId;
        this.deviceInfo = deviceInfo;
        this.paymentId = i3;
        this.merchantLogin = str;
        this.orderId = orderId;
        this.isBnplEnabled = z2;
    }

    public /* synthetic */ PaymentTokenWithOrderIdRequestBody(String str, String str2, int i3, String str3, String str4, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i3, (i4 & 8) != 0 ? null : str3, str4, (i4 & 32) != 0 ? false : z2);
    }

    public static /* synthetic */ PaymentTokenWithOrderIdRequestBody copy$default(PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody, String str, String str2, int i3, String str3, String str4, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = paymentTokenWithOrderIdRequestBody.sessionId;
        }
        if ((i4 & 2) != 0) {
            str2 = paymentTokenWithOrderIdRequestBody.deviceInfo;
        }
        String str5 = str2;
        if ((i4 & 4) != 0) {
            i3 = paymentTokenWithOrderIdRequestBody.paymentId;
        }
        int i5 = i3;
        if ((i4 & 8) != 0) {
            str3 = paymentTokenWithOrderIdRequestBody.merchantLogin;
        }
        String str6 = str3;
        if ((i4 & 16) != 0) {
            str4 = paymentTokenWithOrderIdRequestBody.orderId;
        }
        String str7 = str4;
        if ((i4 & 32) != 0) {
            z2 = paymentTokenWithOrderIdRequestBody.isBnplEnabled;
        }
        return paymentTokenWithOrderIdRequestBody.copy(str, str5, i5, str6, str7, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPaymentId() {
        return this.paymentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsBnplEnabled() {
        return this.isBnplEnabled;
    }

    @NotNull
    public final PaymentTokenWithOrderIdRequestBody copy(@NotNull String sessionId, @NotNull String deviceInfo, int paymentId, @Nullable String merchantLogin, @NotNull String orderId, boolean isBnplEnabled) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(deviceInfo, "deviceInfo");
        Intrinsics.m151744j(orderId, "orderId");
        return new PaymentTokenWithOrderIdRequestBody(sessionId, deviceInfo, paymentId, merchantLogin, orderId, isBnplEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTokenWithOrderIdRequestBody)) {
            return false;
        }
        PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody = (PaymentTokenWithOrderIdRequestBody) other;
        return Intrinsics.m151739e(this.sessionId, paymentTokenWithOrderIdRequestBody.sessionId) && Intrinsics.m151739e(this.deviceInfo, paymentTokenWithOrderIdRequestBody.deviceInfo) && this.paymentId == paymentTokenWithOrderIdRequestBody.paymentId && Intrinsics.m151739e(this.merchantLogin, paymentTokenWithOrderIdRequestBody.merchantLogin) && Intrinsics.m151739e(this.orderId, paymentTokenWithOrderIdRequestBody.orderId) && this.isBnplEnabled == paymentTokenWithOrderIdRequestBody.isBnplEnabled;
    }

    @NotNull
    public final String getDeviceInfo() {
        return this.deviceInfo;
    }

    @Nullable
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    public final int getPaymentId() {
        return this.paymentId;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iM152a = (this.paymentId + C0239x3.m152a(this.deviceInfo, this.sessionId.hashCode() * 31)) * 31;
        String str = this.merchantLogin;
        int iM152a2 = C0239x3.m152a(this.orderId, (iM152a + (str == null ? 0 : str.hashCode())) * 31);
        boolean z2 = this.isBnplEnabled;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iM152a2 + r2;
    }

    public final boolean isBnplEnabled() {
        return this.isBnplEnabled;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentTokenWithOrderIdRequestBody(sessionId=");
        sb.append(this.sessionId);
        sb.append(", deviceInfo=");
        sb.append(this.deviceInfo);
        sb.append(", paymentId=");
        sb.append(this.paymentId);
        sb.append(", merchantLogin=");
        sb.append(this.merchantLogin);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", isBnplEnabled=");
        return C0225w.m145a(sb, this.isBnplEnabled, ')');
    }
}
