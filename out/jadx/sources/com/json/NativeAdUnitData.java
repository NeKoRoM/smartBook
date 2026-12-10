package com.json;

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

/* JADX INFO: renamed from: com.ironsource.yl, reason: from toString */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b'\u0010%¨\u0006+"}, m150671d2 = {"Lcom/ironsource/yl;", "Lcom/ironsource/s1;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/b1;", "x", "Lcom/ironsource/r1;", "y", "Lcom/ironsource/jl;", "z", "adProperties", "adUnitCommonData", C13588if.f100694p, "a", "", "toString", "", "hashCode", "", "other", "", "equals", "u", "Lcom/ironsource/b1;", "()Lcom/ironsource/b1;", "v", "Lcom/ironsource/r1;", "A", "()Lcom/ironsource/r1;", "w", "Lcom/ironsource/jl;", "B", "()Lcom/ironsource/jl;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "adUnitPrefix", CampaignEx.JSON_KEY_AD_K, "managerName", "<init>", "(Lcom/ironsource/b1;Lcom/ironsource/r1;Lcom/ironsource/jl;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class NativeAdUnitData extends AbstractC14007s1 {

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
    private final C13630jl configs;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    private final String adUnitPrefix;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final String managerName;

    /* JADX INFO: renamed from: com.ironsource.yl$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/yl$a;", "", "Lcom/ironsource/b1;", "adProperties", "Lcom/ironsource/ak;", "levelPlayConfig", "Lcom/ironsource/yl;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final NativeAdUnitData m99086a(@NotNull C13309b1 adProperties, @Nullable C13291ak levelPlayConfig) {
            List<C13991rm> listN;
            C13371cr c13371crM93766d;
            Intrinsics.m151744j(adProperties, "adProperties");
            AbstractC14007s1.Companion companion = AbstractC14007s1.INSTANCE;
            C13735m8 c13735m8M94103c = (levelPlayConfig == null || (c13371crM93766d = levelPlayConfig.m93766d()) == null) ? null : c13371crM93766d.m94103c();
            C13630jl nativeAdConfigurations = c13735m8M94103c != null ? c13735m8M94103c.getNativeAdConfigurations() : null;
            if (nativeAdConfigurations == null) {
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
            return new NativeAdUnitData(adProperties, new AdUnitCommonData(userIdForNetworks, arrayList, c13709ljM95904b), nativeAdConfigurations);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdUnitData(@NotNull C13309b1 adProperties, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13630jl configs) {
        super(adProperties, true, adUnitCommonData.m97668f(), adUnitCommonData.m97666d(), adUnitCommonData.m97667e(), configs.getAuctionSettings(), configs.getAdaptersSmartLoadAmount(), (int) (configs.getAdaptersSmartLoadTimeoutInMills() / ((long) 1000)), configs.getBidderExclusive(), configs.getDelayLoadFailure(), -1, new C13501g2(C13501g2.a.MANUAL, configs.getAuctionSettings().m94989j(), configs.getAuctionSettings().m94981b(), -1L), configs.getMCollectBiddingDataAsyncEnabled(), configs.getMCollectBiddingDataTimeout(), configs.getMProvidersParallelInit(), configs.getMWaitUntilAllProvidersFinishInit(), configs.getMSharedManagersThread(), false, 131072, null);
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        this.adProperties = adProperties;
        this.adUnitCommonData = adUnitCommonData;
        this.configs = configs;
        this.adUnitPrefix = "NA";
        this.managerName = C13328bk.MADU_NT_MANAGER_NAME;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ NativeAdUnitData m99079a(NativeAdUnitData nativeAdUnitData, C13309b1 c13309b1, AdUnitCommonData adUnitCommonData, C13630jl c13630jl, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            c13309b1 = nativeAdUnitData.getAdProperties();
        }
        if ((i3 & 2) != 0) {
            adUnitCommonData = nativeAdUnitData.adUnitCommonData;
        }
        if ((i3 & 4) != 0) {
            c13630jl = nativeAdUnitData.configs;
        }
        return nativeAdUnitData.m99082a(c13309b1, adUnitCommonData, c13630jl);
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final AdUnitCommonData getAdUnitCommonData() {
        return this.adUnitCommonData;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final C13630jl getConfigs() {
        return this.configs;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final NativeAdUnitData m99082a(@NotNull C13309b1 adProperties, @NotNull AdUnitCommonData adUnitCommonData, @NotNull C13630jl configs) {
        Intrinsics.m151744j(adProperties, "adProperties");
        Intrinsics.m151744j(adUnitCommonData, "adUnitCommonData");
        Intrinsics.m151744j(configs, "configs");
        return new NativeAdUnitData(adProperties, adUnitCommonData, configs);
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
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        Intrinsics.m151743i(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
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
        if (!(other instanceof NativeAdUnitData)) {
            return false;
        }
        NativeAdUnitData nativeAdUnitData = (NativeAdUnitData) other;
        return Intrinsics.m151739e(getAdProperties(), nativeAdUnitData.getAdProperties()) && Intrinsics.m151739e(this.adUnitCommonData, nativeAdUnitData.adUnitCommonData) && Intrinsics.m151739e(this.configs, nativeAdUnitData.configs);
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
        return "NativeAdUnitData(adProperties=" + getAdProperties() + ", adUnitCommonData=" + this.adUnitCommonData + ", configs=" + this.configs + ')';
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public final C13309b1 m99083x() {
        return getAdProperties();
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public final AdUnitCommonData m99084y() {
        return this.adUnitCommonData;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final C13630jl m99085z() {
        return this.configs;
    }
}
