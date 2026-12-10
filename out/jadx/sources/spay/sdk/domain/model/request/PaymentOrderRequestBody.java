package spay.sdk.domain.model.request;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0239x3;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u0010J\u0080\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006,"}, m150671d2 = {"Lspay/sdk/domain/model/request/PaymentOrderRequestBody;", "", "operationId", "", "merchantLogin", "orderId", "paymentToken", "paymentTokenId", "jsonParams", "", "threeDSMethodNotificationUrl", "termUrl", "bindingNotNeeded", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getBindingNotNeeded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJsonParams", "()Ljava/util/Map;", "getMerchantLogin", "()Ljava/lang/String;", "getOperationId", "getOrderId", "getPaymentToken", "getPaymentTokenId", "getTermUrl", "getThreeDSMethodNotificationUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lspay/sdk/domain/model/request/PaymentOrderRequestBody;", "equals", "other", "hashCode", "", "toString", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentOrderRequestBody {

    @Nullable
    private final Boolean bindingNotNeeded;

    @NotNull
    private final Map<String, String> jsonParams;

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final String operationId;

    @NotNull
    private final String orderId;

    @Nullable
    private final String paymentToken;

    @Nullable
    private final String paymentTokenId;

    @Nullable
    private final String termUrl;

    @Nullable
    private final String threeDSMethodNotificationUrl;

    public PaymentOrderRequestBody(@NotNull String operationId, @Nullable String str, @NotNull String orderId, @Nullable String str2, @Nullable String str3, @NotNull Map<String, String> jsonParams, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool) {
        Intrinsics.m151744j(operationId, "operationId");
        Intrinsics.m151744j(orderId, "orderId");
        Intrinsics.m151744j(jsonParams, "jsonParams");
        this.operationId = operationId;
        this.merchantLogin = str;
        this.orderId = orderId;
        this.paymentToken = str2;
        this.paymentTokenId = str3;
        this.jsonParams = jsonParams;
        this.threeDSMethodNotificationUrl = str4;
        this.termUrl = str5;
        this.bindingNotNeeded = bool;
    }

    public /* synthetic */ PaymentOrderRequestBody(String str, String str2, String str3, String str4, String str5, Map map, String str6, String str7, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? null : str5, map, (i3 & 64) != 0 ? null : str6, (i3 & 128) != 0 ? null : str7, (i3 & 256) != 0 ? null : bool);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOperationId() {
        return this.operationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaymentTokenId() {
        return this.paymentTokenId;
    }

    @NotNull
    public final Map<String, String> component6() {
        return this.jsonParams;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getThreeDSMethodNotificationUrl() {
        return this.threeDSMethodNotificationUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTermUrl() {
        return this.termUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getBindingNotNeeded() {
        return this.bindingNotNeeded;
    }

    @NotNull
    public final PaymentOrderRequestBody copy(@NotNull String operationId, @Nullable String merchantLogin, @NotNull String orderId, @Nullable String paymentToken, @Nullable String paymentTokenId, @NotNull Map<String, String> jsonParams, @Nullable String threeDSMethodNotificationUrl, @Nullable String termUrl, @Nullable Boolean bindingNotNeeded) {
        Intrinsics.m151744j(operationId, "operationId");
        Intrinsics.m151744j(orderId, "orderId");
        Intrinsics.m151744j(jsonParams, "jsonParams");
        return new PaymentOrderRequestBody(operationId, merchantLogin, orderId, paymentToken, paymentTokenId, jsonParams, threeDSMethodNotificationUrl, termUrl, bindingNotNeeded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentOrderRequestBody)) {
            return false;
        }
        PaymentOrderRequestBody paymentOrderRequestBody = (PaymentOrderRequestBody) other;
        return Intrinsics.m151739e(this.operationId, paymentOrderRequestBody.operationId) && Intrinsics.m151739e(this.merchantLogin, paymentOrderRequestBody.merchantLogin) && Intrinsics.m151739e(this.orderId, paymentOrderRequestBody.orderId) && Intrinsics.m151739e(this.paymentToken, paymentOrderRequestBody.paymentToken) && Intrinsics.m151739e(this.paymentTokenId, paymentOrderRequestBody.paymentTokenId) && Intrinsics.m151739e(this.jsonParams, paymentOrderRequestBody.jsonParams) && Intrinsics.m151739e(this.threeDSMethodNotificationUrl, paymentOrderRequestBody.threeDSMethodNotificationUrl) && Intrinsics.m151739e(this.termUrl, paymentOrderRequestBody.termUrl) && Intrinsics.m151739e(this.bindingNotNeeded, paymentOrderRequestBody.bindingNotNeeded);
    }

    @Nullable
    public final Boolean getBindingNotNeeded() {
        return this.bindingNotNeeded;
    }

    @NotNull
    public final Map<String, String> getJsonParams() {
        return this.jsonParams;
    }

    @Nullable
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    public final String getOperationId() {
        return this.operationId;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getPaymentToken() {
        return this.paymentToken;
    }

    @Nullable
    public final String getPaymentTokenId() {
        return this.paymentTokenId;
    }

    @Nullable
    public final String getTermUrl() {
        return this.termUrl;
    }

    @Nullable
    public final String getThreeDSMethodNotificationUrl() {
        return this.threeDSMethodNotificationUrl;
    }

    public int hashCode() {
        int iHashCode = this.operationId.hashCode() * 31;
        String str = this.merchantLogin;
        int iM152a = C0239x3.m152a(this.orderId, (iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        String str2 = this.paymentToken;
        int iHashCode2 = (iM152a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentTokenId;
        int iHashCode3 = (this.jsonParams.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.threeDSMethodNotificationUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.termUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.bindingNotNeeded;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentOrderRequestBody(operationId=" + this.operationId + ", merchantLogin=" + this.merchantLogin + ", orderId=" + this.orderId + ", paymentToken=" + this.paymentToken + ", paymentTokenId=" + this.paymentTokenId + ", jsonParams=" + this.jsonParams + ", threeDSMethodNotificationUrl=" + this.threeDSMethodNotificationUrl + ", termUrl=" + this.termUrl + ", bindingNotNeeded=" + this.bindingNotNeeded + ')';
    }
}
