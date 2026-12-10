package ru.yoomoney.sdk.kassa.payments.api.model.authpayments;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthContextGetRequest;", "", "authContextId", "", "(Ljava/lang/String;)V", "getAuthContextId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class AuthContextGetRequest {

    @NotNull
    private final String authContextId;

    public AuthContextGetRequest(@JsonProperty("authContextId") @NotNull String authContextId) {
        Intrinsics.m151744j(authContextId, "authContextId");
        this.authContextId = authContextId;
    }

    public static /* synthetic */ AuthContextGetRequest copy$default(AuthContextGetRequest authContextGetRequest, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = authContextGetRequest.authContextId;
        }
        return authContextGetRequest.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthContextId() {
        return this.authContextId;
    }

    @NotNull
    public final AuthContextGetRequest copy(@JsonProperty("authContextId") @NotNull String authContextId) {
        Intrinsics.m151744j(authContextId, "authContextId");
        return new AuthContextGetRequest(authContextId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AuthContextGetRequest) && Intrinsics.m151739e(this.authContextId, ((AuthContextGetRequest) other).authContextId);
    }

    @NotNull
    public final String getAuthContextId() {
        return this.authContextId;
    }

    public int hashCode() {
        return this.authContextId.hashCode();
    }

    @NotNull
    public String toString() {
        return C0245y.m153a(new StringBuilder("AuthContextGetRequest(authContextId="), this.authContextId, ')');
    }
}
