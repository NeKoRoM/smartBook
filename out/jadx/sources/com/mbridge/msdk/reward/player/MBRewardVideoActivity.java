package com.mbridge.msdk.reward.player;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.p226a.C16160b;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.reward.adapter.RewardUnitCacheManager;
import com.mbridge.msdk.reward.p309b.C17049a;
import com.mbridge.msdk.reward.p310c.p311a.C17052a;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.video.dynview.p319a.C17248a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17255a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.video.p315bt.module.MBTempContainer;
import com.mbridge.msdk.video.p315bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a;
import com.mbridge.msdk.video.p315bt.module.p318b.C17240b;
import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h;
import com.mbridge.msdk.video.signal.activity.AbstractJSActivity;
import com.mbridge.msdk.video.signal.factory.C17503b;
import com.mbridge.msdk.video.signal.p338a.C17397k;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.download.C17529j;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class MBRewardVideoActivity extends AbstractJSActivity {
    public static String INTENT_EXTRADATA = "extraData";
    public static String INTENT_ISBID = "isBid";
    public static String INTENT_ISBIG_OFFER = "isBigOffer";
    public static String INTENT_ISIV = "isIV";
    public static String INTENT_IVREWARD_MODETYPE = "ivRewardMode";
    public static String INTENT_IVREWARD_VALUE = "ivRewardValue";
    public static String INTENT_IVREWARD_VALUETYPE = "ivRewardValueType";
    public static String INTENT_LOCAL_REQUEST_ID = "lRid";
    public static String INTENT_MUTE = "mute";
    public static String INTENT_REWARD = "reward";
    public static String INTENT_UNITID = "unitId";
    public static String INTENT_USERID = "userId";
    public static String SAVE_STATE_KEY_REPORT = "hasRelease";

    /* JADX INFO: renamed from: A */
    private boolean f125403A;

    /* JADX INFO: renamed from: I */
    private String f125411I;

    /* JADX INFO: renamed from: J */
    private C16456c f125412J;

    /* JADX INFO: renamed from: L */
    private boolean f125414L;

    /* JADX INFO: renamed from: a */
    private String f125425a;

    /* JADX INFO: renamed from: b */
    private String f125426b;

    /* JADX INFO: renamed from: c */
    private String f125427c;

    /* JADX INFO: renamed from: d */
    private C17513c f125428d;

    /* JADX INFO: renamed from: h */
    private int f125432h;

    /* JADX INFO: renamed from: i */
    private int f125433i;

    /* JADX INFO: renamed from: j */
    private int f125434j;

    /* JADX INFO: renamed from: m */
    private InterfaceC17246h f125437m;

    /* JADX INFO: renamed from: n */
    private C17519c f125438n;

    /* JADX INFO: renamed from: q */
    private C17520a f125441q;

    /* JADX INFO: renamed from: r */
    private CampaignEx f125442r;

    /* JADX INFO: renamed from: s */
    private List<C17520a> f125443s;

    /* JADX INFO: renamed from: t */
    private List<CampaignEx> f125444t;

    /* JADX INFO: renamed from: u */
    private MBTempContainer f125445u;

    /* JADX INFO: renamed from: v */
    private MBridgeBTContainer f125446v;

    /* JADX INFO: renamed from: w */
    private WindVaneWebView f125447w;

    /* JADX INFO: renamed from: x */
    private InterfaceC17237a f125448x;

    /* JADX INFO: renamed from: y */
    private String f125449y;

    /* JADX INFO: renamed from: z */
    private String f125450z;

    /* JADX INFO: renamed from: e */
    private int f125429e = 2;

    /* JADX INFO: renamed from: f */
    private boolean f125430f = false;

    /* JADX INFO: renamed from: g */
    private boolean f125431g = false;

    /* JADX INFO: renamed from: k */
    private boolean f125435k = false;

    /* JADX INFO: renamed from: l */
    private boolean f125436l = false;

    /* JADX INFO: renamed from: o */
    private boolean f125439o = false;

    /* JADX INFO: renamed from: p */
    private boolean f125440p = false;

    /* JADX INFO: renamed from: B */
    private int f125404B = 1;

    /* JADX INFO: renamed from: C */
    private int f125405C = 0;

    /* JADX INFO: renamed from: D */
    private int f125406D = 0;

    /* JADX INFO: renamed from: E */
    private int f125407E = 0;

    /* JADX INFO: renamed from: F */
    private int f125408F = 0;

    /* JADX INFO: renamed from: G */
    private int f125409G = 0;

    /* JADX INFO: renamed from: H */
    private int f125410H = 0;

    /* JADX INFO: renamed from: K */
    private boolean f125413K = false;

    /* JADX INFO: renamed from: M */
    private AdSession f125415M = null;

    /* JADX INFO: renamed from: N */
    private MediaEvents f125416N = null;

    /* JADX INFO: renamed from: O */
    private AdEvents f125417O = null;

    /* JADX INFO: renamed from: P */
    private long f125418P = 0;

    /* JADX INFO: renamed from: Q */
    private String f125419Q = "";

    /* JADX INFO: renamed from: R */
    private boolean f125420R = false;

    /* JADX INFO: renamed from: S */
    private boolean f125421S = false;

    /* JADX INFO: renamed from: T */
    private boolean f125422T = false;

    /* JADX INFO: renamed from: U */
    private InterfaceC17255a f125423U = new InterfaceC17255a() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.1
        @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17255a
        /* JADX INFO: renamed from: a */
        public final void mo114531a(Map<String, Object> map) {
            if (map == null) {
                return;
            }
            if (map.containsKey(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                MBRewardVideoActivity.this.f125429e = ((Integer) map.get(CampaignEx.JSON_NATIVE_VIDEO_MUTE)).intValue();
            }
            if (map.containsKey(C14170v8.h.f104147L)) {
                int iIntValue = ((Integer) map.get(C14170v8.h.f104147L)).intValue();
                if (MBRewardVideoActivity.this.f125444t == null || MBRewardVideoActivity.this.f125444t.size() <= 0 || iIntValue < 1) {
                    return;
                }
                MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
                mBRewardVideoActivity.f125442r = (CampaignEx) mBRewardVideoActivity.f125444t.get(iIntValue);
                MBRewardVideoActivity.m114507b(MBRewardVideoActivity.this);
                int i3 = iIntValue - 1;
                if (MBRewardVideoActivity.this.f125444t.get(i3) != null) {
                    MBRewardVideoActivity.this.f125405C -= ((CampaignEx) MBRewardVideoActivity.this.f125444t.get(i3)).getVideoLength();
                }
                MBRewardVideoActivity mBRewardVideoActivity2 = MBRewardVideoActivity.this;
                MBRewardVideoActivity.this.f125442r.setVideoCompleteTime(mBRewardVideoActivity2.m114496a(mBRewardVideoActivity2.f125442r.getVideoCompleteTime(), MBRewardVideoActivity.this.f125404B));
                MBRewardVideoActivity.this.f125442r.setShowIndex(MBRewardVideoActivity.this.f125404B);
                MBRewardVideoActivity.this.f125442r.setShowType(1);
                MBRewardVideoActivity mBRewardVideoActivity3 = MBRewardVideoActivity.this;
                mBRewardVideoActivity3.m114510b(mBRewardVideoActivity3.f125442r);
            }
        }
    };

    /* JADX INFO: renamed from: V */
    private InterfaceC17258d f125424V = new InterfaceC17258d() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.2
        @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d
        public final void countDownClick() {
            if (MBRewardVideoActivity.this.f125446v != null) {
                new C17268b().m115214b(MBRewardVideoActivity.this.f125446v, 500L);
            }
            MBRewardVideoActivity.this.f125435k = true;
            MBRewardVideoActivity.this.m114509b();
            if (MBRewardVideoActivity.this.f125445u != null) {
                MBRewardVideoActivity.this.f125445u.setNotchPadding(MBRewardVideoActivity.this.f125410H, MBRewardVideoActivity.this.f125406D, MBRewardVideoActivity.this.f125408F, MBRewardVideoActivity.this.f125407E, MBRewardVideoActivity.this.f125409G);
            }
        }

        @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d
        public final void itemClick(CampaignEx campaignEx) {
            if (campaignEx == null) {
                MBRewardVideoActivity.this.m114504a("campaign is null");
                return;
            }
            if (MBRewardVideoActivity.this.f125446v != null) {
                new C17268b().m115214b(MBRewardVideoActivity.this.f125446v, 500L);
            }
            MBRewardVideoActivity.this.f125442r = campaignEx;
            MBRewardVideoActivity.this.f125442r.setShowType(2);
            MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
            mBRewardVideoActivity.m114510b(mBRewardVideoActivity.f125442r);
        }
    };

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.player.MBRewardVideoActivity$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class RunnableC17060a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final List<C17520a> f125455a;

        /* JADX INFO: renamed from: b */
        private final String f125456b;

        /* JADX INFO: renamed from: c */
        private final String f125457c;

        public RunnableC17060a(List<C17520a> list, String str, String str2) {
            this.f125455a = list;
            this.f125456b = str;
            this.f125457c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                List<C17520a> list = this.f125455a;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (C17520a c17520a : this.f125455a) {
                    if (c17520a != null && c17520a.m115937l() != null) {
                        CampaignEx campaignExM115937l = c17520a.m115937l();
                        try {
                            AppletModelManager.getInstance().remove(campaignExM115937l);
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112968b("MBRewardVideoActivity", "AppletModelManager remove error", e3);
                            }
                        }
                        String str = campaignExM115937l.getRequestId() + campaignExM115937l.getId() + campaignExM115937l.getVideoUrlEncode();
                        C17529j c17529jM115958c = C17521b.getInstance().m115958c(this.f125456b);
                        if (c17529jM115958c != null) {
                            try {
                                c17529jM115958c.m116026b(str);
                            } catch (Exception e4) {
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("DownLoadManager", e4.getMessage());
                                }
                            }
                        }
                        if (campaignExM115937l.getRewardTemplateMode() != null) {
                            if (!TextUtils.isEmpty(campaignExM115937l.getRewardTemplateMode().m112255e())) {
                                C17509a.m115711b(this.f125456b + "_" + campaignExM115937l.getId() + "_" + this.f125457c + "_" + campaignExM115937l.getRewardTemplateMode().m112255e());
                                C17509a.m115709b(campaignExM115937l.getAdType(), campaignExM115937l);
                            }
                            if (!TextUtils.isEmpty(campaignExM115937l.getCMPTEntryUrl())) {
                                C17509a.m115711b(this.f125456b + "_" + this.f125457c + "_" + campaignExM115937l.getCMPTEntryUrl());
                            }
                            C17510a.m115721a().m115728a(campaignExM115937l);
                        }
                    }
                }
            } catch (Exception e5) {
                C16489af.m112964a("MBRewardVideoActivity", e5.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.player.MBRewardVideoActivity$b */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class RunnableC17061b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final List<C17520a> f125458a;

        /* JADX INFO: renamed from: b */
        private final String f125459b;

        public RunnableC17061b(String str, List<C17520a> list) {
            this.f125458a = list;
            this.f125459b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                List<C17520a> list = this.f125458a;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (C17520a c17520a : this.f125458a) {
                    if (c17520a != null && c17520a.m115937l() != null) {
                        C17510a.m115721a().m115729a(c17520a.m115937l(), this.f125459b);
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m114496a(int i3, int i4) {
        List<CampaignEx> list = this.f125444t;
        if (list == null || list.size() == 0) {
            return i3;
        }
        int videoLength = 0;
        int videoCompleteTime = 0;
        for (int i5 = 0; i5 < this.f125444t.size(); i5++) {
            if (this.f125444t.get(0) != null) {
                if (i5 == 0) {
                    videoCompleteTime = this.f125444t.get(0).getVideoCompleteTime();
                }
                videoLength += this.f125444t.get(i5).getVideoLength();
            }
        }
        if (i4 == 1) {
            if (i3 == 0) {
                if (videoLength >= 45) {
                    return 45;
                }
            } else if (videoLength > i3) {
                if (i3 > 45) {
                    return 45;
                }
                return i3;
            }
            return videoLength;
        }
        int videoLength2 = 0;
        for (int i6 = 0; i6 < i4 - 1; i6++) {
            if (this.f125444t.get(i6) != null) {
                videoLength2 += this.f125444t.get(i6).getVideoLength();
            }
        }
        if (videoCompleteTime > videoLength2) {
            return videoCompleteTime - videoLength2;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private void m114501a() {
        try {
            ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
            BitmapDrawable bitmapDrawableM111970a = C16315c.m112030m().m111970a(this.f125425a, this.f125430f ? 287 : 94);
            if (bitmapDrawableM111970a != null) {
                ImageView imageView = new ImageView(C16315c.m112030m().m111984c());
                C16494ak.m113023a(imageView, bitmapDrawableM111970a, getResources().getDisplayMetrics());
                ((ViewGroup) ((ViewGroup) ((ViewGroup) viewGroup.getChildAt(0)).getChildAt(1)).getChildAt(0)).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114502a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.isActiveOm() && this.f125415M == null) {
                    AdSession adSessionM111217a = C16160b.m111217a(getApplicationContext(), false, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.f125425a, campaignEx.getVideoUrlEncode(), campaignEx.getRequestIdNotice());
                    this.f125415M = adSessionM111217a;
                    if (adSessionM111217a != null) {
                        this.f125417O = AdEvents.createAdEvents(adSessionM111217a);
                        this.f125416N = MediaEvents.createMediaEvents(this.f125415M);
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114504a(String str) {
        C16489af.m112967b("MBRewardVideoActivity", str);
        m114512b(this.f125444t);
        InterfaceC17246h interfaceC17246h = this.f125437m;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114084a(this.f125412J, str);
        }
        finish();
    }

    /* JADX INFO: renamed from: a */
    private void m114505a(List<CampaignEx> list) {
        int dynamicTempCode;
        if (list == null) {
            m114504a("no available campaign");
            return;
        }
        if (list.size() == 0) {
            m114504a("no available campaign");
            return;
        }
        if (list.get(0) != null) {
            dynamicTempCode = list.get(0).getDynamicTempCode();
            this.f125411I = list.get(0).getCurrentLocalRid();
        } else {
            dynamicTempCode = 0;
        }
        if (dynamicTempCode != 5) {
            m114514c();
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null) {
                this.f125405C += campaignEx.getVideoLength();
            }
        }
        CampaignEx campaignEx2 = list.get(0);
        if (campaignEx2 == null) {
            m114504a("campaign is less");
            return;
        }
        int iM114496a = m114496a(campaignEx2.getVideoCompleteTime(), this.f125404B);
        this.f125442r = campaignEx2;
        campaignEx2.setCampaignIsFiltered(true);
        this.f125404B = 1;
        this.f125442r.setVideoCompleteTime(iM114496a);
        this.f125442r.setShowIndex(this.f125404B);
        this.f125442r.setShowType(1);
        m114510b(this.f125442r);
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ int m114507b(MBRewardVideoActivity mBRewardVideoActivity) {
        int i3 = mBRewardVideoActivity.f125404B;
        mBRewardVideoActivity.f125404B = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m114509b() {
        List<CampaignEx> list;
        RewardPlus rewardPlus;
        CampaignEx campaignEx;
        List<CampaignEx> list2;
        int iFindID = findID("mbridge_temp_container");
        if (iFindID < 0) {
            m114504a("no id mbridge_bt_container in mbridge_more_offer_activity layout");
        }
        MBTempContainer mBTempContainer = (MBTempContainer) findViewById(iFindID);
        this.f125445u = mBTempContainer;
        if (mBTempContainer == null) {
            m114504a("env error");
        }
        List<CampaignEx> list3 = this.f125444t;
        if (list3 == null || list3.size() <= 0 || !this.f125444t.get(0).isDynamicView()) {
            this.f125445u.setVisibility(0);
        } else {
            new C17268b().m115216c(this.f125445u, 500L);
        }
        changeHalfScreenPadding(-1);
        this.f125445u.setActivity(this);
        this.f125445u.setBidCampaign(this.f125431g);
        this.f125445u.setBigOffer(this.f125435k);
        this.f125445u.setUnitId(this.f125425a);
        this.f125445u.setCampaign(this.f125442r);
        if (this.f125442r.getDynamicTempCode() == 5 && (list2 = this.f125444t) != null && list2.size() > 1) {
            View viewFindViewById = findViewById(findID("mbridge_reward_root_container"));
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(-16777216);
            }
            this.f125445u.removeAllViews();
            this.f125445u.setCampOrderViewData(this.f125444t, this.f125405C);
            this.f125445u.setCamPlayOrderCallback(this.f125423U, this.f125404B);
        }
        this.f125445u.setCampaignDownLoadTask(this.f125441q);
        this.f125445u.setIV(this.f125430f);
        CampaignEx campaignEx2 = this.f125442r;
        if (campaignEx2 == null || campaignEx2.getAdSpaceT() != 2) {
            this.f125445u.setIVRewardEnable(this.f125432h, this.f125433i, this.f125434j);
        } else {
            this.f125445u.setIVRewardEnable(0, 0, 0);
        }
        this.f125445u.setMute(this.f125429e);
        CampaignEx campaignEx3 = this.f125442r;
        if (((campaignEx3 != null && (rewardPlus = campaignEx3.getRewardPlus()) != null) || ((list = this.f125444t) != null && list.size() > 0 && this.f125444t.get(0) != null && (rewardPlus = this.f125444t.get(0).getRewardPlus()) != null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            C17513c c17513c = new C17513c(rewardPlus.getName(), rewardPlus.getAmount());
            if (c17513c.m115754b() < 0) {
                c17513c.m115752a(1);
            }
            this.f125428d = c17513c;
        }
        this.f125445u.setReward(this.f125428d);
        this.f125445u.setRewardUnitSetting(this.f125438n);
        this.f125445u.setPlacementId(this.f125426b);
        this.f125445u.setUserId(this.f125427c);
        this.f125445u.setShowRewardListener(this.f125437m);
        this.f125445u.setDeveloperExtraData(this.f125450z);
        this.f125445u.init(this);
        this.f125445u.setAdSession(this.f125415M);
        this.f125445u.setAdEvents(this.f125417O);
        this.f125445u.setVideoEvents(this.f125416N);
        this.f125445u.onCreate();
        if (!C16299b.m111872a() || (campaignEx = this.f125442r) == null) {
            return;
        }
        m114515c(campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m114510b(CampaignEx campaignEx) {
        CampaignEx campaignExM115937l;
        try {
            List<C17520a> list = this.f125443s;
            if (list != null && list.size() > 0) {
                for (C17520a c17520a : this.f125443s) {
                    if (c17520a != null && (campaignExM115937l = c17520a.m115937l()) != null && TextUtils.equals(campaignExM115937l.getId(), campaignEx.getId()) && TextUtils.equals(campaignExM115937l.getRequestId(), campaignEx.getRequestId())) {
                        this.f125441q = c17520a;
                    }
                }
            }
            this.f125435k = true;
            m114509b();
            MBTempContainer mBTempContainer = this.f125445u;
            if (mBTempContainer != null) {
                mBTempContainer.setNotchPadding(this.f125410H, this.f125406D, this.f125408F, this.f125407E, this.f125409G);
            }
        } catch (Exception e3) {
            C16489af.m112967b("MBRewardVideoActivity", e3.getMessage());
            m114504a("more offer to one offer exception");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m114512b(List<CampaignEx> list) {
        CampaignEx campaignEx;
        if (this.f125414L) {
            return;
        }
        if (list == null) {
            try {
                if (this.f125435k) {
                    list = this.f125444t;
                } else {
                    list = new ArrayList<>();
                    List<C17520a> list2 = this.f125443s;
                    if (list2 != null && list2.get(0) != null && this.f125443s.get(0).m115937l() != null) {
                        list.add(this.f125443s.get(0).m115937l());
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
        String currentLocalRid = (list == null || list.isEmpty() || (campaignEx = list.get(0)) == null) ? "" : campaignEx.getCurrentLocalRid();
        if (!TextUtils.isEmpty(currentLocalRid)) {
            this.f125412J = C16457d.m112733a().m112736a(currentLocalRid, "");
        }
        if (this.f125412J == null) {
            this.f125412J = new C16456c();
            C16458e c16458e = new C16458e();
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f125425a);
            c16458e.m112758a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.f125431g ? 1 : 0));
            c16458e.m112758a("adtp", Integer.valueOf(this.f125430f ? 287 : 94));
            c16458e.m112758a("lrid", this.f125411I);
            c16458e.m112758a("his_reason", "show campaign is null");
            this.f125412J.m112686a("2000129", c16458e);
        }
        if (list != null) {
            this.f125412J.m112694b(list);
        }
        this.f125414L = true;
        C17052a.m114486a().m114487a("2000129", this.f125412J);
    }

    /* JADX INFO: renamed from: c */
    private void m114514c() {
        RewardPlus rewardPlus;
        List<CampaignEx> list;
        int iFindID = findID("mbridge_bt_container");
        if (iFindID < 0) {
            m114504a("no mbridge_webview_framelayout in mbridge_more_offer_activity layout");
        }
        MBridgeBTContainer mBridgeBTContainer = (MBridgeBTContainer) findViewById(iFindID);
        this.f125446v = mBridgeBTContainer;
        if (mBridgeBTContainer == null) {
            m114504a("env error");
        }
        this.f125446v.setVisibility(0);
        InterfaceC17237a interfaceC17237aM114517d = m114517d();
        this.f125448x = interfaceC17237aM114517d;
        this.f125446v.setBTContainerCallback(interfaceC17237aM114517d);
        this.f125446v.setShowRewardVideoListener(this.f125437m);
        this.f125446v.setChoiceOneCallback(this.f125424V);
        this.f125446v.setCampaigns(this.f125444t);
        this.f125446v.setCampaignDownLoadTasks(this.f125443s);
        this.f125446v.setRewardUnitSetting(this.f125438n);
        this.f125446v.setUnitId(this.f125425a);
        this.f125446v.setPlacementId(this.f125426b);
        this.f125446v.setUserId(this.f125427c);
        this.f125446v.setActivity(this);
        CampaignEx campaignEx = this.f125442r;
        if (((campaignEx != null && (rewardPlus = campaignEx.getRewardPlus()) != null) || (this.f125444t.get(0) != null && (rewardPlus = this.f125444t.get(0).getRewardPlus()) != null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            C17513c c17513c = new C17513c(rewardPlus.getName(), rewardPlus.getAmount());
            if (c17513c.m115754b() < 0) {
                c17513c.m115752a(1);
            }
            this.f125428d = c17513c;
        }
        this.f125446v.setReward(this.f125428d);
        this.f125446v.setIVRewardEnable(this.f125432h, this.f125433i, this.f125434j);
        this.f125446v.setIV(this.f125430f);
        this.f125446v.setMute(this.f125429e);
        this.f125446v.setJSFactory((C17503b) this.jsFactory);
        this.f125446v.setDeveloperExtraData(this.f125450z);
        this.f125446v.init(this);
        this.f125446v.setAdSession(this.f125415M);
        this.f125446v.setVideoEvents(this.f125416N);
        this.f125446v.setAdEvents(this.f125417O);
        this.f125446v.onCreate(this.f125413K);
        if (!C16299b.m111872a() || (list = this.f125444t) == null || list.size() <= 0 || this.f125444t.get(0) == null) {
            return;
        }
        m114515c(this.f125444t.get(0));
    }

    /* JADX INFO: renamed from: c */
    private void m114515c(CampaignEx campaignEx) {
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC17237a m114517d() {
        if (this.f125448x == null) {
            this.f125448x = new InterfaceC17237a() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.3
                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114532a() {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114083a(MBRewardVideoActivity.this.f125412J);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114533a(int i3, String str, String str2) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114082a(i3, str, str2);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114534a(String str) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114084a(MBRewardVideoActivity.this.f125412J, str);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114535a(String str, String str2) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114086a(str, str2);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114536a(boolean z2, int i3) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114087a(z2, i3);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114537a(boolean z2, C17513c c17513c) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114085a(MBRewardVideoActivity.this.f125412J, z2, c17513c);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: a */
                public final void mo114538a(boolean z2, String str, String str2) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114088a(z2, str, str2);
                    }
                }

                @Override // com.mbridge.msdk.video.p315bt.module.p317a.InterfaceC17237a
                /* JADX INFO: renamed from: b */
                public final void mo114539b(String str, String str2) {
                    if (MBRewardVideoActivity.this.f125437m != null) {
                        MBRewardVideoActivity.this.f125437m.mo114089b(str, str2);
                    }
                }
            };
        }
        return this.f125448x;
    }

    /* JADX INFO: renamed from: d */
    private void m114518d(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                C16404b.m112516a(C16315c.m112030m().m111984c());
                campaignEx.getImageUrl();
            }
            if (TextUtils.isEmpty(campaignEx.getIconUrl())) {
                return;
            }
            C16404b.m112516a(C16315c.m112030m().m111984c());
            campaignEx.getIconUrl();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m114520e() {
        try {
            List<CampaignEx> list = this.f125444t;
            if (list != null && list.size() > 0) {
                Iterator<CampaignEx> it = this.f125444t.iterator();
                while (it.hasNext()) {
                    m114518d(it.next());
                }
            }
            CampaignEx campaignEx = this.f125442r;
            if (campaignEx != null) {
                m114518d(campaignEx);
            }
        } catch (Throwable th) {
            C16489af.m112967b("MBRewardVideoActivity", th.getMessage());
        }
    }

    public void changeHalfScreenPadding(int i3) {
        int iM113064e;
        int iM113066f;
        int iM113066f2;
        float f3;
        try {
            CampaignEx campaignEx = this.f125442r;
            if (campaignEx == null || campaignEx.getAdSpaceT() != 2) {
                return;
            }
            getWindow().getDecorView().setBackgroundColor(-1728053248);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f125445u.getLayoutParams();
            layoutParams.gravity = 17;
            if (this.f125442r.getRewardTemplateMode().m112251b() == 0) {
                if (i3 == 2) {
                    iM113064e = (int) (C16494ak.m113064e(this) * 0.6f);
                    iM113066f2 = C16494ak.m113066f(this);
                    f3 = iM113066f2 * 0.6f;
                } else {
                    iM113064e = (int) (C16494ak.m113064e(this) * 0.6f);
                    iM113066f = C16494ak.m113066f(this);
                    f3 = iM113066f * 0.7f;
                }
            } else if (this.f125442r.getRewardTemplateMode().m112251b() == 2) {
                iM113064e = (int) (C16494ak.m113064e(this) * 0.6f);
                iM113066f2 = C16494ak.m113066f(this);
                f3 = iM113066f2 * 0.6f;
            } else {
                iM113064e = (int) (C16494ak.m113064e(this) * 0.6f);
                iM113066f = C16494ak.m113066f(this);
                f3 = iM113066f * 0.7f;
            }
            int i4 = (int) f3;
            layoutParams.height = iM113064e;
            layoutParams.width = i4;
            this.f125445u.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C16489af.m112967b("MBRewardVideoActivity", th.getMessage());
        }
    }

    public int findID(String str) {
        return C16526x.m113181a(getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return C16526x.m113181a(getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    @Override // android.app.Activity
    public void finish() {
        this.f125421S = true;
        if (this.f125415M != null) {
            C16489af.m112967b("omsdk", "mbrewardvideoac finish");
            this.f125415M.removeAllFriendlyObstructions();
            this.f125415M.finish();
            this.f125415M = null;
        }
        C16315c.m112030m().m111981b(0);
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.f125445u = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.f125446v = null;
        }
        C16320b.m112084a().m112103c(this.f125425a);
        super.finish();
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity
    public void onBackPressed() {
        this.f125422T = true;
        super.onBackPressed();
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onBackPressed();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onBackPressed();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f125445u != null) {
            changeHalfScreenPadding(configuration.orientation);
            this.f125445u.onConfigurationChanged(configuration);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onConfigurationChanged(configuration);
        }
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        List<C17520a> list;
        String cMPTEntryUrl = "";
        super.onCreate(bundle);
        MBridgeConstans.isRewardActivityShowing = true;
        C16315c.m112030m().m111973a(this);
        this.f125418P = SystemClock.elapsedRealtime();
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = "onCreate";
        } else {
            str = this.f125419Q + "_onCreate";
        }
        this.f125419Q = str;
        try {
            Intent intent = getIntent();
            this.f125425a = intent.getStringExtra(INTENT_UNITID);
            this.f125426b = intent.getStringExtra(MBridgeConstans.PLACEMENT_ID);
            this.f125428d = C17513c.m115749b(intent.getStringExtra(INTENT_REWARD));
            this.f125427c = intent.getStringExtra(INTENT_USERID);
            this.f125429e = intent.getIntExtra(INTENT_MUTE, 2);
            this.f125430f = intent.getBooleanExtra(INTENT_ISIV, false);
            C16315c.m112030m().m111981b(this.f125430f ? 287 : 94);
            this.f125431g = intent.getBooleanExtra(INTENT_ISBID, false);
            this.f125450z = intent.getStringExtra(INTENT_EXTRADATA);
            boolean booleanExtra = intent.getBooleanExtra("is_refactor", false);
            this.f125413K = booleanExtra;
            if (booleanExtra) {
                this.f125437m = MBridgeGlobalCommon.showRewardListenerMap.get(this.f125425a);
            } else {
                this.f125437m = C17049a.f125278f.get(this.f125425a);
            }
            if (this.f125430f) {
                this.f125432h = intent.getIntExtra(INTENT_IVREWARD_MODETYPE, 0);
                this.f125433i = intent.getIntExtra(INTENT_IVREWARD_VALUETYPE, 0);
                this.f125434j = intent.getIntExtra(INTENT_IVREWARD_VALUE, 0);
            }
            this.f125435k = intent.getBooleanExtra(INTENT_ISBIG_OFFER, false);
            this.f125443s = C17521b.getInstance().m115955b(this.f125425a);
            this.f125444t = C17521b.getInstance().m115947a(this.f125425a);
            int iFindLayout = findLayout("mbridge_more_offer_activity");
            if (iFindLayout < 0) {
                m114504a("no mbridge_more_offer_activity layout");
                return;
            }
            setContentView(iFindLayout);
            if (TextUtils.isEmpty(this.f125425a)) {
                m114504a("data empty error");
                return;
            }
            C17503b c17503b = new C17503b(this);
            this.jsFactory = c17503b;
            registerJsFactory(c17503b);
            if (this.f125437m == null) {
                m114504a("showRewardListener is null");
                return;
            }
            C17519c c17519c = RewardUnitCacheManager.getInstance().get(this.f125426b, this.f125425a);
            this.f125438n = c17519c;
            if (c17519c == null) {
                C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), this.f125425a);
                this.f125438n = c17519cM115785a;
                if (c17519cM115785a == null) {
                    this.f125438n = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f125425a, this.f125430f);
                }
            }
            C17519c c17519c2 = this.f125438n;
            if (c17519c2 != null) {
                this.f125428d.m115752a(c17519c2.m115846m());
                this.f125428d.m115753a(this.f125438n.m115848n());
            }
            C17513c c17513c = this.f125428d;
            if (c17513c != null && c17513c.m115754b() <= 0) {
                this.f125428d.m115752a(1);
            }
            int iM113181a = C16526x.m113181a(this, "mbridge_reward_activity_open", "anim");
            int iM113181a2 = C16526x.m113181a(this, "mbridge_reward_activity_stay", "anim");
            if (iM113181a > 1 && iM113181a2 > 1) {
                overridePendingTransition(iM113181a, iM113181a2);
            }
            if (bundle != null) {
                try {
                    this.f125440p = bundle.getBoolean(SAVE_STATE_KEY_REPORT);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            C16489af.m112964a("DynamicViewCampaignResourceDownloader", "进入 show，大模板 " + this.f125435k);
            if (!this.f125435k) {
                List<C17520a> list2 = this.f125443s;
                if (list2 != null && list2.size() > 0) {
                    this.f125441q = this.f125443s.get(0);
                }
                C17520a c17520a = this.f125441q;
                if (c17520a != null) {
                    this.f125442r = c17520a.m115937l();
                    this.f125441q.m115929e(true);
                    this.f125441q.m115930f(false);
                    CampaignEx campaignEx = this.f125442r;
                    if (campaignEx != null) {
                        this.f125411I = campaignEx.getCurrentLocalRid();
                        this.f125442r.setShowIndex(1);
                        this.f125442r.setShowType(1);
                        C17049a.f125275b = this.f125442r.getEcppv();
                        C16191c.m111603a(C16315c.m112030m().m111984c(), this.f125442r.getMaitve(), this.f125442r.getMaitve_src());
                    }
                }
                if (this.f125441q == null || this.f125442r == null || this.f125428d == null) {
                    m114504a("data empty error");
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f125442r);
                m114512b(arrayList);
                m114502a(this.f125442r);
                m114509b();
                if (C16299b.m111872a()) {
                    return;
                }
                m114501a();
                return;
            }
            m114512b(this.f125444t);
            this.f125449y = "";
            List<CampaignEx> list3 = this.f125444t;
            if (list3 != null && list3.size() > 0) {
                CampaignEx campaignEx2 = this.f125444t.get(0);
                m114502a(campaignEx2);
                cMPTEntryUrl = campaignEx2.getCMPTEntryUrl();
                this.f125449y = campaignEx2.getRequestId();
                this.f125411I = campaignEx2.getCurrentLocalRid();
                C17049a.f125275b = campaignEx2.getEcppv();
                C16191c.m111603a(C16315c.m112030m().m111984c(), campaignEx2.getMaitve(), campaignEx2.getMaitve_src());
            }
            C17509a.a aVarM115705a = C17509a.m115705a(this.f125425a + "_" + this.f125449y + "_" + cMPTEntryUrl);
            WindVaneWebView windVaneWebViewM115715a = aVarM115705a != null ? aVarM115705a.m115715a() : null;
            this.f125447w = windVaneWebViewM115715a;
            if (windVaneWebViewM115715a == null) {
                if (this.f125441q == null && (list = this.f125443s) != null && list.size() > 0) {
                    this.f125441q = this.f125443s.get(0);
                }
                if (this.f125441q == null) {
                    C17521b c17521b = C17521b.getInstance();
                    int i3 = this.f125430f ? 287 : 94;
                    String str2 = this.f125425a;
                    boolean z2 = this.f125431g;
                    C17529j c17529jM115958c = c17521b.m115958c(str2);
                    this.f125441q = c17529jM115958c != null ? c17529jM115958c.m116024b(i3, z2) : null;
                }
                C17520a c17520a2 = this.f125441q;
                if (c17520a2 != null) {
                    this.f125442r = c17520a2.m115937l();
                    this.f125441q.m115929e(true);
                    this.f125441q.m115930f(false);
                }
                if (this.f125441q != null && this.f125442r != null && this.f125428d != null) {
                    this.f125435k = false;
                    List<CampaignEx> listM115724a = C17510a.m115721a().m115724a(this.f125444t);
                    if (listM115724a == null) {
                        m114504a("no available campaign");
                        return;
                    }
                    int size = listM115724a.size();
                    if (size == 0) {
                        m114504a("no available campaign");
                        return;
                    }
                    if (listM115724a.get(0) == null || !listM115724a.get(0).isDynamicView()) {
                        m114509b();
                    } else if (size == 1) {
                        CampaignEx campaignEx3 = listM115724a.get(0);
                        this.f125442r = campaignEx3;
                        if (campaignEx3 != null) {
                            this.f125411I = campaignEx3.getCurrentLocalRid();
                            this.f125442r.setCampaignIsFiltered(true);
                        }
                        m114510b(this.f125442r);
                    } else {
                        m114505a(listM115724a);
                    }
                }
                m114504a("data empty error");
                return;
            }
            m114502a(this.f125444t.get(0));
            WindVaneWebView windVaneWebView = this.f125447w;
            if (windVaneWebView != null) {
                try {
                    C17397k c17397k = (C17397k) windVaneWebView.getObject();
                    c17397k.mo115518a(this.f125417O);
                    c17397k.mo115519a(this.f125415M);
                    c17397k.mo115520a(this.f125416N);
                    this.f125447w.setObject(c17397k);
                } catch (Exception e4) {
                    C16489af.m112967b("MBRewardVideoActivity", e4.getMessage());
                }
            }
            m114514c();
            if (C16299b.m111872a()) {
                return;
            }
            m114501a();
        } catch (Throwable th) {
            m114512b(this.f125444t);
            m114504a("onCreate error" + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onDestroy() {
        String str;
        InterfaceC17246h interfaceC17246h;
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = "onDestroy";
        } else {
            str = this.f125419Q + "_onDestroy";
        }
        this.f125419Q = str;
        super.onDestroy();
        InterfaceC17246h interfaceC17246h2 = this.f125437m;
        if (interfaceC17246h2 != null && (interfaceC17246h2 instanceof C17240b)) {
            try {
                C17240b c17240b = (C17240b) interfaceC17246h2;
                if (!c17240b.f126014b && !c17240b.f126015c) {
                    this.f125420R = true;
                }
            } catch (Throwable th) {
                C16489af.m112967b("MBRewardVideoActivity", th.getMessage());
            }
        }
        C16458e c16458e = new C16458e();
        c16458e.m112758a("activity_life_cycle", TextUtils.isEmpty(this.f125419Q) ? "unKnown" : this.f125419Q);
        c16458e.m112758a("activity_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.f125418P));
        c16458e.m112758a("is_unexpected_destroy", Integer.valueOf(this.f125420R ? 1 : 2));
        c16458e.m112758a("is_listener_null", Integer.valueOf(this.f125437m == null ? 1 : 2));
        c16458e.m112758a("is_called_finish", Integer.valueOf(this.f125421S ? 1 : 2));
        c16458e.m112758a("is_back_pressed", Integer.valueOf(this.f125422T ? 1 : 2));
        C16457d.m112733a().m112742a("2000151", this.f125442r, c16458e);
        try {
            if (this.f125420R && (interfaceC17246h = this.f125437m) != null) {
                interfaceC17246h.mo114084a(this.f125412J, "show fail : unexpected destroy");
            }
        } catch (Throwable th2) {
            C16489af.m112967b("MBRewardVideoActivity", th2.getMessage());
        }
        C17383b.m115508a(this.f125425a);
        m114520e();
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.f125445u = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.f125446v = null;
        }
        this.f125423U = null;
        this.f125424V = null;
        C16320b.m112084a().m112103c(this.f125425a + "_1");
        C16320b.m112084a().m112103c(this.f125425a + "_2");
        C16416a.m112553b().execute(new RunnableC17060a(this.f125443s, this.f125425a, this.f125449y));
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity
    public void onPause() {
        String str;
        super.onPause();
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = C14170v8.h.f104201t0;
        } else {
            str = this.f125419Q + "_onPause";
        }
        this.f125419Q = str;
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onPause();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onPause();
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        String str;
        super.onRestart();
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = "onRestart";
        } else {
            str = this.f125419Q + "_onRestart";
        }
        this.f125419Q = str;
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onRestart();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onRestart();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onResume() {
        String str;
        MBridgeVideoView mBridgeVideoView;
        super.onResume();
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = C14170v8.h.f104203u0;
        } else {
            str = this.f125419Q + "_onResume";
        }
        this.f125419Q = str;
        if (C16320b.f122820c) {
            MBTempContainer mBTempContainer = this.f125445u;
            if (mBTempContainer == null || (mBridgeVideoView = mBTempContainer.mbridgeVideoView) == null) {
                return;
            }
            mBridgeVideoView.setCover(false);
            return;
        }
        C16315c.m112030m().m111973a(this);
        try {
            C16416a.m112553b().execute(new RunnableC17061b(this.f125425a, this.f125443s));
        } catch (Throwable th) {
            C16489af.m112967b("MBRewardVideoActivity", th.getMessage());
        }
        MBTempContainer mBTempContainer2 = this.f125445u;
        if (mBTempContainer2 != null) {
            mBTempContainer2.onResume();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onResume();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean(SAVE_STATE_KEY_REPORT, this.f125440p);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        String str;
        super.onStart();
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = "onStart";
        } else {
            str = this.f125419Q + "_onStart";
        }
        this.f125419Q = str;
        if (C16320b.f122820c) {
            return;
        }
        new InterfaceC16318a() { // from class: com.mbridge.msdk.reward.player.MBRewardVideoActivity.4
            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public final void close() {
                MBRewardVideoActivity.this.onResume();
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public final void showed() {
                MBRewardVideoActivity.this.onPause();
            }

            @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
            public final void summit(String str2) {
                MBRewardVideoActivity.this.onResume();
            }
        };
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onStart();
            this.f125442r.setCampaignUnitId(this.f125425a);
            C16320b.m112084a().m112096a(this.f125425a + "_1", this.f125442r);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStart();
            List<CampaignEx> list = this.f125444t;
            if (list != null && list.size() > 0) {
                CampaignEx campaignEx = this.f125444t.get(0);
                campaignEx.setCampaignUnitId(this.f125425a);
                C16320b.m112084a().m112096a(this.f125425a + "_1", campaignEx);
            }
        }
        if (this.f125403A) {
            return;
        }
        C16320b.m112084a().m112089a(this.f125425a + "_1", 1);
        C16320b.m112084a().m112103c(this.f125425a + "_2");
        this.f125403A = true;
    }

    @Override // android.app.Activity
    protected void onStop() {
        String str;
        if (TextUtils.isEmpty(this.f125419Q)) {
            str = "onStop";
        } else {
            str = this.f125419Q + "_onStop";
        }
        this.f125419Q = str;
        MBridgeConstans.isRewardActivityShowing = false;
        super.onStop();
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.onStop();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStop();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        super.setTheme(C16526x.m113181a(this, "mbridge_transparent_theme", TtmlNode.TAG_STYLE));
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity
    public void setTopControllerPadding(int i3, int i4, int i5, int i6, int i7) {
        this.f125406D = i4;
        this.f125408F = i5;
        this.f125407E = i6;
        this.f125409G = i7;
        this.f125410H = i3;
        MBTempContainer mBTempContainer = this.f125445u;
        if (mBTempContainer != null) {
            mBTempContainer.setNotchPadding(i3, i4, i5, i6, i7);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f125446v;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.setNotchPadding(i3, i4, i5, i6, i7);
        }
        C17248a.f126037e = i3;
        C17248a.f126033a = i4;
        C17248a.f126034b = i5;
        C17248a.f126035c = i6;
        C17248a.f126036d = i7;
    }
}
