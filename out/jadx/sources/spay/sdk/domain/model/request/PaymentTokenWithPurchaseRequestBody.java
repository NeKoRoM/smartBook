package spay.sdk.domain.model.request;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0170q4;
import p000a.C0225w;
import p000a.C0239x3;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b$\u0010%J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003JG\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\nHÆ\u0001J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b\u0011\u0010#¨\u0006&"}, m150671d2 = {"Lspay/sdk/domain/model/request/PaymentTokenWithPurchaseRequestBody;", "", "", "component1", "component2", "", "component3", "component4", "La/q4$b;", "component5", "", "component6", JsonStorageKeyNames.SESSION_ID_KEY, "deviceInfo", "paymentId", "merchantLogin", "purchase", "isBnplEnabled", "copy", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getSessionId", "()Ljava/lang/String;", "getDeviceInfo", "I", "getPaymentId", "()I", "getMerchantLogin", "La/q4$b;", "getPurchase", "()La/q4$b;", "Z", "()Z", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;La/q4$b;Z)V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class PaymentTokenWithPurchaseRequestBody {

    @NotNull
    private final String deviceInfo;
    private final boolean isBnplEnabled;

    @Nullable
    private final String merchantLogin;
    private final int paymentId;

    @NotNull
    private final C0170q4.b purchase;

    @NotNull
    private final String sessionId;

    public PaymentTokenWithPurchaseRequestBody(@NotNull String sessionId, @NotNull String deviceInfo, int i3, @Nullable String str, @NotNull C0170q4.b purchase, boolean z2) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(deviceInfo, "deviceInfo");
        Intrinsics.m151744j(purchase, "purchase");
        this.sessionId = sessionId;
        this.deviceInfo = deviceInfo;
        this.paymentId = i3;
        this.merchantLogin = str;
        this.purchase = purchase;
        this.isBnplEnabled = z2;
    }

    public /* synthetic */ PaymentTokenWithPurchaseRequestBody(String str, String str2, int i3, String str3, C0170q4.b bVar, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i3, (i4 & 8) != 0 ? null : str3, bVar, (i4 & 32) != 0 ? false : z2);
    }

    public static /* synthetic */ PaymentTokenWithPurchaseRequestBody copy$default(PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody, String str, String str2, int i3, String str3, C0170q4.b bVar, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = paymentTokenWithPurchaseRequestBody.sessionId;
        }
        if ((i4 & 2) != 0) {
            str2 = paymentTokenWithPurchaseRequestBody.deviceInfo;
        }
        String str4 = str2;
        if ((i4 & 4) != 0) {
            i3 = paymentTokenWithPurchaseRequestBody.paymentId;
        }
        int i5 = i3;
        if ((i4 & 8) != 0) {
            str3 = paymentTokenWithPurchaseRequestBody.merchantLogin;
        }
        String str5 = str3;
        if ((i4 & 16) != 0) {
            bVar = paymentTokenWithPurchaseRequestBody.purchase;
        }
        C0170q4.b bVar2 = bVar;
        if ((i4 & 32) != 0) {
            z2 = paymentTokenWithPurchaseRequestBody.isBnplEnabled;
        }
        return paymentTokenWithPurchaseRequestBody.copy(str, str4, i5, str5, bVar2, z2);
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
    public final C0170q4.b getPurchase() {
        return this.purchase;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsBnplEnabled() {
        return this.isBnplEnabled;
    }

    @NotNull
    public final PaymentTokenWithPurchaseRequestBody copy(@NotNull String sessionId, @NotNull String deviceInfo, int paymentId, @Nullable String merchantLogin, @NotNull C0170q4.b purchase, boolean isBnplEnabled) {
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(deviceInfo, "deviceInfo");
        Intrinsics.m151744j(purchase, "purchase");
        return new PaymentTokenWithPurchaseRequestBody(sessionId, deviceInfo, paymentId, merchantLogin, purchase, isBnplEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTokenWithPurchaseRequestBody)) {
            return false;
        }
        PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody = (PaymentTokenWithPurchaseRequestBody) other;
        return Intrinsics.m151739e(this.sessionId, paymentTokenWithPurchaseRequestBody.sessionId) && Intrinsics.m151739e(this.deviceInfo, paymentTokenWithPurchaseRequestBody.deviceInfo) && this.paymentId == paymentTokenWithPurchaseRequestBody.paymentId && Intrinsics.m151739e(this.merchantLogin, paymentTokenWithPurchaseRequestBody.merchantLogin) && Intrinsics.m151739e(this.purchase, paymentTokenWithPurchaseRequestBody.purchase) && this.isBnplEnabled == paymentTokenWithPurchaseRequestBody.isBnplEnabled;
    }

    @NotNull
    public final String getDeviceInfo() {
        return this.deviceInfo;
    }

    @Nullable
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    public final int getPaymentId() {
        return this.paymentId;
    }

    @NotNull
    public final C0170q4.b getPurchase() {
        return this.purchase;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iM152a = (this.paymentId + C0239x3.m152a(this.deviceInfo, this.sessionId.hashCode() * 31)) * 31;
        String str = this.merchantLogin;
        int iHashCode = (this.purchase.hashCode() + ((iM152a + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        boolean z2 = this.isBnplEnabled;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final boolean isBnplEnabled() {
        return this.isBnplEnabled;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentTokenWithPurchaseRequestBody(sessionId=");
        sb.append(this.sessionId);
        sb.append(", deviceInfo=");
        sb.append(this.deviceInfo);
        sb.append(", paymentId=");
        sb.append(this.paymentId);
        sb.append(", merchantLogin=");
        sb.append(this.merchantLogin);
        sb.append(", purchase=");
        sb.append(this.purchase);
        sb.append(", isBnplEnabled=");
        return C0225w.m145a(sb, this.isBnplEnabled, ')');
    }
}
