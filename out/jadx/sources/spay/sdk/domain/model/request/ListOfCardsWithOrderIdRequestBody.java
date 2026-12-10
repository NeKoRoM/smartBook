package spay.sdk.domain.model.request;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0239x3;
import p000a.C0245y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m150671d2 = {"Lspay/sdk/domain/model/request/ListOfCardsWithOrderIdRequestBody;", "", "redirectUri", "", "authCode", JsonStorageKeyNames.SESSION_ID_KEY, "state", "merchantLogin", "orderId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthCode", "()Ljava/lang/String;", "getMerchantLogin", "getOrderId", "getRedirectUri", "getSessionId", "getState", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ListOfCardsWithOrderIdRequestBody {

    @NotNull
    private final String authCode;

    @Nullable
    private final String merchantLogin;

    @NotNull
    private final String orderId;

    @NotNull
    private final String redirectUri;

    @NotNull
    private final String sessionId;

    @NotNull
    private final String state;

    public ListOfCardsWithOrderIdRequestBody(@NotNull String redirectUri, @NotNull String authCode, @NotNull String sessionId, @NotNull String state, @Nullable String str, @NotNull String orderId) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(authCode, "authCode");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(orderId, "orderId");
        this.redirectUri = redirectUri;
        this.authCode = authCode;
        this.sessionId = sessionId;
        this.state = state;
        this.merchantLogin = str;
        this.orderId = orderId;
    }

    public /* synthetic */ ListOfCardsWithOrderIdRequestBody(String str, String str2, String str3, String str4, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i3 & 16) != 0 ? null : str5, str6);
    }

    public static /* synthetic */ ListOfCardsWithOrderIdRequestBody copy$default(ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, String str, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = listOfCardsWithOrderIdRequestBody.redirectUri;
        }
        if ((i3 & 2) != 0) {
            str2 = listOfCardsWithOrderIdRequestBody.authCode;
        }
        String str7 = str2;
        if ((i3 & 4) != 0) {
            str3 = listOfCardsWithOrderIdRequestBody.sessionId;
        }
        String str8 = str3;
        if ((i3 & 8) != 0) {
            str4 = listOfCardsWithOrderIdRequestBody.state;
        }
        String str9 = str4;
        if ((i3 & 16) != 0) {
            str5 = listOfCardsWithOrderIdRequestBody.merchantLogin;
        }
        String str10 = str5;
        if ((i3 & 32) != 0) {
            str6 = listOfCardsWithOrderIdRequestBody.orderId;
        }
        return listOfCardsWithOrderIdRequestBody.copy(str, str7, str8, str9, str10, str6);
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
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final ListOfCardsWithOrderIdRequestBody copy(@NotNull String redirectUri, @NotNull String authCode, @NotNull String sessionId, @NotNull String state, @Nullable String merchantLogin, @NotNull String orderId) {
        Intrinsics.m151744j(redirectUri, "redirectUri");
        Intrinsics.m151744j(authCode, "authCode");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(orderId, "orderId");
        return new ListOfCardsWithOrderIdRequestBody(redirectUri, authCode, sessionId, state, merchantLogin, orderId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListOfCardsWithOrderIdRequestBody)) {
            return false;
        }
        ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody = (ListOfCardsWithOrderIdRequestBody) other;
        return Intrinsics.m151739e(this.redirectUri, listOfCardsWithOrderIdRequestBody.redirectUri) && Intrinsics.m151739e(this.authCode, listOfCardsWithOrderIdRequestBody.authCode) && Intrinsics.m151739e(this.sessionId, listOfCardsWithOrderIdRequestBody.sessionId) && Intrinsics.m151739e(this.state, listOfCardsWithOrderIdRequestBody.state) && Intrinsics.m151739e(this.merchantLogin, listOfCardsWithOrderIdRequestBody.merchantLogin) && Intrinsics.m151739e(this.orderId, listOfCardsWithOrderIdRequestBody.orderId);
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
    public final String getOrderId() {
        return this.orderId;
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
        return this.orderId.hashCode() + ((iM152a + (str == null ? 0 : str.hashCode())) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ListOfCardsWithOrderIdRequestBody(redirectUri=");
        sb.append(this.redirectUri);
        sb.append(", authCode=");
        sb.append(this.authCode);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", merchantLogin=");
        sb.append(this.merchantLogin);
        sb.append(", orderId=");
        return C0245y.m153a(sb, this.orderId, ')');
    }
}
