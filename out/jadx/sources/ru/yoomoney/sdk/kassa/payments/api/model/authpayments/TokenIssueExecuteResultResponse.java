package ru.yoomoney.sdk.kassa.payments.api.model.authpayments;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;
import ru.yoomoney.sdk.auth.YooMoneyAuth;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueExecuteResultResponse;", "", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "(Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class TokenIssueExecuteResultResponse {

    @NotNull
    private final String accessToken;

    public TokenIssueExecuteResultResponse(@JsonProperty(YooMoneyAuth.KEY_ACCESS_TOKEN) @NotNull String accessToken) {
        Intrinsics.m151744j(accessToken, "accessToken");
        this.accessToken = accessToken;
    }

    public static /* synthetic */ TokenIssueExecuteResultResponse copy$default(TokenIssueExecuteResultResponse tokenIssueExecuteResultResponse, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tokenIssueExecuteResultResponse.accessToken;
        }
        return tokenIssueExecuteResultResponse.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final TokenIssueExecuteResultResponse copy(@JsonProperty(YooMoneyAuth.KEY_ACCESS_TOKEN) @NotNull String accessToken) {
        Intrinsics.m151744j(accessToken, "accessToken");
        return new TokenIssueExecuteResultResponse(accessToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TokenIssueExecuteResultResponse) && Intrinsics.m151739e(this.accessToken, ((TokenIssueExecuteResultResponse) other).accessToken);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public int hashCode() {
        return this.accessToken.hashCode();
    }

    @NotNull
    public String toString() {
        return C0245y.m153a(new StringBuilder("TokenIssueExecuteResultResponse(accessToken="), this.accessToken, ')');
    }
}
