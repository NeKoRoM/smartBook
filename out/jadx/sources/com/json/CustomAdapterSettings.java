package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.l9, reason: from toString */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J1\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/l9;", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "customNetworkAdapterName", "customRewardedVideoAdapterName", "customInterstitialAdapterName", "customBannerAdapterName", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "h", "f", "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class CustomAdapterSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String customNetworkAdapterName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String customRewardedVideoAdapterName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String customInterstitialAdapterName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final String customBannerAdapterName;

    public CustomAdapterSettings() {
        this(null, null, null, null, 15, null);
    }

    public CustomAdapterSettings(@NotNull String customNetworkAdapterName, @NotNull String customRewardedVideoAdapterName, @NotNull String customInterstitialAdapterName, @NotNull String customBannerAdapterName) {
        Intrinsics.m151744j(customNetworkAdapterName, "customNetworkAdapterName");
        Intrinsics.m151744j(customRewardedVideoAdapterName, "customRewardedVideoAdapterName");
        Intrinsics.m151744j(customInterstitialAdapterName, "customInterstitialAdapterName");
        Intrinsics.m151744j(customBannerAdapterName, "customBannerAdapterName");
        this.customNetworkAdapterName = customNetworkAdapterName;
        this.customRewardedVideoAdapterName = customRewardedVideoAdapterName;
        this.customInterstitialAdapterName = customInterstitialAdapterName;
        this.customBannerAdapterName = customBannerAdapterName;
    }

    public /* synthetic */ CustomAdapterSettings(String str, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ CustomAdapterSettings m95840a(CustomAdapterSettings customAdapterSettings, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = customAdapterSettings.customNetworkAdapterName;
        }
        if ((i3 & 2) != 0) {
            str2 = customAdapterSettings.customRewardedVideoAdapterName;
        }
        if ((i3 & 4) != 0) {
            str3 = customAdapterSettings.customInterstitialAdapterName;
        }
        if ((i3 & 8) != 0) {
            str4 = customAdapterSettings.customBannerAdapterName;
        }
        return customAdapterSettings.m95841a(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CustomAdapterSettings m95841a(@NotNull String customNetworkAdapterName, @NotNull String customRewardedVideoAdapterName, @NotNull String customInterstitialAdapterName, @NotNull String customBannerAdapterName) {
        Intrinsics.m151744j(customNetworkAdapterName, "customNetworkAdapterName");
        Intrinsics.m151744j(customRewardedVideoAdapterName, "customRewardedVideoAdapterName");
        Intrinsics.m151744j(customInterstitialAdapterName, "customInterstitialAdapterName");
        Intrinsics.m151744j(customBannerAdapterName, "customBannerAdapterName");
        return new CustomAdapterSettings(customNetworkAdapterName, customRewardedVideoAdapterName, customInterstitialAdapterName, customBannerAdapterName);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCustomNetworkAdapterName() {
        return this.customNetworkAdapterName;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCustomRewardedVideoAdapterName() {
        return this.customRewardedVideoAdapterName;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCustomInterstitialAdapterName() {
        return this.customInterstitialAdapterName;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCustomBannerAdapterName() {
        return this.customBannerAdapterName;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m95846e() {
        return this.customBannerAdapterName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomAdapterSettings)) {
            return false;
        }
        CustomAdapterSettings customAdapterSettings = (CustomAdapterSettings) other;
        return Intrinsics.m151739e(this.customNetworkAdapterName, customAdapterSettings.customNetworkAdapterName) && Intrinsics.m151739e(this.customRewardedVideoAdapterName, customAdapterSettings.customRewardedVideoAdapterName) && Intrinsics.m151739e(this.customInterstitialAdapterName, customAdapterSettings.customInterstitialAdapterName) && Intrinsics.m151739e(this.customBannerAdapterName, customAdapterSettings.customBannerAdapterName);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m95847f() {
        return this.customInterstitialAdapterName;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m95848g() {
        return this.customNetworkAdapterName;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m95849h() {
        return this.customRewardedVideoAdapterName;
    }

    public int hashCode() {
        return (((((this.customNetworkAdapterName.hashCode() * 31) + this.customRewardedVideoAdapterName.hashCode()) * 31) + this.customInterstitialAdapterName.hashCode()) * 31) + this.customBannerAdapterName.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomAdapterSettings(customNetworkAdapterName=" + this.customNetworkAdapterName + ", customRewardedVideoAdapterName=" + this.customRewardedVideoAdapterName + ", customInterstitialAdapterName=" + this.customInterstitialAdapterName + ", customBannerAdapterName=" + this.customBannerAdapterName + ')';
    }
}
