package spay.sdk.domain.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m150671d2 = {"Lspay/sdk/domain/model/request/SessionIdWithOrderIdRequestBody;", "", "redirectUri", "", "merchantLogin", "orderId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMerchantLogin", "()Ljava/lang/String;", "getOrderId", "getRedirectUri", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class SessionIdWithOrderIdRequestBody {

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final String orderId;

    @NotNull
    private final String redirectUri;

    public SessionIdWithOrderIdRequestBody(@NotNull String redirectUri, @Nullable String str, @NotNull String orderId) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(orderId, "orderId");
        this.redirectUri = redirectUri;
        this.merchantLogin = str;
        this.orderId = orderId;
    }

    public /* synthetic */ SessionIdWithOrderIdRequestBody(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, str3);
    }

    public static /* synthetic */ SessionIdWithOrderIdRequestBody copy$default(SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sessionIdWithOrderIdRequestBody.redirectUri;
        }
        if ((i3 & 2) != 0) {
            str2 = sessionIdWithOrderIdRequestBody.merchantLogin;
        }
        if ((i3 & 4) != 0) {
            str3 = sessionIdWithOrderIdRequestBody.orderId;
        }
        return sessionIdWithOrderIdRequestBody.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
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

    @NotNull
    public final SessionIdWithOrderIdRequestBody copy(@NotNull String redirectUri, @Nullable String merchantLogin, @NotNull String orderId) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(orderId, "orderId");
        return new SessionIdWithOrderIdRequestBody(redirectUri, merchantLogin, orderId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionIdWithOrderIdRequestBody)) {
            return false;
        }
        SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody = (SessionIdWithOrderIdRequestBody) other;
        return Intrinsics.m151739e(this.redirectUri, sessionIdWithOrderIdRequestBody.redirectUri) && Intrinsics.m151739e(this.merchantLogin, sessionIdWithOrderIdRequestBody.merchantLogin) && Intrinsics.m151739e(this.orderId, sessionIdWithOrderIdRequestBody.orderId);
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
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public int hashCode() {
        int iHashCode = this.redirectUri.hashCode() * 31;
        String str = this.merchantLogin;
        return this.orderId.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SessionIdWithOrderIdRequestBody(redirectUri=");
        sb.append(this.redirectUri);
        sb.append(", merchantLogin=");
        sb.append(this.merchantLogin);
        sb.append(", orderId=");
        return C0245y.m153a(sb, this.orderId, ')');
    }
}
