package com.json;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ck */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00102\u00020\u0001:\u0002\u0005\u0017B5\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!\u0012\b\b\u0002\u0010)\u001a\u00020%\u0012\b\b\u0002\u0010-\u001a\u00020*\u0012\b\b\u0002\u00100\u001a\u00020.¢\u0006\u0004\b?\u0010@J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0005\u0010\bJ\u0006\u0010\t\u001a\u00020\u0004J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0004J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u001bJ\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0017\u0010\u001cR\u0017\u0010 \u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0017\u0010$\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b\u0019\u0010#R\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010-\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b\u0016\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010/R\"\u00105\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b\u0013\u00103\"\u0004\b\u0005\u00104R$\u0010:\u001a\u0004\u0018\u0001068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u00107\u001a\u0004\b\u0005\u00108\"\u0004\b\u0005\u00109R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010;\u001a\u0004\b1\u0010<\"\u0004\b\u0017\u0010=R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010>¨\u0006A"}, m150671d2 = {"Lcom/ironsource/ck;", "Lcom/ironsource/lh;", "Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAdListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "Lcom/ironsource/ci;", "state", "(Lcom/ironsource/ci;)V", "i", "Landroid/app/Activity;", "activity", "", C13633jo.f100855d, "", "h", "j", "Lcom/unity3d/mediation/LevelPlayAdInfo;", "adInfo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/unity3d/mediation/LevelPlayAdError;", "error", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onAdInfoChanged", "e", "(Lcom/unity3d/mediation/LevelPlayAdInfo;)V", "(Lcom/unity3d/mediation/LevelPlayAdError;)V", "(Lcom/unity3d/mediation/LevelPlayAdError;Lcom/unity3d/mediation/LevelPlayAdInfo;)V", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "()Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/kh;", "Lcom/ironsource/kh;", "()Lcom/ironsource/kh;", "interstitialAdControllerFactory", "Lcom/ironsource/me;", "Lcom/ironsource/me;", "g", "()Lcom/ironsource/me;", "mediationServicesProvider", "Lcom/ironsource/wd;", "Lcom/ironsource/wd;", "()Lcom/ironsource/wd;", "adUnitCappingProvider", "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "currentTimeProvider", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "adUnitId", "Lcom/ironsource/jh;", "Lcom/ironsource/jh;", "()Lcom/ironsource/jh;", "(Lcom/ironsource/jh;)V", "adController", "Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAdListener;", "()Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAdListener;", "(Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAdListener;)V", "Lcom/ironsource/ci;", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/kh;Lcom/ironsource/me;Lcom/ironsource/wd;Lcom/ironsource/k9;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13364ck implements InterfaceC13700lh {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13663kh interstitialAdControllerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13741me mediationServicesProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14212wd adUnitCappingProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private String adUnitId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private C13626jh adController;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private LevelPlayInterstitialAdListener listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private InterfaceC13362ci state;

    /* JADX INFO: renamed from: com.ironsource.ck$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/ck$a;", "", "", C13633jo.f100855d, "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m94038a(@NotNull String placementName) {
            boolean zM94641d;
            C13609j0 adInteraction;
            String strM94642e;
            Intrinsics.m151744j(placementName, "placementName");
            C13647k1 c13647k1M95611a = C13647k1.a.m95611a(IronSource.AD_UNIT.INTERSTITIAL, C14237x1.b.MEDIATION);
            if (c13647k1M95611a.m95610h()) {
                CappingStatus cappingStatusMo94311a = C13439el.INSTANCE.m94448d().mo94439w().mo94311a(placementName, LevelPlay.AdFormat.INTERSTITIAL);
                zM94641d = cappingStatusMo94311a.m94641d();
                adInteraction = c13647k1M95611a.getEventSender().getAdInteraction();
                strM94642e = cappingStatusMo94311a.m94642e();
            } else {
                adInteraction = c13647k1M95611a.getEventSender().getAdInteraction();
                strM94642e = "SDK is not initialized";
                zM94641d = false;
            }
            adInteraction.m95430a(placementName, strM94642e, zM94641d);
            return zM94641d;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ck$b */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/ck$b;", "", "Lcom/ironsource/ck;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f99583a = new b();

        private b() {
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final C13364ck m94039a() {
            return new C13364ck(new C13647k1(IronSource.AD_UNIT.INTERSTITIAL, C14237x1.b.MEDIATION), new C13663kh(), null, null, null, 28, null);
        }
    }

    public C13364ck(@NotNull C13647k1 adTools, @NotNull C13663kh interstitialAdControllerFactory, @NotNull InterfaceC13741me mediationServicesProvider, @NotNull InterfaceC14212wd adUnitCappingProvider, @NotNull InterfaceC13655k9 currentTimeProvider) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(interstitialAdControllerFactory, "interstitialAdControllerFactory");
        Intrinsics.m151744j(mediationServicesProvider, "mediationServicesProvider");
        Intrinsics.m151744j(adUnitCappingProvider, "adUnitCappingProvider");
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        this.adTools = adTools;
        this.interstitialAdControllerFactory = interstitialAdControllerFactory;
        this.mediationServicesProvider = mediationServicesProvider;
        this.adUnitCappingProvider = adUnitCappingProvider;
        this.currentTimeProvider = currentTimeProvider;
        this.adUnitId = "";
        this.state = new C13801mh(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C13364ck(C13647k1 c13647k1, C13663kh c13663kh, InterfaceC13741me interfaceC13741me, InterfaceC14212wd interfaceC14212wd, InterfaceC13655k9 interfaceC13655k9, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        InterfaceC13741me interfaceC13741meM94448d = (i3 & 4) != 0 ? C13439el.INSTANCE.m94448d() : interfaceC13741me;
        this(c13647k1, c13663kh, interfaceC13741meM94448d, (i3 & 8) != 0 ? interfaceC13741meM94448d.mo94435s() : interfaceC14212wd, (i3 & 16) != 0 ? new InterfaceC13655k9.a() : interfaceC13655k9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93975a(C13364ck this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.adTools.getEventSender().getTroubleshoot().m98570b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93976a(C13364ck this$0, Activity activity, String str) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(activity, "$activity");
        this$0.adTools.getEventSender().getTroubleshoot().m98574c();
        this$0.state.mo93544a(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93977a(C13364ck this$0, LevelPlayAdError levelPlayAdError) {
        String errorMessage;
        Intrinsics.m151744j(this$0, "this$0");
        C14154ut troubleshoot = this$0.adTools.getEventSender().getTroubleshoot();
        int errorCode = levelPlayAdError != null ? levelPlayAdError.getErrorCode() : 0;
        if (levelPlayAdError == null || (errorMessage = levelPlayAdError.getErrorMessage()) == null) {
            errorMessage = "";
        }
        troubleshoot.m98571b(errorCode, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93978a(C13364ck this$0, LevelPlayAdError error, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener = this$0.listener;
        if (levelPlayInterstitialAdListener != null) {
            levelPlayInterstitialAdListener.onAdDisplayFailed(error, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93979a(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener = this$0.listener;
        if (levelPlayInterstitialAdListener != null) {
            levelPlayInterstitialAdListener.onAdLoaded(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93980a(C13364ck this$0, LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.listener = levelPlayInterstitialAdListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m93981a(LevelPlayAdError levelPlayAdError, C13364ck this$0) {
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener;
        Intrinsics.m151744j(this$0, "this$0");
        if (levelPlayAdError == null || (levelPlayInterstitialAdListener = this$0.listener) == null) {
            return;
        }
        levelPlayInterstitialAdListener.onAdLoadFailed(levelPlayAdError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m93982b(C13364ck this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.adTools.getEventSender().getTroubleshoot().m98562a();
        this$0.state.loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m93984b(C13364ck this$0, LevelPlayAdError error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        this$0.adTools.getEventSender().getTroubleshoot().m98565a(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m93985b(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        this$0.state.onAdInfoChanged(adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m93986c(C13364ck this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m94015a(new C13801mh(this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m93987c(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener = this$0.listener;
        if (levelPlayInterstitialAdListener != null) {
            levelPlayInterstitialAdListener.onAdInfoChanged(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m93988d(C13364ck this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m94015a(new C13801mh(this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m93989d(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener = this$0.listener;
        if (levelPlayInterstitialAdListener != null) {
            levelPlayInterstitialAdListener.onAdClicked(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m93990e(C13364ck this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.adTools.getEventSender().getTroubleshoot().m98576d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m93991e(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener = this$0.listener;
        if (levelPlayInterstitialAdListener != null) {
            levelPlayInterstitialAdListener.onAdClosed(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m93992f(C13364ck this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m94015a(new C13801mh(this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m93993f(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        LevelPlayInterstitialAdListener levelPlayInterstitialAdListener = this$0.listener;
        if (levelPlayInterstitialAdListener != null) {
            levelPlayInterstitialAdListener.onAdDisplayed(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m93995g(C13364ck this$0, LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adInfo, "$adInfo");
        this$0.m94015a(new C14179vh(this$0, adInfo, this$0.currentTimeProvider));
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13626jh getAdController() {
        return this.adController;
    }

    /* JADX INFO: renamed from: a */
    public final void m94014a(@NotNull final Activity activity, @Nullable final String placementName) {
        Intrinsics.m151744j(activity, "activity");
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.rv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93976a(this.f102908b, activity, placementName);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m94015a(@NotNull InterfaceC13362ci state) {
        Intrinsics.m151744j(state, "state");
        this.state = state;
    }

    /* JADX INFO: renamed from: a */
    public final void m94016a(@Nullable C13626jh c13626jh) {
        this.adController = c13626jh;
    }

    @Override // com.json.InterfaceC13700lh
    /* JADX INFO: renamed from: a */
    public void mo94017a(@Nullable LevelPlayAdError error) {
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.nv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93992f(this.f102358b);
            }
        });
        m94023b(error);
    }

    @Override // com.json.InterfaceC13700lh
    /* JADX INFO: renamed from: a */
    public void mo94018a(@NotNull LevelPlayAdError error, @NotNull LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(adInfo, "adInfo");
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.ov
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93988d(this.f102457b);
            }
        });
        m94024b(error, adInfo);
    }

    @Override // com.json.InterfaceC13700lh
    /* JADX INFO: renamed from: a */
    public void mo94019a(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdClicked adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.kv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93989d(this.f101016b, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m94020a(@Nullable final LevelPlayInterstitialAdListener listener) {
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.sv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93980a(this.f103596b, listener);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m94021a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.adUnitId = str;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C13647k1 getAdTools() {
        return this.adTools;
    }

    /* JADX INFO: renamed from: b */
    public final void m94023b(@Nullable final LevelPlayAdError error) {
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdLoadFailed adInfo: " + error, (String) null, 2, (Object) null));
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.lv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93977a(this.f101178b, error);
            }
        });
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.mv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93981a(error, this);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m94024b(@NotNull final LevelPlayAdError error, @NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdDisplayFailed error: " + error + ", adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.iv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93984b(this.f100756b, error);
            }
        });
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.jv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93978a(this.f100873b, error, adInfo);
            }
        });
    }

    @Override // com.json.InterfaceC13700lh
    /* JADX INFO: renamed from: b */
    public void mo94025b(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdClosed adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.vv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93986c(this.f104389b);
            }
        });
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.wv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93991e(this.f104475b, adInfo);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m94026b(@Nullable LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        this.listener = levelPlayInterstitialAdListener;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC14212wd getAdUnitCappingProvider() {
        return this.adUnitCappingProvider;
    }

    @Override // com.json.InterfaceC13700lh
    /* JADX INFO: renamed from: c */
    public void mo94028c(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdDisplayed adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.fv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93990e(this.f100269b);
            }
        });
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.pv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93993f(this.f102570b, adInfo);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // com.json.InterfaceC13700lh
    /* JADX INFO: renamed from: d */
    public void mo94030d(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.hv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93995g(this.f100598b, adInfo);
            }
        });
        m94032e(adInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13663kh getInterstitialAdControllerFactory() {
        return this.interstitialAdControllerFactory;
    }

    /* JADX INFO: renamed from: e */
    public final void m94032e(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdLoaded adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.xv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93975a(this.f104619b);
            }
        });
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.gv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93979a(this.f100430b, adInfo);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final LevelPlayInterstitialAdListener getListener() {
        return this.listener;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final InterfaceC13741me getMediationServicesProvider() {
        return this.mediationServicesProvider;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m94035h() {
        InterfaceC13463f1 interfaceC13463f1Mo93543a = this.state.mo93543a();
        this.adTools.getEventSender().getLoad().m98251a(Boolean.valueOf(interfaceC13463f1Mo93543a.getIsReady()), interfaceC13463f1Mo93543a instanceof InterfaceC13463f1.NotReady ? ((InterfaceC13463f1.NotReady) interfaceC13463f1Mo93543a).m94517d() : null);
        return interfaceC13463f1Mo93543a.getIsReady();
    }

    /* JADX INFO: renamed from: i */
    public final void m94036i() {
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.qv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93982b(this.f102775b);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final void m94037j() {
        m94015a(new C14216wh(this));
        C13626jh c13626jh = this.adController;
        if (c13626jh != null) {
            c13626jh.m95508c();
        }
    }

    @Override // com.json.InterfaceC13700lh
    public void onAdInfoChanged(@NotNull final LevelPlayAdInfo adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        IronLog.CALLBACK.verbose(C13647k1.m95593a(this.adTools, "onAdInfoChanged adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.adTools.m97288d(new Runnable() { // from class: com.ironsource.tv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93985b(this.f103746b, adInfo);
            }
        });
        this.adTools.m97289e(new Runnable() { // from class: com.ironsource.uv
            @Override // java.lang.Runnable
            public final void run() {
                C13364ck.m93987c(this.f103933b, adInfo);
            }
        });
    }
}
