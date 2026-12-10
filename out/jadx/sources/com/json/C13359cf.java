package com.json;

import com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.ironsource.cf */
/* JADX INFO: loaded from: classes7.dex */
public class C13359cf extends InterfaceC13323bf.a<ISDemandOnlyRewardedVideoListener> implements ISDemandOnlyRewardedVideoListener {

    /* JADX INFO: renamed from: com.ironsource.cf$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99546a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99547b;

        a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99546a = str;
            this.f99547b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99546a, "onRewardedVideoAdLoadSuccess()");
            this.f99547b.onRewardedVideoAdLoadSuccess(this.f99546a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.cf$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99549a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceError f99550b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99551c;

        b(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99549a = str;
            this.f99550b = ironSourceError;
            this.f99551c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99549a, "onRewardedVideoAdLoadFailed() error = " + this.f99550b.getErrorMessage());
            this.f99551c.onRewardedVideoAdLoadFailed(this.f99549a, this.f99550b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.cf$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99553a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99554b;

        c(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99553a = str;
            this.f99554b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99553a, "onRewardedVideoAdOpened()");
            this.f99554b.onRewardedVideoAdOpened(this.f99553a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.cf$d */
    /* JADX INFO: loaded from: classes.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99556a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceError f99557b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99558c;

        d(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99556a = str;
            this.f99557b = ironSourceError;
            this.f99558c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99556a, "onRewardedVideoAdShowFailed() error = " + this.f99557b.getErrorMessage());
            this.f99558c.onRewardedVideoAdShowFailed(this.f99556a, this.f99557b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.cf$e */
    /* JADX INFO: loaded from: classes9.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99560a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99561b;

        e(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99560a = str;
            this.f99561b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99560a, "onRewardedVideoAdClicked()");
            this.f99561b.onRewardedVideoAdClicked(this.f99560a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.cf$f */
    /* JADX INFO: loaded from: classes10.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99563a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99564b;

        f(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99563a = str;
            this.f99564b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99563a, "onRewardedVideoAdRewarded()");
            this.f99564b.onRewardedVideoAdRewarded(this.f99563a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.cf$g */
    /* JADX INFO: loaded from: classes14.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f99566a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f99567b;

        g(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f99566a = str;
            this.f99567b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13359cf.this.m93690a(this.f99566a, "onRewardedVideoAdClosed()");
            this.f99567b.onRewardedVideoAdClosed(this.f99566a);
        }
    }

    C13359cf() {
    }

    C13359cf(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        m93691b(iSDemandOnlyRewardedVideoListener);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClicked(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new e(str, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClosed(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new g(str, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new b(str, ironSourceError, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadSuccess(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new a(str, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdOpened(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new c(str, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdRewarded(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new f(str, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }

    @Override // com.json.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListenerM93688a = m93688a();
        m93689a(new d(str, ironSourceError, iSDemandOnlyRewardedVideoListenerM93688a), iSDemandOnlyRewardedVideoListenerM93688a != null);
    }
}
