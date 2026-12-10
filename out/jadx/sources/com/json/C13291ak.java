package com.json;

import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.model.InterstitialPlacement;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ak */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006J\u0006\u0010\u0011\u001a\u00020\u0010J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\tJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\b\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u0019¨\u0006\u001e"}, m150671d2 = {"Lcom/ironsource/ak;", "Lcom/ironsource/bq;", "", "l", "Lcom/unity3d/mediation/LevelPlay$AdFormat;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "", "Lcom/ironsource/rm;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "adUnitId", "a", "Lcom/ironsource/c7$b;", "Lcom/ironsource/uc$a;", "Lcom/unity3d/mediation/LevelPlayAdSize;", "h", "", "j", C13633jo.f100855d, "Lcom/ironsource/mediationsdk/model/Placement;", CampaignEx.JSON_KEY_AD_K, "Lcom/ironsource/ok;", "tools", "Lcom/ironsource/q1;", "Lcom/ironsource/eo;", "", "i", "sdkConfig", "<init>", "(Lcom/ironsource/bq;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13291ak extends C13334bq {

    /* JADX INFO: renamed from: com.ironsource.ak$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f99293a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f99293a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13291ak(@NotNull C13334bq sdkConfig) {
        super(sdkConfig);
        Intrinsics.m151744j(sdkConfig, "sdkConfig");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a A[PHI: r8
      0x007a: PHI (r8v18 java.lang.Boolean) = (r8v4 java.lang.Boolean), (r8v13 java.lang.Boolean), (r8v19 java.lang.Boolean) binds: [B:28:0x0078, B:34:0x00a3, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC13351c7.Config m93550a(@NotNull String adUnitId) {
        Integer numM96042b;
        Boolean boolM96044d;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Intrinsics.m151744j(adUnitId, "adUnitId");
        C13733m6 bannerConfigurations = getSdkInitResponse().getConfigurations().getBannerConfigurations();
        C13733m6.b bVar = bannerConfigurations.m96038a().get(adUnitId);
        int iIntValue = ((bVar == null || (numM96042b = bVar.getCom.ironsource.o6.a java.lang.String()) == null) && (numM96042b = bannerConfigurations.getFeatures().getCom.ironsource.o6.a java.lang.String()) == null) ? 60 : numM96042b.intValue();
        C13733m6.b bVar2 = bannerConfigurations.m96038a().get(adUnitId);
        if ((bVar2 == null || (boolM96044d = bVar2.getIsAutoRefresh()) == null) && (boolM96044d = bannerConfigurations.getFeatures().getIsAutoRefresh()) == null) {
            zBooleanValue = iIntValue > 0;
        } else {
            zBooleanValue = boolM96044d.booleanValue();
        }
        C13733m6.b bVar3 = bannerConfigurations.m96038a().get(adUnitId);
        if ((bVar3 == null || (boolM96045e = bVar3.getIsLoadWhileShow()) == null) && (boolM96045e = bannerConfigurations.getFeatures().getIsLoadWhileShow()) == null) {
            C13894p c13894p = getSdkInitResponse().getConfigurations().getApplicationConfigurations().getAuctionSettings().m97566a().get(LevelPlay.AdFormat.BANNER);
            Boolean boolM96045e = c13894p != null ? c13894p.getIsLoadWhileShow() : null;
            zBooleanValue2 = boolM96045e != null ? boolM96045e.booleanValue() : false;
        }
        return new AbstractC13351c7.Config(zBooleanValue2 ? AbstractC13351c7.c.TIMED_SHOW : AbstractC13351c7.c.TIMED_LOAD, ((long) iIntValue) * 1000, zBooleanValue);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Placement m93551a(@NotNull LevelPlay.AdFormat adFormat, @Nullable String placementName) {
        InterstitialPlacement interstitialPlacementM95180a;
        String str;
        Intrinsics.m151744j(adFormat, "adFormat");
        int i3 = a.f99293a[adFormat.ordinal()];
        if (i3 == 1) {
            C13920pp rewardedVideoConfigurations = m93766d().m94103c().getRewardedVideoConfigurations();
            if (rewardedVideoConfigurations != null) {
                Placement placementM97491a = rewardedVideoConfigurations.m97491a(placementName);
                if (placementM97491a == null) {
                    placementM97491a = rewardedVideoConfigurations.m97490a();
                }
                if (placementM97491a != null) {
                    return new Placement(placementM97491a.getCom.ironsource.v8.j java.lang.String(), placementM97491a.getPlacementName(), placementM97491a.getIsDefault(), placementM97491a.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String(), placementM97491a.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_AMOUNT java.lang.String(), placementM97491a.getPlacementAvailabilitySettings());
                }
            }
            throw new IllegalStateException("Error getting " + adFormat + " configurations");
        }
        if (i3 == 2) {
            C13554hi interstitialConfigurations = m93766d().m94103c().getInterstitialConfigurations();
            if (interstitialConfigurations == null || (interstitialPlacementM95180a = interstitialConfigurations.m95180a(placementName)) == null) {
                return null;
            }
            Intrinsics.m151743i(interstitialPlacementM95180a, "getInterstitialPlacement(placementName)");
            return new Placement(interstitialPlacementM95180a);
        }
        if (i3 == 3) {
            C13827n6 bannerConfigurations = m93766d().m94103c().getBannerConfigurations();
            if (bannerConfigurations == null) {
                throw new IllegalStateException("Error getting " + adFormat + " configurations");
            }
            C13315b7 c13315b7M97069a = bannerConfigurations.m97069a(placementName);
            if (c13315b7M97069a == null) {
                c13315b7M97069a = bannerConfigurations.m97079j();
                str = "config.defaultBannerPlacement";
            } else {
                str = "config.getBannerPlacemen…ig.defaultBannerPlacement";
            }
            Intrinsics.m151743i(c13315b7M97069a, str);
            return new Placement(c13315b7M97069a);
        }
        if (i3 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        C13630jl nativeAdConfigurations = m93766d().m94103c().getNativeAdConfigurations();
        if (nativeAdConfigurations != null && placementName != null) {
            C14146ul c14146ulM95529a = nativeAdConfigurations.m95529a(placementName);
            if (c14146ulM95529a == null) {
                c14146ulM95529a = nativeAdConfigurations.m95545e();
            }
            if (c14146ulM95529a != null) {
                return new Placement(c14146ulM95529a);
            }
        }
        throw new IllegalStateException("Error getting " + adFormat + " configurations");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C13933q1 m93552a(@NotNull C13878ok tools) {
        Intrinsics.m151744j(tools, "tools");
        return new C13933q1(tools, getSdkInitResponse().getConfigurations().getInterstitialConfigurations().m94908a());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<String> m93553a(@NotNull LevelPlay.AdFormat adFormat) {
        Map<String, C13919po.b> mapM97488a;
        Set<String> setKeySet;
        List<String> listO1;
        Intrinsics.m151744j(adFormat, "adFormat");
        C13919po.a aVar = getSdkInitResponse().getProviderOrder().m97487a().get(adFormat);
        return (aVar == null || (mapM97488a = aVar.m97488a()) == null || (setKeySet = mapM97488a.keySet()) == null || (listO1 = CollectionsKt.m151137o1(setKeySet)) == null) ? CollectionsKt.m151042n() : listO1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m93554a(@NotNull String adUnitId, @NotNull LevelPlay.AdFormat adFormat) {
        Map<String, C13919po.b> mapM97488a;
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(adFormat, "adFormat");
        C13919po.a aVar = getSdkInitResponse().getProviderOrder().m97487a().get(adFormat);
        return (aVar == null || (mapM97488a = aVar.m97488a()) == null || !mapM97488a.containsKey(adUnitId)) ? false : true;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C13449eo m93555b(@NotNull C13878ok tools) {
        Intrinsics.m151744j(tools, "tools");
        return new C13449eo(tools, getSdkInitResponse().getConfigurations().getInterstitialConfigurations().m94911d());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC14137uc.Config m93556b(@NotNull String adUnitId) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        getSdkInitResponse().getConfigurations().getInterstitialConfigurations();
        return new AbstractC14137uc.Config(AbstractC14137uc.c.MANUAL_LOAD);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C13991rm> m93557b(@NotNull LevelPlay.AdFormat adFormat) {
        Map<String, C13919po.b> mapM97488a;
        Set<String> setKeySet;
        List<C13991rm> listL0;
        Intrinsics.m151744j(adFormat, "adFormat");
        C13919po.a aVar = getSdkInitResponse().getProviderOrder().m97487a().get(adFormat);
        if (aVar != null && (mapM97488a = aVar.m97488a()) != null && (setKeySet = mapM97488a.keySet()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(m93558b(adFormat, (String) it.next()));
            }
            List listA = CollectionsKt.m151054A(arrayList);
            if (listA != null && (listL0 = CollectionsKt.m151130l0(listA)) != null) {
                return listL0;
            }
        }
        return CollectionsKt.m151042n();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C13991rm> m93558b(@NotNull LevelPlay.AdFormat adFormat, @NotNull String adUnitId) {
        Map<String, C13919po.b> mapM97488a;
        C13919po.b bVar;
        List<String> listM97489a;
        Intrinsics.m151744j(adFormat, "adFormat");
        Intrinsics.m151744j(adUnitId, "adUnitId");
        C13919po.a aVar = getSdkInitResponse().getProviderOrder().m97487a().get(adFormat);
        if (aVar == null || (mapM97488a = aVar.m97488a()) == null || (bVar = mapM97488a.get(adUnitId)) == null || (listM97489a = bVar.m97489a()) == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM97489a.iterator();
        while (it.hasNext()) {
            C13991rm c13991rm = getSdkInitResponse().getProviderSettings().m97777a().get((String) it.next());
            if (c13991rm != null) {
                arrayList.add(c13991rm);
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final List<LevelPlayAdSize> m93559h() {
        List<String> listM96041a = getSdkInitResponse().getConfigurations().getBannerConfigurations().getFeatures().m96041a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM96041a, 10));
        Iterator<T> it = listM96041a.iterator();
        while (it.hasNext()) {
            arrayList.add(LevelPlayAdSize.INSTANCE.createAdSize$mediationsdk_release((String) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final long m93560i() {
        long jM94916c = getSdkInitResponse().getConfigurations().getInterstitialConfigurations().getFeatures().getExpiredDurationInMinutes();
        return jM94916c > 0 ? TimeUnit.MINUTES.toMillis(jM94916c) : jM94916c;
    }

    /* JADX INFO: renamed from: j */
    public final float m93561j() {
        return getSdkInitResponse().getConfigurations().getBannerConfigurations().getFeatures().getMaxScreenHeightPercentage();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m93562k() {
        C13345c1 adQualityConfigurations = m93766d().m94103c().getAdQualityConfigurations();
        return adQualityConfigurations != null && adQualityConfigurations.m93788a();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m93563l() {
        return getSdkInitResponse().getConfigurations().getApplicationConfigurations().getIntegration();
    }
}
