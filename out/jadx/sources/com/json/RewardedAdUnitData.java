package com.json;

import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.fp, reason: from toString */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b'\u0010%¨\u0006+"}, m150671d2 = {"Lcom/ironsource/fp;", "Lcom/ironsource/s1;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/b1;", "x", "Lcom/ironsource/r1;", "y", "Lcom/ironsource/pp;", "z", "adProperties", "adUnitCommonData", C13588if.f100694p, "a", "", "toString", "", "hashCode", "", "other", "", "equals", "u", "Lcom/ironsource/b1;", "()Lcom/ironsource/b1;", "v", "Lcom/ironsource/r1;", "A", "()Lcom/ironsource/r1;", "w", "Lcom/ironsource/pp;", "B", "()Lcom/ironsource/pp;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "adUnitPrefix", CampaignEx.JSON_KEY_AD_K, "managerName", "<init>", "(Lcom/ironsource/b1;Lcom/ironsource/r1;Lcom/ironsource/pp;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class RewardedAdUnitData extends AbstractC14007s1 {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final C13309b1 adProperties;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    private final AdUnitCommonData adUnitCommonData;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13920pp configs;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    private final String adUnitPrefix;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final String managerName;

    /* JADX INFO: renamed from: com.ironsource.fp$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/fp$a;", "", "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/ak;", "levelPlayConfig", "Lcom/ironsource/fp;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final RewardedAdUnitData m94724a(@NotNull C13309b1 adProperties, @Nullable C13291ak levelPlayConfig) {
            List<C13991rm> listN;
            C13371cr c13371crM93766d;
            Intrinsics.m151744j(adProperties, "adProperties");
            AbstractC14007s1.Companion companion = AbstractC14007s1.INSTANCE;
            C13735m8 c13735m8M94103c = (levelPlayConfig == null || (c13371crM93766d = levelPlayConfig.m93766d()) == null) ? null : c13371crM93766d.m94103c();
            C13920pp rewardedVideoConfigurations = c13735m8M94103c != null ? c13735m8M94103c.getRewardedVideoConfigurations() : null;
            if (rewardedVideoConfigurations == null) {
                throw new IllegalStateException("Error getting " + adProperties.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String() + " configurations");
            }
            if (levelPlayConfig == null || (listN = levelPlayConfig.m93558b(adProperties.m93612c(), adProperties.getAdUnitId())) == null) {
                listN = CollectionsKt.m151042n();
            }
            String userIdForNetworks = IronSourceUtils.getUserIdForNetworks();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listN, 10));
            Iterator<T> it = listN.iterator();
            while (it.hasNext()) {
                arrayList.add(((C13991rm) it.next()).m97764f());
            }
            C13709lj c13709ljM95904b = C13709lj.m95904b();
            Intrinsics.m151743i(c13709ljM95904b, "getInstance()");
            return new RewardedAdUnitData(adProperties, new AdUnitCommonData(userIdForNetworks, arrayList, c13709ljM95904b), rewardedVideoConfigurations);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RewardedAdUnitData(@NotNull C13309b1 adProperties, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13920pp configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        String strM97668f = adUnitCommonData.m97668f();
        List<NetworkSettings> listM97666d = adUnitCommonData.m97666d();
        C13709lj c13709ljM97667e = adUnitCommonData.m97667e();
        C13541h5 c13541h5M97502k = configs.m97502k();
        Intrinsics.m151743i(c13541h5M97502k, "configs.rewardedVideoAuctionSettings");
        super(adProperties, true, strM97668f, listM97666d, c13709ljM97667e, c13541h5M97502k, configs.m97498g(), configs.m97499h(), configs.m97501j(), configs.m97493b(), configs.m97494c(), new C13501g2(C13501g2.a.MANUAL, configs.m97502k().m94989j(), configs.m97502k().m94981b(), -1L), configs.m97503l(), configs.m97504m(), configs.m97497f(), configs.m97507p(), configs.m97506o(), false, 131072, null);
        this.adProperties = adProperties;
        this.adUnitCommonData = adUnitCommonData;
        this.configs = configs;
        this.adUnitPrefix = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.managerName = C13328bk.MADU_RV_MANAGER_NAME;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ RewardedAdUnitData m94717a(RewardedAdUnitData rewardedAdUnitData, C13309b1 c13309b1, AdUnitCommonData adUnitCommonData, C13920pp c13920pp, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            c13309b1 = rewardedAdUnitData.getAdProperties();
        }
        if ((i3 & 2) != 0) {
            adUnitCommonData = rewardedAdUnitData.adUnitCommonData;
        }
        if ((i3 & 4) != 0) {
            c13920pp = rewardedAdUnitData.configs;
        }
        return rewardedAdUnitData.m94720a(c13309b1, adUnitCommonData, c13920pp);
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final AdUnitCommonData getAdUnitCommonData() {
        return this.adUnitCommonData;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final C13920pp getConfigs() {
        return this.configs;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final RewardedAdUnitData m94720a(@NotNull C13309b1 adProperties, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13920pp configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        return new RewardedAdUnitData(adProperties, adUnitCommonData, configs);
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public C13309b1 getAdProperties() {
        return this.adProperties;
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: b */
    public JSONObject mo94278b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        JSONObject rewardedVideoSettings = providerSettings.getRewardedVideoSettings();
        Intrinsics.m151743i(rewardedVideoSettings, "providerSettings.rewardedVideoSettings");
        return rewardedVideoSettings;
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getAdUnitPrefix() {
        return this.adUnitPrefix;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardedAdUnitData)) {
            return false;
        }
        RewardedAdUnitData rewardedAdUnitData = (RewardedAdUnitData) other;
        return Intrinsics.m151739e(getAdProperties(), rewardedAdUnitData.getAdProperties()) && Intrinsics.m151739e(this.adUnitCommonData, rewardedAdUnitData.adUnitCommonData) && Intrinsics.m151739e(this.configs, rewardedAdUnitData.configs);
    }

    public int hashCode() {
        return (((getAdProperties().hashCode() * 31) + this.adUnitCommonData.hashCode()) * 31) + this.configs.hashCode();
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getManagerName() {
        return this.managerName;
    }

    @NotNull
    public String toString() {
        return "RewardedAdUnitData(adProperties=" + getAdProperties() + ", adUnitCommonData=" + this.adUnitCommonData + ", configs=" + this.configs + ')';
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final C13309b1 m94721x() {
        return getAdProperties();
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public final AdUnitCommonData m94722y() {
        return this.adUnitCommonData;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final C13920pp m94723z() {
        return this.configs;
    }
}
