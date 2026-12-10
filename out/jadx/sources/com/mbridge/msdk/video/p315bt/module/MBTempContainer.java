package com.mbridge.msdk.video.p315bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.embedapplog.BuildConfig;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.C16471n;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16507e;
import com.mbridge.msdk.foundation.tools.C16521s;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.mraid.C16622c;
import com.mbridge.msdk.mbsignalcommon.mraid.C16623d;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17255a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17260f;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p334a.p335a.C17367a;
import com.mbridge.msdk.video.module.p334a.p335a.C17368b;
import com.mbridge.msdk.video.module.p334a.p335a.C17369c;
import com.mbridge.msdk.video.module.p334a.p335a.C17372f;
import com.mbridge.msdk.video.module.p334a.p335a.C17374h;
import com.mbridge.msdk.video.module.p334a.p335a.C17379m;
import com.mbridge.msdk.video.module.p334a.p335a.C17380n;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b;
import com.mbridge.msdk.video.p315bt.module.p318b.C17241c;
import com.mbridge.msdk.video.p315bt.module.p318b.C17242d;
import com.mbridge.msdk.video.p315bt.module.p318b.C17243e;
import com.mbridge.msdk.video.p315bt.module.p318b.C17244f;
import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.video.signal.p338a.AbstractC17387a;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MBTempContainer extends MBTempContainerDiff {

    /* JADX INFO: renamed from: x */
    private static final String f125816x = "MBTempContainer";

    /* JADX INFO: renamed from: A */
    private C17520a f125817A;

    /* JADX INFO: renamed from: B */
    private InterfaceC17246h f125818B;

    /* JADX INFO: renamed from: C */
    private InterfaceC17238b f125819C;

    /* JADX INFO: renamed from: D */
    private InterfaceC17255a f125820D;

    /* JADX INFO: renamed from: E */
    private int f125821E;

    /* JADX INFO: renamed from: F */
    private String f125822F;

    /* JADX INFO: renamed from: G */
    private C17503b f125823G;

    /* JADX INFO: renamed from: H */
    private int f125824H;

    /* JADX INFO: renamed from: I */
    private int f125825I;

    /* JADX INFO: renamed from: J */
    private boolean f125826J;

    /* JADX INFO: renamed from: K */
    private int f125827K;

    /* JADX INFO: renamed from: L */
    private int f125828L;

    /* JADX INFO: renamed from: M */
    private int f125829M;

    /* JADX INFO: renamed from: N */
    private int f125830N;

    /* JADX INFO: renamed from: O */
    private int f125831O;

    /* JADX INFO: renamed from: P */
    private String f125832P;

    /* JADX INFO: renamed from: Q */
    private String f125833Q;

    /* JADX INFO: renamed from: R */
    private List<CampaignEx> f125834R;

    /* JADX INFO: renamed from: S */
    private int f125835S;

    /* JADX INFO: renamed from: T */
    private C16456c f125836T;

    /* JADX INFO: renamed from: U */
    private LayoutInflater f125837U;

    /* JADX INFO: renamed from: V */
    private int f125838V;

    /* JADX INFO: renamed from: W */
    private int f125839W;

    /* JADX INFO: renamed from: a */
    protected boolean f125840a;

    /* JADX INFO: renamed from: aa */
    private View f125841aa;

    /* JADX INFO: renamed from: ab */
    private boolean f125842ab;

    /* JADX INFO: renamed from: ac */
    private boolean f125843ac;

    /* JADX INFO: renamed from: ad */
    private boolean f125844ad;

    /* JADX INFO: renamed from: ae */
    private boolean f125845ae;

    /* JADX INFO: renamed from: af */
    private boolean f125846af;

    /* JADX INFO: renamed from: ag */
    private boolean f125847ag;

    /* JADX INFO: renamed from: ah */
    private boolean f125848ah;

    /* JADX INFO: renamed from: ai */
    private boolean f125849ai;

    /* JADX INFO: renamed from: aj */
    private boolean f125850aj;

    /* JADX INFO: renamed from: ak */
    private boolean f125851ak;

    /* JADX INFO: renamed from: al */
    private C16623d f125852al;

    /* JADX INFO: renamed from: am */
    private AdSession f125853am;

    /* JADX INFO: renamed from: an */
    private MediaEvents f125854an;

    /* JADX INFO: renamed from: ao */
    private AdEvents f125855ao;

    /* JADX INFO: renamed from: ap */
    private Runnable f125856ap;

    /* JADX INFO: renamed from: aq */
    private boolean f125857aq;

    /* JADX INFO: renamed from: b */
    protected boolean f125858b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC17211a f125859c;

    /* JADX INFO: renamed from: d */
    protected WindVaneWebView f125860d;

    /* JADX INFO: renamed from: e */
    protected MBridgeContainerView f125861e;

    /* JADX INFO: renamed from: f */
    protected Handler f125862f;

    /* JADX INFO: renamed from: g */
    protected Runnable f125863g;

    /* JADX INFO: renamed from: h */
    protected Runnable f125864h;

    /* JADX INFO: renamed from: y */
    private View f125865y;

    /* JADX INFO: renamed from: z */
    private CampaignEx f125866z;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$a */
    public interface InterfaceC17211a {

        /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$a$a */
        /* JADX INFO: loaded from: classes9.dex */
        public static class a implements InterfaceC17211a {

            /* JADX INFO: renamed from: a */
            private boolean f125877a = false;

            @Override // com.mbridge.msdk.video.p315bt.module.MBTempContainer.InterfaceC17211a
            /* JADX INFO: renamed from: a */
            public void mo115022a(String str) {
                C16489af.m112967b("ActivityErrorListener", str);
                this.f125877a = true;
            }

            @Override // com.mbridge.msdk.video.p315bt.module.MBTempContainer.InterfaceC17211a
            /* JADX INFO: renamed from: a */
            public final void mo115023a(boolean z2) {
                this.f125877a = z2;
            }
        }

        /* JADX INFO: renamed from: a */
        void mo115022a(String str);

        /* JADX INFO: renamed from: a */
        void mo115023a(boolean z2);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C17212b extends AppletSchemeCallBack {

        /* JADX INFO: renamed from: a */
        private CampaignEx f125878a;

        public C17212b(CampaignEx campaignEx) {
            this.f125878a = campaignEx;
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestFailed(int i3, String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(MBTempContainer.f125816x, "request wx scheme failed: errorCode: " + i3 + " errorMessage: " + str);
            }
            try {
                CampaignEx campaignEx = this.f125878a;
                if (campaignEx != null) {
                    campaignEx.setClickURL(str2);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b(MBTempContainer.f125816x, e3.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestStart() {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(MBTempContainer.f125816x, "start request wx scheme");
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        protected final void onRequestSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a(MBTempContainer.f125816x, "request wx scheme success");
            }
            try {
                CampaignEx campaignEx = this.f125878a;
                if (campaignEx != null) {
                    campaignEx.setDeepLinkUrl(str);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b(MBTempContainer.f125816x, e3.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$c */
    /* JADX INFO: loaded from: classes4.dex */
    private final class C17213c extends C17367a {
        public C17213c(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
        @Override // com.mbridge.msdk.video.module.p334a.p335a.C17367a, com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
        /* JADX INFO: renamed from: a */
        public final void mo115024a(int i3, Object obj) {
            if (C16299b.m111872a()) {
                MBTempContainer.this.setChinaJsCommonContext();
            }
            if (i3 == 108) {
                if (C16299b.m111872a()) {
                    MBTempContainer mBTempContainer = MBTempContainer.this;
                    mBTempContainer.setChinaCallBackStatus(mBTempContainer.f125860d);
                }
                MBTempContainer.this.getJSCommon().mo115521a(new AbstractC17387a.b(MBTempContainer.this.getJSCommon(), new C17215e()));
                MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
            } else if (i3 == 113) {
                MBTempContainer.this.f125818B.mo114088a(true, ((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
            } else if (i3 == 117) {
                MBridgeVideoView mBridgeVideoView = MBTempContainer.this.mbridgeVideoView;
                if (mBridgeVideoView != null) {
                    mBridgeVideoView.setVisible(4);
                }
                MBTempContainer.this.f125849ai = true;
                MBTempContainer.this.f125818B.mo114089b(((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
            } else if (i3 == 126 || i3 == 128) {
                MBTempContainer.this.f125818B.mo114088a(false, ((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
            } else if (i3 != 131) {
                switch (i3) {
                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                    case 104:
                        MBTempContainer.m115010r(MBTempContainer.this);
                        break;
                    case 105:
                        if (C16299b.m111872a()) {
                            MBTempContainer.this.setChinaCTACallBack();
                        }
                        MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                        break;
                    case 106:
                        if (!C16299b.m111872a()) {
                            MBTempContainer.this.f125818B.mo114088a(true, ((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
                        } else {
                            MBTempContainer mBTempContainer2 = MBTempContainer.this;
                            mBTempContainer2.setChinaBrowserCallBack(mBTempContainer2.f125819C, MBTempContainer.this.f125822F, MBTempContainer.this.f125818B, MBTempContainer.this.f125866z);
                            if (((AbstractJSContainer) MBTempContainer.this).f127015i != null && MBTempContainer.this.f125866z != null) {
                                MBTempContainer.m115010r(MBTempContainer.this);
                            }
                        }
                        break;
                }
            } else {
                MBTempContainer.this.f125818B.mo114088a(true, ((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
            }
            super.mo115024a(i3, obj);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$d */
    private final class C17214d extends C17372f {
        private C17214d() {
        }

        @Override // com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
        /* JADX INFO: renamed from: a */
        public final void mo115024a(int i3, Object obj) {
            super.mo115024a(i3, obj);
            try {
                String string = obj instanceof JSONObject ? obj.toString() : (String) obj;
                if (((AbstractJSContainer) MBTempContainer.this).f127023q && !TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    int iOptInt = jSONObject.optInt("type");
                    int iOptInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    if (iOptInt == 2) {
                        MBTempContainer.this.f125824H = C16393a.f123056D;
                    } else if (iOptInt != 3) {
                        MBTempContainer.this.f125824H = C16393a.f123058F;
                    } else {
                        MBTempContainer.this.f125824H = C16393a.f123057E;
                    }
                    MBTempContainer.this.f125825I = iOptInt2;
                }
            } catch (Exception unused) {
                C16489af.m112967b("NotifyListener", "PlayableResultListener ERROR");
            }
            if (i3 == 120) {
                MBTempContainer.this.f125818B.mo114089b(((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
            }
            if (i3 == 131) {
                MBTempContainer.this.getJSCommon().click(4, obj != null ? obj.toString() : "");
                return;
            }
            if (i3 == 126) {
                MBTempContainer.this.f125818B.mo114088a(false, ((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
                return;
            }
            if (i3 == 127) {
                MBTempContainer.this.f125843ac = true;
                MBTempContainer.this.f125818B.mo114083a(MBTempContainer.this.f125836T);
                MBTempContainer.this.f125818B.mo114089b(((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
                MBTempContainer.this.getJSContainerModule().showEndcard(100);
                return;
            }
            switch (i3) {
                case 100:
                    MBTempContainer.this.f125850aj = true;
                    MBTempContainer mBTempContainer = MBTempContainer.this;
                    mBTempContainer.f125862f.postDelayed(mBTempContainer.f125856ap, 250L);
                    MBTempContainer.this.f125818B.mo114083a(MBTempContainer.this.f125836T);
                    break;
                case 101:
                case 102:
                    MBTempContainer.this.getJSCommon().mo115531d();
                    break;
                case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                    MBTempContainer.this.f125843ac = true;
                    if (!MBTempContainer.this.f125866z.isMraid()) {
                        MBTempContainer.this.getJSCommon().mo115531d();
                    } else {
                        MBTempContainer.m115010r(MBTempContainer.this);
                    }
                    break;
                case 104:
                    MBTempContainer.m115010r(MBTempContainer.this);
                    break;
                case 105:
                    if (C16299b.m111872a()) {
                        MBTempContainer.this.setChinaCTACallBack();
                    }
                    MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$e */
    /* JADX INFO: loaded from: classes3.dex */
    private class C17215e extends AbstractC17387a.a {
        private C17215e() {
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115025a() {
            super.mo115025a();
            MBTempContainer.this.receiveSuccess();
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115026a(int i3, String str) {
            super.mo115026a(i3, str);
            MBTempContainer.this.defaultLoad(i3, str);
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115027a(boolean z2) {
            if (MBTempContainer.this.f125854an != null) {
                try {
                    MBTempContainer.this.f125854an.adUserInteraction(InteractionType.CLICK);
                    C16489af.m112964a("omsdk", "mbtc adUserInteraction click");
                } catch (Exception e3) {
                    C16489af.m112967b("omsdk", e3.getMessage());
                }
            }
            super.mo115027a(z2);
            MBTempContainer.this.f125818B.mo114088a(z2, ((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: b */
        public final void mo115028b() {
            super.mo115028b();
            MBTempContainer mBTempContainer = MBTempContainer.this;
            Handler handler = mBTempContainer.f125862f;
            if (handler != null) {
                handler.removeCallbacks(mBTempContainer.f125863g);
            }
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            MBTempContainer.this.f125847ag = true;
            MBTempContainer.m114969R(MBTempContainer.this);
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String strOptString = new JSONObject(MBTempContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && strOptString.equals(BuildConfig.VERSION_NAME) && ((AbstractJSContainer) MBTempContainer.this).f127015i != null) {
                        if (((AbstractJSContainer) MBTempContainer.this).f127028v) {
                            MBTempContainer.m115010r(MBTempContainer.this);
                        } else {
                            ((AbstractJSContainer) MBTempContainer.this).f127015i.finish();
                        }
                    }
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
            if (MBTempContainer.this.f125857aq) {
                MBTempContainer.this.onResume();
            }
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MBTempContainer.m114969R(MBTempContainer.this);
            MBTempContainer.this.f125847ag = true;
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MBTempContainer.m114967P(MBTempContainer.this);
            if (MBTempContainer.this.f125857aq) {
                MBTempContainer.this.onPause();
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBTempContainer$f */
    /* JADX INFO: loaded from: classes14.dex */
    private final class C17216f extends C17372f {
        private C17216f() {
        }

        @Override // com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
        /* JADX INFO: renamed from: a */
        public final void mo115024a(int i3, Object obj) {
            super.mo115024a(i3, obj);
            if (((AbstractJSContainer) MBTempContainer.this).f127023q) {
                try {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (!TextUtils.isEmpty(str)) {
                            JSONObject jSONObject = new JSONObject(str);
                            MBTempContainer.this.f125824H = jSONObject.getInt("Alert_window_status");
                            MBTempContainer.this.f125825I = jSONObject.getInt("complete_info");
                        }
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("NotifyListener", e3.getMessage());
                }
            }
            if (i3 != 2) {
                if (i3 == 121) {
                    MBTempContainer.this.f125843ac = true;
                    MBTempContainer.this.f125818B.mo114086a(((AbstractJSContainer) MBTempContainer.this).f127017k, ((AbstractJSContainer) MBTempContainer.this).f127016j);
                    MBTempContainer.this.f125848ah = false;
                    return;
                }
                if (i3 == 16) {
                    if (C16299b.m111872a()) {
                        MBTempContainer.m115010r(MBTempContainer.this);
                        return;
                    } else {
                        MBTempContainer.this.getJSCommon().mo115531d();
                        return;
                    }
                }
                if (i3 == 17) {
                    MBTempContainer.this.f125843ac = true;
                    MBridgeContainerView mBridgeContainerView = MBTempContainer.this.f125861e;
                    if (mBridgeContainerView != null) {
                        mBridgeContainerView.setRewardStatus(true);
                        return;
                    }
                    return;
                }
                switch (i3) {
                    case 10:
                        MBTempContainer.this.f125848ah = true;
                        if (MBTempContainer.this.f125866z != null && !C16491ah.m112977a().m112988a("i_l_s_t_r_i", false)) {
                            MBTempContainer.m114982b(MBTempContainer.this);
                            if (!MBTempContainer.this.f125866z.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).f127028v || MBTempContainer.this.f125866z.isCampaignIsFiltered()) {
                                MBTempContainer.this.f125818B.mo114083a(MBTempContainer.this.f125836T);
                            }
                            C17244f.m115097a(MBTempContainer.this.getContext(), MBTempContainer.this.f125866z, ((AbstractJSContainer) MBTempContainer.this).f127016j, MBTempContainer.this.f125821E);
                            break;
                        }
                        break;
                }
            }
            if (i3 == 12) {
                String string = "Play error but has no message.";
                try {
                    if (obj instanceof String) {
                        string = obj.toString();
                    }
                } catch (Throwable th) {
                    C16489af.m112967b("NotifyListener", th.getMessage());
                }
                C17244f.m115098a(MBTempContainer.this.getContext(), MBTempContainer.this.f125866z, ((AbstractJSContainer) MBTempContainer.this).f127016j, string, MBTempContainer.this.f125821E);
                if (!MBTempContainer.this.f125848ah) {
                    if (((AbstractJSContainer) MBTempContainer.this).f127018l.m115813C() == 0) {
                        MBTempContainer.this.f125818B.mo114084a(MBTempContainer.this.f125836T, "play error");
                        MBTempContainer.this.f125848ah = false;
                        MBTempContainer.m115010r(MBTempContainer.this);
                        return;
                    } else {
                        MBTempContainer.m114982b(MBTempContainer.this);
                        if (MBTempContainer.this.f125866z == null || !MBTempContainer.this.f125866z.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).f127028v || MBTempContainer.this.f125866z.isCampaignIsFiltered()) {
                            MBTempContainer.this.f125818B.mo114083a(MBTempContainer.this.f125836T);
                        }
                    }
                }
            }
            MBTempContainer.this.getJSVideoModule().videoOperate(i3 == 2 ? 6 : 3);
            MBTempContainer.this.f125848ah = false;
            if (MBTempContainer.this.f125854an == null || i3 != 2) {
                return;
            }
            C16489af.m112967b("omsdk", "mbtc skip");
            try {
                MBTempContainer.this.f125854an.skipped();
            } catch (Exception e4) {
                C16489af.m112964a("omsdk", e4.getMessage());
            }
        }
    }

    public MBTempContainer(Context context) {
        super(context);
        this.f125821E = 1;
        this.f125822F = "";
        this.f125824H = C16393a.f123058F;
        this.f125826J = false;
        this.f125832P = "";
        this.f125834R = new ArrayList();
        this.f125835S = 0;
        this.f125840a = false;
        this.f125858b = false;
        this.f125859c = new InterfaceC17211a.a();
        this.f125862f = new Handler();
        this.f125838V = 0;
        this.f125839W = 0;
        this.f125863g = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo115558h() == 0) {
                    MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
                } else {
                    MBTempContainer.this.f125838V = -3;
                }
            }
        };
        this.f125864h = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo115558h() == 0) {
                    MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
                } else {
                    MBTempContainer.this.f125838V = -4;
                }
            }
        };
        this.f125842ab = false;
        this.f125843ac = false;
        this.f125844ad = false;
        this.f125846af = false;
        this.f125847ag = false;
        this.f125848ah = false;
        this.f125849ai = false;
        this.f125850aj = false;
        this.f125851ak = false;
        this.f125853am = null;
        this.f125854an = null;
        this.f125855ao = null;
        this.f125856ap = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.6
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.f125841aa != null) {
                    MBTempContainer.this.f125841aa.setVisibility(8);
                }
            }
        };
        this.f125857aq = false;
        init(context);
    }

    public MBTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f125821E = 1;
        this.f125822F = "";
        this.f125824H = C16393a.f123058F;
        this.f125826J = false;
        this.f125832P = "";
        this.f125834R = new ArrayList();
        this.f125835S = 0;
        this.f125840a = false;
        this.f125858b = false;
        this.f125859c = new InterfaceC17211a.a();
        this.f125862f = new Handler();
        this.f125838V = 0;
        this.f125839W = 0;
        this.f125863g = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo115558h() == 0) {
                    MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
                } else {
                    MBTempContainer.this.f125838V = -3;
                }
            }
        };
        this.f125864h = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.getActivityProxy().mo115558h() == 0) {
                    MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
                } else {
                    MBTempContainer.this.f125838V = -4;
                }
            }
        };
        this.f125842ab = false;
        this.f125843ac = false;
        this.f125844ad = false;
        this.f125846af = false;
        this.f125847ag = false;
        this.f125848ah = false;
        this.f125849ai = false;
        this.f125850aj = false;
        this.f125851ak = false;
        this.f125853am = null;
        this.f125854an = null;
        this.f125855ao = null;
        this.f125856ap = new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.6
            @Override // java.lang.Runnable
            public final void run() {
                if (MBTempContainer.this.f125841aa != null) {
                    MBTempContainer.this.f125841aa.setVisibility(8);
                }
            }
        };
        this.f125857aq = false;
        init(context);
    }

    /* JADX INFO: renamed from: P */
    static /* synthetic */ void m114967P(MBTempContainer mBTempContainer) {
        if (mBTempContainer.isLoadSuccess()) {
            mBTempContainer.f127015i.runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.10
                @Override // java.lang.Runnable
                public final void run() {
                    MBTempContainer.this.f125841aa.setBackgroundColor(0);
                    MBTempContainer.this.f125841aa.setVisibility(0);
                    MBTempContainer.this.f125841aa.bringToFront();
                }
            });
        }
    }

    /* JADX INFO: renamed from: R */
    static /* synthetic */ void m114969R(MBTempContainer mBTempContainer) {
        if (mBTempContainer.isLoadSuccess()) {
            mBTempContainer.f127015i.runOnUiThread(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.2
                @Override // java.lang.Runnable
                public final void run() {
                    MBTempContainer.this.f125841aa.setVisibility(8);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private int m114975a(int i3, int i4) {
        List<CampaignEx> list;
        if (i3 < 0 || (list = this.f125834R) == null || list.size() == 0 || i4 <= 1) {
            return i3;
        }
        int videoLength = 0;
        for (int i5 = 0; i5 < i4 - 1; i5++) {
            if (this.f125834R.get(i5) != null) {
                videoLength += this.f125834R.get(i5).getVideoLength();
            }
        }
        if (i3 > videoLength) {
            return i3 - videoLength;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private void m114979a(int i3, String str) {
        try {
            C16390n c16390n = new C16390n();
            c16390n.m112418a("2000037");
            c16390n.m112458r("code=" + i3 + ",desc=" + str);
            CampaignEx campaignEx = this.f125866z;
            c16390n.m112456q((campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? "" : this.f125866z.getRewardTemplateMode().m112255e());
            c16390n.m112426c(this.f127016j);
            CampaignEx campaignEx2 = this.f125866z;
            c16390n.m112432e(campaignEx2 != null ? campaignEx2.getId() : "");
            CampaignEx campaignEx3 = this.f125866z;
            if (campaignEx3 != null && !TextUtils.isEmpty(campaignEx3.getRequestId())) {
                c16390n.m112434f(this.f125866z.getRequestId());
            }
            CampaignEx campaignEx4 = this.f125866z;
            if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getRequestIdNotice())) {
                c16390n.m112436g(this.f125866z.getRequestIdNotice());
            }
            int iM112914m = C16485ab.m112914m(getContext());
            c16390n.m112417a(iM112914m);
            c16390n.m112444k(C16485ab.m112890a(getContext(), iM112914m));
            C16471n.m112849b(c16390n);
        } catch (Throwable th) {
            C16489af.m112968b(f125816x, th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m114982b(MBTempContainer mBTempContainer) {
        try {
            C16458e c16458e = new C16458e();
            MBridgeVideoView mBridgeVideoView = mBTempContainer.mbridgeVideoView;
            if (mBridgeVideoView == null || mBridgeVideoView.notifyListener == null) {
                c16458e.m112758a("notify_listener", 0);
            } else {
                c16458e.m112758a("notify_listener", 1);
                InterfaceC17366a interfaceC17366a = mBTempContainer.mbridgeVideoView.notifyListener;
                if (interfaceC17366a instanceof C17380n) {
                    c16458e.m112758a("listener_type", 1);
                } else if (interfaceC17366a instanceof C17379m) {
                    c16458e.m112758a("listener_type", 2);
                } else {
                    c16458e.m112758a("listener_type", 3);
                }
            }
            C16456c c16456c = mBTempContainer.f125836T;
            if (c16456c != null) {
                c16456c.m112686a("2000130", c16458e);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private int m114984c() {
        C17397k c17397kM115699b = m115699b(this.f125866z);
        if (c17397kM115699b != null) {
            return c17397kM115699b.m115545m();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private boolean m114989d() {
        C17397k c17397kM115699b = m115699b(this.f125866z);
        if (c17397kM115699b != null) {
            return c17397kM115699b.m115548p();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m114992e() {
        if (this.mbridgeVideoView == null) {
            return false;
        }
        if (C16299b.m111872a()) {
            return this.mbridgeVideoView.isShowingAlertView() || checkChinaShowingAlertViewState() || this.mbridgeVideoView.isRewardPopViewShowing();
        }
        return this.mbridgeVideoView.isShowingAlertView() || this.mbridgeVideoView.isRewardPopViewShowing();
    }

    /* JADX INFO: renamed from: f */
    private void m114995f() {
        C16465h c16465h = new C16465h(getContext());
        CampaignEx campaignEx = this.f125866z;
        if (campaignEx != null) {
            c16465h.m112811b(campaignEx.getRequestId(), this.f125866z.getRequestIdNotice(), this.f125866z.getId(), this.f127016j, C16622c.m113533a(this.f125866z.getId()), this.f125866z.isBidCampaign());
            C16622c.m113534b(this.f125866z.getId());
            this.f125845ae = true;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m114997g() {
        AdSession adSession = this.f125853am;
        if (adSession != null) {
            try {
                MBridgeContainerView mBridgeContainerView = this.f125861e;
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                adSession.addFriendlyObstruction(mBridgeContainerView, friendlyObstructionPurpose, null);
                View view = this.f125841aa;
                if (view != null) {
                    this.f125853am.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
                }
                WindVaneWebView windVaneWebView = this.f125860d;
                if (windVaneWebView != null) {
                    this.f125853am.addFriendlyObstruction(windVaneWebView, friendlyObstructionPurpose, null);
                }
                this.mbridgeVideoView.setVideoEvents(this.f125854an);
                this.f125853am.start();
                if (this.f125855ao != null) {
                    VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    C16489af.m112964a("omsdk", "bt:   adEvents.loaded");
                    this.f125855ao.loaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
                    this.f125855ao.impressionOccurred();
                }
            } catch (Exception e3) {
                C16489af.m112964a("omsdk", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private int m114998h() {
        try {
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            if (c17517aM115791b == null) {
                C17518b.m115780a().m115795c();
            }
            if (c17517aM115791b != null) {
                return (int) c17517aM115791b.m115776h();
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 5;
        }
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ void m114999h(MBTempContainer mBTempContainer) {
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("temp_container", mBTempContainer.getWidth() + "x" + mBTempContainer.getHeight());
            if (mBTempContainer.f125860d != null) {
                c16458e.m112758a("web_view", mBTempContainer.f125860d.getWidth() + "x" + mBTempContainer.f125860d.getHeight());
            }
            if (mBTempContainer.mbridgeVideoView != null) {
                c16458e.m112758a("mbridge_video_view", mBTempContainer.mbridgeVideoView.getWidth() + "x" + mBTempContainer.mbridgeVideoView.getHeight());
                if (mBTempContainer.mbridgeVideoView.mPlayerView != null) {
                    c16458e.m112758a("player_view", mBTempContainer.mbridgeVideoView.mPlayerView.getWidth() + "x" + mBTempContainer.mbridgeVideoView.mPlayerView.getHeight());
                }
            }
            C16456c c16456c = mBTempContainer.f125836T;
            if (c16456c != null) {
                c16456c.m112686a("2000136", c16458e);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private int m115000i() {
        CampaignEx campaignEx = this.f125866z;
        if (campaignEx == null) {
            return 1;
        }
        boolean zM113039a = C16494ak.m113039a(MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE, campaignEx.getendcard_url());
        int iM113053c = C16494ak.m113053c(this.f125866z.getendcard_url(), MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE);
        if (!zM113039a || iM113053c < 0) {
            return this.f125866z.getCbd() > -2 ? this.f125866z.getCbd() : this.f127018l.m115852p();
        }
        return iM113053c;
    }

    /* JADX INFO: renamed from: r */
    static /* synthetic */ void m115010r(MBTempContainer mBTempContainer) {
        int i3;
        try {
            InterfaceC17238b interfaceC17238b = mBTempContainer.f125819C;
            if (interfaceC17238b == null) {
                Activity activity = mBTempContainer.f127015i;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (mBTempContainer.f127023q && ((i3 = mBTempContainer.f127025s) == C16393a.f123060H || i3 == C16393a.f123061I)) {
                boolean z2 = true;
                if (mBTempContainer.f125825I != 1) {
                    z2 = false;
                }
                interfaceC17238b.mo115063a(z2, mBTempContainer.f125824H);
            }
            mBTempContainer.f125819C.mo115062a(mBTempContainer.f125822F, mBTempContainer.f125843ac, mBTempContainer.f127020n);
        } catch (Exception unused) {
            Activity activity2 = mBTempContainer.f127015i;
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    /* JADX INFO: renamed from: a */
    protected final void mo115019a(String str) {
        InterfaceC17246h interfaceC17246h = this.f125818B;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114084a(this.f125836T, str);
        }
        super.mo115019a(str);
    }

    public boolean canBackPress() {
        MBridgeContainerView mBridgeContainerView = this.f125861e;
        return mBridgeContainerView == null || mBridgeContainerView.canBackPress();
    }

    public void defaultLoad(int i3, String str) {
        int i4;
        superDefaultLoad(i3, str);
        CampaignEx campaignEx = this.f125866z;
        if (campaignEx != null && !campaignEx.isDynamicView()) {
            this.f125866z.setTemplateRenderSucc(false);
        }
        if (!isLoadSuccess()) {
            m114979a(i3, str);
            Activity activity = this.f127015i;
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (this.f125866z.getPlayable_ads_without_video() == 2) {
            this.f125861e.setCampaign(this.f125866z);
            this.f125861e.addOrderViewData(this.f125834R);
            this.f125861e.setUnitID(this.f127016j);
            this.f125861e.setCloseDelayTime(m115000i());
            this.f125861e.setPlayCloseBtnTm(this.f127018l.m115836h());
            this.f125861e.setNotifyListener(new C17374h(this.f125866z, this.f125817A, this.f127020n, m115700b(), this.f127016j, new C17214d(), this.f127018l.m115870y(), this.f127028v));
            this.f125861e.preLoadData(this.f125823G);
            this.f125861e.showPlayableView();
        } else {
            m114979a(i3, str);
            this.f125841aa.setVisibility(8);
            loadModuleDatas();
            int iM115832f = this.f127018l.m115832f();
            int iM114984c = m114984c();
            int i5 = iM114984c != 0 ? iM114984c : iM115832f;
            CampaignEx campaignEx2 = this.f125866z;
            if (campaignEx2 != null && campaignEx2.isDynamicView()) {
                this.mbridgeVideoView.setContainerViewOnNotifyListener(new C17213c(this.f127015i, this.f125866z));
            }
            CampaignEx campaignEx3 = this.f125866z;
            int iM115830e = (campaignEx3 == null || campaignEx3.getVst() <= -2) ? this.f127018l.m115830e() : this.f125866z.getVst();
            CampaignEx campaignEx4 = this.f125866z;
            if (campaignEx4 != null && campaignEx4.getDynamicTempCode() == 5 && (i4 = this.f125821E) > 1) {
                iM115830e = m114975a(iM115830e, i4);
                this.f125866z.setVst(iM115830e);
            }
            int i6 = iM115830e;
            this.mbridgeVideoView.setVideoSkipTime(i6);
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            mBridgeVideoView.setNotifyListener(new C17379m(mBridgeVideoView, this.f125861e, this.f125866z, this.f127020n, this.f125817A, m115700b(), this.f127016j, i5, i6, new C17216f(), this.f127018l.m115870y(), this.f127028v, this.f127018l.m115813C()));
            this.mbridgeVideoView.setAdSession(this.f125853am);
            this.mbridgeVideoView.setVideoEvents(this.f125854an);
            this.mbridgeVideoView.defaultShow();
            MBridgeContainerView mBridgeContainerView = this.f125861e;
            mBridgeContainerView.setNotifyListener(new C17368b(this.mbridgeVideoView, mBridgeContainerView, this.f125866z, this.f127020n, this.f125817A, m115700b(), this.f127016j, new C17213c(this.f127015i, this.f125866z), this.f127018l.m115870y(), this.f127028v));
            this.f125861e.defaultShow();
        }
        m114997g();
    }

    public int findID(String str) {
        return C16526x.m113181a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return C16526x.m113181a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public MBridgeContainerView findMBridgeContainerView() {
        return (MBridgeContainerView) findViewById(findID("mbridge_video_templete_container"));
    }

    public MBridgeVideoView findMBridgeVideoView() {
        return (MBridgeVideoView) findViewById(findID("mbridge_video_templete_videoview"));
    }

    public WindVaneWebView findWindVaneWebView() {
        try {
            if (!this.f127028v) {
                C17509a.a aVarM115704a = this.f127023q ? C17509a.m115704a(287, this.f125866z) : C17509a.m115704a(94, this.f125866z);
                if (aVarM115704a == null || !aVarM115704a.m115720c()) {
                    return null;
                }
                if (this.f127023q) {
                    C17509a.m115709b(287, this.f125866z);
                } else {
                    C17509a.m115709b(94, this.f125866z);
                }
                WindVaneWebView windVaneWebViewM115715a = aVarM115704a.m115715a();
                if (this.f125846af) {
                    windVaneWebViewM115715a.setWebViewTransparent();
                }
                return windVaneWebViewM115715a;
            }
            CampaignEx campaignEx = this.f125866z;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
                return null;
            }
            C17509a.a aVarM115705a = C17509a.m115705a(this.f127016j + "_" + this.f125866z.getId() + "_" + this.f125866z.getRequestId() + "_" + this.f125866z.getRewardTemplateMode().m112255e());
            if (aVarM115705a != null) {
                return aVarM115705a.m115715a();
            }
            return null;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e3.printStackTrace();
            return null;
        }
    }

    public AdEvents getAdEvents() {
        return this.f125855ao;
    }

    public AdSession getAdSession() {
        return this.f125853am;
    }

    public CampaignEx getCampaign() {
        return this.f125866z;
    }

    public String getInstanceId() {
        return this.f125822F;
    }

    public int getLayoutID() {
        return findLayout(this.f125846af ? "mbridge_reward_activity_video_templete_transparent" : "mbridge_reward_activity_video_templete");
    }

    public MediaEvents getVideoEvents() {
        return this.f125854an;
    }

    public void init(Context context) {
        this.f125837U = LayoutInflater.from(context);
    }

    public boolean initViews() {
        View viewFindViewById = findViewById(findID("mbridge_video_templete_progressbar"));
        this.f125841aa = viewFindViewById;
        return viewFindViewById != null;
    }

    public boolean isLoadSuccess() {
        return this.f125858b;
    }

    public void loadModuleDatas() {
        int i3;
        int i4;
        C17397k c17397kM115699b = m115699b(this.f125866z);
        int iM115546n = c17397kM115699b != null ? c17397kM115699b.m115546n() : 0;
        if (iM115546n != 0) {
            this.f127022p = iM115546n;
        }
        int iM115832f = this.f127018l.m115832f();
        int iM114984c = m114984c();
        int i5 = iM114984c != 0 ? iM114984c : iM115832f;
        this.mbridgeVideoView.setSoundState(this.f127022p);
        this.mbridgeVideoView.setCampaign(this.f125866z);
        this.mbridgeVideoView.setPlayURL(this.f125817A.m115945t());
        CampaignEx campaignEx = this.f125866z;
        int iM115830e = (campaignEx == null || campaignEx.getVst() <= -2) ? this.f127018l.m115830e() : this.f125866z.getVst();
        CampaignEx campaignEx2 = this.f125866z;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (i4 = this.f125821E) > 1) {
            iM115830e = m114975a(iM115830e, i4);
            this.f125866z.setVst(iM115830e);
        }
        this.mbridgeVideoView.setVideoSkipTime(iM115830e);
        this.mbridgeVideoView.setCloseAlert(this.f127018l.m115838i());
        this.mbridgeVideoView.setBufferTimeout(m114998h());
        int i6 = iM115830e;
        this.mbridgeVideoView.setNotifyListener(new C17380n(this.f125823G, this.f125866z, this.f127020n, this.f125817A, m115700b(), this.f127016j, i5, iM115830e, new C17216f(), this.f127018l.m115870y(), this.f127028v, this.f127018l.m115813C()));
        this.mbridgeVideoView.setShowingTransparent(this.f125846af);
        this.mbridgeVideoView.setAdSession(this.f125853am);
        if (this.f127023q && ((i3 = this.f127025s) == C16393a.f123060H || i3 == C16393a.f123061I)) {
            this.mbridgeVideoView.setIVRewardEnable(i3, this.f127026t, this.f127027u);
            this.mbridgeVideoView.setDialogRole(getJSCommon() != null ? getJSCommon().mo115539h() : 1);
        }
        this.f125861e.setCampaign(this.f125866z);
        this.f125861e.addOrderViewData(this.f125834R);
        this.f125861e.setUnitID(this.f127016j);
        this.f125861e.setCloseDelayTime(m115000i());
        this.f125861e.setPlayCloseBtnTm(this.f127018l.m115836h());
        this.f125861e.setVideoInteractiveType(this.f127018l.m115834g());
        this.f125861e.setEndscreenType(this.f127018l.m115854q());
        this.f125861e.setVideoSkipTime(i6);
        this.f125861e.setShowingTransparent(this.f125846af);
        this.f125861e.setJSFactory(this.f125823G);
        if (this.f125866z.getPlayable_ads_without_video() == 2) {
            this.f125861e.setNotifyListener(new C17374h(this.f125866z, this.f125817A, this.f127020n, m115700b(), this.f127016j, new C17214d(), this.f127018l.m115870y(), this.f127028v));
            this.f125861e.preLoadData(this.f125823G);
            this.f125861e.showPlayableView();
        } else {
            this.f125861e.setNotifyListener(new C17369c(this.f125823G, this.f125866z, this.f127020n, this.f125817A, m115700b(), this.f127016j, new C17213c(this.f127015i, this.f125866z), this.f127018l.m115870y(), this.f127028v));
            this.f125861e.preLoadData(this.f125823G);
            this.mbridgeVideoView.preLoadData(this.f125823G);
        }
        if (this.f125846af) {
            this.f125861e.setMBridgeClickMiniCardViewTransparent();
        }
    }

    public void onBackPressed() {
        MBridgeContainerView mBridgeContainerView;
        MBridgeContainerView mBridgeContainerView2;
        MBridgeVideoView mBridgeVideoView;
        MBridgeVideoView mBridgeVideoView2;
        if (this.f125846af && (mBridgeVideoView2 = this.mbridgeVideoView) != null) {
            mBridgeVideoView2.notifyVideoClose();
            return;
        }
        CampaignEx campaignEx = this.f125866z;
        if (((campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f125866z.getRewardTemplateMode().m112256f() == 5002010) || this.f125848ah) && (mBridgeVideoView = this.mbridgeVideoView) != null) {
            if (!mBridgeVideoView.isMiniCardShowing()) {
                this.mbridgeVideoView.onBackPress();
                return;
            }
            MBridgeContainerView mBridgeContainerView3 = this.f125861e;
            if (mBridgeContainerView3 != null) {
                mBridgeContainerView3.onMiniEndcardBackPress();
                return;
            }
            return;
        }
        if (this.f125850aj && (mBridgeContainerView2 = this.f125861e) != null) {
            mBridgeContainerView2.onPlayableBackPress();
            return;
        }
        if (this.f125849ai && (mBridgeContainerView = this.f125861e) != null) {
            mBridgeContainerView.onEndcardBackPress();
        }
        if (getJSCommon().mo115528b()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().mo115557g();
                return;
            }
            return;
        }
        if (!canBackPress()) {
            C16489af.m112964a(f125816x, "onBackPressed can't excute");
            return;
        }
        Activity activity = this.f127015i;
        if (activity == null || this.f127028v || this.f125851ak) {
            return;
        }
        this.f125851ak = true;
        activity.onBackPressed();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate() {
        ViewGroup viewGroup;
        int iM113066f;
        int iM113064e;
        List<CampaignEx> list;
        AppletsModel appletsModel;
        if (this.f127018l == null) {
            this.f127018l = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f127016j, this.f127023q);
        }
        try {
            if (this.f125866z != null) {
                try {
                    appletsModel = AppletModelManager.getInstance().get(this.f125866z);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                    appletsModel = null;
                }
                if (appletsModel != null) {
                    try {
                        if (appletsModel.can(0)) {
                            appletsModel.setUserClick(false);
                            appletsModel.requestWxAppletsScheme(0, new C17212b(this.f125866z));
                        }
                    } catch (Exception e4) {
                        appletsModel.clearRequestState();
                        if (MBridgeConstans.DEBUG) {
                            e4.printStackTrace();
                        }
                    }
                }
            }
        } catch (Exception e5) {
            if (MBridgeConstans.DEBUG) {
                e5.printStackTrace();
            }
        }
        this.f125851ak = false;
        try {
            if (this.f127028v) {
                CampaignEx campaignEx = this.f125866z;
                if (campaignEx == null || !campaignEx.isDynamicView()) {
                    this.f125818B = new C17241c(this.f125819C, this.f125822F);
                } else {
                    this.f125818B = new C17242d(getContext(), this.f127023q, this.f127018l, this.f125866z, this.f125818B, m115700b(), this.f127016j);
                }
            } else {
                this.f125818B = new C17242d(getContext(), this.f127023q, this.f127018l, this.f125866z, this.f125818B, m115700b(), this.f127016j);
            }
            registerErrorListener(new C17243e(this.f125836T, this.f125818B));
            m115696a(this.f127018l, this.f125866z);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (layoutID <= 0) {
                mo115019a("layoutID not found");
                return;
            }
            View viewInflate = this.f125837U.inflate(layoutID, (ViewGroup) null);
            this.f125865y = viewInflate;
            addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
            if (this.f125840a) {
                setMatchParent();
            }
            this.f125860d = findWindVaneWebView();
            MBridgeVideoView mBridgeVideoViewFindMBridgeVideoView = findMBridgeVideoView();
            this.mbridgeVideoView = mBridgeVideoViewFindMBridgeVideoView;
            mBridgeVideoViewFindMBridgeVideoView.setVideoLayout(this.f125866z);
            this.mbridgeVideoView.setIsIV(this.f127023q);
            this.mbridgeVideoView.setUnitId(this.f127016j);
            this.mbridgeVideoView.setCamPlayOrderCallback(this.f125820D, this.f125834R, this.f125821E, this.f125835S);
            if (this.f127028v) {
                this.mbridgeVideoView.setNotchPadding(this.f125828L, this.f125829M, this.f125830N, this.f125831O);
            }
            MBridgeContainerView mBridgeContainerViewFindMBridgeContainerView = findMBridgeContainerView();
            this.f125861e = mBridgeContainerViewFindMBridgeContainerView;
            if (this.f127028v) {
                mBridgeContainerViewFindMBridgeContainerView.setNotchPadding(this.f125827K, this.f125828L, this.f125829M, this.f125830N, this.f125831O);
            }
            if (C16491ah.m112977a().m112988a("i_l_s_t_r_i", false)) {
                this.mbridgeVideoView.setPlayerViewAttachListener(new MBridgeVideoView.InterfaceC17363a() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.4
                    @Override // com.mbridge.msdk.video.module.MBridgeVideoView.InterfaceC17363a
                    /* JADX INFO: renamed from: a */
                    public final void mo115020a() {
                        if (MBTempContainer.this.f125866z != null) {
                            MBTempContainer.m114982b(MBTempContainer.this);
                            if (!MBTempContainer.this.f125866z.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).f127028v || MBTempContainer.this.f125866z.isCampaignIsFiltered()) {
                                MBTempContainer.this.f125818B.mo114083a(MBTempContainer.this.f125836T);
                            }
                            C17244f.m115097a(MBTempContainer.this.getContext(), MBTempContainer.this.f125866z, ((AbstractJSContainer) MBTempContainer.this).f127016j, MBTempContainer.this.f125821E);
                        }
                    }
                });
            }
            this.mbridgeVideoView.setIPlayVideoViewLayoutCallBack(new InterfaceC17260f() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.5
                @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17260f
                /* JADX INFO: renamed from: a */
                public final void mo115021a() {
                    MBTempContainer.m114999h(MBTempContainer.this);
                }
            });
            if (this.mbridgeVideoView == null || this.f125861e == null || !initViews()) {
                this.f125859c.mo115022a("not found View IDS");
                Activity activity = this.f127015i;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            this.f125858b = true;
            WindVaneWebView windVaneWebView = this.f125860d;
            this.f125823G = new C17503b(this.f127015i, windVaneWebView, this.mbridgeVideoView, this.f125861e, this.f125866z, new C17215e());
            CampaignEx campaignEx2 = this.f125866z;
            if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (list = this.f125834R) != null) {
                this.f125823G.m115703a(list);
            }
            registerJsFactory(this.f125823G);
            C16320b.m112084a().m112095a(this.f127016j + "_1", new InterfaceC16318a() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.8
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    String string;
                    MBTempContainer.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b(MBTempContainer.f125816x, th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) MBTempContainer.this.f125860d, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    String string;
                    MBTempContainer.this.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b(MBTempContainer.f125816x, th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) MBTempContainer.this.f125860d, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str) {
                    String string;
                    MBTempContainer.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (C16315c.m112030m().m111984c() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    } catch (Throwable th) {
                        C16489af.m112968b(MBTempContainer.f125816x, th.getMessage(), th);
                        string = "";
                    }
                    C16633g.m113557a().m113559a((WebView) MBTempContainer.this.f125860d, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
                }
            });
            m114997g();
            if (windVaneWebView == null) {
                defaultLoad(0, "preload template webview is null or load error");
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f125865y.findViewById(C16526x.m113181a(getContext(), "mbridge_video_templete_webview_parent", "id"));
            windVaneWebView.setApiManagerJSFactory(this.f125823G);
            if (windVaneWebView.getParent() != null) {
                defaultLoad(0, "preload template webview is null or load error");
                return;
            }
            if (windVaneWebView.getObject() instanceof C17397k) {
                getJSCommon().mo115518a(this.f125855ao);
                getJSCommon().mo115519a(this.f125853am);
                getJSCommon().mo115520a(this.f125854an);
                getJSCommon().mo115515a(this.f127022p);
                getJSCommon().mo115523a(this.f127016j);
                getJSCommon().mo115522a(this.f127018l);
                getJSCommon().mo115521a(new C17215e());
                CampaignEx campaignEx3 = this.f125866z;
                if (campaignEx3 != null && (campaignEx3.isMraid() || this.f125866z.isActiveOm())) {
                    C16623d c16623d = new C16623d(getContext());
                    this.f125852al = c16623d;
                    c16623d.m113538c();
                    this.f125852al.m113535a();
                    this.f125852al.m113536a(new C16623d.b() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.9
                        @Override // com.mbridge.msdk.mbsignalcommon.mraid.C16623d.b
                        /* JADX INFO: renamed from: a */
                        public final void mo113540a(double d3) {
                            MBridgeContainerView mBridgeContainerView;
                            C16489af.m112967b(MBTempContainer.f125816x, "volume is : " + d3);
                            try {
                                if (!MBTempContainer.this.f125866z.isMraid() || (mBridgeContainerView = MBTempContainer.this.f125861e) == null || mBridgeContainerView.getH5EndCardView() == null) {
                                    return;
                                }
                                MBTempContainer.this.f125861e.getH5EndCardView().volumeChange(d3);
                            } catch (Exception e6) {
                                C16489af.m112967b(MBTempContainer.f125816x, e6.getMessage());
                            }
                        }
                    });
                }
                getJSContainerModule().readyStatus(((C17397k) windVaneWebView.getObject()).m115592r());
                try {
                    if (this.f125860d != null) {
                        int i3 = getResources().getConfiguration().orientation;
                        if (m114989d()) {
                            iM113066f = C16494ak.m113072h(getContext());
                            iM113064e = C16494ak.m113069g(getContext());
                            if (C16507e.m113127a(getContext())) {
                                int iM113052c = C16494ak.m113052c(getContext());
                                if (i3 == 2) {
                                    iM113066f += iM113052c;
                                } else {
                                    iM113064e += iM113052c;
                                }
                            }
                        } else {
                            iM113066f = C16494ak.m113066f(getContext());
                            iM113064e = C16494ak.m113064e(getContext());
                        }
                        int iM112251b = this.f125866z.getRewardTemplateMode().m112251b();
                        if (m115701c(this.f125866z) == 1) {
                            iM112251b = i3;
                        }
                        getJSNotifyProxy().mo115560a(i3, iM112251b, iM113066f, iM113064e);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(C16393a.f123088l, C16494ak.m113059d(getContext()));
                        try {
                            if (this.f127020n != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("name", this.f127020n.m115751a());
                                jSONObject2.put("amount", this.f127020n.m115754b());
                                jSONObject2.put("id", this.f127021o);
                                jSONObject.put("userId", this.f127019m);
                                jSONObject.put("reward", jSONObject2);
                                jSONObject.put("playVideoMute", this.f127022p);
                                jSONObject.put("extra", this.f125833Q);
                            }
                        } catch (JSONException e6) {
                            C16489af.m112964a(f125816x, e6.getMessage());
                        } catch (Exception e7) {
                            C16489af.m112964a(f125816x, e7.getMessage());
                        }
                        String string = jSONObject.toString();
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("type", 2);
                        C16457d.m112733a().m112742a("2000133", this.f125866z, c16458e);
                        getJSNotifyProxy().mo115563a(string);
                        C16633g.m113557a().m113559a((WebView) this.f125860d, "oncutoutfetched", Base64.encodeToString(this.f125832P.getBytes(), 0));
                        getJSCommon().mo115527b(true);
                        if (C16299b.m111872a()) {
                            setChinaCallBackStatus(this.f125860d);
                        }
                        loadModuleDatas();
                        this.f125862f.postDelayed(this.f125863g, 2000L);
                    }
                } catch (Exception e8) {
                    if (MBridgeConstans.DEBUG) {
                        e8.printStackTrace();
                    }
                }
                ((C17397k) windVaneWebView.getObject()).f126697m.mo115025a();
                if (this.f127028v) {
                    getJSCommon().mo115534e(this.f125839W);
                }
            }
            if (getJSCommon().mo115514a() == 1 && (viewGroup = (ViewGroup) this.f125865y.findViewById(C16526x.m113181a(getContext(), "mbridge_video_templete_webview_parent", "id"))) != null) {
                ((ViewGroup) this.f125865y).removeView(viewGroup);
                ((ViewGroup) this.f125865y).addView(viewGroup, 1);
            }
            viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
        } catch (Throwable th) {
            th.printStackTrace();
            mo115019a("onCreate error" + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        CampaignEx campaignEx;
        int i3;
        if (this.f125826J) {
            return;
        }
        boolean z2 = true;
        this.f125826J = true;
        super.onDestroy();
        try {
            if (C16299b.m111872a()) {
                setChinaDestroy();
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.releasePlayer();
            }
            WindVaneWebView windVaneWebView = this.f125860d;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f125860d.clearWebView();
                this.f125860d.release();
            }
            if (this.f125819C != null) {
                this.f125819C = null;
            }
            this.f125862f.removeCallbacks(this.f125863g);
            this.f125862f.removeCallbacks(this.f125864h);
            getJSCommon().mo115533e();
            if (this.f127023q) {
                C16181h.m111482a().m111496e(this.f127016j);
            }
            if (!this.f125842ab) {
                try {
                    this.f125842ab = true;
                    CampaignEx campaignEx2 = this.f125866z;
                    if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 2) {
                        this.f125843ac = true;
                    }
                    MediaEvents mediaEvents = this.f125854an;
                    if (mediaEvents != null && !this.f125843ac) {
                        try {
                            mediaEvents.skipped();
                        } catch (Exception e3) {
                            C16489af.m112964a("omsdk", e3.getMessage());
                        }
                    }
                    InterfaceC17246h interfaceC17246h = this.f125818B;
                    if (interfaceC17246h != null) {
                        if (this.f127023q && ((i3 = this.f127025s) == C16393a.f123060H || i3 == C16393a.f123061I)) {
                            if (this.f125825I != 1) {
                                z2 = false;
                            }
                            interfaceC17246h.mo114087a(z2, this.f125824H);
                        }
                        if (!this.f125843ac) {
                            this.f127020n.m115752a(0);
                        }
                        this.f125836T.m112684a(this.f125866z);
                        this.f125818B.mo114085a(this.f125836T, this.f125843ac, this.f127020n);
                    }
                    this.f125862f.removeCallbacks(this.f125856ap);
                    if (((!this.f127023q && !this.f127028v) || ((campaignEx = this.f125866z) != null && campaignEx.isDynamicView())) && this.f125843ac && (!C16299b.m111872a() || !checkChinaSendToServerDiff(this.f125818B))) {
                        C16489af.m112964a(f125816x, "sendToServerRewardInfo");
                        C17383b.m115505a(this.f125866z, this.f127020n, this.f127016j, this.f127019m, this.f125833Q);
                    }
                    if (!this.f127028v) {
                        if (this.f127023q) {
                            C17509a.m115709b(287, this.f125866z);
                        } else {
                            C17509a.m115709b(94, this.f125866z);
                        }
                    }
                    MBridgeContainerView mBridgeContainerView = this.f125861e;
                    if (mBridgeContainerView != null) {
                        mBridgeContainerView.release();
                    }
                } catch (Throwable th) {
                    C16489af.m112968b(f125816x, th.getMessage(), th);
                }
            }
            if (!this.f125845ae) {
                m114995f();
            }
            C16623d c16623d = this.f125852al;
            if (c16623d != null) {
                c16623d.m113539d();
            }
            if (this.f125853am != null) {
                C16489af.m112967b("omsdk", "tc onDestroy");
                this.f125853am.removeAllFriendlyObstructions();
                this.f125853am.finish();
                this.f125853am = null;
            }
            if (!this.f127028v) {
                if (isLoadSuccess()) {
                    this.f125862f.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.module.MBTempContainer.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((AbstractJSContainer) MBTempContainer.this).f127015i != null) {
                                ((AbstractJSContainer) MBTempContainer.this).f127015i.finish();
                            }
                        }
                    }, 100L);
                } else {
                    Activity activity = this.f127015i;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }
            if (!this.f125845ae) {
                m114995f();
            }
            C17200d.m114947c().m114920f(this.f125822F);
        } catch (Throwable th2) {
            C16489af.m112964a(f125816x, th2.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        super.onPause();
        this.f125844ad = true;
        try {
            getJSVideoModule().videoOperate(2);
            MBridgeContainerView mBridgeContainerView = this.f125861e;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnPause();
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            C16489af.m112968b(f125816x, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        Runnable runnable;
        Activity activity;
        super.onResume();
        int i3 = this.f125838V;
        if (i3 == -3) {
            runnable = this.f125863g;
        } else {
            runnable = i3 == -4 ? this.f125864h : null;
        }
        if (runnable != null) {
            runnable.run();
            this.f125838V = 0;
        }
        try {
            if (this.mbridgeVideoView != null && !m114992e() && !this.mbridgeVideoView.isMiniCardShowing() && !C16320b.f122820c) {
                this.mbridgeVideoView.setCover(false);
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityResume();
            }
            MBridgeContainerView mBridgeContainerView = this.f125861e;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnResume();
            }
            if (this.f125844ad && !m114992e() && !C16320b.f122820c) {
                getJSVideoModule().videoOperate(1);
            }
            Activity activity2 = this.f127015i;
            if (activity2 != null) {
                C16494ak.m113034a(activity2.getWindow().getDecorView());
            }
            if (this.f125846af && this.f125847ag && (activity = this.f127015i) != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            C16489af.m112968b(f125816x, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        super.onStop();
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(true);
            this.mbridgeVideoView.onActivityStop();
        }
    }

    public void preload() {
    }

    public void receiveSuccess() {
        C16489af.m112964a(f125816x, "receiveSuccess ,start hybrid");
        this.f125862f.removeCallbacks(this.f125864h);
        this.f125862f.postDelayed(this.f125856ap, 250L);
    }

    public void registerErrorListener(InterfaceC17211a interfaceC17211a) {
        this.f125859c = interfaceC17211a;
    }

    public void setAdEvents(AdEvents adEvents) {
        this.f125855ao = adEvents;
        C17503b c17503b = this.f125823G;
        if (c17503b == null || c17503b.getJSCommon() == null) {
            return;
        }
        this.f125823G.getJSCommon().mo115518a(adEvents);
    }

    public void setAdSession(AdSession adSession) {
        this.f125853am = adSession;
        C17503b c17503b = this.f125823G;
        if (c17503b != null && c17503b.getJSCommon() != null) {
            this.f125823G.getJSCommon().mo115519a(adSession);
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setAdSession(adSession);
        }
    }

    public void setCamPlayOrderCallback(InterfaceC17255a interfaceC17255a, int i3) {
        this.f125820D = interfaceC17255a;
        this.f125821E = i3;
    }

    public void setCampOrderViewData(List<CampaignEx> list, int i3) {
        if (list != null) {
            this.f125834R = list;
        }
        this.f125835S = i3;
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f125866z = campaignEx;
        if (campaignEx != null) {
            C16456c c16456cM112736a = C16457d.m112733a().m112736a(campaignEx.getCurrentLocalRid(), "");
            this.f125836T = c16456cM112736a;
            if (c16456cM112736a == null) {
                this.f125836T = new C16456c();
            }
            this.f125836T.m112698c(campaignEx.getCurrentLocalRid());
            this.f125836T.m112684a(campaignEx);
            if (TextUtils.isEmpty(campaignEx.getCampaignUnitId()) && !TextUtils.isEmpty(this.f127016j)) {
                campaignEx.setCampaignUnitId(this.f127016j);
            }
            AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
            if (appletsModel != null) {
                this.f125857aq = appletsModel.isSupportWxScheme();
            }
            C16320b.m112084a().m112096a(campaignEx.getCampaignUnitId() + "_1", campaignEx);
        }
    }

    public void setCampaignDownLoadTask(C17520a c17520a) {
        this.f125817A = c17520a;
    }

    public void setCampaignExpired(boolean z2) {
        try {
            CampaignEx campaignEx = this.f125866z;
            if (campaignEx != null) {
                if (z2) {
                    campaignEx.setSpareOfferFlag(1);
                    if (!C16299b.m111872a()) {
                        C17519c c17519c = this.f127018l;
                        if (c17519c != null) {
                            if (c17519c.m115870y() == 1) {
                                this.f125866z.setCbt(1);
                            } else {
                                this.f125866z.setCbt(0);
                            }
                        }
                    } else if (this.f127024r) {
                        this.f125866z.setCbt(0);
                    } else {
                        C17519c c17519c2 = this.f127018l;
                        if (c17519c2 != null) {
                            if (c17519c2.m115870y() == 1) {
                                this.f125866z.setCbt(1);
                            } else {
                                this.f125866z.setCbt(0);
                            }
                        }
                    }
                } else {
                    campaignEx.setSpareOfferFlag(0);
                    this.f125866z.setCbt(0);
                }
            }
        } catch (Exception e3) {
            C16489af.m112967b(f125816x, e3.getMessage());
        }
    }

    public void setDeveloperExtraData(String str) {
        this.f125833Q = str;
    }

    public void setInstanceId(String str) {
        this.f125822F = str;
    }

    public void setJSFactory(C17503b c17503b) {
        this.f125823G = c17503b;
    }

    public void setMBridgeTempCallback(InterfaceC17238b interfaceC17238b) {
        this.f125819C = interfaceC17238b;
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setMediaPlayerUrl(String str) {
    }

    public void setNotchPadding(int i3, int i4, int i5, int i6, int i7) {
        this.f125827K = i3;
        this.f125828L = i4;
        this.f125829M = i5;
        this.f125830N = i6;
        this.f125831O = i7;
        String strM113169a = C16521s.m113169a(i3, i4, i5, i6, i7);
        this.f125832P = strM113169a;
        C16489af.m112967b(f125816x, strM113169a);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.f125832P)) {
            getJSCommon().mo115526b(this.f125832P);
            if (this.f125860d != null && !TextUtils.isEmpty(this.f125832P)) {
                C16633g.m113557a().m113559a((WebView) this.f125860d, "oncutoutfetched", Base64.encodeToString(this.f125832P.getBytes(), 0));
            }
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setNotchPadding(i4, i5, i6, i7);
        }
        MBridgeContainerView mBridgeContainerView = this.f125861e;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.setNotchPadding(i3, i4, i5, i6, i7);
        }
    }

    public void setShowRewardListener(InterfaceC17246h interfaceC17246h) {
        this.f125818B = interfaceC17246h;
    }

    public void setShowingTransparent() {
        int iM113181a;
        Activity activity;
        boolean zM114989d = m114989d();
        this.f125846af = zM114989d;
        if (zM114989d || (iM113181a = C16526x.m113181a(getContext(), "mbridge_reward_theme", TtmlNode.TAG_STYLE)) <= 1 || (activity = this.f127015i) == null) {
            return;
        }
        activity.setTheme(iM113181a);
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f125854an = mediaEvents;
        C17503b c17503b = this.f125823G;
        if (c17503b != null && c17503b.getJSCommon() != null) {
            this.f125823G.getJSCommon().mo115520a(mediaEvents);
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setVideoEvents(mediaEvents);
        }
    }

    public void setWebViewFront(int i3) {
        this.f125839W = i3;
    }

    public void superDefaultLoad(int i3, String str) {
        this.f125862f.removeCallbacks(this.f125863g);
        this.f125862f.removeCallbacks(this.f125864h);
        this.f125859c.mo115023a(true);
        WindVaneWebView windVaneWebView = this.f125860d;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }
}
