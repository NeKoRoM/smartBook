package spay.sdk.domain.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0170q4;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J)\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lspay/sdk/domain/model/request/SessionIdWithPurchaseRequestBody;", "", "", "component1", "component2", "La/q4$b;", "component3", "redirectUri", "merchantLogin", "purchase", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getRedirectUri", "()Ljava/lang/String;", "getMerchantLogin", "La/q4$b;", "getPurchase", "()La/q4$b;", "<init>", "(Ljava/lang/String;Ljava/lang/String;La/q4$b;)V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class SessionIdWithPurchaseRequestBody {

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final C0170q4.b purchase;

    @NotNull
    private final String redirectUri;

    public SessionIdWithPurchaseRequestBody(@NotNull String redirectUri, @Nullable String str, @NotNull C0170q4.b purchase) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(purchase, "purchase");
        this.redirectUri = redirectUri;
        this.merchantLogin = str;
        this.purchase = purchase;
    }

    public /* synthetic */ SessionIdWithPurchaseRequestBody(String str, String str2, C0170q4.b bVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, bVar);
    }

    public static /* synthetic */ SessionIdWithPurchaseRequestBody copy$default(SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody, String str, String str2, C0170q4.b bVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sessionIdWithPurchaseRequestBody.redirectUri;
        }
        if ((i3 & 2) != 0) {
            str2 = sessionIdWithPurchaseRequestBody.merchantLogin;
        }
        if ((i3 & 4) != 0) {
            bVar = sessionIdWithPurchaseRequestBody.purchase;
        }
        return sessionIdWithPurchaseRequestBody.copy(str, str2, bVar);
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
    public final C0170q4.b getPurchase() {
        return this.purchase;
    }

    @NotNull
    public final SessionIdWithPurchaseRequestBody copy(@NotNull String redirectUri, @Nullable String merchantLogin, @NotNull C0170q4.b purchase) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(purchase, "purchase");
        return new SessionIdWithPurchaseRequestBody(redirectUri, merchantLogin, purchase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionIdWithPurchaseRequestBody)) {
            return false;
        }
        SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody = (SessionIdWithPurchaseRequestBody) other;
        return Intrinsics.m151739e(this.redirectUri, sessionIdWithPurchaseRequestBody.redirectUri) && Intrinsics.m151739e(this.merchantLogin, sessionIdWithPurchaseRequestBody.merchantLogin) && Intrinsics.m151739e(this.purchase, sessionIdWithPurchaseRequestBody.purchase);
    }

    @Nullable
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    public final C0170q4.b getPurchase() {
        return this.purchase;
    }

    @NotNull
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public int hashCode() {
        int iHashCode = this.redirectUri.hashCode() * 31;
        String str = this.merchantLogin;
        return this.purchase.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        return "SessionIdWithPurchaseRequestBody(redirectUri=" + this.redirectUri + ", merchantLogin=" + this.merchantLogin + ", purchase=" + this.purchase + ')';
    }
}
