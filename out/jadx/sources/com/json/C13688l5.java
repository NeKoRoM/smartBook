package com.json;

import com.json.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.ironsource.l5 */
/* JADX INFO: loaded from: classes14.dex */
public class C13688l5 extends InterfaceC13323bf.a<ISDemandOnlyBannerListener> {

    /* JADX INFO: renamed from: com.ironsource.l5$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f101058a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceError f101059b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ISDemandOnlyBannerListener f101060c;

        a(String str, IronSourceError ironSourceError, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f101058a = str;
            this.f101059b = ironSourceError;
            this.f101060c = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13688l5.this.m93690a(this.f101058a, "onBannerAdLoadFailed() error = " + this.f101059b.getErrorMessage());
            this.f101060c.onBannerAdLoadFailed(this.f101058a, this.f101059b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l5$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f101062a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f101063b;

        b(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f101062a = str;
            this.f101063b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13688l5.this.m93690a(this.f101062a, "onBannerAdLoaded()");
            this.f101063b.onBannerAdLoaded(this.f101062a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l5$c */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f101065a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f101066b;

        c(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f101065a = str;
            this.f101066b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13688l5.this.m93690a(this.f101065a, "onBannerAdShown()");
            this.f101066b.onBannerAdShown(this.f101065a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l5$d */
    /* JADX INFO: loaded from: classes9.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f101068a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f101069b;

        d(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f101068a = str;
            this.f101069b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13688l5.this.m93690a(this.f101068a, "onBannerAdClicked()");
            this.f101069b.onBannerAdClicked(this.f101068a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l5$e */
    /* JADX INFO: loaded from: classes8.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f101071a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f101072b;

        e(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f101071a = str;
            this.f101072b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13688l5.this.m93690a(this.f101071a, "onBannerAdLeftApplication()");
            this.f101072b.onBannerAdLeftApplication(this.f101071a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95829a(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListenerM93688a = m93688a();
        m93689a(new d(str, iSDemandOnlyBannerListenerM93688a), iSDemandOnlyBannerListenerM93688a != null);
    }

    /* JADX INFO: renamed from: a */
    public void m95830a(String str, IronSourceError ironSourceError) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListenerM93688a = m93688a();
        m93689a(new a(str, ironSourceError, iSDemandOnlyBannerListenerM93688a), iSDemandOnlyBannerListenerM93688a != null);
    }

    /* JADX INFO: renamed from: b */
    public void m95831b(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListenerM93688a = m93688a();
        m93689a(new e(str, iSDemandOnlyBannerListenerM93688a), iSDemandOnlyBannerListenerM93688a != null);
    }

    /* JADX INFO: renamed from: c */
    public void m95832c(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListenerM93688a = m93688a();
        m93689a(new b(str, iSDemandOnlyBannerListenerM93688a), iSDemandOnlyBannerListenerM93688a != null);
    }

    /* JADX INFO: renamed from: d */
    public void m95833d(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListenerM93688a = m93688a();
        m93689a(new c(str, iSDemandOnlyBannerListenerM93688a), iSDemandOnlyBannerListenerM93688a != null);
    }
}
