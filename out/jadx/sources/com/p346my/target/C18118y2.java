package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.instreamads.InstreamAudioAd;
import com.p346my.target.instreamads.InstreamAudioAdPlayer;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.y2 */
/* JADX INFO: loaded from: classes6.dex */
public class C18118y2 {

    /* JADX INFO: renamed from: a */
    public final InstreamAudioAd f129567a;

    /* JADX INFO: renamed from: b */
    public final MenuFactory f129568b;

    /* JADX INFO: renamed from: c */
    public final C17736c3 f129569c;

    /* JADX INFO: renamed from: d */
    public final C17853j f129570d;

    /* JADX INFO: renamed from: e */
    public final C18024s5.a f129571e;

    /* JADX INFO: renamed from: f */
    public final C17971p2 f129572f;

    /* JADX INFO: renamed from: g */
    public final C18116y0 f129573g;

    /* JADX INFO: renamed from: h */
    public C17785f f129574h;

    /* JADX INFO: renamed from: i */
    public String f129575i;

    /* JADX INFO: renamed from: j */
    public C17808g5 f129576j;

    /* JADX INFO: renamed from: k */
    public C17757d5 f129577k;

    /* JADX INFO: renamed from: l */
    public InstreamAudioAd.InstreamAudioAdBanner f129578l;

    /* JADX INFO: renamed from: n */
    public List f129580n;

    /* JADX INFO: renamed from: o */
    public List f129581o;

    /* JADX INFO: renamed from: q */
    public float f129583q;

    /* JADX INFO: renamed from: r */
    public int f129584r;

    /* JADX INFO: renamed from: s */
    public int f129585s;

    /* JADX INFO: renamed from: t */
    public int f129586t;

    /* JADX INFO: renamed from: m */
    public final C17751d.a f129579m = new a();

    /* JADX INFO: renamed from: p */
    public float[] f129582p = new float[0];

    /* JADX INFO: renamed from: com.my.target.y2$a */
    public class a implements C17751d.a {
        public a() {
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            InstreamAudioAd.InstreamAudioAdListener listener = C18118y2.this.f129567a.getListener();
            if (listener != null) {
                C18118y2 c18118y2 = C18118y2.this;
                listener.onBannerShouldClose(c18118y2.f129567a, c18118y2.f129578l);
                AbstractC17864ja.m117087a("InstreamAudioAdEngine: onBannerShouldClose called by adChoicesOption");
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.y2$b */
    /* JADX INFO: loaded from: classes9.dex */
    public class b implements C17971p2.b {
        public b() {
        }

        @Override // com.p346my.target.C17971p2.b
        /* JADX INFO: renamed from: a */
        public void mo117588a(float f3, float f4, C17757d5 c17757d5) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            C18118y2 c18118y2 = C18118y2.this;
            if (c18118y2.f129576j == null || c18118y2.f129577k != c17757d5 || c18118y2.f129578l == null || (listener = c18118y2.f129567a.getListener()) == null) {
                return;
            }
            listener.onBannerTimeLeftChange(f3, f4, C18118y2.this.f129567a);
        }

        @Override // com.p346my.target.C17971p2.b
        /* JADX INFO: renamed from: a */
        public void mo117589a(C17757d5 c17757d5) {
            C18118y2 c18118y2 = C18118y2.this;
            if (c18118y2.f129576j == null || c18118y2.f129577k != c17757d5 || c18118y2.f129578l == null) {
                return;
            }
            InstreamAudioAd.InstreamAudioAdListener listener = c18118y2.f129567a.getListener();
            if (listener != null) {
                C18118y2 c18118y3 = C18118y2.this;
                listener.onBannerComplete(c18118y3.f129567a, c18118y3.f129578l);
            }
            C18118y2.this.m118316g();
        }

        @Override // com.p346my.target.C17971p2.b
        /* JADX INFO: renamed from: a */
        public void mo117590a(String str, C17757d5 c17757d5) {
            C18118y2 c18118y2 = C18118y2.this;
            if (c18118y2.f129576j == null || c18118y2.f129577k != c17757d5) {
                return;
            }
            InstreamAudioAd.InstreamAudioAdListener listener = c18118y2.f129567a.getListener();
            if (listener != null) {
                listener.onError(str, C18118y2.this.f129567a);
            }
            C18118y2.this.m118316g();
        }

        @Override // com.p346my.target.C17971p2.b
        /* JADX INFO: renamed from: b */
        public void mo117591b(C17757d5 c17757d5) {
            InstreamAudioAd.InstreamAudioAdListener listener;
            C18118y2 c18118y2 = C18118y2.this;
            if (c18118y2.f129576j == null || c18118y2.f129577k != c17757d5 || c18118y2.f129578l == null || (listener = c18118y2.f129567a.getListener()) == null) {
                return;
            }
            C18118y2 c18118y3 = C18118y2.this;
            listener.onBannerComplete(c18118y3.f129567a, c18118y3.f129578l);
        }

        @Override // com.p346my.target.C17971p2.b
        /* JADX INFO: renamed from: c */
        public void mo117592c(C17757d5 c17757d5) {
            C18118y2 c18118y2 = C18118y2.this;
            if (c18118y2.f129576j == null || c18118y2.f129577k != c17757d5 || c18118y2.f129578l == null) {
                return;
            }
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Ad shown, banner Id = " + c17757d5.getId());
            InstreamAudioAd.InstreamAudioAdListener listener = C18118y2.this.f129567a.getListener();
            if (listener != null) {
                C18118y2 c18118y3 = C18118y2.this;
                listener.onBannerStart(c18118y3.f129567a, c18118y3.f129578l);
            }
        }
    }

    public C18118y2(InstreamAudioAd instreamAudioAd, C17736c3 c17736c3, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        this.f129567a = instreamAudioAd;
        this.f129569c = c17736c3;
        this.f129570d = c17853j;
        this.f129571e = aVar;
        C17971p2 c17971p2M117569h = C17971p2.m117569h();
        this.f129572f = c17971p2M117569h;
        c17971p2M117569h.m117576a(new b());
        this.f129573g = C18116y0.m118265a();
        this.f129568b = menuFactory;
    }

    /* JADX INFO: renamed from: a */
    public static C18118y2 m118288a(InstreamAudioAd instreamAudioAd, C17736c3 c17736c3, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        return new C18118y2(instreamAudioAd, c17736c3, c17853j, aVar, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    public final C17770e1 m118289a(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        String str;
        C17757d5 c17757d5;
        if (this.f129580n == null || this.f129578l == null || (c17757d5 = this.f129577k) == null) {
            str = "InstreamAudioAdEngine: Can't find companion banner - no playing banner";
        } else {
            ArrayList<C17770e1> companionBanners = c17757d5.getCompanionBanners();
            int iIndexOf = this.f129580n.indexOf(instreamAdCompanionBanner);
            if (iIndexOf >= 0 && iIndexOf < companionBanners.size()) {
                return companionBanners.get(iIndexOf);
            }
            str = "InstreamAudioAdEngine: Can't find companion banner - provided instreamAdCompanionBanner not found in current playing banner";
        }
        AbstractC17864ja.m117087a(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m118290a() {
        this.f129572f.m117579c();
    }

    /* JADX INFO: renamed from: a */
    public void m118291a(float f3) {
        this.f129572f.m117580c(f3);
    }

    /* JADX INFO: renamed from: a */
    public void m118292a(int i3) {
        this.f129584r = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m118293a(Context context) {
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: handleAdChoicesClick called");
        C17785f c17785f = this.f129574h;
        if (c17785f != null) {
            if (c17785f.m116749b()) {
                return;
            }
            this.f129574h.m116747a(context);
            this.f129574h.m116748a(this.f129579m);
            return;
        }
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: hasn't adChoicesOptions");
        if (this.f129575i != null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: open adChoicesClickLink");
            AbstractC17891l3.m117209a(this.f129575i, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118294a(C17757d5 c17757d5, String str) {
        if (c17757d5 == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't send stat: banner is null");
            return;
        }
        Context contextM117581d = this.f129572f.m117581d();
        if (contextM117581d == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't send stat: context is null");
        } else {
            C17779ea.m116730a(c17757d5.getStatHolder().m116690b(str), contextM117581d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118295a(C17808g5 c17808g5) {
        if (c17808g5 == this.f129576j) {
            if (InstreamAdBreakType.MIDROLL.equals(c17808g5.m116847h())) {
                this.f129576j.m116841b(this.f129586t);
            }
            this.f129576j = null;
            this.f129577k = null;
            this.f129578l = null;
            this.f129585s = -1;
            InstreamAudioAd.InstreamAudioAdListener listener = this.f129567a.getListener();
            if (listener != null) {
                listener.onComplete(c17808g5.m116847h(), this.f129567a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118296a(C17808g5 c17808g5, float f3) {
        C18018s c18018sM116849j = c17808g5.m116849j();
        if (c18018sM116849j == null) {
            m118295a(c17808g5);
            return;
        }
        if (!InstreamAdBreakType.MIDROLL.equals(c17808g5.m116847h())) {
            m118302a(c18018sM116849j, c17808g5);
            return;
        }
        c18018sM116849j.m117828c(true);
        c18018sM116849j.m117816b(f3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c18018sM116849j);
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: Using doAfter service for point - " + f3);
        m118304a(arrayList, c17808g5, f3);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m118309b(C17808g5 c17808g5, C17736c3 c17736c3, C17904m c17904m) {
        if (c17736c3 != null) {
            C17808g5 c17808g5M116566a = c17736c3.m116566a(c17808g5.m116847h());
            if (c17808g5M116566a != null) {
                c17808g5.m116839a(c17808g5M116566a);
            }
            if (c17808g5 == this.f129576j) {
                this.f129581o = c17808g5.m116843d();
                m118316g();
                return;
            }
            return;
        }
        if (c17904m != null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Loading doAfter service failed - " + c17904m.f128512b);
        }
        if (c17808g5 == this.f129576j) {
            m118296a(c17808g5, this.f129583q);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m118297a(C17808g5 c17808g5, C17736c3 c17736c3, C17904m c17904m, float f3) {
        if (c17736c3 != null) {
            C17808g5 c17808g5M116566a = c17736c3.m116566a(c17808g5.m116847h());
            if (c17808g5M116566a != null) {
                c17808g5.m116839a(c17808g5M116566a);
            }
            if (c17808g5 == this.f129576j && f3 == this.f129583q) {
                m118308b(c17808g5, f3);
                return;
            }
            return;
        }
        if (c17904m != null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Loading midpoint services failed - " + c17904m.f128512b);
        }
        if (c17808g5 == this.f129576j && f3 == this.f129583q) {
            m118296a(c17808g5, f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118300a(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        C17770e1 c17770e1M118289a = m118289a(instreamAdCompanionBanner);
        if (c17770e1M118289a == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't handle click - companion banner not found");
        } else {
            this.f129573g.m118268a(c17770e1M118289a, 1, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118301a(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        this.f129572f.m117575a(instreamAudioAdPlayer);
    }

    /* JADX INFO: renamed from: a */
    public final void m118302a(C18018s c18018s, final C17808g5 c17808g5) {
        Context contextM117581d = this.f129572f.m117581d();
        if (contextM117581d == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't load doAfter service - context is null");
            return;
        }
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: Loading doAfter service - " + c18018s.f129083b);
        C18134z2.m118389a(c18018s, this.f129570d, this.f129571e, this.f129584r).m117189a(new AbstractC17887l.b() { // from class: com.my.target.hf
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128217a.m118309b(c17808g5, (C17736c3) abstractC17985q, c17904m);
            }
        }).mo117190a(this.f129571e.m117904a(), contextM117581d);
    }

    /* JADX INFO: renamed from: a */
    public void m118303a(String str) {
        m118320k();
        C17808g5 c17808g5M116566a = this.f129569c.m116566a(str);
        this.f129576j = c17808g5M116566a;
        if (c17808g5M116566a == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: No section with name " + str);
            return;
        }
        this.f129572f.m117573a(c17808g5M116566a.m116844e());
        this.f129586t = this.f129576j.m116845f();
        this.f129585s = -1;
        this.f129581o = this.f129576j.m116843d();
        m118316g();
    }

    /* JADX INFO: renamed from: a */
    public final void m118304a(ArrayList arrayList, final C17808g5 c17808g5, final float f3) {
        Context contextM117581d = this.f129572f.m117581d();
        if (contextM117581d == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't load midpoint services - context is null");
            return;
        }
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: Loading midpoint services for point - " + f3);
        C18134z2.m118390a(arrayList, this.f129570d, this.f129571e, this.f129584r).m117189a(new AbstractC17887l.b() { // from class: com.my.target.gf
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128183a.m118297a(c17808g5, f3, (C17736c3) abstractC17985q, c17904m);
            }
        }).mo117190a(this.f129571e.m117904a(), contextM117581d);
    }

    /* JADX INFO: renamed from: a */
    public void m118305a(float[] fArr) {
        this.f129582p = fArr;
    }

    /* JADX INFO: renamed from: b */
    public InstreamAudioAd.InstreamAudioAdBanner m118306b() {
        return this.f129578l;
    }

    /* JADX INFO: renamed from: b */
    public void m118307b(float f3) {
        m118320k();
        for (float f4 : this.f129582p) {
            if (Float.compare(f4, f3) == 0) {
                C17808g5 c17808g5M116566a = this.f129569c.m116566a(InstreamAdBreakType.MIDROLL);
                this.f129576j = c17808g5M116566a;
                if (c17808g5M116566a != null) {
                    this.f129572f.m117573a(c17808g5M116566a.m116844e());
                    this.f129586t = this.f129576j.m116845f();
                    this.f129585s = -1;
                    this.f129583q = f3;
                    m118308b(this.f129576j, f3);
                    return;
                }
                return;
            }
        }
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: Attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
    }

    /* JADX INFO: renamed from: b */
    public final void m118308b(C17808g5 c17808g5, float f3) {
        ArrayList arrayList = new ArrayList();
        for (C17757d5 c17757d5 : c17808g5.m116843d()) {
            if (c17757d5.getPoint() == f3) {
                arrayList.add(c17757d5);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.f129585s < size - 1) {
            this.f129581o = arrayList;
            m118316g();
            return;
        }
        ArrayList arrayListM116835a = c17808g5.m116835a(f3);
        if (arrayListM116835a.size() > 0) {
            m118304a(arrayListM116835a, c17808g5, f3);
            return;
        }
        AbstractC17864ja.m117087a("InstreamAudioAdEngine: There is no one midpoint service for point - " + f3);
        m118296a(c17808g5, f3);
    }

    /* JADX INFO: renamed from: b */
    public void m118310b(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextM117581d = this.f129572f.m117581d();
        if (contextM117581d == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't handle click - context is null");
            return;
        }
        C17770e1 c17770e1M118289a = m118289a(instreamAdCompanionBanner);
        if (c17770e1M118289a == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't handle click - companion banner not found");
        } else {
            this.f129573g.m118268a(c17770e1M118289a, 1, contextM117581d);
        }
    }

    /* JADX INFO: renamed from: c */
    public InstreamAudioAdPlayer m118311c() {
        return this.f129572f.m117582e();
    }

    /* JADX INFO: renamed from: c */
    public void m118312c(InstreamAudioAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextM117581d = this.f129572f.m117581d();
        if (contextM117581d == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't handle show - context is null");
            return;
        }
        C17770e1 c17770e1M118289a = m118289a(instreamAdCompanionBanner);
        if (c17770e1M118289a == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: Can't handle show - companion banner not found");
        } else {
            C17779ea.m116730a(c17770e1M118289a.getStatHolder().m116690b("playbackStarted"), contextM117581d);
        }
    }

    /* JADX INFO: renamed from: d */
    public float m118313d() {
        return this.f129572f.m117583f();
    }

    /* JADX INFO: renamed from: e */
    public void m118314e() {
        if (this.f129577k == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: can't handle click - no playing banner");
            return;
        }
        Context contextM117581d = this.f129572f.m117581d();
        if (contextM117581d == null) {
            AbstractC17864ja.m117087a("InstreamAudioAdEngine: can't handle click - context is null");
        } else {
            this.f129573g.m118268a(this.f129577k, 1, contextM117581d);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m118315f() {
        if (this.f129576j != null) {
            this.f129572f.m117585i();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m118316g() {
        List list;
        List listM116541a;
        C17808g5 c17808g5 = this.f129576j;
        if (c17808g5 == null) {
            return;
        }
        if (this.f129586t == 0 || (list = this.f129581o) == null) {
            m118296a(c17808g5, this.f129583q);
            return;
        }
        int i3 = this.f129585s + 1;
        if (i3 >= list.size()) {
            m118296a(this.f129576j, this.f129583q);
            return;
        }
        this.f129585s = i3;
        C17757d5 c17757d5 = (C17757d5) this.f129581o.get(i3);
        if ("statistics".equals(c17757d5.getType())) {
            m118294a(c17757d5, "playbackStarted");
            m118316g();
            return;
        }
        int i4 = this.f129586t;
        if (i4 > 0) {
            this.f129586t = i4 - 1;
        }
        this.f129577k = c17757d5;
        this.f129578l = InstreamAudioAd.InstreamAudioAdBanner.newBanner(c17757d5);
        this.f129580n = new ArrayList(this.f129578l.companionBanners);
        C17732c adChoices = this.f129577k.getAdChoices();
        if (adChoices != null) {
            this.f129575i = adChoices.m116543b();
            listM116541a = adChoices.m116541a();
        } else {
            listM116541a = null;
        }
        if (listM116541a != null) {
            this.f129574h = C17785f.m116745a(listM116541a, this.f129568b);
        }
        this.f129572f.m117574a(c17757d5);
    }

    /* JADX INFO: renamed from: h */
    public void m118317h() {
        if (this.f129576j != null) {
            this.f129572f.m117586j();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m118318i() {
        m118294a(this.f129577k, "closedByUser");
        m118320k();
    }

    /* JADX INFO: renamed from: j */
    public void m118319j() {
        m118294a(this.f129577k, "closedByUser");
        this.f129572f.m117587k();
        m118316g();
    }

    /* JADX INFO: renamed from: k */
    public void m118320k() {
        if (this.f129576j != null) {
            this.f129572f.m117587k();
            m118295a(this.f129576j);
        }
    }
}
