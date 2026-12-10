package spay.sdk.domain.model.response;

import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0239x3;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u000eJL\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\b\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, m150671d2 = {"Lspay/sdk/domain/model/response/SessionIdResponseBody;", "", "deeplink", "", "state", JsonStorageKeyNames.SESSION_ID_KEY, "clientId", "nonce", "isBnplEnabled", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getClientId", "()Ljava/lang/String;", "getDeeplink", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNonce", "getSessionId", "getState", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lspay/sdk/domain/model/response/SessionIdResponseBody;", "equals", "other", "hashCode", "", "toString", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class SessionIdResponseBody {

    @NotNull
    private final String clientId;

    @NotNull
    private final String deeplink;

    @Nullable
    private final Boolean isBnplEnabled;

    @NotNull
    private final String nonce;

    @NotNull
    private final String sessionId;

    @NotNull
    private final String state;

    public SessionIdResponseBody() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SessionIdResponseBody(@NotNull String deeplink, @NotNull String state, @NotNull String sessionId, @NotNull String clientId, @NotNull String nonce, @Nullable Boolean bool) {
        Intrinsics.m151744j(deeplink, "deeplink");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(clientId, "clientId");
        Intrinsics.m151744j(nonce, "nonce");
        this.deeplink = deeplink;
        this.state = state;
        this.sessionId = sessionId;
        this.clientId = clientId;
        this.nonce = nonce;
        this.isBnplEnabled = bool;
    }

    public /* synthetic */ SessionIdResponseBody(String str, String str2, String str3, String str4, String str5, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "-1" : str, (i3 & 2) != 0 ? "-1" : str2, (i3 & 4) != 0 ? "-1" : str3, (i3 & 8) != 0 ? "-1" : str4, (i3 & 16) == 0 ? str5 : "-1", (i3 & 32) != 0 ? null : bool);
    }

    public static /* synthetic */ SessionIdResponseBody copy$default(SessionIdResponseBody sessionIdResponseBody, String str, String str2, String str3, String str4, String str5, Boolean bool, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sessionIdResponseBody.deeplink;
        }
        if ((i3 & 2) != 0) {
            str2 = sessionIdResponseBody.state;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            str3 = sessionIdResponseBody.sessionId;
        }
        String str7 = str3;
        if ((i3 & 8) != 0) {
            str4 = sessionIdResponseBody.clientId;
        }
        String str8 = str4;
        if ((i3 & 16) != 0) {
            str5 = sessionIdResponseBody.nonce;
        }
        String str9 = str5;
        if ((i3 & 32) != 0) {
            bool = sessionIdResponseBody.isBnplEnabled;
        }
        return sessionIdResponseBody.copy(str, str6, str7, str8, str9, bool);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsBnplEnabled() {
        return this.isBnplEnabled;
    }

    @NotNull
    public final SessionIdResponseBody copy(@NotNull String deeplink, @NotNull String state, @NotNull String sessionId, @NotNull String clientId, @NotNull String nonce, @Nullable Boolean isBnplEnabled) {
        Intrinsics.m151744j(deeplink, "deeplink");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(sessionId, "sessionId");
        Intrinsics.m151744j(clientId, "clientId");
        Intrinsics.m151744j(nonce, "nonce");
        return new SessionIdResponseBody(deeplink, state, sessionId, clientId, nonce, isBnplEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionIdResponseBody)) {
            return false;
        }
        SessionIdResponseBody sessionIdResponseBody = (SessionIdResponseBody) other;
        return Intrinsics.m151739e(this.deeplink, sessionIdResponseBody.deeplink) && Intrinsics.m151739e(this.state, sessionIdResponseBody.state) && Intrinsics.m151739e(this.sessionId, sessionIdResponseBody.sessionId) && Intrinsics.m151739e(this.clientId, sessionIdResponseBody.clientId) && Intrinsics.m151739e(this.nonce, sessionIdResponseBody.nonce) && Intrinsics.m151739e(this.isBnplEnabled, sessionIdResponseBody.isBnplEnabled);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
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
        int iM152a = C0239x3.m152a(this.nonce, C0239x3.m152a(this.clientId, C0239x3.m152a(this.sessionId, C0239x3.m152a(this.state, this.deeplink.hashCode() * 31))));
        Boolean bool = this.isBnplEnabled;
        return iM152a + (bool == null ? 0 : bool.hashCode());
    }

    @Nullable
    public final Boolean isBnplEnabled() {
        return this.isBnplEnabled;
    }

    @NotNull
    public String toString() {
        return "SessionIdResponseBody(deeplink=" + this.deeplink + ", state=" + this.state + ", sessionId=" + this.sessionId + ", clientId=" + this.clientId + ", nonce=" + this.nonce + ", isBnplEnabled=" + this.isBnplEnabled + ')';
    }
}
