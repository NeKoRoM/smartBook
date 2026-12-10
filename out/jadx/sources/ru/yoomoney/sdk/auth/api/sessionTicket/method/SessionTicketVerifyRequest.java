package ru.yoomoney.sdk.auth.api.sessionTicket.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/sessionTicket/method/SessionTicketVerifyRequest;", "", "sessionTicket", "", "(Ljava/lang/String;)V", "getSessionTicket", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class SessionTicketVerifyRequest {

    @SerializedName("sessionTicket")
    @NotNull
    private final String sessionTicket;

    public SessionTicketVerifyRequest(@NotNull String sessionTicket) {
        Intrinsics.m151744j(sessionTicket, "sessionTicket");
        this.sessionTicket = sessionTicket;
    }

    public static /* synthetic */ SessionTicketVerifyRequest copy$default(SessionTicketVerifyRequest sessionTicketVerifyRequest, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sessionTicketVerifyRequest.sessionTicket;
        }
        return sessionTicketVerifyRequest.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionTicket() {
        return this.sessionTicket;
    }

    @NotNull
    public final SessionTicketVerifyRequest copy(@NotNull String sessionTicket) {
        Intrinsics.m151744j(sessionTicket, "sessionTicket");
        return new SessionTicketVerifyRequest(sessionTicket);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SessionTicketVerifyRequest) && Intrinsics.m151739e(this.sessionTicket, ((SessionTicketVerifyRequest) other).sessionTicket);
    }

    @NotNull
    public final String getSessionTicket() {
        return this.sessionTicket;
    }

    public int hashCode() {
        return this.sessionTicket.hashCode();
    }

    @NotNull
    public String toString() {
        return "SessionTicketVerifyRequest(sessionTicket=" + this.sessionTicket + ")";
    }
}
