package com.json;

import com.json.environment.ContextProvider;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.model.NetworkSettings;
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

/* JADX INFO: renamed from: com.ironsource.f6, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007B'\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b/\u00100J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\t\u0010\u000f\u001a\u00020\u000eHÆ\u0003J1\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u000eHÆ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0016HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003R\u001a\u0010\u0010\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b-\u0010+¨\u00061"}, m150671d2 = {"Lcom/ironsource/f6;", "Lcom/ironsource/s1;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "a", "Lcom/ironsource/c6;", "x", "", "y", "Lcom/ironsource/r1;", "z", "Lcom/ironsource/n6;", "A", "adProperties", "isPublisherLoad", "adUnitCommonData", C13588if.f100694p, "", "toString", "", "hashCode", "", "other", "equals", "u", "Lcom/ironsource/c6;", "B", "()Lcom/ironsource/c6;", "v", "Z", "()Z", "w", "Lcom/ironsource/r1;", "C", "()Lcom/ironsource/r1;", "Lcom/ironsource/n6;", "D", "()Lcom/ironsource/n6;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "adUnitPrefix", CampaignEx.JSON_KEY_AD_K, "managerName", "<init>", "(Lcom/ironsource/c6;ZLcom/ironsource/r1;Lcom/ironsource/n6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class BannerAdUnitData extends AbstractC14007s1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final C13350c6 adProperties;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final boolean isPublisherLoad;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    private final AdUnitCommonData adUnitCommonData;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    private final C13827n6 configs;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final String adUnitPrefix;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    private final String managerName;

    /* JADX INFO: renamed from: com.ironsource.f6$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/f6$a;", "", "Lcom/ironsource/c6;", "adProperties", "Lcom/ironsource/ak;", "levelPlayConfig", "", "isPublisherLoad", "Lcom/ironsource/f6;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final BannerAdUnitData m94625a(@NotNull C13350c6 adProperties, @Nullable C13291ak levelPlayConfig, boolean isPublisherLoad) {
            List<C13991rm> listN;
            C13371cr c13371crM93766d;
            Intrinsics.m151744j(adProperties, "adProperties");
            AbstractC14007s1.Companion aVar = AbstractC14007s1.INSTANCE;
            C13735m8 c13735m8M94103c = (levelPlayConfig == null || (c13371crM93766d = levelPlayConfig.m93766d()) == null) ? null : c13371crM93766d.m94103c();
            C13827n6 bannerConfigurations = c13735m8M94103c != null ? c13735m8M94103c.getBannerConfigurations() : null;
            if (bannerConfigurations == null) {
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
            return new BannerAdUnitData(adProperties, isPublisherLoad, new AdUnitCommonData(userIdForNetworks, arrayList, c13709ljM95904b), bannerConfigurations);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerAdUnitData(@NotNull C13350c6 adProperties, boolean z2, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13827n6 configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        String strM97668f = adUnitCommonData.m97668f();
        List<NetworkSettings> listM97666d = adUnitCommonData.m97666d();
        C13709lj c13709ljM97667e = adUnitCommonData.m97667e();
        C13541h5 c13541h5M97073d = configs.m97073d();
        Intrinsics.m151743i(c13541h5M97073d, "configs.bannerAuctionSettings");
        super(adProperties, z2, strM97668f, listM97666d, c13709ljM97667e, c13541h5M97073d, configs.m97068a(), (int) (configs.m97071b() / ((long) 1000)), configs.m97072c(), configs.m97076g(), -1, new C13501g2(C13501g2.a.MANUAL_WITH_AUTOMATIC_RELOAD, configs.m97073d().m94989j(), configs.m97073d().m94981b(), 1000 * ((long) configs.m97078i())), configs.m97074e(), configs.m97075f(), configs.m97082m(), configs.m97084o(), configs.m97083n(), false, 131072, null);
        this.adProperties = adProperties;
        this.isPublisherLoad = z2;
        this.adUnitCommonData = adUnitCommonData;
        this.configs = configs;
        this.adUnitPrefix = "BN";
        this.managerName = C13328bk.MADU_BN_MANAGER_NAME;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ BannerAdUnitData m94615a(BannerAdUnitData bannerAdUnitData, C13350c6 c13350c6, boolean z2, AdUnitCommonData adUnitCommonData, C13827n6 c13827n6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            c13350c6 = bannerAdUnitData.mo94277b();
        }
        if ((i3 & 2) != 0) {
            z2 = bannerAdUnitData.getIsPublisherLoad();
        }
        if ((i3 & 4) != 0) {
            adUnitCommonData = bannerAdUnitData.adUnitCommonData;
        }
        if ((i3 & 8) != 0) {
            c13827n6 = bannerAdUnitData.configs;
        }
        return bannerAdUnitData.m94620a(c13350c6, z2, adUnitCommonData, c13827n6);
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final C13827n6 getConfigs() {
        return this.configs;
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter and merged with bridge method [inline-methods] */
    public C13350c6 getAdProperties() {
        return this.adProperties;
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final AdUnitCommonData getAdUnitCommonData() {
        return this.adUnitCommonData;
    }

    @NotNull
    /* JADX INFO: renamed from: D */
    public final C13827n6 m94619D() {
        return this.configs;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final BannerAdUnitData m94620a(@NotNull C13350c6 adProperties, boolean isPublisherLoad, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13827n6 configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        return new BannerAdUnitData(adProperties, isPublisherLoad, adUnitCommonData, configs);
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: a */
    public AdData mo94621a(@NotNull NetworkSettings providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        AdData adDataCreateAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(mo94278b(providerSettings), mo94277b().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), getUserId(), new IronSourceBannerLayout(ContextProvider.getInstance().getCurrentActiveActivity(), new C13537h1().m94964b(mo94277b().getCom.ironsource.v8.h.O java.lang.String())));
        Intrinsics.m151743i(adDataCreateAdDataForNetworkAdapter, "createAdDataForNetworkAd…ze(adProperties.adSize)))");
        return adDataCreateAdDataForNetworkAdapter;
    }

    @Override // com.json.AbstractC14007s1
    @NotNull
    /* JADX INFO: renamed from: b */
    public JSONObject mo94278b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        JSONObject bannerSettings = providerSettings.getBannerSettings();
        Intrinsics.m151743i(bannerSettings, "providerSettings.bannerSettings");
        return bannerSettings;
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
        if (!(other instanceof BannerAdUnitData)) {
            return false;
        }
        BannerAdUnitData bannerAdUnitData = (BannerAdUnitData) other;
        return Intrinsics.m151739e(mo94277b(), bannerAdUnitData.mo94277b()) && getIsPublisherLoad() == bannerAdUnitData.getIsPublisherLoad() && Intrinsics.m151739e(this.adUnitCommonData, bannerAdUnitData.adUnitCommonData) && Intrinsics.m151739e(this.configs, bannerAdUnitData.configs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = mo94277b().hashCode() * 31;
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
        return "BannerAdUnitData(adProperties=" + mo94277b() + ", isPublisherLoad=" + getIsPublisherLoad() + ", adUnitCommonData=" + this.adUnitCommonData + ", configs=" + this.configs + ')';
    }

    @Override // com.json.AbstractC14007s1
    /* JADX INFO: renamed from: v, reason: from getter */
    public boolean getIsPublisherLoad() {
        return this.isPublisherLoad;
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final C13350c6 m94622x() {
        return mo94277b();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m94623y() {
        return getIsPublisherLoad();
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final AdUnitCommonData m94624z() {
        return this.adUnitCommonData;
    }
}
