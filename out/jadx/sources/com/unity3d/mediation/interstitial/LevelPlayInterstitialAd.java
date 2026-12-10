package com.unity3d.mediation.interstitial;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13364ck;
import com.json.C13633jo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0003\u001a\u00020\u0002J\u001c\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bR\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, m150671d2 = {"Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAd;", "", "", "loadAd", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "showAd", "", "isAdReady", "Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAdListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "a", "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "adUnitId", "Lcom/ironsource/ck;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/ck;", "interstitialInternalAd", "<init>", "(Ljava/lang/String;)V", "Companion", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class LevelPlayInterstitialAd {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13364ck interstitialInternalAd;

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m150671d2 = {"Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAd$Companion;", "", "()V", "isPlacementCapped", "", C13633jo.f100855d, "", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isPlacementCapped(@NotNull String placementName) {
            Intrinsics.m151744j(placementName, "placementName");
            return C13364ck.INSTANCE.m94038a(placementName);
        }
    }

    public LevelPlayInterstitialAd(@NotNull String adUnitId) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.adUnitId = adUnitId;
        C13364ck c13364ckM94039a = C13364ck.b.m94039a();
        this.interstitialInternalAd = c13364ckM94039a;
        c13364ckM94039a.m94021a(adUnitId);
    }

    @JvmStatic
    public static final boolean isPlacementCapped(@NotNull String str) {
        return INSTANCE.isPlacementCapped(str);
    }

    public static /* synthetic */ void showAd$default(LevelPlayInterstitialAd levelPlayInterstitialAd, Activity activity, String str, int i3, Object obj) {
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    public final boolean isAdReady() {
        return this.interstitialInternalAd.m94035h();
    }

    public final void loadAd() {
    }

    public final void setListener(@Nullable LevelPlayInterstitialAdListener listener) {
        this.interstitialInternalAd.m94020a(listener);
    }

    @JvmOverloads
    public final void showAd(@NotNull Activity activity) {
    }

    @JvmOverloads
    public final void showAd(@NotNull Activity activity, @Nullable String placementName) {
    }
}
