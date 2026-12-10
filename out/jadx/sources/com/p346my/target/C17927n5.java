package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.json.C13467f5;
import com.p346my.target.common.MyTargetPrivacy;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.mediation.AdChoicesClickHandler;
import com.p346my.target.mediation.AdNetworkConfig;
import com.p346my.target.mediation.MediationAdapter;
import com.p346my.target.mediation.MediationNativeBannerAdAdapter;
import com.p346my.target.mediation.MediationNativeBannerAdConfig;
import com.p346my.target.mediation.MyTargetNativeBannerAdAdapter;
import com.p346my.target.nativeads.NativeBannerAd;
import com.p346my.target.nativeads.banners.NativeBanner;
import com.p346my.target.nativeads.views.IconAdView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.n5 */
/* JADX INFO: loaded from: classes.dex */
public class C17927n5 extends AbstractC17876k5 implements InterfaceC17839i2, NativeBannerAd.NativeBannerAdChoicesOptionListener {

    /* JADX INFO: renamed from: k */
    public final NativeBannerAd f128596k;

    /* JADX INFO: renamed from: l */
    public final MenuFactory f128597l;

    /* JADX INFO: renamed from: m */
    public NativeBanner f128598m;

    /* JADX INFO: renamed from: n */
    public WeakReference f128599n;

    /* JADX INFO: renamed from: o */
    public WeakReference f128600o;

    /* JADX INFO: renamed from: com.my.target.n5$a */
    /* JADX INFO: loaded from: classes14.dex */
    public class a implements MediationNativeBannerAdAdapter.MediationNativeBannerAdListener {

        /* JADX INFO: renamed from: a */
        public final C17859j5 f128601a;

        public a(C17859j5 c17859j5) {
            this.f128601a = c17859j5;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m117404a() {
            return ("myTarget".equals(this.f128601a.m117063b()) || "0".equals(this.f128601a.m117064c().get("lg"))) ? false : true;
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void closeIfAutomaticallyDisabled(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = C17927n5.this.f128596k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.closeIfAutomaticallyDisabled(C17927n5.this.f128596k);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onAdChoicesIconLoad(ImageData imageData, boolean z2, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            StringBuilder sb;
            String str;
            NativeBannerAd.NativeBannerAdChoicesListener adChoicesListener = C17927n5.this.f128596k.getAdChoicesListener();
            if (adChoicesListener == null) {
                return;
            }
            String strM117063b = this.f128601a.m117063b();
            if (z2) {
                sb = new StringBuilder();
                sb.append("MediationNativeBannerAdEngine: AdChoices icon from");
                sb.append(strM117063b);
                str = " ad network loaded successfully";
            } else {
                sb = new StringBuilder();
                sb.append("MediationNativeBannerAdEngine: AdChoices icon from");
                sb.append(strM117063b);
                str = " hasn't loaded";
            }
            sb.append(str);
            AbstractC17864ja.m117087a(sb.toString());
            adChoicesListener.onAdChoicesIconLoad(imageData, z2, C17927n5.this.f128596k);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onClick(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            C17927n5 c17927n5 = C17927n5.this;
            if (c17927n5.f128376d != mediationNativeBannerAdAdapter) {
                return;
            }
            Context contextM117127h = c17927n5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128601a.m117069h().m116690b("click"), contextM117127h);
            }
            NativeBannerAd.NativeBannerAdListener listener = C17927n5.this.f128596k.getListener();
            if (listener != null) {
                listener.onClick(C17927n5.this.f128596k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onCloseAutomatically(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = C17927n5.this.f128596k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.onCloseAutomatically(C17927n5.this.f128596k);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onLoad(NativeBanner nativeBanner, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (C17927n5.this.f128376d != mediationNativeBannerAdAdapter) {
                return;
            }
            String strM117063b = this.f128601a.m117063b();
            AbstractC17864ja.m117087a("MediationNativeBannerAdEngine: Data from " + strM117063b + " ad network loaded successfully");
            Context contextM117127h = C17927n5.this.m117127h();
            if (m117404a() && contextM117127h != null) {
                AbstractC17992q6.m117677b(strM117063b, nativeBanner, contextM117127h);
            }
            C17927n5.this.m117119a(this.f128601a, true);
            C17927n5 c17927n5 = C17927n5.this;
            c17927n5.f128598m = nativeBanner;
            NativeBannerAd.NativeBannerAdListener listener = c17927n5.f128596k.getListener();
            if (listener != null) {
                listener.onLoad(nativeBanner, C17927n5.this.f128596k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onNoAd(IAdLoadingError iAdLoadingError, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (C17927n5.this.f128376d != mediationNativeBannerAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationNativeBannerAdEngine: No data from " + this.f128601a.m117063b() + " ad network - " + iAdLoadingError);
            C17927n5.this.m117119a(this.f128601a, false);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onShow(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            C17927n5 c17927n5 = C17927n5.this;
            if (c17927n5.f128376d != mediationNativeBannerAdAdapter) {
                return;
            }
            Context contextM117127h = c17927n5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128601a.m117069h().m116690b(C13467f5.f100134u), contextM117127h);
            }
            NativeBannerAd.NativeBannerAdListener listener = C17927n5.this.f128596k.getListener();
            if (listener != null) {
                listener.onShow(C17927n5.this.f128596k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public boolean shouldCloseAutomatically() {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = C17927n5.this.f128596k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return true;
            }
            return adChoicesOptionListener.shouldCloseAutomatically();
        }
    }

    /* JADX INFO: renamed from: com.my.target.n5$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static class b extends AbstractC17876k5.a implements MediationNativeBannerAdConfig {

        /* JADX INFO: renamed from: h */
        public final int f128603h;

        /* JADX INFO: renamed from: i */
        public final int f128604i;

        /* JADX INFO: renamed from: j */
        public final MenuFactory f128605j;

        public b(String str, String str2, Map map, int i3, int i4, MyTargetPrivacy myTargetPrivacy, int i5, int i6, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            super(str, str2, map, i3, i4, myTargetPrivacy, adNetworkConfig);
            this.f128603h = i5;
            this.f128604i = i6;
            this.f128605j = menuFactory;
        }

        /* JADX INFO: renamed from: a */
        public static b m117405a(String str, String str2, Map map, int i3, int i4, MyTargetPrivacy myTargetPrivacy, int i5, int i6, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            return new b(str, str2, map, i3, i4, myTargetPrivacy, i5, i6, adNetworkConfig, menuFactory);
        }

        @Override // com.p346my.target.mediation.MediationNativeBannerAdConfig
        public int getAdChoicesPlacement() {
            return this.f128604i;
        }

        @Override // com.p346my.target.mediation.MediationNativeBannerAdConfig
        public int getCachePolicy() {
            return this.f128603h;
        }

        @Override // com.p346my.target.mediation.MediationNativeBannerAdConfig
        public MenuFactory getMenuFactory() {
            return this.f128605j;
        }
    }

    public C17927n5(NativeBannerAd nativeBannerAd, C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        super(c17842i5, c17853j, aVar);
        this.f128596k = nativeBannerAd;
        this.f128597l = menuFactory;
    }

    /* JADX INFO: renamed from: a */
    public static C17927n5 m117398a(NativeBannerAd nativeBannerAd, C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        return new C17927n5(nativeBannerAd, c17842i5, c17853j, aVar, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    public final void m117399a(ImageData imageData, C17995q9 c17995q9) {
        if (imageData != null) {
            C17954o2.m117510a(imageData, c17995q9);
        }
        c17995q9.setImageData(null);
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo117120a(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter, C17859j5 c17859j5, Context context) {
        b bVarM117405a = b.m117405a(c17859j5.m117066e(), c17859j5.m117065d(), c17859j5.m117064c(), this.f128373a.getCustomParams().getAge(), this.f128373a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.f128373a.getCachePolicy(), this.f128596k.getAdChoicesPlacement(), TextUtils.isEmpty(this.f128380h) ? null : this.f128373a.getAdNetworkConfig(this.f128380h), this.f128597l);
        if (mediationNativeBannerAdAdapter instanceof MyTargetNativeBannerAdAdapter) {
            AbstractC17985q abstractC17985qM117068g = c17859j5.m117068g();
            if (abstractC17985qM117068g instanceof C18074v6) {
                ((MyTargetNativeBannerAdAdapter) mediationNativeBannerAdAdapter).setSection((C18074v6) abstractC17985qM117068g);
            }
        }
        try {
            mediationNativeBannerAdAdapter.load(bVarM117405a, new a(c17859j5), context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationNativeBannerAdEngine error: " + th);
        }
    }

    @Override // com.p346my.target.InterfaceC17839i2
    /* JADX INFO: renamed from: a */
    public void mo116933a(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        AbstractC17864ja.m117087a("MediationNativeBannerAdEngine: NativeBannerAdMediaListener is not currently supported for mediation");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m117401a(IconAdView iconAdView, View view, ImageData imageData, List list) {
        int i3;
        int iIndexOf;
        if (imageData != null) {
            if (imageData.getWidth() <= 0 || imageData.getHeight() <= 0) {
                i3 = 1;
            } else {
                iconAdView.setPlaceHolderDimension(imageData.getWidth(), imageData.getHeight());
            }
            if (view != null) {
                m117402b(imageData, (C17995q9) iconAdView.getImageView());
                return;
            }
            AbstractC17864ja.m117087a("MediationNativeBannerAdEngine: Got IconView from adapter");
            iconAdView.addView(view);
            iIndexOf = list.indexOf(iconAdView);
            if (iIndexOf >= 0) {
                list.remove(iIndexOf);
                list.add(view);
            }
        }
        i3 = 0;
        iconAdView.setPlaceHolderDimension(i3, i3);
        if (view != null) {
            m117402b(imageData, (C17995q9) iconAdView.getImageView());
            return;
        }
        AbstractC17864ja.m117087a("MediationNativeBannerAdEngine: Got IconView from adapter");
        iconAdView.addView(view);
        iIndexOf = list.indexOf(iconAdView);
        if (iIndexOf >= 0) {
            list.remove(iIndexOf);
            list.add(view);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a */
    public boolean mo117121a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationNativeBannerAdAdapter;
    }

    /* JADX INFO: renamed from: b */
    public final void m117402b(ImageData imageData, C17995q9 c17995q9) {
        c17995q9.setImageData(imageData);
        if (imageData == null || imageData.getBitmap() != null) {
            return;
        }
        C17954o2.m117514b(imageData, c17995q9);
    }

    @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
    public void closeIfAutomaticallyDisabled(NativeBannerAd nativeBannerAd) {
        NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f128596k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f128596k);
    }

    @Override // com.p346my.target.InterfaceC17839i2
    /* JADX INFO: renamed from: d */
    public NativeBanner mo116936d() {
        return this.f128598m;
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: f */
    public void mo117125f() {
        NativeBannerAd.NativeBannerAdListener listener = this.f128596k.getListener();
        if (listener != null) {
            listener.onNoAd(C17904m.f128510u, this.f128596k);
        }
    }

    @Override // com.p346my.target.InterfaceC17839i2
    public void handleAdChoicesClick(Context context) {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter instanceof AdChoicesClickHandler) {
            ((AdChoicesClickHandler) mediationAdapter).handleAdChoicesClick(context);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public MediationNativeBannerAdAdapter mo117126g() {
        return new MyTargetNativeBannerAdAdapter();
    }

    @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
    public void onCloseAutomatically(NativeBannerAd nativeBannerAd) {
        NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f128596k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.onCloseAutomatically(this.f128596k);
    }

    @Override // com.p346my.target.InterfaceC17839i2
    public void registerView(View view, List list, int i3) {
        String str;
        View iconView;
        if (this.f128376d == null) {
            str = "MediationNativeBannerAdEngine error: Can't register view, adapter is not set";
        } else {
            if (this.f128598m != null) {
                unregisterView();
                List<View> arrayList = list != null ? new ArrayList<>(list) : Collections.EMPTY_LIST;
                if (!(this.f128376d instanceof MyTargetNativeBannerAdAdapter) && (view instanceof ViewGroup)) {
                    IconAdView iconAdViewM117338d = C17912m7.m117325c((ViewGroup) view).m117338d();
                    if (iconAdViewM117338d != null) {
                        this.f128599n = new WeakReference(iconAdViewM117338d);
                        try {
                            iconView = ((MediationNativeBannerAdAdapter) this.f128376d).getIconView(view.getContext());
                        } catch (Throwable th) {
                            AbstractC17864ja.m117088b("MediationNativeBannerAdEngine: Error - " + th);
                            iconView = null;
                        }
                        if (iconView != null) {
                            this.f128600o = new WeakReference(iconView);
                        }
                        m117401a(iconAdViewM117338d, iconView, this.f128598m.getIcon(), arrayList);
                    } else {
                        str = "MediationNativeBannerAdEngine: IconView component not found in ad view  " + view + ". It's required";
                    }
                }
                try {
                    ((MediationNativeBannerAdAdapter) this.f128376d).registerView(view, arrayList, i3);
                    return;
                } catch (Throwable th2) {
                    AbstractC17864ja.m117088b("MediationNativeBannerAdEngine: Error - " + th2);
                    return;
                }
            }
            str = "MediationNativeBannerAdEngine error: Can't register view, banner is null or not loaded yet";
        }
        AbstractC17864ja.m117088b(str);
    }

    @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
    public boolean shouldCloseAutomatically() {
        NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f128596k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return true;
        }
        return adChoicesOptionListener.shouldCloseAutomatically();
    }

    @Override // com.p346my.target.InterfaceC17839i2
    public void unregisterView() {
        if (this.f128376d == null) {
            AbstractC17864ja.m117088b("MediationNativeBannerAdEngine error: can't unregister view, adapter is not set");
            return;
        }
        WeakReference weakReference = this.f128600o;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            this.f128600o.clear();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        WeakReference weakReference2 = this.f128599n;
        IconAdView iconAdView = weakReference2 != null ? (IconAdView) weakReference2.get() : null;
        if (iconAdView != null) {
            this.f128599n.clear();
            NativeBanner nativeBanner = this.f128598m;
            m117399a(nativeBanner != null ? nativeBanner.getIcon() : null, (C17995q9) iconAdView.getImageView());
        }
        this.f128600o = null;
        this.f128599n = null;
        try {
            ((MediationNativeBannerAdAdapter) this.f128376d).unregisterView();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationNativeBannerAdEngine error: " + th);
        }
    }
}
