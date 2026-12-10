package ru.yoomoney.sdk.kassa.payments.api.model.packageoptions;

import androidx.core.app.NotificationCompat;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Fee;", "", NotificationCompat.CATEGORY_SERVICE, "Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "counterparty", "(Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;)V", "getCounterparty", "()Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/Amount;", "getService", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class Fee {

    @Nullable
    private final Amount counterparty;

    @Nullable
    private final Amount service;

    public Fee(@JsonProperty(NotificationCompat.CATEGORY_SERVICE) @Nullable Amount amount, @JsonProperty("counterparty") @Nullable Amount amount2) {
        this.service = amount;
        this.counterparty = amount2;
    }

    public static /* synthetic */ Fee copy$default(Fee fee, Amount amount, Amount amount2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            amount = fee.service;
        }
        if ((i3 & 2) != 0) {
            amount2 = fee.counterparty;
        }
        return fee.copy(amount, amount2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Amount getService() {
        return this.service;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Amount getCounterparty() {
        return this.counterparty;
    }

    @NotNull
    public final Fee copy(@JsonProperty(NotificationCompat.CATEGORY_SERVICE) @Nullable Amount service, @JsonProperty("counterparty") @Nullable Amount counterparty) {
        return new Fee(service, counterparty);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fee)) {
            return false;
        }
        Fee fee = (Fee) other;
        return Intrinsics.m151739e(this.service, fee.service) && Intrinsics.m151739e(this.counterparty, fee.counterparty);
    }

    @Nullable
    public final Amount getCounterparty() {
        return this.counterparty;
    }

    @Nullable
    public final Amount getService() {
        return this.service;
    }

    public int hashCode() {
        Amount amount = this.service;
        int iHashCode = (amount == null ? 0 : amount.hashCode()) * 31;
        Amount amount2 = this.counterparty;
        return iHashCode + (amount2 != null ? amount2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Fee(service=" + this.service + ", counterparty=" + this.counterparty + ')';
    }
}
