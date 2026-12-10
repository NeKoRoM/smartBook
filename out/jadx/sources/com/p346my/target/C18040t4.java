package com.p346my.target;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.json.C13467f5;
import com.p346my.target.common.models.ImageData;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.t4 */
/* JADX INFO: loaded from: classes4.dex */
public final class C18040t4 implements InterfaceC17956o4, InterfaceC18027s8.a, C18006r4.a, InterfaceC17913m8.a, InterfaceC18104x4.a {

    /* JADX INFO: renamed from: a */
    public final C17720b4 f129159a;

    /* JADX INFO: renamed from: b */
    public final C18100x0 f129160b;

    /* JADX INFO: renamed from: c */
    public final b f129161c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18027s8 f129162d;

    /* JADX INFO: renamed from: e */
    public final c f129163e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC17960o8 f129164f;

    /* JADX INFO: renamed from: g */
    public final Handler f129165g;

    /* JADX INFO: renamed from: h */
    public boolean f129166h;

    /* JADX INFO: renamed from: j */
    public InterfaceC17909m4 f129168j;

    /* JADX INFO: renamed from: k */
    public C17785f f129169k;

    /* JADX INFO: renamed from: m */
    public long f129171m;

    /* JADX INFO: renamed from: n */
    public long f129172n;

    /* JADX INFO: renamed from: o */
    public boolean f129173o;

    /* JADX INFO: renamed from: p */
    public boolean f129174p;

    /* JADX INFO: renamed from: l */
    public a f129170l = a.DISABLED;

    /* JADX INFO: renamed from: i */
    public final Runnable f129167i = new Runnable() { // from class: com.my.target.re
        @Override // java.lang.Runnable
        public final void run() {
            this.f129069b.m117961q();
        }
    };

    /* JADX INFO: renamed from: com.my.target.t4$a */
    /* JADX INFO: loaded from: classes7.dex */
    public enum a {
        DISABLED,
        RULED_BY_POST,
        RULED_BY_VIDEO
    }

    /* JADX INFO: renamed from: com.my.target.t4$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b extends InterfaceC17956o4.a {
        /* JADX INFO: renamed from: a */
        void mo116583a(Context context);
    }

    /* JADX INFO: renamed from: com.my.target.t4$c */
    /* JADX INFO: loaded from: classes5.dex */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C18040t4 f129179a;

        public c(C18040t4 c18040t4) {
            this.f129179a = c18040t4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f129179a.m117960p()) {
                this.f129179a.m117962r();
            } else {
                this.f129179a.m117964t();
            }
        }
    }

    public C18040t4(C17879k8 c17879k8, C17720b4 c17720b4, b bVar) {
        this.f129159a = c17720b4;
        C18100x0 clickArea = c17720b4.getClickArea();
        this.f129160b = clickArea;
        this.f129161c = bVar;
        this.f129165g = c17879k8.m117150d();
        InterfaceC17960o8 interfaceC17960o8M117151e = c17879k8.m117151e();
        this.f129164f = interfaceC17960o8M117151e;
        interfaceC17960o8M117151e.setColor(c17720b4.getPromoStyleSettings().m117782h());
        InterfaceC17913m8 interfaceC17913m8M117141a = c17879k8.m117141a(this);
        interfaceC17913m8M117141a.setBanner(c17720b4);
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        List<C18039t3> interstitialAdCards = c17720b4.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty()) {
            C17811g8 c17811g8M117149c = c17879k8.m117149c();
            c17879k8.m117146a(c17811g8M117149c, interstitialAdCards, this);
            this.f129162d = c17879k8.m117144a(c17720b4, interfaceC17913m8M117141a.mo117345a(), interfaceC17960o8M117151e.mo117556a(), c17811g8M117149c, this);
        } else if (videoBanner != null) {
            this.f129166h = clickArea.f129444n || clickArea.f129443m;
            C18099x c18099xM117148b = c17879k8.m117148b();
            InterfaceC18027s8 interfaceC18027s8M117144a = c17879k8.m117144a(c17720b4, interfaceC17913m8M117141a.mo117345a(), interfaceC17960o8M117151e.mo117556a(), c18099xM117148b, this);
            this.f129162d = interfaceC18027s8M117144a;
            c18099xM117148b.m118190a(videoBanner.getWidth(), videoBanner.getHeight());
            this.f129168j = c17879k8.m117140a(videoBanner, c18099xM117148b, this);
            interfaceC17960o8M117151e.setMaxTime(videoBanner.getDuration());
            ImageData preview = videoBanner.getPreview();
            interfaceC18027s8M117144a.setBackgroundImage(preview == null ? c17720b4.getImage() : preview);
        } else {
            InterfaceC18027s8 interfaceC18027s8M117144a2 = c17879k8.m117144a(c17720b4, interfaceC17913m8M117141a.mo117345a(), interfaceC17960o8M117151e.mo117556a(), null, this);
            this.f129162d = interfaceC18027s8M117144a2;
            interfaceC18027s8M117144a2.mo117923d();
            interfaceC18027s8M117144a2.setBackgroundImage(c17720b4.getImage());
        }
        this.f129162d.setBanner(c17720b4);
        this.f129163e = new c(this);
        m117955a(c17720b4);
        bVar.mo116423a(c17720b4, this.f129162d.mo117915a());
        m117957a(c17720b4.getAdChoices());
    }

    /* JADX INFO: renamed from: a */
    public static C18040t4 m117953a(C17879k8 c17879k8, C17720b4 c17720b4, b bVar) {
        return new C18040t4(c17879k8, c17720b4, bVar);
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: a */
    public void mo116978a() {
        if (this.f129170l != a.DISABLED && this.f129171m > 0) {
            m117964t();
        }
        m117965u();
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: a */
    public void mo117732a(float f3, float f4) {
        if (this.f129170l == a.RULED_BY_VIDEO) {
            this.f129171m = (long) (this.f129172n - (1000.0f * f3));
        }
        this.f129164f.setTimeChanged(f3);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117954a(Context context) {
        m117959o();
    }

    /* JADX INFO: renamed from: a */
    public final void m117955a(C17720b4 c17720b4) {
        a aVar;
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner != null && videoBanner.isAutoPlay()) {
            if (videoBanner.isAllowClose()) {
                long allowCloseDelay = (long) (videoBanner.getAllowCloseDelay() * 1000.0f);
                this.f129172n = allowCloseDelay;
                this.f129171m = allowCloseDelay;
                if (allowCloseDelay > 0) {
                    aVar = a.RULED_BY_VIDEO;
                    this.f129170l = aVar;
                    m117964t();
                }
                m117962r();
                return;
            }
            this.f129162d.mo117921c();
            return;
        }
        if (!c17720b4.isAllowClose()) {
            this.f129170l = a.DISABLED;
            this.f129162d.mo117921c();
            return;
        }
        long allowCloseDelay2 = (long) (c17720b4.getAllowCloseDelay() * 1000.0f);
        this.f129172n = allowCloseDelay2;
        this.f129171m = allowCloseDelay2;
        if (allowCloseDelay2 <= 0) {
            AbstractC17864ja.m117087a("InterstitialPromoPresenterS2: Banner is allowed to close");
            m117962r();
            return;
        }
        AbstractC17864ja.m117087a("InterstitialPromoPresenterS2: Banner will be allowed to close in " + this.f129171m + " millis");
        aVar = a.RULED_BY_POST;
        this.f129170l = aVar;
        m117964t();
    }

    @Override // com.p346my.target.InterfaceC18104x4.a
    /* JADX INFO: renamed from: a */
    public void mo117956a(AbstractC17715b abstractC17715b) {
        Context context = this.f129162d.mo117915a().getContext();
        String strM117177d = C17881ka.m117177d(context);
        if (strM117177d != null) {
            C17779ea.m116730a(abstractC17715b.getStatHolder().m116683a(strM117177d), context);
        }
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b(C13467f5.f100134u), context);
    }

    @Override // com.p346my.target.InterfaceC18027s8.a, com.p346my.target.InterfaceC17913m8.a, com.p346my.target.InterfaceC18104x4.a
    /* JADX INFO: renamed from: a */
    public void mo117346a(AbstractC17715b abstractC17715b, int i3) {
        if (abstractC17715b != null) {
            this.f129161c.mo116424a(abstractC17715b, null, i3, mo116988j().getContext());
        } else {
            this.f129161c.mo116424a(this.f129159a, null, i3, mo116988j().getContext());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117957a(C17732c c17732c) {
        List listM116541a;
        if (c17732c == null || (listM116541a = c17732c.m116541a()) == null) {
            return;
        }
        C17785f c17785fM116745a = C17785f.m116745a(listM116541a, new C17821h1());
        this.f129169k = c17785fM116745a;
        c17785fM116745a.m116748a(new C17751d.a() { // from class: com.my.target.se
            @Override // com.p346my.target.C17751d.a
            /* JADX INFO: renamed from: a */
            public final void mo116641a(Context context) {
                this.f129148a.m117954a(context);
            }
        });
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: a */
    public void mo117925a(boolean z2) {
        C18010r8 promoStyleSettings = this.f129159a.getPromoStyleSettings();
        int iM117770b = promoStyleSettings.m117770b();
        int iArgb = Color.argb((int) (promoStyleSettings.m117772c() * 255.0f), Color.red(iM117770b), Color.green(iM117770b), Color.blue(iM117770b));
        InterfaceC18027s8 interfaceC18027s8 = this.f129162d;
        if (z2) {
            iM117770b = iArgb;
        }
        interfaceC18027s8.setPanelColor(iM117770b);
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: b */
    public void mo117733b() {
        this.f129162d.mo117922c(false);
        this.f129162d.mo117918a(true);
        this.f129162d.mo117923d();
        this.f129162d.mo117920b(false);
        this.f129162d.mo117924e();
        this.f129164f.setVisible(false);
        m117962r();
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: b */
    public void mo117926b(int i3) {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.mo117312l();
        }
        m117965u();
    }

    @Override // com.p346my.target.InterfaceC18104x4.a
    /* JADX INFO: renamed from: b */
    public void mo117958b(AbstractC17715b abstractC17715b) {
        C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b("render"), this.f129162d.mo117915a().getContext());
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: c */
    public void mo117927c() {
        C17732c adChoices = this.f129159a.getAdChoices();
        if (adChoices == null) {
            return;
        }
        m117965u();
        C17785f c17785f = this.f129169k;
        if (c17785f == null || !c17785f.m116749b()) {
            Context context = this.f129162d.mo117915a().getContext();
            C17785f c17785f2 = this.f129169k;
            if (c17785f2 == null) {
                AbstractC17891l3.m117209a(adChoices.m116543b(), context);
            } else {
                c17785f2.m116747a(context);
            }
        }
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: d */
    public void mo117734d() {
        this.f129162d.mo117922c(true);
        this.f129162d.mo117917a(0, (String) null);
        this.f129162d.mo117920b(false);
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void destroy() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.destroy();
        }
        m117965u();
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: e */
    public void mo117735e() {
        this.f129162d.mo117922c(true);
        this.f129162d.mo117923d();
        this.f129162d.mo117918a(false);
        this.f129162d.mo117920b(true);
        this.f129164f.setVisible(true);
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: f */
    public void mo117736f() {
        this.f129162d.mo117922c(false);
        this.f129162d.mo117918a(false);
        this.f129162d.mo117923d();
        this.f129162d.mo117920b(false);
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: g */
    public void mo117928g() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.mo117309b();
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public View getCloseButton() {
        return this.f129162d.getCloseButton();
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: h */
    public void mo117737h() {
        this.f129162d.mo117922c(true);
        this.f129162d.mo117917a(0, (String) null);
        this.f129162d.mo117920b(false);
        this.f129164f.setVisible(false);
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: i */
    public void mo117929i() {
        if (this.f129166h) {
            mo117346a(this.f129159a, 1);
        } else if (this.f129173o) {
            m117961q();
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: j */
    public View mo116988j() {
        return this.f129162d.mo117915a();
    }

    @Override // com.p346my.target.C18006r4.a
    /* JADX INFO: renamed from: k */
    public void mo117738k() {
        this.f129162d.mo117922c(false);
        this.f129162d.mo117918a(false);
        this.f129162d.mo117923d();
        this.f129162d.mo117920b(false);
        this.f129164f.setVisible(true);
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: l */
    public void mo117930l() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.mo117311i();
        }
        m117965u();
        this.f129161c.mo116425b(this.f129159a, mo116988j().getContext());
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: m */
    public void mo117931m() {
        m117965u();
        String adIconClickLink = this.f129159a.getAdIconClickLink();
        if (adIconClickLink == null) {
            return;
        }
        AbstractC17891l3.m117209a(adIconClickLink, this.f129162d.mo117915a().getContext());
    }

    @Override // com.p346my.target.InterfaceC18027s8.a
    /* JADX INFO: renamed from: n */
    public void mo117932n() {
        if (this.f129166h) {
            mo117346a(this.f129159a, 1);
            return;
        }
        if (this.f129174p) {
            if (this.f129160b.f129434d) {
                mo117346a((AbstractC17715b) null, 1);
            }
        } else {
            this.f129162d.mo117922c(true);
            this.f129162d.mo117917a(1, (String) null);
            this.f129162d.mo117920b(false);
            m117965u();
            this.f129165g.postDelayed(this.f129167i, 4000L);
            this.f129173o = true;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m117959o() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.destroy();
        }
        m117965u();
        this.f129161c.mo116422a(this.f129159a, mo116988j().getContext());
    }

    @Override // com.p346my.target.C18006r4.a
    public void onVideoCompleted() {
        C17757d5 videoBanner = this.f129159a.getVideoBanner();
        if (videoBanner != null) {
            if (videoBanner.isAllowReplay()) {
                this.f129162d.mo117917a(2, !TextUtils.isEmpty(videoBanner.getReplayActionText()) ? videoBanner.getReplayActionText() : null);
                this.f129162d.mo117922c(true);
            } else {
                this.f129174p = true;
            }
        }
        this.f129162d.mo117918a(true);
        this.f129162d.mo117920b(false);
        this.f129164f.setVisible(false);
        this.f129164f.setTimeChanged(0.0f);
        this.f129161c.mo116583a(this.f129162d.mo117915a().getContext());
        m117962r();
    }

    @Override // com.p346my.target.C18006r4.a
    public void onVolumeChanged(float f3) {
        this.f129162d.setSoundState(f3 != 0.0f);
    }

    /* JADX INFO: renamed from: p */
    public boolean m117960p() {
        a aVar = this.f129170l;
        if (aVar == a.DISABLED) {
            return true;
        }
        if (aVar == a.RULED_BY_POST) {
            this.f129171m -= 200;
        }
        return this.f129171m <= 0;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void pause() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.mo117308a();
        }
        this.f129165g.removeCallbacks(this.f129163e);
        m117965u();
    }

    /* JADX INFO: renamed from: q */
    public final void m117961q() {
        if (this.f129173o) {
            m117965u();
            this.f129162d.mo117922c(false);
            this.f129162d.mo117923d();
            this.f129173o = false;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m117962r() {
        this.f129162d.mo117919b();
        this.f129165g.removeCallbacks(this.f129163e);
        this.f129170l = a.DISABLED;
    }

    /* JADX INFO: renamed from: s */
    public void m117963s() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.mo117310g();
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void stop() {
        InterfaceC17909m4 interfaceC17909m4 = this.f129168j;
        if (interfaceC17909m4 != null) {
            interfaceC17909m4.mo117308a();
        }
        m117965u();
    }

    /* JADX INFO: renamed from: t */
    public void m117964t() {
        this.f129165g.removeCallbacks(this.f129163e);
        this.f129165g.postDelayed(this.f129163e, 200L);
        float f3 = this.f129172n;
        long j3 = this.f129171m;
        this.f129162d.mo117916a((int) ((j3 / 1000) + 1), (f3 - j3) / f3);
    }

    /* JADX INFO: renamed from: u */
    public final void m117965u() {
        this.f129173o = false;
        this.f129165g.removeCallbacks(this.f129167i);
    }
}
