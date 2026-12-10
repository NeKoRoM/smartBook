package com.json;

import com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.ironsource.ze */
/* JADX INFO: loaded from: classes14.dex */
public class C14324ze extends InterfaceC13323bf.a<ISDemandOnlyInterstitialListener> implements ISDemandOnlyInterstitialListener {

    /* JADX INFO: renamed from: com.ironsource.ze$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104849a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f104850b;

        a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f104849a = str;
            this.f104850b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14324ze.this.m93690a(this.f104849a, "onInterstitialAdReady()");
            this.f104850b.onInterstitialAdReady(this.f104849a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ze$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104852a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceError f104853b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ISDemandOnlyInterstitialListener f104854c;

        b(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f104852a = str;
            this.f104853b = ironSourceError;
            this.f104854c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14324ze.this.m93690a(this.f104852a, "onInterstitialAdLoadFailed() error = " + this.f104853b.getErrorMessage());
            this.f104854c.onInterstitialAdLoadFailed(this.f104852a, this.f104853b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ze$c */
    /* JADX INFO: loaded from: classes4.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104856a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f104857b;

        c(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f104856a = str;
            this.f104857b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14324ze.this.m93690a(this.f104856a, "onInterstitialAdOpened()");
            this.f104857b.onInterstitialAdOpened(this.f104856a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ze$d */
    /* JADX INFO: loaded from: classes2.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104859a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceError f104860b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ISDemandOnlyInterstitialListener f104861c;

        d(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f104859a = str;
            this.f104860b = ironSourceError;
            this.f104861c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14324ze.this.m93690a(this.f104859a, "onInterstitialAdShowFailed() error = " + this.f104860b.getErrorMessage());
            this.f104861c.onInterstitialAdShowFailed(this.f104859a, this.f104860b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ze$e */
    /* JADX INFO: loaded from: classes3.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104863a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f104864b;

        e(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f104863a = str;
            this.f104864b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14324ze.this.m93690a(this.f104863a, "onInterstitialAdClicked()");
            this.f104864b.onInterstitialAdClicked(this.f104863a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.ze$f */
    /* JADX INFO: loaded from: classes7.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104866a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f104867b;

        f(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f104866a = str;
            this.f104867b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14324ze.this.m93690a(this.f104866a, "onInterstitialAdClosed()");
            this.f104867b.onInterstitialAdClosed(this.f104866a);
        }
    }

    C14324ze() {
    }

    C14324ze(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        m93691b(iSDemandOnlyInterstitialListener);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClicked(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerM93688a = m93688a();
        m93689a(new e(str, iSDemandOnlyInterstitialListenerM93688a), iSDemandOnlyInterstitialListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClosed(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerM93688a = m93688a();
        m93689a(new f(str, iSDemandOnlyInterstitialListenerM93688a), iSDemandOnlyInterstitialListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerM93688a = m93688a();
        m93689a(new b(str, ironSourceError, iSDemandOnlyInterstitialListenerM93688a), iSDemandOnlyInterstitialListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdOpened(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerM93688a = m93688a();
        m93689a(new c(str, iSDemandOnlyInterstitialListenerM93688a), iSDemandOnlyInterstitialListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdReady(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerM93688a = m93688a();
        m93689a(new a(str, iSDemandOnlyInterstitialListenerM93688a), iSDemandOnlyInterstitialListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListenerM93688a = m93688a();
        m93689a(new d(str, ironSourceError, iSDemandOnlyInterstitialListenerM93688a), iSDemandOnlyInterstitialListenerM93688a != null);
    }
}
