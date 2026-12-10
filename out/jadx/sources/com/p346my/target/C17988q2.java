package com.p346my.target;

import android.content.Context;
import android.view.View;
import com.json.C13467f5;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.VideoData;
import com.p346my.target.instreamads.InstreamAd;
import com.p346my.target.instreamads.InstreamAdPlayer;
import com.p346my.target.instreamads.InstreamAdVideoMotionPlayer;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.q2 */
/* JADX INFO: loaded from: classes12.dex */
public final class C17988q2 {

    /* JADX INFO: renamed from: a */
    public final InstreamAd f128856a;

    /* JADX INFO: renamed from: b */
    public final C18054u2 f128857b;

    /* JADX INFO: renamed from: c */
    public final C17853j f128858c;

    /* JADX INFO: renamed from: d */
    public final C18086w2 f128859d;

    /* JADX INFO: renamed from: e */
    public final C17874k3 f128860e;

    /* JADX INFO: renamed from: f */
    public final C18116y0 f128861f;

    /* JADX INFO: renamed from: g */
    public final C18024s5.a f128862g;

    /* JADX INFO: renamed from: h */
    public final MenuFactory f128863h;

    /* JADX INFO: renamed from: i */
    public C17812g9 f128864i;

    /* JADX INFO: renamed from: j */
    public C17857j3 f128865j;

    /* JADX INFO: renamed from: k */
    public AbstractC17786f0 f128866k;

    /* JADX INFO: renamed from: l */
    public InstreamAd.InstreamAdBanner f128867l;

    /* JADX INFO: renamed from: m */
    public InstreamAd.InstreamAdVideoMotionBanner f128868m;

    /* JADX INFO: renamed from: o */
    public List f128870o;

    /* JADX INFO: renamed from: p */
    public List f128871p;

    /* JADX INFO: renamed from: q */
    public C17785f f128872q;

    /* JADX INFO: renamed from: r */
    public String f128873r;

    /* JADX INFO: renamed from: u */
    public float f128876u;

    /* JADX INFO: renamed from: v */
    public int f128877v;

    /* JADX INFO: renamed from: w */
    public int f128878w;

    /* JADX INFO: renamed from: x */
    public int f128879x;

    /* JADX INFO: renamed from: n */
    public final C17751d.a f128869n = new a();

    /* JADX INFO: renamed from: s */
    public float[] f128874s = new float[0];

    /* JADX INFO: renamed from: t */
    public int f128875t = 0;

    /* JADX INFO: renamed from: com.my.target.q2$a */
    /* JADX INFO: loaded from: classes8.dex */
    public class a implements C17751d.a {
        public a() {
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            InstreamAd.InstreamAdListener listener = C17988q2.this.f128856a.getListener();
            if (listener == null) {
                AbstractC17864ja.m117087a("InstreamAdEngine: can't call onBannerShouldClose callback, instreamAdListener is null");
                return;
            }
            if (C17988q2.this.f128866k.getType().equals("video-motion")) {
                AbstractC17864ja.m117087a("InstreamAdEngine: onVideoMotionBannerShouldClose called by adChoicesOption");
                C17988q2 c17988q2 = C17988q2.this;
                listener.onVideoMotionBannerShouldClose(c17988q2.f128856a, c17988q2.f128868m);
            } else {
                if (C17988q2.this.f128866k.getType().equals("video")) {
                    AbstractC17864ja.m117087a("InstreamAdEngine: onBannerShouldClose called by adChoicesOption");
                    listener.onBannerShouldClose();
                    return;
                }
                AbstractC17864ja.m117087a("InstreamAdEngine: ignore " + C17988q2.this.f128866k.getType() + " banner type for closing by adChoicesOption");
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.q2$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class b implements C17812g9.a {

        /* JADX INFO: renamed from: a */
        public final C17863j9 f128881a;

        /* JADX INFO: renamed from: b */
        public final C18116y0 f128882b;

        /* JADX INFO: renamed from: c */
        public final WeakReference f128883c;

        public b(C17863j9 c17863j9, C18116y0 c18116y0, Context context) {
            this.f128881a = c17863j9;
            this.f128882b = c18116y0;
            this.f128883c = new WeakReference(context.getApplicationContext());
        }

        @Override // com.p346my.target.C17812g9.a
        /* JADX INFO: renamed from: a */
        public void mo116864a(String str) {
            Context context = (Context) this.f128883c.get();
            if (context == null) {
                return;
            }
            C17721b5.m116490a("WebView error").m116498e(str).m116496c(this.f128881a.getId()).m116495b(context);
        }

        @Override // com.p346my.target.C17812g9.a
        /* JADX INFO: renamed from: b */
        public void mo116865b(String str) {
            Context context = (Context) this.f128883c.get();
            if (context == null) {
                return;
            }
            this.f128882b.m118270a(this.f128881a, str, 1, context);
        }
    }

    /* JADX INFO: renamed from: com.my.target.q2$c */
    /* JADX INFO: loaded from: classes9.dex */
    public class c implements C18086w2.a {
        public c() {
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: a */
        public void mo117660a(float f3, float f4, C17757d5 c17757d5) {
            InstreamAd.InstreamAdListener listener;
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null || (listener = c17988q2.f128856a.getListener()) == null) {
                return;
            }
            listener.onBannerTimeLeftChange(f3, f4, C17988q2.this.f128856a);
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: a */
        public void mo117661a(C17757d5 c17757d5) {
            InstreamAd.InstreamAdListener listener;
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null || (listener = c17988q2.f128856a.getListener()) == null) {
                return;
            }
            C17988q2 c17988q3 = C17988q2.this;
            listener.onBannerResume(c17988q3.f128856a, c17988q3.f128867l);
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: a */
        public void mo117662a(String str, C17757d5 c17757d5) {
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null) {
                return;
            }
            InstreamAd.InstreamAdListener listener = c17988q2.f128856a.getListener();
            if (listener != null) {
                listener.onError(str, C17988q2.this.f128856a);
            }
            C17988q2.this.m117655h();
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: b */
        public void mo117663b(C17757d5 c17757d5) {
            InstreamAd.InstreamAdListener listener;
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null || (listener = c17988q2.f128856a.getListener()) == null) {
                return;
            }
            C17988q2 c17988q3 = C17988q2.this;
            listener.onBannerPause(c17988q3.f128856a, c17988q3.f128867l);
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: c */
        public void mo117664c(C17757d5 c17757d5) {
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null || c17988q2.f128875t != 0) {
                return;
            }
            AbstractC17864ja.m117087a("InstreamAdEngine$VideoControllerListener: Ad shown, banner Id = " + c17757d5.getId());
            InstreamAd.InstreamAdListener listener = C17988q2.this.f128856a.getListener();
            if (listener != null) {
                C17988q2 c17988q3 = C17988q2.this;
                listener.onBannerStart(c17988q3.f128856a, c17988q3.f128867l);
            }
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: d */
        public void mo117665d(C17757d5 c17757d5) {
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null) {
                return;
            }
            C17863j9 shoppableBanner = c17757d5.getShoppableBanner();
            if (shoppableBanner != null && C17988q2.this.m117653f() && C17988q2.this.f128864i != null) {
                if (System.currentTimeMillis() - C17988q2.this.f128864i.m116862b() < shoppableBanner.getInteractionTimeoutMillis()) {
                    C17988q2.this.m117624a(shoppableBanner, "shoppableReplay");
                    C17988q2.this.f128859d.m118139a(c17757d5, true);
                    return;
                } else {
                    C17988q2.this.f128859d.m118155l();
                    C17988q2.this.f128875t = 2;
                }
            }
            InstreamAdPlayer player = C17988q2.this.f128856a.getPlayer();
            if (player != null) {
                player.stopAdVideo();
            }
            InstreamAd.InstreamAdListener listener = C17988q2.this.f128856a.getListener();
            if (listener != null) {
                C17988q2 c17988q3 = C17988q2.this;
                listener.onBannerComplete(c17988q3.f128856a, c17988q3.f128867l);
            }
            C17988q2 c17988q4 = C17988q2.this;
            if (c17988q4.f128875t == 0) {
                c17988q4.m117655h();
            }
        }

        @Override // com.p346my.target.C18086w2.a
        /* JADX INFO: renamed from: e */
        public void mo117666e(C17757d5 c17757d5) {
            InstreamAd.InstreamAdListener listener;
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c17757d5 || c17988q2.f128867l == null || (listener = c17988q2.f128856a.getListener()) == null) {
                return;
            }
            C17988q2 c17988q3 = C17988q2.this;
            listener.onBannerComplete(c17988q3.f128856a, c17988q3.f128867l);
        }
    }

    /* JADX INFO: renamed from: com.my.target.q2$d */
    public class d implements C17874k3.a {
        public d() {
        }

        @Override // com.p346my.target.C17874k3.a
        /* JADX INFO: renamed from: a */
        public void mo117111a(C18046ta c18046ta) {
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c18046ta || c17988q2.f128868m == null) {
                return;
            }
            InstreamAdPlayer player = c17988q2.f128856a.getPlayer();
            if (player != null) {
                player.stopAdVideo();
            }
            InstreamAd.InstreamAdListener listener = C17988q2.this.f128856a.getListener();
            if (listener != null) {
                C17988q2 c17988q3 = C17988q2.this;
                listener.onVideoMotionBannerComplete(c17988q3.f128856a, c17988q3.f128868m);
            }
            C17988q2 c17988q4 = C17988q2.this;
            if (c17988q4.f128875t == 0) {
                c17988q4.m117655h();
            }
        }

        @Override // com.p346my.target.C17874k3.a
        /* JADX INFO: renamed from: b */
        public void mo117112b(C18046ta c18046ta) {
            InstreamAd.InstreamAdListener listener;
            C17988q2 c17988q2 = C17988q2.this;
            if (c17988q2.f128865j == null || c17988q2.f128866k != c18046ta || c17988q2.f128868m == null || (listener = c17988q2.f128856a.getListener()) == null) {
                return;
            }
            C17988q2 c17988q3 = C17988q2.this;
            listener.onVideoMotionBannerStart(c17988q3.f128856a, c17988q3.f128868m);
        }
    }

    public C17988q2(InstreamAd instreamAd, C18054u2 c18054u2, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        this.f128856a = instreamAd;
        this.f128857b = c18054u2;
        this.f128858c = c17853j;
        this.f128862g = aVar;
        C18086w2 c18086w2M118134i = C18086w2.m118134i();
        this.f128859d = c18086w2M118134i;
        c18086w2M118134i.m118141a(new c());
        C18116y0 c18116y0M118265a = C18116y0.m118265a();
        this.f128861f = c18116y0M118265a;
        C17874k3 c17874k3M117107a = C17874k3.m117107a(c18116y0M118265a);
        this.f128860e = c17874k3M117107a;
        c17874k3M117107a.m117109a(new d());
        this.f128863h = menuFactory;
    }

    /* JADX INFO: renamed from: a */
    public static C17988q2 m117618a(InstreamAd instreamAd, C18054u2 c18054u2, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        return new C17988q2(instreamAd, c18054u2, c17853j, aVar, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    public View m117619a(Context context) {
        String str;
        C17812g9 c17812g9 = this.f128864i;
        if (c17812g9 != null) {
            return c17812g9.m116863c();
        }
        AbstractC17786f0 abstractC17786f0 = this.f128866k;
        if (abstractC17786f0 == null) {
            str = "InstreamAdEngine: no current banner";
        } else {
            C17863j9 shoppableBanner = abstractC17786f0.getShoppableBanner();
            if (shoppableBanner != null) {
                C17812g9 c17812g10 = new C17812g9(shoppableBanner, new C17880k9(shoppableBanner, this.f128861f, this.f128866k.getShoppableAdsData(), context), context);
                this.f128864i = c17812g10;
                c17812g10.m116860a(new b(shoppableBanner, this.f128861f, context));
                return this.f128864i.m116863c();
            }
            str = "InstreamAdEngine: no shoppable banner";
        }
        AbstractC17864ja.m117087a(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C17770e1 m117620a(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        String str;
        AbstractC17786f0 abstractC17786f0;
        if (this.f128870o == null || this.f128867l == null || (abstractC17786f0 = this.f128866k) == null) {
            str = "InstreamAdEngine: can't find companion banner - no playing banner";
        } else {
            ArrayList<C17770e1> companionBanners = abstractC17786f0.getCompanionBanners();
            int iIndexOf = this.f128870o.indexOf(instreamAdCompanionBanner);
            if (iIndexOf >= 0 && iIndexOf < companionBanners.size()) {
                return companionBanners.get(iIndexOf);
            }
            str = "InstreamAdEngine: can't find companion banner - provided instreamAdCompanionBanner not found in current playing banner";
        }
        AbstractC17864ja.m117087a(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m117621a() {
        this.f128859d.m118147c();
        m117639b();
    }

    /* JADX INFO: renamed from: a */
    public void m117622a(float f3) {
        this.f128859d.m118144b(f3);
    }

    /* JADX INFO: renamed from: a */
    public void m117623a(int i3) {
        this.f128877v = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m117624a(AbstractC17715b abstractC17715b, String str) {
        if (abstractC17715b == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: Can't send stat - banner is null");
            return;
        }
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: Can't send stat - context is null");
        } else {
            C17779ea.m116730a(abstractC17715b.getStatHolder().m116690b(str), contextM118148d);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117625a(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner, Context context) {
        C17770e1 c17770e1M117620a = m117620a(instreamAdCompanionBanner);
        if (c17770e1M117620a == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: can't handle click - companion banner is null");
        } else {
            this.f128861f.m118268a(c17770e1M117620a, 1, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117626a(InstreamAdPlayer instreamAdPlayer) {
        this.f128859d.m118140a(instreamAdPlayer);
    }

    /* JADX INFO: renamed from: a */
    public void m117627a(InstreamAdVideoMotionPlayer instreamAdVideoMotionPlayer) {
        this.f128860e.m117108a(instreamAdVideoMotionPlayer);
    }

    /* JADX INFO: renamed from: a */
    public void m117628a(C17857j3 c17857j3) {
        if (c17857j3 != this.f128865j) {
            return;
        }
        m117639b();
        if (InstreamAdBreakType.MIDROLL.equals(c17857j3.m117047h())) {
            this.f128865j.m117041b(this.f128879x);
        }
        this.f128865j = null;
        this.f128866k = null;
        this.f128867l = null;
        this.f128868m = null;
        this.f128878w = -1;
        InstreamAd.InstreamAdListener listener = this.f128856a.getListener();
        if (listener != null) {
            listener.onComplete(c17857j3.m117047h(), this.f128856a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117629a(C17857j3 c17857j3, float f3) {
        C18018s c18018sM117049j = c17857j3.m117049j();
        if (c18018sM117049j == null) {
            m117628a(c17857j3);
            return;
        }
        if (!InstreamAdBreakType.MIDROLL.equals(c17857j3.m117047h())) {
            m117633a(c18018sM117049j, c17857j3);
            return;
        }
        c18018sM117049j.m117828c(true);
        c18018sM117049j.m117816b(f3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c18018sM117049j);
        AbstractC17864ja.m117087a("InstreamAdEngine: Using doAfter service for point - " + f3);
        m117636a(arrayList, c17857j3, f3);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m117630a(C17857j3 c17857j3, C18054u2 c18054u2, IAdLoadingError iAdLoadingError, float f3) {
        if (c18054u2 != null) {
            C17857j3 c17857j3M117998a = c18054u2.m117998a(c17857j3.m117047h());
            if (c17857j3M117998a != null) {
                c17857j3.m117039a(c17857j3M117998a);
            }
            if (c17857j3 == this.f128865j && f3 == this.f128876u) {
                m117644b(c17857j3, f3);
                return;
            }
            return;
        }
        if (iAdLoadingError != null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: loading midpoint services failed - " + iAdLoadingError);
        }
        if (c17857j3 == this.f128865j && f3 == this.f128876u) {
            m117629a(c17857j3, f3);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m117645b(C17857j3 c17857j3, C18054u2 c18054u2, C17904m c17904m) {
        if (c18054u2 != null) {
            C17857j3 c17857j3M117998a = c18054u2.m117998a(c17857j3.m117047h());
            if (c17857j3M117998a != null) {
                c17857j3.m117039a(c17857j3M117998a);
            }
            if (c17857j3 == this.f128865j) {
                this.f128871p = c17857j3.m117043d();
                m117655h();
                return;
            }
            return;
        }
        if (c17904m != null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: Loading doAfter service failed - " + c17904m.f128512b);
        }
        if (c17857j3 == this.f128865j) {
            m117629a(c17857j3, this.f128876u);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117633a(C18018s c18018s, final C17857j3 c17857j3) {
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: Can't load doAfter service: context is null");
            return;
        }
        AbstractC17864ja.m117087a("InstreamAdEngine: Loading doAfter service - " + c18018s.f129083b);
        C18004r2.m117721a(c18018s, this.f128858c, this.f128862g, this.f128877v).m117189a(new AbstractC17887l.b() { // from class: com.my.target.ge
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128181a.m117645b(c17857j3, (C18054u2) abstractC17985q, c17904m);
            }
        }).mo117190a(this.f128862g.m117904a(), contextM118148d);
    }

    /* JADX INFO: renamed from: a */
    public void m117634a(String str) {
        m117635a(str, "shoppableAdsItemClick");
        m117635a(str, "click");
    }

    /* JADX INFO: renamed from: a */
    public void m117635a(String str, String str2) {
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: Can't send stat - context is null");
            return;
        }
        AbstractC17786f0 abstractC17786f0 = this.f128866k;
        if (abstractC17786f0 == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: hasn't current banner");
            return;
        }
        C17829h9 shoppableAdsData = abstractC17786f0.getShoppableAdsData();
        if (shoppableAdsData == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: hasn't shoppableAdsData");
            return;
        }
        for (C17955o3 c17955o3 : shoppableAdsData.m116944a()) {
            if (str.equals(c17955o3.f127975id)) {
                C17779ea.m116730a(c17955o3.f128740a.m116690b(str2), contextM118148d);
                C17779ea.m116730a(shoppableAdsData.m116945b().m116690b(str2), contextM118148d);
                return;
            }
        }
        AbstractC17864ja.m117087a("InstreamAdEngine: wrong shoppableAdsItemId");
    }

    /* JADX INFO: renamed from: a */
    public void m117636a(ArrayList arrayList, final C17857j3 c17857j3, final float f3) {
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: can't load midpoint services - context is null");
            return;
        }
        AbstractC17864ja.m117087a("InstreamAdEngine: Loading midpoint services for point - " + f3);
        C18004r2.m117722a(arrayList, this.f128858c, this.f128862g, this.f128877v).m117189a(new AbstractC17887l.b() { // from class: com.my.target.fe
            @Override // com.p346my.target.AbstractC17887l.b
            /* JADX INFO: renamed from: a */
            public final void mo116471a(AbstractC17985q abstractC17985q, C17904m c17904m) {
                this.f128115a.m117630a(c17857j3, f3, (C18054u2) abstractC17985q, c17904m);
            }
        }).mo117190a(this.f128862g.m117904a(), contextM118148d);
    }

    /* JADX INFO: renamed from: a */
    public void m117637a(boolean z2) {
        m117624a(this.f128866k, z2 ? "fullscreenOn" : "fullscreenOff");
    }

    /* JADX INFO: renamed from: a */
    public void m117638a(float[] fArr) {
        this.f128874s = fArr;
    }

    /* JADX INFO: renamed from: b */
    public void m117639b() {
        this.f128875t = 0;
        C17812g9 c17812g9 = this.f128864i;
        if (c17812g9 == null) {
            return;
        }
        c17812g9.m116858a();
        this.f128864i.m116860a((C17812g9.a) null);
        this.f128864i = null;
    }

    /* JADX INFO: renamed from: b */
    public void m117640b(float f3) {
        m117659l();
        for (float f4 : this.f128874s) {
            if (Float.compare(f4, f3) == 0) {
                C17857j3 c17857j3M117998a = this.f128857b.m117998a(InstreamAdBreakType.MIDROLL);
                this.f128865j = c17857j3M117998a;
                if (c17857j3M117998a != null) {
                    this.f128859d.m118145b(c17857j3M117998a.m117044e());
                    this.f128879x = this.f128865j.m117045f();
                    this.f128878w = -1;
                    this.f128876u = f3;
                    m117644b(this.f128865j, f3);
                    return;
                }
                return;
            }
        }
        AbstractC17864ja.m117087a("InstreamAdEngine: Attempt to start wrong midpoint, use one of InstreamAd.getMidPoints()");
    }

    /* JADX INFO: renamed from: b */
    public void m117641b(Context context) {
        AbstractC17864ja.m117087a("InstreamAdEngine: handleAdChoicesClick called");
        C17785f c17785f = this.f128872q;
        if (c17785f != null) {
            if (c17785f.m116749b()) {
                return;
            }
            this.f128872q.m116747a(context);
            this.f128872q.m116748a(this.f128869n);
            return;
        }
        AbstractC17864ja.m117087a("InstreamAdEngine: hasn't adChoicesOptions");
        if (this.f128873r != null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: open adChoicesClickLink");
            AbstractC17891l3.m117209a(this.f128873r, context);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117642b(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: can't handle click - context is null");
        } else {
            m117625a(instreamAdCompanionBanner, contextM118148d);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117643b(InstreamAdPlayer instreamAdPlayer) {
        this.f128859d.m118146b(instreamAdPlayer);
    }

    /* JADX INFO: renamed from: b */
    public void m117644b(C17857j3 c17857j3, float f3) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC17786f0 abstractC17786f0 : c17857j3.m117043d()) {
            if (abstractC17786f0.getPoint() == f3) {
                arrayList.add(abstractC17786f0);
            }
        }
        int size = arrayList.size();
        if (size > 0 && this.f128878w < size - 1) {
            this.f128871p = arrayList;
            m117655h();
            return;
        }
        ArrayList arrayListM117035a = c17857j3.m117035a(f3);
        if (arrayListM117035a.size() > 0) {
            m117636a(arrayListM117035a, c17857j3, f3);
            return;
        }
        AbstractC17864ja.m117087a("InstreamAdEngine: There is no one midpoint service for point - " + f3);
        m117629a(c17857j3, f3);
    }

    /* JADX INFO: renamed from: b */
    public void m117646b(String str) {
        m117635a(str, "shoppableAdsItemShow");
        m117635a(str, C13467f5.f100134u);
    }

    /* JADX INFO: renamed from: b */
    public void m117647b(boolean z2) {
        AbstractC17786f0 abstractC17786f0 = this.f128866k;
        if (abstractC17786f0 == null || abstractC17786f0.getShoppableBanner() == null) {
            return;
        }
        if (!z2 && this.f128875t == 2) {
            m117655h();
        }
        this.f128875t = z2 ? 1 : 0;
        m117624a(this.f128866k, z2 ? "shoppableOn" : "shoppableOff");
    }

    /* JADX INFO: renamed from: c */
    public InstreamAdPlayer m117648c() {
        return this.f128859d.m118149e();
    }

    /* JADX INFO: renamed from: c */
    public void m117649c(InstreamAd.InstreamAdCompanionBanner instreamAdCompanionBanner) {
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("can't handle show: context is null");
            return;
        }
        C17770e1 c17770e1M117620a = m117620a(instreamAdCompanionBanner);
        if (c17770e1M117620a == null) {
            AbstractC17864ja.m117087a("can't handle show: companion banner not found");
        } else {
            C17779ea.m116730a(c17770e1M117620a.getStatHolder().m116690b("playbackStarted"), contextM118148d);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m117650c(String str) {
        m117659l();
        C17857j3 c17857j3M117998a = this.f128857b.m117998a(str);
        this.f128865j = c17857j3M117998a;
        if (c17857j3M117998a == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: No section with name " + str);
            return;
        }
        this.f128859d.m118145b(c17857j3M117998a.m117044e());
        this.f128879x = this.f128865j.m117045f();
        this.f128878w = -1;
        this.f128871p = this.f128865j.m117043d();
        m117655h();
    }

    /* JADX INFO: renamed from: d */
    public float m117651d() {
        return this.f128859d.m118150f();
    }

    /* JADX INFO: renamed from: e */
    public void m117652e() {
        if (this.f128866k == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: can't handle click - no playing banner");
            return;
        }
        Context contextM118148d = this.f128859d.m118148d();
        if (contextM118148d == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: can't handle click - context is null");
        } else {
            this.f128861f.m118268a(this.f128866k, 1, contextM118148d);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m117653f() {
        return this.f128875t != 0;
    }

    /* JADX INFO: renamed from: g */
    public void m117654g() {
        if (this.f128865j != null) {
            this.f128859d.m118153j();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m117655h() {
        List list;
        List listM116541a;
        m117639b();
        C17857j3 c17857j3 = this.f128865j;
        if (c17857j3 == null) {
            return;
        }
        if (this.f128879x == 0 || (list = this.f128871p) == null) {
            m117629a(c17857j3, this.f128876u);
            return;
        }
        int i3 = this.f128878w + 1;
        if (i3 >= list.size()) {
            m117629a(this.f128865j, this.f128876u);
            return;
        }
        this.f128878w = i3;
        AbstractC17786f0 abstractC17786f0 = (AbstractC17786f0) this.f128871p.get(i3);
        if ("statistics".equals(abstractC17786f0.getType())) {
            m117624a(abstractC17786f0, "playbackStarted");
            m117655h();
            return;
        }
        int i4 = this.f128879x;
        if (i4 > 0) {
            this.f128879x = i4 - 1;
        }
        this.f128866k = abstractC17786f0;
        C17732c adChoices = abstractC17786f0.getAdChoices();
        if (adChoices != null) {
            this.f128873r = adChoices.m116543b();
            listM116541a = adChoices.m116541a();
        } else {
            listM116541a = null;
        }
        if (listM116541a != null) {
            this.f128872q = C17785f.m116745a(listM116541a, this.f128863h);
        }
        if (abstractC17786f0 instanceof C17757d5) {
            C17757d5 c17757d5 = (C17757d5) abstractC17786f0;
            if (c17757d5.getMediaData() instanceof VideoData) {
                this.f128867l = InstreamAd.InstreamAdBanner.newBanner(abstractC17786f0);
                this.f128870o = new ArrayList(this.f128867l.companionBanners);
                this.f128859d.m118138a(c17757d5);
                return;
            }
            return;
        }
        if (!(abstractC17786f0 instanceof C18046ta)) {
            AbstractC17864ja.m117087a("InstreamAdEngine: failed play instreamAd banner, can't recognize type ");
            return;
        }
        C18046ta c18046ta = (C18046ta) abstractC17786f0;
        InstreamAd.InstreamAdVideoMotionBanner instreamAdVideoMotionBannerNewBanner = InstreamAd.InstreamAdVideoMotionBanner.newBanner(c18046ta);
        this.f128868m = instreamAdVideoMotionBannerNewBanner;
        if (instreamAdVideoMotionBannerNewBanner == null) {
            AbstractC17864ja.m117087a("InstreamAdEngine: can't create instreamAdVideoMotionBanner");
        } else {
            this.f128860e.m117110a(c18046ta, instreamAdVideoMotionBannerNewBanner);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m117656i() {
        if (this.f128865j != null) {
            this.f128859d.m118154k();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m117657j() {
        m117624a(this.f128866k, "closedByUser");
        this.f128859d.m118156m();
        m117659l();
    }

    /* JADX INFO: renamed from: k */
    public void m117658k() {
        m117624a(this.f128866k, "closedByUser");
        this.f128859d.m118156m();
        this.f128859d.m118155l();
        m117655h();
    }

    /* JADX INFO: renamed from: l */
    public void m117659l() {
        if (this.f128865j != null) {
            this.f128859d.m118155l();
            m117628a(this.f128865j);
        }
    }
}
