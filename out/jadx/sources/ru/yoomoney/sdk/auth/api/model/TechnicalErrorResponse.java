package ru.yoomoney.sdk.auth.api.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/TechnicalErrorResponse;", "Lru/yoomoney/sdk/auth/api/model/ErrorResponse;", "retryAfter", "", "(Ljava/lang/Long;)V", "getRetryAfter", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lru/yoomoney/sdk/auth/api/model/TechnicalErrorResponse;", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class TechnicalErrorResponse extends ErrorResponse {

    @SerializedName("retryAfter")
    @Nullable
    private final Long retryAfter;

    public TechnicalErrorResponse(@Nullable Long l2) {
        super(null);
        this.retryAfter = l2;
    }

    public static /* synthetic */ TechnicalErrorResponse copy$default(TechnicalErrorResponse technicalErrorResponse, Long l2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            l2 = technicalErrorResponse.retryAfter;
        }
        return technicalErrorResponse.copy(l2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getRetryAfter() {
        return this.retryAfter;
    }

    @NotNull
    public final TechnicalErrorResponse copy(@Nullable Long retryAfter) {
        return new TechnicalErrorResponse(retryAfter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TechnicalErrorResponse) && Intrinsics.m151739e(this.retryAfter, ((TechnicalErrorResponse) other).retryAfter);
    }

    @Nullable
    public final Long getRetryAfter() {
        return this.retryAfter;
    }

    public int hashCode() {
        Long l2 = this.retryAfter;
        if (l2 == null) {
            return 0;
        }
        return l2.hashCode();
    }

    @NotNull
    public String toString() {
        return "TechnicalErrorResponse(retryAfter=" + this.retryAfter + ")";
    }
}
