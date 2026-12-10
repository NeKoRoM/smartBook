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
import com.p346my.target.mediation.MediationNativeAdAdapter;
import com.p346my.target.mediation.MediationNativeAdConfig;
import com.p346my.target.mediation.MyTargetNativeAdAdapter;
import com.p346my.target.nativeads.NativeAd;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import com.p346my.target.nativeads.views.IconAdView;
import com.p346my.target.nativeads.views.MediaAdView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.m5 */
/* JADX INFO: loaded from: classes11.dex */
public class C17910m5 extends AbstractC17876k5 implements InterfaceC17822h2, NativeAd.NativeAdChoicesOptionListener {

    /* JADX INFO: renamed from: k */
    public final NativeAd f128527k;

    /* JADX INFO: renamed from: l */
    public final MenuFactory f128528l;

    /* JADX INFO: renamed from: m */
    public NativePromoBanner f128529m;

    /* JADX INFO: renamed from: n */
    public WeakReference f128530n;

    /* JADX INFO: renamed from: o */
    public WeakReference f128531o;

    /* JADX INFO: renamed from: p */
    public WeakReference f128532p;

    /* JADX INFO: renamed from: com.my.target.m5$a */
    /* JADX INFO: loaded from: classes9.dex */
    public class a implements MediationNativeAdAdapter.MediationNativeAdListener {

        /* JADX INFO: renamed from: a */
        public final C17859j5 f128533a;

        public a(C17859j5 c17859j5) {
            this.f128533a = c17859j5;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m117319a() {
            return ("myTarget".equals(this.f128533a.m117063b()) || "0".equals(this.f128533a.m117064c().get("lg"))) ? false : true;
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void closeIfAutomaticallyDisabled(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = C17910m5.this.f128527k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.closeIfAutomaticallyDisabled(C17910m5.this.f128527k);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onAdChoicesIconLoad(ImageData imageData, boolean z2, MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdChoicesListener adChoicesListener;
            StringBuilder sb;
            String str;
            C17910m5 c17910m5 = C17910m5.this;
            if (c17910m5.f128376d == mediationNativeAdAdapter && (adChoicesListener = c17910m5.f128527k.getAdChoicesListener()) != null) {
                String strM117063b = this.f128533a.m117063b();
                if (z2) {
                    sb = new StringBuilder();
                    sb.append("MediationNativeAdEngine: AdChoices icon from");
                    sb.append(strM117063b);
                    str = " ad network loaded successfully";
                } else {
                    sb = new StringBuilder();
                    sb.append("MediationNativeAdEngine: AdChoices icon from");
                    sb.append(strM117063b);
                    str = " hasn't loaded";
                }
                sb.append(str);
                AbstractC17864ja.m117087a(sb.toString());
                adChoicesListener.onAdChoicesIconLoad(imageData, z2, C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onClick(MediationNativeAdAdapter mediationNativeAdAdapter) {
            C17910m5 c17910m5 = C17910m5.this;
            if (c17910m5.f128376d != mediationNativeAdAdapter) {
                return;
            }
            Context contextM117127h = c17910m5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128533a.m117069h().m116690b("click"), contextM117127h);
            }
            NativeAd.NativeAdListener listener = C17910m5.this.f128527k.getListener();
            if (listener != null) {
                listener.onClick(C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onCloseAutomatically(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = C17910m5.this.f128527k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.onCloseAutomatically(C17910m5.this.f128527k);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onLoad(NativePromoBanner nativePromoBanner, MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (C17910m5.this.f128376d != mediationNativeAdAdapter) {
                return;
            }
            String strM117063b = this.f128533a.m117063b();
            AbstractC17864ja.m117087a("MediationNativeAdEngine: Data from " + strM117063b + " ad network loaded successfully");
            Context contextM117127h = C17910m5.this.m117127h();
            if (m117319a() && contextM117127h != null) {
                AbstractC17992q6.m117678b(strM117063b, nativePromoBanner, contextM117127h);
            }
            C17910m5.this.m117119a(this.f128533a, true);
            C17910m5 c17910m5 = C17910m5.this;
            c17910m5.f128529m = nativePromoBanner;
            NativeAd.NativeAdListener listener = c17910m5.f128527k.getListener();
            if (listener != null) {
                listener.onLoad(nativePromoBanner, C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onNoAd(IAdLoadingError iAdLoadingError, MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (C17910m5.this.f128376d != mediationNativeAdAdapter) {
                return;
            }
            AbstractC17864ja.m117087a("MediationNativeAdEngine: No data from " + this.f128533a.m117063b() + " ad network - " + iAdLoadingError);
            C17910m5.this.m117119a(this.f128533a, false);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onShow(MediationNativeAdAdapter mediationNativeAdAdapter) {
            C17910m5 c17910m5 = C17910m5.this;
            if (c17910m5.f128376d != mediationNativeAdAdapter) {
                return;
            }
            Context contextM117127h = c17910m5.m117127h();
            if (contextM117127h != null) {
                C17779ea.m116730a(this.f128533a.m117069h().m116690b(C13467f5.f100134u), contextM117127h);
            }
            NativeAd.NativeAdListener listener = C17910m5.this.f128527k.getListener();
            if (listener != null) {
                listener.onShow(C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoComplete(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            C17910m5 c17910m5 = C17910m5.this;
            if (c17910m5.f128376d == mediationNativeAdAdapter && (listener = c17910m5.f128527k.getListener()) != null) {
                listener.onVideoComplete(C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoPause(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            C17910m5 c17910m5 = C17910m5.this;
            if (c17910m5.f128376d == mediationNativeAdAdapter && (listener = c17910m5.f128527k.getListener()) != null) {
                listener.onVideoPause(C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoPlay(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            C17910m5 c17910m5 = C17910m5.this;
            if (c17910m5.f128376d == mediationNativeAdAdapter && (listener = c17910m5.f128527k.getListener()) != null) {
                listener.onVideoPlay(C17910m5.this.f128527k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public boolean shouldCloseAutomatically() {
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = C17910m5.this.f128527k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return true;
            }
            return adChoicesOptionListener.shouldCloseAutomatically();
        }
    }

    /* JADX INFO: renamed from: com.my.target.m5$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static class b extends AbstractC17876k5.a implements MediationNativeAdConfig {

        /* JADX INFO: renamed from: h */
        public final int f128535h;

        /* JADX INFO: renamed from: i */
        public final int f128536i;

        /* JADX INFO: renamed from: j */
        public final MenuFactory f128537j;

        public b(String str, String str2, Map map, int i3, int i4, MyTargetPrivacy myTargetPrivacy, int i5, int i6, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            super(str, str2, map, i3, i4, myTargetPrivacy, adNetworkConfig);
            this.f128535h = i5;
            this.f128536i = i6;
            this.f128537j = menuFactory;
        }

        /* JADX INFO: renamed from: a */
        public static b m117320a(String str, String str2, Map map, int i3, int i4, MyTargetPrivacy myTargetPrivacy, int i5, int i6, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            return new b(str, str2, map, i3, i4, myTargetPrivacy, i5, i6, adNetworkConfig, menuFactory);
        }

        @Override // com.p346my.target.mediation.MediationNativeAdConfig
        public int getAdChoicesPlacement() {
            return this.f128536i;
        }

        @Override // com.p346my.target.mediation.MediationNativeAdConfig
        public int getCachePolicy() {
            return this.f128535h;
        }

        @Override // com.p346my.target.mediation.MediationNativeAdConfig
        public MenuFactory getMenuFactory() {
            return this.f128537j;
        }

        @Override // com.p346my.target.mediation.MediationNativeAdConfig
        public boolean isAutoLoadImages() {
            int i3 = this.f128535h;
            return i3 == 0 || i3 == 1;
        }

        @Override // com.p346my.target.mediation.MediationNativeAdConfig
        public boolean isAutoLoadVideo() {
            int i3 = this.f128535h;
            return i3 == 0 || i3 == 2;
        }
    }

    public C17910m5(NativeAd nativeAd, C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        super(c17842i5, c17853j, aVar);
        this.f128527k = nativeAd;
        this.f128528l = menuFactory;
    }

    /* JADX INFO: renamed from: a */
    public static final C17910m5 m117313a(NativeAd nativeAd, C17842i5 c17842i5, C17853j c17853j, C18024s5.a aVar, MenuFactory menuFactory) {
        return new C17910m5(nativeAd, c17842i5, c17853j, aVar, menuFactory);
    }

    /* JADX INFO: renamed from: a */
    private void m117314a(ImageData imageData, C17995q9 c17995q9) {
        if (imageData != null) {
            C17954o2.m117510a(imageData, c17995q9);
        }
        c17995q9.setImageData(null);
    }

    /* JADX INFO: renamed from: b */
    private void m117315b(ImageData imageData, C17995q9 c17995q9) {
        c17995q9.setImageData(imageData);
        if (imageData == null || imageData.getBitmap() != null) {
            return;
        }
        C17954o2.m117514b(imageData, c17995q9);
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: a */
    public void mo116905a(View view, List list, int i3, MediaAdView mediaAdView) {
        ArrayList arrayList;
        String str;
        if (this.f128376d == null) {
            str = "MediationNativeAdEngine error: can't register view, adapter is not set";
        } else {
            if (this.f128529m != null) {
                unregisterView();
                View mediaView = null;
                if (list != null) {
                    arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        View view2 = (View) it.next();
                        if (view2 != null) {
                            arrayList.add(view2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (!(this.f128376d instanceof MyTargetNativeAdAdapter) && (view instanceof ViewGroup)) {
                    C17912m7 c17912m7M117321a = C17912m7.m117321a((ViewGroup) view, mediaAdView);
                    MediaAdView mediaAdViewM117339e = c17912m7M117321a.m117339e();
                    if (mediaAdViewM117339e != null) {
                        this.f128530n = new WeakReference(mediaAdViewM117339e);
                        try {
                            mediaView = ((MediationNativeAdAdapter) this.f128376d).getMediaView(view.getContext());
                        } catch (Throwable th) {
                            AbstractC17864ja.m117088b("MediationNativeAdEngine error: " + th);
                        }
                        View view3 = mediaView;
                        if (view3 != null) {
                            this.f128531o = new WeakReference(view3);
                        }
                        m117317a(mediaAdViewM117339e, view3, this.f128529m.getImage(), this.f128529m.hasVideo(), arrayList);
                    }
                    IconAdView iconAdViewM117338d = c17912m7M117321a.m117338d();
                    ImageData icon = this.f128529m.getIcon();
                    if (iconAdViewM117338d != null && icon != null) {
                        this.f128532p = new WeakReference(iconAdViewM117338d);
                        m117315b(icon, (C17995q9) iconAdViewM117338d.getImageView());
                    }
                }
                try {
                    ((MediationNativeAdAdapter) this.f128376d).registerView(view, arrayList, i3);
                    return;
                } catch (Throwable th2) {
                    AbstractC17864ja.m117088b("MediationNativeAdEngine error: " + th2);
                    return;
                }
            }
            str = "MediationNativeAdEngine error: can't register view, banner is null or not loaded yet";
        }
        AbstractC17864ja.m117088b(str);
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo117120a(MediationNativeAdAdapter mediationNativeAdAdapter, C17859j5 c17859j5, Context context) {
        b bVarM117320a = b.m117320a(c17859j5.m117066e(), c17859j5.m117065d(), c17859j5.m117064c(), this.f128373a.getCustomParams().getAge(), this.f128373a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.f128373a.getCachePolicy(), this.f128527k.getAdChoicesPlacement(), TextUtils.isEmpty(this.f128380h) ? null : this.f128373a.getAdNetworkConfig(this.f128380h), this.f128528l);
        if (mediationNativeAdAdapter instanceof MyTargetNativeAdAdapter) {
            AbstractC17985q abstractC17985qM117068g = c17859j5.m117068g();
            if (abstractC17985qM117068g instanceof C18074v6) {
                ((MyTargetNativeAdAdapter) mediationNativeAdAdapter).setSection((C18074v6) abstractC17985qM117068g);
            }
        }
        try {
            mediationNativeAdAdapter.load(bVarM117320a, new a(c17859j5), context);
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationNativeAdEngine error: " + th);
        }
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: a */
    public void mo116906a(NativeAd.NativeAdMediaListener nativeAdMediaListener) {
        AbstractC17864ja.m117087a("MediationNativeAdEngine: NativeAdMediaListener is not currently supported for mediation");
    }

    /* JADX INFO: renamed from: a */
    public final void m117317a(MediaAdView mediaAdView, View view, ImageData imageData, boolean z2, List list) {
        int width;
        int height;
        int iIndexOf;
        if (imageData != null || z2) {
            if (imageData == null || imageData.getWidth() <= 0 || imageData.getHeight() <= 0) {
                width = 16;
                height = 10;
            } else {
                width = imageData.getWidth();
                height = imageData.getHeight();
            }
            mediaAdView.setPlaceHolderDimension(width, height);
        } else {
            mediaAdView.setPlaceHolderDimension(0, 0);
        }
        if (view == null) {
            m117315b(imageData, (C17995q9) mediaAdView.getImageView());
            return;
        }
        AbstractC17864ja.m117087a("MediationNativeAdEngine: Got MediaView from adapter");
        mediaAdView.addView(view);
        if (list == null || (iIndexOf = list.indexOf(mediaAdView)) < 0) {
            return;
        }
        list.remove(iIndexOf);
        list.add(view);
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: a */
    public boolean mo117121a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationNativeAdAdapter;
    }

    @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
    public void closeIfAutomaticallyDisabled(NativeAd nativeAd) {
        NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f128527k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f128527k);
    }

    @Override // com.p346my.target.InterfaceC17822h2
    /* JADX INFO: renamed from: e */
    public NativePromoBanner mo116909e() {
        return this.f128529m;
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: f */
    public void mo117125f() {
        NativeAd.NativeAdListener listener = this.f128527k.getListener();
        if (listener != null) {
            listener.onNoAd(C17904m.f128510u, this.f128527k);
        }
    }

    @Override // com.p346my.target.InterfaceC17822h2
    public void handleAdChoicesClick(Context context) {
        MediationAdapter mediationAdapter = this.f128376d;
        if (mediationAdapter instanceof AdChoicesClickHandler) {
            ((AdChoicesClickHandler) mediationAdapter).handleAdChoicesClick(context);
        }
    }

    @Override // com.p346my.target.AbstractC17876k5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public MediationNativeAdAdapter mo117126g() {
        return new MyTargetNativeAdAdapter();
    }

    @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
    public void onCloseAutomatically(NativeAd nativeAd) {
        NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f128527k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.onCloseAutomatically(this.f128527k);
    }

    @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
    public boolean shouldCloseAutomatically() {
        NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f128527k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return true;
        }
        return adChoicesOptionListener.shouldCloseAutomatically();
    }

    @Override // com.p346my.target.InterfaceC17822h2
    public void unregisterView() {
        if (this.f128376d == null) {
            AbstractC17864ja.m117088b("MediationNativeAdEngine error: can't unregister view, adapter is not set");
            return;
        }
        WeakReference weakReference = this.f128531o;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            this.f128531o.clear();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        WeakReference weakReference2 = this.f128530n;
        MediaAdView mediaAdView = weakReference2 != null ? (MediaAdView) weakReference2.get() : null;
        if (mediaAdView != null) {
            this.f128530n.clear();
            NativePromoBanner nativePromoBanner = this.f128529m;
            m117314a(nativePromoBanner != null ? nativePromoBanner.getImage() : null, (C17995q9) mediaAdView.getImageView());
            mediaAdView.setPlaceHolderDimension(0, 0);
        }
        WeakReference weakReference3 = this.f128532p;
        IconAdView iconAdView = weakReference3 != null ? (IconAdView) weakReference3.get() : null;
        if (iconAdView != null) {
            this.f128532p.clear();
            NativePromoBanner nativePromoBanner2 = this.f128529m;
            m117314a(nativePromoBanner2 != null ? nativePromoBanner2.getIcon() : null, (C17995q9) iconAdView.getImageView());
        }
        this.f128531o = null;
        this.f128530n = null;
        try {
            ((MediationNativeAdAdapter) this.f128376d).unregisterView();
        } catch (Throwable th) {
            AbstractC17864ja.m117088b("MediationNativeAdEngine error: " + th);
        }
    }
}
