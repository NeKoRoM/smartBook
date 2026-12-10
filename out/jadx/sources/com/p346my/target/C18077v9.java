package com.p346my.target;

import android.app.Activity;
import com.p346my.target.ads.MyTargetView;
import com.p346my.target.common.models.IAdLoadingError;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.v9 */
/* JADX INFO: loaded from: classes12.dex */
public class C18077v9 {

    /* JADX INFO: renamed from: a */
    public final MyTargetView f129340a;

    /* JADX INFO: renamed from: b */
    public final C17853j f129341b;

    /* JADX INFO: renamed from: c */
    public final b f129342c;

    /* JADX INFO: renamed from: d */
    public final c f129343d;

    /* JADX INFO: renamed from: e */
    public final C18024s5.a f129344e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17856j2 f129345f;

    /* JADX INFO: renamed from: g */
    public boolean f129346g;

    /* JADX INFO: renamed from: h */
    public boolean f129347h;

    /* JADX INFO: renamed from: i */
    public int f129348i;

    /* JADX INFO: renamed from: j */
    public long f129349j;

    /* JADX INFO: renamed from: k */
    public long f129350k;

    /* JADX INFO: renamed from: l */
    public int f129351l;

    /* JADX INFO: renamed from: com.my.target.v9$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a implements InterfaceC17856j2.a {

        /* JADX INFO: renamed from: a */
        public final C18077v9 f129352a;

        public a(C18077v9 c18077v9) {
            this.f129352a = c18077v9;
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        /* JADX INFO: renamed from: a */
        public void mo117028a() {
            this.f129352a.m118100h();
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        /* JADX INFO: renamed from: a */
        public void mo117029a(C17721b5 c17721b5) {
            this.f129352a.m118087a(c17721b5);
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        /* JADX INFO: renamed from: b */
        public void mo117030b() {
            this.f129352a.m118098f();
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        /* JADX INFO: renamed from: c */
        public void mo117031c() {
            this.f129352a.m118099g();
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        /* JADX INFO: renamed from: d */
        public void mo117032d() {
            this.f129352a.m118102j();
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        public void onClick() {
            this.f129352a.m118097e();
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        public void onLoad() {
            this.f129352a.m118101i();
        }

        @Override // com.p346my.target.InterfaceC17856j2.a
        public void onNoAd(IAdLoadingError iAdLoadingError) {
            this.f129352a.m118088a(iAdLoadingError);
        }
    }

    /* JADX INFO: renamed from: com.my.target.v9$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f129353a;

        /* JADX INFO: renamed from: b */
        public boolean f129354b;

        /* JADX INFO: renamed from: c */
        public boolean f129355c;

        /* JADX INFO: renamed from: d */
        public boolean f129356d;

        /* JADX INFO: renamed from: e */
        public boolean f129357e;

        /* JADX INFO: renamed from: f */
        public boolean f129358f;

        /* JADX INFO: renamed from: g */
        public boolean f129359g;

        /* JADX INFO: renamed from: a */
        public void m118111a(boolean z2) {
            this.f129356d = z2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m118112a() {
            return !this.f129354b && this.f129353a && (this.f129359g || !this.f129357e);
        }

        /* JADX INFO: renamed from: b */
        public void m118113b(boolean z2) {
            this.f129358f = z2;
        }

        /* JADX INFO: renamed from: b */
        public boolean m118114b() {
            return this.f129355c && this.f129353a && (this.f129359g || this.f129357e) && !this.f129358f && this.f129354b;
        }

        /* JADX INFO: renamed from: c */
        public void m118115c(boolean z2) {
            this.f129359g = z2;
        }

        /* JADX INFO: renamed from: c */
        public boolean m118116c() {
            return this.f129356d && this.f129355c && (this.f129359g || this.f129357e) && !this.f129353a;
        }

        /* JADX INFO: renamed from: d */
        public void m118117d(boolean z2) {
            this.f129357e = z2;
        }

        /* JADX INFO: renamed from: d */
        public boolean m118118d() {
            return this.f129353a;
        }

        /* JADX INFO: renamed from: e */
        public void m118119e(boolean z2) {
            this.f129355c = z2;
        }

        /* JADX INFO: renamed from: e */
        public boolean m118120e() {
            return this.f129354b;
        }

        /* JADX INFO: renamed from: f */
        public void m118121f() {
            this.f129358f = false;
            this.f129355c = false;
        }

        /* JADX INFO: renamed from: f */
        public void m118122f(boolean z2) {
            this.f129354b = z2;
        }

        /* JADX INFO: renamed from: g */
        public void m118123g(boolean z2) {
            this.f129353a = z2;
            this.f129354b = false;
        }
    }

    /* JADX INFO: renamed from: com.my.target.v9$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final WeakReference f129360a;

        public c(C18077v9 c18077v9) {
            this.f129360a = new WeakReference(c18077v9);
        }

        @Override // java.lang.Runnable
        public void run() {
            C18077v9 c18077v9 = (C18077v9) this.f129360a.get();
            if (c18077v9 != null) {
                c18077v9.m118104l();
            }
        }
    }

    public C18077v9(MyTargetView myTargetView, C17853j c17853j, C18024s5.a aVar) {
        b bVar = new b();
        this.f129342c = bVar;
        this.f129346g = true;
        this.f129348i = -1;
        this.f129351l = 0;
        this.f129340a = myTargetView;
        this.f129341b = c17853j;
        this.f129344e = aVar;
        this.f129343d = new c(this);
        if (myTargetView.getContext() instanceof Activity) {
            bVar.m118115c(false);
        } else {
            AbstractC17864ja.m117087a("StandardAdMasterEngine: MyTargetView was created with non-activity focus, so system cannot automatically handle lifecycle");
            bVar.m118115c(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18077v9 m118084a(MyTargetView myTargetView, C17853j c17853j, C18024s5.a aVar) {
        return new C18077v9(myTargetView, c17853j, aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m118085a() {
        if (this.f129342c.m118118d()) {
            m118109q();
        }
        this.f129342c.m118121f();
        m118105m();
    }

    /* JADX INFO: renamed from: a */
    public void m118086a(MyTargetView.AdSize adSize) {
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            interfaceC17856j2.mo117024a(adSize);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118087a(C17721b5 c17721b5) {
        if (c17721b5 != null) {
            c17721b5.m116491a(this.f129341b.getSlotId()).m116495b(this.f129340a.getContext());
        }
        this.f129351l++;
        AbstractC17864ja.m117088b("WebView crashed " + this.f129351l + " times");
        if (this.f129351l <= 2) {
            AbstractC17864ja.m117087a("Try reload ad without notifying user");
            m118104l();
            return;
        }
        AbstractC17864ja.m117087a("No more try to reload ad, notify user...");
        m118096d();
        MyTargetView.MyTargetViewRenderCrashListener renderCrashListener = this.f129340a.getRenderCrashListener();
        if (renderCrashListener != null) {
            renderCrashListener.onViewRenderCrash(this.f129340a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118088a(IAdLoadingError iAdLoadingError) {
        if (!this.f129346g) {
            m118105m();
            m118107o();
            return;
        }
        this.f129342c.m118119e(false);
        MyTargetView.MyTargetViewListener listener = this.f129340a.getListener();
        if (listener != null) {
            listener.onNoAd(iAdLoadingError, this.f129340a);
        }
        this.f129346g = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m118089a(C18125y9 c18125y9) {
        this.f129347h = c18125y9.m118370d() && this.f129341b.isRefreshAd() && !this.f129341b.getFormat().equals("standard_300x250");
        C18011r9 c18011r9M118369c = c18125y9.m118369c();
        if (c18011r9M118369c != null) {
            this.f129345f = C18045t9.m117972a(this.f129340a, c18011r9M118369c, this.f129344e);
            this.f129348i = c18011r9M118369c.getTimeout() * 1000;
            return;
        }
        C17842i5 c17842i5M117614b = c18125y9.m117614b();
        if (c17842i5M117614b == null) {
            MyTargetView.MyTargetViewListener listener = this.f129340a.getListener();
            if (listener != null) {
                listener.onNoAd(C17904m.f128510u, this.f129340a);
                return;
            }
            return;
        }
        this.f129345f = C18007r5.m117739a(this.f129340a, c17842i5M117614b, this.f129341b, this.f129344e);
        if (this.f129347h) {
            int iM116990a = c17842i5M117614b.m116990a() * 1000;
            this.f129348i = iM116990a;
            this.f129347h = iM116990a > 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m118090a(C18125y9 c18125y9, C17904m c17904m) {
        if (c18125y9 != null) {
            m118093b(c18125y9);
        } else {
            AbstractC17864ja.m117087a("StandardAdMasterEngine: No new ad");
            m118107o();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118091a(boolean z2) {
        this.f129342c.m118111a(z2);
        this.f129342c.m118117d(this.f129340a.hasWindowFocus());
        if (this.f129342c.m118116c()) {
            m118108p();
        } else {
            if (z2 || !this.f129342c.m118118d()) {
                return;
            }
            m118109q();
        }
    }

    /* JADX INFO: renamed from: b */
    public String m118092b() {
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            return interfaceC17856j2.mo117026b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m118093b(C18125y9 c18125y9) {
        if (this.f129342c.m118118d()) {
            m118109q();
        }
        m118105m();
        m118089a(c18125y9);
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 == null) {
            return;
        }
        interfaceC17856j2.mo117025a(new a(this));
        this.f129349j = System.currentTimeMillis() + ((long) this.f129348i);
        this.f129350k = 0L;
        if (this.f129347h && this.f129342c.m118120e()) {
            this.f129350k = this.f129348i;
        }
        this.f129345f.prepare();
    }

    /* JADX INFO: renamed from: b */
    public void m118094b(boolean z2) {
        this.f129342c.m118117d(z2);
        if (this.f129342c.m118116c()) {
            m118108p();
        } else if (this.f129342c.m118114b()) {
            m118106n();
        } else if (this.f129342c.m118112a()) {
            m118103k();
        }
    }

    /* JADX INFO: renamed from: c */
    public float m118095c() {
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            return interfaceC17856j2.mo117027c();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m118096d() {
        m118110r();
        m118105m();
    }

    /* JADX INFO: renamed from: e */
    public final void m118097e() {
        MyTargetView.MyTargetViewListener listener = this.f129340a.getListener();
        if (listener != null) {
            listener.onClick(this.f129340a);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m118098f() {
        this.f129342c.m118113b(false);
        if (this.f129342c.m118114b()) {
            m118106n();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m118099g() {
        m118105m();
    }

    /* JADX INFO: renamed from: h */
    public void m118100h() {
        if (this.f129342c.m118112a()) {
            m118103k();
        }
        this.f129342c.m118113b(true);
    }

    /* JADX INFO: renamed from: i */
    public void m118101i() {
        if (this.f129346g) {
            this.f129342c.m118119e(true);
            MyTargetView.MyTargetViewListener listener = this.f129340a.getListener();
            if (listener != null) {
                listener.onLoad(this.f129340a);
            }
            this.f129346g = false;
        }
        if (this.f129342c.m118116c()) {
            m118108p();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m118102j() {
        MyTargetView.MyTargetViewListener listener = this.f129340a.getListener();
        if (listener != null) {
            listener.onShow(this.f129340a);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m118103k() {
        m118110r();
        if (this.f129347h) {
            this.f129350k = this.f129349j - System.currentTimeMillis();
        }
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            interfaceC17856j2.pause();
        }
        this.f129342c.m118122f(true);
    }

    /* JADX INFO: renamed from: l */
    public void m118104l() {
        AbstractC17864ja.m117087a("StandardAdMasterEngine: Load new standard ad");
        C18061u9.m118043a(this.f129341b, this.f129344e).m117189a(new AbstractC17887l.b() { // from class: com.my.target.xe
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f129554a.m118090a((C18125y9) abstractC17985q, c17904m);
            }
        }).mo117190a(this.f129344e.m117904a(), this.f129340a.getContext());
    }

    /* JADX INFO: renamed from: m */
    public void m118105m() {
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            interfaceC17856j2.destroy();
            this.f129345f.mo117025a((InterfaceC17856j2.a) null);
            this.f129345f = null;
        }
        this.f129340a.removeAllViews();
    }

    /* JADX INFO: renamed from: n */
    public void m118106n() {
        if (this.f129350k > 0 && this.f129347h) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j3 = this.f129350k;
            this.f129349j = jCurrentTimeMillis + j3;
            this.f129340a.postDelayed(this.f129343d, j3);
            this.f129350k = 0L;
        }
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            interfaceC17856j2.mo117023a();
        }
        this.f129342c.m118122f(false);
    }

    /* JADX INFO: renamed from: o */
    public void m118107o() {
        if (!this.f129347h || this.f129348i <= 0) {
            return;
        }
        m118110r();
        this.f129340a.postDelayed(this.f129343d, this.f129348i);
    }

    /* JADX INFO: renamed from: p */
    public void m118108p() {
        int i3 = this.f129348i;
        if (i3 > 0 && this.f129347h) {
            this.f129340a.postDelayed(this.f129343d, i3);
        }
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            interfaceC17856j2.start();
        }
        this.f129342c.m118123g(true);
    }

    /* JADX INFO: renamed from: q */
    public void m118109q() {
        this.f129342c.m118123g(false);
        m118110r();
        InterfaceC17856j2 interfaceC17856j2 = this.f129345f;
        if (interfaceC17856j2 != null) {
            interfaceC17856j2.stop();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m118110r() {
        this.f129340a.removeCallbacks(this.f129343d);
    }
}
