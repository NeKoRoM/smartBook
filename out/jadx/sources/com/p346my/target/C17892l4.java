package com.p346my.target;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import com.p346my.target.common.models.VideoData;

/* JADX INFO: renamed from: com.my.target.l4 */
/* JADX INFO: loaded from: classes5.dex */
public class C17892l4 {

    /* JADX INFO: renamed from: a */
    public final C17757d5 f128441a;

    /* JADX INFO: renamed from: b */
    public final a f128442b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18072v4 f128443c;

    /* JADX INFO: renamed from: d */
    public final C17744cb f128444d;

    /* JADX INFO: renamed from: e */
    public final C18091w7 f128445e;

    /* JADX INFO: renamed from: f */
    public final C18023s4.c f128446f;

    /* JADX INFO: renamed from: g */
    public final C18023s4.b f128447g;

    /* JADX INFO: renamed from: h */
    public float f128448h;

    /* JADX INFO: renamed from: i */
    public boolean f128449i;

    /* JADX INFO: renamed from: j */
    public boolean f128450j;

    /* JADX INFO: renamed from: k */
    public boolean f128451k;

    /* JADX INFO: renamed from: l */
    public boolean f128452l;

    /* JADX INFO: renamed from: m */
    public boolean f128453m = true;

    /* JADX INFO: renamed from: com.my.target.l4$a */
    /* JADX INFO: loaded from: classes3.dex */
    public class a implements C17896l8.a {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m117229a(int i3) {
            C17892l4.this.m117216a(i3);
        }

        /* JADX INFO: renamed from: a */
        public void m117231a() {
            C17892l4 c17892l4 = C17892l4.this;
            if (c17892l4.f128449i) {
                c17892l4.m117228i();
                C17892l4.this.f128445e.m118171b(true);
                C17892l4.this.f128449i = false;
            } else {
                c17892l4.m117222c();
                C17892l4.this.f128445e.m118171b(false);
                C17892l4.this.f128449i = true;
            }
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: a */
        public void mo117232a(float f3) {
            C17892l4.this.f128443c.mo117006b(f3 <= 0.0f);
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: a */
        public void mo117233a(float f3, float f4) {
            C17892l4.this.f128443c.setTimeChanged(f3);
            C17892l4 c17892l4 = C17892l4.this;
            c17892l4.f128452l = false;
            if (!c17892l4.f128451k) {
                c17892l4.f128451k = true;
            }
            if (c17892l4.f128450j && c17892l4.f128441a.isAutoPlay() && C17892l4.this.f128441a.getAllowCloseDelay() <= f3) {
                C17892l4.this.f128443c.mo117011d();
            }
            C17892l4 c17892l5 = C17892l4.this;
            float f5 = c17892l5.f128448h;
            if (f3 > f5) {
                mo117233a(f5, f5);
                return;
            }
            c17892l5.m117215a(f3, f4);
            if (f3 == C17892l4.this.f128448h) {
                onVideoCompleted();
            }
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: a */
        public void mo117234a(String str) {
            AbstractC17864ja.m117087a("InterstitialMediaPresenter$MyMediaViewListener: Video playing error: " + str);
            C17892l4.this.f128445e.m118176g();
            C17892l4 c17892l4 = C17892l4.this;
            if (!c17892l4.f128453m) {
                c17892l4.m117214a();
                C17892l4.this.f128447g.mo117484b();
            } else {
                AbstractC17864ja.m117087a("InterstitialMediaPresenter$MyMediaViewListener: Try to play video stream from URL");
                C17892l4 c17892l5 = C17892l4.this;
                c17892l5.f128453m = false;
                c17892l5.m117225f();
            }
        }

        @Override // com.p346my.target.C17896l8.a
        /* JADX INFO: renamed from: c */
        public void mo117235c() {
            C17892l4 c17892l4 = C17892l4.this;
            c17892l4.m117217a(c17892l4.f128443c.getView().getContext());
            C17892l4.this.f128445e.m118175f();
            C17892l4.this.f128443c.pause();
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: d */
        public void mo117236d() {
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: e */
        public void mo117237e() {
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: f */
        public void mo117238f() {
        }

        @Override // com.p346my.target.C17896l8.a
        /* JADX INFO: renamed from: h */
        public void mo117239h() {
            C17892l4.this.f128445e.m118178i();
            C17892l4.this.f128443c.mo116997a();
            C17892l4 c17892l4 = C17892l4.this;
            if (c17892l4.f128449i) {
                c17892l4.m117222c();
            } else {
                c17892l4.m117228i();
            }
        }

        @Override // com.p346my.target.C17896l8.a
        /* JADX INFO: renamed from: j */
        public void mo117240j() {
            C17892l4.this.m117225f();
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: k */
        public void mo117241k() {
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: m */
        public void mo117242m() {
            C17892l4.this.f128445e.m118177h();
            C17892l4.this.m117214a();
            AbstractC17864ja.m117087a("InterstitialMediaPresenter$MyMediaViewListener: Video playing timeout");
            C17892l4.this.f128447g.mo117484b();
        }

        @Override // com.p346my.target.C17896l8.a
        /* JADX INFO: renamed from: n */
        public void mo117243n() {
            C17892l4 c17892l4 = C17892l4.this;
            if (!c17892l4.f128449i) {
                c17892l4.m117221b(c17892l4.f128443c.getView().getContext());
            }
            C17892l4.this.m117225f();
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        /* JADX INFO: renamed from: o */
        public void mo117244o() {
            C17892l4 c17892l4 = C17892l4.this;
            if (c17892l4.f128450j && c17892l4.f128441a.getAllowCloseDelay() == 0.0f) {
                C17892l4.this.f128443c.mo117011d();
            }
            C17892l4.this.f128443c.mo117004b();
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i3) {
            if (Build.VERSION.SDK_INT < 23 ? Thread.currentThread() != Looper.getMainLooper().getThread() : !Looper.getMainLooper().isCurrentThread()) {
                AbstractC17733c0.m116553e(new Runnable() { // from class: com.my.target.sc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f129146b.m117229a(i3);
                    }
                });
            } else {
                C17892l4.this.m117216a(i3);
            }
        }

        @Override // com.p346my.target.InterfaceC18083w.a
        public void onVideoCompleted() {
            C17892l4 c17892l4 = C17892l4.this;
            if (c17892l4.f128452l) {
                return;
            }
            c17892l4.f128452l = true;
            AbstractC17864ja.m117087a("InterstitialMediaPresenter$MyMediaViewListener: Video playing complete");
            C17892l4.this.f128445e.m118174e();
            C17892l4.this.m117227h();
            C17892l4 c17892l5 = C17892l4.this;
            c17892l5.f128446f.mo116583a(c17892l5.f128443c.getView().getContext());
            C17892l4.this.f128443c.mo117011d();
            C17892l4.this.f128443c.mo117012e();
            C17892l4.this.f128445e.m118172c();
        }
    }

    public C17892l4(C17862j8 c17862j8, C17757d5 c17757d5, InterfaceC18072v4 interfaceC18072v4, C18023s4.c cVar, C18023s4.b bVar) {
        this.f128441a = c17757d5;
        this.f128446f = cVar;
        this.f128447g = bVar;
        a aVar = new a();
        this.f128442b = aVar;
        this.f128443c = interfaceC18072v4;
        interfaceC18072v4.setMediaListener(aVar);
        C17744cb c17744cbM116625a = C17744cb.m116625a(c17757d5.getStatHolder());
        this.f128444d = c17744cbM116625a;
        c17744cbM116625a.m116629a(interfaceC18072v4.getPromoMediaView());
        this.f128445e = c17862j8.m117081a(c17757d5);
    }

    /* JADX INFO: renamed from: a */
    public static C17892l4 m117213a(C17862j8 c17862j8, C17757d5 c17757d5, InterfaceC18072v4 interfaceC18072v4, C18023s4.c cVar, C18023s4.b bVar) {
        return new C17892l4(c17862j8, c17757d5, interfaceC18072v4, cVar, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m117214a() {
        m117217a(this.f128443c.getView().getContext());
        this.f128443c.destroy();
    }

    /* JADX INFO: renamed from: a */
    public final void m117215a(float f3, float f4) {
        this.f128444d.m116628a(f3, f4);
        this.f128445e.m118163a(f3, f4);
    }

    /* JADX INFO: renamed from: a */
    public final void m117216a(int i3) {
        if (i3 == -3) {
            AbstractC17864ja.m117087a("InterstitialMediaPresenter: Audiofocus loss can duck, set volume to 0.3");
            if (this.f128449i) {
                return;
            }
            m117220b();
            return;
        }
        if (i3 == -2 || i3 == -1) {
            m117224e();
            AbstractC17864ja.m117087a("InterstitialMediaPresenter: Audiofocus loss, pausing");
        } else if (i3 == 1 || i3 == 2 || i3 == 4) {
            AbstractC17864ja.m117087a("InterstitialMediaPresenter: Audiofocus gain, unmuting");
            if (this.f128449i) {
                return;
            }
            m117228i();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117217a(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f128442b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117218a(C17720b4 c17720b4) {
        this.f128443c.mo117011d();
        this.f128443c.mo117001a(c17720b4);
    }

    /* JADX INFO: renamed from: a */
    public void m117219a(C17757d5 c17757d5, Context context) {
        VideoData videoData = (VideoData) c17757d5.getMediaData();
        if (videoData != null && videoData.getData() == null) {
            this.f128453m = false;
        }
        boolean zIsAllowClose = c17757d5.isAllowClose();
        this.f128450j = zIsAllowClose;
        if (zIsAllowClose && c17757d5.getAllowCloseDelay() == 0.0f && c17757d5.isAutoPlay()) {
            AbstractC17864ja.m117087a("InterstitialMediaPresenter: Banner is allowed to close");
            this.f128443c.mo117011d();
        }
        this.f128448h = c17757d5.getDuration();
        boolean zIsAutoMute = c17757d5.isAutoMute();
        this.f128449i = zIsAutoMute;
        if (zIsAutoMute) {
            this.f128443c.mo116998a(0);
            return;
        }
        if (c17757d5.isAutoPlay()) {
            m117221b(context);
        }
        this.f128443c.mo116998a(2);
    }

    /* JADX INFO: renamed from: b */
    public final void m117220b() {
        this.f128443c.mo116998a(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m117221b(Context context) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.f128442b, 3, 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m117222c() {
        m117217a(this.f128443c.getView().getContext());
        this.f128443c.mo116998a(0);
    }

    /* JADX INFO: renamed from: d */
    public void m117223d() {
        this.f128443c.mo117003a(true);
        m117217a(this.f128443c.getView().getContext());
        if (this.f128451k) {
            this.f128445e.m118173d();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m117224e() {
        this.f128443c.pause();
        m117217a(this.f128443c.getView().getContext());
        if (!this.f128443c.isPlaying() || this.f128443c.mo117010c()) {
            return;
        }
        this.f128445e.m118175f();
    }

    /* JADX INFO: renamed from: f */
    public final void m117225f() {
        this.f128443c.mo117009c(this.f128453m);
    }

    /* JADX INFO: renamed from: g */
    public void m117226g() {
        m117217a(this.f128443c.getView().getContext());
    }

    /* JADX INFO: renamed from: h */
    public final void m117227h() {
        this.f128443c.mo117011d();
        m117217a(this.f128443c.getView().getContext());
        this.f128443c.mo117003a(this.f128441a.isAllowReplay());
    }

    /* JADX INFO: renamed from: i */
    public final void m117228i() {
        if (this.f128443c.isPlaying()) {
            m117221b(this.f128443c.getView().getContext());
        }
        this.f128443c.mo116998a(2);
    }
}
