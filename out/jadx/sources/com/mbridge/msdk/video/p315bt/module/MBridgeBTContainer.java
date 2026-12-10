package com.mbridge.msdk.video.p315bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.embedapplog.BuildConfig;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16380d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.p252db.C16324b;
import com.mbridge.msdk.foundation.p252db.C16327e;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16521s;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.p320b.C17250a;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p322d.InterfaceC17254a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p327h.C17267a;
import com.mbridge.msdk.video.module.p336b.C17382a;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a;
import com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b;
import com.mbridge.msdk.video.p315bt.module.p318b.C17241c;
import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h;
import com.mbridge.msdk.video.p315bt.p316a.C17200d;
import com.mbridge.msdk.video.signal.InterfaceC17406c;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.video.signal.p338a.AbstractC17387a;
import com.mbridge.msdk.video.signal.p338a.C17390d;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeBTContainer extends AbstractJSContainer implements InterfaceC17406c {

    /* JADX INFO: renamed from: a */
    private static final String f125883a = "MBridgeBTContainer";

    /* JADX INFO: renamed from: A */
    private boolean f125884A;

    /* JADX INFO: renamed from: B */
    private String f125885B;

    /* JADX INFO: renamed from: C */
    private boolean f125886C;

    /* JADX INFO: renamed from: D */
    private List<CampaignEx> f125887D;

    /* JADX INFO: renamed from: E */
    private List<C17520a> f125888E;

    /* JADX INFO: renamed from: F */
    private InterfaceC17237a f125889F;

    /* JADX INFO: renamed from: G */
    private InterfaceC17246h f125890G;

    /* JADX INFO: renamed from: H */
    private InterfaceC17246h f125891H;

    /* JADX INFO: renamed from: I */
    private InterfaceC17238b f125892I;

    /* JADX INFO: renamed from: J */
    private String f125893J;

    /* JADX INFO: renamed from: K */
    private String f125894K;

    /* JADX INFO: renamed from: L */
    private String f125895L;

    /* JADX INFO: renamed from: M */
    private boolean f125896M;

    /* JADX INFO: renamed from: N */
    private int f125897N;

    /* JADX INFO: renamed from: O */
    private String f125898O;

    /* JADX INFO: renamed from: P */
    private InterfaceC17258d f125899P;

    /* JADX INFO: renamed from: Q */
    private C16456c f125900Q;

    /* JADX INFO: renamed from: R */
    private AdSession f125901R;

    /* JADX INFO: renamed from: S */
    private MediaEvents f125902S;

    /* JADX INFO: renamed from: T */
    private AdEvents f125903T;

    /* JADX INFO: renamed from: b */
    private int f125904b;

    /* JADX INFO: renamed from: c */
    private int f125905c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f125906d;

    /* JADX INFO: renamed from: e */
    private MBridgeBTLayout f125907e;

    /* JADX INFO: renamed from: f */
    private WindVaneWebView f125908f;

    /* JADX INFO: renamed from: g */
    private LayoutInflater f125909g;

    /* JADX INFO: renamed from: h */
    private Context f125910h;

    /* JADX INFO: renamed from: x */
    private TextView f125911x;

    /* JADX INFO: renamed from: y */
    private ImageView f125912y;

    /* JADX INFO: renamed from: z */
    private boolean f125913z;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBridgeBTContainer$a */
    private static final class RunnableC17221a implements Runnable {

        /* JADX INFO: renamed from: a */
        private List<CampaignEx> f125918a;

        /* JADX INFO: renamed from: b */
        private Context f125919b;

        /* JADX INFO: renamed from: c */
        private String f125920c;

        /* JADX INFO: renamed from: d */
        private String f125921d;

        public RunnableC17221a(List<CampaignEx> list, Context context, String str, String str2) {
            this.f125918a = list;
            this.f125919b = context;
            this.f125920c = str;
            this.f125921d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<CampaignEx> list = this.f125918a;
            if (list == null || list.size() <= 0) {
                return;
            }
            try {
                C16327e.m112141a(C16329g.m112189a(this.f125919b)).m112159a(this.f125920c, this.f125918a);
                C17510a.m115721a().m115741c(this.f125921d, this.f125918a.get(0).getAdType());
            } catch (Exception unused) {
                C16489af.m112964a(MBridgeBTContainer.f125883a, "remove campaign failed");
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.MBridgeBTContainer$b */
    /* JADX INFO: loaded from: classes9.dex */
    private class C17222b extends AbstractC17387a.a {
        private C17222b() {
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115025a() {
            super.mo115025a();
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115026a(int i3, String str) {
            super.mo115026a(i3, str);
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: a */
        public final void mo115027a(boolean z2) {
            super.mo115027a(z2);
            if (MBridgeBTContainer.this.f125902S != null) {
                try {
                    MBridgeBTContainer.this.f125902S.adUserInteraction(InteractionType.CLICK);
                    C16489af.m112964a("omsdk", "btc adUserInteraction click");
                } catch (Exception e3) {
                    C16489af.m112964a("omsdk", e3.getMessage());
                }
            }
            MBridgeBTContainer.this.f125891H.mo114088a(z2, ((AbstractJSContainer) MBridgeBTContainer.this).f127017k, ((AbstractJSContainer) MBridgeBTContainer.this).f127016j);
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.video.signal.InterfaceC17386a.a
        /* JADX INFO: renamed from: b */
        public final void mo115028b() {
            super.mo115028b();
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            C16493aj.m113007a(campaign, MBridgeBTContainer.this.f125906d);
            if (campaign == null || !(campaign instanceof CampaignEx)) {
                return;
            }
            try {
                CampaignEx campaignEx = (CampaignEx) campaign;
                String strOptString = new JSONObject(MBridgeBTContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && strOptString.equals(BuildConfig.VERSION_NAME) && ((AbstractJSContainer) MBridgeBTContainer.this).f127015i != null) {
                    if (MBridgeBTContainer.this.f125884A) {
                        MBridgeBTContainer.this.onAdClose();
                    } else {
                        ((AbstractJSContainer) MBridgeBTContainer.this).f127015i.finish();
                    }
                }
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            C16493aj.m113007a(campaign, MBridgeBTContainer.this.f125906d);
        }

        @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a.a, com.mbridge.msdk.out.BaseTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            C16493aj.m113009b(campaign, MBridgeBTContainer.this.f125906d);
        }
    }

    public MBridgeBTContainer(Context context) {
        super(context);
        this.f125904b = 0;
        this.f125905c = 1;
        this.f125913z = false;
        this.f125884A = true;
        this.f125886C = false;
        this.f125901R = null;
        this.f125902S = null;
        this.f125903T = null;
        init(context);
    }

    public MBridgeBTContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f125904b = 0;
        this.f125905c = 1;
        this.f125913z = false;
        this.f125884A = true;
        this.f125886C = false;
        this.f125901R = null;
        this.f125902S = null;
        this.f125903T = null;
        init(context);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115034a(MBridgeBTContainer mBridgeBTContainer, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                HashMap map = new HashMap();
                List<C16380d> listM112123a = C16324b.m112119a(C16315c.m112030m().m111984c()).m112123a(campaignEx.getCampaignUnitId(), campaignEx.getRequestId());
                if (listM112123a == null || listM112123a.size() <= 0 || listM112123a.get(0) == null) {
                    return;
                }
                int iM112281c = listM112123a.get(0).m112281c();
                String strM112278b = listM112123a.get(0).m112278b();
                if (iM112281c == 1) {
                    map.put("encrypt_p=", "encrypt_p=" + strM112278b);
                    map.put("irlfa=", "irlfa=1");
                    for (Map.Entry entry : map.entrySet()) {
                        campaignEx.setOnlyImpressionURL(campaignEx.getOnlyImpressionURL().replaceAll((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC17238b m115038c() {
        if (this.f125892I == null) {
            this.f125892I = new InterfaceC17238b() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.3
                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: a */
                public final void mo115058a(String str) {
                    if (MBridgeBTContainer.this.f125908f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, ((AbstractJSContainer) MBridgeBTContainer.this).f127017k);
                            jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, ((AbstractJSContainer) MBridgeBTContainer.this).f127016j);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(MBridgeBTContainer.f125883a, " BT Call H5 onAdShow " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(MBridgeBTContainer.f125883a, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewPlayStart", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: a */
                public final void mo115059a(String str, int i3, String str2, String str3) {
                    if (MBridgeBTContainer.this.f125890G != null) {
                        MBridgeBTContainer.this.f125890G.mo114082a(i3, str2, str3);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: a */
                public final void mo115060a(String str, String str2) {
                    if (MBridgeBTContainer.this.f125908f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, ((AbstractJSContainer) MBridgeBTContainer.this).f127017k);
                            jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, ((AbstractJSContainer) MBridgeBTContainer.this).f127016j);
                            jSONObject2.put("error", str2);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(MBridgeBTContainer.f125883a, " BT Call H5 onShowFail " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(MBridgeBTContainer.f125883a, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewPlayFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: a */
                public final void mo115061a(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f125908f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, str3);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(MBridgeBTContainer.f125883a, " BT Call H5 onVideoAdClicked " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(MBridgeBTContainer.f125883a, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: a */
                public final void mo115062a(String str, boolean z2, C17513c c17513c) {
                    if (MBridgeBTContainer.this.f125908f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            if (c17513c != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("name", c17513c.m115751a());
                                jSONObject3.put("amount", c17513c.m115754b());
                                jSONObject2.put("reward", jSONObject3);
                            }
                            jSONObject2.put("isComplete", z2);
                            jSONObject2.put("convert", z2 ? 1 : 2);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(MBridgeBTContainer.f125883a, " BT Call H5 onAdClose " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(MBridgeBTContainer.f125883a, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewDismissed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: a */
                public final void mo115063a(boolean z2, int i3) {
                    MBridgeBTContainer.this.f125896M = z2;
                    MBridgeBTContainer.this.f125897N = i3;
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: b */
                public final void mo115064b(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f125908f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("convert", true);
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, str3);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(MBridgeBTContainer.f125883a, " BT Call H5 onVideoComplete " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(MBridgeBTContainer.f125883a, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewPlayCompleted", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17238b
                /* JADX INFO: renamed from: c */
                public final void mo115065c(String str, String str2, String str3) {
                    if (MBridgeBTContainer.this.f125908f != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                            jSONObject2.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, str3);
                            jSONObject.put("data", jSONObject2);
                            C16489af.m112964a(MBridgeBTContainer.f125883a, " BT Call H5 onEndcardShow " + jSONObject.toString());
                        } catch (JSONException e3) {
                            C16489af.m112964a(MBridgeBTContainer.f125883a, e3.getMessage());
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onSubPlayTemplateViewEndcardShowSuccess", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }
            };
        }
        return this.f125892I;
    }

    /* JADX INFO: renamed from: d */
    private C17520a m115039d(CampaignEx campaignEx) {
        List<C17520a> list = this.f125888E;
        if (list == null || campaignEx == null) {
            return null;
        }
        for (C17520a c17520a : list) {
            if (c17520a.m115937l().getId().equals(campaignEx.getId())) {
                C16489af.m112964a(f125883a, "tempContainer task initSuccess");
                return c17520a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    protected final void m115057a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    C16185a.m111527a(C16315c.m112030m().m111984c(), campaignEx, this.f127016j, it.next(), false, true);
                }
            } catch (Throwable th) {
                C16489af.m112967b(f125883a, th.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    /* JADX INFO: renamed from: a */
    protected final void mo115019a(String str) {
        InterfaceC17246h interfaceC17246h = this.f125890G;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114084a(this.f125900Q, str);
        }
        super.mo115019a(str);
    }

    public void addNativeCloseButtonWhenWebViewCrash() {
        try {
            ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
            int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 48.0f);
            int iM113019a2 = C16494ak.m113019a(C16315c.m112030m().m111984c(), 20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM113019a, iM113019a);
            layoutParams.setMargins(iM113019a2, iM113019a2, iM113019a2, iM113019a2);
            layoutParams.gravity = 5;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_close", "drawable"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBridgeBTContainer.this.onAdClose();
                }
            });
            addView(imageView);
        } catch (Throwable th) {
            C16489af.m112967b(f125883a, th.getMessage());
        }
    }

    public void appendSubView(MBridgeBTContainer mBridgeBTContainer, MBTempContainer mBTempContainer, JSONObject jSONObject) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (jSONObject != null) {
                Context contextM111984c = C16315c.m112030m().m111984c();
                int iOptInt = jSONObject.optInt(TtmlNode.LEFT, -999);
                int iOptInt2 = jSONObject.optInt("top", -999);
                int iOptInt3 = jSONObject.optInt(TtmlNode.RIGHT, -999);
                int iOptInt4 = jSONObject.optInt("bottom", -999);
                if (iOptInt != -999 && contextM111984c != null) {
                    layoutParams.leftMargin = C16494ak.m113019a(contextM111984c, iOptInt);
                }
                if (iOptInt2 != -999 && contextM111984c != null) {
                    layoutParams.topMargin = C16494ak.m113019a(contextM111984c, iOptInt2);
                }
                if (iOptInt3 != -999 && contextM111984c != null) {
                    layoutParams.rightMargin = C16494ak.m113019a(contextM111984c, iOptInt3);
                }
                if (iOptInt4 != -999 && contextM111984c != null) {
                    layoutParams.bottomMargin = C16494ak.m113019a(contextM111984c, iOptInt4);
                }
                int iOptInt5 = jSONObject.optInt("width");
                int iOptInt6 = jSONObject.optInt("height");
                if (iOptInt5 > 0) {
                    layoutParams.width = iOptInt5;
                }
                if (iOptInt6 > 0) {
                    layoutParams.height = iOptInt6;
                }
            }
            mBridgeBTContainer.addView(mBTempContainer, layoutParams);
            mBTempContainer.setActivity(this.f127015i);
            mBTempContainer.setMute(this.f127022p);
            mBTempContainer.setBidCampaign(this.f125913z);
            mBTempContainer.setIV(this.f127023q);
            mBTempContainer.setBigOffer(this.f125884A);
            mBTempContainer.setIVRewardEnable(this.f127025s, this.f127026t, this.f127027u);
            mBTempContainer.setShowRewardListener(this.f125891H);
            mBTempContainer.setCampaignDownLoadTask(m115039d(mBTempContainer.getCampaign()));
            mBTempContainer.setMBridgeTempCallback(m115038c());
            mBTempContainer.setWebViewFront(getJSCommon().mo115514a());
            mBTempContainer.init(this.f125910h);
            mBTempContainer.onCreate();
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f125908f != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", this.f125904b);
                jSONObject2.put("id", this.f125885B);
                jSONObject2.put(C14170v8.h.f104181j0, str);
                jSONObject2.put("data", jSONObject);
                C16633g.m113557a().m113559a((WebView) this.f125908f, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                C17200d.m114947c().m114901a((WebView) this.f125908f, "broadcast", this.f125885B);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17500e
    public void click(int i3, String str) {
    }

    public int findID(String str) {
        return C16526x.m113181a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return C16526x.m113181a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public AdEvents getAdEvents() {
        return this.f125903T;
    }

    public AdSession getAdSession() {
        return this.f125901R;
    }

    public List<CampaignEx> getCampaigns() {
        return this.f125887D;
    }

    public MediaEvents getVideoEvents() {
        return this.f125902S;
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17500e
    public void handlerH5Exception(int i3, String str) {
    }

    public void init(Context context) {
        this.f125910h = context;
        this.f125909g = LayoutInflater.from(context);
    }

    public void onAdClose() {
        Activity activity = this.f127015i;
        if (activity != null) {
            activity.finish();
        }
    }

    public void onBackPressed() {
        try {
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onBackPressed();
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onBackPressed();
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onBackPressed();
                }
            }
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onConfigurationChanged(configuration);
                }
            }
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onCreate(boolean z2) {
        String cMPTEntryUrl;
        WindVaneWebView windVaneWebViewM115715a;
        CampaignEx campaignEx;
        try {
            int iFindLayout = findLayout("mbridge_bt_container");
            if (iFindLayout < 0) {
                mo115019a("mbridge_bt_container layout null");
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.f125909g.inflate(iFindLayout, this);
            this.f125906d = frameLayout;
            if (frameLayout == null) {
                mo115019a("ViewIds null");
                return;
            }
            this.f125894K = "";
            List<CampaignEx> list = this.f125887D;
            if (list == null || list.size() <= 0) {
                cMPTEntryUrl = "";
            } else {
                CampaignEx campaignEx2 = this.f125887D.get(0);
                cMPTEntryUrl = campaignEx2.getCMPTEntryUrl();
                this.f125894K = campaignEx2.getRequestId();
                this.f125895L = campaignEx2.getCurrentLocalRid();
            }
            C17509a.a aVarM115705a = C17509a.m115705a(this.f127016j + "_" + this.f125894K + "_" + cMPTEntryUrl);
            RelativeLayout.LayoutParams layoutParams = null;
            if (aVarM115705a != null) {
                this.f125885B = aVarM115705a.m115719b();
                C16489af.m112964a(f125883a, "get BT wraper.getTag = " + this.f125885B);
                aVarM115705a.m115717a("");
                windVaneWebViewM115715a = aVarM115705a.m115715a();
            } else {
                windVaneWebViewM115715a = null;
            }
            this.f125908f = windVaneWebViewM115715a;
            C17509a.m115711b(this.f127016j + "_" + this.f125894K + "_" + cMPTEntryUrl);
            AdSession adSession = this.f125901R;
            if (adSession != null) {
                try {
                    adSession.registerAdView(this);
                    this.f125901R.start();
                    C16489af.m112964a("omsdk", "btc:  adSession.start();");
                    if (this.f125903T != null) {
                        C16489af.m112964a("omsdk", "btc:   adEvents.loaded");
                        this.f125903T.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                        C16489af.m112964a("omsdk", "btc:   adEvents.impressionOccurred");
                        this.f125903T.impressionOccurred();
                    }
                } catch (Exception e3) {
                    C16489af.m112964a("omsdk", e3.getMessage());
                }
            }
            WindVaneWebView windVaneWebView = this.f125908f;
            if (windVaneWebView == null) {
                List<CampaignEx> list2 = this.f125887D;
                if (list2 == null || list2.size() <= 0 || (campaignEx = this.f125887D.get(0)) == null || !(z2 || campaignEx.isDynamicView())) {
                    mo115019a("big template webview is null");
                    return;
                }
                Context context = this.f125910h;
                if (this.f125899P == null) {
                    mo115019a("ChoiceOneCallback is null");
                    return;
                }
                HashMap map = new HashMap();
                map.put("choice_one_callback", this.f125899P);
                C17249b.m115109a();
                new C17267a(context, this.f125887D, new InterfaceC17262h() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.2
                    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
                    public final void viewInflaterFail(EnumC17253a enumC17253a) {
                        String str;
                        if (enumC17253a != null) {
                            str = "errorCode:" + enumC17253a.m115167a() + "Msg:" + enumC17253a.m115168b();
                        } else {
                            str = "";
                        }
                        MBridgeBTContainer.this.mo115019a("nativeview is null" + str);
                    }

                    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
                    public final void viewInflaterSuccess(C17247a c17247a) {
                        CampaignEx campaignEx3;
                        String str;
                        if (c17247a != null) {
                            if (MBridgeBTContainer.this.f125906d == null || c17247a.m115103a() == null) {
                                MBridgeBTContainer.this.mo115019a("nativeview is null");
                                return;
                            }
                            MBridgeBTContainer.this.f125906d.removeAllViews();
                            MBridgeBTContainer.this.f125906d.addView(c17247a.m115103a());
                            MBridgeBTContainer mBridgeBTContainer = MBridgeBTContainer.this;
                            mBridgeBTContainer.f125911x = (TextView) mBridgeBTContainer.findViewById(mBridgeBTContainer.findID("mbridge_choice_one_countdown_tv"));
                            MBridgeBTContainer mBridgeBTContainer2 = MBridgeBTContainer.this;
                            mBridgeBTContainer2.f125912y = (ImageView) mBridgeBTContainer2.findViewById(mBridgeBTContainer2.findID("mbridge_iv_link"));
                            if (MBridgeBTContainer.this.f125889F != null) {
                                MBridgeBTContainer.this.f125889F.mo114532a();
                                MBridgeBTContainer.this.f125889F.mo114533a(2, ((AbstractJSContainer) MBridgeBTContainer.this).f127017k, ((AbstractJSContainer) MBridgeBTContainer.this).f127016j);
                            }
                            if (MBridgeBTContainer.this.f125887D == null || MBridgeBTContainer.this.f125887D.size() <= 0 || (campaignEx3 = (CampaignEx) MBridgeBTContainer.this.f125887D.get(0)) == null) {
                                return;
                            }
                            if (campaignEx3.isBidCampaign()) {
                                MBridgeBTContainer.m115034a(MBridgeBTContainer.this, campaignEx3);
                            }
                            String onlyImpressionURL = campaignEx3.getOnlyImpressionURL();
                            C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), ((AbstractJSContainer) MBridgeBTContainer.this).f127016j);
                            int iM115870y = c17519cM115785a != null ? c17519cM115785a.m115870y() : 1;
                            if (campaignEx3.getSpareOfferFlag() == 1) {
                                str = onlyImpressionURL + "&to=1&cbt=" + campaignEx3.getCbt() + "&tmorl=" + iM115870y;
                            } else {
                                str = onlyImpressionURL + "&to=0&cbt=" + campaignEx3.getCbt() + "&tmorl=" + iM115870y;
                            }
                            C16185a.m111528a(C16315c.m112030m().m111984c(), campaignEx3, ((AbstractJSContainer) MBridgeBTContainer.this).f127016j, str, false, true, C16186a.f121944h);
                            C16395b.f123116k.put(campaignEx3.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                            MBridgeBTContainer.this.m115057a(campaignEx3);
                            try {
                                C16458e c16458e = new C16458e();
                                c16458e.m112758a("type", "choseFromTwoShow");
                                C17382a.m115501a("2000103", campaignEx3, c16458e);
                            } catch (Exception e4) {
                                if (MBridgeConstans.DEBUG) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                }, map);
                return;
            }
            C17503b c17503b = new C17503b(this.f127015i, this, windVaneWebView);
            registerJsFactory(c17503b);
            this.f125908f.setApiManagerJSFactory(c17503b);
            if (this.f125908f.getParent() != null) {
                mo115019a("preload template webview is null or load error");
                return;
            }
            if (this.f125908f.getObject() instanceof C17397k) {
                c17503b.m115702a((C17397k) this.f125908f.getObject());
                if (this.f125908f != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C16393a.f123088l, C16494ak.m113059d(getContext()));
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", this.f127020n.m115751a());
                        jSONObject2.put("amount", this.f127020n.m115754b());
                        jSONObject2.put("id", this.f127021o);
                        jSONObject.put("userId", this.f127019m);
                        jSONObject.put("reward", jSONObject2);
                        jSONObject.put("playVideoMute", this.f127022p);
                        jSONObject.put("extra", this.f125898O);
                    } catch (JSONException e4) {
                        C16489af.m112964a(f125883a, e4.getMessage());
                    } catch (Exception e5) {
                        C16489af.m112964a(f125883a, e5.getMessage());
                    }
                    this.f125891H = new C17241c(m115038c(), "");
                    String string = jSONObject.toString();
                    try {
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("type", 1);
                        C16457d.m112733a().m112747a("2000133", this.f125887D, c16458e);
                    } catch (Exception unused) {
                    }
                    getJSNotifyProxy().mo115563a(string);
                    getJSCommon().mo115527b(true);
                    getJSCommon().mo115521a(new C17222b());
                }
                ((C17390d) getJSCommon()).f126697m.mo115025a();
            }
            this.f125908f.setBackgroundColor(0);
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || !linkedHashMapM114909b.containsKey(this.f125885B)) {
                mo115019a("big template webviewLayout is null");
                return;
            }
            View view = linkedHashMapM114909b.get(this.f125885B);
            if (view instanceof MBridgeBTLayout) {
                MBridgeBTLayout mBridgeBTLayout = (MBridgeBTLayout) view;
                this.f125907e = mBridgeBTLayout;
                try {
                    WindVaneWebView windVaneWebView2 = (WindVaneWebView) mBridgeBTLayout.getBtWebView();
                    C17397k c17397k = (C17397k) windVaneWebView2.getObject();
                    c17397k.mo115518a(this.f125903T);
                    c17397k.mo115520a(this.f125902S);
                    c17397k.mo115519a(this.f125901R);
                    windVaneWebView2.setObject(c17397k);
                } catch (Exception e6) {
                    C16489af.m112967b(f125883a, e6.getMessage());
                }
                C16320b.m112084a().m112095a(this.f127016j + "_1", new InterfaceC16318a() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTContainer.1
                    @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                    public final void close() {
                        String string2;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (C16315c.m112030m().m111984c() != null) {
                                jSONObject3.put("status", 2);
                            }
                            string2 = jSONObject3.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(MBridgeBTContainer.f125883a, th.getMessage(), th);
                            string2 = "";
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string2.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                    public final void showed() {
                        String string2;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (C16315c.m112030m().m111984c() != null) {
                                jSONObject3.put("status", 1);
                            }
                            string2 = jSONObject3.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(MBridgeBTContainer.f125883a, th.getMessage(), th);
                            string2 = "";
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string2.getBytes(), 2));
                    }

                    @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                    public final void summit(String str) {
                        String string2;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (C16315c.m112030m().m111984c() != null) {
                                jSONObject3.put("status", 2);
                            }
                            string2 = jSONObject3.toString();
                        } catch (Throwable th) {
                            C16489af.m112968b(MBridgeBTContainer.f125883a, th.getMessage(), th);
                            string2 = "";
                        }
                        C16633g.m113557a().m113559a((WebView) MBridgeBTContainer.this.f125908f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string2.getBytes(), 2));
                    }
                });
                this.f125907e.addView(this.f125908f, 0, new FrameLayout.LayoutParams(-1, -1));
                C16320b.m112084a().m112103c(this.f127016j + "_2");
                FeedBackButton feedBackButtonM112100b = C16320b.m112084a().m112100b(this.f127016j + "_1");
                if (C16320b.m112084a().m112102b() && feedBackButtonM112100b != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonM112100b.getLayoutParams();
                    } catch (Exception e7) {
                        e7.printStackTrace();
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(C16320b.f122819b, C16320b.f122818a);
                    }
                    layoutParams.topMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 10.0f);
                    layoutParams.leftMargin = C16494ak.m113019a(C16315c.m112030m().m111984c(), 10.0f);
                    feedBackButtonM112100b.setLayoutParams(layoutParams);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonM112100b.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonM112100b);
                    }
                    this.f125907e.addView(feedBackButtonM112100b);
                }
                this.f125907e.setTag(this.f125885B);
                linkedHashMapM114909b.put(this.f125885B, this.f125907e);
                for (View view2 : linkedHashMapM114909b.values()) {
                    if (view2 instanceof MBridgeBTRootLayout) {
                        MBridgeBTRootLayout mBridgeBTRootLayout = (MBridgeBTRootLayout) view2;
                        this.f125893J = mBridgeBTRootLayout.getInstanceId();
                        this.f125906d.addView(mBridgeBTRootLayout, new FrameLayout.LayoutParams(-1, -1));
                        break;
                    }
                }
                linkedHashMapM114909b.remove(this.f125893J);
                linkedHashMapM114909b.put(this.f125893J, this);
            }
            C17200d.m114947c().m114905a(this.f127016j, this.f127022p);
            C17200d.m114947c().m114907a(this.f125885B, this.f125894K);
            C17200d.m114947c().m114907a(this.f125893J, this.f125894K);
            C17200d.m114947c().m114906a(this.f127016j + "_" + this.f125894K, this.f127015i);
            try {
                C16416a.m112553b().execute(new RunnableC17221a(this.f125887D, getContext().getApplicationContext(), this.f127016j, this.f127017k));
            } catch (Throwable unused2) {
                C16489af.m112964a(f125883a, "remove campaign failed");
            }
            List<CampaignEx> list3 = this.f125887D;
            if (list3 == null || list3.size() <= 0) {
                return;
            }
            m115696a(this.f127018l, this.f125887D.get(0));
        } catch (Throwable th) {
            mo115019a("onCreate exception " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        if (this.f125886C) {
            return;
        }
        this.f125886C = true;
        if (this.f125901R != null) {
            C16489af.m112967b("omsdk", "btc onDestroy");
            this.f125901R.finish();
        }
        super.onDestroy();
        C17200d.m114947c().m114916d(this.f127016j + "_" + this.f125894K);
        try {
            WindVaneWebView windVaneWebView = this.f125908f;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f125908f.clearWebView();
                this.f125908f.release();
            }
            if (this.f125892I != null) {
                this.f125892I = null;
            }
            if (this.f125889F != null) {
                this.f125889F = null;
            }
            if (this.f125910h != null) {
                this.f125910h = null;
            }
            List<CampaignEx> list = this.f125887D;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.f125887D) {
                    if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                        C17509a.m115711b(this.f127016j + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e());
                    }
                }
                C17250a.m115112a().m115114b();
            }
            C17200d.m114947c().m114920f(this.f125885B);
            C17200d.m114947c().m114922g(this.f127016j);
            C17200d.m114947c().m114909b(this.f127016j, this.f125894K).remove(this.f125885B);
            C17200d.m114947c().m114909b(this.f127016j, this.f125894K).remove(this.f125893J);
            C17200d.m114947c().m114909b(this.f127016j, this.f125894K).clear();
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        CampaignEx campaignEx;
        InterfaceC17254a interfaceC17254a;
        super.onPause();
        List<CampaignEx> list = this.f125887D;
        if (list != null && list.size() > 0 && (campaignEx = this.f125887D.get(0)) != null && campaignEx.isDynamicView() && (interfaceC17254a = C17250a.m115112a().f126041a) != null) {
            interfaceC17254a.mo115170b();
        }
        try {
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onPause();
                }
            }
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        CampaignEx campaignEx;
        InterfaceC17254a interfaceC17254a;
        super.onResume();
        List<CampaignEx> list = this.f125887D;
        if (list != null && list.size() > 0 && (campaignEx = this.f125887D.get(0)) != null && campaignEx.isDynamicView() && (interfaceC17254a = C17250a.m115112a().f126041a) != null) {
            interfaceC17254a.mo115169a();
        }
        if (C16320b.f122820c) {
            return;
        }
        try {
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onResume();
                }
            }
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        CampaignEx campaignEx;
        super.onStop();
        List<CampaignEx> list = this.f125887D;
        if (list != null && list.size() > 0 && (campaignEx = this.f125887D.get(0)) != null && campaignEx.isDynamicView()) {
            C17250a.m115112a().m115114b();
        }
        try {
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onStop();
                }
            }
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17406c
    public void reactDeveloper(Object obj, String str) {
        int i3;
        if (this.f125889F == null || TextUtils.isEmpty(str)) {
            m115698a(obj, "listener is null");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, getUnitId());
            String strOptString2 = jSONObject.optString(MBridgeConstans.PLACEMENT_ID, getPlacementId());
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            CampaignEx campaignEx = this.f125887D.get(0);
            boolean z2 = true;
            if (iOptInt == 1 && jSONObjectOptJSONObject != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("expired");
                if (campaignEx != null) {
                    if (zOptBoolean) {
                        campaignEx.setSpareOfferFlag(1);
                    } else {
                        campaignEx.setSpareOfferFlag(0);
                    }
                }
            }
            setCBT(campaignEx);
            JSONObject jSONObjectOptJSONObject2 = null;
            switch (iOptInt) {
                case 1:
                    this.f125889F.mo114532a();
                    this.f125889F.mo114533a(2, strOptString2, strOptString);
                    m115697a(obj);
                    break;
                case 2:
                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("error") : null;
                    this.f125889F.mo114534a(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE) : "");
                    this.f125889F.mo114533a(4, strOptString2, strOptString);
                    m115697a(obj);
                    break;
                case 3:
                    this.f125889F.mo114535a(strOptString2, strOptString);
                    this.f125889F.mo114533a(5, strOptString2, strOptString);
                    m115697a(obj);
                    break;
                case 4:
                    try {
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("type", 2);
                        C16457d.m112733a().m112747a("2000147", this.f125887D, c16458e);
                    } catch (Throwable th) {
                        C16489af.m112967b(f125883a, th.getMessage());
                    }
                    this.f125889F.mo114539b(strOptString2, strOptString);
                    this.f125889F.mo114533a(6, strOptString2, strOptString);
                    m115697a(obj);
                    break;
                case 5:
                    this.f125889F.mo114538a(jSONObject.optBoolean("isAutoClick"), strOptString2, strOptString);
                    m115697a(obj);
                    break;
                case 6:
                    if (jSONObjectOptJSONObject != null) {
                        if (jSONObjectOptJSONObject.optInt("convert") != 1) {
                            z2 = false;
                        }
                        jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward");
                        String strOptString3 = jSONObjectOptJSONObject.optString("extra");
                        if (!TextUtils.isEmpty(strOptString3)) {
                            this.f125898O = strOptString3;
                        }
                    } else {
                        z2 = false;
                    }
                    CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject.optJSONObject("campaign"));
                    C17513c c17513cM115747a = C17513c.m115747a(jSONObjectOptJSONObject2);
                    if (c17513cM115747a == null) {
                        c17513cM115747a = this.f127020n;
                    }
                    this.f125889F.mo114533a(7, strOptString2, strOptString);
                    try {
                        C16458e c16458e2 = new C16458e();
                        c16458e2.m112758a("type", 2);
                        C16457d.m112733a().m112742a("2000152", campaignWithBackData, c16458e2);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                    if (this.f127023q && ((i3 = this.f127025s) == C16393a.f123060H || i3 == C16393a.f123061I)) {
                        this.f125889F.mo114536a(this.f125896M, this.f125897N);
                    }
                    if (!z2) {
                        c17513cM115747a.m115752a(0);
                        C16489af.m112964a("omsdk", "bt videoEvents :" + this.f125902S);
                        MediaEvents mediaEvents = this.f125902S;
                        if (mediaEvents != null) {
                            try {
                                mediaEvents.skipped();
                            } catch (Exception e4) {
                                C16489af.m112964a("omsdk", e4.getMessage());
                            }
                        }
                    }
                    this.f125889F.mo114537a(z2, c17513cM115747a);
                    C16489af.m112964a(f125883a, "sendToServerRewardInfo");
                    if (!this.f127023q && z2) {
                        if (campaignWithBackData != null) {
                            C17383b.m115505a(campaignWithBackData, c17513cM115747a, strOptString, this.f127019m, this.f125898O);
                        } else {
                            C17383b.m115505a(campaignEx, c17513cM115747a, strOptString, this.f127019m, this.f125898O);
                        }
                    }
                    C16457d.m112733a().m112741a("2000134", campaignWithBackData);
                    m115697a(obj);
                    break;
                default:
                    m115697a(obj);
                    break;
            }
        } catch (JSONException e5) {
            m115698a(obj, e5.getMessage());
            C16489af.m112964a(f125883a, e5.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.InterfaceC17406c
    public void reportUrls(Object obj, String str) {
        C16489af.m112964a(f125883a, "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                int iOptInt = jSONObject.optInt("type");
                String strM113029a = C16494ak.m113029a(jSONObject.optString("url"), "&tun=", C16485ab.m112922q() + "");
                int iOptInt2 = jSONObject.optInt("report");
                if (iOptInt2 == 0) {
                    Context contextM111984c = C16315c.m112030m().m111984c();
                    List<CampaignEx> list = this.f125887D;
                    C16185a.m111527a(contextM111984c, list != null ? list.get(0) : null, "", strM113029a, false, iOptInt != 0);
                } else {
                    Context contextM111984c2 = C16315c.m112030m().m111984c();
                    List<CampaignEx> list2 = this.f125887D;
                    C16185a.m111528a(contextM111984c2, list2 != null ? list2.get(0) : null, "", strM113029a, false, iOptInt != 0, iOptInt2);
                }
            }
            C16633g.m113557a().m113560a(obj, Base64.encodeToString("".getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112968b(f125883a, "reportUrls", th);
        }
    }

    public void setAdEvents(AdEvents adEvents) {
        this.f125903T = adEvents;
    }

    public void setAdSession(AdSession adSession) {
        this.f125901R = adSession;
    }

    public void setBTContainerCallback(InterfaceC17237a interfaceC17237a) {
        this.f125889F = interfaceC17237a;
    }

    public void setCBT(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getSpareOfferFlag() != 1) {
                campaignEx.setCbt(0);
                return;
            }
            C17519c c17519c = this.f127018l;
            if (c17519c != null) {
                if (c17519c.m115870y() == 1) {
                    campaignEx.setCbt(1);
                } else {
                    campaignEx.setCbt(0);
                }
            }
        }
    }

    public void setCampaignDownLoadTasks(List<C17520a> list) {
        this.f125888E = list;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public void setCampaigns(List<CampaignEx> list) {
        CampaignEx campaignEx;
        String currentLocalRid;
        this.f125887D = list;
        if (list != null) {
            try {
                if (list.size() <= 0 || (campaignEx = list.get(0)) == null) {
                    currentLocalRid = "";
                } else {
                    currentLocalRid = campaignEx.getCurrentLocalRid();
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        } else {
            currentLocalRid = "";
        }
        if (!TextUtils.isEmpty(currentLocalRid)) {
            this.f125900Q = C16457d.m112733a().m112736a(currentLocalRid, "");
        }
        if (this.f125900Q == null) {
            this.f125900Q = new C16456c();
        }
        this.f125900Q.m112698c(currentLocalRid);
        this.f125900Q.m112694b(list);
    }

    public void setChoiceOneCallback(InterfaceC17258d interfaceC17258d) {
        this.f125899P = interfaceC17258d;
    }

    public void setDeveloperExtraData(String str) {
        this.f125898O = str;
    }

    public void setJSFactory(C17503b c17503b) {
        this.f127029w = c17503b;
    }

    public void setNotchPadding(int i3, int i4, int i5, int i6, int i7) {
        TextView textView;
        FrameLayout.LayoutParams layoutParams;
        try {
            String strM113169a = C16521s.m113169a(i3, i4, i5, i6, i7);
            C16489af.m112967b(f125883a, strM113169a);
            WindVaneWebView windVaneWebView = this.f125908f;
            if (windVaneWebView != null && (windVaneWebView.getObject() instanceof C17397k) && !TextUtils.isEmpty(strM113169a)) {
                ((C17397k) this.f125908f.getObject()).mo115526b(strM113169a);
                C16633g.m113557a().m113559a((WebView) this.f125908f, "oncutoutfetched", Base64.encodeToString(strM113169a.getBytes(), 0));
            }
            List<CampaignEx> list = this.f125887D;
            if (list != null && list.size() > 0) {
                try {
                    if (this.f125887D.get(0).isDynamicView() && (textView = this.f125911x) != null && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                        if (i4 > 0) {
                            layoutParams.leftMargin = i4;
                        }
                        if (i5 > 0) {
                            layoutParams.rightMargin = i5;
                        }
                        if (i6 > 0) {
                            layoutParams.topMargin = i6;
                        }
                        if (i7 > 0) {
                            layoutParams.bottomMargin = i7;
                        }
                        this.f125911x.setLayoutParams(layoutParams);
                        if (this.f125912y != null) {
                            try {
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f125912y.getLayoutParams());
                                layoutParams2.leftMargin = layoutParams.rightMargin;
                                layoutParams2.topMargin = layoutParams.topMargin;
                                this.f125912y.setLayoutParams(layoutParams2);
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                } catch (Exception e4) {
                    C16489af.m112967b(f125883a, e4.getMessage());
                }
            }
            C17200d.m114947c().m114899a(i3, i4, i5, i6, i7);
            LinkedHashMap<String, View> linkedHashMapM114909b = C17200d.m114947c().m114909b(this.f127016j, this.f125894K);
            if (linkedHashMapM114909b == null || linkedHashMapM114909b.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM114909b.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).setNotchPadding(i4, i5, i6, i7);
                }
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).setNotchPadding(i3, i4, i5, i6, i7);
                }
                if ((view instanceof WindVaneWebView) && !TextUtils.isEmpty(strM113169a)) {
                    C16633g.m113557a().m113561a(view, "oncutoutfetched", Base64.encodeToString(strM113169a.getBytes(), 0));
                }
            }
        } catch (Throwable th) {
            C16489af.m112964a(f125883a, th.getMessage());
        }
    }

    public void setShowRewardVideoListener(InterfaceC17246h interfaceC17246h) {
        this.f125890G = interfaceC17246h;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f125902S = mediaEvents;
    }
}
