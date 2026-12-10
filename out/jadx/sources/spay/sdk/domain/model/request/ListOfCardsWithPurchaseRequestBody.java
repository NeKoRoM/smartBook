package spay.sdk.domain.model.request;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0170q4;
import p000a.C0239x3;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003JG\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\bHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m150671d2 = {"Lspay/sdk/domain/model/request/ListOfCardsWithPurchaseRequestBody;", "", "", "component1", "component2", "component3", "component4", "component5", "La/q4$b;", "component6", "redirectUri", "authCode", JsonStorageKeyNames.SESSION_ID_KEY, "state", "merchantLogin", "purchase", "copy", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "getRedirectUri", "()Ljava/lang/String;", "getAuthCode", "getSessionId", "getState", "getMerchantLogin", "La/q4$b;", "getPurchase", "()La/q4$b;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;La/q4$b;)V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class ListOfCardsWithPurchaseRequestBody {

    @NotNull
    private final String authCode;

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final C0170q4.b purchase;

    @NotNull
    private final String redirectUri;

    @NotNull
    private final String sessionId;

    @NotNull
    private final String state;

    public ListOfCardsWithPurchaseRequestBody(@NotNull String redirectUri, @NotNull String authCode, @NotNull String sessionId, @NotNull String state, @Nullable String str, @NotNull C0170q4.b purchase) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(authCode, "authCode");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(purchase, "purchase");
        this.redirectUri = redirectUri;
        this.authCode = authCode;
        this.sessionId = sessionId;
        this.state = state;
        this.merchantLogin = str;
        this.purchase = purchase;
    }

    public /* synthetic */ ListOfCardsWithPurchaseRequestBody(String str, String str2, String str3, String str4, String str5, C0170q4.b bVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i3 & 16) != 0 ? null : str5, bVar);
    }

    public static /* synthetic */ ListOfCardsWithPurchaseRequestBody copy$default(ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, String str, String str2, String str3, String str4, String str5, C0170q4.b bVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = listOfCardsWithPurchaseRequestBody.redirectUri;
        }
        if ((i3 & 2) != 0) {
            str2 = listOfCardsWithPurchaseRequestBody.authCode;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            str3 = listOfCardsWithPurchaseRequestBody.sessionId;
        }
        String str7 = str3;
        if ((i3 & 8) != 0) {
            str4 = listOfCardsWithPurchaseRequestBody.state;
        }
        String str8 = str4;
        if ((i3 & 16) != 0) {
            str5 = listOfCardsWithPurchaseRequestBody.merchantLogin;
        }
        String str9 = str5;
        if ((i3 & 32) != 0) {
            bVar = listOfCardsWithPurchaseRequestBody.purchase;
        }
        return listOfCardsWithPurchaseRequestBody.copy(str, str6, str7, str8, str9, bVar);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMerchantLogin() {
        return this.merchantLogin;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final C0170q4.b getPurchase() {
        return this.purchase;
    }

    @NotNull
    public final ListOfCardsWithPurchaseRequestBody copy(@NotNull String redirectUri, @NotNull String authCode, @NotNull String sessionId, @NotNull String state, @Nullable String merchantLogin, @NotNull C0170q4.b purchase) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(authCode, "authCode");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(purchase, "purchase");
        return new ListOfCardsWithPurchaseRequestBody(redirectUri, authCode, sessionId, state, merchantLogin, purchase);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListOfCardsWithPurchaseRequestBody)) {
            return false;
        }
        ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody = (ListOfCardsWithPurchaseRequestBody) other;
        return Intrinsics.m151739e(this.redirectUri, listOfCardsWithPurchaseRequestBody.redirectUri) && Intrinsics.m151739e(this.authCode, listOfCardsWithPurchaseRequestBody.authCode) && Intrinsics.m151739e(this.sessionId, listOfCardsWithPurchaseRequestBody.sessionId) && Intrinsics.m151739e(this.state, listOfCardsWithPurchaseRequestBody.state) && Intrinsics.m151739e(this.merchantLogin, listOfCardsWithPurchaseRequestBody.merchantLogin) && Intrinsics.m151739e(this.purchase, listOfCardsWithPurchaseRequestBody.purchase);
    }

    @NotNull
    public final String getAuthCode() {
        return this.authCode;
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

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        int iM152a = C0239x3.m152a(this.state, C0239x3.m152a(this.sessionId, C0239x3.m152a(this.authCode, this.redirectUri.hashCode() * 31)));
        String str = this.merchantLogin;
        return this.purchase.hashCode() + ((iM152a + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        return "ListOfCardsWithPurchaseRequestBody(redirectUri=" + this.redirectUri + ", authCode=" + this.authCode + ", sessionId=" + this.sessionId + ", state=" + this.state + ", merchantLogin=" + this.merchantLogin + ", purchase=" + this.purchase + ')';
    }
}
