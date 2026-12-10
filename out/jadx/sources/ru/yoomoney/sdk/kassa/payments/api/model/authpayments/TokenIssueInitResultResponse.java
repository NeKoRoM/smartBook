package ru.yoomoney.sdk.kassa.payments.api.model.authpayments;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitResultResponse;", "", "authContextId", "", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "(Ljava/lang/String;Ljava/lang/String;)V", "getAuthContextId", "()Ljava/lang/String;", "getProcessId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class TokenIssueInitResultResponse {

    @Nullable
    private final String authContextId;

    @NotNull
    private final String processId;

    public TokenIssueInitResultResponse(@JsonProperty("authContextId") @Nullable String str, @JsonProperty(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) @NotNull String processId) {
        Intrinsics.m151744j(processId, "processId");
        this.authContextId = str;
        this.processId = processId;
    }

    public static /* synthetic */ TokenIssueInitResultResponse copy$default(TokenIssueInitResultResponse tokenIssueInitResultResponse, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tokenIssueInitResultResponse.authContextId;
        }
        if ((i3 & 2) != 0) {
            str2 = tokenIssueInitResultResponse.processId;
        }
        return tokenIssueInitResultResponse.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthContextId() {
        return this.authContextId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public final TokenIssueInitResultResponse copy(@JsonProperty("authContextId") @Nullable String authContextId, @JsonProperty(QrAuthDeclineWorkerKt.KEY_PROCESS_ID) @NotNull String processId) {
        Intrinsics.m151744j(processId, "processId");
        return new TokenIssueInitResultResponse(authContextId, processId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenIssueInitResultResponse)) {
            return false;
        }
        TokenIssueInitResultResponse tokenIssueInitResultResponse = (TokenIssueInitResultResponse) other;
        return Intrinsics.m151739e(this.authContextId, tokenIssueInitResultResponse.authContextId) && Intrinsics.m151739e(this.processId, tokenIssueInitResultResponse.processId);
    }

    @Nullable
    public final String getAuthContextId() {
        return this.authContextId;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    public int hashCode() {
        String str = this.authContextId;
        return this.processId.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("TokenIssueInitResultResponse(authContextId=");
        sb.append(this.authContextId);
        sb.append(", processId=");
        return C0245y.m153a(sb, this.processId, ')');
    }
}
