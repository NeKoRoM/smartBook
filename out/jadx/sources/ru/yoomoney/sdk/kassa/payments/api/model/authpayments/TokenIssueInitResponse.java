package ru.yoomoney.sdk.kassa.payments.api.model.authpayments;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitResponse;", "", "status", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthPaymentState;", "error", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/ErrorCodeNetwork;", "result", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitResultResponse;", "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthPaymentState;Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/ErrorCodeNetwork;Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitResultResponse;)V", "getError", "()Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/ErrorCodeNetwork;", "getResult", "()Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/TokenIssueInitResultResponse;", "getStatus", "()Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthPaymentState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class TokenIssueInitResponse {

    @Nullable
    private final ErrorCodeNetwork error;

    @Nullable
    private final TokenIssueInitResultResponse result;

    @NotNull
    private final AuthPaymentState status;

    public TokenIssueInitResponse(@JsonProperty("status") @NotNull AuthPaymentState status, @JsonProperty("error") @Nullable ErrorCodeNetwork errorCodeNetwork, @JsonProperty("result") @Nullable TokenIssueInitResultResponse tokenIssueInitResultResponse) {
        Intrinsics.m151744j(status, "status");
        this.status = status;
        this.error = errorCodeNetwork;
        this.result = tokenIssueInitResultResponse;
    }

    public static /* synthetic */ TokenIssueInitResponse copy$default(TokenIssueInitResponse tokenIssueInitResponse, AuthPaymentState authPaymentState, ErrorCodeNetwork errorCodeNetwork, TokenIssueInitResultResponse tokenIssueInitResultResponse, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            authPaymentState = tokenIssueInitResponse.status;
        }
        if ((i3 & 2) != 0) {
            errorCodeNetwork = tokenIssueInitResponse.error;
        }
        if ((i3 & 4) != 0) {
            tokenIssueInitResultResponse = tokenIssueInitResponse.result;
        }
        return tokenIssueInitResponse.copy(authPaymentState, errorCodeNetwork, tokenIssueInitResultResponse);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AuthPaymentState getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorCodeNetwork getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TokenIssueInitResultResponse getResult() {
        return this.result;
    }

    @NotNull
    public final TokenIssueInitResponse copy(@JsonProperty("status") @NotNull AuthPaymentState status, @JsonProperty("error") @Nullable ErrorCodeNetwork error, @JsonProperty("result") @Nullable TokenIssueInitResultResponse result) {
        Intrinsics.m151744j(status, "status");
        return new TokenIssueInitResponse(status, error, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenIssueInitResponse)) {
            return false;
        }
        TokenIssueInitResponse tokenIssueInitResponse = (TokenIssueInitResponse) other;
        return this.status == tokenIssueInitResponse.status && this.error == tokenIssueInitResponse.error && Intrinsics.m151739e(this.result, tokenIssueInitResponse.result);
    }

    @Nullable
    public final ErrorCodeNetwork getError() {
        return this.error;
    }

    @Nullable
    public final TokenIssueInitResultResponse getResult() {
        return this.result;
    }

    @NotNull
    public final AuthPaymentState getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        ErrorCodeNetwork errorCodeNetwork = this.error;
        int iHashCode2 = (iHashCode + (errorCodeNetwork == null ? 0 : errorCodeNetwork.hashCode())) * 31;
        TokenIssueInitResultResponse tokenIssueInitResultResponse = this.result;
        return iHashCode2 + (tokenIssueInitResultResponse != null ? tokenIssueInitResultResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TokenIssueInitResponse(status=" + this.status + ", error=" + this.error + ", result=" + this.result + ')';
    }
}
