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

/* JADX INFO: renamed from: com.ironsource.yh, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J1\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/yh;", "Lcom/ironsource/q0;", "", "t", "", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", "u", "Lcom/ironsource/hi;", "v", "userId", "providerList", C13588if.f100694p, "a", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/String;", TtmlNode.TAG_P, "()Ljava/lang/String;", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "Lcom/ironsource/hi;", "w", "()Lcom/ironsource/hi;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/ironsource/hi;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class InterstitialAdManagerData extends C13932q0 {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private final String userId;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    private final List<NetworkSettings> providerList;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13554hi configs;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public InterstitialAdManagerData(@Nullable String str, @Nullable List<? extends NetworkSettings> list, @NotNull C13554hi configs) {
        Intrinsics.m151744j(configs, "configs");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        C13541h5 c13541h5M95187g = configs.m95187g();
        Intrinsics.m151743i(c13541h5M95187g, "configs.interstitialAuctionSettings");
        super(ad_unit, str, list, c13541h5M95187g, configs.m95183c(), configs.m95184d(), configs.m95186f(), configs.m95182b(), -1, new C13501g2(C13501g2.a.MANUAL, configs.m95187g().m94989j(), configs.m95187g().m94981b(), -1L), new AdUnitInteractionData(-1L), configs.m95188h(), configs.m95189i(), configs.m95192l(), configs.m95194n(), configs.m95193m(), false, 65536, null);
        this.userId = str;
        this.providerList = list;
        this.configs = configs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterstitialAdManagerData m99069a(InterstitialAdManagerData interstitialAdManagerData, String str, List list, C13554hi c13554hi, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = interstitialAdManagerData.getUserId();
        }
        if ((i3 & 2) != 0) {
            list = interstitialAdManagerData.mo90681k();
        }
        if ((i3 & 4) != 0) {
            c13554hi = interstitialAdManagerData.configs;
        }
        return interstitialAdManagerData.m99070a(str, list, c13554hi);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterstitialAdManagerData m99070a(@Nullable String userId, @Nullable List<? extends NetworkSettings> providerList, @NotNull C13554hi configs) {
        Intrinsics.m151744j(configs, "configs");
        return new InterstitialAdManagerData(userId, providerList, configs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterstitialAdManagerData)) {
            return false;
        }
        InterstitialAdManagerData interstitialAdManagerData = (InterstitialAdManagerData) other;
        return Intrinsics.m151739e(getUserId(), interstitialAdManagerData.getUserId()) && Intrinsics.m151739e(mo90681k(), interstitialAdManagerData.mo90681k()) && Intrinsics.m151739e(this.configs, interstitialAdManagerData.configs);
    }

    public int hashCode() {
        return ((((getUserId() == null ? 0 : getUserId().hashCode()) * 31) + (mo90681k() != null ? mo90681k().hashCode() : 0)) * 31) + this.configs.hashCode();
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
    public final String m99071t() {
        return getUserId();
    }

    @NotNull
    public String toString() {
        return "InterstitialAdManagerData(userId=" + getUserId() + ", providerList=" + mo90681k() + ", configs=" + this.configs + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public final List<NetworkSettings> m99072u() {
        return mo90681k();
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final C13554hi getConfigs() {
        return this.configs;
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public final C13554hi m99074w() {
        return this.configs;
    }
}
