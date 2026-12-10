package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C17528i {

    /* JADX INFO: renamed from: a */
    private InterfaceC17530a f127217a;

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, InterfaceC17530a> f127218b;

    /* JADX INFO: renamed from: c */
    private final Context f127219c;

    /* JADX INFO: renamed from: d */
    private final String f127220d;

    /* JADX INFO: renamed from: e */
    private C17519c f127221e;

    /* JADX INFO: renamed from: f */
    private final int f127222f;

    /* JADX INFO: renamed from: g */
    private final CopyOnWriteArrayList<CampaignEx> f127223g;

    /* JADX INFO: renamed from: h */
    private final ConcurrentHashMap<String, C17520a> f127224h;

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.i$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class a implements InterfaceC17530a {

        /* JADX INFO: renamed from: a */
        private final String f127225a;

        /* JADX INFO: renamed from: b */
        private final ConcurrentHashMap<String, InterfaceC17530a> f127226b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC17530a f127227c;

        public a(String str, ConcurrentHashMap<String, InterfaceC17530a> concurrentHashMap, InterfaceC17530a interfaceC17530a) {
            this.f127225a = str;
            this.f127226b = concurrentHashMap;
            this.f127227c = interfaceC17530a;
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC17530a
        /* JADX INFO: renamed from: a */
        public final void mo114273a(String str) {
            InterfaceC17530a interfaceC17530a = this.f127227c;
            if (interfaceC17530a != null) {
                try {
                    interfaceC17530a.mo114273a(str);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoRefactorManager", this.f127225a + " videoDownloadListener onDownLoadDone error: " + e3.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, InterfaceC17530a> concurrentHashMap = this.f127226b;
            if (concurrentHashMap != null) {
                Iterator<InterfaceC17530a> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo114273a(str);
                    } catch (Exception e4) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardVideoRefactorManager", this.f127225a + " videoDownloadListener onDownLoadDone error: " + e4.getMessage());
                        }
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC17530a
        /* JADX INFO: renamed from: a */
        public final void mo114274a(String str, String str2) {
            InterfaceC17530a interfaceC17530a = this.f127227c;
            if (interfaceC17530a != null) {
                try {
                    interfaceC17530a.mo114274a(str, str2);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("RewardVideoRefactorManager", this.f127225a + " videoDownloadListener onDownLoadFailed error: " + e3.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, InterfaceC17530a> concurrentHashMap = this.f127226b;
            if (concurrentHashMap != null) {
                Iterator<InterfaceC17530a> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo114274a(str, str2);
                    } catch (Exception e4) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112967b("RewardVideoRefactorManager", this.f127225a + " videoDownloadListener onDownLoadFailed error: " + e4.getMessage());
                        }
                    }
                }
            }
        }
    }

    public C17528i(CampaignEx campaignEx, String str, int i3) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f127223g = copyOnWriteArrayList;
        this.f127224h = new ConcurrentHashMap<>();
        this.f127219c = C16315c.m112030m().m111984c();
        this.f127220d = str;
        this.f127222f = i3;
        if (campaignEx != null) {
            copyOnWriteArrayList.add(campaignEx);
        }
    }

    public C17528i(List<CampaignEx> list, String str, int i3) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f127223g = copyOnWriteArrayList;
        this.f127224h = new ConcurrentHashMap<>();
        this.f127219c = C16315c.m112030m().m111984c();
        this.f127220d = str;
        this.f127222f = i3;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    /* JADX INFO: renamed from: a */
    private C17520a m115976a(CampaignEx campaignEx, String str, C17520a c17520a) {
        if (c17520a != null) {
            return c17520a;
        }
        C17520a c17520aM115980c = m115980c(campaignEx);
        c17520aM115980c.m115939n();
        this.f127224h.put(str, c17520aM115980c);
        return c17520aM115980c;
    }

    /* JADX INFO: renamed from: a */
    private boolean m115977a(String str, CampaignEx campaignEx, C17520a c17520a) {
        if (campaignEx != null && c17520a != null) {
            try {
                if (c17520a.m115918b()) {
                    C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " checkEndCardZipOrSourceDownLoad endCard download success");
                    return true;
                }
                if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                    return true;
                }
                if ((campaignEx.isDynamicView() && !C16494ak.m113084l(str)) || C16499ap.m113095a(str)) {
                    return true;
                }
                if ((campaignEx.isMraid() || TextUtils.isEmpty(str) || (campaignEx.getLoadTimeoutState() == 1 && !m115983e(campaignEx)) || ((campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) || C16499ap.m113096b(C17525f.m115966a(str)))) ? true : C16499ap.m113096b(C17525f.m115967b(str))) {
                    return true;
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " checkEndCardDownload error " + th.getMessage());
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private String m115978b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
            if (rewardTemplateMode != null) {
                return rewardTemplateMode.m112255e();
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " getVideoTemplateUrl error", e3);
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    private C17519c m115979c(String str) {
        try {
            if (this.f127221e == null) {
                this.f127221e = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), str, this.f127222f == 287);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " getRewardUnitSetting error " + e3.getMessage());
            }
        }
        return this.f127221e;
    }

    /* JADX INFO: renamed from: c */
    private C17520a m115980c(CampaignEx campaignEx) {
        C17520a c17520a = null;
        try {
            C17520a c17520a2 = new C17520a(this.f127219c, campaignEx, this.f127220d, m115984f());
            try {
                c17520a2.m115908a(campaignEx);
                c17520a2.m115923d(this.f127222f);
                c17520a2.m115919c(m115985f(campaignEx));
                c17520a2.m115914b(m115982e());
                c17520a2.m115928e(m115981d(campaignEx));
                c17520a2.m115909a((InterfaceC17522c) null);
                c17520a2.m115910a(new a(this.f127220d, this.f127218b, this.f127217a));
                return c17520a2;
            } catch (Exception e3) {
                e = e3;
                c17520a = c17520a2;
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " createAndStartCampaignDownloadTask error " + e.getMessage());
                }
                return c17520a;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m115981d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 1;
        }
        try {
            return campaignEx.getVideoCtnType();
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return 1;
            }
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " getVideoCtnType error " + e3.getMessage());
            return 1;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m115982e() {
        C17519c c17519cM115979c = m115979c(this.f127220d);
        if (c17519cM115979c == null) {
            return 0;
        }
        try {
            return c17519cM115979c.m115858s();
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return 0;
            }
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " getCDRate error " + e3.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m115983e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " isPlayerAbleAds error:" + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private int m115984f() {
        if (TextUtils.isEmpty(this.f127220d)) {
            return 1;
        }
        try {
            C17519c c17519cM115979c = m115979c(this.f127220d);
            if (c17519cM115979c != null) {
                return c17519cM115979c.m115866w();
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " getDlnet error " + e3.getMessage());
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: f */
    private int m115985f(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        return campaignEx.getReady_rate() != -1 ? campaignEx.getReady_rate() : m115986g();
    }

    /* JADX INFO: renamed from: g */
    private int m115986g() {
        try {
            return m115979c(this.f127220d).m115856r();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " getRewardReadyRate error:" + th.getMessage());
            return 100;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17520a m115987a(String str) {
        if (!TextUtils.isEmpty(str) && this.f127224h.containsKey(str)) {
            return this.f127224h.get(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019d  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ac A[Catch: Exception -> 0x01c3, TryCatch #4 {Exception -> 0x01c3, blocks: (B:13:0x002d, B:122:0x01a8, B:124:0x01ac, B:127:0x01c6, B:135:0x01d6, B:137:0x01db, B:138:0x01de, B:140:0x01e2, B:142:0x01e8, B:143:0x01ed, B:158:0x02fe), top: B:174:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01db A[Catch: Exception -> 0x01c3, TryCatch #4 {Exception -> 0x01c3, blocks: (B:13:0x002d, B:122:0x01a8, B:124:0x01ac, B:127:0x01c6, B:135:0x01d6, B:137:0x01db, B:138:0x01de, B:140:0x01e2, B:142:0x01e8, B:143:0x01ed, B:158:0x02fe), top: B:174:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x01e8 A[Catch: Exception -> 0x01c3, TryCatch #4 {Exception -> 0x01c3, blocks: (B:13:0x002d, B:122:0x01a8, B:124:0x01ac, B:127:0x01c6, B:135:0x01d6, B:137:0x01db, B:138:0x01de, B:140:0x01e2, B:142:0x01e8, B:143:0x01ed, B:158:0x02fe), top: B:174:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:178:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x001d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4 A[Catch: Exception -> 0x00f3, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x00f3, blocks: (B:17:0x005c, B:19:0x0066, B:22:0x0076, B:25:0x007e, B:31:0x008f, B:41:0x00b4, B:46:0x00c2, B:48:0x00cc, B:58:0x00e3, B:60:0x00ee, B:63:0x00f6, B:67:0x0103, B:69:0x0109, B:72:0x0118), top: B:172:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[Catch: Exception -> 0x00f3, TRY_ENTER, TryCatch #3 {Exception -> 0x00f3, blocks: (B:17:0x005c, B:19:0x0066, B:22:0x0076, B:25:0x007e, B:31:0x008f, B:41:0x00b4, B:46:0x00c2, B:48:0x00cc, B:58:0x00e3, B:60:0x00ee, B:63:0x00f6, B:67:0x0103, B:69:0x0109, B:72:0x0118), top: B:172:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[Catch: Exception -> 0x00f3, TryCatch #3 {Exception -> 0x00f3, blocks: (B:17:0x005c, B:19:0x0066, B:22:0x0076, B:25:0x007e, B:31:0x008f, B:41:0x00b4, B:46:0x00c2, B:48:0x00cc, B:58:0x00e3, B:60:0x00ee, B:63:0x00f6, B:67:0x0103, B:69:0x0109, B:72:0x0118), top: B:172:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103 A[Catch: Exception -> 0x00f3, TryCatch #3 {Exception -> 0x00f3, blocks: (B:17:0x005c, B:19:0x0066, B:22:0x0076, B:25:0x007e, B:31:0x008f, B:41:0x00b4, B:46:0x00c2, B:48:0x00cc, B:58:0x00e3, B:60:0x00ee, B:63:0x00f6, B:67:0x0103, B:69:0x0109, B:72:0x0118), top: B:172:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0109 A[Catch: Exception -> 0x00f3, TryCatch #3 {Exception -> 0x00f3, blocks: (B:17:0x005c, B:19:0x0066, B:22:0x0076, B:25:0x007e, B:31:0x008f, B:41:0x00b4, B:46:0x00c2, B:48:0x00cc, B:58:0x00e3, B:60:0x00ee, B:63:0x00f6, B:67:0x0103, B:69:0x0109, B:72:0x0118), top: B:172:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0118 A[Catch: Exception -> 0x00f3, TRY_LEAVE, TryCatch #3 {Exception -> 0x00f3, blocks: (B:17:0x005c, B:19:0x0066, B:22:0x0076, B:25:0x007e, B:31:0x008f, B:41:0x00b4, B:46:0x00c2, B:48:0x00cc, B:58:0x00e3, B:60:0x00ee, B:63:0x00f6, B:67:0x0103, B:69:0x0109, B:72:0x0118), top: B:172:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x01ac, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final List<C17520a> m115988a(List<CampaignEx> list, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList<Integer> rsIgnoreCheckRule;
        int iM115936k;
        String str;
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " isReady campaignExes is null");
            return arrayList;
        }
        int size = list.size();
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null) {
                try {
                    String str2 = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                    C17520a c17520aM115976a = m115976a(campaignEx, str2, this.f127224h.get(str2));
                    if (c17520aM115976a != null) {
                        boolean z6 = false;
                        try {
                            int loadTimeoutState = campaignEx.getLoadTimeoutState();
                            if (c17520aM115976a.m115926d()) {
                                z6 = true;
                            } else {
                                int iM115985f = m115985f(campaignEx);
                                int iM115984f = m115984f();
                                if (!c17520aM115976a.m115926d() && !m115983e(campaignEx) && !TextUtils.isEmpty(c17520aM115976a.m115927e()) && iM115984f != 3) {
                                    if (campaignEx.getRsIgnoreCheckRule() != null) {
                                        try {
                                            if (campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                                if (campaignEx.getIsTimeoutCheckVideoStatus() == 1 || campaignEx.getVideoCheckType() != 1) {
                                                    long jM115938m = c17520aM115976a.m115938m();
                                                    long jM115935j = c17520aM115976a.m115935j();
                                                    if (z2 || campaignEx.getVideoCheckType() != 1) {
                                                        if (!TextUtils.isEmpty(c17520aM115976a.m115927e())) {
                                                            if (iM115985f == 0) {
                                                                if (c17520aM115976a.m115937l() != null || TextUtils.isEmpty(c17520aM115976a.m115937l().getVideoUrlEncode())) {
                                                                    z6 = false;
                                                                }
                                                            } else if (Utils.getDownloadRate(c17520aM115976a.m115935j(), c17520aM115976a.m115938m()) >= iM115985f) {
                                                                z6 = false;
                                                            }
                                                        }
                                                    } else if (iM115985f != 0) {
                                                        if (jM115935j != 0 || jM115938m != 0) {
                                                            if (jM115938m >= ((long) (iM115985f / 100)) * jM115935j) {
                                                                campaignEx.setIsTimeoutCheckVideoStatus(1);
                                                            }
                                                        }
                                                        if (!TextUtils.isEmpty(c17520aM115976a.m115927e())) {
                                                            if (iM115985f == 0) {
                                                                if (c17520aM115976a.m115937l() != null) {
                                                                }
                                                                z6 = false;
                                                            } else if (Utils.getDownloadRate(c17520aM115976a.m115935j(), c17520aM115976a.m115938m()) >= iM115985f) {
                                                                z6 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            z3 = false;
                                            z4 = false;
                                            if (MBridgeConstans.DEBUG) {
                                                C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " checkResourceReadyState error", e);
                                            }
                                            if (c17520aM115976a.m115913a()) {
                                                z5 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            c17520aM115976a.m115912a(z5);
                                            if (z5) {
                                                arrayList.add(c17520aM115976a);
                                            }
                                            if (MBridgeConstans.DEBUG) {
                                                rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
                                                if (rsIgnoreCheckRule == null) {
                                                    rsIgnoreCheckRule = new ArrayList<>();
                                                }
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(this.f127220d);
                                                sb.append("  campaign name = ");
                                                sb.append(campaignEx.getAppName());
                                                sb.append("\n\t\tcampaign id = ");
                                                sb.append(campaignEx.getId());
                                                sb.append("\n\t\trequest id = ");
                                                sb.append(campaignEx.getRequestId());
                                                sb.append("\n\t\tadType = ");
                                                sb.append(this.f127222f);
                                                sb.append("\n\t\tunitID = ");
                                                sb.append(this.f127220d);
                                                sb.append("\n\t\tisReady = ");
                                                sb.append(z5);
                                                sb.append("\n\t\tisDynamicView = ");
                                                sb.append(campaignEx.isDynamicView());
                                                sb.append("\n\t\tisTPL = ");
                                                sb.append(!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()));
                                                sb.append("\n\t\tcurrentSuccessSize = ");
                                                sb.append(arrayList.size());
                                                sb.append("\n\t\tisReadyCheckSize = ");
                                                sb.append(size);
                                                sb.append("\n\t\ttotalCampaignSize = ");
                                                sb.append(this.f127223g.size());
                                                sb.append("\n\t\tlinkType = ");
                                                sb.append(campaignEx.getLinkType());
                                                sb.append("\n\t\tloadTimeoutState = ");
                                                sb.append(campaignEx.getLoadTimeoutState());
                                                sb.append("\n\t\tisVideoReady = ");
                                                sb.append(z6);
                                                sb.append("\n\t\t\tisIgnore = ");
                                                sb.append(rsIgnoreCheckRule.contains(0));
                                                sb.append("\n\t\t\treadyRate == ");
                                                sb.append(m115985f(campaignEx));
                                                sb.append("\n\t\t\tCDRate = ");
                                                sb.append(m115982e());
                                                sb.append("\n\t\t\tdlnet = ");
                                                sb.append(m115984f());
                                                sb.append("\n\t\t\tctn = ");
                                                sb.append(m115981d(campaignEx));
                                                sb.append("\n\t\t\tdownloadState = ");
                                                iM115936k = c17520aM115976a.m115936k();
                                                if (iM115936k == 0) {
                                                    str = "DOWNLOAD_READY";
                                                } else if (iM115936k == 1) {
                                                    str = "DOWNLOAD_RUN";
                                                } else if (iM115936k == 2) {
                                                    str = "DOWNLOAD_PAUSE";
                                                } else if (iM115936k == 4) {
                                                    str = "DOWNLOAD_STOP";
                                                } else if (iM115936k != 5) {
                                                    str = "Unknown";
                                                } else {
                                                    str = "DOWNLOAD_DONE";
                                                }
                                                sb.append(str);
                                                sb.append("\n\t\tisTemplateReady = ");
                                                sb.append(z4);
                                                sb.append("\n\t\t\tisIgnore = ");
                                                sb.append(rsIgnoreCheckRule.contains(1));
                                                sb.append("\n\t\tisEndCardReady = ");
                                                sb.append(z3);
                                                sb.append("\n\t\t\tisIgnore = ");
                                                sb.append(rsIgnoreCheckRule.contains(2));
                                                sb.append("\n\t\t\tisOnlyPlayable = ");
                                                sb.append(m115983e(campaignEx));
                                                sb.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
                                                sb.append(C16494ak.m113084l(campaignEx.getendcard_url()));
                                                C16489af.m112967b("RewardVideoRefactorManager", sb.toString());
                                            }
                                        }
                                    } else if (campaignEx.getIsTimeoutCheckVideoStatus() == 1) {
                                        long jM115938m2 = c17520aM115976a.m115938m();
                                        long jM115935j2 = c17520aM115976a.m115935j();
                                        if (z2) {
                                            if (!TextUtils.isEmpty(c17520aM115976a.m115927e())) {
                                                if (iM115985f == 0) {
                                                    if (c17520aM115976a.m115937l() != null) {
                                                    }
                                                    z6 = false;
                                                } else if (Utils.getDownloadRate(c17520aM115976a.m115935j(), c17520aM115976a.m115938m()) >= iM115985f) {
                                                    z6 = false;
                                                }
                                            }
                                        } else if (!TextUtils.isEmpty(c17520aM115976a.m115927e())) {
                                            if (iM115985f == 0) {
                                                if (c17520aM115976a.m115937l() != null) {
                                                }
                                                z6 = false;
                                            } else if (Utils.getDownloadRate(c17520aM115976a.m115935j(), c17520aM115976a.m115938m()) >= iM115985f) {
                                                z6 = false;
                                            }
                                        }
                                    } else {
                                        long jM115938m3 = c17520aM115976a.m115938m();
                                        long jM115935j3 = c17520aM115976a.m115935j();
                                        if (z2) {
                                            if (!TextUtils.isEmpty(c17520aM115976a.m115927e())) {
                                                if (iM115985f == 0) {
                                                    if (c17520aM115976a.m115937l() != null) {
                                                    }
                                                    z6 = false;
                                                } else if (Utils.getDownloadRate(c17520aM115976a.m115935j(), c17520aM115976a.m115938m()) >= iM115985f) {
                                                    z6 = false;
                                                }
                                            }
                                        } else if (!TextUtils.isEmpty(c17520aM115976a.m115927e())) {
                                            if (iM115985f == 0) {
                                                if (c17520aM115976a.m115937l() != null) {
                                                }
                                                z6 = false;
                                            } else if (Utils.getDownloadRate(c17520aM115976a.m115935j(), c17520aM115976a.m115938m()) >= iM115985f) {
                                                z6 = false;
                                            }
                                        }
                                    }
                                }
                                z6 = true;
                            }
                            c17520aM115976a.m115925d(z6);
                            z3 = c17520aM115976a.m115918b() || m115977a(campaignEx.getendcard_url(), campaignEx, c17520aM115976a);
                            if (loadTimeoutState == 0 && z3) {
                                try {
                                    c17520aM115976a.m115917b(true);
                                } catch (Exception e4) {
                                    e = e4;
                                    z4 = false;
                                    if (MBridgeConstans.DEBUG) {
                                        C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " checkResourceReadyState error", e);
                                    }
                                    if (c17520aM115976a.m115913a()) {
                                        z5 = true;
                                    } else {
                                        z5 = true;
                                    }
                                    c17520aM115976a.m115912a(z5);
                                    if (z5) {
                                        arrayList.add(c17520aM115976a);
                                    }
                                    if (MBridgeConstans.DEBUG) {
                                        rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
                                        if (rsIgnoreCheckRule == null) {
                                            rsIgnoreCheckRule = new ArrayList<>();
                                        }
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(this.f127220d);
                                        sb2.append("  campaign name = ");
                                        sb2.append(campaignEx.getAppName());
                                        sb2.append("\n\t\tcampaign id = ");
                                        sb2.append(campaignEx.getId());
                                        sb2.append("\n\t\trequest id = ");
                                        sb2.append(campaignEx.getRequestId());
                                        sb2.append("\n\t\tadType = ");
                                        sb2.append(this.f127222f);
                                        sb2.append("\n\t\tunitID = ");
                                        sb2.append(this.f127220d);
                                        sb2.append("\n\t\tisReady = ");
                                        sb2.append(z5);
                                        sb2.append("\n\t\tisDynamicView = ");
                                        sb2.append(campaignEx.isDynamicView());
                                        sb2.append("\n\t\tisTPL = ");
                                        sb2.append(!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()));
                                        sb2.append("\n\t\tcurrentSuccessSize = ");
                                        sb2.append(arrayList.size());
                                        sb2.append("\n\t\tisReadyCheckSize = ");
                                        sb2.append(size);
                                        sb2.append("\n\t\ttotalCampaignSize = ");
                                        sb2.append(this.f127223g.size());
                                        sb2.append("\n\t\tlinkType = ");
                                        sb2.append(campaignEx.getLinkType());
                                        sb2.append("\n\t\tloadTimeoutState = ");
                                        sb2.append(campaignEx.getLoadTimeoutState());
                                        sb2.append("\n\t\tisVideoReady = ");
                                        sb2.append(z6);
                                        sb2.append("\n\t\t\tisIgnore = ");
                                        sb2.append(rsIgnoreCheckRule.contains(0));
                                        sb2.append("\n\t\t\treadyRate == ");
                                        sb2.append(m115985f(campaignEx));
                                        sb2.append("\n\t\t\tCDRate = ");
                                        sb2.append(m115982e());
                                        sb2.append("\n\t\t\tdlnet = ");
                                        sb2.append(m115984f());
                                        sb2.append("\n\t\t\tctn = ");
                                        sb2.append(m115981d(campaignEx));
                                        sb2.append("\n\t\t\tdownloadState = ");
                                        iM115936k = c17520aM115976a.m115936k();
                                        if (iM115936k == 0) {
                                            str = "DOWNLOAD_READY";
                                        } else if (iM115936k == 1) {
                                            str = "DOWNLOAD_RUN";
                                        } else if (iM115936k == 2) {
                                            str = "DOWNLOAD_PAUSE";
                                        } else if (iM115936k == 4) {
                                            str = "DOWNLOAD_STOP";
                                        } else if (iM115936k != 5) {
                                            str = "Unknown";
                                        } else {
                                            str = "DOWNLOAD_DONE";
                                        }
                                        sb2.append(str);
                                        sb2.append("\n\t\tisTemplateReady = ");
                                        sb2.append(z4);
                                        sb2.append("\n\t\t\tisIgnore = ");
                                        sb2.append(rsIgnoreCheckRule.contains(1));
                                        sb2.append("\n\t\tisEndCardReady = ");
                                        sb2.append(z3);
                                        sb2.append("\n\t\t\tisIgnore = ");
                                        sb2.append(rsIgnoreCheckRule.contains(2));
                                        sb2.append("\n\t\t\tisOnlyPlayable = ");
                                        sb2.append(m115983e(campaignEx));
                                        sb2.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
                                        sb2.append(C16494ak.m113084l(campaignEx.getendcard_url()));
                                        C16489af.m112967b("RewardVideoRefactorManager", sb2.toString());
                                    }
                                }
                            }
                            if (c17520aM115976a.m115922c()) {
                                z4 = true;
                            } else {
                                String strM115978b = m115978b(campaignEx);
                                if (TextUtils.isEmpty(strM115978b) || c17520aM115976a.m115922c() || campaignEx.isDynamicView() || !((campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) && campaignEx.getLoadTimeoutState() == 0 && C17525f.m115966a(strM115978b) == null)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                            if (loadTimeoutState == 0 && z4) {
                                try {
                                    c17520aM115976a.m115921c(true);
                                } catch (Exception e5) {
                                    e = e5;
                                    if (MBridgeConstans.DEBUG) {
                                        C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " checkResourceReadyState error", e);
                                    }
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z6 = false;
                        }
                        if (c17520aM115976a.m115913a() || (z6 && z3 && z4)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c17520aM115976a.m115912a(z5);
                        if (z5) {
                            arrayList.add(c17520aM115976a);
                        }
                        if (MBridgeConstans.DEBUG) {
                            rsIgnoreCheckRule = campaignEx.getRsIgnoreCheckRule();
                            if (rsIgnoreCheckRule == null) {
                                rsIgnoreCheckRule = new ArrayList<>();
                            }
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f127220d);
                            sb3.append("  campaign name = ");
                            sb3.append(campaignEx.getAppName());
                            sb3.append("\n\t\tcampaign id = ");
                            sb3.append(campaignEx.getId());
                            sb3.append("\n\t\trequest id = ");
                            sb3.append(campaignEx.getRequestId());
                            sb3.append("\n\t\tadType = ");
                            sb3.append(this.f127222f);
                            sb3.append("\n\t\tunitID = ");
                            sb3.append(this.f127220d);
                            sb3.append("\n\t\tisReady = ");
                            sb3.append(z5);
                            sb3.append("\n\t\tisDynamicView = ");
                            sb3.append(campaignEx.isDynamicView());
                            sb3.append("\n\t\tisTPL = ");
                            sb3.append(!TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()));
                            sb3.append("\n\t\tcurrentSuccessSize = ");
                            sb3.append(arrayList.size());
                            sb3.append("\n\t\tisReadyCheckSize = ");
                            sb3.append(size);
                            sb3.append("\n\t\ttotalCampaignSize = ");
                            sb3.append(this.f127223g.size());
                            sb3.append("\n\t\tlinkType = ");
                            sb3.append(campaignEx.getLinkType());
                            sb3.append("\n\t\tloadTimeoutState = ");
                            sb3.append(campaignEx.getLoadTimeoutState());
                            sb3.append("\n\t\tisVideoReady = ");
                            sb3.append(z6);
                            sb3.append("\n\t\t\tisIgnore = ");
                            sb3.append(rsIgnoreCheckRule.contains(0));
                            sb3.append("\n\t\t\treadyRate == ");
                            sb3.append(m115985f(campaignEx));
                            sb3.append("\n\t\t\tCDRate = ");
                            sb3.append(m115982e());
                            sb3.append("\n\t\t\tdlnet = ");
                            sb3.append(m115984f());
                            sb3.append("\n\t\t\tctn = ");
                            sb3.append(m115981d(campaignEx));
                            sb3.append("\n\t\t\tdownloadState = ");
                            iM115936k = c17520aM115976a.m115936k();
                            if (iM115936k == 0) {
                                str = "DOWNLOAD_READY";
                            } else if (iM115936k == 1) {
                                str = "DOWNLOAD_RUN";
                            } else if (iM115936k == 2) {
                                str = "DOWNLOAD_PAUSE";
                            } else if (iM115936k == 4) {
                                str = "DOWNLOAD_STOP";
                            } else if (iM115936k != 5) {
                                str = "Unknown";
                            } else {
                                str = "DOWNLOAD_DONE";
                            }
                            sb3.append(str);
                            sb3.append("\n\t\tisTemplateReady = ");
                            sb3.append(z4);
                            sb3.append("\n\t\t\tisIgnore = ");
                            sb3.append(rsIgnoreCheckRule.contains(1));
                            sb3.append("\n\t\tisEndCardReady = ");
                            sb3.append(z3);
                            sb3.append("\n\t\t\tisIgnore = ");
                            sb3.append(rsIgnoreCheckRule.contains(2));
                            sb3.append("\n\t\t\tisOnlyPlayable = ");
                            sb3.append(m115983e(campaignEx));
                            sb3.append("\n\t\t\tisPlayableEndCard(dynamicView) = ");
                            sb3.append(C16494ak.m113084l(campaignEx.getendcard_url()));
                            C16489af.m112967b("RewardVideoRefactorManager", sb3.toString());
                        }
                    }
                } catch (Exception e7) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " isReady error", e7);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m115989a() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f127223g;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " load campaignExes is null");
            return;
        }
        for (CampaignEx campaignEx : copyOnWriteArrayList) {
            if (campaignEx != null) {
                try {
                    String str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                    if (!this.f127224h.containsKey(str)) {
                        m115976a(campaignEx, str, (C17520a) null);
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " handlerCampaignLoadEvent error", e3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115990a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                this.f127223g.add(campaignEx);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " update error", e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115991a(InterfaceC17530a interfaceC17530a) {
        this.f127217a = interfaceC17530a;
    }

    /* JADX INFO: renamed from: a */
    public final void m115992a(String str, InterfaceC17530a interfaceC17530a) {
        if (this.f127218b == null) {
            this.f127218b = new ConcurrentHashMap<>();
        }
        if (interfaceC17530a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f127218b.put(str, interfaceC17530a);
    }

    /* JADX INFO: renamed from: a */
    public final void m115993a(List<CampaignEx> list) {
        if (list != null) {
            try {
                this.f127223g.addAll(list);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " update error", e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17520a m115994b() {
        List<C17520a> listM115988a;
        if (this.f127223g.size() == 0) {
            C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " isReady campaignExes is null");
            return null;
        }
        try {
            listM115988a = m115988a((List<CampaignEx>) this.f127223g, false);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("RewardVideoRefactorManager", this.f127220d + " isReady error", e3);
            }
            listM115988a = null;
        }
        if (listM115988a == null || listM115988a.size() <= 0) {
            return null;
        }
        return listM115988a.get(0);
    }

    /* JADX INFO: renamed from: b */
    public final void m115995b(String str) {
        C17520a c17520aRemove;
        CampaignEx campaignExM115937l;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!this.f127224h.containsKey(str) || (c17520aRemove = this.f127224h.remove(str)) == null || (campaignExM115937l = c17520aRemove.m115937l()) == null) {
                return;
            }
            this.f127223g.remove(campaignExM115937l);
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("RewardVideoRefactorManager", this.f127220d + " removeCampaignDownloadTask campaign name: " + campaignExM115937l.getAppName());
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("RewardVideoRefactorManager", this.f127220d + " removeCampaignDownloadTask error:" + e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C17520a m115996c() {
        try {
            return m115994b();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C16489af.m112967b("RewardVideoRefactorManager", this.f127220d + " getCampaignDownLoadTask error:" + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList<Map<String, C17520a>> m115997d() {
        try {
            CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(this.f127224h);
            return copyOnWriteArrayList;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C16489af.m112967b("RewardVideoRefactorManager", this.f127220d + " getCampaignDownLoadTaskList error:" + e3.getMessage());
            return null;
        }
    }
}
