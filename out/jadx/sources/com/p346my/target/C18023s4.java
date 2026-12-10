package com.p346my.target;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.s4 */
/* JADX INFO: loaded from: classes9.dex */
public final class C18023s4 implements InterfaceC17956o4 {

    /* JADX INFO: renamed from: a */
    public final C17720b4 f129115a;

    /* JADX INFO: renamed from: b */
    public final e f129116b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18088w4 f129117c;

    /* JADX INFO: renamed from: d */
    public final Handler f129118d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public final c f129119e;

    /* JADX INFO: renamed from: f */
    public C17785f f129120f;

    /* JADX INFO: renamed from: g */
    public InterfaceC18072v4 f129121g;

    /* JADX INFO: renamed from: h */
    public ViewOnTouchListenerC18084w0 f129122h;

    /* JADX INFO: renamed from: i */
    public C17824h4 f129123i;

    /* JADX INFO: renamed from: j */
    public C17892l4 f129124j;

    /* JADX INFO: renamed from: k */
    public long f129125k;

    /* JADX INFO: renamed from: l */
    public long f129126l;

    /* JADX INFO: renamed from: com.my.target.s4$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final C18023s4 f129127a;

        public a(C18023s4 c18023s4) {
            this.f129127a = c18023s4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17892l4 c17892l4M117891d = this.f129127a.m117891d();
            if (c17892l4M117891d != null) {
                c17892l4M117891d.m117223d();
            }
            this.f129127a.m117892e().mo116425b(this.f129127a.m117890c(), view.getContext());
        }
    }

    /* JADX INFO: renamed from: com.my.target.s4$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo117484b();
    }

    /* JADX INFO: renamed from: com.my.target.s4$c */
    /* JADX INFO: loaded from: classes11.dex */
    public interface c extends InterfaceC17956o4.a {
        /* JADX INFO: renamed from: a */
        void mo116583a(Context context);
    }

    /* JADX INFO: renamed from: com.my.target.s4$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static class d implements InterfaceC18088w4.a {

        /* JADX INFO: renamed from: a */
        public final C18023s4 f129128a;

        public d(C18023s4 c18023s4) {
            this.f129128a = c18023s4;
        }

        /* JADX INFO: renamed from: a */
        public final void m117893a() {
            Context context = this.f129128a.mo116988j().getContext();
            C17732c adChoices = this.f129128a.m117890c().getAdChoices();
            if (adChoices == null) {
                return;
            }
            C17785f c17785f = this.f129128a.f129120f;
            if (c17785f == null || !c17785f.m116749b()) {
                if (c17785f == null) {
                    AbstractC17891l3.m117209a(adChoices.m116543b(), context);
                } else {
                    c17785f.m116747a(context);
                }
            }
        }

        @Override // com.p346my.target.InterfaceC18088w4.a
        /* JADX INFO: renamed from: a */
        public void mo117894a(int i3) {
            this.f129128a.m117892e().mo116424a(this.f129128a.m117890c(), null, i3, this.f129128a.mo116988j().getContext());
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            C17892l4 c17892l4M117891d = this.f129128a.m117891d();
            if (c17892l4M117891d != null) {
                c17892l4M117891d.m117214a();
            }
            this.f129128a.m117892e().mo116422a(this.f129128a.m117890c(), context);
        }

        @Override // com.p346my.target.InterfaceC18088w4.a
        /* JADX INFO: renamed from: c */
        public void mo117895c() {
            m117893a();
        }
    }

    /* JADX INFO: renamed from: com.my.target.s4$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18088w4 f129129a;

        public e(InterfaceC18088w4 interfaceC18088w4) {
            this.f129129a = interfaceC18088w4;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17864ja.m117087a("InterstitialPromoPresenter$ShowCloseButtonRunnable: Banner became just closeable");
            this.f129129a.mo117011d();
        }
    }

    public C18023s4(C17862j8 c17862j8, C17720b4 c17720b4, c cVar, Context context) {
        ViewOnTouchListenerC18084w0 viewOnTouchListenerC18084w0;
        ViewOnTouchListenerC18084w0 viewOnTouchListenerC18084w1;
        this.f129115a = c17720b4;
        this.f129119e = cVar;
        d dVar = new d(this);
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (c17720b4.getInterstitialAdCards().isEmpty()) {
            InterfaceC18072v4 interfaceC18072v4M117084b = (videoBanner == null || c17720b4.getStyle() != 1) ? c17862j8.m117084b() : c17862j8.m117085c();
            this.f129121g = interfaceC18072v4M117084b;
            viewOnTouchListenerC18084w0 = interfaceC18072v4M117084b;
        } else {
            ViewOnTouchListenerC18084w0 viewOnTouchListenerC18084w0M117080a = c17862j8.m117080a();
            this.f129122h = viewOnTouchListenerC18084w0M117080a;
            viewOnTouchListenerC18084w0 = viewOnTouchListenerC18084w0M117080a;
        }
        this.f129117c = viewOnTouchListenerC18084w0;
        this.f129116b = new e(this.f129117c);
        this.f129117c.setInterstitialPromoViewListener(dVar);
        this.f129117c.getCloseButton().setOnClickListener(new a(this));
        InterfaceC18072v4 interfaceC18072v4 = this.f129121g;
        if (interfaceC18072v4 != null && videoBanner != null) {
            C17892l4 c17892l4M117213a = C17892l4.m117213a(c17862j8, videoBanner, interfaceC18072v4, cVar, new b() { // from class: com.my.target.ne
                @Override // com.p346my.target.C18023s4.b
                /* JADX INFO: renamed from: b */
                public final void mo117484b() {
                    this.f128678a.m117889b();
                }
            });
            this.f129124j = c17892l4M117213a;
            c17892l4M117213a.m117219a(videoBanner, context);
            if (videoBanner.isAutoPlay()) {
                this.f129126l = 0L;
            }
        }
        this.f129117c.setBanner(c17720b4);
        this.f129117c.setClickArea(c17720b4.getClickArea());
        if (videoBanner == null || !videoBanner.isAutoPlay()) {
            long allowCloseDelay = (long) (c17720b4.getAllowCloseDelay() * 1000.0f);
            this.f129125k = allowCloseDelay;
            if (allowCloseDelay > 0) {
                AbstractC17864ja.m117087a("InterstitialPromoPresenter: Banner will be allowed to close in " + this.f129125k + " millis");
                m117887a(this.f129125k);
            } else {
                AbstractC17864ja.m117087a("InterstitialPromoPresenter: Banner is allowed to close");
                this.f129117c.mo117011d();
            }
        }
        List<C18039t3> interstitialAdCards = c17720b4.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty() && (viewOnTouchListenerC18084w1 = this.f129122h) != null) {
            this.f129123i = C17824h4.m116913a(interstitialAdCards, viewOnTouchListenerC18084w1);
        }
        C17824h4 c17824h4 = this.f129123i;
        if (c17824h4 != null) {
            c17824h4.m116914a(cVar);
        }
        C17732c adChoices = c17720b4.getAdChoices();
        if (adChoices != null) {
            m117888a(dVar, adChoices);
        }
        cVar.mo116423a(c17720b4, this.f129117c.getView());
    }

    /* JADX INFO: renamed from: a */
    public static C18023s4 m117886a(C17862j8 c17862j8, C17720b4 c17720b4, c cVar, Context context) {
        return new C18023s4(c17862j8, c17720b4, cVar, context);
    }

    /* JADX INFO: renamed from: a */
    private void m117887a(long j3) {
        this.f129118d.removeCallbacks(this.f129116b);
        this.f129126l = System.currentTimeMillis();
        this.f129118d.postDelayed(this.f129116b, j3);
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: a */
    public void mo116978a() {
        if (this.f129124j == null) {
            long j3 = this.f129125k;
            if (j3 > 0) {
                m117887a(j3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117888a(InterfaceC18088w4.a aVar, C17732c c17732c) {
        List listM116541a = c17732c.m116541a();
        if (listM116541a != null) {
            C17785f c17785fM116745a = C17785f.m116745a(listM116541a, new C17821h1());
            this.f129120f = c17785fM116745a;
            c17785fM116745a.m116748a(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117889b() {
        C17892l4 c17892l4 = this.f129124j;
        if (c17892l4 != null) {
            c17892l4.m117218a(this.f129115a);
            this.f129124j.m117214a();
            this.f129124j = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public C17720b4 m117890c() {
        return this.f129115a;
    }

    /* JADX INFO: renamed from: d */
    public C17892l4 m117891d() {
        return this.f129124j;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void destroy() {
        this.f129118d.removeCallbacks(this.f129116b);
        C17892l4 c17892l4 = this.f129124j;
        if (c17892l4 != null) {
            c17892l4.m117214a();
        }
    }

    /* JADX INFO: renamed from: e */
    public c m117892e() {
        return this.f129119e;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public View getCloseButton() {
        return this.f129117c.getCloseButton();
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: j */
    public View mo116988j() {
        return this.f129117c.getView();
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void pause() {
        C17892l4 c17892l4 = this.f129124j;
        if (c17892l4 != null) {
            c17892l4.m117224e();
        }
        this.f129118d.removeCallbacks(this.f129116b);
        if (this.f129126l > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f129126l;
            if (jCurrentTimeMillis > 0) {
                long j3 = this.f129125k;
                if (jCurrentTimeMillis < j3) {
                    this.f129125k = j3 - jCurrentTimeMillis;
                    return;
                }
            }
            this.f129125k = 0L;
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void stop() {
        C17892l4 c17892l4 = this.f129124j;
        if (c17892l4 != null) {
            c17892l4.m117226g();
        }
    }
}
