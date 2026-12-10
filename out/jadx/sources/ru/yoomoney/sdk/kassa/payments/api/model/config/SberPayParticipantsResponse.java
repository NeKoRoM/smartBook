package ru.yoomoney.sdk.kassa.payments.api.model.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\n¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/config/SberPayParticipantsResponse;", "", "isOnlyForParticipants", "", "ids", "", "", "(ZLjava/util/List;)V", "getIds", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class SberPayParticipantsResponse {

    @NotNull
    private final List<String> ids;
    private final boolean isOnlyForParticipants;

    public SberPayParticipantsResponse(@JsonProperty("isOnlyForParticipants") boolean z2, @JsonProperty("ids") @NotNull List<String> ids) {
        Intrinsics.m151744j(ids, "ids");
        this.isOnlyForParticipants = z2;
        this.ids = ids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SberPayParticipantsResponse copy$default(SberPayParticipantsResponse sberPayParticipantsResponse, boolean z2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = sberPayParticipantsResponse.isOnlyForParticipants;
        }
        if ((i3 & 2) != 0) {
            list = sberPayParticipantsResponse.ids;
        }
        return sberPayParticipantsResponse.copy(z2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsOnlyForParticipants() {
        return this.isOnlyForParticipants;
    }

    @NotNull
    public final List<String> component2() {
        return this.ids;
    }

    @NotNull
    public final SberPayParticipantsResponse copy(@JsonProperty("isOnlyForParticipants") boolean isOnlyForParticipants, @JsonProperty("ids") @NotNull List<String> ids) {
        Intrinsics.m151744j(ids, "ids");
        return new SberPayParticipantsResponse(isOnlyForParticipants, ids);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SberPayParticipantsResponse)) {
            return false;
        }
        SberPayParticipantsResponse sberPayParticipantsResponse = (SberPayParticipantsResponse) other;
        return this.isOnlyForParticipants == sberPayParticipantsResponse.isOnlyForParticipants && Intrinsics.m151739e(this.ids, sberPayParticipantsResponse.ids);
    }

    @NotNull
    public final List<String> getIds() {
        return this.ids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public int hashCode() {
        boolean z2 = this.isOnlyForParticipants;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return this.ids.hashCode() + (r2 * 31);
    }

    public final boolean isOnlyForParticipants() {
        return this.isOnlyForParticipants;
    }

    @NotNull
    public String toString() {
        return "SberPayParticipantsResponse(isOnlyForParticipants=" + this.isOnlyForParticipants + ", ids=" + this.ids + ')';
    }
}
