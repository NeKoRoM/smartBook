package ru.yoomoney.sdk.kassa.payments.api.model.authpayments;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\rJP\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthTypeStateResponse;", "", "type", "Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthTypes;", "enabled", "", "nextSessionTimeLeft", "", "codeLength", "attemptsCount", "attemptsLeft", "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthTypes;Ljava/lang/Boolean;IILjava/lang/Integer;Ljava/lang/Integer;)V", "getAttemptsCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAttemptsLeft", "getCodeLength", "()I", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNextSessionTimeLeft", "getType", "()Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthTypes;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthTypes;Ljava/lang/Boolean;IILjava/lang/Integer;Ljava/lang/Integer;)Lru/yoomoney/sdk/kassa/payments/api/model/authpayments/AuthTypeStateResponse;", "equals", "other", "hashCode", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class AuthTypeStateResponse {

    @Nullable
    private final Integer attemptsCount;

    @Nullable
    private final Integer attemptsLeft;
    private final int codeLength;

    @Nullable
    private final Boolean enabled;
    private final int nextSessionTimeLeft;

    @NotNull
    private final AuthTypes type;

    public AuthTypeStateResponse(@JsonProperty("type") @NotNull AuthTypes type, @JsonProperty("enabled") @Nullable Boolean bool, @JsonProperty("nextSessionTimeLeft") int i3, @JsonProperty("codeLength") int i4, @JsonProperty("attemptsCount") @Nullable Integer num, @JsonProperty("attemptsLeft") @Nullable Integer num2) {
        Intrinsics.m151744j(type, "type");
        this.type = type;
        this.enabled = bool;
        this.nextSessionTimeLeft = i3;
        this.codeLength = i4;
        this.attemptsCount = num;
        this.attemptsLeft = num2;
    }

    public static /* synthetic */ AuthTypeStateResponse copy$default(AuthTypeStateResponse authTypeStateResponse, AuthTypes authTypes, Boolean bool, int i3, int i4, Integer num, Integer num2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            authTypes = authTypeStateResponse.type;
        }
        if ((i5 & 2) != 0) {
            bool = authTypeStateResponse.enabled;
        }
        Boolean bool2 = bool;
        if ((i5 & 4) != 0) {
            i3 = authTypeStateResponse.nextSessionTimeLeft;
        }
        int i6 = i3;
        if ((i5 & 8) != 0) {
            i4 = authTypeStateResponse.codeLength;
        }
        int i7 = i4;
        if ((i5 & 16) != 0) {
            num = authTypeStateResponse.attemptsCount;
        }
        Integer num3 = num;
        if ((i5 & 32) != 0) {
            num2 = authTypeStateResponse.attemptsLeft;
        }
        return authTypeStateResponse.copy(authTypes, bool2, i6, i7, num3, num2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AuthTypes getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNextSessionTimeLeft() {
        return this.nextSessionTimeLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCodeLength() {
        return this.codeLength;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getAttemptsCount() {
        return this.attemptsCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getAttemptsLeft() {
        return this.attemptsLeft;
    }

    @NotNull
    public final AuthTypeStateResponse copy(@JsonProperty("type") @NotNull AuthTypes type, @JsonProperty("enabled") @Nullable Boolean enabled, @JsonProperty("nextSessionTimeLeft") int nextSessionTimeLeft, @JsonProperty("codeLength") int codeLength, @JsonProperty("attemptsCount") @Nullable Integer attemptsCount, @JsonProperty("attemptsLeft") @Nullable Integer attemptsLeft) {
        Intrinsics.m151744j(type, "type");
        return new AuthTypeStateResponse(type, enabled, nextSessionTimeLeft, codeLength, attemptsCount, attemptsLeft);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthTypeStateResponse)) {
            return false;
        }
        AuthTypeStateResponse authTypeStateResponse = (AuthTypeStateResponse) other;
        return this.type == authTypeStateResponse.type && Intrinsics.m151739e(this.enabled, authTypeStateResponse.enabled) && this.nextSessionTimeLeft == authTypeStateResponse.nextSessionTimeLeft && this.codeLength == authTypeStateResponse.codeLength && Intrinsics.m151739e(this.attemptsCount, authTypeStateResponse.attemptsCount) && Intrinsics.m151739e(this.attemptsLeft, authTypeStateResponse.attemptsLeft);
    }

    @Nullable
    public final Integer getAttemptsCount() {
        return this.attemptsCount;
    }

    @Nullable
    public final Integer getAttemptsLeft() {
        return this.attemptsLeft;
    }

    public final int getCodeLength() {
        return this.codeLength;
    }

    @Nullable
    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final int getNextSessionTimeLeft() {
        return this.nextSessionTimeLeft;
    }

    @NotNull
    public final AuthTypes getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Boolean bool = this.enabled;
        int iHashCode2 = (this.codeLength + ((this.nextSessionTimeLeft + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31)) * 31)) * 31;
        Integer num = this.attemptsCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.attemptsLeft;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AuthTypeStateResponse(type=" + this.type + ", enabled=" + this.enabled + ", nextSessionTimeLeft=" + this.nextSessionTimeLeft + ", codeLength=" + this.codeLength + ", attemptsCount=" + this.attemptsCount + ", attemptsLeft=" + this.attemptsLeft + ')';
    }
}
