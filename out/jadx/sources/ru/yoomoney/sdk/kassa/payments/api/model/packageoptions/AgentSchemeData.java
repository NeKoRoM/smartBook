package ru.yoomoney.sdk.kassa.payments.api.model.packageoptions;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/packageoptions/AgentSchemeData;", "", "providerName", "", "(Ljava/lang/String;)V", "getProviderName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class AgentSchemeData {

    @NotNull
    private final String providerName;

    public AgentSchemeData(@JsonProperty("provider_name") @NotNull String providerName) {
        Intrinsics.m151744j(providerName, "providerName");
        this.providerName = providerName;
    }

    public static /* synthetic */ AgentSchemeData copy$default(AgentSchemeData agentSchemeData, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = agentSchemeData.providerName;
        }
        return agentSchemeData.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    @NotNull
    public final AgentSchemeData copy(@JsonProperty("provider_name") @NotNull String providerName) {
        Intrinsics.m151744j(providerName, "providerName");
        return new AgentSchemeData(providerName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AgentSchemeData) && Intrinsics.m151739e(this.providerName, ((AgentSchemeData) other).providerName);
    }

    @JsonProperty("provider_name")
    @NotNull
    public final String getProviderName() {
        return this.providerName;
    }

    public int hashCode() {
        return this.providerName.hashCode();
    }

    @NotNull
    public String toString() {
        return C0245y.m153a(new StringBuilder("AgentSchemeData(providerName="), this.providerName, ')');
    }
}
