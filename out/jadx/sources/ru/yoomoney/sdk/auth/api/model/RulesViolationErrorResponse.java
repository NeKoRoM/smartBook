package ru.yoomoney.sdk.auth.api.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/model/RulesViolationErrorResponse;", "Lru/yoomoney/sdk/auth/api/model/ErrorResponse;", "rule", "Lru/yoomoney/sdk/auth/api/model/RuleViolationType;", "(Lru/yoomoney/sdk/auth/api/model/RuleViolationType;)V", "getRule", "()Lru/yoomoney/sdk/auth/api/model/RuleViolationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class RulesViolationErrorResponse extends ErrorResponse {

    @Nullable
    private final RuleViolationType rule;

    public RulesViolationErrorResponse(@Nullable RuleViolationType ruleViolationType) {
        super(null);
        this.rule = ruleViolationType;
    }

    public static /* synthetic */ RulesViolationErrorResponse copy$default(RulesViolationErrorResponse rulesViolationErrorResponse, RuleViolationType ruleViolationType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            ruleViolationType = rulesViolationErrorResponse.rule;
        }
        return rulesViolationErrorResponse.copy(ruleViolationType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RuleViolationType getRule() {
        return this.rule;
    }

    @NotNull
    public final RulesViolationErrorResponse copy(@Nullable RuleViolationType rule) {
        return new RulesViolationErrorResponse(rule);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RulesViolationErrorResponse) && this.rule == ((RulesViolationErrorResponse) other).rule;
    }

    @Nullable
    public final RuleViolationType getRule() {
        return this.rule;
    }

    public int hashCode() {
        RuleViolationType ruleViolationType = this.rule;
        if (ruleViolationType == null) {
            return 0;
        }
        return ruleViolationType.hashCode();
    }

    @NotNull
    public String toString() {
        return "RulesViolationErrorResponse(rule=" + this.rule + ")";
    }
}
