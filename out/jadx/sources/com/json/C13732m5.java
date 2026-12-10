package com.json;

import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.sdk.LevelPlayBannerListener;

/* JADX INFO: renamed from: com.ironsource.m5 */
/* JADX INFO: loaded from: classes13.dex */
public class C13732m5 extends C13828n7 {

    /* JADX INFO: renamed from: d */
    private static final C13732m5 f101216d = new C13732m5();

    /* JADX INFO: renamed from: b */
    private LevelPlayBannerListener f101217b = null;

    /* JADX INFO: renamed from: c */
    private LevelPlayBannerListener f101218c = null;

    /* JADX INFO: renamed from: com.ironsource.m5$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101219a;

        a(AdInfo adInfo) {
            this.f101219a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101217b != null) {
                C13732m5.this.f101217b.onAdLeftApplication(C13732m5.this.m97085a(this.f101219a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C13732m5.this.m97085a(this.f101219a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$b */
    /* JADX INFO: loaded from: classes7.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101221a;

        b(AdInfo adInfo) {
            this.f101221a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101218c != null) {
                C13732m5.this.f101218c.onAdClicked(C13732m5.this.m97085a(this.f101221a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C13732m5.this.m97085a(this.f101221a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$c */
    /* JADX INFO: loaded from: classes4.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101223a;

        c(AdInfo adInfo) {
            this.f101223a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101217b != null) {
                C13732m5.this.f101217b.onAdClicked(C13732m5.this.m97085a(this.f101223a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C13732m5.this.m97085a(this.f101223a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$d */
    /* JADX INFO: loaded from: classes10.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101225a;

        d(AdInfo adInfo) {
            this.f101225a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101218c != null) {
                C13732m5.this.f101218c.onAdLoaded(C13732m5.this.m97085a(this.f101225a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C13732m5.this.m97085a(this.f101225a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$e */
    /* JADX INFO: loaded from: classes12.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101227a;

        e(AdInfo adInfo) {
            this.f101227a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101217b != null) {
                C13732m5.this.f101217b.onAdLoaded(C13732m5.this.m97085a(this.f101227a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C13732m5.this.m97085a(this.f101227a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$f */
    /* JADX INFO: loaded from: classes6.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f101229a;

        f(IronSourceError ironSourceError) {
            this.f101229a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101218c != null) {
                C13732m5.this.f101218c.onAdLoadFailed(this.f101229a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f101229a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$g */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IronSourceError f101231a;

        g(IronSourceError ironSourceError) {
            this.f101231a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101217b != null) {
                C13732m5.this.f101217b.onAdLoadFailed(this.f101231a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f101231a.getErrorMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$h */
    /* JADX INFO: loaded from: classes3.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101233a;

        h(AdInfo adInfo) {
            this.f101233a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101218c != null) {
                C13732m5.this.f101218c.onAdScreenPresented(C13732m5.this.m97085a(this.f101233a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C13732m5.this.m97085a(this.f101233a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$i */
    /* JADX INFO: loaded from: classes2.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101235a;

        i(AdInfo adInfo) {
            this.f101235a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101217b != null) {
                C13732m5.this.f101217b.onAdScreenPresented(C13732m5.this.m97085a(this.f101235a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C13732m5.this.m97085a(this.f101235a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$j */
    /* JADX INFO: loaded from: classes7.dex */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101237a;

        j(AdInfo adInfo) {
            this.f101237a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101218c != null) {
                C13732m5.this.f101218c.onAdScreenDismissed(C13732m5.this.m97085a(this.f101237a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C13732m5.this.m97085a(this.f101237a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$k */
    /* JADX INFO: loaded from: classes9.dex */
    class k implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101239a;

        k(AdInfo adInfo) {
            this.f101239a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101217b != null) {
                C13732m5.this.f101217b.onAdScreenDismissed(C13732m5.this.m97085a(this.f101239a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C13732m5.this.m97085a(this.f101239a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.m5$l */
    /* JADX INFO: loaded from: classes6.dex */
    class l implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AdInfo f101241a;

        l(AdInfo adInfo) {
            this.f101241a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13732m5.this.f101218c != null) {
                C13732m5.this.f101218c.onAdLeftApplication(C13732m5.this.m97085a(this.f101241a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C13732m5.this.m97085a(this.f101241a));
            }
        }
    }

    private C13732m5() {
    }

    /* JADX INFO: renamed from: a */
    public static C13732m5 m96006a() {
        return f101216d;
    }

    /* JADX INFO: renamed from: a */
    public void m96029a(IronSourceError ironSourceError) {
        if (this.f101218c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(ironSourceError));
        } else if (this.f101217b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96030a(LevelPlayBannerListener levelPlayBannerListener) {
        this.f101217b = levelPlayBannerListener;
    }

    /* JADX INFO: renamed from: b */
    public LevelPlayBannerListener m96031b() {
        return this.f101217b;
    }

    /* JADX INFO: renamed from: b */
    public void m96032b(AdInfo adInfo) {
        if (this.f101218c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(adInfo));
        } else if (this.f101217b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96033b(LevelPlayBannerListener levelPlayBannerListener) {
        this.f101218c = levelPlayBannerListener;
    }

    /* JADX INFO: renamed from: c */
    public void m96034c(AdInfo adInfo) {
        if (this.f101218c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f101217b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m96035d(AdInfo adInfo) {
        if (this.f101218c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f101217b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m96036e(AdInfo adInfo) {
        if (this.f101218c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f101217b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m96037f(AdInfo adInfo) {
        if (this.f101218c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
        } else if (this.f101217b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }
}
