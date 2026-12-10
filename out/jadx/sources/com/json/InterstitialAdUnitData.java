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

/* JADX INFO: renamed from: com.ironsource.di, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u0000 \r2\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\fHÆ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003R\u001a\u0010\u000e\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0005\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010,\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b+\u0010)¨\u0006/"}, m150671d2 = {"Lcom/ironsource/di;", "Lcom/ironsource/s1;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/b1;", "x", "", "y", "Lcom/ironsource/r1;", "z", "Lcom/ironsource/hi;", "A", "adProperties", "isPublisherLoad", "adUnitCommonData", C13588if.f100694p, "a", "", "toString", "", "hashCode", "", "other", "equals", "u", "Lcom/ironsource/b1;", "()Lcom/ironsource/b1;", "v", "Z", "()Z", "w", "Lcom/ironsource/r1;", "B", "()Lcom/ironsource/r1;", "Lcom/ironsource/hi;", "C", "()Lcom/ironsource/hi;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "adUnitPrefix", CampaignEx.JSON_KEY_AD_K, "managerName", "<init>", "(Lcom/ironsource/b1;ZLcom/ironsource/r1;Lcom/ironsource/hi;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class InterstitialAdUnitData extends AbstractC14007s1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final C13309b1 adProperties;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final boolean isPublisherLoad;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    private final AdUnitCommonData adUnitCommonData;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13554hi configs;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final String adUnitPrefix;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    private final String managerName;

    /* JADX INFO: renamed from: com.ironsource.di$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/di$a;", "", "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/ak;", "levelPlayConfig", "", "isPublisherLoad", "Lcom/ironsource/di;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterstitialAdUnitData m94285a(@NotNull C13309b1 adProperties, @Nullable C13291ak levelPlayConfig, boolean isPublisherLoad) {
            List<C13991rm> listN;
            C13371cr c13371crM93766d;
            Intrinsics.m151744j(adProperties, "adProperties");
            AbstractC14007s1.Companion companion = AbstractC14007s1.INSTANCE;
            C13735m8 c13735m8M94103c = (levelPlayConfig == null || (c13371crM93766d = levelPlayConfig.m93766d()) == null) ? null : c13371crM93766d.m94103c();
            C13554hi interstitialConfigurations = c13735m8M94103c != null ? c13735m8M94103c.getInterstitialConfigurations() : null;
            if (interstitialConfigurations == null) {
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
            return new InterstitialAdUnitData(adProperties, isPublisherLoad, new AdUnitCommonData(userIdForNetworks, arrayList, c13709ljM95904b), interstitialConfigurations);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialAdUnitData(@NotNull C13309b1 adProperties, boolean z2, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13554hi configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        String strM97668f = adUnitCommonData.m97668f();
        List<NetworkSettings> listM97666d = adUnitCommonData.m97666d();
        C13709lj c13709ljM97667e = adUnitCommonData.m97667e();
        C13541h5 c13541h5M95187g = configs.m95187g();
        Intrinsics.m151743i(c13541h5M95187g, "configs.interstitialAuctionSettings");
        super(adProperties, z2, strM97668f, listM97666d, c13709ljM97667e, c13541h5M95187g, configs.m95183c(), configs.m95184d(), configs.m95186f(), configs.m95182b(), -1, new C13501g2(C13501g2.a.MANUAL, configs.m95187g().m94989j(), configs.m95187g().m94981b(), -1L), configs.m95188h(), configs.m95189i(), configs.m95192l(), configs.m95194n(), configs.m95193m(), false, 131072, null);
        this.adProperties = adProperties;
        this.isPublisherLoad = z2;
        this.adUnitCommonData = adUnitCommonData;
        this.configs = configs;
        this.adUnitPrefix = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.managerName = C13328bk.MADU_IS_MANAGER_NAME;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterstitialAdUnitData m94272a(InterstitialAdUnitData interstitialAdUnitData, C13309b1 c13309b1, boolean z2, AdUnitCommonData adUnitCommonData, C13554hi c13554hi, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            c13309b1 = interstitialAdUnitData.getAdProperties();
        }
        if ((i3 & 2) != 0) {
            z2 = interstitialAdUnitData.getIsPublisherLoad();
        }
        if ((i3 & 4) != 0) {
            adUnitCommonData = interstitialAdUnitData.adUnitCommonData;
        }
        if ((i3 & 8) != 0) {
            c13554hi = interstitialAdUnitData.configs;
        }
        return interstitialAdUnitData.m94276a(c13309b1, z2, adUnitCommonData, c13554hi);
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final C13554hi getConfigs() {
        return this.configs;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final AdUnitCommonData getAdUnitCommonData() {
        return this.adUnitCommonData;
    }

    @NotNull
    /* JADX INFO: renamed from: C */
    public final C13554hi m94275C() {
        return this.configs;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterstitialAdUnitData m94276a(@NotNull C13309b1 adProperties, boolean isPublisherLoad, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13554hi configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        return new InterstitialAdUnitData(adProperties, isPublisherLoad, adUnitCommonData, configs);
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
        JSONObject interstitialSettings = providerSettings.getInterstitialSettings();
        Intrinsics.m151743i(interstitialSettings, "providerSettings.interstitialSettings");
        return interstitialSettings;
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
        if (!(other instanceof InterstitialAdUnitData)) {
            return false;
        }
        InterstitialAdUnitData interstitialAdUnitData = (InterstitialAdUnitData) other;
        return Intrinsics.m151739e(getAdProperties(), interstitialAdUnitData.getAdProperties()) && getIsPublisherLoad() == interstitialAdUnitData.getIsPublisherLoad() && Intrinsics.m151739e(this.adUnitCommonData, interstitialAdUnitData.adUnitCommonData) && Intrinsics.m151739e(this.configs, interstitialAdUnitData.configs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = getAdProperties().hashCode() * 31;
        boolean isPublisherLoad = getIsPublisherLoad();
        ?? r2 = isPublisherLoad;
        if (isPublisherLoad) {
            r2 = 1;
        }
        return ((((iHashCode + r2) * 31) + this.adUnitCommonData.hashCode()) * 31) + this.configs.hashCode();
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getManagerName() {
        return this.managerName;
    }

    @NotNull
    public String toString() {
        return "InterstitialAdUnitData(adProperties=" + getAdProperties() + ", isPublisherLoad=" + getIsPublisherLoad() + ", adUnitCommonData=" + this.adUnitCommonData + ", configs=" + this.configs + ')';
    }

    @Override // com.json.AbstractC14007s1
    /* JADX INFO: renamed from: v, reason: from getter */
    public boolean getIsPublisherLoad() {
        return this.isPublisherLoad;
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final C13309b1 m94282x() {
        return getAdProperties();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m94283y() {
        return getIsPublisherLoad();
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final AdUnitCommonData m94284z() {
        return this.adUnitCommonData;
    }
}
