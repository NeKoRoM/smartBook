package com.mbridge.msdk.reward.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.drive.DriveFile;
import com.json.C14170v8;
import com.json.adapters.mintegral.MintegralAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.entity.C16380d;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p248b.C16304a;
import com.mbridge.msdk.foundation.p248b.C16306c;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p252db.C16324b;
import com.mbridge.msdk.foundation.p252db.C16327e;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16331i;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16402c;
import com.mbridge.msdk.foundation.same.C16410d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p265e.C16430c;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16464g;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.C16624a;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p229c.p231b.C16174a;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.p244e.C16302e;
import com.mbridge.msdk.reward.p308a.C17042a;
import com.mbridge.msdk.reward.p309b.C17049a;
import com.mbridge.msdk.reward.p310c.p311a.C17052a;
import com.mbridge.msdk.reward.p312d.AbstractC17053a;
import com.mbridge.msdk.reward.p312d.C17054b;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.download.C17521b;
import com.mbridge.msdk.videocommon.download.C17527h;
import com.mbridge.msdk.videocommon.download.C17529j;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c */
/* JADX INFO: loaded from: classes14.dex */
public final class C17047c {

    /* JADX INFO: renamed from: A */
    private boolean f125168A;

    /* JADX INFO: renamed from: C */
    private String f125170C;

    /* JADX INFO: renamed from: D */
    private int f125171D;

    /* JADX INFO: renamed from: E */
    private int f125172E;

    /* JADX INFO: renamed from: F */
    private int f125173F;

    /* JADX INFO: renamed from: G */
    private CampaignUnit f125174G;

    /* JADX INFO: renamed from: H */
    private CopyOnWriteArrayList<CampaignEx> f125175H;

    /* JADX INFO: renamed from: K */
    private String f125178K;

    /* JADX INFO: renamed from: L */
    private a f125179L;

    /* JADX INFO: renamed from: S */
    private List<CampaignEx> f125186S;

    /* JADX INFO: renamed from: T */
    private CopyOnWriteArrayList<CampaignEx> f125187T;

    /* JADX INFO: renamed from: U */
    private List<CampaignEx> f125188U;

    /* JADX INFO: renamed from: k */
    private Context f125199k;

    /* JADX INFO: renamed from: l */
    private String f125200l;

    /* JADX INFO: renamed from: m */
    private String f125201m;

    /* JADX INFO: renamed from: n */
    private int f125202n;

    /* JADX INFO: renamed from: o */
    private int f125203o;

    /* JADX INFO: renamed from: p */
    private int f125204p;

    /* JADX INFO: renamed from: q */
    private boolean f125205q;

    /* JADX INFO: renamed from: r */
    private String f125206r;

    /* JADX INFO: renamed from: s */
    private InterfaceC17246h f125207s;

    /* JADX INFO: renamed from: t */
    private volatile InterfaceC17045a f125208t;

    /* JADX INFO: renamed from: u */
    private C17519c f125209u;

    /* JADX INFO: renamed from: z */
    private boolean f125214z;

    /* JADX INFO: renamed from: v */
    private boolean f125210v = false;

    /* JADX INFO: renamed from: w */
    private boolean f125211w = false;

    /* JADX INFO: renamed from: a */
    public Object f125189a = new Object();

    /* JADX INFO: renamed from: x */
    private CopyOnWriteArrayList<CampaignEx> f125212x = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: y */
    private int f125213y = 2;

    /* JADX INFO: renamed from: B */
    private String f125169B = "";

    /* JADX INFO: renamed from: I */
    private boolean f125176I = false;

    /* JADX INFO: renamed from: J */
    private long f125177J = 0;

    /* JADX INFO: renamed from: M */
    private boolean f125180M = false;

    /* JADX INFO: renamed from: N */
    private boolean f125181N = false;

    /* JADX INFO: renamed from: b */
    public String f125190b = "";

    /* JADX INFO: renamed from: c */
    public String f125191c = "";

    /* JADX INFO: renamed from: d */
    public String f125192d = "";

    /* JADX INFO: renamed from: O */
    private Handler f125182O = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.reward.adapter.c.1
        /* JADX WARN: Code duplicated, block: B:110:0x02ef  */
        /* JADX WARN: Code duplicated, block: B:111:0x02f1  */
        /* JADX WARN: Code duplicated, block: B:115:0x0321  */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z2;
            CampaignEx campaignEx;
            int iM112537a;
            C16456c c16456cM114290a = C17047c.this.m114290a(message);
            try {
                try {
                    switch (message.what) {
                        case 1:
                        case 2:
                            C17047c.this.m114358a((String) message.obj, c16456cM114290a);
                            break;
                        case 3:
                            if (C17047c.this.f125208t != null) {
                                C17047c.this.f125208t.mo111707a("campaign is ok", c16456cM114290a);
                            }
                            Message message2 = new Message();
                            message2.what = 5;
                            if (c16456cM114290a != null) {
                                Bundle bundle = new Bundle();
                                bundle.putString("metrics_data_lrid", c16456cM114290a.m112707f());
                                message2.setData(bundle);
                            }
                            sendMessageDelayed(message2, C16393a.f123064L);
                            break;
                        case 4:
                            if (C17047c.this.f125208t != null) {
                                C17047c c17047c = C17047c.this;
                                C17047c.m114306a(c17047c, c17047c.f125200l, C17047c.this.f125186S, C17047c.this.f125168A, "");
                                try {
                                    C16309b c16309bM111942b = C16308a.m111942b(880002, "unknow error in load failed");
                                    Object obj = message.obj;
                                    if (obj == null) {
                                        if (C17047c.this.f125182O != null) {
                                            C17047c.this.f125182O.removeMessages(5);
                                        }
                                        removeMessages(6);
                                        C16489af.m112964a("RewardMVVideoAdapter", "=====================onVideoLoadFail=====================00000");
                                        if (!C17047c.this.f125197i) {
                                            C17047c.this.f125197i = true;
                                            c16309bM111942b = C16308a.m111942b(880002, "errorCode: 3506 errorMessage: data load failed");
                                        }
                                    } else {
                                        String str = (String) obj;
                                        int i3 = message.arg1;
                                        if (TextUtils.isEmpty(str)) {
                                            if (C17047c.this.f125182O != null) {
                                                C17047c.this.f125182O.removeMessages(5);
                                            }
                                            removeMessages(6);
                                            C16489af.m112964a("RewardMVVideoAdapter", "=====================onVideoLoadFail=====================11111");
                                            if (!C17047c.this.f125197i) {
                                                C17047c.this.f125197i = true;
                                                c16309bM111942b = C16308a.m111942b(880002, "errorCode: 3507 errorMessage: data load failed, errorMsg null");
                                            }
                                        } else {
                                            if (C17047c.this.f125182O != null) {
                                                C17047c.this.f125182O.removeMessages(5);
                                            }
                                            removeMessages(6);
                                            if (i3 == 880021) {
                                                c16309bM111942b = C16308a.m111942b(880021, "errorCode: 3507 errorMessage: data load failed, errorMsg is APP ALREADY INSTALLED");
                                            } else if (i3 == 880003 || i3 == 6 || i3 == 7) {
                                                c16309bM111942b = C16308a.m111942b(880003, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + str);
                                            } else {
                                                c16309bM111942b = C16308a.m111942b(880002, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + str);
                                            }
                                        }
                                    }
                                    C17047c.this.f125197i = true;
                                    if (c16456cM114290a != null) {
                                        c16456cM114290a.m112694b(C17047c.this.f125186S);
                                        if (c16456cM114290a.m112727o() == null) {
                                            c16456cM114290a.m112683a(c16309bM111942b);
                                        } else {
                                            c16309bM111942b = c16456cM114290a.m112727o();
                                        }
                                    }
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309bM111942b, c16456cM114290a);
                                } catch (Exception e3) {
                                    if (C17047c.this.f125182O != null) {
                                        C17047c.this.f125182O.removeMessages(5);
                                    }
                                    removeMessages(6);
                                    C17047c c17047c2 = C17047c.this;
                                    C17047c.m114306a(c17047c2, c17047c2.f125200l, C17047c.this.f125186S, C17047c.this.f125168A, "");
                                    C16309b c16309bM111942b2 = C16308a.m111942b(880002, "errorCode: 3508 errorMessage: data load failed, exception is: " + e3.getMessage());
                                    if (c16456cM114290a != null) {
                                        c16456cM114290a.m112694b(C17047c.this.f125186S);
                                        c16456cM114290a.m112683a(c16309bM111942b2);
                                    }
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309bM111942b2, c16456cM114290a);
                                    return;
                                }
                            }
                            break;
                        case 5:
                            if (C17047c.this.f125208t != null) {
                                if (C17047c.this.f125186S != null && C17047c.this.f125186S.size() > 0) {
                                    CampaignEx campaignEx2 = (CampaignEx) C17047c.this.f125186S.get(0);
                                    boolean z3 = !TextUtils.isEmpty(campaignEx2.getCMPTEntryUrl());
                                    int nscpt = campaignEx2.getNscpt();
                                    C17047c c17047c3 = C17047c.this;
                                    if (c17047c3.m114364a((List<CampaignEx>) c17047c3.f125175H, z3, nscpt, true, false)) {
                                        C17047c c17047c4 = C17047c.this;
                                        C17047c.m114305a(c17047c4, c17047c4.f125200l, C17047c.this.f125186S, C17047c.this.f125188U, C17047c.this.f125168A);
                                        sendEmptyMessage(6);
                                        removeMessages(5);
                                        if (!C17047c.this.f125196h) {
                                            C17047c.this.f125196h = true;
                                            C17047c.this.f125208t.mo111709a(C17047c.this.f125175H, c16456cM114290a);
                                        }
                                    }
                                }
                                C17047c c17047c5 = C17047c.this;
                                C17047c.m114306a(c17047c5, c17047c5.f125200l, C17047c.this.f125186S, C17047c.this.f125168A, "");
                                if (C17047c.this.f125182O != null) {
                                    C17047c.this.f125182O.removeMessages(5);
                                    C17047c.this.f125182O.removeMessages(6);
                                }
                                CampaignEx campaignEx3 = (C17047c.this.f125186S == null || C17047c.this.f125186S.size() <= 0) ? null : (CampaignEx) C17047c.this.f125186S.get(0);
                                if (campaignEx3 == null && C17047c.this.f125187T != null && C17047c.this.f125187T.size() > 0) {
                                    campaignEx3 = (CampaignEx) C17047c.this.f125187T.get(0);
                                }
                                if (!C17047c.this.f125197i || (C17047c.this.f125198j && campaignEx3 != null && !TextUtils.isEmpty(campaignEx3.getNLRid()))) {
                                    C16309b c16309bM111942b3 = C16308a.m111942b(880010, "errorCode: 3401 errorMessage: resource load timeout");
                                    C17047c.this.f125197i = true;
                                    if (c16456cM114290a != null) {
                                        c16456cM114290a.m112683a(c16309bM111942b3);
                                    }
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309bM111942b3, c16456cM114290a);
                                    if (C17047c.this.f125175H != null && C17047c.this.f125175H.size() > 0) {
                                        boolean z4 = false;
                                        for (CampaignEx campaignEx4 : C17047c.this.f125175H) {
                                            if (campaignEx4 != null) {
                                                try {
                                                    if (!TextUtils.isEmpty(campaignEx4.getVideoUrlEncode()) && !ResDownloadCheckManager.getInstance().containsVideoKey(campaignEx4.getVideoUrlEncode())) {
                                                        z2 = true;
                                                    }
                                                    if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getendcard_url()) && !ResDownloadCheckManager.getInstance().containsZipKey(campaignEx4.getendcard_url())) {
                                                        z2 = true;
                                                    }
                                                    if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getCMPTEntryUrl())) {
                                                        if (!ResDownloadCheckManager.getInstance().containsZipKey(campaignEx4.getCMPTEntryUrl())) {
                                                            z2 = true;
                                                        } else if (!z4 && !z2) {
                                                            if (C17509a.m115705a(C17047c.this.f125200l + "_" + campaignEx4.getRequestId() + "_" + campaignEx4.getCMPTEntryUrl()) == null) {
                                                                z4 = true;
                                                            }
                                                        }
                                                    }
                                                    if (campaignEx4 != null && campaignEx4.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx4.getRewardTemplateMode().m112255e()) && !campaignEx4.getRewardTemplateMode().m112255e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && ResDownloadCheckManager.getInstance().containsZipKey(campaignEx4.getRewardTemplateMode().m112255e()) && TextUtils.isEmpty(campaignEx4.getCMPTEntryUrl()) && !z2) {
                                                        C17509a.m115704a(campaignEx4.getAdType(), campaignEx4);
                                                    }
                                                } catch (Exception e4) {
                                                    if (MBridgeConstans.DEBUG) {
                                                        C16489af.m112967b("RewardMVVideoAdapter", e4.getMessage());
                                                    }
                                                }
                                            }
                                            z2 = false;
                                            if (campaignEx4 != null) {
                                                z2 = true;
                                            }
                                            if (campaignEx4 != null) {
                                                if (!ResDownloadCheckManager.getInstance().containsZipKey(campaignEx4.getCMPTEntryUrl())) {
                                                    z2 = true;
                                                } else if (!z4) {
                                                    if (C17509a.m115705a(C17047c.this.f125200l + "_" + campaignEx4.getRequestId() + "_" + campaignEx4.getCMPTEntryUrl()) == null) {
                                                        z4 = true;
                                                    }
                                                }
                                            }
                                            if (campaignEx4 != null) {
                                                C17509a.m115704a(campaignEx4.getAdType(), campaignEx4);
                                            }
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            C17047c c17047c6 = C17047c.this;
                            C17047c.m114305a(c17047c6, c17047c6.f125200l, C17047c.this.f125186S, C17047c.this.f125188U, C17047c.this.f125168A);
                            if (C17047c.this.f125208t != null) {
                                removeMessages(6);
                                if (C17047c.this.f125182O != null) {
                                    C17047c.this.f125182O.removeMessages(5);
                                }
                                if (C17047c.this.f125208t != null && !C17047c.this.f125196h) {
                                    C17047c.this.f125196h = true;
                                    C17047c.this.f125208t.mo111709a(C17047c.this.f125175H, c16456cM114290a);
                                    break;
                                }
                            }
                            break;
                        case 8:
                            if (C17047c.this.f125208t != null && (campaignEx = (CampaignEx) message.obj) != null && !TextUtils.isEmpty(C17047c.this.f125200l)) {
                                Context context = C17047c.this.f125199k;
                                String str2 = C17047c.this.f125200l;
                                if (context != null) {
                                    try {
                                        if (!TextUtils.isEmpty(str2)) {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put(C14170v8.h.f104159W, "2000048");
                                            jSONObject.put("st", System.currentTimeMillis());
                                            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                                            jSONObject.put("network_type", C16485ab.m112914m(context));
                                            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                                            if (C16494ak.m113057c(campaignEx)) {
                                                jSONObject.put(CampaignEx.JSON_KEY_RETARGET_TYPE, campaignEx.getRtinsType());
                                            }
                                            jSONObject.put(CampaignEx.JSON_KEY_HB, campaignEx.isBidCampaign() ? 1 : 0);
                                            jSONObject.put("rid", campaignEx.getRequestId());
                                            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                                            jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
                                            if (campaignEx.getRewardTemplateMode() != null && (iM112537a = C16410d.m112537a(campaignEx, campaignEx.getRewardTemplateMode().m112255e())) != -1) {
                                                jSONObject.put("dyview", iM112537a);
                                            }
                                            C16457d.m112733a().m112748a(jSONObject);
                                        }
                                    } catch (Throwable th) {
                                        C16489af.m112967b("RewardReport", th.getMessage());
                                    }
                                }
                                C17047c.this.m114366b();
                                break;
                            }
                            break;
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            } catch (Throwable th2) {
                C16489af.m112964a("RewardMVVideoAdapter", th2.getMessage());
            }
        }
    };

    /* JADX INFO: renamed from: P */
    private boolean f125183P = false;

    /* JADX INFO: renamed from: Q */
    private long f125184Q = 0;

    /* JADX INFO: renamed from: e */
    volatile boolean f125193e = false;

    /* JADX INFO: renamed from: f */
    volatile boolean f125194f = false;

    /* JADX INFO: renamed from: g */
    volatile boolean f125195g = false;

    /* JADX INFO: renamed from: h */
    volatile boolean f125196h = false;

    /* JADX INFO: renamed from: i */
    volatile boolean f125197i = false;

    /* JADX INFO: renamed from: j */
    public volatile boolean f125198j = false;

    /* JADX INFO: renamed from: R */
    private String f125185R = "";

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes13.dex */
    final class AnonymousClass3 implements C17046b.c {

        /* JADX INFO: renamed from: a */
        C16456c f125218a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CampaignEx f125219b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f125220c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f125221d;

        AnonymousClass3(CampaignEx campaignEx, boolean z2, int i3) {
            this.f125219b = campaignEx;
            this.f125220c = z2;
            this.f125221d = i3;
            this.f125218a = C16457d.m112733a().m112750b().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.c
        /* JADX INFO: renamed from: a */
        public final void mo114265a(final String str, final String str2, final String str3, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            C17047c.this.f125193e = true;
            if (this.f125220c) {
                if (!C17047c.this.f125194f || C17047c.this.f125195g || C17047c.this.f125182O == null) {
                    return;
                }
                synchronized (C17047c.this.f125189a) {
                    try {
                        if (C17047c.this.f125195g) {
                            return;
                        }
                        C17047c.this.f125195g = true;
                        C17047c.this.f125182O.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                C17046b c17046b = C17046b.m.f125167a;
                                boolean z2 = C17047c.this.f125176I;
                                Handler handler = C17047c.this.f125182O;
                                boolean z3 = C17047c.this.f125214z;
                                boolean z4 = C17047c.this.f125168A;
                                String str4 = str3;
                                String requestIdNotice = AnonymousClass3.this.f125219b.getRequestIdNotice();
                                String str5 = C17047c.this.f125201m;
                                String str6 = str2;
                                String cMPTEntryUrl = AnonymousClass3.this.f125219b.getCMPTEntryUrl();
                                int i3 = C17047c.this.f125213y;
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                c17046b.m114264a(z2, handler, z3, z4, str4, requestIdNotice, str5, str6, cMPTEntryUrl, i3, anonymousClass3.f125219b, C17047c.this.f125175H, H5DownLoadManager.getInstance().getH5ResAddress(AnonymousClass3.this.f125219b.getCMPTEntryUrl()), str2, C17047c.this.f125209u, new C17046b.j() { // from class: com.mbridge.msdk.reward.adapter.c.3.2.1
                                    @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                    /* JADX INFO: renamed from: a */
                                    public final void mo114286a(String str7, String str8, String str9, C17509a.a aVar, C16309b c16309b) {
                                        if (c16309b != null) {
                                            c16309b.m111948a("his_reason", "errorCode: 3303 errorMessage: tpl temp preload failed");
                                        }
                                        if (AnonymousClass3.this.f125219b.getRsIgnoreCheckRule() != null && AnonymousClass3.this.f125219b.getRsIgnoreCheckRule().size() > 0 && AnonymousClass3.this.f125219b.getRsIgnoreCheckRule().contains(3)) {
                                            C16489af.m112969c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                                            return;
                                        }
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        C17047c c17047c = C17047c.this;
                                        C17047c.m114306a(c17047c, str2, c17047c.f125186S, C17047c.this.f125168A, str8);
                                        if (C17047c.this.f125182O != null) {
                                            C17047c.this.f125182O.removeMessages(5);
                                        }
                                        if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                                            return;
                                        }
                                        C17047c.this.f125197i = true;
                                        AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                                        if (anonymousClass4.f125218a == null) {
                                            anonymousClass4.f125218a = new C16456c();
                                        }
                                        AnonymousClass3 anonymousClass5 = AnonymousClass3.this;
                                        anonymousClass5.f125218a.m112694b(C17047c.this.f125175H);
                                        AnonymousClass3.this.f125218a.m112683a(c16309b);
                                        C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309b, AnonymousClass3.this.f125218a);
                                        C16489af.m112964a("RewardMVVideoAdapter", "Campaign 下载成功： 大模板预加载失败 onVideoLoadFail");
                                    }

                                    @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                    /* JADX INFO: renamed from: a */
                                    public final void mo114287a(String str7, String str8, String str9, String str10, String str11, C17509a.a aVar) {
                                        C17047c c17047c = C17047c.this;
                                        CopyOnWriteArrayList copyOnWriteArrayList2 = c17047c.f125175H;
                                        AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                                        if (c17047c.m114363a(copyOnWriteArrayList2, anonymousClass4.f125220c, anonymousClass4.f125221d)) {
                                            C17047c c17047c2 = C17047c.this;
                                            String str12 = c17047c2.f125200l;
                                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                            C17047c.m114305a(c17047c2, str12, copyOnWriteArrayList, C17047c.this.f125188U, C17047c.this.f125168A);
                                            if (C17047c.this.f125182O != null) {
                                                C17047c.this.f125182O.removeMessages(5);
                                            }
                                            if (C17047c.this.f125208t == null || C17047c.this.f125196h) {
                                                return;
                                            }
                                            C17047c.this.f125196h = true;
                                            AnonymousClass3 anonymousClass5 = AnonymousClass3.this;
                                            C16456c c16456c = anonymousClass5.f125218a;
                                            if (c16456c != null) {
                                                c16456c.m112694b(C17047c.this.f125175H);
                                            }
                                            C17047c.this.f125208t.mo111709a(C17047c.this.f125175H, AnonymousClass3.this.f125218a);
                                            return;
                                        }
                                        C17047c c17047c3 = C17047c.this;
                                        C17047c.m114306a(c17047c3, str9, c17047c3.f125186S, C17047c.this.f125168A, str10);
                                        if (C17047c.this.f125182O != null) {
                                            C17047c.this.f125182O.removeMessages(5);
                                        }
                                        if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                                            return;
                                        }
                                        C17047c.this.f125197i = true;
                                        C16309b c16309bM111942b = C16308a.m111942b(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                        AnonymousClass3 anonymousClass6 = AnonymousClass3.this;
                                        if (anonymousClass6.f125218a == null) {
                                            anonymousClass6.f125218a = new C16456c();
                                        }
                                        AnonymousClass3 anonymousClass7 = AnonymousClass3.this;
                                        anonymousClass7.f125218a.m112694b(C17047c.this.f125175H);
                                        AnonymousClass3.this.f125218a.m112683a(c16309bM111942b);
                                        C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309bM111942b, AnonymousClass3.this.f125218a);
                                        C16489af.m112964a("RewardMVVideoAdapter", "Campaign 下载成功： 大模板预加载成功,isReady false onVideoLoadFail");
                                    }
                                }, false);
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            for (final CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e()) || campaignEx.getRewardTemplateMode().m112255e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) || C17047c.this.f125182O == null) {
                    C17047c c17047c = C17047c.this;
                    if (c17047c.m114363a(c17047c.f125175H, this.f125220c, this.f125221d)) {
                        C17047c c17047c2 = C17047c.this;
                        C17047c.m114305a(c17047c2, c17047c2.f125200l, copyOnWriteArrayList, C17047c.this.f125188U, C17047c.this.f125168A);
                        if (C17047c.this.f125182O != null) {
                            C17047c.this.f125182O.removeMessages(5);
                        }
                        if (C17047c.this.f125208t != null && !C17047c.this.f125196h) {
                            C17047c.this.f125196h = true;
                            C16456c c16456c = this.f125218a;
                            if (c16456c != null) {
                                c16456c.m112694b(C17047c.this.f125175H);
                            }
                            C17047c.this.f125208t.mo111709a(C17047c.this.f125175H, this.f125218a);
                        }
                    } else {
                        C17047c c17047c3 = C17047c.this;
                        C17047c.m114306a(c17047c3, str2, c17047c3.f125186S, C17047c.this.f125168A, str3);
                        if (C17047c.this.f125182O != null) {
                            C17047c.this.f125182O.removeMessages(5);
                        }
                        if (C17047c.this.f125208t != null && !C17047c.this.f125197i) {
                            C17047c.this.f125197i = true;
                            C16309b c16309bM111942b = C16308a.m111942b(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                            if (this.f125218a == null) {
                                this.f125218a = new C16456c();
                            }
                            this.f125218a.m112694b(C17047c.this.f125175H);
                            this.f125218a.m112683a(c16309bM111942b);
                            C17047c.this.f125208t.mo111708a(C17047c.this.f125175H, c16309bM111942b, this.f125218a);
                            C16489af.m112964a("RewardMVVideoAdapter", "Campaign 下载成功： 非大模板，不存在播放模板,isReay false onVideoLoadFail");
                        }
                    }
                } else {
                    C17047c.this.f125182O.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C17046b c17046b = C17046b.m.f125167a;
                            boolean z2 = C17047c.this.f125176I;
                            Handler handler = C17047c.this.f125182O;
                            boolean z3 = C17047c.this.f125214z;
                            boolean z4 = C17047c.this.f125168A;
                            String strM112255e = campaignEx.getRewardTemplateMode().m112255e();
                            int i3 = C17047c.this.f125213y;
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            c17046b.m114263a(z2, handler, z3, z4, null, strM112255e, i3, anonymousClass3.f125219b, C17047c.this.f125175H, H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getRewardTemplateMode().m112255e()), str, str2, str3, campaignEx.getRequestIdNotice(), C17047c.this.f125209u, new C17046b.j() { // from class: com.mbridge.msdk.reward.adapter.c.3.1.1
                                @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                /* JADX INFO: renamed from: a */
                                public final void mo114286a(String str4, String str5, String str6, C17509a.a aVar, C16309b c16309b) {
                                    if (c16309b != null) {
                                        c16309b.m111948a("his_reason", "preload template failed is tpl :" + AnonymousClass3.this.f125220c);
                                    }
                                    if (AnonymousClass3.this.f125219b.getRsIgnoreCheckRule() != null && AnonymousClass3.this.f125219b.getRsIgnoreCheckRule().size() > 0 && AnonymousClass3.this.f125219b.getRsIgnoreCheckRule().contains(1)) {
                                        C16489af.m112969c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                                        return;
                                    }
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    C17047c c17047c4 = C17047c.this;
                                    C17047c.m114306a(c17047c4, str2, c17047c4.f125186S, C17047c.this.f125168A, str5);
                                    if (C17047c.this.f125182O != null) {
                                        C17047c.this.f125182O.removeMessages(5);
                                    }
                                    if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                                        return;
                                    }
                                    C17047c.this.f125197i = true;
                                    AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                                    if (anonymousClass4.f125218a == null) {
                                        anonymousClass4.f125218a = new C16456c();
                                    }
                                    AnonymousClass3 anonymousClass5 = AnonymousClass3.this;
                                    anonymousClass5.f125218a.m112694b(C17047c.this.f125175H);
                                    AnonymousClass3.this.f125218a.m112683a(c16309b);
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309b, AnonymousClass3.this.f125218a);
                                    C16489af.m112964a("RewardMVVideoAdapter", "Campaign 下载失败： 非大模板，播放模板预加载失败 onVideoLoadFail");
                                }

                                @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                /* JADX INFO: renamed from: a */
                                public final void mo114287a(String str4, String str5, String str6, String str7, String str8, C17509a.a aVar) {
                                    C17047c c17047c4 = C17047c.this;
                                    CopyOnWriteArrayList copyOnWriteArrayList2 = c17047c4.f125175H;
                                    AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                                    if (c17047c4.m114363a(copyOnWriteArrayList2, anonymousClass4.f125220c, anonymousClass4.f125221d)) {
                                        C17047c c17047c5 = C17047c.this;
                                        String str9 = c17047c5.f125200l;
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        C17047c.m114305a(c17047c5, str9, copyOnWriteArrayList, C17047c.this.f125188U, C17047c.this.f125168A);
                                        if (C17047c.this.f125182O != null) {
                                            C17047c.this.f125182O.removeMessages(5);
                                        }
                                        if (C17047c.this.f125208t == null || C17047c.this.f125196h) {
                                            return;
                                        }
                                        C17047c.this.f125196h = true;
                                        AnonymousClass3 anonymousClass5 = AnonymousClass3.this;
                                        C16456c c16456c2 = anonymousClass5.f125218a;
                                        if (c16456c2 != null) {
                                            c16456c2.m112694b(C17047c.this.f125175H);
                                        }
                                        C17047c.this.f125208t.mo111709a(C17047c.this.f125175H, AnonymousClass3.this.f125218a);
                                        return;
                                    }
                                    C17047c c17047c6 = C17047c.this;
                                    C17047c.m114306a(c17047c6, str6, c17047c6.f125186S, C17047c.this.f125168A, str7);
                                    if (C17047c.this.f125182O != null) {
                                        C17047c.this.f125182O.removeMessages(5);
                                    }
                                    if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                                        return;
                                    }
                                    C17047c.this.f125197i = true;
                                    C16309b c16309bM111942b2 = C16308a.m111942b(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                    AnonymousClass3 anonymousClass6 = AnonymousClass3.this;
                                    if (anonymousClass6.f125218a == null) {
                                        anonymousClass6.f125218a = new C16456c();
                                    }
                                    AnonymousClass3 anonymousClass7 = AnonymousClass3.this;
                                    anonymousClass7.f125218a.m112694b(C17047c.this.f125175H);
                                    AnonymousClass3.this.f125218a.m112683a(c16309bM111942b2);
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125175H, c16309bM111942b2, AnonymousClass3.this.f125218a);
                                    C16489af.m112964a("RewardMVVideoAdapter", "Campaign 下载成功： 非大模板，播放模板预加载成功,isReay false onVideoLoadFail");
                                }
                            });
                        }
                    });
                }
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.c
        /* JADX INFO: renamed from: a */
        public final void mo114266a(final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final C16309b c16309b) {
            C17047c.this.f125193e = false;
            if (C17047c.this.f125208t == null || C17047c.this.f125182O == null) {
                return;
            }
            C17047c.this.f125182O.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.3.3
                @Override // java.lang.Runnable
                public final void run() {
                    C17047c c17047c = C17047c.this;
                    C17047c.m114306a(c17047c, c17047c.f125200l, copyOnWriteArrayList, C17047c.this.f125168A, "");
                    if (C17047c.this.f125182O != null) {
                        C17047c.this.f125182O.removeMessages(5);
                    }
                    if (C17047c.this.f125197i || C17047c.this.f125208t == null) {
                        return;
                    }
                    C17047c.this.f125197i = true;
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    if (anonymousClass3.f125218a == null) {
                        anonymousClass3.f125218a = new C16456c();
                    }
                    AnonymousClass3 anonymousClass4 = AnonymousClass3.this;
                    anonymousClass4.f125218a.m112694b(C17047c.this.f125175H);
                    C16309b c16309b2 = c16309b;
                    if (c16309b2 != null) {
                        c16309b2.m111949a("errorCode: 3201 errorMessage: campaign resource download failed");
                    }
                    AnonymousClass3.this.f125218a.m112683a(c16309b);
                    C17047c.this.f125208t.mo111708a(copyOnWriteArrayList, c16309b, AnonymousClass3.this.f125218a);
                    C16489af.m112964a("RewardMVVideoAdapter", "Campaign 下载失败：onVideoLoadFail");
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$4, reason: invalid class name */
    final class AnonymousClass4 implements C17046b.i {

        /* JADX INFO: renamed from: a */
        C16456c f125238a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CampaignEx f125239b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f125240c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f125241d;

        AnonymousClass4(CampaignEx campaignEx, boolean z2, int i3) {
            this.f125239b = campaignEx;
            this.f125240c = z2;
            this.f125241d = i3;
            this.f125238a = C16457d.m112733a().m112750b().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.i
        /* JADX INFO: renamed from: a */
        public final void mo114284a(String str, final String str2, final C16309b c16309b) {
            C16489af.m112964a("RewardMVVideoAdapter", "template 下载失败： ");
            if (c16309b != null) {
                c16309b.m111949a("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (!this.f125240c && C17047c.this.f125208t != null && C17047c.this.f125182O != null) {
                C16489af.m112964a("RewardMVVideoAdapter", "播放模板下载失败，非大模板");
                if (this.f125239b.getRsIgnoreCheckRule() == null || this.f125239b.getRsIgnoreCheckRule().size() <= 0 || !this.f125239b.getRsIgnoreCheckRule().contains(1)) {
                    C17047c.this.f125182O.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C17047c c17047c = C17047c.this;
                            C17047c.m114306a(c17047c, c17047c.f125200l, C17047c.this.f125186S, C17047c.this.f125168A, str2);
                            if (C17047c.this.f125182O != null) {
                                C17047c.this.f125182O.removeMessages(5);
                            }
                            if (C17047c.this.f125197i || C17047c.this.f125208t == null) {
                                return;
                            }
                            C17047c.this.f125197i = true;
                            C16309b c16309b2 = c16309b;
                            if (c16309b2 != null) {
                                c16309b2.m111949a("errorCode: 3202 errorMessage: temp resource download failed");
                            }
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            if (anonymousClass4.f125238a == null) {
                                anonymousClass4.f125238a = new C16456c();
                            }
                            AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                            anonymousClass5.f125238a.m112694b(C17047c.this.f125175H);
                            AnonymousClass4.this.f125238a.m112683a(c16309b);
                            C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309b, AnonymousClass4.this.f125238a);
                            C16489af.m112964a("RewardMVVideoAdapter", "播放模板下载失败，非大模板 onVideoLoadFail");
                        }
                    });
                    return;
                } else {
                    C16489af.m112969c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                    return;
                }
            }
            if (this.f125241d == 1) {
                if (this.f125239b.getRsIgnoreCheckRule() != null && this.f125239b.getRsIgnoreCheckRule().size() > 0) {
                    if (this.f125239b.getRsIgnoreCheckRule().contains(3)) {
                        C16489af.m112969c("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                        return;
                    } else if (this.f125239b.getCMPTEntryUrl().equals(this.f125239b.getendcard_url()) && this.f125239b.getRsIgnoreCheckRule().contains(2)) {
                        C16489af.m112969c("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                        return;
                    }
                }
                if (C17047c.this.f125208t == null || C17047c.this.f125182O == null) {
                    return;
                }
                C17047c.this.f125182O.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.4.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C17047c c17047c = C17047c.this;
                        C17047c.m114306a(c17047c, c17047c.f125200l, C17047c.this.f125186S, C17047c.this.f125168A, str2);
                        if (C17047c.this.f125182O != null) {
                            C17047c.this.f125182O.removeMessages(5);
                        }
                        if (C17047c.this.f125197i || C17047c.this.f125208t == null) {
                            return;
                        }
                        C17047c.this.f125197i = true;
                        C16309b c16309b2 = c16309b;
                        if (c16309b2 != null) {
                            c16309b2.m111949a("errorCode: 3203 errorMessage: tpl temp resource download failed");
                        }
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        if (anonymousClass4.f125238a == null) {
                            anonymousClass4.f125238a = new C16456c();
                        }
                        AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                        anonymousClass5.f125238a.m112694b(C17047c.this.f125175H);
                        AnonymousClass4.this.f125238a.m112683a(c16309b);
                        C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309b, AnonymousClass4.this.f125238a);
                        C16489af.m112964a("RewardMVVideoAdapter", "播放模板下载失败，大模板，nscpt 1 onVideoLoadFail");
                    }
                });
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.i
        /* JADX INFO: renamed from: a */
        public final void mo114285a(String str, String str2, String str3, String str4) {
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes8.dex */
    final class AnonymousClass5 implements C17046b.i {

        /* JADX INFO: renamed from: a */
        C16456c f125249a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CampaignEx f125250b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f125251c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f125252d;

        AnonymousClass5(CampaignEx campaignEx, boolean z2, int i3) {
            this.f125250b = campaignEx;
            this.f125251c = z2;
            this.f125252d = i3;
            this.f125249a = C16457d.m112733a().m112750b().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.i
        /* JADX INFO: renamed from: a */
        public final void mo114284a(String str, String str2, C16309b c16309b) {
            C16489af.m112964a("RewardMVVideoAdapter", "大模板业务，大模板下载失败");
            if (this.f125250b.getRsIgnoreCheckRule() != null && this.f125250b.getRsIgnoreCheckRule().size() > 0) {
                if (this.f125250b.getRsIgnoreCheckRule().contains(3)) {
                    C16489af.m112969c("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                    return;
                } else if (this.f125250b.getCMPTEntryUrl().equals(this.f125250b.getendcard_url()) && this.f125250b.getRsIgnoreCheckRule().contains(2)) {
                    C16489af.m112969c("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                    return;
                }
            }
            C17047c c17047c = C17047c.this;
            C17047c.m114306a(c17047c, c17047c.f125200l, C17047c.this.f125186S, C17047c.this.f125168A, str2);
            C17047c.this.f125194f = false;
            if (C17047c.this.f125182O != null) {
                C17047c.this.f125182O.removeMessages(5);
            }
            if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                return;
            }
            C17047c.this.f125197i = true;
            if (c16309b != null) {
                c16309b.m111949a("errorCode: 3203 errorMessage: tpl temp resource download failed");
            }
            if (this.f125249a == null) {
                this.f125249a = new C16456c();
            }
            this.f125249a.m112694b(C17047c.this.f125175H);
            this.f125249a.m112683a(c16309b);
            C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309b, this.f125249a);
            C16489af.m112964a("RewardMVVideoAdapter", "大模板业务，大模板下载失败 onVideoLoadFail");
        }

        @Override // com.mbridge.msdk.reward.adapter.C17046b.i
        /* JADX INFO: renamed from: a */
        public final void mo114285a(final String str, final String str2, final String str3, String str4) {
            C16489af.m112964a("RewardMVVideoAdapter", "大模板业务，大模板下载成功");
            C17047c.this.f125194f = true;
            if (!C17047c.this.f125193e || C17047c.this.f125195g || C17047c.this.f125182O == null) {
                return;
            }
            synchronized (C17047c.this.f125189a) {
                try {
                    if (C17047c.this.f125195g) {
                        return;
                    }
                    C17047c.this.f125195g = true;
                    C17047c.this.f125182O.post(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.5.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C17046b c17046b = C17046b.m.f125167a;
                            boolean z2 = C17047c.this.f125176I;
                            Handler handler = C17047c.this.f125182O;
                            boolean z3 = C17047c.this.f125214z;
                            boolean z4 = C17047c.this.f125168A;
                            String str5 = str3;
                            String requestIdNotice = AnonymousClass5.this.f125250b.getRequestIdNotice();
                            String str6 = str;
                            String str7 = str2;
                            String cMPTEntryUrl = AnonymousClass5.this.f125250b.getCMPTEntryUrl();
                            int i3 = C17047c.this.f125213y;
                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                            c17046b.m114264a(z2, handler, z3, z4, str5, requestIdNotice, str6, str7, cMPTEntryUrl, i3, anonymousClass5.f125250b, C17047c.this.f125175H, H5DownLoadManager.getInstance().getH5ResAddress(AnonymousClass5.this.f125250b.getCMPTEntryUrl()), str2, C17047c.this.f125209u, new C17046b.j() { // from class: com.mbridge.msdk.reward.adapter.c.5.1.1
                                @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                /* JADX INFO: renamed from: a */
                                public final void mo114286a(String str8, String str9, String str10, C17509a.a aVar, C16309b c16309b) {
                                    C16489af.m112964a("RewardMVVideoAdapter", "大模板业务，大模板预加载失败");
                                    C16489af.m112967b("HBOPTIMIZE", "模板加载失败 requestId " + str9);
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    C17047c c17047c = C17047c.this;
                                    C17047c.m114306a(c17047c, str2, c17047c.f125186S, C17047c.this.f125168A, str9);
                                    if (C17047c.this.f125182O != null) {
                                        C17047c.this.f125182O.removeMessages(5);
                                    }
                                    if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                                        return;
                                    }
                                    C17047c.this.f125197i = true;
                                    AnonymousClass5 anonymousClass6 = AnonymousClass5.this;
                                    if (anonymousClass6.f125249a == null) {
                                        anonymousClass6.f125249a = new C16456c();
                                    }
                                    AnonymousClass5 anonymousClass7 = AnonymousClass5.this;
                                    anonymousClass7.f125249a.m112694b(C17047c.this.f125175H);
                                    AnonymousClass5.this.f125249a.m112683a(c16309b);
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309b, AnonymousClass5.this.f125249a);
                                    C16489af.m112964a("RewardMVVideoAdapter", "大模板业务，大模板预加载失败 onVideoLoadFail");
                                }

                                @Override // com.mbridge.msdk.reward.adapter.C17046b.j
                                /* JADX INFO: renamed from: a */
                                public final void mo114287a(String str8, String str9, String str10, String str11, String str12, C17509a.a aVar) {
                                    C16489af.m112964a("HBOPTIMIZE", "模板加载成功 requestId " + str11);
                                    C17047c c17047c = C17047c.this;
                                    CopyOnWriteArrayList copyOnWriteArrayList = c17047c.f125175H;
                                    AnonymousClass5 anonymousClass6 = AnonymousClass5.this;
                                    if (c17047c.m114363a(copyOnWriteArrayList, anonymousClass6.f125251c, anonymousClass6.f125252d)) {
                                        C17047c c17047c2 = C17047c.this;
                                        C17047c.m114305a(c17047c2, c17047c2.f125200l, C17047c.this.f125186S, C17047c.this.f125188U, C17047c.this.f125168A);
                                        if (C17047c.this.f125182O != null) {
                                            C17047c.this.f125182O.removeMessages(5);
                                        }
                                        if (C17047c.this.f125208t == null || C17047c.this.f125196h) {
                                            return;
                                        }
                                        C17047c.this.f125196h = true;
                                        AnonymousClass5 anonymousClass7 = AnonymousClass5.this;
                                        C16456c c16456c = anonymousClass7.f125249a;
                                        if (c16456c != null) {
                                            c16456c.m112694b(C17047c.this.f125175H);
                                        }
                                        C17047c.this.f125208t.mo111709a(C17047c.this.f125175H, AnonymousClass5.this.f125249a);
                                        return;
                                    }
                                    C17047c c17047c3 = C17047c.this;
                                    C17047c.m114306a(c17047c3, str10, c17047c3.f125186S, C17047c.this.f125168A, str3);
                                    if (C17047c.this.f125182O != null) {
                                        C17047c.this.f125182O.removeMessages(5);
                                    }
                                    if (C17047c.this.f125208t == null || C17047c.this.f125197i) {
                                        return;
                                    }
                                    C17047c.this.f125197i = true;
                                    C16309b c16309bM111942b = C16308a.m111942b(880008, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                    AnonymousClass5 anonymousClass8 = AnonymousClass5.this;
                                    if (anonymousClass8.f125249a == null) {
                                        anonymousClass8.f125249a = new C16456c();
                                    }
                                    AnonymousClass5 anonymousClass9 = AnonymousClass5.this;
                                    anonymousClass9.f125249a.m112694b(C17047c.this.f125175H);
                                    AnonymousClass5.this.f125249a.m112683a(c16309bM111942b);
                                    C17047c.this.f125208t.mo111708a(C17047c.this.f125186S, c16309bM111942b, AnonymousClass5.this.f125249a);
                                    C16489af.m112964a("RewardMVVideoAdapter", "大模板业务，大模板预加载成功 isReady false  onVideoLoadFail");
                                }
                            }, false);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$a */
    /* JADX INFO: loaded from: classes2.dex */
    public class a implements Runnable {

        /* JADX INFO: renamed from: b */
        private String f125263b;

        /* JADX INFO: renamed from: c */
        private C16456c f125264c;

        public a(String str, C16456c c16456c) {
            this.f125263b = str;
            this.f125264c = c16456c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (C17047c.this.f125180M) {
                    return;
                }
                C17047c.this.f125181N = true;
                if (C17047c.this.f125182O != null) {
                    Message messageObtainMessage = C17047c.this.f125182O.obtainMessage();
                    messageObtainMessage.obj = this.f125263b;
                    messageObtainMessage.what = 2;
                    if (this.f125264c != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", this.f125264c.m112707f());
                        messageObtainMessage.setData(bundle);
                    }
                    C17047c.this.f125182O.sendMessage(messageObtainMessage);
                }
            } catch (Exception e3) {
                C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.c$b */
    /* JADX INFO: loaded from: classes3.dex */
    public class b implements Runnable {

        /* JADX INFO: renamed from: b */
        private String f125266b;

        /* JADX INFO: renamed from: c */
        private C16456c f125267c;

        public b(String str, C16456c c16456c) {
            this.f125266b = str;
            this.f125267c = c16456c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (C16299b.m111872a()) {
                    C17047c c17047c = C17047c.this;
                    String unused = c17047c.f125200l;
                    Context unused2 = C17047c.this.f125199k;
                    c17047c.f125170C = "";
                }
                C17047c c17047c2 = C17047c.this;
                c17047c2.f125206r = C16494ak.m113024a(c17047c2.f125199k, C17047c.this.f125200l);
                if (C17047c.this.f125181N) {
                    return;
                }
                if (C17047c.this.f125179L != null && C17047c.this.f125182O != null) {
                    C17047c.this.f125182O.removeCallbacks(C17047c.this.f125179L);
                }
                C17047c.this.f125180M = true;
                if (C17047c.this.f125182O != null) {
                    Message messageObtainMessage = C17047c.this.f125182O.obtainMessage();
                    messageObtainMessage.obj = this.f125266b;
                    messageObtainMessage.what = 1;
                    if (this.f125267c != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", this.f125267c.m112707f());
                        messageObtainMessage.setData(bundle);
                    }
                    C17047c.this.f125182O.sendMessage(messageObtainMessage);
                }
                if (TextUtils.isEmpty(C17047c.this.f125206r)) {
                    return;
                }
                C16489af.m112967b("RewardMVVideoAdapter", "excludeId : " + C17047c.this.f125206r);
            } catch (Exception e3) {
                C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
            }
        }
    }

    public C17047c(Context context, String str, String str2) {
        try {
            this.f125199k = context.getApplicationContext();
            this.f125200l = str2;
            this.f125201m = str;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C16456c m114290a(Message message) {
        C16456c c16456c = new C16456c();
        if (message == null) {
            return c16456c;
        }
        try {
            Bundle data = message.getData();
            return data != null ? C16457d.m112733a().m112736a(data.getString("metrics_data_lrid"), "") : c16456c;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return c16456c;
            }
            e3.printStackTrace();
            return c16456c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5 A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9 A[Catch: all -> 0x0019, Exception -> 0x001c, TRY_LEAVE, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0206 A[PHI: r13
      0x0206: PHI (r13v4 'e' java.io.IOException) = (r13v7 'e' java.io.IOException), (r13v8 'e' java.io.IOException) binds: [B:130:0x021a, B:122:0x0204] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x017d A[Catch: all -> 0x0019, Exception -> 0x001c, PHI: r2
      0x017d: PHI (r2v10 java.io.FileOutputStream) = (r2v9 java.io.FileOutputStream), (r2v14 java.io.FileOutputStream) binds: [B:38:0x008c, B:80:0x016e] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0185 A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x018b A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01a0 A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01af A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01b5 A[Catch: all -> 0x0019, Exception -> 0x001c, TryCatch #5 {Exception -> 0x001c, blocks: (B:8:0x0011, B:10:0x0015, B:16:0x0021, B:18:0x0027, B:20:0x0031, B:22:0x003e, B:24:0x0048, B:25:0x004d, B:27:0x0053, B:28:0x0064, B:30:0x006a, B:31:0x0072, B:33:0x0077, B:37:0x0082, B:39:0x008e, B:41:0x009c, B:75:0x0155, B:77:0x0164, B:79:0x016a, B:81:0x0170, B:83:0x0179, B:84:0x017c, B:74:0x0152, B:45:0x00a9, B:48:0x00b4, B:85:0x017d, B:87:0x0185, B:89:0x018b, B:91:0x0195, B:96:0x01aa, B:97:0x01af, B:99:0x01b5, B:101:0x01bb, B:105:0x01ca, B:106:0x01cd, B:108:0x01d5, B:113:0x01f0, B:115:0x01f4, B:109:0x01d9, B:94:0x01a0), top: B:147:0x0011 }] */
    /* JADX INFO: renamed from: a */
    private CopyOnWriteArrayList<CampaignEx> m114294a(CampaignUnit campaignUnit) throws Throwable {
        IOException e3;
        C16456c metricsData;
        int i3;
        String str;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (MBridgeConstans.DEBUG && C16302e.f122655a) {
            return copyOnWriteArrayList;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                C17519c c17519c = this.f125209u;
                if (c17519c != null) {
                    c17519c.m115862u();
                }
                if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    this.f125186S = ads;
                    if (campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
                        metricsData = null;
                    } else {
                        ArrayList<CampaignEx> ads2 = campaignUnit.getAds();
                        for (int i4 = 0; i4 < ads2.size(); i4++) {
                            CampaignEx campaignEx = ads2.get(i4);
                            campaignEx.setCampaignUnitId(this.f125200l);
                            ads2.set(i4, campaignEx);
                        }
                        metricsData = campaignUnit.getMetricsData();
                        if (metricsData == null) {
                            metricsData = new C16456c();
                            campaignUnit.setMetricsData(metricsData);
                        }
                        metricsData.m112694b(ads2);
                    }
                    for (int i5 = 0; i5 < ads.size() && i5 < Integer.MAX_VALUE; i5++) {
                        CampaignEx campaignEx2 = ads.get(i5);
                        if (campaignEx2.isMraid()) {
                            if (TextUtils.isEmpty(campaignEx2.getMraid().trim())) {
                                continue;
                            } else {
                                if (campaignEx2.getAdType() == 287) {
                                    str = "3";
                                } else if (campaignEx2.getAdType() == 94) {
                                    str = "1";
                                } else {
                                    str = campaignEx2.getAdType() == 42 ? "2" : "";
                                }
                                try {
                                    try {
                                        String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML);
                                        String md5 = SameMD5.getMD5(campaignEx2.getMraid());
                                        if (TextUtils.isEmpty(md5)) {
                                            md5 = String.valueOf(System.currentTimeMillis());
                                        }
                                        File file = new File(strM112503a, md5.concat(".html"));
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                        try {
                                            fileOutputStream2.write(("<script>" + C16174a.m111405a().m111410b() + "</script>" + campaignEx2.getMraid()).getBytes());
                                            fileOutputStream2.flush();
                                            campaignEx2.setMraid(file.getAbsolutePath());
                                            C16464g.m112796a(campaignEx2, "", this.f125200l, str);
                                            try {
                                                fileOutputStream2.close();
                                                fileOutputStream = fileOutputStream2;
                                            } catch (Exception e4) {
                                                e = e4;
                                                fileOutputStream = fileOutputStream2;
                                                e.printStackTrace();
                                                if (fileOutputStream != null) {
                                                    try {
                                                        fileOutputStream.close();
                                                    } catch (IOException e5) {
                                                        e3 = e5;
                                                        if (MBridgeConstans.DEBUG) {
                                                            C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
                                                        }
                                                    }
                                                }
                                                return copyOnWriteArrayList;
                                            } catch (Throwable th) {
                                                th = th;
                                                fileOutputStream = fileOutputStream2;
                                                if (fileOutputStream != null) {
                                                    try {
                                                        fileOutputStream.close();
                                                    } catch (IOException e6) {
                                                        if (MBridgeConstans.DEBUG) {
                                                            C16489af.m112967b("RewardMVVideoAdapter", e6.getMessage());
                                                        }
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            fileOutputStream = fileOutputStream2;
                                            e.printStackTrace();
                                            campaignEx2.setMraid("");
                                            C16464g.m112796a(campaignEx2, e.getMessage(), this.f125200l, str);
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileOutputStream = fileOutputStream2;
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                    }
                                    File file2 = new File(campaignEx2.getMraid());
                                    if (!file2.exists() || !file2.isFile() || !file2.canRead()) {
                                        m114317b("mraid resource write fail", metricsData);
                                    } else if (campaignEx2.getOfferType() == 99) {
                                        if (m114320b(campaignEx2)) {
                                            if (C16499ap.m113095a(campaignEx2.getendcard_url())) {
                                            }
                                            if (C16299b.m111872a()) {
                                                if (C16494ak.m113056c(this.f125199k, campaignEx2.getPackageName())) {
                                                    i3 = 1;
                                                } else {
                                                    i3 = 2;
                                                }
                                                campaignEx2.setRtinsType(i3);
                                            }
                                            if (C16402c.m112512a(this.f125199k, campaignEx2)) {
                                                copyOnWriteArrayList.add(campaignEx2);
                                            } else {
                                                C16494ak.m113037a(this.f125200l, campaignEx2, C16393a.f123100x);
                                                this.f125185R = "APP ALREADY INSTALLED";
                                            }
                                            C16402c.m112511a(campaignEx2, this.f125199k, metricsData, new C16402c.a() { // from class: com.mbridge.msdk.reward.adapter.c.6
                                                @Override // com.mbridge.msdk.foundation.same.C16402c.a
                                                /* JADX INFO: renamed from: a */
                                                public final void mo112514a(String str2, C16456c c16456c) {
                                                    C17052a.m114486a().m114487a(str2, c16456c);
                                                }
                                            });
                                        } else if (C16499ap.m113095a(campaignEx2.getVideoUrlEncode())) {
                                            this.f125185R = "No video campaign";
                                        } else {
                                            if (C16299b.m111872a()) {
                                                if (C16494ak.m113056c(this.f125199k, campaignEx2.getPackageName())) {
                                                    i3 = 1;
                                                } else {
                                                    i3 = 2;
                                                }
                                                campaignEx2.setRtinsType(i3);
                                            }
                                            if (C16402c.m112512a(this.f125199k, campaignEx2)) {
                                                copyOnWriteArrayList.add(campaignEx2);
                                            } else {
                                                C16494ak.m113037a(this.f125200l, campaignEx2, C16393a.f123100x);
                                                this.f125185R = "APP ALREADY INSTALLED";
                                            }
                                            C16402c.m112511a(campaignEx2, this.f125199k, metricsData, new C16402c.a() { // from class: com.mbridge.msdk.reward.adapter.c.6
                                                @Override // com.mbridge.msdk.foundation.same.C16402c.a
                                                /* JADX INFO: renamed from: a */
                                                public final void mo112514a(String str2, C16456c c16456c) {
                                                    C17052a.m114486a().m114487a(str2, c16456c);
                                                }
                                            });
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } else if (campaignEx2.getOfferType() == 99) {
                            if (m114320b(campaignEx2)) {
                                if (C16499ap.m113095a(campaignEx2.getendcard_url()) || !TextUtils.isEmpty(campaignEx2.getMraid())) {
                                    if (C16299b.m111872a() && C16494ak.m113057c(campaignEx2)) {
                                        if (C16494ak.m113056c(this.f125199k, campaignEx2.getPackageName())) {
                                            i3 = 1;
                                        } else {
                                            i3 = 2;
                                        }
                                        campaignEx2.setRtinsType(i3);
                                    }
                                    if (C16402c.m112512a(this.f125199k, campaignEx2)) {
                                        copyOnWriteArrayList.add(campaignEx2);
                                    } else {
                                        C16494ak.m113037a(this.f125200l, campaignEx2, C16393a.f123100x);
                                        this.f125185R = "APP ALREADY INSTALLED";
                                    }
                                    try {
                                        C16402c.m112511a(campaignEx2, this.f125199k, metricsData, new C16402c.a() { // from class: com.mbridge.msdk.reward.adapter.c.6
                                            @Override // com.mbridge.msdk.foundation.same.C16402c.a
                                            /* JADX INFO: renamed from: a */
                                            public final void mo112514a(String str2, C16456c c16456c) {
                                                C17052a.m114486a().m114487a(str2, c16456c);
                                            }
                                        });
                                    } catch (Exception e9) {
                                        if (MBridgeConstans.DEBUG) {
                                            e9.printStackTrace();
                                        }
                                    }
                                } else {
                                    this.f125185R = "No video campaign";
                                }
                            } else if (C16499ap.m113095a(campaignEx2.getVideoUrlEncode())) {
                                this.f125185R = "No video campaign";
                            } else {
                                if (C16299b.m111872a()) {
                                    if (C16494ak.m113056c(this.f125199k, campaignEx2.getPackageName())) {
                                        i3 = 1;
                                    } else {
                                        i3 = 2;
                                    }
                                    campaignEx2.setRtinsType(i3);
                                }
                                if (C16402c.m112512a(this.f125199k, campaignEx2)) {
                                    copyOnWriteArrayList.add(campaignEx2);
                                } else {
                                    C16494ak.m113037a(this.f125200l, campaignEx2, C16393a.f123100x);
                                    this.f125185R = "APP ALREADY INSTALLED";
                                }
                                C16402c.m112511a(campaignEx2, this.f125199k, metricsData, new C16402c.a() { // from class: com.mbridge.msdk.reward.adapter.c.6
                                    @Override // com.mbridge.msdk.foundation.same.C16402c.a
                                    /* JADX INFO: renamed from: a */
                                    public final void mo112514a(String str2, C16456c c16456c) {
                                        C17052a.m114486a().m114487a(str2, c16456c);
                                    }
                                });
                            }
                        }
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e10) {
                        e3 = e10;
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
                        }
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
            return copyOnWriteArrayList;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114295a(int i3, String str, C16456c c16456c) {
        if (this.f125182O != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg1 = i3;
            if (c16456c != null) {
                c16456c.m112699c(true);
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", c16456c.m112707f());
                messageObtain.setData(bundle);
            }
            if (str.contains("exception")) {
                this.f125182O.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.f125182O.sendMessage(messageObtain);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114296a(C16332j c16332j, CampaignEx campaignEx) {
        if (c16332j == null || c16332j.m112206b(campaignEx.getId())) {
            return;
        }
        C16383g c16383g = new C16383g();
        c16383g.m112316a(campaignEx.getId());
        c16383g.m112318b(campaignEx.getFca());
        c16383g.m112320c(campaignEx.getFcb());
        c16383g.m112314a(0);
        c16383g.m112322d(0);
        c16383g.m112315a(System.currentTimeMillis());
        c16332j.m112204a(c16383g);
    }

    /* JADX INFO: renamed from: a */
    private void m114297a(CampaignEx campaignEx) {
        boolean zIsEmpty = TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        boolean z2 = !zIsEmpty;
        int nscpt = campaignEx.getNscpt();
        this.f125193e = false;
        this.f125194f = false;
        synchronized (this.f125189a) {
            try {
                if (this.f125195g) {
                    this.f125195g = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f125197i = false;
        this.f125196h = false;
        if (this.f125168A) {
            C16324b.m112119a(C16315c.m112030m().m111984c()).m112122a(campaignEx.getBidToken(), campaignEx.getCampaignUnitId(), campaignEx.getEncryptPrice());
        }
        C17046b.m.f125167a.m114262a(this.f125199k, z2, nscpt, this.f125168A, this.f125214z ? 287 : 94, this.f125201m, this.f125200l, campaignEx.getRequestId(), this.f125175H, new AnonymousClass3(campaignEx, z2, nscpt), new AnonymousClass4(campaignEx, z2, nscpt));
        if (zIsEmpty) {
            return;
        }
        C17046b.m.f125167a.m114261a(this.f125199k, campaignEx, this.f125201m, this.f125200l, campaignEx.getRequestId(), new AnonymousClass5(campaignEx, z2, nscpt));
    }

    /* JADX INFO: renamed from: a */
    private void m114298a(final CampaignUnit campaignUnit, List<CampaignEx> list) {
        C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.adapter.c.7
            @Override // java.lang.Runnable
            public final void run() {
                C16332j.m112201a(C16329g.m112189a(C17047c.this.f125199k)).m112203a();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 == null || campaignUnit2.getAds() == null || campaignUnit.getAds().size() <= 0) {
                    return;
                }
                C17047c.m114307a(C17047c.this, campaignUnit.getAds());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m114299a(C16456c c16456c) {
        if (this.f125182O != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            if (c16456c != null) {
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", c16456c.m112707f());
                messageObtain.setData(bundle);
            }
            this.f125182O.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114300a(C16456c c16456c, C16458e c16458e, List<CampaignEx> list) {
        if (c16456c != null) {
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        c16456c.m112694b(list);
                        CampaignEx campaignEx = list.get(0);
                        if (campaignEx != null) {
                            c16456c.m112698c(campaignEx.getLocalRequestId());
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
            c16456c.m112702d(this.f125200l);
            c16456c.m112692b(this.f125214z ? 287 : 94);
            if (c16458e != null) {
                c16456c.m112686a("m_temp_is_ready_check", c16458e);
            }
            C17052a.m114486a().m114487a("m_temp_is_ready_check", c16456c);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114302a(C17047c c17047c, CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
            return;
        }
        try {
            C16456c metricsData = campaignUnit.getMetricsData();
            if (metricsData != null) {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("result", 1);
                c16458e.m112758a("timeout", Integer.valueOf(c17047c.f125204p));
                c16458e.m112758a("hst", c17047c.m114329h());
                metricsData.m112694b(campaignUnit.getAds());
                metricsData.m112686a("2000126", c16458e);
                campaignUnit.setLocalRequestId(metricsData.m112707f());
                C17052a.m114486a().m114487a("2000126", metricsData);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:4:0x0004, B:6:0x000a, B:14:0x0021, B:18:0x002f, B:20:0x004d, B:22:0x0055, B:24:0x0059, B:27:0x0062, B:29:0x007b, B:28:0x0070, B:30:0x0091, B:17:0x002a), top: B:36:0x0004 }] */
    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114303a(C17047c c17047c, C16456c c16456c, int i3) {
        Object objM111944a;
        if (c16456c != null) {
            try {
                if (c16456c.m112730r()) {
                    return;
                }
                C16458e c16458e = new C16458e();
                if (i3 != 3 && i3 != 880023 && i3 != 880041) {
                    switch (i3) {
                        case 10:
                        case 11:
                        case 12:
                            c16458e.m112758a("result", "2");
                            break;
                        default:
                            c16458e.m112758a("result", "1");
                            break;
                    }
                } else {
                    c16458e.m112758a("result", "2");
                }
                c16458e.m112758a("timeout", c17047c.f125204p + "");
                C16309b c16309bM112727o = c16456c.m112727o();
                if (c16309bM112727o != null && (objM111944a = c16309bM112727o.m111944a("campaign_request_error")) != null && (objM111944a instanceof C16420a)) {
                    if (((C16420a) objM111944a).f123202c != null) {
                        c16458e.m112758a("code", Integer.valueOf(((C16420a) objM111944a).f123202c.f123211d));
                    } else {
                        c16458e.m112758a("code", Integer.valueOf(c16309bM112727o.m111943a()));
                    }
                    c16458e.m112758a("reason", c16309bM112727o.m111952b());
                    c16458e.m112758a("err_desc", c16309bM112727o.m111968l());
                    c16456c.m112683a((C16309b) null);
                }
                c16458e.m112758a("hst", c17047c.m114329h());
                c16456c.m112686a("2000126", c16458e);
                C17052a.m114486a().m114487a("2000126", c16456c);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114305a(C17047c c17047c, String str, List list, List list2, boolean z2) {
        C16327e.m112141a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112162a(str, (List<CampaignEx>) list, (List<CampaignEx>) list2, z2);
        if (list2 != null && list2.size() > 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                CampaignEx campaignEx = (CampaignEx) it.next();
                if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                    C17509a.m115711b(str + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e());
                    C17509a.m115709b(campaignEx.getAdType(), campaignEx);
                }
            }
        }
        if (z2) {
            c17047c.m114309a(str, (List<CampaignEx>) list, (List<CampaignEx>) list2);
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            CampaignEx campaignEx2 = (CampaignEx) list.get(0);
            C17042a c17042a = new C17042a(str, c17047c.f125214z);
            if (campaignEx2 == null || !TextUtils.isEmpty(campaignEx2.getNLRid())) {
                return;
            }
            c17042a.m114241a(campaignEx2.getLocalRequestId(), campaignEx2.getRequestId(), 1, campaignEx2.getEcppv());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114306a(C17047c c17047c, String str, List list, boolean z2, String str2) {
        CampaignEx campaignEx;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || !((campaignEx = (CampaignEx) list.get(0)) == null || TextUtils.isEmpty(campaignEx.getEcppv()) || TextUtils.isEmpty(str2))) {
            C16327e.m112141a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112155a(str, (CampaignEx) null, z2, str2);
        } else {
            C16327e.m112141a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112163a(str, (List<CampaignEx>) list, z2);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m114307a(C17047c c17047c, List list) {
        if (c17047c.f125199k == null || list == null || list.size() == 0) {
            return;
        }
        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(c17047c.f125199k));
        for (int i3 = 0; i3 < list.size(); i3++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i3);
            if (campaignEx != null) {
                if (!C16299b.m111872a()) {
                    c17047c.m114296a(c16332jM112201a, campaignEx);
                } else if (!C16494ak.m113056c(c17047c.f125199k, campaignEx.getPackageName())) {
                    c17047c.m114296a(c16332jM112201a, campaignEx);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114308a(String str, String str2, List<CampaignEx> list) {
        if (C17510a.m115721a() != null) {
            C17510a.m115721a().m115731a(str, str2, list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX INFO: renamed from: a */
    private void m114309a(String str, List<CampaignEx> list, List<CampaignEx> list2) {
        CampaignEx campaignEx;
        String requestId;
        int vcn;
        String bidToken;
        String localRequestId = "";
        if (list != null) {
            try {
                if (list.size() <= 0 || (campaignEx = list.get(0)) == null) {
                    vcn = 1;
                    requestId = "";
                    bidToken = requestId;
                } else {
                    requestId = campaignEx.getRequestId();
                    vcn = campaignEx.getVcn();
                    bidToken = campaignEx.getBidToken();
                    if (TextUtils.isEmpty(campaignEx.getNLRid())) {
                        localRequestId = campaignEx.getLocalRequestId();
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        } else {
            vcn = 1;
            requestId = "";
            bidToken = requestId;
        }
        if (C17510a.m115721a() != null) {
            C17510a.m115721a().m115739b(str, localRequestId);
            C17510a.m115721a().m115737b(str);
        }
        if (C17510a.m115721a() != null) {
            C17510a.m115721a().m115738b(str, vcn);
        }
        if (list != null && list.size() > 0) {
            C17049a.m114395a(requestId, bidToken);
            for (CampaignEx campaignEx2 : list) {
                if (campaignEx2 != null) {
                    C16395b.m112480a(campaignEx2.getCampaignUnitId(), campaignEx2.getRequestId(), campaignEx2.getId(), campaignEx2.getPlct(), campaignEx2.getPlctb(), campaignEx2.getTimestamp());
                }
            }
        }
        if (list2 != null && list2.size() > 0) {
            for (CampaignEx campaignEx3 : list2) {
                if (campaignEx3 != null) {
                    C16395b.m112484c(campaignEx3.getCampaignUnitId(), campaignEx3.getRequestId());
                }
            }
        }
        C16395b.m112483c(str);
        C16324b.m112119a(C16315c.m112030m().m111984c()).m112120a();
    }

    /* JADX INFO: renamed from: a */
    private void m114310a(String str, boolean z2, final C16456c c16456c) {
        boolean zM115974b;
        try {
            if (this.f125199k == null) {
                C16309b c16309bM111942b = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null");
                if (c16456c != null) {
                    c16456c.m112683a(c16309bM111942b);
                }
                m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null", c16456c);
                return;
            }
            if (C16499ap.m113095a(this.f125200l)) {
                C16309b c16309bM111942b2 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null");
                if (c16456c != null) {
                    c16456c.m112683a(c16309bM111942b2);
                }
                m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null", c16456c);
                return;
            }
            if (this.f125209u == null) {
                C16309b c16309bM111942b3 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null");
                if (c16456c != null) {
                    c16456c.m112683a(c16309bM111942b3);
                }
                m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null", c16456c);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                if (System.currentTimeMillis() - this.f125177J < this.f125209u.m115818a() * 1000) {
                    C16309b c16309bM111942b4 = C16308a.m111942b(880018, "errorCode: 3507 errorMessage: data load failed, errorMsg is " + MintegralAdapter.MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY);
                    if (c16456c != null) {
                        c16456c.m112683a(c16309bM111942b4);
                        c16456c.m112699c(true);
                    }
                    m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is " + MintegralAdapter.MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY, c16456c);
                    return;
                }
            }
            C16436e c16436eM114379a = new C17048d(this.f125201m, this.f125200l, this.f125214z, this.f125209u, c16456c != null ? c16456c.m112707f() : "").m114379a(this.f125205q, this.f125206r, this.f125202n, m114335k(), "", this.f125170C, str, z2, this.f125171D);
            if (c16436eM114379a == null) {
                C16309b c16309bM111942b5 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Load param is null");
                if (c16456c != null) {
                    c16456c.m112683a(c16309bM111942b5);
                }
                m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is Load param is null", c16456c);
                return;
            }
            this.f125184Q = System.currentTimeMillis();
            C17054b c17054b = new C17054b(this.f125199k);
            AbstractC17053a abstractC17053a = new AbstractC17053a() { // from class: com.mbridge.msdk.reward.adapter.c.2
                @Override // com.mbridge.msdk.reward.p312d.AbstractC17053a
                /* JADX INFO: renamed from: a */
                public final void mo114377a(int i3, String str2, C16456c c16456c2) {
                    CampaignEx campaignEx;
                    if (i3 == -1) {
                        C17047c.this.f125177J = System.currentTimeMillis();
                    }
                    if (C17047c.this.f125175H != null && C17047c.this.f125175H.size() > 0 && (campaignEx = (CampaignEx) C17047c.this.f125175H.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                        C17047c.this.f125175H.clear();
                    }
                    if (C17047c.this.f125186S != null) {
                        C17047c.this.f125186S.clear();
                    }
                    C17047c.this.f125193e = false;
                    C17047c.this.f125194f = false;
                    synchronized (C17047c.this.f125189a) {
                        try {
                            if (C17047c.this.f125195g) {
                                C17047c.this.f125195g = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C17047c.m114303a(C17047c.this, c16456c2, i3);
                    C17047c.this.f125197i = false;
                    C17047c.this.f125196h = false;
                    if (!C17047c.this.f125183P) {
                        C17047c.this.m114295a(i3, str2, c16456c2);
                    }
                    C17047c.this.m114333j();
                }

                @Override // com.mbridge.msdk.reward.p312d.AbstractC17053a
                /* JADX INFO: renamed from: a */
                public final void mo114378a(CampaignUnit campaignUnit) throws Throwable {
                    CampaignEx campaignEx;
                    try {
                        C17047c.m114302a(C17047c.this, campaignUnit);
                        C17047c.m114315b(C17047c.this, campaignUnit);
                        if (campaignUnit != null) {
                            C17047c.this.f125190b = campaignUnit.getRequestId();
                        }
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                        if (C17047c.this.f125175H != null && C17047c.this.f125175H.size() > 0 && (campaignEx = (CampaignEx) C17047c.this.f125175H.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                            C17047c.this.f125175H.clear();
                        }
                        if (C17047c.this.f125186S != null) {
                            C17047c.this.f125186S.clear();
                        }
                        C17047c.this.f125193e = false;
                        C17047c.this.f125194f = false;
                        synchronized (C17047c.this.f125189a) {
                            try {
                                if (C17047c.this.f125195g) {
                                    C17047c.this.f125195g = false;
                                }
                                C17047c.this.f125197i = false;
                                C17047c.this.f125196h = false;
                                C17047c.this.m114317b("exception after load success", c16456c);
                                C17047c.this.m114333j();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            };
            abstractC17053a.m114495a(str);
            abstractC17053a.setUnitId(this.f125200l);
            abstractC17053a.setPlacementId(this.f125201m);
            abstractC17053a.setAdType(this.f125214z ? 287 : 94);
            abstractC17053a.m114494a(c16456c);
            try {
                zM115974b = C17527h.m115971a().m115974b(this.f125214z ? 287 : 94);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardMVVideoAdapter", "isRewardVideoRefactorForCampaignRequest exception " + e3.getMessage());
                }
                zM115974b = false;
            }
            try {
                if (C16430c.m112581a().m112583a(c16436eM114379a) == null) {
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("hst", m114329h());
                    c16456c.m112686a("2000125", c16458e);
                    C17052a.m114486a().m114487a("2000125", c16456c);
                }
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
            if (zM115974b) {
                C17527h.m115971a().m115972a("r_v_c_r_t_c", C16393a.f123092p);
                C17527h.m115971a().m115972a("r_v_c_r_t_r", C16393a.f123093q);
                C17527h.m115971a().m115972a("r_v_c_r_t_w", C16393a.f123093q);
                C17527h.m115971a().m115972a("r_v_c_r_r_c", C16393a.f123094r);
                c17054b.getCampaign(1, str, c16436eM114379a, abstractC17053a, C16402c.m112508a(this.f125204p * 1000, 30000L));
                return;
            }
            String str2 = C16393a.f123077a;
            try {
                C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
                if (c16180gM111485a != null) {
                    c16180gM111485a.m111349f();
                    c16180gM111485a.m111355h();
                    c16180gM111485a.m111345e();
                    c16180gM111485a.m111353g();
                }
            } catch (Exception e5) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("RewardMVVideoAdapter", e5.getMessage());
                }
            }
            c17054b.choiceV3OrV5BySetting(1, c16436eM114379a, abstractC17053a, str, C16402c.m112508a(this.f125204p * 1000, 30000L));
        } catch (Exception e6) {
            e6.printStackTrace();
            m114317b("Load exception", c16456c);
            m114333j();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m114312a(List<CampaignEx> list, boolean z2, int i3, boolean z3) {
        return m114364a(list, z2, i3, false, z3);
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m114315b(C17047c c17047c, CampaignUnit campaignUnit) throws Throwable {
        c17047c.f125174G = campaignUnit;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM114294a = c17047c.m114294a(campaignUnit);
        new C17042a(c17047c.f125200l, c17047c.f125214z).m114242a(copyOnWriteArrayListM114294a, c17047c.f125178K, c17047c, c17047c.f125200l);
        c17047c.m114360a(copyOnWriteArrayListM114294a, true, false);
    }

    /* JADX INFO: renamed from: b */
    private void m114316b(String str) {
        if (C16499ap.m113096b(str)) {
            C17049a.f125276d = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m114317b(String str, C16456c c16456c) {
        if (this.f125182O != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            if (c16456c != null) {
                c16456c.m112699c(true);
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", c16456c.m112707f());
                messageObtain.setData(bundle);
            }
            if (str.contains("exception")) {
                this.f125182O.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.f125182O.sendMessage(messageObtain);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m114318b(String str, boolean z2, C16456c c16456c) {
        C16416a.m112557f().execute(new b(str, c16456c));
        if (this.f125182O == null) {
            m114310a(str, z2, c16456c);
            return;
        }
        a aVar = new a(str, c16456c);
        this.f125179L = aVar;
        this.f125182O.postDelayed(aVar, 90000L);
    }

    /* JADX INFO: renamed from: b */
    private void m114319b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.f125202n += list.size();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        C17519c c17519c = this.f125209u;
        if (c17519c == null || this.f125202n > c17519c.m115864v()) {
            this.f125202n = 0;
        }
        if (C16499ap.m113096b(this.f125200l)) {
            C17049a.m114392a(this.f125200l, this.f125202n);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m114320b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0059  */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX INFO: renamed from: c */
    private C16456c m114322c(List<CampaignEx> list) {
        int i3;
        C16456c c16456c = new C16456c();
        String localRequestId = "";
        if (list != null) {
            try {
                if (list.size() > 0) {
                    localRequestId = list.get(0) != null ? list.get(0).getLocalRequestId() : "";
                    c16456c.m112698c(localRequestId);
                    c16456c.m112694b(list);
                }
                C16458e c16458e = new C16458e();
                c16458e.m112758a("cache", 1);
                c16458e.m112758a(CampaignEx.JSON_KEY_HB, 1);
                c16458e.m112758a("auto_load", 2);
                c16456c.m112686a("2000127", c16458e);
                c16456c.m112686a("2000048", c16458e);
                if (this.f125214z) {
                    i3 = 287;
                } else {
                    i3 = 94;
                }
                c16456c.m112692b(i3);
                c16456c.m112716i("1");
                c16456c.m112693b("2");
                if (!TextUtils.isEmpty(localRequestId) && !C16457d.m112733a().m112750b().containsKey(localRequestId)) {
                    C16457d.m112733a().m112750b().put(localRequestId, c16456c);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        } else {
            C16458e c16458e2 = new C16458e();
            c16458e2.m112758a("cache", 1);
            c16458e2.m112758a(CampaignEx.JSON_KEY_HB, 1);
            c16458e2.m112758a("auto_load", 2);
            c16456c.m112686a("2000127", c16458e2);
            c16456c.m112686a("2000048", c16458e2);
            if (this.f125214z) {
                i3 = 287;
            } else {
                i3 = 94;
            }
            c16456c.m112692b(i3);
            c16456c.m112716i("1");
            c16456c.m112693b("2");
            if (!TextUtils.isEmpty(localRequestId)) {
                C16457d.m112733a().m112750b().put(localRequestId, c16456c);
            }
        }
        return c16456c;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f A[EDGE_INSN: B:26:0x006f->B:27:0x0072 BREAK  A[LOOP:0: B:18:0x004e->B:40:0x004e]] */
    /* JADX INFO: renamed from: g */
    private void m114328g() {
        String strM112283d;
        String strM112278b;
        List<C16380d> listM112123a = C16324b.m112119a(C16315c.m112030m().m111984c()).m112123a(this.f125200l, this.f125191c);
        if (listM112123a != null) {
            int size = listM112123a.size();
            String strM112482b = C16395b.m112482b(this.f125200l);
            if (size == 0) {
                return;
            }
            try {
                if (size != 1) {
                    if (!TextUtils.isEmpty(strM112482b)) {
                        Iterator<C16380d> it = listM112123a.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strM112283d = "";
                                strM112278b = "";
                                break;
                            }
                            C16380d next = it.next();
                            if (next != null && strM112482b.equals(next.m112275a())) {
                                strM112283d = next.m112283d();
                                strM112278b = next.m112278b();
                                break;
                            }
                        }
                    } else {
                        strM112283d = "";
                        strM112278b = "";
                        break;
                    }
                } else if (listM112123a.get(0) == null) {
                    strM112283d = "";
                    strM112278b = "";
                    break;
                } else {
                    strM112283d = listM112123a.get(0).m112283d();
                    strM112278b = listM112123a.get(0).m112278b();
                }
                if (TextUtils.isEmpty(strM112283d) || !strM112283d.equals(this.f125191c)) {
                    return;
                }
                C16324b.m112119a(C16315c.m112030m().m111984c()).m112125b(strM112482b, this.f125200l);
                C16395b.m112479a(this.f125200l, this.f125191c, strM112278b);
                C16395b.m112483c(this.f125200l);
            } catch (Exception e3) {
                C16489af.m112964a("RewardMVVideoAdapter", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private String m114329h() {
        C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
        return C16431d.m112589f().m112591a(this.f125178K, TextUtils.isEmpty(this.f125178K) ? c16180gM111485a.m111322as() : c16180gM111485a.m111269I());
    }

    /* JADX INFO: renamed from: i */
    private void m114332i() {
        if (C17510a.m115721a() != null) {
            try {
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                if (c16180gM111490b == null) {
                    C16181h.m111482a();
                    c16180gM111490b = C16182i.m111503a();
                }
                C17510a.m115721a().m115727a(c16180gM111490b.m111307ad() * 1000, this.f125200l);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m114333j() {
        try {
            if (C16499ap.m113096b(this.f125200l)) {
                C17049a.m114392a(this.f125200l, 0);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    private String m114335k() {
        try {
            return C16499ap.m113096b(C17049a.f125276d) ? C17049a.f125276d : "";
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: l */
    private void m114337l() {
        try {
            Map<String, Long> map = C16395b.f123116k;
            if (map == null || map.size() <= 0) {
                return;
            }
            C16395b.f123116k.clear();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m114339m() {
        try {
            C16331i.m112197a(C16329g.m112189a(this.f125199k)).m112200a(this.f125200l);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m114348a() {
        return this.f125200l;
    }

    /* JADX INFO: renamed from: a */
    public final String m114349a(boolean z2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115947a;
        CampaignEx campaignEx;
        if (!z2) {
            return this.f125190b;
        }
        if (TextUtils.isEmpty(this.f125191c) && (copyOnWriteArrayListM115947a = C17521b.getInstance().m115947a(this.f125200l)) != null && copyOnWriteArrayListM115947a.size() > 0 && (campaignEx = copyOnWriteArrayListM115947a.get(0)) != null) {
            this.f125191c = campaignEx.getRequestId();
        }
        return this.f125191c;
    }

    /* JADX INFO: renamed from: a */
    public final void m114350a(int i3) {
        this.f125213y = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114351a(int i3, int i4, int i5) {
        this.f125171D = i3;
        this.f125172E = i4;
        this.f125173F = i5;
    }

    /* JADX INFO: renamed from: a */
    public final void m114352a(int i3, int i4, boolean z2, C16456c c16456c) {
        m114353a(i3, i4, z2, "", this.f125176I, c16456c);
    }

    /* JADX INFO: renamed from: a */
    public final void m114353a(int i3, int i4, boolean z2, String str, boolean z3, C16456c c16456c) {
        CampaignEx campaignEx;
        this.f125203o = i3;
        this.f125204p = i4;
        this.f125205q = z2;
        this.f125178K = str;
        this.f125176I = z3;
        boolean zM113543a = false;
        this.f125198j = false;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125175H;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0 && (campaignEx = this.f125175H.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
            this.f125175H.clear();
        }
        List<CampaignEx> list = this.f125186S;
        if (list != null) {
            list.clear();
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f125187T;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
        this.f125193e = false;
        this.f125194f = false;
        synchronized (this.f125189a) {
            try {
                if (this.f125195g) {
                    this.f125195g = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f125197i = false;
        this.f125196h = false;
        try {
            zM113543a = C16624a.m113543a(this.f125199k);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
            }
        }
        if (!zM113543a) {
            C16309b c16309bM111942b = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is WebView is not available");
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b);
            }
            m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is WebView is not available", c16456c);
            return;
        }
        if (this.f125199k == null) {
            C16309b c16309bM111942b2 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null");
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b2);
            }
            m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null", c16456c);
            return;
        }
        if (C16499ap.m113095a(this.f125200l)) {
            C16309b c16309bM111942b3 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null");
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b3);
            }
            m114317b("errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null", c16456c);
            return;
        }
        if (this.f125209u != null) {
            m114337l();
            m114339m();
            C16489af.m112969c("RewardMVVideoAdapter", "load 开始清除过期数据");
            m114332i();
            m114318b(str, z3, c16456c);
            return;
        }
        C16309b c16309bM111942b4 = C16308a.m111942b(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null");
        if (c16456c != null) {
            c16456c.m112683a(c16309bM111942b4);
        }
        m114317b("RewardUnitSetting is null", c16456c);
    }

    /* JADX INFO: renamed from: a */
    public final void m114354a(InterfaceC17045a interfaceC17045a) {
        this.f125208t = interfaceC17045a;
    }

    /* JADX INFO: renamed from: a */
    public final void m114355a(InterfaceC17246h interfaceC17246h, String str, String str2, int i3, String str3, C16456c c16456c) {
        try {
            this.f125207s = interfaceC17246h;
            if (this.f125199k != null && !C16499ap.m113095a(this.f125200l)) {
                Intent intent = new Intent(this.f125199k, (Class<?>) MBRewardVideoActivity.class);
                intent.putExtra(MBRewardVideoActivity.INTENT_UNITID, this.f125200l);
                intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.f125201m);
                intent.putExtra(MBRewardVideoActivity.INTENT_REWARD, str);
                intent.putExtra(MBRewardVideoActivity.INTENT_MUTE, i3);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISIV, this.f125214z);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBID, this.f125168A);
                intent.putExtra(MBRewardVideoActivity.INTENT_EXTRADATA, str3);
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115947a = C17521b.getInstance().m115947a(this.f125200l);
                boolean z2 = false;
                if (copyOnWriteArrayListM115947a == null || copyOnWriteArrayListM115947a.size() <= 0) {
                    InterfaceC17246h interfaceC17246h2 = this.f125207s;
                    if (interfaceC17246h2 != null) {
                        interfaceC17246h2.mo114084a(c16456c, "load failed");
                        return;
                    }
                } else {
                    CampaignEx campaignEx = copyOnWriteArrayListM115947a.get(0);
                    if (campaignEx != null) {
                        this.f125191c = campaignEx.getRequestId();
                    }
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                        z2 = true;
                    }
                    m114328g();
                }
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBIG_OFFER, z2);
                if (this.f125214z) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_MODETYPE, this.f125171D);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUETYPE, this.f125172E);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUE, this.f125173F);
                }
                if (!TextUtils.isEmpty(str2)) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_USERID, str2);
                }
                RewardUnitCacheManager.getInstance().add(this.f125201m, this.f125200l, this.f125209u);
                try {
                    if (C16315c.m112030m() != null && C16315c.m112030m().m111989e() != null) {
                        ((Activity) C16315c.m112030m().m111989e()).startActivity(intent);
                        return;
                    }
                } catch (Throwable th) {
                    C16489af.m112967b("RewardMVVideoAdapter", th.getMessage());
                }
                intent.addFlags(DriveFile.MODE_READ_ONLY);
                this.f125199k.startActivity(intent);
                return;
            }
            InterfaceC17246h interfaceC17246h3 = this.f125207s;
            if (interfaceC17246h3 != null) {
                interfaceC17246h3.mo114084a(c16456c, "context or unitid is null");
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            InterfaceC17246h interfaceC17246h4 = this.f125207s;
            if (interfaceC17246h4 != null) {
                interfaceC17246h4.mo114084a(c16456c, "show failed, exception is " + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114356a(C17519c c17519c) {
        try {
            this.f125209u = c17519c;
            if (c17519c == null || c17519c.m115814D() * 1000 == C16393a.f123064L) {
                return;
            }
            C16393a.f123064L = this.f125209u.m115814D() * 1000;
        } catch (Throwable th) {
            C16489af.m112968b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114357a(String str) {
        this.f125169B = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m114358a(String str, C16456c c16456c) {
        if (this.f125209u != null && TextUtils.isEmpty(str)) {
            int iM115823b = this.f125209u.m115823b() * 1000;
            List<CampaignEx> list = this.f125188U;
            if (list != null && list.size() > 0) {
                if (System.currentTimeMillis() - this.f125188U.get(0).getTimestamp() < iM115823b) {
                    m114317b("hit ltorwc", c16456c);
                    return;
                }
            }
        }
        m114310a(str, this.f125176I, c16456c);
    }

    /* JADX INFO: renamed from: a */
    public final void m114359a(List<CampaignEx> list) {
        this.f125188U = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m114360a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, boolean z2, boolean z3) {
        C16456c metricsData;
        try {
            if (z3) {
                this.f125186S = copyOnWriteArrayList;
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                this.f125187T = copyOnWriteArrayList2;
                metricsData = m114322c(copyOnWriteArrayList2);
            } else {
                metricsData = this.f125174G.getMetricsData();
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardMVVideoAdapter", e3.getMessage());
            }
            metricsData = null;
        }
        m114298a(this.f125174G, copyOnWriteArrayList);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            C16489af.m112969c("RewardMVVideoAdapter", "onload load fail, callback campaign have not video");
            if (TextUtils.isEmpty(this.f125185R)) {
                this.f125185R = "APP ALREADY INSTALLED";
            }
            m114295a(this.f125185R.contains("INSTALL") ? 880021 : 880003, this.f125185R, metricsData);
            return;
        }
        C16489af.m112969c("RewardMVVideoAdapter", "onload load success size:" + copyOnWriteArrayList.size());
        if (z2) {
            C16458e c16458e = new C16458e();
            if (z3) {
                c16458e.m112758a("cache", 1);
            } else {
                c16458e.m112758a("cache", 2);
            }
            if (metricsData != null) {
                metricsData.m112686a("2000127", c16458e);
                metricsData.m112686a("2000048", c16458e);
            }
            m114299a(metricsData);
        }
        CampaignUnit campaignUnit = this.f125174G;
        if (campaignUnit != null) {
            m114316b(campaignUnit.getSessionId());
        }
        m114319b(copyOnWriteArrayList);
        if (copyOnWriteArrayList.size() > 0) {
            C16489af.m112969c("RewardMVVideoAdapter", "#######onload 把广告存在本地 size:" + copyOnWriteArrayList.size());
            m114308a(this.f125201m, this.f125200l, copyOnWriteArrayList);
        }
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        this.f125175H = copyOnWriteArrayList;
        m114297a(campaignEx);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114361a(CampaignEx campaignEx, boolean z2, C16309b c16309b, int i3, C16456c c16456c) {
        C16306c c16306c;
        C16306c c16306c2 = new C16306c();
        C17042a c17042a = new C17042a(this.f125200l, this.f125214z);
        boolean z3 = false;
        if (c17042a.m114243a(this.f125178K)) {
            return false;
        }
        if (!this.f125198j) {
            this.f125198j = true;
            c16306c2 = c17042a.m114239a(this.f125178K, c16456c, campaignEx, c16309b, i3, this);
            if (c16306c2 != null && c16306c2.m111937g() > C16306c.f122679a) {
                if (c16306c2.m111925a() != null && c16306c2.m111925a().size() > 0) {
                    m114360a(c16306c2.m111925a(), true, true);
                } else if (c16306c2.m111937g() == C16306c.f122681c && c16309b != null) {
                    c16309b.m111945a(C16308a.m111941b(880038));
                    c16309b.m111956c(c16306c2.m111929b());
                }
            }
            c16306c = c16306c2;
            c17042a.m114240a(c16456c, this.f125178K, c16306c, (List<C16304a.a>) null, (JSONObject) null, 3);
            return z3;
        }
        c16306c2.m111934d("isCandidate:false");
        c16306c2.m111926a(C16306c.f122681c);
        c16306c = c16306c2;
        z3 = true;
        c17042a.m114240a(c16456c, this.f125178K, c16306c, (List<C16304a.a>) null, (JSONObject) null, 3);
        return z3;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114362a(List<CampaignEx> list, boolean z2) {
        if (list == null || list.size() <= 0) {
            C16489af.m112964a("RewardVideoController", "数据为空");
        } else {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx == null) {
                return false;
            }
            C17521b c17521b = C17521b.getInstance();
            String str = this.f125200l;
            C17529j c17529jM115958c = c17521b.m115958c(str);
            if (c17529jM115958c == null) {
                c17529jM115958c = c17521b.createUnitCache(C16315c.m112030m().m111984c(), str, (CopyOnWriteArrayList<CampaignEx>) list, 94, (InterfaceC17530a) null);
            }
            if (c17529jM115958c != null ? c17529jM115958c.m116023a(list, str) : false) {
                if (z2) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            C16489af.m112969c("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            C16489af.m112969c("RewardMVVideoAdapter", "Is not check big template ENDCARD download status");
                            return true;
                        }
                    }
                    if (ResDownloadCheckManager.getInstance().checkPreLoadState(this.f125200l + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        C16489af.m112964a("RewardVideoController", "大模板业务，开始检查大模板预加载情况，大模板预加载成功");
                        return true;
                    }
                } else {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        C16489af.m112969c("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                        C16489af.m112964a("RewardVideoController", "非大模板 没有 template");
                        return true;
                    }
                    if (ResDownloadCheckManager.getInstance().checkPreLoadState(this.f125200l + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e())) {
                        C16489af.m112964a("RewardVideoController", "非大模板业务，存在播放模板，播放模板预加载成功");
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114363a(List<CampaignEx> list, boolean z2, int i3) {
        return m114364a(list, z2, i3, false, false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114364a(List<CampaignEx> list, boolean z2, int i3, boolean z3, boolean z4) {
        C16456c c16456c = new C16456c();
        C16458e c16458e = new C16458e();
        if (list == null || list.size() <= 0) {
            c16458e.m112758a("event_name", "is_ready_crwtpl_empty");
            c16458e.m112758a("reason", "campaign list is empty error");
        } else {
            CampaignEx campaignEx = list.get(0);
            boolean zM115953a = C17521b.getInstance().m115953a(94, this.f125200l, this.f125168A, list.size(), z2, i3, list, z3, c16458e);
            c16458e.m112758a("event_name", "is_ready_crwtpl_" + zM115953a);
            if (z4) {
                m114300a(c16456c, c16458e, list);
            }
            if (zM115953a) {
                if (z2) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            C16489af.m112969c("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            C16489af.m112969c("RewardMVVideoAdapter", "Is not check big template of ENDCARD download status");
                            return true;
                        }
                    }
                    if (ResDownloadCheckManager.getInstance().checkPreLoadState(this.f125200l + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        return true;
                    }
                    if (z4) {
                        c16458e.m112758a("event_name", "is_ready_crwtpl_" + zM115953a);
                        c16458e.m112758a("reason", "h5 big template checkPreLoadState error");
                        m114300a(c16456c, c16458e, list);
                    }
                } else {
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        C16489af.m112969c("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    }
                    if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                        return true;
                    }
                    String str = this.f125200l + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e();
                    if (z4) {
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str, true);
                    }
                    if (ResDownloadCheckManager.getInstance().checkPreLoadState(str)) {
                        return true;
                    }
                    if (z4) {
                        c16458e.m112758a("event_name", "is_ready_crwtpl_" + zM115953a);
                        c16458e.m112758a("reason", "h5 template checkPreLoadState error");
                        m114300a(c16456c, c16458e, list);
                    }
                }
            }
        }
        m114300a(c16456c, c16458e, list);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m114365b(boolean z2) {
        this.f125214z = z2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m114366b() {
        return m114370d(false);
    }

    /* JADX INFO: renamed from: c */
    public final void m114367c(boolean z2) {
        this.f125168A = z2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m114368c() {
        List<CampaignEx> listM115740c = C17510a.m115721a().m115740c(this.f125200l, 1, this.f125168A, this.f125169B);
        if (listM115740c == null || listM115740c.size() <= 0) {
            C16489af.m112964a("test_isReay_db", "database has not can use data");
            return false;
        }
        CampaignEx campaignEx = listM115740c.get(0);
        int iM115735b = C17510a.m115721a().m115735b(this.f125200l, 1, this.f125168A, this.f125169B);
        if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || listM115740c.size() >= iM115735b) {
            return m114363a(listM115740c, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList<CampaignEx> m114369d() {
        return this.f125175H;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m114370d(boolean z2) {
        C16456c c16456c = new C16456c();
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM115726a = C17510a.m115721a().m115726a(this.f125200l, 1, this.f125168A, this.f125169B);
        if (copyOnWriteArrayListM115726a == null || copyOnWriteArrayListM115726a.size() <= 0) {
            C16489af.m112964a("RewardVideoController", "database has not can use data");
            if (z2) {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("event_name", "is_ready_cse");
                c16458e.m112758a("reason", "no effective campaign list");
            }
            return false;
        }
        CampaignEx campaignEx = copyOnWriteArrayListM115726a.get(0);
        int iM115735b = C17510a.m115721a().m115735b(this.f125200l, 1, this.f125168A, this.f125169B);
        if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || copyOnWriteArrayListM115726a.size() >= iM115735b) {
            return m114312a(copyOnWriteArrayListM115726a, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt(), z2);
        }
        if (z2) {
            C16458e c16458e2 = new C16458e();
            c16458e2.m112758a("event_name", "is_ready_cltr");
            c16458e2.m112758a("reason", "nscpt error");
            m114300a(c16456c, c16458e2, copyOnWriteArrayListM115726a);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArrayList<CampaignEx> m114371e() {
        return this.f125187T;
    }

    /* JADX INFO: renamed from: e */
    public final void m114372e(boolean z2) {
        this.f125183P = z2;
    }

    /* JADX INFO: renamed from: f */
    public final String m114373f() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125175H;
        return (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) ? C16402c.m112509a(this.f125188U) : C16402c.m112509a(this.f125175H);
    }

    /* JADX INFO: renamed from: f */
    public final void m114374f(boolean z2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        if (z2 || (copyOnWriteArrayList = this.f125175H) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        C17510a.m115721a().m115732a(this.f125200l, this.f125175H);
    }

    /* JADX INFO: renamed from: g */
    public final void m114375g(boolean z2) {
        if (z2) {
            List<CampaignEx> list = this.f125188U;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : this.f125188U) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(0);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125200l + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e(), false);
                    }
                }
            }
            C17510a.m115721a().m115734a(this.f125200l, this.f125188U, "load_timeout", 0);
            return;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125175H;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx2 : this.f125175H) {
            if (campaignEx2 != null) {
                campaignEx2.setLoadTimeoutState(0);
                if (campaignEx2.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx2.getRewardTemplateMode().m112255e())) {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125200l + "_" + campaignEx2.getRequestId() + "_" + campaignEx2.getRewardTemplateMode().m112255e(), false);
                }
            }
        }
        C17510a.m115721a().m115734a(this.f125200l, this.f125175H, "load_timeout", 0);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m114376h(boolean z2) {
        if (z2) {
            List<CampaignEx> list = this.f125188U;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (CampaignEx campaignEx : this.f125188U) {
                if (campaignEx != null) {
                    campaignEx.setLoadTimeoutState(1);
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().m112255e())) {
                        ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125200l + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().m112255e(), true);
                    }
                }
            }
            C17510a.m115721a().m115734a(this.f125200l, this.f125188U, "load_timeout", 1);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f125175H;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        for (CampaignEx campaignEx2 : this.f125175H) {
            if (campaignEx2 != null) {
                campaignEx2.setLoadTimeoutState(1);
                if (campaignEx2.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx2.getRewardTemplateMode().m112255e())) {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f125200l + "_" + campaignEx2.getRequestId() + "_" + campaignEx2.getRewardTemplateMode().m112255e(), true);
                }
            }
        }
        C17510a.m115721a().m115734a(this.f125200l, this.f125175H, "load_timeout", 1);
        return true;
    }
}
