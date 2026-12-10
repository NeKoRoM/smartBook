package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.model;

import androidx.annotation.Keep;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/payment/sbp/bankList/model/PrioritySbpBanksConfig;", "", "banks", "", "Lru/yoomoney/sdk/kassa/payments/payment/sbp/bankList/model/PrioritySbpBank;", "(Ljava/util/List;)V", "getBanks", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PrioritySbpBanksConfig {

    @Keep
    @NotNull
    private final List<PrioritySbpBank> banks;

    public PrioritySbpBanksConfig(@JsonProperty("banks") @NotNull List<PrioritySbpBank> banks) {
        Intrinsics.m151744j(banks, "banks");
        this.banks = banks;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrioritySbpBanksConfig copy$default(PrioritySbpBanksConfig prioritySbpBanksConfig, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = prioritySbpBanksConfig.banks;
        }
        return prioritySbpBanksConfig.copy(list);
    }

    @NotNull
    public final List<PrioritySbpBank> component1() {
        return this.banks;
    }

    @NotNull
    public final PrioritySbpBanksConfig copy(@JsonProperty("banks") @NotNull List<PrioritySbpBank> banks) {
        Intrinsics.m151744j(banks, "banks");
        return new PrioritySbpBanksConfig(banks);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PrioritySbpBanksConfig) && Intrinsics.m151739e(this.banks, ((PrioritySbpBanksConfig) other).banks);
    }

    @NotNull
    public final List<PrioritySbpBank> getBanks() {
        return this.banks;
    }

    public int hashCode() {
        return this.banks.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrioritySbpBanksConfig(banks=" + this.banks + ')';
    }
}
