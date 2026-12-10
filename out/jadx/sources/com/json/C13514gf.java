package com.json;

import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.sdk.LevelPlayInterstitialListener;

/* JADX INFO: renamed from: com.ironsource.gf */
/* JADX INFO: loaded from: classes13.dex */
public class C13514gf extends C13828n7 {

    /* JADX INFO: renamed from: d */
    private static final C13514gf f100314d = new C13514gf();

    /* JADX INFO: renamed from: b */
    private LevelPlayInterstitialListener f100315b = null;

    /* JADX INFO: renamed from: c */
    private LevelPlayInterstitialListener f100316c = null;

    /* JADX INFO: renamed from: com.ironsource.gf$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100317a;

        a(AdInfo adInfo) {
            this.f100317a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdShowSucceeded(C13514gf.this.m97085a(this.f100317a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C13514gf.this.m97085a(this.f100317a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$b */
    /* JADX INFO: loaded from: classes.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f100319a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f100320b;

        b(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f100319a = ironSourceError;
            this.f100320b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdShowFailed(this.f100319a, C13514gf.this.m97085a(this.f100320b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C13514gf.this.m97085a(this.f100320b) + ", error = " + this.f100319a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f100322a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AdInfo f100323b;

        c(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f100322a = ironSourceError;
            this.f100323b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdShowFailed(this.f100322a, C13514gf.this.m97085a(this.f100323b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C13514gf.this.m97085a(this.f100323b) + ", error = " + this.f100322a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$d */
    /* JADX INFO: loaded from: classes7.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100325a;

        d(AdInfo adInfo) {
            this.f100325a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdClicked(C13514gf.this.m97085a(this.f100325a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C13514gf.this.m97085a(this.f100325a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$e */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100327a;

        e(AdInfo adInfo) {
            this.f100327a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdClicked(C13514gf.this.m97085a(this.f100327a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C13514gf.this.m97085a(this.f100327a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$f */
    /* JADX INFO: loaded from: classes8.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100329a;

        f(AdInfo adInfo) {
            this.f100329a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdReady(C13514gf.this.m97085a(this.f100329a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C13514gf.this.m97085a(this.f100329a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$g */
    /* JADX INFO: loaded from: classes11.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100331a;

        g(AdInfo adInfo) {
            this.f100331a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdReady(C13514gf.this.m97085a(this.f100331a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C13514gf.this.m97085a(this.f100331a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$h */
    /* JADX INFO: loaded from: classes2.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f100333a;

        h(IronSourceError ironSourceError) {
            this.f100333a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdLoadFailed(this.f100333a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f100333a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$i */
    /* JADX INFO: loaded from: classes3.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f100335a;

        i(IronSourceError ironSourceError) {
            this.f100335a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdLoadFailed(this.f100335a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f100335a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$j */
    /* JADX INFO: loaded from: classes9.dex */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100337a;

        j(AdInfo adInfo) {
            this.f100337a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdOpened(C13514gf.this.m97085a(this.f100337a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C13514gf.this.m97085a(this.f100337a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$k */
    /* JADX INFO: loaded from: classes4.dex */
    class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100339a;

        k(AdInfo adInfo) {
            this.f100339a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdOpened(C13514gf.this.m97085a(this.f100339a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C13514gf.this.m97085a(this.f100339a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$l */
    /* JADX INFO: loaded from: classes.dex */
    class l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100341a;

        l(AdInfo adInfo) {
            this.f100341a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdClosed(C13514gf.this.m97085a(this.f100341a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C13514gf.this.m97085a(this.f100341a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$m */
    /* JADX INFO: loaded from: classes5.dex */
    class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100343a;

        m(AdInfo adInfo) {
            this.f100343a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100315b != null) {
                C13514gf.this.f100315b.onAdClosed(C13514gf.this.m97085a(this.f100343a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C13514gf.this.m97085a(this.f100343a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.gf$n */
    /* JADX INFO: loaded from: classes2.dex */
    class n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f100345a;

        n(AdInfo adInfo) {
            this.f100345a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13514gf.this.f100316c != null) {
                C13514gf.this.f100316c.onAdShowSucceeded(C13514gf.this.m97085a(this.f100345a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C13514gf.this.m97085a(this.f100345a));
            }
        }
    }

    private C13514gf() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13514gf m94830a() {
        return f100314d;
    }

    /* JADX INFO: renamed from: a */
    private void m94833a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m94858a(IronSourceError ironSourceError) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m94859a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(ironSourceError, adInfo));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(ironSourceError, adInfo));
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m94860a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f100315b = levelPlayInterstitialListener;
    }

    /* JADX INFO: renamed from: b */
    public void m94861b(AdInfo adInfo) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m94862b(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f100316c = levelPlayInterstitialListener;
    }

    /* JADX INFO: renamed from: c */
    public void m94863c(AdInfo adInfo) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m94864d(AdInfo adInfo) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m94865e(AdInfo adInfo) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m94866f(AdInfo adInfo) {
        if (this.f100316c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f100315b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }
}
