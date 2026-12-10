package com.p346my.target;

import android.content.Context;
import android.view.View;
import com.json.C13467f5;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.NativeAd;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import com.p346my.target.nativeads.views.MediaAdView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.o6 */
/* JADX INFO: loaded from: classes13.dex */
public final class C17958o6 implements InterfaceC17822h2 {

    /* JADX INFO: renamed from: a */
    public final NativeAd f128748a;

    /* JADX INFO: renamed from: d */
    public final C17843i6 f128751d;

    /* JADX INFO: renamed from: f */
    public final C18122y6 f128753f;

    /* JADX INFO: renamed from: g */
    public final NativePromoBanner f128754g;

    /* JADX INFO: renamed from: h */
    public final C18009r7 f128755h;

    /* JADX INFO: renamed from: i */
    public NativeAd.NativeAdMediaListener f128756i;

    /* JADX INFO: renamed from: j */
    public boolean f128757j;

    /* JADX INFO: renamed from: b */
    public final ArrayList f128749b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f128750c = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final C18116y0 f128752e = C18116y0.m118265a();

    /* JADX INFO: renamed from: com.my.target.o6$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static class a implements C18122y6.c {

        /* JADX INFO: renamed from: a */
        public final C17958o6 f128758a;

        /* JADX INFO: renamed from: b */
        public final NativeAd f128759b;

        public a(C17958o6 c17958o6, NativeAd nativeAd) {
            this.f128758a = c17958o6;
            this.f128759b = nativeAd;
        }

        @Override // com.p346my.target.C18122y6.c
        /* JADX INFO: renamed from: a */
        public void mo117544a() {
            NativeAd.NativeAdMediaListener nativeAdMediaListener = this.f128758a.f128756i;
            if (nativeAdMediaListener != null) {
                nativeAdMediaListener.onIconLoad(this.f128759b);
            }
        }

        @Override // com.p346my.target.InterfaceC17828h8.a
        /* JADX INFO: renamed from: a */
        public void mo116940a(int i3, Context context) {
            this.f128758a.m117532a(i3, context);
        }

        @Override // com.p346my.target.C18122y6.c
        /* JADX INFO: renamed from: a */
        public void mo117545a(Context context) {
            String str;
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f128759b.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                this.f128758a.m117533a(context);
                AbstractC17864ja.m117087a("NativeAdEngine: there is no NativeAdChoicesOptionListener, default behaviour for closing the ad.");
                return;
            }
            if (adChoicesOptionListener.shouldCloseAutomatically()) {
                this.f128758a.m117533a(context);
                adChoicesOptionListener.onCloseAutomatically(this.f128759b);
                str = "NativeAdEngine: Ad should close automatically.";
            } else {
                adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f128759b);
                str = "NativeAdEngine: Ad shouldn't close automatically.";
            }
            AbstractC17864ja.m117087a(str);
        }

        @Override // com.p346my.target.C18122y6.c
        /* JADX INFO: renamed from: a */
        public void mo117546a(View view) {
            this.f128758a.m117534a(view);
        }

        @Override // com.p346my.target.InterfaceC17828h8.a
        /* JADX INFO: renamed from: a */
        public void mo116941a(View view, int i3, int i4) {
            this.f128758a.m117536a(view, i3, i4);
        }

        @Override // com.p346my.target.C17928n6.a
        /* JADX INFO: renamed from: a */
        public void mo117413a(C17911m6 c17911m6, String str, Context context) {
            this.f128758a.m117539a(c17911m6, str, context);
        }

        @Override // com.p346my.target.C17954o2.b
        /* JADX INFO: renamed from: a */
        public void mo116472a(boolean z2) {
            NativeAd.NativeAdChoicesListener adChoicesListener = this.f128759b.getAdChoicesListener();
            if (adChoicesListener == null) {
                return;
            }
            if (!z2) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f128759b);
                return;
            }
            NativePromoBanner banner = this.f128759b.getBanner();
            if (banner == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f128759b);
                return;
            }
            ImageData adChoicesIcon = banner.getAdChoicesIcon();
            if (adChoicesIcon == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f128759b);
            } else {
                adChoicesListener.onAdChoicesIconLoad(adChoicesIcon, true, this.f128759b);
            }
        }

        @Override // com.p346my.target.InterfaceC17828h8.a
        /* JADX INFO: renamed from: a */
        public void mo116942a(int[] iArr, Context context) {
            this.f128758a.m117540a(iArr, context);
        }

        @Override // com.p346my.target.C18106x6.b
        /* JADX INFO: renamed from: b */
        public void mo117547b() {
            this.f128758a.m117541d();
        }

        @Override // com.p346my.target.C18106x6.b
        /* JADX INFO: renamed from: c */
        public void mo117548c() {
            this.f128758a.m117531a();
        }

        @Override // com.p346my.target.C18106x6.b
        /* JADX INFO: renamed from: d */
        public void mo117549d() {
            this.f128758a.m117542f();
        }

        @Override // com.p346my.target.C18106x6.b
        /* JADX INFO: renamed from: e */
        public void mo117550e() {
            this.f128758a.m117543g();
        }

        @Override // com.p346my.target.C18122y6.c
        /* JADX INFO: renamed from: f */
        public void mo117551f() {
            NativeAd.NativeAdMediaListener nativeAdMediaListener = this.f128758a.f128756i;
            if (nativeAdMediaListener != null) {
                nativeAdMediaListener.onImageLoad(this.f128759b);
            }
        }

        @Override // com.p346my.target.InterfaceC18026s7
        public void onBannerClick(View view, int i3) {
            this.f128758a.m117535a(view, i3);
        }
    }

    public C17958o6(NativeAd nativeAd, C17843i6 c17843i6, MenuFactory menuFactory, Context context) {
        this.f128748a = nativeAd;
        this.f128751d = c17843i6;
        this.f128754g = NativePromoBanner.newBanner(c17843i6);
        C17757d5 videoBanner = c17843i6.getVideoBanner();
        C18009r7 c18009r7M117750a = C18009r7.m117750a(c17843i6, videoBanner != null ? 3 : 2, videoBanner, context);
        this.f128755h = c18009r7M117750a;
        C17895l7 c17895l7M117252a = C17895l7.m117252a(c18009r7M117750a, context);
        c17895l7M117252a.m117255a(nativeAd.isUseExoPlayer());
        this.f128753f = C18122y6.m118331a(c17843i6, new a(this, nativeAd), c17895l7M117252a, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    public static C17958o6 m117530a(NativeAd nativeAd, C17843i6 c17843i6, MenuFactory menuFactory, Context context) {
        return new C17958o6(nativeAd, c17843i6, menuFactory, context);
    }

    /* JADX INFO: renamed from: a */
    public void m117531a() {
        NativeAd.NativeAdListener listener = this.f128748a.getListener();
        if (listener != null) {
            listener.onVideoComplete(this.f128748a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117532a(int i3, Context context) {
        List<C17877k6> nativeAdCards = this.f128751d.getNativeAdCards();
        C17877k6 c17877k6 = (i3 < 0 || i3 >= nativeAdCards.size()) ? null : nativeAdCards.get(i3);
        if (c17877k6 == null || this.f128750c.contains(c17877k6)) {
            return;
        }
        C17779ea.m116730a(c17877k6.getStatHolder().m116690b("render"), context);
        this.f128750c.add(c17877k6);
    }

    /* JADX INFO: renamed from: a */
    public void m117533a(Context context) {
        this.f128753f.m118343b(context);
    }

    /* JADX INFO: renamed from: a */
    public void m117534a(View view) {
        C18009r7 c18009r7 = this.f128755h;
        if (c18009r7 != null) {
            c18009r7.m117764c();
        }
        if (this.f128757j) {
            return;
        }
        this.f128757j = true;
        int[] iArrM118348b = this.f128753f.m118348b();
        if (iArrM118348b != null) {
            m117540a(iArrM118348b, view.getContext());
        }
        NativeAd.NativeAdListener listener = this.f128748a.getListener();
        AbstractC17864ja.m117087a("NativeAdEngine: Ad shown, banner id = " + this.f128751d.getId());
        if (listener != null) {
            listener.onShow(this.f128748a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117535a(View view, int i3) {
        AbstractC17864ja.m117087a("NativeAdEngine: Click received by native ad");
        if (view != null) {
            m117537a(this.f128751d, i3, view.getContext());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117536a(View view, int i3, int i4) {
        AbstractC17864ja.m117087a("NativeAdEngine: Click on native card received");
        List<C17877k6> nativeAdCards = this.f128751d.getNativeAdCards();
        if (i3 >= 0 && i3 < nativeAdCards.size()) {
            m117537a(nativeAdCards.get(i3), i4, view.getContext());
        }
        C17762da statHolder = this.f128751d.getStatHolder();
        Context context = view.getContext();
        if (context != null) {
            C17779ea.m116730a(statHolder.m116690b(i4 == 2 ? "ctaClick" : "click"), context);
        }
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: a */
    public void mo116905a(View view, List list, int i3, MediaAdView mediaAdView) {
        unregisterView();
        C18009r7 c18009r7 = this.f128755h;
        if (c18009r7 != null) {
            c18009r7.m117759a(view, new C18009r7.b[0]);
        }
        this.f128753f.m118335a(view, list, i3, mediaAdView);
    }

    /* JADX INFO: renamed from: a */
    public final void m117537a(AbstractC17715b abstractC17715b, int i3, Context context) {
        m117538a(abstractC17715b, (String) null, i3, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m117538a(AbstractC17715b abstractC17715b, String str, int i3, Context context) {
        if (abstractC17715b != null) {
            if (str != null) {
                this.f128752e.m118270a(abstractC17715b, str, i3, context);
            } else {
                this.f128752e.m118268a(abstractC17715b, i3, context);
            }
        }
        NativeAd.NativeAdListener listener = this.f128748a.getListener();
        if (listener != null) {
            listener.onClick(this.f128748a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117539a(C17911m6 c17911m6, String str, Context context) {
        AbstractC17864ja.m117087a("NativeAdEngine: Click on native content received");
        m117538a(c17911m6, str, 1, context);
        C17779ea.m116730a(this.f128751d.getStatHolder().m116690b("click"), context);
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: a */
    public void mo116906a(NativeAd.NativeAdMediaListener nativeAdMediaListener) {
        this.f128756i = nativeAdMediaListener;
    }

    /* JADX INFO: renamed from: a */
    public void m117540a(int[] iArr, Context context) {
        if (this.f128757j) {
            String strM117177d = C17881ka.m117177d(context);
            List<C17877k6> nativeAdCards = this.f128751d.getNativeAdCards();
            int length = iArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = iArr[i3];
                C17877k6 c17877k6 = (i4 < 0 || i4 >= nativeAdCards.size()) ? null : nativeAdCards.get(i4);
                if (c17877k6 != null && !this.f128749b.contains(c17877k6)) {
                    C17762da statHolder = c17877k6.getStatHolder();
                    if (strM117177d != null) {
                        C17779ea.m116730a(statHolder.m116683a(strM117177d), context);
                    }
                    C17779ea.m116730a(statHolder.m116690b(C13467f5.f100134u), context);
                    this.f128749b.add(c17877k6);
                }
            }
        }
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: b */
    public String mo116907b() {
        return "myTarget";
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: c */
    public float mo116908c() {
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public void m117541d() {
        AbstractC17864ja.m117087a("NativeAdEngine: Video error");
        this.f128753f.m118333a();
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: e */
    public NativePromoBanner mo116909e() {
        return this.f128754g;
    }

    /* JADX INFO: renamed from: f */
    public void m117542f() {
        NativeAd.NativeAdListener listener = this.f128748a.getListener();
        if (listener != null) {
            listener.onVideoPause(this.f128748a);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m117543g() {
        NativeAd.NativeAdListener listener = this.f128748a.getListener();
        if (listener != null) {
            listener.onVideoPlay(this.f128748a);
        }
    }

    @Override // com.p346my.target.InterfaceC17822h2
    public void handleAdChoicesClick(Context context) {
        this.f128753f.m118350c(context);
    }

    @Override // com.p346my.target.InterfaceC17822h2
    public void unregisterView() {
        this.f128753f.m118360f();
        C18009r7 c18009r7 = this.f128755h;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
    }
}
