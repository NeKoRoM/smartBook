package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.l7 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\u0010\u0011\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0011\u001a\u00060\rj\u0002`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/l7;", "Lcom/ironsource/x2;", "Lcom/ironsource/oo;", "providerName", "Lcom/ironsource/eh;", "a", "Lcom/ironsource/m8;", "Lcom/ironsource/m8;", "adFormatConfigurations", "Lcom/ironsource/so;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/so;", "providerSettingsHolder", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/unity3d/ironsourceads/internal/AdFormat;", "c", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "<init>", "(Lcom/ironsource/m8;Lcom/ironsource/so;Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13690l7 implements InterfaceC14238x2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13735m8 adFormatConfigurations;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final C14075so providerSettingsHolder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adFormat;

    /* JADX INFO: renamed from: com.ironsource.l7$a */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f101078a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f101078a = iArr;
        }
    }

    public C13690l7(@NotNull C13735m8 adFormatConfigurations, @Nullable C14075so c14075so, @NotNull IronSource.AD_UNIT adFormat) {
        Intrinsics.m151744j(adFormatConfigurations, "adFormatConfigurations");
        Intrinsics.m151744j(adFormat, "adFormat");
        this.adFormatConfigurations = adFormatConfigurations;
        this.providerSettingsHolder = c14075so;
        this.adFormat = adFormat;
    }

    @Override // com.json.InterfaceC14238x2
    @Nullable
    /* JADX INFO: renamed from: a */
    public InterfaceC13435eh mo95835a(@NotNull InterfaceC13882oo providerName) {
        NetworkSettings networkSettingsM98267b;
        C13920pp rewardedVideoConfigurations;
        Intrinsics.m151744j(providerName, "providerName");
        C14075so c14075so = this.providerSettingsHolder;
        if (c14075so == null || (networkSettingsM98267b = c14075so.m98267b(providerName.value())) == null) {
            return null;
        }
        int i3 = a.f101078a[this.adFormat.ordinal()];
        if (i3 == 1) {
            C13827n6 bannerConfigurations = this.adFormatConfigurations.getBannerConfigurations();
            if (bannerConfigurations != null) {
                return new C14094t6(new C14164v2(networkSettingsM98267b, networkSettingsM98267b.getBannerSettings(), this.adFormat), bannerConfigurations);
            }
            return null;
        }
        if (i3 != 2) {
            if (i3 == 3 && (rewardedVideoConfigurations = this.adFormatConfigurations.getRewardedVideoConfigurations()) != null) {
                return new C14297yo(new C14164v2(networkSettingsM98267b, networkSettingsM98267b.getRewardedVideoSettings(), this.adFormat), rewardedVideoConfigurations);
            }
            return null;
        }
        C13554hi interstitialConfigurations = this.adFormatConfigurations.getInterstitialConfigurations();
        if (interstitialConfigurations != null) {
            return new C13664ki(new C14164v2(networkSettingsM98267b, networkSettingsM98267b.getInterstitialSettings(), this.adFormat), interstitialConfigurations);
        }
        return null;
    }
}
