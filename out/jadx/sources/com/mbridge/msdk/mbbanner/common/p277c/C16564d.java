package com.mbridge.msdk.mbbanner.common.p277c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16502as;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbbanner.common.communication.C16570a;
import com.mbridge.msdk.mbbanner.common.p276b.C16560e;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16558c;
import com.mbridge.msdk.mbbanner.common.p278d.C16571a;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.C16575a;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbsignalcommon.communication.C16618d;
import com.mbridge.msdk.mbsignalcommon.mraid.C16620a;
import com.mbridge.msdk.mbsignalcommon.mraid.C16622c;
import com.mbridge.msdk.mbsignalcommon.p285b.C16588b;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.p226a.C16160b;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.widget.MBAdChoice;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.c.d */
/* JADX INFO: loaded from: classes7.dex */
public class C16564d {

    /* JADX INFO: renamed from: A */
    private AdSession f123878A;

    /* JADX INFO: renamed from: B */
    private AdEvents f123879B;

    /* JADX INFO: renamed from: E */
    private float f123882E;

    /* JADX INFO: renamed from: F */
    private float f123883F;

    /* JADX INFO: renamed from: a */
    protected InterfaceC16558c f123887a;

    /* JADX INFO: renamed from: b */
    protected CampaignEx f123888b;

    /* JADX INFO: renamed from: c */
    protected final MBBannerView f123889c;

    /* JADX INFO: renamed from: d */
    protected boolean f123890d;

    /* JADX INFO: renamed from: e */
    protected final String f123891e;

    /* JADX INFO: renamed from: f */
    C16185a f123892f;

    /* JADX INFO: renamed from: g */
    private boolean f123893g;

    /* JADX INFO: renamed from: h */
    private ImageView f123894h;

    /* JADX INFO: renamed from: i */
    private MBBannerWebView f123895i;

    /* JADX INFO: renamed from: j */
    private ImageView f123896j;

    /* JADX INFO: renamed from: k */
    private ImageView f123897k;

    /* JADX INFO: renamed from: l */
    private boolean f123898l;

    /* JADX INFO: renamed from: m */
    private boolean f123899m;

    /* JADX INFO: renamed from: n */
    private boolean f123900n;

    /* JADX INFO: renamed from: o */
    private boolean f123901o;

    /* JADX INFO: renamed from: p */
    private boolean f123902p;

    /* JADX INFO: renamed from: q */
    private boolean f123903q;

    /* JADX INFO: renamed from: r */
    private final String f123904r;

    /* JADX INFO: renamed from: s */
    private String f123905s;

    /* JADX INFO: renamed from: u */
    private List<CampaignEx> f123907u;

    /* JADX INFO: renamed from: x */
    private int f123910x;

    /* JADX INFO: renamed from: z */
    private C16570a f123912z;

    /* JADX INFO: renamed from: t */
    private int f123906t = -1;

    /* JADX INFO: renamed from: v */
    private int f123908v = 1;

    /* JADX INFO: renamed from: w */
    private int f123909w = 1;

    /* JADX INFO: renamed from: y */
    private final long f123911y = 15000;

    /* JADX INFO: renamed from: C */
    private final Handler f123880C = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.mbbanner.common.c.d.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                if (C16564d.this.f123878A != null) {
                    C16564d c16564d = C16564d.this;
                    c16564d.f123879B = AdEvents.createAdEvents(c16564d.f123878A);
                    if (C16564d.this.f123879B != null) {
                        C16564d.this.f123879B.loaded();
                        C16564d.this.f123879B.impressionOccurred();
                    }
                }
            } catch (Throwable th) {
                C16489af.m112964a("BannerShowManager", th.getMessage());
            }
        }
    };

    /* JADX INFO: renamed from: D */
    private final AbstractRunnableC16412a f123881D = new AbstractRunnableC16412a() { // from class: com.mbridge.msdk.mbbanner.common.c.d.6
        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void pauseTask(boolean z2) {
        }

        @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
        public final void runTask() {
            C16309b c16309b = new C16309b(880045);
            c16309b.m111953b(C16564d.this.f123888b.getLocalRequestId());
            C16564d.this.m113332a(c16309b);
        }
    };

    /* JADX INFO: renamed from: G */
    private final View.OnClickListener f123884G = new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.c.d.7
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C16564d c16564d = C16564d.this;
            if (c16564d.f123890d) {
                c16564d.f123906t = 1;
                C16564d.m113343c(C16564d.this);
            }
        }
    };

    /* JADX INFO: renamed from: H */
    private InterfaceC16556a f123885H = new InterfaceC16556a() { // from class: com.mbridge.msdk.mbbanner.common.c.d.8
        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: a */
        public final void mo113291a() {
            C16564d.this.f123906t = 2;
            C16564d.m113343c(C16564d.this);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: a */
        public final void mo113292a(int i3) {
            if (i3 == 2) {
                C16564d.m113347d(C16564d.this);
            } else {
                C16564d.this.m113353g();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: a */
        public final void mo113293a(CampaignEx campaignEx) {
            C16564d.this.mo113326a(campaignEx, false, "");
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: a */
        public final void mo113294a(String str) {
            C16564d.this.f123906t = 2;
            C16564d.m113343c(C16564d.this);
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: a */
        public final void mo113295a(boolean z2) {
            C16564d c16564d = C16564d.this;
            if (c16564d.f123887a != null) {
                c16564d.f123903q = z2;
                if (z2) {
                    C16564d.this.f123887a.mo113266c();
                } else {
                    C16564d.this.f123887a.mo113267d();
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: a */
        public final void mo113296a(boolean z2, String str) {
            try {
                if (C16564d.this.f123887a != null) {
                    if (TextUtils.isEmpty(str)) {
                        C16564d.this.f123887a.mo113261a();
                        C16564d.this.f123887a.mo113265b();
                    } else {
                        CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(C16564d.this.f123888b));
                        campaignWithBackData.setClickURL(str);
                        C16564d.this.mo113326a(campaignWithBackData, z2, str);
                    }
                }
            } catch (Exception e3) {
                C16489af.m112967b("BannerShowManager", e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a
        /* JADX INFO: renamed from: b */
        public final void mo113297b(int i3) {
            if (i3 != 1) {
                C16564d.this.m113346d();
            } else {
                C16564d.this.m113349e();
                C16564d.this.m113336a("", 1);
            }
        }
    };

    /* JADX INFO: renamed from: I */
    private C16588b f123886I = new C16588b() { // from class: com.mbridge.msdk.mbbanner.common.c.d.4
        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113374a(WebView webView) {
            C16564d.this.m113346d();
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113375a(WebView webView, int i3, String str, String str2) {
            C16309b c16309b = new C16309b(880000);
            c16309b.m111949a(i3 + " WebView receive error: " + i3 + "  message : " + str);
            c16309b.m111953b(C16564d.this.f123905s);
            C16564d.this.m113332a(c16309b);
            C16564d.this.m113336a(str, 2);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.p285b.C16588b, com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
        /* JADX INFO: renamed from: a */
        public final void mo113376a(WebView webView, String str) {
            C16564d.this.f123900n = true;
            C16489af.m112967b("BannerCallJS", "fireOnJSBridgeConnected");
            C16633g.m113557a().m113558a(webView);
            C16564d.this.f123902p = true;
            CampaignEx campaignEx = C16564d.this.f123888b;
            if (campaignEx == null || campaignEx.isHasMBTplMark()) {
                return;
            }
            C16564d.this.m113349e();
            C16564d.this.m113336a("", 1);
        }
    };

    public C16564d(MBBannerView mBBannerView, InterfaceC16558c interfaceC16558c, String str, String str2, boolean z2, C16184k c16184k) {
        this.f123893g = z2;
        this.f123889c = mBBannerView;
        this.f123891e = str2;
        this.f123904r = str;
        this.f123887a = new C16560e(interfaceC16558c, c16184k);
    }

    /* JADX INFO: renamed from: a */
    private String m113331a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            String bannerUrl = campaignEx.getBannerUrl();
            if (!TextUtils.isEmpty(bannerUrl)) {
                return bannerUrl;
            }
            String bannerHtml = campaignEx.getBannerHtml();
            File file = new File(bannerHtml);
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                return bannerHtml;
            }
            return "file:////" + bannerHtml;
        } catch (Throwable th) {
            C16489af.m112967b("BannerShowManager", th.getMessage());
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113332a(C16309b c16309b) {
        if (this.f123888b == null || m113352f()) {
            return;
        }
        this.f123880C.removeCallbacks(this.f123881D);
        InterfaceC16558c interfaceC16558c = this.f123887a;
        if (interfaceC16558c != null) {
            interfaceC16558c.mo113262a(c16309b);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m113333a(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    C16185a.m111527a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                C16489af.m112967b("BannerShowManager", th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113336a(String str, int i3) {
        try {
            CampaignEx campaignEx = this.f123888b;
            if (campaignEx != null) {
                C16456c c16456cM113400a = C16571a.m113400a(this.f123891e, campaignEx.getLocalRequestId());
                c16456cM113400a.m112711g(this.f123909w);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("result", Integer.valueOf(i3));
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                c16458e.m112758a("reason", str);
                c16456cM113400a.m112708f(TextUtils.isEmpty(this.f123888b.getBannerUrl()) ? 2 : 1);
                C16571a.m113402a("2000068", c16456cM113400a, c16458e);
            }
        } catch (Throwable th) {
            C16489af.m112967b("BannerShowManager", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m113340b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    return;
                }
                C16185a.m111528a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, C16186a.f121944h);
            } catch (Throwable th) {
                C16489af.m112967b("BannerShowManager", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m113342c(final CampaignEx campaignEx, final Context context, String str) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C16332j.m112201a(C16329g.m112189a(context)).m112205a(campaignEx.getId());
                    } catch (Exception e3) {
                        C16489af.m112967b("BannerShowManager", e3.getMessage());
                    }
                }
            }).start();
            C16185a.m111528a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, C16186a.f121943g);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().m112375p() == null) {
            return;
        }
        C16185a.m111529a(context, campaignEx, str, campaignEx.getNativeVideoTracking().m112375p(), false, false);
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m113343c(C16564d c16564d) {
        try {
            CampaignEx campaignEx = c16564d.f123888b;
            if (campaignEx != null) {
                C16456c c16456cM113400a = C16571a.m113400a(c16564d.f123891e, campaignEx.getLocalRequestId());
                c16456cM113400a.m112711g(c16564d.f123909w);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("close_click_type", Integer.valueOf(c16564d.f123906t));
                c16458e.m112758a(CampaignEx.JSON_KEY_CREATIVE_ID, Long.valueOf(c16564d.f123888b.getCreativeId()));
                C16571a.m113402a("2000069", c16456cM113400a, c16458e);
            }
        } catch (Throwable th) {
            C16489af.m112967b("BannerShowManager", th.getMessage());
        }
        MBBannerWebView mBBannerWebView = c16564d.f123895i;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            c16564d.f123889c.removeView(c16564d.f123895i);
        }
        ImageView imageView = c16564d.f123894h;
        if (imageView != null && imageView.getParent() != null) {
            c16564d.f123894h.setVisibility(8);
            c16564d.f123889c.removeView(c16564d.f123894h);
        }
        ImageView imageView2 = c16564d.f123896j;
        if (imageView2 != null && imageView2.getParent() != null) {
            c16564d.f123889c.removeView(c16564d.f123896j);
            c16564d.f123896j.setVisibility(8);
        }
        C16320b.m112084a().m112103c(c16564d.f123891e);
        ImageView imageView3 = c16564d.f123897k;
        if (imageView3 != null && imageView3.getParent() != null) {
            c16564d.f123889c.removeView(c16564d.f123897k);
            c16564d.f123897k.setVisibility(8);
        }
        BannerUtils.inserCloseId(c16564d.f123891e, c16564d.f123907u);
        try {
            CampaignEx campaignEx2 = c16564d.f123888b;
            if (campaignEx2 != null) {
                C16456c c16456cM113400a2 = C16571a.m113400a(c16564d.f123891e, campaignEx2.getLocalRequestId());
                c16456cM113400a2.m112711g(c16564d.f123909w);
                c16456cM113400a2.m112699c(true);
                C16571a.m113402a("2000152", c16456cM113400a2, null);
            }
        } catch (Throwable th2) {
            C16489af.m112967b("BannerShowManager", th2.getMessage());
        }
        InterfaceC16558c interfaceC16558c = c16564d.f123887a;
        if (interfaceC16558c != null) {
            interfaceC16558c.mo113268e();
        }
        c16564d.m113358i();
    }

    /* JADX INFO: renamed from: c */
    private boolean m113344c() {
        String strM113331a = m113331a(this.f123888b);
        if (TextUtils.isEmpty(strM113331a)) {
            return false;
        }
        if (this.f123889c != null) {
            if (this.f123895i == null) {
                try {
                    MBBannerWebView mBBannerWebView = new MBBannerWebView(C16315c.m112030m().m111984c());
                    this.f123895i = mBBannerWebView;
                    mBBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f123895i.setWebViewClient(new C16575a(this.f123891e, this.f123907u, this.f123885H));
                } catch (Throwable unused) {
                    m113336a(C16308a.m111939a(880029), 1);
                    return false;
                }
            }
            ImageView imageView = this.f123894h;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (this.f123895i.getVisibility() != 0) {
                this.f123895i.setVisibility(0);
            }
            if (this.f123895i.getParent() == null) {
                this.f123889c.addView(this.f123895i);
                m113348d(this.f123888b.isMraid());
            }
            if (this.f123888b.isMraid()) {
                m113356h();
            }
            m113353g();
            C16570a c16570a = new C16570a(this.f123889c.getContext(), this.f123904r, this.f123891e);
            this.f123912z = c16570a;
            c16570a.m113392a(this.f123907u);
            this.f123912z.m113390a(this.f123885H);
            this.f123912z.m113389a(this.f123910x);
            this.f123895i.setWebViewListener(this.f123886I);
            this.f123895i.setObject(this.f123912z);
            this.f123895i.loadUrl(strM113331a);
            MBBannerWebView mBBannerWebView2 = this.f123895i;
            if (mBBannerWebView2 != null) {
                mBBannerWebView2.postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.d.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (C16564d.this.f123895i != null) {
                                String str = C16564d.this.f123908v == 2 ? "false" : C13781a.f101796g;
                                C16564d.this.f123895i.evaluateJavascript("(function() {\n    var videos = document.getElementsByTagName('video');\n    for (var i = 0; i < videos.length; i++) {\n    videos[i].muted = " + str + ";\n    }\n    var audios = document.getElementsByTagName('audio');\n    for (var i = 0; i < audios.length; i++) {\n    audios[i].muted = " + str + ";\n    }\n    })()", null);
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                }, 1000L);
            }
        } else {
            m113336a(C16308a.m111939a(880046), 2);
            C16309b c16309b = new C16309b(880046);
            c16309b.m111953b(this.f123905s);
            m113332a(c16309b);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: d */
    public void m113346d() {
        if (this.f123889c == null) {
            C16309b c16309b = new C16309b(880046);
            c16309b.m111953b(this.f123905s);
            m113332a(c16309b);
            return;
        }
        MBBannerWebView mBBannerWebView = this.f123895i;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            this.f123889c.removeView(this.f123895i);
        }
        if (this.f123894h == null) {
            ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
            this.f123894h = imageView;
            imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mbridge.msdk.mbbanner.common.c.d.10
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    C16564d.this.f123882E = motionEvent.getRawX();
                    C16564d.this.f123883F = motionEvent.getRawY();
                    C16489af.m112967b("BannerShowManager", C16564d.this.f123882E + "  " + C16564d.this.f123883F);
                    return false;
                }
            });
            this.f123894h.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.mbbanner.common.c.d.11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C16564d.this.mo113326a(BannerUtils.managerCampaignEX(C16618d.m113513a(C16564d.this.f123882E, C16564d.this.f123883F), C16564d.this.f123888b), false, "");
                }
            });
        }
        String imageUrl = this.f123888b.getImageUrl();
        if (!TextUtils.isEmpty(imageUrl)) {
            C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(imageUrl, new InterfaceC16405c() { // from class: com.mbridge.msdk.mbbanner.common.c.d.12
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onFailedLoad(String str, String str2) {
                    C16309b c16309b2 = new C16309b(880039);
                    c16309b2.m111953b(C16564d.this.f123905s);
                    C16564d.this.m113332a(c16309b2);
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    if (C16564d.this.f123894h != null) {
                        C16564d.this.f123894h.setImageBitmap(bitmap);
                    }
                    C16564d.this.f123900n = true;
                    C16564d.m113362m(C16564d.this);
                    C16564d.this.m113353g();
                    C16564d.this.m113356h();
                    C16564d c16564d = C16564d.this;
                    if (c16564d.f123890d) {
                        return;
                    }
                    c16564d.m113349e();
                }
            });
            return;
        }
        C16309b c16309b2 = new C16309b(880047);
        c16309b2.m111953b(this.f123905s);
        m113332a(c16309b2);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m113347d(C16564d c16564d) {
        ImageView imageView;
        if (c16564d.f123893g && (imageView = c16564d.f123896j) != null && imageView.getVisibility() == 0) {
            c16564d.f123896j.setVisibility(8);
            c16564d.f123896j.setOnClickListener(null);
            if (c16564d.f123889c == null || c16564d.f123896j.getParent() == null) {
                return;
            }
            c16564d.f123889c.removeView(c16564d.f123896j);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m113348d(boolean z2) {
        if (this.f123889c != null) {
            View viewM112100b = C16320b.m112084a().m112100b(this.f123891e);
            if (C16320b.m112084a().m112102b() && z2 && viewM112100b != null) {
                ViewGroup viewGroup = (ViewGroup) viewM112100b.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewM112100b);
                }
                viewM112100b.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewM112100b.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(C16320b.f122819b, C16320b.f122818a);
                }
                layoutParams.addRule(12);
                viewM112100b.setLayoutParams(layoutParams);
                this.f123889c.addView(viewM112100b);
            }
            C16320b.m112084a().m112095a(this.f123891e, new InterfaceC16318a() { // from class: com.mbridge.msdk.mbbanner.common.c.d.5
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    String string;
                    C16564d.this.f123889c.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b("BannerShowManager", th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) C16564d.this.f123895i, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    String string;
                    C16564d.this.f123889c.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b("BannerShowManager", th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) C16564d.this.f123895i, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    String string;
                    C16564d.this.f123889c.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b("BannerShowManager", th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) C16564d.this.f123895i, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }
            });
            this.f123888b.setCampaignUnitId(this.f123891e);
            C16320b.m112084a().m112096a(this.f123891e, this.f123888b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX INFO: renamed from: e */
    public void m113349e() {
        boolean z2;
        boolean z3;
        String str;
        String str2;
        MBBannerView mBBannerView;
        C16564d c16564d = this;
        if (c16564d.f123900n && !c16564d.f123901o && c16564d.f123887a != null) {
            c16564d.f123901o = true;
            c16564d.f123880C.removeCallbacks(c16564d.f123881D);
            CampaignEx campaignEx = c16564d.f123888b;
            if (campaignEx != null && !campaignEx.isCallbacked()) {
                c16564d.f123888b.setCallbacked(true);
                c16564d.f123887a.mo113264a(c16564d.f123907u);
                C16191c.m111603a(C16315c.m112030m().m111984c(), c16564d.f123888b.getMaitve(), c16564d.f123888b.getMaitve_src());
            }
        }
        if (c16564d.f123900n && c16564d.f123898l && c16564d.f123899m && c16564d.f123901o && c16564d.f123888b != null && !m113352f()) {
            if (c16564d.f123889c != null) {
                CampaignEx campaignEx2 = c16564d.f123888b;
                if (C16502as.m113113a(c16564d.f123889c, campaignEx2 != null ? campaignEx2.getImpReportType() : 0) || c16564d.f123903q) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (!z2 && (mBBannerView = c16564d.f123889c) != null) {
                mBBannerView.postDelayed(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.d.13
                    @Override // java.lang.Runnable
                    public final void run() {
                        C16564d.this.m113349e();
                    }
                }, 1000L);
            }
            if (c16564d.f123902p && z2) {
                C16489af.m112967b("BannerShowManager", "onBannerWebViewShow && transInfoToMraid");
                int[] iArr = new int[2];
                c16564d.f123889c.getLocationInWindow(iArr);
                MBBannerWebView mBBannerWebView = c16564d.f123895i;
                float f3 = iArr[0];
                float f4 = iArr[1];
                C16489af.m112967b("BannerCallJS", "fireOnBannerWebViewShow");
                try {
                    JSONObject jSONObject = new JSONObject();
                    str2 = "BannerShowManager";
                    try {
                        jSONObject.put("startX", f3);
                        jSONObject.put("startY", f4);
                        jSONObject.put("scale", C16494ak.m113059d(C16315c.m112030m().m111984c()));
                        C16633g.m113557a().m113559a((WebView) mBBannerWebView, "webviewshow", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Throwable th) {
                        th = th;
                        C16489af.m112968b("BannerCallJS", "fireOnBannerWebViewShow", th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str2 = "BannerShowManager";
                }
                MBBannerWebView mBBannerWebView2 = c16564d.f123895i;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int width = c16564d.f123889c.getWidth();
                int height = c16564d.f123889c.getHeight();
                C16489af.m112967b("BannerCallJS", "transInfoForMraid");
                try {
                    int i5 = C16315c.m112030m().m111984c().getResources().getConfiguration().orientation;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("orientation", i5 == 2 ? C14170v8.h.f104129C : i5 == 1 ? C14170v8.h.f104131D : "undefined");
                    jSONObject2.put("locked", C13781a.f101796g);
                    float fM112908j = C16485ab.m112908j(C16315c.m112030m().m111984c());
                    float fM112904h = C16485ab.m112904h(C16315c.m112030m().m111984c());
                    HashMap mapM112907i = C16485ab.m112907i(C16315c.m112030m().m111984c());
                    int iIntValue = ((Integer) mapM112907i.get("width")).intValue();
                    int iIntValue2 = ((Integer) mapM112907i.get("height")).intValue();
                    HashMap map = new HashMap();
                    z3 = z2;
                    try {
                        map.put(MRAIDCommunicatorUtil.KEY_PLACEMENTTYPE, MRAIDCommunicatorUtil.PLACEMENT_INLINE);
                        map.put("state", "default");
                        map.put(MRAIDCommunicatorUtil.KEY_VIEWABLE, C13781a.f101796g);
                        map.put(MRAIDCommunicatorUtil.KEY_CURRENTORIENTATION, jSONObject2);
                        float f5 = i3;
                        float f6 = i4;
                        float f7 = width;
                        float f8 = height;
                        C16620a.m113518a().m113523a(mBBannerWebView2, f5, f6, f7, f8);
                        C16620a.m113518a().m113528b(mBBannerWebView2, f5, f6, f7, f8);
                        C16620a.m113518a().m113527b(mBBannerWebView2, fM112908j, fM112904h);
                        C16620a.m113518a().m113530c(mBBannerWebView2, iIntValue, iIntValue2);
                        C16620a.m113518a().m113526a(mBBannerWebView2, map);
                        C16620a.m113518a().m113520a(mBBannerWebView2);
                    } catch (Throwable th3) {
                        th = th3;
                        C16489af.m112968b("BannerCallJS", "transInfoForMraid", th);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z3 = z2;
                }
                c16564d = this;
                c16564d.f123902p = false;
                c16564d.f123909w = 1;
                if (!TextUtils.isEmpty(c16564d.f123888b.getImageUrl())) {
                    C16404b.m112516a(C16315c.m112030m().m111984c());
                    c16564d.f123888b.getImageUrl();
                }
                try {
                    CampaignEx campaignEx3 = c16564d.f123888b;
                    if (campaignEx3 != null) {
                        C16456c c16456cM113400a = C16571a.m113400a(c16564d.f123891e, campaignEx3.getLocalRequestId());
                        c16456cM113400a.m112711g(c16564d.f123909w);
                        C16571a.m113402a("2000133", c16456cM113400a, null);
                    }
                    str = str2;
                } catch (Throwable th5) {
                    str = str2;
                    C16489af.m112967b(str, th5.getMessage());
                }
            } else {
                z3 = z2;
                str = "BannerShowManager";
            }
            C16489af.m112967b(str, "showSuccessed:" + c16564d.f123888b.getId());
            if (!z3) {
                c16564d.f123888b.setReport(false);
                return;
            }
            ImageView imageView = c16564d.f123894h;
            if (imageView == null || imageView.getVisibility() != 0) {
                List<CampaignEx> list = c16564d.f123907u;
                if (list != null && list.size() > 0) {
                    boolean z4 = false;
                    int i6 = 0;
                    for (int i7 = 0; i7 < c16564d.f123907u.size(); i7++) {
                        if (!c16564d.f123907u.get(i7).isHasMBTplMark() && (i7 == 0 || !c16564d.f123907u.get(i7).isReport())) {
                            c16564d.m113342c(c16564d.f123907u.get(i7), C16315c.m112030m().m111984c(), c16564d.f123891e);
                            c16564d.f123907u.get(i7).setReport(true);
                            C16395b.m112477a(c16564d.f123891e, c16564d.f123907u.get(i7), "banner");
                            i6 = i7;
                            z4 = true;
                        }
                    }
                    if (z4) {
                        c16564d.m113340b(c16564d.f123907u.get(i6), C16315c.m112030m().m111984c(), c16564d.f123891e);
                        c16564d.m113333a(c16564d.f123907u.get(i6), C16315c.m112030m().m111984c(), c16564d.f123891e);
                    }
                }
            } else {
                CampaignEx campaignEx4 = c16564d.f123888b;
                if (campaignEx4 != null) {
                    if (campaignEx4 != null) {
                        c16564d.m113342c(campaignEx4, C16315c.m112030m().m111984c(), c16564d.f123891e);
                        c16564d.m113340b(campaignEx4, C16315c.m112030m().m111984c(), c16564d.f123891e);
                        c16564d.m113333a(campaignEx4, C16315c.m112030m().m111984c(), c16564d.f123891e);
                    }
                    c16564d.f123888b.setReport(true);
                    c16564d.f123909w = 2;
                    C16395b.m112477a(c16564d.f123891e, c16564d.f123888b, "banner");
                }
            }
            c16564d.f123890d = true;
            InterfaceC16558c interfaceC16558c = c16564d.f123887a;
            if (interfaceC16558c != null) {
                interfaceC16558c.mo113263a(c16564d.f123888b);
            }
            try {
                CampaignEx campaignEx5 = c16564d.f123888b;
                if (campaignEx5 != null && campaignEx5.isActiveOm()) {
                    Context contextM111984c = C16315c.m112030m().m111984c();
                    MBBannerWebView mBBannerWebView3 = c16564d.f123895i;
                    AdSession adSessionM111216a = C16160b.m111216a(contextM111984c, mBBannerWebView3, mBBannerWebView3.getUrl(), c16564d.f123888b);
                    c16564d.f123878A = adSessionM111216a;
                    if (adSessionM111216a != null) {
                        try {
                            adSessionM111216a.registerAdView(c16564d.f123895i);
                            ImageView imageView2 = c16564d.f123896j;
                            if (imageView2 != null) {
                                c16564d.f123878A.addFriendlyObstruction(imageView2, FriendlyObstructionPurpose.CLOSE_AD, null);
                            }
                            ImageView imageView3 = c16564d.f123894h;
                            if (imageView3 != null) {
                                c16564d.f123878A.addFriendlyObstruction(imageView3, FriendlyObstructionPurpose.OTHER, null);
                            }
                            c16564d.f123878A.start();
                        } catch (Exception e3) {
                            C16489af.m112964a("OMSDK", e3.getMessage());
                        }
                    } else {
                        CampaignEx campaignEx6 = c16564d.f123888b;
                        if (campaignEx6 != null) {
                            new C16465h(C16315c.m112030m().m111984c()).m112809a(campaignEx6.getRequestId(), c16564d.f123888b.getRequestIdNotice(), c16564d.f123888b.getId(), c16564d.f123891e, "fetch OM failed, context null");
                        }
                    }
                }
            } catch (Exception unused) {
                CampaignEx campaignEx7 = c16564d.f123888b;
                if (campaignEx7 != null) {
                    new C16465h(C16315c.m112030m().m111984c()).m112809a(campaignEx7.getRequestId(), c16564d.f123888b.getRequestIdNotice(), c16564d.f123888b.getId(), c16564d.f123891e, "fetch OM failed, context null");
                }
            }
            c16564d.f123880C.sendEmptyMessageDelayed(1, 1000L);
            BitmapDrawable bitmapDrawableM111970a = C16315c.m112030m().m111970a(c16564d.f123891e, c16564d.f123888b.getAdType());
            if (bitmapDrawableM111970a != null) {
                if (c16564d.f123897k == null) {
                    c16564d.f123897k = new ImageView(C16315c.m112030m().m111984c());
                }
                if (c16564d.f123897k.getVisibility() != 0) {
                    c16564d.f123897k.setVisibility(0);
                }
                C16494ak.m113023a(c16564d.f123897k, bitmapDrawableM111970a, c16564d.f123889c.getResources().getDisplayMetrics());
                if (c16564d.f123897k.getParent() == null) {
                    c16564d.f123889c.addView(c16564d.f123897k, new ViewGroup.LayoutParams(-1, -1));
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private synchronized boolean m113352f() {
        boolean zIsReport;
        zIsReport = this.f123888b.isReport();
        if (!zIsReport) {
            this.f123888b.setReport(true);
        }
        return zIsReport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m113353g() {
        ImageView imageView;
        if (!this.f123893g || (imageView = this.f123896j) == null) {
            return;
        }
        if (imageView.getVisibility() != 0) {
            this.f123896j.setVisibility(0);
            this.f123896j.setOnClickListener(this.f123884G);
        }
        if (this.f123896j.getParent() != null || this.f123889c == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f), C16494ak.m113019a(C16315c.m112030m().m111984c(), 12.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        this.f123889c.addView(this.f123896j, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m113356h() {
        if (this.f123889c == null) {
            return;
        }
        CampaignEx campaignEx = this.f123888b;
        if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() == 1) {
            MBAdChoice mBAdChoice = new MBAdChoice(C16315c.m112030m().m111984c());
            mBAdChoice.setCampaign(this.f123888b);
            mBAdChoice.setFeedbackDialogEventListener(new InterfaceC16318a() { // from class: com.mbridge.msdk.mbbanner.common.c.d.2
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    String string;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b("BannerShowManager", th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) C16564d.this.f123895i, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    String string;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b("BannerShowManager", th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) C16564d.this.f123895i, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    String string;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b("BannerShowManager", th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) C16564d.this.f123895i, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }
            });
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C16494ak.m113019a(C16315c.m112030m().m111984c(), 6.0f), C16494ak.m113019a(C16315c.m112030m().m111984c(), 6.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            this.f123889c.addView(mBAdChoice, layoutParams);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m113358i() {
        AdSession adSession = this.f123878A;
        if (adSession != null) {
            adSession.finish();
            this.f123878A = null;
            C16489af.m112964a("omsdk", " adSession.finish() ");
        }
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ void m113362m(C16564d c16564d) {
        if (c16564d.f123894h != null) {
            MBBannerWebView mBBannerWebView = c16564d.f123895i;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (c16564d.f123894h.getVisibility() != 0) {
                c16564d.f123894h.setVisibility(0);
            }
            c16564d.f123909w = 2;
            if (c16564d.f123889c != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                c16564d.f123894h.setScaleType(ImageView.ScaleType.FIT_XY);
                if (c16564d.f123894h.getParent() == null) {
                    c16564d.f123889c.addView(c16564d.f123894h, layoutParams);
                }
                c16564d.m113348d(true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113365a() {
        LinkedHashMap<String, C16456c> linkedHashMapM112750b;
        m113358i();
        CampaignEx campaignEx = this.f123888b;
        String str = this.f123891e;
        if (campaignEx != null) {
            try {
                String strM113533a = C16622c.m113533a(campaignEx.getId());
                if (!TextUtils.isEmpty(strM113533a)) {
                    new C16465h(C16315c.m112030m().m111984c()).m112811b(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str, strM113533a, campaignEx.isBidCampaign());
                    C16622c.m113534b(campaignEx.getId());
                }
            } catch (Throwable th) {
                C16489af.m112967b("BannerReport", th.getMessage());
            }
        }
        if (this.f123887a != null) {
            this.f123887a = null;
        }
        MBBannerWebView mBBannerWebView = this.f123895i;
        if (mBBannerWebView != null) {
            mBBannerWebView.setWebViewListener(null);
        }
        if (this.f123886I != null) {
            this.f123886I = null;
        }
        ImageView imageView = this.f123896j;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.f123894h;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        MBBannerView mBBannerView = this.f123889c;
        if (mBBannerView != null) {
            mBBannerView.removeAllViews();
        }
        MBBannerWebView mBBannerWebView2 = this.f123895i;
        if (mBBannerWebView2 != null) {
            mBBannerWebView2.release();
        }
        C16570a c16570a = this.f123912z;
        if (c16570a != null) {
            c16570a.m113388a();
        }
        if (this.f123885H != null) {
            this.f123885H = null;
        }
        C16320b.m112084a().m112103c(this.f123891e);
        String str2 = this.f123891e;
        try {
            if (TextUtils.isEmpty(str2) || (linkedHashMapM112750b = C16457d.m112733a().m112750b()) == null || linkedHashMapM112750b.isEmpty()) {
                return;
            }
            Iterator<Map.Entry<String, C16456c>> it = linkedHashMapM112750b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, C16456c> next = it.next();
                if (next != null) {
                    C16456c value = next.getValue();
                    if (value.m112731s()) {
                        it.remove();
                    }
                    if (value.m112715i().equals(str2)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th2) {
            C16489af.m112967b("BannerReport", th2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113366a(int i3, int i4, int i5, int i6) {
        if (i3 == i5 && i4 == i6) {
            return;
        }
        MBBannerWebView mBBannerWebView = this.f123895i;
        C16489af.m112967b("BannerCallJS", "fireOnBannerViewSizeChange");
        try {
            C16620a.m113518a().m113522a(mBBannerWebView, i3, i4);
        } catch (Throwable th) {
            C16489af.m112968b("BannerCallJS", "fireOnBannerViewSizeChange", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo113326a(CampaignEx campaignEx, boolean z2, String str) {
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    /* JADX INFO: renamed from: a */
    public final void m113367a(CampaignUnit campaignUnit) {
        CampaignEx campaignEx;
        if (campaignUnit != null) {
            ArrayList<CampaignEx> ads = campaignUnit.getAds();
            this.f123907u = ads;
            if (ads == null || ads.size() <= 0) {
                campaignEx = null;
            } else {
                campaignEx = this.f123907u.get(0);
            }
        } else {
            campaignEx = null;
        }
        this.f123888b = campaignEx;
        if (campaignEx == null) {
            C16309b c16309b = new C16309b(880043);
            c16309b.m111953b(this.f123905s);
            m113332a(c16309b);
            return;
        }
        this.f123880C.removeCallbacks(this.f123881D);
        if (this.f123893g && this.f123896j == null) {
            ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
            this.f123896j = imageView;
            imageView.setBackgroundResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_banner_close", "drawable"));
            this.f123896j.setVisibility(8);
            this.f123896j.setContentDescription("closeButton");
        }
        this.f123900n = false;
        this.f123901o = false;
        this.f123890d = false;
        if (!TextUtils.isEmpty(this.f123888b.getBannerHtml()) || !TextUtils.isEmpty(this.f123888b.getBannerUrl())) {
            Object obj = this.f123891e;
            CampaignEx campaignEx2 = this.f123888b;
            if (campaignEx2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104159W, "2000067");
                    jSONObject.put("rid", campaignEx2.getRequestId());
                    jSONObject.put("rid_n", campaignEx2.getRequestIdNotice());
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx2.getId());
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, obj);
                    jSONObject.put(CampaignEx.JSON_KEY_HB, campaignEx2.isBidCampaign() ? 1 : 0);
                    HashMap<String, String> map = AbstractC16310a.f122711b;
                    if (map != null) {
                        String str = map.get(obj);
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put("u_stid", str);
                        }
                    }
                    C16457d.m112733a().m112748a(jSONObject);
                } catch (Throwable th) {
                    C16489af.m112967b("BannerReport", th.getMessage());
                }
            }
        }
        this.f123880C.postDelayed(this.f123881D, 15000L);
        if (m113344c()) {
            return;
        }
        if (!TextUtils.isEmpty(this.f123888b.getBannerHtml()) || !TextUtils.isEmpty(this.f123888b.getBannerUrl())) {
            m113336a(C16308a.m111939a(880048), 2);
        }
        m113346d();
    }

    /* JADX INFO: renamed from: a */
    public final void m113368a(String str) {
        this.f123905s = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m113369a(boolean z2) {
        this.f123893g = z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m113370a(boolean z2, int i3) {
        this.f123910x = i3;
        if (i3 == 0) {
            C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), this.f123891e);
            if (c16184kM111494d == null) {
                return;
            } else {
                z2 = c16184kM111494d.m111435f() == 1;
            }
        }
        this.f123893g = z2;
    }

    /* JADX INFO: renamed from: b */
    public final int m113371b() {
        return this.f123909w;
    }

    /* JADX INFO: renamed from: b */
    public final void m113372b(boolean z2) {
        this.f123898l = z2;
        m113349e();
    }

    /* JADX INFO: renamed from: c */
    public final void m113373c(boolean z2) {
        this.f123899m = z2;
        m113349e();
    }
}
