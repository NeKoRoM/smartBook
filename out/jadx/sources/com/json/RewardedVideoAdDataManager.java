package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ip, reason: from toString */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J;\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, m150671d2 = {"Lcom/ironsource/ip;", "Lcom/ironsource/q0;", "", "t", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "u", "Lcom/ironsource/pp;", "v", "", "w", "userId", "providerList", C13588if.f100694p, "isManual", "a", "toString", "", "hashCode", "", "other", "equals", "Ljava/lang/String;", TtmlNode.TAG_P, "()Ljava/lang/String;", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "Lcom/ironsource/pp;", "x", "()Lcom/ironsource/pp;", "Z", "y", "()Z", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/pp;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class RewardedVideoAdDataManager extends C13932q0 {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    private final List<NetworkSettings> providerList;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13920pp configs;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private final boolean isManual;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public RewardedVideoAdDataManager(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull C13920pp configs, boolean z2) {
        Intrinsics.m151744j(configs, "configs");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        C13541h5 c13541h5M97502k = configs.m97502k();
        Intrinsics.m151743i(c13541h5M97502k, "configs.rewardedVideoAuctionSettings");
        super(ad_unit, str, list, c13541h5M97502k, configs.m97498g(), configs.m97499h(), configs.m97501j(), configs.m97493b(), configs.m97494c(), C13634jp.m95555b(configs, z2), new AdUnitInteractionData(-1L), configs.m97503l(), configs.m97504m(), configs.m97497f(), configs.m97507p(), configs.m97506o(), false, 65536, null);
        this.userId = str;
        this.providerList = list;
        this.configs = configs;
        this.isManual = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ RewardedVideoAdDataManager m95387a(RewardedVideoAdDataManager rewardedVideoAdDataManager, String str, List list, C13920pp c13920pp, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = rewardedVideoAdDataManager.getUserId();
        }
        if ((i3 & 2) != 0) {
            list = rewardedVideoAdDataManager.mo90681k();
        }
        if ((i3 & 4) != 0) {
            c13920pp = rewardedVideoAdDataManager.configs;
        }
        if ((i3 & 8) != 0) {
            z2 = rewardedVideoAdDataManager.isManual;
        }
        return rewardedVideoAdDataManager.m95388a(str, list, c13920pp, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final RewardedVideoAdDataManager m95388a(@Nullable String userId, @Nullable List<? extends NetworkSettings> providerList, @NotNull C13920pp configs, boolean isManual) {
        Intrinsics.m151744j(configs, "configs");
        return new RewardedVideoAdDataManager(userId, providerList, configs, isManual);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardedVideoAdDataManager)) {
            return false;
        }
        RewardedVideoAdDataManager rewardedVideoAdDataManager = (RewardedVideoAdDataManager) other;
        return Intrinsics.m151739e(getUserId(), rewardedVideoAdDataManager.getUserId()) && Intrinsics.m151739e(mo90681k(), rewardedVideoAdDataManager.mo90681k()) && Intrinsics.m151739e(this.configs, rewardedVideoAdDataManager.configs) && this.isManual == rewardedVideoAdDataManager.isManual;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = (((((getUserId() == null ? 0 : getUserId().hashCode()) * 31) + (mo90681k() != null ? mo90681k().hashCode() : 0)) * 31) + this.configs.hashCode()) * 31;
        boolean z2 = this.isManual;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    @Override // com.json.C13932q0
    @Nullable
    /* JADX INFO: renamed from: k */
    public List<NetworkSettings> mo90681k() {
        return this.providerList;
    }

    @Override // com.json.C13932q0
    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public String getUserId() {
        return this.userId;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public final String m95389t() {
        return getUserId();
    }

    @NotNull
    public String toString() {
        return "RewardedVideoAdDataManager(userId=" + getUserId() + ", providerList=" + mo90681k() + ", configs=" + this.configs + ", isManual=" + this.isManual + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public final List<NetworkSettings> m95390u() {
        return mo90681k();
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final C13920pp getConfigs() {
        return this.configs;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsManual() {
        return this.isManual;
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final C13920pp m95393x() {
        return this.configs;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m95394y() {
        return this.isManual;
    }
}
