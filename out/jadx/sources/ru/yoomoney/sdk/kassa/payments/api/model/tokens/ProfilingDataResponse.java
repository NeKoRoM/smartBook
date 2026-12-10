package ru.yoomoney.sdk.kassa.payments.api.model.tokens;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0245y;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/tokens/ProfilingDataResponse;", "", "publicCardId", "", "(Ljava/lang/String;)V", "getPublicCardId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ProfilingDataResponse {

    @Nullable
    private final String publicCardId;

    public ProfilingDataResponse(@JsonProperty("public_card_id") @Nullable String str) {
        this.publicCardId = str;
    }

    public static /* synthetic */ ProfilingDataResponse copy$default(ProfilingDataResponse profilingDataResponse, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = profilingDataResponse.publicCardId;
        }
        return profilingDataResponse.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPublicCardId() {
        return this.publicCardId;
    }

    @NotNull
    public final ProfilingDataResponse copy(@JsonProperty("public_card_id") @Nullable String publicCardId) {
        return new ProfilingDataResponse(publicCardId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProfilingDataResponse) && Intrinsics.m151739e(this.publicCardId, ((ProfilingDataResponse) other).publicCardId);
    }

    @Nullable
    public final String getPublicCardId() {
        return this.publicCardId;
    }

    public int hashCode() {
        String str = this.publicCardId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return C0245y.m153a(new StringBuilder("ProfilingDataResponse(publicCardId="), this.publicCardId, ')');
    }
}
