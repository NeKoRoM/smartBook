package com.json;

import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;

/* JADX INFO: renamed from: com.ironsource.to */
/* JADX INFO: loaded from: classes3.dex */
public class C14112to extends C13828n7 {

    /* JADX INFO: renamed from: d */
    private static final C14112to f103672d = new C14112to();

    /* JADX INFO: renamed from: b */
    private LevelPlayRewardedVideoBaseListener f103673b = null;

    /* JADX INFO: renamed from: c */
    private LevelPlayRewardedVideoBaseListener f103674c = null;

    /* JADX INFO: renamed from: com.ironsource.to$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f103675a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103676b;

        a(boolean z2, AdInfo adInfo) {
            this.f103675a = z2;
            this.f103676b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (C14112to.this.f103673b != null) {
                if (this.f103675a) {
                    ((LevelPlayRewardedVideoListener) C14112to.this.f103673b).onAdAvailable(C14112to.this.m97085a(this.f103676b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + C14112to.this.m97085a(this.f103676b);
                } else {
                    ((LevelPlayRewardedVideoListener) C14112to.this.f103673b).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Placement f103678a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103679b;

        b(Placement placement, AdInfo adInfo) {
            this.f103678a = placement;
            this.f103679b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                C14112to.this.f103674c.onAdRewarded(this.f103678a, C14112to.this.m97085a(this.f103679b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f103678a + ", adInfo = " + C14112to.this.m97085a(this.f103679b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$c */
    /* JADX INFO: loaded from: classes7.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Placement f103681a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103682b;

        c(Placement placement, AdInfo adInfo) {
            this.f103681a = placement;
            this.f103682b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                C14112to.this.f103673b.onAdRewarded(this.f103681a, C14112to.this.m97085a(this.f103682b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f103681a + ", adInfo = " + C14112to.this.m97085a(this.f103682b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$d */
    /* JADX INFO: loaded from: classes12.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f103684a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103685b;

        d(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f103684a = ironSourceError;
            this.f103685b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                C14112to.this.f103674c.onAdShowFailed(this.f103684a, C14112to.this.m97085a(this.f103685b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C14112to.this.m97085a(this.f103685b) + ", error = " + this.f103684a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$e */
    /* JADX INFO: loaded from: classes11.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f103687a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103688b;

        e(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f103687a = ironSourceError;
            this.f103688b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                C14112to.this.f103673b.onAdShowFailed(this.f103687a, C14112to.this.m97085a(this.f103688b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C14112to.this.m97085a(this.f103688b) + ", error = " + this.f103687a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$f */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Placement f103690a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103691b;

        f(Placement placement, AdInfo adInfo) {
            this.f103690a = placement;
            this.f103691b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                C14112to.this.f103674c.onAdClicked(this.f103690a, C14112to.this.m97085a(this.f103691b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f103690a + ", adInfo = " + C14112to.this.m97085a(this.f103691b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$g */
    /* JADX INFO: loaded from: classes2.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Placement f103693a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103694b;

        g(Placement placement, AdInfo adInfo) {
            this.f103693a = placement;
            this.f103694b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                C14112to.this.f103673b.onAdClicked(this.f103693a, C14112to.this.m97085a(this.f103694b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f103693a + ", adInfo = " + C14112to.this.m97085a(this.f103694b));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$h */
    /* JADX INFO: loaded from: classes13.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f103696a;

        h(AdInfo adInfo) {
            this.f103696a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                ((LevelPlayRewardedVideoManualListener) C14112to.this.f103674c).onAdReady(C14112to.this.m97085a(this.f103696a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C14112to.this.m97085a(this.f103696a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$i */
    /* JADX INFO: loaded from: classes7.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f103698a;

        i(AdInfo adInfo) {
            this.f103698a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                ((LevelPlayRewardedVideoManualListener) C14112to.this.f103673b).onAdReady(C14112to.this.m97085a(this.f103698a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C14112to.this.m97085a(this.f103698a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$j */
    /* JADX INFO: loaded from: classes9.dex */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f103700a;

        j(IronSourceError ironSourceError) {
            this.f103700a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                ((LevelPlayRewardedVideoManualListener) C14112to.this.f103674c).onAdLoadFailed(this.f103700a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f103700a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$k */
    /* JADX INFO: loaded from: classes11.dex */
    class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f103702a;

        k(IronSourceError ironSourceError) {
            this.f103702a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                ((LevelPlayRewardedVideoManualListener) C14112to.this.f103673b).onAdLoadFailed(this.f103702a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f103702a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$l */
    /* JADX INFO: loaded from: classes12.dex */
    class l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f103704a;

        l(AdInfo adInfo) {
            this.f103704a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                C14112to.this.f103674c.onAdOpened(C14112to.this.m97085a(this.f103704a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C14112to.this.m97085a(this.f103704a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$m */
    class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f103706a;

        m(AdInfo adInfo) {
            this.f103706a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                C14112to.this.f103673b.onAdOpened(C14112to.this.m97085a(this.f103706a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C14112to.this.m97085a(this.f103706a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$n */
    /* JADX INFO: loaded from: classes9.dex */
    class n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f103708a;

        n(AdInfo adInfo) {
            this.f103708a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103674c != null) {
                C14112to.this.f103674c.onAdClosed(C14112to.this.m97085a(this.f103708a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C14112to.this.m97085a(this.f103708a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$o */
    /* JADX INFO: loaded from: classes2.dex */
    class o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f103710a;

        o(AdInfo adInfo) {
            this.f103710a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14112to.this.f103673b != null) {
                C14112to.this.f103673b.onAdClosed(C14112to.this.m97085a(this.f103710a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C14112to.this.m97085a(this.f103710a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.to$p */
    /* JADX INFO: loaded from: classes12.dex */
    class p implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f103712a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f103713b;

        p(boolean z2, AdInfo adInfo) {
            this.f103712a = z2;
            this.f103713b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (C14112to.this.f103674c != null) {
                if (this.f103712a) {
                    ((LevelPlayRewardedVideoListener) C14112to.this.f103674c).onAdAvailable(C14112to.this.m97085a(this.f103713b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + C14112to.this.m97085a(this.f103713b);
                } else {
                    ((LevelPlayRewardedVideoListener) C14112to.this.f103674c).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    private C14112to() {
    }

    /* JADX INFO: renamed from: a */
    public static C14112to m98407a() {
        return f103672d;
    }

    /* JADX INFO: renamed from: a */
    private void m98408a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m98435a(IronSourceError ironSourceError) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(ironSourceError));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f103673b;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(ironSourceError));
    }

    /* JADX INFO: renamed from: a */
    public void m98436a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(ironSourceError, adInfo));
        } else if (this.f103673b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(ironSourceError, adInfo));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98437a(Placement placement, AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(placement, adInfo));
        } else if (this.f103673b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(placement, adInfo));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98438a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f103673b = levelPlayRewardedVideoBaseListener;
    }

    /* JADX INFO: renamed from: a */
    public void m98439a(boolean z2, AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(z2, adInfo));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f103673b;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(z2, adInfo));
    }

    /* JADX INFO: renamed from: b */
    public void m98440b() {
    }

    /* JADX INFO: renamed from: b */
    public void m98441b(AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f103673b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98442b(Placement placement, AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(placement, adInfo));
        } else if (this.f103673b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(placement, adInfo));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98443b(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f103674c = levelPlayRewardedVideoBaseListener;
    }

    /* JADX INFO: renamed from: c */
    public void m98444c() {
    }

    /* JADX INFO: renamed from: c */
    public void m98445c(AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f103673b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m98446d(AdInfo adInfo) {
        if (this.f103674c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f103673b;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
    }
}
