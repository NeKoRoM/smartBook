package com.p346my.target;

import android.content.Context;
import android.view.View;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.NativeBannerAd;
import com.p346my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.h7 */
/* JADX INFO: loaded from: classes9.dex */
public final class C17827h7 implements InterfaceC17839i2 {

    /* JADX INFO: renamed from: a */
    public final NativeBannerAd f128197a;

    /* JADX INFO: renamed from: b */
    public final C17843i6 f128198b;

    /* JADX INFO: renamed from: c */
    public final C18116y0 f128199c = C18116y0.m118265a();

    /* JADX INFO: renamed from: d */
    public final C17878k7 f128200d;

    /* JADX INFO: renamed from: e */
    public final NativeBanner f128201e;

    /* JADX INFO: renamed from: f */
    public final C18009r7 f128202f;

    /* JADX INFO: renamed from: g */
    public NativeBannerAd.NativeBannerAdMediaListener f128203g;

    /* JADX INFO: renamed from: com.my.target.h7$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static class a implements C17878k7.b {

        /* JADX INFO: renamed from: a */
        public final C17827h7 f128204a;

        /* JADX INFO: renamed from: b */
        public final NativeBannerAd f128205b;

        public a(C17827h7 c17827h7, NativeBannerAd nativeBannerAd) {
            this.f128204a = c17827h7;
            this.f128205b = nativeBannerAd;
        }

        @Override // com.p346my.target.C17878k7.b
        /* JADX INFO: renamed from: a */
        public void mo116937a() {
            NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener = this.f128204a.f128203g;
            if (nativeBannerAdMediaListener != null) {
                nativeBannerAdMediaListener.onIconLoad(this.f128205b);
            }
        }

        @Override // com.p346my.target.C17878k7.b
        /* JADX INFO: renamed from: a */
        public void mo116938a(View view) {
            this.f128204a.m116930a(view);
        }

        @Override // com.p346my.target.C17954o2.b
        /* JADX INFO: renamed from: a */
        public void mo116472a(boolean z2) {
            NativeBannerAd.NativeBannerAdChoicesListener adChoicesListener = this.f128205b.getAdChoicesListener();
            if (adChoicesListener == null) {
                return;
            }
            if (!z2) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f128205b);
                return;
            }
            NativeBanner banner = this.f128205b.getBanner();
            if (banner == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f128205b);
                return;
            }
            ImageData adChoicesIcon = banner.getAdChoicesIcon();
            if (adChoicesIcon == null) {
                adChoicesListener.onAdChoicesIconLoad(null, false, this.f128205b);
            } else {
                adChoicesListener.onAdChoicesIconLoad(adChoicesIcon, true, this.f128205b);
            }
        }

        @Override // com.p346my.target.C17878k7.b
        /* JADX INFO: renamed from: b */
        public void mo116939b(Context context) {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f128205b.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                this.f128204a.m116929a(context);
                AbstractC17864ja.m117087a("NativeBannerAdEngine: there is no NativeBannerAdChoicesOptionListener, default behaviour for closing the ad.");
            } else if (!adChoicesOptionListener.shouldCloseAutomatically()) {
                AbstractC17864ja.m117087a("NativeBannerAdEngine: Ad shouldn't close automatically.");
                adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f128205b);
            } else {
                this.f128204a.m116929a(context);
                adChoicesOptionListener.onCloseAutomatically(this.f128205b);
                AbstractC17864ja.m117087a("NativeBannerAdEngine: Ad should close automatically.");
            }
        }

        @Override // com.p346my.target.InterfaceC18026s7
        public void onBannerClick(View view, int i3) {
            this.f128204a.m116931a(view, i3);
        }
    }

    public C17827h7(NativeBannerAd nativeBannerAd, C17843i6 c17843i6, MenuFactory menuFactory, Context context) {
        this.f128197a = nativeBannerAd;
        this.f128198b = c17843i6;
        this.f128201e = NativeBanner.newBanner(c17843i6);
        this.f128200d = C17878k7.m117130a(c17843i6, new a(this, nativeBannerAd), menuFactory);
        this.f128202f = C18009r7.m117750a(c17843i6, 2, null, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17827h7 m116928a(NativeBannerAd nativeBannerAd, C17843i6 c17843i6, MenuFactory menuFactory, Context context) {
        return new C17827h7(nativeBannerAd, c17843i6, menuFactory, context);
    }

    /* JADX INFO: renamed from: a */
    public void m116929a(Context context) {
        this.f128200d.m117137b(context);
    }

    /* JADX INFO: renamed from: a */
    public void m116930a(View view) {
        C18009r7 c18009r7 = this.f128202f;
        if (c18009r7 != null) {
            c18009r7.m117764c();
        }
        NativeBannerAd.NativeBannerAdListener listener = this.f128197a.getListener();
        AbstractC17864ja.m117087a("NativeBannerAdEngine: Ad shown, banner Id = " + this.f128198b.getId());
        if (listener != null) {
            listener.onShow(this.f128197a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116931a(View view, int i3) {
        AbstractC17864ja.m117087a("NativeBannerAdEngine: Click received by native banner ad, cs=" + i3);
        if (view != null) {
            m116932a(this.f128198b, view, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116932a(AbstractC17715b abstractC17715b, View view, int i3) {
        Context context;
        if (abstractC17715b != null && (context = view.getContext()) != null) {
            this.f128199c.m118268a(abstractC17715b, i3, context);
        }
        NativeBannerAd.NativeBannerAdListener listener = this.f128197a.getListener();
        if (listener != null) {
            listener.onClick(this.f128197a);
        }
    }

    @Override // com.p346my.target.InterfaceC17839i2
    /* JADX INFO: renamed from: a */
    public void mo116933a(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        this.f128203g = nativeBannerAdMediaListener;
    }

    @Override // com.p346my.target.InterfaceC17839i2
    /* JADX INFO: renamed from: b */
    public String mo116934b() {
        return "myTarget";
    }

    @Override // com.p346my.target.InterfaceC17839i2
    /* JADX INFO: renamed from: c */
    public float mo116935c() {
        return 0.0f;
    }

    @Override // com.p346my.target.InterfaceC17839i2
    /* JADX INFO: renamed from: d */
    public NativeBanner mo116936d() {
        return this.f128201e;
    }

    @Override // com.p346my.target.InterfaceC17839i2
    public void handleAdChoicesClick(Context context) {
        this.f128200d.m117138c(context);
    }

    @Override // com.p346my.target.InterfaceC17839i2
    public void registerView(View view, List list, int i3) {
        unregisterView();
        C18009r7 c18009r7 = this.f128202f;
        if (c18009r7 != null) {
            c18009r7.m117759a(view, new C18009r7.b[0]);
        }
        this.f128200d.m117134a(view, list, i3);
    }

    @Override // com.p346my.target.InterfaceC17839i2
    public void unregisterView() {
        this.f128200d.m117136b();
        C18009r7 c18009r7 = this.f128202f;
        if (c18009r7 != null) {
            c18009r7.m117754a();
        }
    }
}
