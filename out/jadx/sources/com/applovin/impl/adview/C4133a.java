package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.browser.customtabs.CustomTabsSession;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.AbstractC4309e0;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4583lg;
import com.applovin.impl.AbstractC5142tr;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.C4207ba;
import com.applovin.impl.C4282da;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4758ng;
import com.applovin.impl.C4828pc;
import com.applovin.impl.C4834pi;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.InterfaceC4383g0;
import com.applovin.impl.InterfaceC4827pb;
import com.applovin.impl.InterfaceC4939s6;
import com.applovin.impl.InterfaceC5163ub;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C5012h;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.applovin.impl.adview.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4133a implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: H */
    private static final AtomicReference f52926H = new AtomicReference();

    /* JADX INFO: renamed from: C */
    private volatile AppLovinAdLoadListener f52929C;

    /* JADX INFO: renamed from: D */
    private volatile AppLovinAdDisplayListener f52930D;

    /* JADX INFO: renamed from: E */
    private volatile AppLovinAdViewEventListener f52931E;

    /* JADX INFO: renamed from: F */
    private volatile AppLovinAdClickListener f52932F;

    /* JADX INFO: renamed from: a */
    private Context f52934a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f52935b;

    /* JADX INFO: renamed from: c */
    private C5018j f52936c;

    /* JADX INFO: renamed from: d */
    private AppLovinAdServiceImpl f52937d;

    /* JADX INFO: renamed from: f */
    private C5030n f52938f;

    /* JADX INFO: renamed from: g */
    private AppLovinCommunicator f52939g;

    /* JADX INFO: renamed from: h */
    private b f52940h;

    /* JADX INFO: renamed from: j */
    private AppLovinAdSize f52942j;

    /* JADX INFO: renamed from: k */
    private String f52943k;

    /* JADX INFO: renamed from: l */
    private CustomTabsSession f52944l;

    /* JADX INFO: renamed from: m */
    private C4141c f52945m;

    /* JADX INFO: renamed from: n */
    private e f52946n;

    /* JADX INFO: renamed from: o */
    private C4139b f52947o;

    /* JADX INFO: renamed from: p */
    private WebView f52948p;

    /* JADX INFO: renamed from: q */
    private C4157k f52949q;

    /* JADX INFO: renamed from: r */
    private Runnable f52950r;

    /* JADX INFO: renamed from: s */
    private Runnable f52951s;

    /* JADX INFO: renamed from: i */
    private final Map f52941i = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: t */
    private volatile AbstractC4963b f52952t = null;

    /* JADX INFO: renamed from: u */
    private volatile AppLovinAd f52953u = null;

    /* JADX INFO: renamed from: v */
    private DialogC4147f f52954v = null;

    /* JADX INFO: renamed from: w */
    private DialogC4147f f52955w = null;

    /* JADX INFO: renamed from: x */
    private final AtomicReference f52956x = new AtomicReference();

    /* JADX INFO: renamed from: y */
    private final AtomicBoolean f52957y = new AtomicBoolean();

    /* JADX INFO: renamed from: z */
    private volatile boolean f52958z = false;

    /* JADX INFO: renamed from: A */
    private volatile boolean f52927A = false;

    /* JADX INFO: renamed from: B */
    private volatile boolean f52928B = false;

    /* JADX INFO: renamed from: G */
    private volatile InterfaceC4383g0 f52933G = null;

    /* JADX INFO: renamed from: com.applovin.impl.adview.a$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo45954a(C4133a c4133a);
    }

    /* JADX INFO: renamed from: com.applovin.impl.adview.a$c */
    /* JADX INFO: loaded from: classes4.dex */
    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4133a.this.f52947o != null) {
                C4133a.this.f52947o.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.adview.a$d */
    private class d implements Runnable {

        /* JADX INFO: renamed from: com.applovin.impl.adview.a$d$a */
        /* JADX INFO: loaded from: classes11.dex */
        class a implements C4157k.a {
            a() {
            }

            @Override // com.applovin.impl.adview.C4157k.a
            /* JADX INFO: renamed from: a */
            public void mo45955a() {
                C4133a.this.f52947o.addView(C4133a.this.f52949q, new ViewGroup.LayoutParams(-1, -1));
            }

            @Override // com.applovin.impl.adview.C4157k.a
            public void onFailure() {
                C5030n unused = C4133a.this.f52938f;
                if (C5030n.m52216a()) {
                    C4133a.this.f52938f.m52230b("AppLovinAdView", "Watermark failed to render.");
                }
            }
        }

        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4133a.this.f52952t != null) {
                if (C4133a.this.f52947o == null) {
                    C5030n.m52223h("AppLovinAdView", "Unable to render advertisement for ad #" + C4133a.this.f52952t.getAdIdNumber() + ". Please make sure you are not calling AppLovinAdView.destroy() prematurely.");
                    AbstractC4358fc.m47835a(C4133a.this.f52931E, C4133a.this.f52952t, (AppLovinAdView) null, AppLovinAdViewDisplayErrorCode.WEBVIEW_NOT_FOUND);
                    return;
                }
                C4133a.this.m45913w();
                C5030n unused = C4133a.this.f52938f;
                if (C5030n.m52216a()) {
                    C4133a.this.f52938f.m52227a("AppLovinAdView", "Rendering advertisement ad for #" + C4133a.this.f52952t.getAdIdNumber() + "...");
                }
                C4133a.m45880b(C4133a.this.f52947o, C4133a.this.f52952t.getSize());
                if (C4133a.this.f52949q != null) {
                    AbstractC5363zq.m54545c(C4133a.this.f52949q);
                    C4133a.this.f52949q = null;
                }
                C4282da c4282da = new C4282da(C4133a.this.f52941i, C4133a.this.f52936c);
                if (c4282da.m47259c()) {
                    C4133a.this.f52949q = new C4157k(c4282da, C4133a.this.f52934a);
                    C4133a.this.f52949q.m46019a(new a());
                }
                C4133a.this.f52947o.setAdHtmlLoaded(false);
                C4133a.this.f52947o.m45977a(C4133a.this.f52952t);
                if (C4133a.this.f52952t.getSize() == AppLovinAdSize.INTERSTITIAL || C4133a.this.f52927A) {
                    return;
                }
                C4133a.this.f52952t.setHasShown(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.adview.a$e */
    /* JADX INFO: loaded from: classes9.dex */
    static class e implements AppLovinAdLoadListener {

        /* JADX INFO: renamed from: a */
        private final C4133a f52962a;

        e(C4133a c4133a, C5018j c5018j) {
            if (c4133a == null) {
                throw new IllegalArgumentException("No view specified");
            }
            if (c5018j == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f52962a = c4133a;
        }

        /* JADX INFO: renamed from: a */
        private C4133a m45956a() {
            return this.f52962a;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i3) {
            C4133a c4133aM45956a = m45956a();
            if (c4133aM45956a != null) {
                c4133aM45956a.m45878b(i3);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private void m45864G() {
        C4139b c4139b;
        if (this.f52938f != null && C5030n.m52216a() && C5030n.m52216a()) {
            this.f52938f.m52227a("AppLovinAdView", "Destroying...");
        }
        if (!((Boolean) this.f52936c.m52027a(C5097sj.f59064u1)).booleanValue() || (c4139b = this.f52947o) == null) {
            AbstractC5142tr.m52733d(this.f52947o);
        } else {
            AbstractC5142tr.m52726a(c4139b);
            m45889f().mo52904a(this.f52947o, new InterfaceC5163ub.b() { // from class: com.applovin.impl.adview.r
                @Override // com.applovin.impl.InterfaceC5163ub.b
                /* JADX INFO: renamed from: a */
                public final void mo46041a(Object obj) {
                    AbstractC5142tr.m52733d((C4139b) obj);
                }
            });
        }
        this.f52947o = null;
        AbstractC5142tr.m52733d(this.f52948p);
        this.f52948p = null;
        this.f52944l = null;
        this.f52929C = null;
        this.f52930D = null;
        this.f52932F = null;
        this.f52931E = null;
        this.f52927A = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45867a(int i3) {
        try {
            if (this.f52929C != null) {
                this.f52929C.failedToReceiveAd(i3);
            }
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinAdView", "Exception while running app load callback", th);
            C5018j c5018j = this.f52936c;
            if (c5018j != null) {
                c5018j.m51997D().m49517a("AppLovinAdView", "notifyAdLoadFailed", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45868a(DialogInterface dialogInterface) {
        m45922a();
    }

    /* JADX INFO: renamed from: a */
    private void m45871a(AppLovinAdView appLovinAdView, C5018j c5018j, AppLovinAdSize appLovinAdSize, String str, Context context) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (appLovinAdSize == null) {
            throw new IllegalArgumentException("No ad size specified");
        }
        this.f52936c = c5018j;
        this.f52937d = c5018j.m52067j();
        this.f52938f = c5018j.m52003I();
        this.f52939g = AppLovinCommunicator.getInstance(context);
        this.f52942j = appLovinAdSize;
        this.f52943k = str;
        if (!(context instanceof AppLovinFullscreenActivity)) {
            context = context.getApplicationContext();
        }
        this.f52934a = context;
        this.f52935b = appLovinAdView;
        this.f52945m = new C4141c(this, c5018j);
        this.f52951s = new c();
        this.f52950r = new d();
        this.f52946n = new e(this, c5018j);
        m45935a(appLovinAdSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45874a(AppLovinAd appLovinAd) {
        if (this.f52957y.compareAndSet(true, false)) {
            m45935a(this.f52942j);
        }
        try {
            if (this.f52929C != null) {
                this.f52929C.adReceived(appLovinAd);
            }
        } catch (Throwable th) {
            C5030n.m52223h("AppLovinAdView", "Exception while running ad load callback: " + th.getMessage());
            C5018j c5018j = this.f52936c;
            if (c5018j != null) {
                c5018j.m51997D().m49517a("AppLovinAdView", "notifyAdLoaded", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45875a(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m45876a(String str, String str2) {
        String str3;
        if (StringUtils.isValidString(str)) {
            str3 = "gtag('event', '" + str2 + "', " + str + ");";
        } else {
            str3 = "gtag('event', '" + str2 + "')";
        }
        AbstractC5142tr.m52727a(this.f52948p, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m45878b(final int i3) {
        if (!this.f52927A) {
            m45875a(this.f52951s);
        }
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f53049b.m45867a(i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m45879b(MotionEvent motionEvent) {
        if (this.f52954v == null && (this.f52952t instanceof C4961a) && this.f52947o != null) {
            C4961a c4961a = (C4961a) this.f52952t;
            Context context = this.f52934a;
            Activity activityM54533a = context instanceof Activity ? (Activity) context : AbstractC5363zq.m54533a(this.f52947o, this.f52936c);
            if (activityM54533a == null || activityM54533a.isFinishing()) {
                C5030n.m52223h("AppLovinAdView", "Unable to expand ad. No Activity found.");
                Uri uriMo46261j = c4961a.mo46261j();
                if (uriMo46261j != null) {
                    this.f52937d.trackAndLaunchClick(c4961a, m45947k(), this, uriMo46261j, motionEvent, this.f52928B, null);
                }
                this.f52947o.m45978a("javascript:al_onFailedExpand();");
                return;
            }
            ViewGroup viewGroup = this.f52935b;
            if (viewGroup != null) {
                viewGroup.removeView(this.f52947o);
            }
            DialogC4147f dialogC4147f = new DialogC4147f(c4961a, this.f52947o, activityM54533a, this.f52936c);
            this.f52954v = dialogC4147f;
            dialogC4147f.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.adview.b0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f52993b.m45868a(dialogInterface);
                }
            });
            this.f52954v.show();
            AbstractC4358fc.m47902c(this.f52931E, this.f52952t, (AppLovinAdView) this.f52935b);
            if (this.f52952t.isOpenMeasurementEnabled()) {
                this.f52952t.getAdEventTracker().m49559a((View) this.f52954v.m46014c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m45880b(View view, AppLovinAdSize appLovinAdSize) {
        int iApplyDimension;
        if (view == null) {
            return;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        String label = appLovinAdSize.getLabel();
        AppLovinAdSize appLovinAdSize2 = AppLovinAdSize.INTERSTITIAL;
        int iApplyDimension2 = -1;
        if (label.equals(appLovinAdSize2.getLabel())) {
            iApplyDimension = -1;
        } else {
            iApplyDimension = appLovinAdSize.getWidth() == -1 ? displayMetrics.widthPixels : (int) TypedValue.applyDimension(1, appLovinAdSize.getWidth(), displayMetrics);
        }
        if (!appLovinAdSize.getLabel().equals(appLovinAdSize2.getLabel())) {
            iApplyDimension2 = appLovinAdSize.getHeight() == -1 ? displayMetrics.heightPixels : (int) TypedValue.applyDimension(1, appLovinAdSize.getHeight(), displayMetrics);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = iApplyDimension;
        layoutParams.height = iApplyDimension2;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(13);
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m45881b(WebView webView) {
        this.f52952t.getAdEventTracker().m49564c(webView);
        C4157k c4157k = this.f52949q;
        if (c4157k == null || !c4157k.m46020a()) {
            this.f52952t.getAdEventTracker().m49559a((View) webView);
        } else {
            AbstractC4583lg adEventTracker = this.f52952t.getAdEventTracker();
            C4157k c4157k2 = this.f52949q;
            adEventTracker.m49561b(webView, Collections.singletonList(new C4758ng(c4157k2, FriendlyObstructionPurpose.NOT_VISIBLE, c4157k2.getIdentifier())));
        }
        this.f52952t.getAdEventTracker().mo49568h();
        this.f52952t.getAdEventTracker().m49567g();
    }

    /* JADX INFO: renamed from: c */
    private void m45882c() {
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f53047b.m45906s();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private void m45885d() {
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f53041b.m45908t();
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC5163ub m45889f() {
        AtomicReference atomicReference = f52926H;
        Object dVar = atomicReference.get();
        if (dVar == null) {
            synchronized (atomicReference) {
                try {
                    dVar = atomicReference.get();
                    if (dVar == null) {
                        dVar = new InterfaceC5163ub.d();
                        atomicReference.set(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (dVar == atomicReference) {
            dVar = null;
        }
        return (InterfaceC5163ub) dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ C4139b m45898o() {
        return new C4139b(this.f52936c, this.f52934a.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void m45900p() {
        this.f52947o.loadDataWithBaseURL(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "<html></html>", "text/html", null, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void m45902q() {
        C4139b c4139b;
        m45885d();
        if (this.f52935b == null || (c4139b = this.f52947o) == null || c4139b.getParent() != null) {
            return;
        }
        this.f52935b.addView(this.f52947o);
        m45880b(this.f52947o, this.f52952t.getSize());
        if (this.f52952t.isOpenMeasurementEnabled()) {
            this.f52952t.getAdEventTracker().m49559a((View) this.f52947o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void m45904r() {
        if (this.f52947o != null && this.f52954v != null) {
            m45922a();
        }
        m45864G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m45906s() {
        if (this.f52954v != null) {
            if (C5030n.m52216a()) {
                this.f52938f.m52227a("AppLovinAdView", "Detaching expanded ad: " + this.f52954v.m46013b());
            }
            this.f52955w = this.f52954v;
            this.f52954v = null;
            m45935a(this.f52942j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m45908t() {
        C4961a c4961aM46013b;
        DialogC4147f dialogC4147f = this.f52955w;
        if (dialogC4147f == null && this.f52954v == null) {
            return;
        }
        if (dialogC4147f != null) {
            c4961aM46013b = dialogC4147f.m46013b();
            this.f52955w.dismiss();
            this.f52955w = null;
        } else {
            c4961aM46013b = this.f52954v.m46013b();
            this.f52954v.dismiss();
            this.f52954v = null;
        }
        AbstractC4358fc.m47834a(this.f52931E, c4961aM46013b, (AppLovinAdView) this.f52935b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m45910u() {
        m45943g().loadUrl("chrome://crash");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m45913w() {
        AbstractC4963b abstractC4963b = this.f52952t;
        C4828pc c4828pc = new C4828pc();
        c4828pc.m50660a().m50664a(abstractC4963b).m50662a(m45947k());
        if (!AbstractC5325yp.m54237a(abstractC4963b.getSize())) {
            c4828pc.m50660a().m50666a("Fullscreen Ad Properties").m50669b(abstractC4963b);
        }
        c4828pc.m50665a(this.f52936c);
        c4828pc.m50660a();
        if (C5030n.m52216a()) {
            this.f52938f.m52227a("AppLovinAdView", c4828pc.toString());
        }
    }

    /* JADX INFO: renamed from: y */
    private void m45914y() {
        if (this.f52952t.m51730X0()) {
            int iM51913a = this.f52936c.m52075o().m51913a();
            if (C5012h.m51908a(iM51913a)) {
                this.f52947o.m45978a("javascript:al_muteSwitchOn();");
            } else if (iM51913a == 2) {
                this.f52947o.m45978a("javascript:al_muteSwitchOff();");
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public void m45915A() {
        if (C5030n.m52216a()) {
            this.f52938f.m52227a("AppLovinAdView", "AdView fully watched...");
        }
        b bVar = this.f52940h;
        if (bVar != null) {
            bVar.mo45954a(this);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m45916B() {
        if (AbstractC4309e0.m47409a(this.f52947o)) {
            this.f52936c.m51996C().m46810c(C4207ba.f53315r);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m45917C() {
        if (this.f52958z) {
            AbstractC4358fc.m47888b(this.f52930D, this.f52952t);
            if (this.f52952t != null && this.f52952t.isOpenMeasurementEnabled() && AbstractC5325yp.m54237a(this.f52952t.getSize())) {
                this.f52952t.getAdEventTracker().m49566f();
            }
            if (this.f52947o == null || this.f52954v == null) {
                if (C5030n.m52216a()) {
                    this.f52938f.m52227a("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
                }
            } else {
                if (C5030n.m52216a()) {
                    this.f52938f.m52227a("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
                }
                m45882c();
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public void m45918D() {
        this.f52928B = true;
    }

    /* JADX INFO: renamed from: E */
    public void m45919E() {
        this.f52928B = false;
    }

    /* JADX INFO: renamed from: F */
    public void m45920F() {
        if (!this.f52958z || this.f52927A) {
            return;
        }
        this.f52927A = true;
    }

    /* JADX INFO: renamed from: H */
    public void m45921H() {
        if (this.f52958z) {
            AppLovinAd appLovinAd = (AppLovinAd) this.f52956x.getAndSet(null);
            if (appLovinAd != null) {
                m45941c(appLovinAd);
            }
            this.f52927A = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45922a() {
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f53042b.m45902q();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m45923a(Uri uri) {
        if (this.f52952t == null || !this.f52952t.m51699E0()) {
            return;
        }
        if (this.f52948p == null) {
            this.f52936c.m52003I();
            if (C5030n.m52216a()) {
                this.f52936c.m52003I().m52227a("AppLovinAdView", "GA is not initialized. Cannot fire GA event");
                return;
            }
            return;
        }
        final String queryParameter = uri.getQueryParameter("event_name");
        final String queryParameter2 = uri.getQueryParameter("event_params_json");
        if (!TextUtils.isEmpty(queryParameter)) {
            m45875a(new Runnable() { // from class: com.applovin.impl.adview.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52963b.m45876a(queryParameter2, queryParameter);
                }
            });
            return;
        }
        this.f52936c.m52003I();
        if (C5030n.m52216a()) {
            this.f52936c.m52003I().m52227a("AppLovinAdView", "Invalid GA event name. Cannot fire GA event");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45924a(final MotionEvent motionEvent) {
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f53043b.m45879b(motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m45925a(final WebView webView, String str) {
        if (this.f52952t == null) {
            return;
        }
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.p
            @Override // java.lang.Runnable
            public final void run() {
                webView.setVisibility(0);
            }
        });
        if (!((Boolean) this.f52936c.m52027a(C5097sj.f58941e6)).booleanValue() || (str != null && str.startsWith(this.f52952t.m51764h()))) {
            try {
                if (this.f52952t != this.f52953u) {
                    this.f52953u = this.f52952t;
                    m45914y();
                    this.f52947o.setAdHtmlLoaded(true);
                    if (this.f52930D != null) {
                        this.f52936c.m52089v().m53704d(this.f52952t);
                        this.f52936c.m51997D().m49505a(C4540ka.f55771k, this.f52952t);
                        AbstractC4358fc.m47857a(this.f52930D, this.f52952t);
                        this.f52947o.m45978a("javascript:al_onAdViewRendered();");
                    }
                    if ((this.f52952t instanceof C4961a) && this.f52952t.isOpenMeasurementEnabled()) {
                        this.f52936c.m52066i0().m52700a(new C4516jn(this.f52936c, "StartOMSDK", new Runnable() { // from class: com.applovin.impl.adview.v
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f53045b.m45881b(webView);
                            }
                        }), C5137tm.b.OTHER, 500L);
                    }
                }
            } catch (Throwable th) {
                C5030n.m52220c("AppLovinAdView", "Exception while notifying ad display listener", th);
                C5018j c5018j = this.f52936c;
                if (c5018j != null) {
                    c5018j.m51997D().m49517a("AppLovinAdView", "onAdHtmlLoaded", th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45926a(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (context == null) {
            C5030n.m52223h("AppLovinAdView", "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
            return;
        }
        if (appLovinAdSize == null && (appLovinAdSize = AbstractC4309e0.m47406a(attributeSet)) == null) {
            appLovinAdSize = AppLovinAdSize.BANNER;
        }
        AppLovinAdSize appLovinAdSize2 = appLovinAdSize;
        if (appLovinSdk == null) {
            appLovinSdk = AppLovinSdk.getInstance(context);
        }
        if (appLovinSdk != null) {
            m45871a(appLovinAdView, appLovinSdk.m54599a(), appLovinAdSize2, str, context);
            if (AbstractC4309e0.m47410b(attributeSet)) {
                m45951v();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45927a(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.f52931E = appLovinAdViewEventListener;
    }

    /* JADX INFO: renamed from: a */
    public void m45928a(b bVar) {
        this.f52940h = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m45929a(InterfaceC4383g0 interfaceC4383g0) {
        this.f52933G = interfaceC4383g0;
    }

    /* JADX INFO: renamed from: a */
    public void m45930a(AbstractC4963b abstractC4963b, AppLovinAdView appLovinAdView, Uri uri, MotionEvent motionEvent, Bundle bundle) {
        if (appLovinAdView != null) {
            this.f52937d.trackAndLaunchClick(abstractC4963b, appLovinAdView, this, uri, motionEvent, this.f52928B, bundle);
        } else if (C5030n.m52216a()) {
            this.f52938f.m52230b("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
        }
        AbstractC4358fc.m47856a(this.f52932F, abstractC4963b);
    }

    /* JADX INFO: renamed from: a */
    public void m45931a(AppLovinAd appLovinAd, String str) {
        if (appLovinAd == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        AbstractC5325yp.m54251b(appLovinAd, this.f52936c);
        if (!this.f52958z) {
            C5030n.m52224i("AppLovinAdView", "Unable to render ad: AppLovinAdView is not initialized.");
            return;
        }
        AbstractC4963b abstractC4963b = (AbstractC4963b) AbstractC5325yp.m54203a(appLovinAd, this.f52936c);
        if (abstractC4963b == null) {
            C5030n.m52223h("AppLovinAdView", "Unable to retrieve the loaded ad: " + appLovinAd);
            AbstractC4358fc.m47858a(this.f52930D, "Unable to retrieve the loaded ad");
            return;
        }
        if (abstractC4963b == this.f52952t) {
            C5030n.m52223h("AppLovinAdView", "Attempting to show ad again: " + abstractC4963b);
            if (((Boolean) this.f52936c.m52027a(C5097sj.f58809M1)).booleanValue()) {
                if (!(this.f52930D instanceof InterfaceC4827pb)) {
                    throw new IllegalStateException("Attempting to show ad again");
                }
                AbstractC4358fc.m47858a(this.f52930D, "Attempting to show ad again");
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f52938f.m52227a("AppLovinAdView", "Rendering ad #" + abstractC4963b.getAdIdNumber() + " (" + abstractC4963b.getSize() + ")");
        }
        AbstractC4358fc.m47888b(this.f52930D, this.f52952t);
        if (this.f52952t != null && this.f52952t.isOpenMeasurementEnabled()) {
            this.f52952t.getAdEventTracker().m49566f();
        }
        this.f52956x.set(null);
        this.f52953u = null;
        this.f52952t = abstractC4963b;
        if (this.f52952t.m51695C0()) {
            this.f52944l = this.f52936c.m52091w().m46777a(this);
            this.f52936c.m52091w().m46780b(this.f52952t.m51690A(), this.f52944l);
        }
        if (!this.f52927A && AbstractC5325yp.m54237a(this.f52942j)) {
            this.f52936c.m52067j().trackImpression(abstractC4963b);
        }
        if (this.f52954v != null) {
            m45882c();
        }
        m45875a(this.f52950r);
    }

    /* JADX INFO: renamed from: a */
    public void m45932a(AppLovinAdClickListener appLovinAdClickListener) {
        this.f52932F = appLovinAdClickListener;
    }

    /* JADX INFO: renamed from: a */
    public void m45933a(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f52930D = appLovinAdDisplayListener;
    }

    /* JADX INFO: renamed from: a */
    public void m45934a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f52929C = appLovinAdLoadListener;
    }

    /* JADX INFO: renamed from: a */
    protected void m45935a(AppLovinAdSize appLovinAdSize) {
        try {
            if (((Boolean) this.f52936c.m52027a(C5097sj.f59064u1)).booleanValue()) {
                this.f52947o = (C4139b) m45889f().mo52903a(new InterfaceC5163ub.a() { // from class: com.applovin.impl.adview.c0
                    @Override // com.applovin.impl.InterfaceC5163ub.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo45991a() {
                        return this.f52997a.m45898o();
                    }
                });
            } else {
                this.f52947o = new C4139b(this.f52936c, this.f52934a);
            }
            this.f52947o.m45976a(this.f52945m);
            this.f52947o.setBackgroundColor(0);
            this.f52947o.setWillNotCacheDrawing(false);
            this.f52935b.setBackgroundColor(0);
            this.f52935b.addView(this.f52947o);
            m45880b(this.f52947o, appLovinAdSize);
            if (!this.f52958z) {
                m45875a(this.f52951s);
            }
            m45875a(new Runnable() { // from class: com.applovin.impl.adview.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53001b.m45900p();
                }
            });
            this.f52958z = true;
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinAdView", "Failed to initialize AdWebView", th);
            this.f52936c.m51997D().m49517a("AppLovinAdView", "initAdWebView", th);
            this.f52957y.set(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45936a(String str, Object obj) {
        this.f52941i.put(str, obj);
    }

    /* JADX INFO: renamed from: b */
    public void m45937b() {
        m45875a(new Runnable() { // from class: com.applovin.impl.adview.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f53048b.m45904r();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m45938b(Uri uri) {
        if (this.f52952t != null && this.f52952t.m51699E0() && this.f52948p == null) {
            String queryParameter = uri.getQueryParameter("tracking_id");
            if (TextUtils.isEmpty(queryParameter)) {
                this.f52936c.m52003I();
                if (C5030n.m52216a()) {
                    this.f52936c.m52003I().m52230b("AppLovinAdView", "Invalid tracking id. Cannot initialize GA");
                    return;
                }
                return;
            }
            WebView webView = new WebView(this.f52934a);
            this.f52948p = webView;
            webView.setWebViewClient(new C4834pi());
            this.f52948p.getSettings().setJavaScriptEnabled(true);
            this.f52948p.loadDataWithBaseURL((String) this.f52936c.m52027a(C5097sj.f58727A6), "<html><head><link rel=\"icon\" href=\"data:,\"><G-SCRIPT_TAG></head><body></body></html>".replace("<G-SCRIPT_TAG>", "<script src='https://www.googletagmanager.com/gtag/js?id=<G-TRACKING_ID>'></script><script>window.dataLayer = window.dataLayer || [];function gtag(){dataLayer.push(arguments);}gtag('js', new Date());gtag('config', '<G-TRACKING_ID>')</script>".replace("<G-TRACKING_ID>", queryParameter)), "text/html", C16907C.UTF8_NAME, null);
        }
    }

    /* JADX INFO: renamed from: b */
    void m45939b(final AppLovinAd appLovinAd) {
        if (appLovinAd == null) {
            if (C5030n.m52216a()) {
                this.f52938f.m52230b("AppLovinAdView", "No provided when to the view controller");
            }
            m45878b(-1);
        } else {
            if (this.f52927A) {
                this.f52956x.set(appLovinAd);
                if (C5030n.m52216a()) {
                    this.f52938f.m52227a("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
                }
            } else {
                m45941c(appLovinAd);
            }
            m45875a(new Runnable() { // from class: com.applovin.impl.adview.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53039b.m45874a(appLovinAd);
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public void m45940c(WebView webView) {
        m45925a(webView, (String) null);
    }

    /* JADX INFO: renamed from: c */
    public void m45941c(AppLovinAd appLovinAd) {
        m45931a(appLovinAd, (String) null);
    }

    /* JADX INFO: renamed from: e */
    public AppLovinAdViewEventListener m45942e() {
        return this.f52931E;
    }

    /* JADX INFO: renamed from: g */
    public C4139b m45943g() {
        return this.f52947o;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return C4133a.class.getSimpleName();
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC4383g0 m45944h() {
        return this.f52933G;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC4963b m45945i() {
        return this.f52952t;
    }

    /* JADX INFO: renamed from: j */
    public CustomTabsSession m45946j() {
        return this.f52944l;
    }

    /* JADX INFO: renamed from: k */
    public AppLovinAdView m45947k() {
        return (AppLovinAdView) this.f52935b;
    }

    /* JADX INFO: renamed from: l */
    public C5018j m45948l() {
        return this.f52936c;
    }

    /* JADX INFO: renamed from: m */
    public AppLovinAdSize m45949m() {
        return this.f52942j;
    }

    /* JADX INFO: renamed from: n */
    public String m45950n() {
        return this.f52943k;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("crash_applovin_ad_webview".equals(appLovinCommunicatorMessage.getTopic())) {
            m45875a(new Runnable() { // from class: com.applovin.impl.adview.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53051b.m45910u();
                }
            });
        }
    }

    /* JADX INFO: renamed from: v */
    public void m45951v() {
        if (this.f52936c == null || this.f52946n == null || this.f52934a == null || !this.f52958z) {
            C5030n.m52224i("AppLovinAdView", "Unable to load next ad: AppLovinAdView is not initialized.");
        } else {
            this.f52937d.loadNextAd(this.f52943k, this.f52942j, this.f52946n);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m45952x() {
        if ((this.f52934a instanceof InterfaceC4939s6) && this.f52952t != null && this.f52952t.m51719S() == AbstractC4963b.b.DISMISS) {
            ((InterfaceC4939s6) this.f52934a).dismiss();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m45953z() {
        if (this.f52954v != null || this.f52955w != null) {
            m45922a();
            return;
        }
        if (C5030n.m52216a()) {
            this.f52938f.m52227a("AppLovinAdView", "Ad: " + this.f52952t + " closed.");
        }
        m45875a(this.f52951s);
        AbstractC4358fc.m47888b(this.f52930D, this.f52952t);
        this.f52952t = null;
    }
}
