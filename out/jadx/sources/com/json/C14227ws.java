package com.json;

import android.os.Handler;
import android.widget.FrameLayout;
import com.json.mediationsdk.testSuite.TestSuiteActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ws */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010'\u001a\u00020\b\u0012\u0006\u0010(\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0007\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J(\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\fH\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\b0\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#¨\u0006+"}, m150671d2 = {"Lcom/ironsource/ws;", "Lcom/ironsource/ns$c;", "Lcom/ironsource/ns$d;", "Lcom/ironsource/ns$b;", "", "marginPercentageFromTop", "Landroid/widget/FrameLayout$LayoutParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "f", "Lcom/ironsource/ts;", "loadAdConfig", "", "a", "", "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "description", "", "width", "height", "Lcom/ironsource/pg$a;", "Lcom/ironsource/pg$a;", "testSuiteLoadAdConfigService", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "mTestSuiteActivityWeakReference", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/unity3d/mediation/banner/LevelPlayBannerAdView;", "Ljava/util/concurrent/atomic/AtomicReference;", "bannerRef", "Lcom/unity3d/mediation/interstitial/LevelPlayInterstitialAd;", "interstitialAdRef", "activity", "handler", "<init>", "(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Landroid/os/Handler;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14227ws implements C13849ns.c, C13849ns.d, C13849ns.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13911pg.a testSuiteLoadAdConfigService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<TestSuiteActivity> mTestSuiteActivityWeakReference;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Handler mHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<LevelPlayBannerAdView> bannerRef;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<LevelPlayInterstitialAd> interstitialAdRef;

    public C14227ws(@NotNull TestSuiteActivity activity, @NotNull Handler handler) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(handler, "handler");
        this.testSuiteLoadAdConfigService = C13439el.INSTANCE.m94447a().mo94433q();
        this.mTestSuiteActivityWeakReference = new WeakReference<>(activity);
        this.mHandler = handler;
        this.bannerRef = new AtomicReference<>();
        this.interstitialAdRef = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98799a(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView it) {
        Intrinsics.m151744j(testSuiteActivity, "$testSuiteActivity");
        Intrinsics.m151744j(it, "$it");
        testSuiteActivity.getContainer().removeView(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98800a(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView banner, C14227ws this$0, double d3) {
        Intrinsics.m151744j(testSuiteActivity, "$testSuiteActivity");
        Intrinsics.m151744j(banner, "$banner");
        Intrinsics.m151744j(this$0, "this$0");
        testSuiteActivity.getContainer().addView(banner, this$0.m98801b(d3));
    }

    /* JADX INFO: renamed from: b */
    private final FrameLayout.LayoutParams m98801b(double marginPercentageFromTop) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (((double) C14338zs.f104944a.m99233a()) * marginPercentageFromTop);
        return layoutParams;
    }

    /* JADX INFO: renamed from: f */
    private final TestSuiteActivity m98804f() {
        return this.mTestSuiteActivityWeakReference.get();
    }

    @Override // com.json.C13849ns.b
    /* JADX INFO: renamed from: a */
    public void mo94135a(final double marginPercentageFromTop) {
        final LevelPlayBannerAdView levelPlayBannerAdView;
        final TestSuiteActivity testSuiteActivityM98804f = m98804f();
        if (testSuiteActivityM98804f == null || (levelPlayBannerAdView = this.bannerRef.get()) == null) {
            return;
        }
        this.mHandler.post(new Runnable() { // from class: com.ironsource.f10
            @Override // java.lang.Runnable
            public final void run() {
                C14227ws.m98800a(testSuiteActivityM98804f, levelPlayBannerAdView, this, marginPercentageFromTop);
            }
        });
    }

    @Override // com.json.C13849ns.c
    /* JADX INFO: renamed from: a */
    public void mo94136a(@NotNull C14116ts loadAdConfig) {
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
        this.testSuiteLoadAdConfigService.mo97437a(loadAdConfig);
        AtomicReference<LevelPlayInterstitialAd> atomicReference = this.interstitialAdRef;
        String mAdUnitId = loadAdConfig.getMAdUnitId();
        if (mAdUnitId == null) {
            mAdUnitId = "";
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(mAdUnitId);
        levelPlayInterstitialAd.setListener(new C14301ys());
        levelPlayInterstitialAd.loadAd();
        atomicReference.set(levelPlayInterstitialAd);
    }

    @Override // com.json.C13849ns.b
    /* JADX INFO: renamed from: a */
    public void mo94137a(@NotNull C14116ts loadAdConfig, @NotNull String description, int width, int height) {
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
        Intrinsics.m151744j(description, "description");
        mo94139b();
        TestSuiteActivity testSuiteActivityM98804f = m98804f();
        if (testSuiteActivityM98804f != null) {
            this.testSuiteLoadAdConfigService.mo97437a(loadAdConfig);
            AtomicReference<LevelPlayBannerAdView> atomicReference = this.bannerRef;
            String mAdUnitId = loadAdConfig.getMAdUnitId();
            if (mAdUnitId == null) {
                mAdUnitId = "";
            }
            LevelPlayBannerAdView levelPlayBannerAdView = new LevelPlayBannerAdView(testSuiteActivityM98804f, mAdUnitId);
            levelPlayBannerAdView.setAdSize(LevelPlayAdSize.INSTANCE.createCustomSize(width, height));
            levelPlayBannerAdView.setBannerListener(new C14264xs());
            levelPlayBannerAdView.loadAd();
            atomicReference.set(levelPlayBannerAdView);
        }
    }

    @Override // com.json.C13849ns.d
    /* JADX INFO: renamed from: a */
    public boolean mo94138a() {
        return false;
    }

    @Override // com.json.C13849ns.b
    /* JADX INFO: renamed from: b */
    public void mo94139b() {
        final LevelPlayBannerAdView andSet;
        final TestSuiteActivity testSuiteActivityM98804f = m98804f();
        if (testSuiteActivityM98804f == null || (andSet = this.bannerRef.getAndSet(null)) == null) {
            return;
        }
        andSet.destroy();
        this.mHandler.post(new Runnable() { // from class: com.ironsource.e10
            @Override // java.lang.Runnable
            public final void run() {
                C14227ws.m98799a(testSuiteActivityM98804f, andSet);
            }
        });
    }

    @Override // com.json.C13849ns.d
    /* JADX INFO: renamed from: b */
    public void mo94140b(@NotNull C14116ts loadAdConfig) {
        Intrinsics.m151744j(loadAdConfig, "loadAdConfig");
    }

    @Override // com.json.C13849ns.c
    /* JADX INFO: renamed from: c */
    public void mo94141c() {
        TestSuiteActivity testSuiteActivityM98804f = m98804f();
        if (testSuiteActivityM98804f != null) {
            LevelPlayInterstitialAd levelPlayInterstitialAd = this.interstitialAdRef.get();
            Intrinsics.m151743i(levelPlayInterstitialAd, "interstitialAdRef.get()");
            LevelPlayInterstitialAd.showAd$default(levelPlayInterstitialAd, testSuiteActivityM98804f, null, 2, null);
        }
    }

    @Override // com.json.C13849ns.d
    /* JADX INFO: renamed from: d */
    public void mo94142d() {
    }

    @Override // com.json.C13849ns.c
    /* JADX INFO: renamed from: e */
    public boolean mo94143e() {
        LevelPlayInterstitialAd levelPlayInterstitialAd = this.interstitialAdRef.get();
        if (levelPlayInterstitialAd != null) {
            return levelPlayInterstitialAd.isAdReady();
        }
        return false;
    }
}
