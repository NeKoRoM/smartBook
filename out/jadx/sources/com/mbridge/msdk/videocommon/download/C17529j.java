package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.j */
/* JADX INFO: loaded from: classes14.dex */
public final class C17529j {

    /* JADX INFO: renamed from: e */
    private InterfaceC17530a f127232e;

    /* JADX INFO: renamed from: g */
    private ConcurrentHashMap<String, InterfaceC17530a> f127234g;

    /* JADX INFO: renamed from: j */
    private Context f127237j;

    /* JADX INFO: renamed from: l */
    private String f127239l;

    /* JADX INFO: renamed from: m */
    private C17519c f127240m;

    /* JADX INFO: renamed from: o */
    private int f127242o;

    /* JADX INFO: renamed from: p */
    private C17528i f127243p;

    /* JADX INFO: renamed from: q */
    private boolean f127244q;

    /* JADX INFO: renamed from: c */
    private List<CampaignEx> f127230c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private boolean f127231d = true;

    /* JADX INFO: renamed from: f */
    private String f127233f = "";

    /* JADX INFO: renamed from: h */
    private InterfaceC17522c f127235h = new InterfaceC17522c() { // from class: com.mbridge.msdk.videocommon.download.j.1
        @Override // com.mbridge.msdk.videocommon.download.InterfaceC17522c
        /* JADX INFO: renamed from: a */
        public final void mo115959a(long j3, int i3) {
            if (i3 == 5 || i3 == 4) {
                C17529j.this.f127231d = true;
                C17529j.this.m116018a();
            }
            if (i3 == 2) {
                C17529j.this.f127231d = true;
            }
        }
    };

    /* JADX INFO: renamed from: i */
    private CopyOnWriteArrayList<Map<String, C17520a>> f127236i = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: k */
    private long f127238k = 3600;

    /* JADX INFO: renamed from: n */
    private int f127241n = 1;

    /* JADX INFO: renamed from: a */
    C16184k f127228a = null;

    /* JADX INFO: renamed from: b */
    C16184k f127229b = null;

    public C17529j(Context context, CampaignEx campaignEx, String str, int i3) {
        this.f127242o = 1;
        try {
            boolean zM115973a = C17527h.a.f127216a.m115973a(i3);
            this.f127244q = zM115973a;
            if (zM115973a) {
                this.f127239l = str;
                this.f127242o = i3;
                this.f127243p = new C17528i(campaignEx, str, i3);
                return;
            }
        } catch (Exception unused) {
            this.f127243p = null;
            this.f127244q = false;
        }
        this.f127237j = C16315c.m112030m().m111984c();
        List<CampaignEx> list = this.f127230c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.f127239l = str;
        this.f127242o = i3;
        m116007b(this.f127230c);
    }

    public C17529j(Context context, List<CampaignEx> list, String str, int i3) {
        this.f127242o = 1;
        try {
            boolean zM115973a = C17527h.a.f127216a.m115973a(i3);
            this.f127244q = zM115973a;
            if (zM115973a) {
                this.f127239l = str;
                this.f127242o = i3;
                this.f127243p = new C17528i(list, str, i3);
                return;
            }
        } catch (Exception unused) {
            this.f127243p = null;
            this.f127244q = false;
        }
        this.f127237j = C16315c.m112030m().m111984c();
        List<CampaignEx> list2 = this.f127230c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.f127239l = str;
        this.f127242o = i3;
        m116007b(this.f127230c);
    }

    /* JADX INFO: renamed from: a */
    private boolean m115999a(int i3, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
            C16489af.m112969c("UnitCacheCtroller", "Is not check template download status");
            return true;
        }
        if (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0) {
            C16489af.m112964a("UnitCacheCtroller", "check template 下载情况：" + H5DownLoadManager.getInstance().getH5ResAddress(str));
            if (H5DownLoadManager.getInstance().getH5ResAddress(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m116000a(C17520a c17520a, int i3) {
        long jM115938m = c17520a.m115938m();
        long jM115935j = c17520a.m115935j();
        if (TextUtils.isEmpty(c17520a.m115927e())) {
            C16489af.m112964a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i3 == 0) {
            if (c17520a.m115937l() != null && !TextUtils.isEmpty(c17520a.m115937l().getVideoUrlEncode())) {
                return true;
            }
        } else if (jM115935j > 0 && jM115938m * 100 >= jM115935j * ((long) i3)) {
            if (i3 != 100 || c17520a.m115936k() == 5) {
                return true;
            }
            c17520a.m115944s();
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m116001a(C17520a c17520a, int i3, boolean z2) {
        long jM115938m = c17520a.m115938m();
        long jM115935j = c17520a.m115935j();
        if (TextUtils.isEmpty(c17520a.m115927e())) {
            C16489af.m112964a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx campaignExM115937l = c17520a.m115937l();
        if (campaignExM115937l != null) {
            if (campaignExM115937l.getRsIgnoreCheckRule() != null && campaignExM115937l.getRsIgnoreCheckRule().size() > 0 && campaignExM115937l.getRsIgnoreCheckRule().contains(0)) {
                C16489af.m112969c("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (campaignExM115937l.getIsTimeoutCheckVideoStatus() == 1 && campaignExM115937l.getVideoCheckType() == 1) {
                return true;
            }
            if (z2 && campaignExM115937l.getVideoCheckType() == 1) {
                if (i3 == 0) {
                    return true;
                }
                if ((jM115935j != 0 || jM115938m != 0) && jM115938m >= ((long) (i3 / 100)) * jM115935j) {
                    campaignExM115937l.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return m116000a(c17520a, i3);
    }

    /* JADX INFO: renamed from: a */
    private boolean m116003a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !C16494ak.m113084l(str)) || C16499ap.m113095a(str) || m116008b(str, campaignEx);
            }
            C16489af.m112969c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            C16489af.m112968b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m116004a(CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList) {
        try {
            for (Map<String, C17520a> map : copyOnWriteArrayList) {
                if (map != null) {
                    Iterator<Map.Entry<String, C17520a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().m115936k() == 1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private int m116005b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            return campaignEx.getReady_rate() != -1 ? campaignEx.getReady_rate() : m116012e(campaignEx);
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc A[Catch: Exception -> 0x00f2, TryCatch #3 {Exception -> 0x00f2, blocks: (B:34:0x00b2, B:36:0x00bc, B:38:0x00c5, B:39:0x00cb, B:41:0x00d3, B:42:0x00e7, B:44:0x00eb), top: B:115:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5 A[Catch: Exception -> 0x00f2, TryCatch #3 {Exception -> 0x00f2, blocks: (B:34:0x00b2, B:36:0x00bc, B:38:0x00c5, B:39:0x00cb, B:41:0x00d3, B:42:0x00e7, B:44:0x00eb), top: B:115:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3 A[Catch: Exception -> 0x00f2, TryCatch #3 {Exception -> 0x00f2, blocks: (B:34:0x00b2, B:36:0x00bc, B:38:0x00c5, B:39:0x00cb, B:41:0x00d3, B:42:0x00e7, B:44:0x00eb), top: B:115:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb A[Catch: Exception -> 0x00f2, TRY_LEAVE, TryCatch #3 {Exception -> 0x00f2, blocks: (B:34:0x00b2, B:36:0x00bc, B:38:0x00c5, B:39:0x00cb, B:41:0x00d3, B:42:0x00e7, B:44:0x00eb), top: B:115:0x00b2 }] */
    /* JADX INFO: renamed from: b */
    private void m116007b(List<CampaignEx> list) {
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList;
        C17517a c17517aM115791b;
        C17519c c17519c;
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.get(0) != null) {
            this.f127233f = list.get(0).getCurrentLocalRid();
        }
        m116013e();
        m116011d();
        int i3 = this.f127242o;
        if (i3 == 1) {
            try {
                if (!TextUtils.isEmpty(this.f127239l)) {
                    C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), this.f127239l);
                    this.f127228a = c16184kM111494d;
                    if (c16184kM111494d == null) {
                        this.f127228a = C16184k.m111519d(this.f127239l);
                    }
                    C16184k c16184k = this.f127228a;
                    if (c16184k != null) {
                        this.f127238k = c16184k.m111443j();
                        this.f127241n = this.f127228a.m111445k();
                    }
                }
            } catch (Exception unused) {
                C16489af.m112967b("UnitCacheCtroller", "make sure your had put native video jar into your project");
                return;
            }
        } else if (i3 == 287) {
            try {
                c17517aM115791b = C17518b.m115780a().m115791b();
                if (c17517aM115791b == null) {
                    C17518b.m115780a().m115795c();
                }
                if (c17517aM115791b != null) {
                    this.f127238k = c17517aM115791b.m115775g();
                }
                if (!TextUtils.isEmpty(this.f127239l)) {
                    this.f127240m = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), this.f127239l);
                }
                c17519c = this.f127240m;
                if (c17519c != null) {
                    this.f127241n = c17519c.m115866w();
                }
            } catch (Exception unused2) {
                C16489af.m112967b("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        } else if (i3 == 298) {
            C16184k c16184kM111491b = C16181h.m111482a().m111491b(C16315c.m112030m().m111997k(), this.f127239l);
            this.f127229b = c16184kM111491b;
            if (c16184kM111491b == null) {
                this.f127229b = C16181h.m111482a().m111486a(C16315c.m112030m().m111997k(), this.f127239l);
            }
            C16184k c16184k2 = this.f127229b;
            if (c16184k2 != null) {
                this.f127238k = c16184k2.m111443j();
                this.f127241n = this.f127229b.m111445k();
            }
        } else if (i3 == 94) {
            c17517aM115791b = C17518b.m115780a().m115791b();
            if (c17517aM115791b == null) {
                C17518b.m115780a().m115795c();
            }
            if (c17517aM115791b != null) {
                this.f127238k = c17517aM115791b.m115775g();
            }
            if (!TextUtils.isEmpty(this.f127239l)) {
                this.f127240m = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), this.f127239l);
            }
            c17519c = this.f127240m;
            if (c17519c != null) {
                this.f127241n = c17519c.m115866w();
            }
        } else if (i3 == 95) {
            try {
                if (!TextUtils.isEmpty(this.f127239l)) {
                    C16184k c16184kM111494d2 = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), this.f127239l);
                    if (c16184kM111494d2 == null) {
                        c16184kM111494d2 = C16184k.m111520e(this.f127239l);
                    }
                    if (c16184kM111494d2 != null) {
                        this.f127238k = c16184kM111494d2.m111443j();
                        this.f127241n = c16184kM111494d2.m111445k();
                    }
                }
            } catch (Exception unused3) {
                C16489af.m112967b("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                return;
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            CampaignEx campaignEx = list.get(i4);
            if (campaignEx != null) {
                int i5 = this.f127242o;
                String str = (i5 == 94 || i5 == 287) ? campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode() : campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken();
                if ((m116009c(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.f127236i) != null) {
                    synchronized (copyOnWriteArrayList) {
                        int i6 = 0;
                        while (true) {
                            try {
                                if (i6 >= this.f127236i.size()) {
                                    C17520a c17520a = new C17520a(this.f127237j, campaignEx, this.f127239l, this.f127241n);
                                    c17520a.m115905a(this.f127241n);
                                    c17520a.m115923d(this.f127242o);
                                    HashMap map = new HashMap();
                                    map.put(str, c17520a);
                                    this.f127236i.add(map);
                                    break;
                                }
                                Map<String, C17520a> map2 = this.f127236i.get(i6);
                                if (map2 != null && map2.containsKey(str)) {
                                    C17520a c17520a2 = map2.get(str);
                                    if (c17520a2 != null) {
                                        c17520a2.m115908a(campaignEx);
                                        c17520a2.m115905a(this.f127241n);
                                        c17520a2.m115929e(false);
                                        map2.remove(str);
                                        map2.put(str, c17520a2);
                                        this.f127236i.set(i6, map2);
                                    }
                                    m116014f(campaignEx);
                                    break;
                                }
                                i6++;
                            } catch (Throwable th) {
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("UnitCacheCtroller", th.getMessage());
                                }
                            }
                        }
                        try {
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }
        List<CampaignEx> list2 = this.f127230c;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.f127230c.clear();
    }

    /* JADX INFO: renamed from: b */
    private boolean m116008b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !m116009c(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
            return C16499ap.m113096b(H5DownLoadManager.getInstance().getH5ResAddress(str)) || C16499ap.m113096b(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str));
        }
        C16489af.m112969c("UnitCacheCtroller", "Is not check endCard download status : " + str);
        return true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m116009c(CampaignEx campaignEx) {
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

    /* JADX INFO: renamed from: d */
    private int m116010d(CampaignEx campaignEx) {
        try {
            C16184k c16184k = this.f127228a;
            if (c16184k != null) {
                return c16184k.m111455p();
            }
            return 100;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            C16489af.m112967b("UnitCacheCtroller", e3.getMessage());
            return 100;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m116011d() {
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList;
        if ((this.f127244q && this.f127243p != null) || C16491ah.m112977a().m112988a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.f127236i) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i3 = 0;
                    while (i3 < this.f127236i.size()) {
                        Map<String, C17520a> map = this.f127236i.get(i3);
                        Iterator<Map.Entry<String, C17520a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            C17520a value = it.next().getValue();
                            if (value != null) {
                                if (jCurrentTimeMillis - value.m115932g() > this.f127238k * 1000 && value.m115936k() == 1) {
                                    value.m115916b(MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT);
                                    value.m115905a(this.f127241n);
                                    value.m115944s();
                                    this.f127236i.remove(map);
                                    i3--;
                                }
                                if (value.m115936k() != 1 && value.m115936k() != 5 && value.m115936k() != 0) {
                                    value.m115944s();
                                    this.f127236i.remove(map);
                                    i3--;
                                }
                            }
                        }
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private int m116012e(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.f127229b == null) {
                    this.f127229b = C16181h.m111482a().m111492c(C16315c.m112030m().m111997k(), this.f127239l);
                }
                return this.f127229b.m111455p();
            }
            if (campaignEx.getAdType() == 42) {
                return m116010d(null);
            }
            if (this.f127240m == null) {
                this.f127240m = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f127239l, false);
            }
            return this.f127240m.m115856r();
        } catch (Throwable th) {
            C16489af.m112968b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m116013e() {
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList = this.f127236i;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i3 = 0;
                    while (i3 < this.f127236i.size()) {
                        try {
                            Map<String, C17520a> map = this.f127236i.get(i3);
                            Iterator<Map.Entry<String, C17520a>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                C17520a value = it.next().getValue();
                                if (value != null && value.m115937l() != null && value.m115931f()) {
                                    value.m115943r();
                                    this.f127236i.remove(map);
                                    i3--;
                                }
                            }
                            i3++;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused) {
                C16489af.m112967b("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m116014f(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("cache", 1);
                c16458e.m112758a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(m116005b(campaignEx)));
                if (m116005b(campaignEx) == 100) {
                    c16458e.m112758a("resumed_breakpoint", "2");
                } else {
                    c16458e.m112758a("resumed_breakpoint", "1");
                }
                c16458e.m112758a("resource_type", 4);
                c16458e.m112758a("scenes", "1");
                c16458e.m112758a("url", campaignEx.getVideoUrlEncode());
                C16457d.m112733a().m112742a("m_download_start", campaignEx, c16458e);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a4 A[Catch: all -> 0x0033, DONT_GENERATE, TRY_ENTER, TryCatch #0 {, blocks: (B:11:0x0019, B:15:0x0025, B:17:0x0031, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:90:0x0171, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:100:0x019c, B:102:0x019e, B:104:0x01a4, B:106:0x01a6, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:129:0x0209, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:151:0x024b, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:160:0x0267, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:80:0x0147, B:82:0x0149, B:84:0x0153, B:169:0x028b, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:165:0x0285, B:29:0x004f, B:168:0x0288), top: B:175:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01a6 A[Catch: all -> 0x0033, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x0019, B:15:0x0025, B:17:0x0031, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:90:0x0171, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:100:0x019c, B:102:0x019e, B:104:0x01a4, B:106:0x01a6, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:129:0x0209, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:151:0x024b, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:160:0x0267, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:80:0x0147, B:82:0x0149, B:84:0x0153, B:169:0x028b, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:165:0x0285, B:29:0x004f, B:168:0x0288), top: B:175:0x0019, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01b7 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01c1 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ce A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f8 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x01fe A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x020b A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_ENTER, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0218  */
    /* JADX WARN: Code duplicated, block: B:141:0x022c A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0232  */
    /* JADX WARN: Code duplicated, block: B:145:0x0237 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x023b A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0257 A[Catch: all -> 0x0033, Exception -> 0x0036, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0155 A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_ENTER, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0167 A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0178 A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_ENTER, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0194 A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:11:0x0019, B:15:0x0025, B:32:0x0077, B:33:0x007c, B:35:0x0084, B:36:0x0094, B:38:0x009a, B:40:0x00a8, B:43:0x00b2, B:44:0x00bc, B:46:0x00c2, B:53:0x00df, B:56:0x00e7, B:59:0x00ee, B:61:0x00fe, B:62:0x0106, B:86:0x0155, B:88:0x0167, B:94:0x0178, B:96:0x017e, B:98:0x0194, B:102:0x019e, B:110:0x01aa, B:112:0x01b7, B:114:0x01c1, B:116:0x01ce, B:123:0x01f2, B:125:0x01f8, B:127:0x01fe, B:131:0x020b, B:139:0x0221, B:141:0x022c, B:145:0x0237, B:147:0x023b, B:149:0x0245, B:153:0x024d, B:156:0x0257, B:158:0x0261, B:66:0x0113, B:68:0x0119, B:70:0x0123, B:73:0x0131, B:75:0x0137, B:77:0x013d, B:78:0x0141, B:82:0x0149, B:23:0x0039, B:25:0x0045, B:31:0x005d, B:164:0x027e, B:29:0x004f), top: B:175:0x0019, outer: #0 }] */
    /* JADX INFO: renamed from: a */
    public final C17520a m116015a(int i3, boolean z2) {
        List<CampaignEx> listM115723a;
        List<CampaignEx> list;
        boolean zIsEmpty;
        int iM115936k;
        int i4;
        long jM115932g;
        int i5;
        C17528i c17528i;
        i3 = i3;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            return c17528i.m115994b();
        }
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList = this.f127236i;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                int i6 = this.f127242o;
                int i7 = 94;
                if (i6 == 94 || i6 == 287) {
                    listM115723a = C17510a.m115721a().m115723a(this.f127239l, 1, z2);
                    if ((listM115723a == null || listM115723a.size() == 0) && (i3 == 94 || i3 == 287)) {
                        listM115723a = C17510a.m115721a().m115740c(this.f127239l, 1, z2, "");
                    }
                    if (listM115723a == null) {
                        C16489af.m112964a("UnitCacheCtroller", "UnitCache isReady campaignList = 0");
                        return null;
                    }
                    C16489af.m112964a("UnitCacheCtroller", "UnitCache isReady campaignList = " + listM115723a.size());
                } else {
                    listM115723a = C17510a.m115721a().m115725a(this.f127239l, 1);
                    if (listM115723a == null) {
                        return null;
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i8 = 0;
                while (i8 < this.f127236i.size()) {
                    Map<String, C17520a> map = this.f127236i.get(i8);
                    Iterator<Map.Entry<String, C17520a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        C17520a value = it.next().getValue();
                        if (value != null && value.m115937l() != null) {
                            CampaignEx campaignExM115937l = value.m115937l();
                            Iterator<CampaignEx> it2 = listM115723a.iterator();
                            boolean z3 = false;
                            while (it2.hasNext()) {
                                if (campaignExM115937l.getId().equals(it2.next().getId())) {
                                    z3 = true;
                                }
                            }
                            if (z3 && ((!z2 || campaignExM115937l.isBidCampaign()) && (z2 || !campaignExM115937l.isBidCampaign()))) {
                                String str = campaignExM115937l.getendcard_url();
                                String videoUrlEncode = campaignExM115937l.getVideoUrlEncode();
                                String strM112255e = campaignExM115937l.getRewardTemplateMode() != null ? campaignExM115937l.getRewardTemplateMode().m112255e() : "";
                                campaignExM115937l.getRewardTemplateMode();
                                if (this.f127242o == i7 || i3 == 287) {
                                    if (TextUtils.isEmpty(strM112255e) || strM112255e.contains(CampaignEx.KEY_IS_CMPT_ENTRY) || m115999a(this.f127242o, campaignExM115937l, strM112255e)) {
                                        if (!m116008b(str, campaignExM115937l)) {
                                            zIsEmpty = TextUtils.isEmpty(value.m115942q());
                                            iM115936k = value.m115936k();
                                            if (this.f127242o != 298 && m116000a(value, m116005b(campaignExM115937l))) {
                                                return value;
                                            }
                                            if (iM115936k != 5) {
                                                if (C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                    list = listM115723a;
                                                    if (this.f127242o == 95) {
                                                        if (!C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                        }
                                                        if (iM115936k == 1) {
                                                            if (value.m115931f()) {
                                                                i7 = 94;
                                                            } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                return value;
                                                            }
                                                        }
                                                        i4 = this.f127242o;
                                                        i7 = 94;
                                                        return i4 != 94 ? value : value;
                                                        listM115723a = list;
                                                    } else {
                                                        if (value.m115931f()) {
                                                            return value;
                                                        }
                                                        value.m115943r();
                                                        this.f127236i.remove(map);
                                                    }
                                                    i8--;
                                                } else {
                                                    jM115932g = value.m115932g();
                                                    if (value.m115936k() == 1) {
                                                        list = listM115723a;
                                                        if (jCurrentTimeMillis - jM115932g > this.f127238k * 1000) {
                                                            value.m115916b(MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT);
                                                            value.m115944s();
                                                            this.f127236i.remove(map);
                                                            i8--;
                                                            i5 = this.f127242o;
                                                            if (i5 != 1 && i5 != 94) {
                                                            }
                                                        }
                                                    } else {
                                                        list = listM115723a;
                                                    }
                                                    if (this.f127242o == 95) {
                                                        if (!C16491ah.m112977a().m112988a("u_n_c_e_d", true) || (iM115936k != 4 && iM115936k != 2)) {
                                                            if (iM115936k == 1) {
                                                                if (value.m115931f()) {
                                                                    i7 = 94;
                                                                } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY && m116000a(value, m116005b(campaignExM115937l)) && m116003a(str, campaignExM115937l)) {
                                                                    return value;
                                                                }
                                                            }
                                                            i4 = this.f127242o;
                                                            i7 = 94;
                                                            if ((i4 != 94 || i4 == 287) && m116000a(value, m116005b(campaignExM115937l)) && m116003a(str, campaignExM115937l)) {
                                                            }
                                                            listM115723a = list;
                                                        }
                                                        this.f127236i.remove(map);
                                                        value.m115944s();
                                                    } else {
                                                        if (value.m115931f()) {
                                                            return value;
                                                        }
                                                        value.m115943r();
                                                        this.f127236i.remove(map);
                                                    }
                                                    i8--;
                                                }
                                                listM115723a = list;
                                                i7 = 94;
                                            } else if (value.m115931f()) {
                                                value.m115943r();
                                                this.f127236i.remove(map);
                                                i8--;
                                                i7 = 94;
                                            } else {
                                                if (zIsEmpty) {
                                                    if (m116003a(str, campaignExM115937l)) {
                                                        return value;
                                                    }
                                                    return null;
                                                }
                                                value.m115906a(0, 0);
                                                if (this.f127242o == 95) {
                                                    return value;
                                                }
                                            }
                                        } else if (value.m115931f()) {
                                            value.m115943r();
                                        } else {
                                            if (C16499ap.m113095a(videoUrlEncode)) {
                                                return value;
                                            }
                                            if (m116000a(value, m116005b(campaignExM115937l))) {
                                                return value;
                                            }
                                            zIsEmpty = TextUtils.isEmpty(value.m115942q());
                                            iM115936k = value.m115936k();
                                            if (this.f127242o != 298) {
                                            }
                                            if (iM115936k != 5) {
                                                if (C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                    jM115932g = value.m115932g();
                                                    if (value.m115936k() == 1) {
                                                        list = listM115723a;
                                                        if (jCurrentTimeMillis - jM115932g > this.f127238k * 1000) {
                                                            value.m115916b(MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT);
                                                            value.m115944s();
                                                            this.f127236i.remove(map);
                                                            i8--;
                                                            i5 = this.f127242o;
                                                            if (i5 != 1) {
                                                            }
                                                        }
                                                    } else {
                                                        list = listM115723a;
                                                    }
                                                    if (this.f127242o == 95) {
                                                        if (!C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                        }
                                                        if (iM115936k == 1) {
                                                            if (value.m115931f()) {
                                                                i7 = 94;
                                                            } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                return value;
                                                            }
                                                        }
                                                        i4 = this.f127242o;
                                                        i7 = 94;
                                                        if (i4 != 94) {
                                                        }
                                                        listM115723a = list;
                                                    } else {
                                                        if (value.m115931f()) {
                                                            return value;
                                                        }
                                                        value.m115943r();
                                                        this.f127236i.remove(map);
                                                    }
                                                    i8--;
                                                } else {
                                                    list = listM115723a;
                                                    if (this.f127242o == 95) {
                                                        if (!C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                        }
                                                        if (iM115936k == 1) {
                                                            if (value.m115931f()) {
                                                                i7 = 94;
                                                            } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                                return value;
                                                            }
                                                        }
                                                        i4 = this.f127242o;
                                                        i7 = 94;
                                                        if (i4 != 94) {
                                                        }
                                                        listM115723a = list;
                                                    } else {
                                                        if (value.m115931f()) {
                                                            return value;
                                                        }
                                                        value.m115943r();
                                                        this.f127236i.remove(map);
                                                    }
                                                    i8--;
                                                }
                                                listM115723a = list;
                                                i7 = 94;
                                            } else if (value.m115931f()) {
                                                value.m115943r();
                                                this.f127236i.remove(map);
                                                i8--;
                                                i7 = 94;
                                            } else {
                                                if (zIsEmpty) {
                                                    if (m116003a(str, campaignExM115937l)) {
                                                        return value;
                                                    }
                                                    return null;
                                                }
                                                value.m115906a(0, 0);
                                                if (this.f127242o == 95) {
                                                    return value;
                                                }
                                            }
                                        }
                                    }
                                    list = listM115723a;
                                    i7 = 94;
                                } else {
                                    zIsEmpty = TextUtils.isEmpty(value.m115942q());
                                    iM115936k = value.m115936k();
                                    if (this.f127242o != 298) {
                                    }
                                    if (iM115936k != 5) {
                                        if (C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                            jM115932g = value.m115932g();
                                            if (value.m115936k() == 1) {
                                                list = listM115723a;
                                                if (jCurrentTimeMillis - jM115932g > this.f127238k * 1000) {
                                                    value.m115916b(MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT);
                                                    value.m115944s();
                                                    this.f127236i.remove(map);
                                                    i8--;
                                                    i5 = this.f127242o;
                                                    if (i5 != 1) {
                                                    }
                                                }
                                            } else {
                                                list = listM115723a;
                                            }
                                            if (this.f127242o == 95) {
                                                if (!C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                }
                                                if (iM115936k == 1) {
                                                    if (value.m115931f()) {
                                                        i7 = 94;
                                                    } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                        return value;
                                                    }
                                                }
                                                i4 = this.f127242o;
                                                i7 = 94;
                                                if (i4 != 94) {
                                                }
                                                listM115723a = list;
                                            } else {
                                                if (value.m115931f()) {
                                                    return value;
                                                }
                                                value.m115943r();
                                                this.f127236i.remove(map);
                                            }
                                            i8--;
                                        } else {
                                            list = listM115723a;
                                            if (this.f127242o == 95) {
                                                if (!C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                }
                                                if (iM115936k == 1) {
                                                    if (value.m115931f()) {
                                                        i7 = 94;
                                                    } else if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                        return value;
                                                    }
                                                }
                                                i4 = this.f127242o;
                                                i7 = 94;
                                                if (i4 != 94) {
                                                }
                                                listM115723a = list;
                                            } else {
                                                if (value.m115931f()) {
                                                    return value;
                                                }
                                                value.m115943r();
                                                this.f127236i.remove(map);
                                            }
                                            i8--;
                                        }
                                        listM115723a = list;
                                        i7 = 94;
                                    } else if (value.m115931f()) {
                                        value.m115943r();
                                        this.f127236i.remove(map);
                                        i8--;
                                        i7 = 94;
                                    } else {
                                        if (zIsEmpty) {
                                            if (m116003a(str, campaignExM115937l)) {
                                                return value;
                                            }
                                            return null;
                                        }
                                        value.m115906a(0, 0);
                                        if (this.f127242o == 95) {
                                            return value;
                                        }
                                        list = listM115723a;
                                        i7 = 94;
                                    }
                                }
                            }
                            listM115723a = list;
                        }
                        list = listM115723a;
                        listM115723a = list;
                    }
                    i8++;
                    listM115723a = listM115723a;
                    i3 = i3;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17520a m116016a(String str) {
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            return c17528i.m115987a(str);
        }
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList = this.f127236i;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                try {
                    for (Map<String, C17520a> map : this.f127236i) {
                        if (map != null && map.containsKey(str)) {
                            return map.get(str);
                        }
                    }
                } catch (Throwable unused) {
                    C16489af.m112967b("UnitCacheCtroller", "failed to get campaignTast by cid");
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0241 A[PHI: r6
      0x0241: PHI (r6v34 java.lang.String) = (r6v33 java.lang.String), (r6v33 java.lang.String), (r6v36 java.lang.String) binds: [B:133:0x021b, B:138:0x0228, B:144:0x023e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:147:0x0245  */
    /* JADX WARN: Code duplicated, block: B:149:0x0249 A[Catch: all -> 0x00c0, Exception -> 0x00c3, TryCatch #0 {all -> 0x00c0, blocks: (B:11:0x0025, B:12:0x002a, B:14:0x0032, B:15:0x0042, B:17:0x0048, B:19:0x0056, B:22:0x0064, B:23:0x006e, B:25:0x0074, B:28:0x007e, B:30:0x0088, B:32:0x0092, B:34:0x00a0, B:36:0x00ae, B:38:0x00b8, B:49:0x00d5, B:54:0x00e4, B:57:0x00eb, B:59:0x00fb, B:61:0x0105, B:92:0x016e, B:95:0x017f, B:97:0x0185, B:99:0x0194, B:101:0x019c, B:103:0x01a7, B:105:0x01ae, B:107:0x01b2, B:111:0x01b6, B:113:0x01c3, B:115:0x01cd, B:117:0x01db, B:134:0x021d, B:137:0x0226, B:139:0x022a, B:141:0x0234, B:143:0x023a, B:149:0x0249, B:151:0x0253, B:153:0x0259, B:131:0x020a, B:67:0x0118, B:69:0x011e, B:71:0x0128, B:78:0x013b, B:80:0x0141, B:82:0x0147, B:83:0x014d, B:85:0x0153, B:86:0x0157, B:88:0x0161, B:161:0x0274, B:162:0x0277), top: B:175:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0253 A[Catch: all -> 0x00c0, Exception -> 0x00c3, TryCatch #0 {all -> 0x00c0, blocks: (B:11:0x0025, B:12:0x002a, B:14:0x0032, B:15:0x0042, B:17:0x0048, B:19:0x0056, B:22:0x0064, B:23:0x006e, B:25:0x0074, B:28:0x007e, B:30:0x0088, B:32:0x0092, B:34:0x00a0, B:36:0x00ae, B:38:0x00b8, B:49:0x00d5, B:54:0x00e4, B:57:0x00eb, B:59:0x00fb, B:61:0x0105, B:92:0x016e, B:95:0x017f, B:97:0x0185, B:99:0x0194, B:101:0x019c, B:103:0x01a7, B:105:0x01ae, B:107:0x01b2, B:111:0x01b6, B:113:0x01c3, B:115:0x01cd, B:117:0x01db, B:134:0x021d, B:137:0x0226, B:139:0x022a, B:141:0x0234, B:143:0x023a, B:149:0x0249, B:151:0x0253, B:153:0x0259, B:131:0x020a, B:67:0x0118, B:69:0x011e, B:71:0x0128, B:78:0x013b, B:80:0x0141, B:82:0x0147, B:83:0x014d, B:85:0x0153, B:86:0x0157, B:88:0x0161, B:161:0x0274, B:162:0x0277), top: B:175:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x025d  */
    /* JADX INFO: renamed from: a */
    public final List<C17520a> m116017a(String str, int i3, boolean z2, List<CampaignEx> list, boolean z3, C16458e c16458e) {
        long j3;
        Iterator<Map.Entry<String, C17520a>> it;
        String str2;
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            return c17528i.m115988a(list, z3);
        }
        ArrayList arrayList = new ArrayList();
        String str3 = "";
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList = this.f127236i;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i4 = 0;
                        while (i4 < this.f127236i.size()) {
                            Map<String, C17520a> map = this.f127236i.get(i4);
                            Iterator<Map.Entry<String, C17520a>> it2 = map.entrySet().iterator();
                            while (it2.hasNext()) {
                                try {
                                    C17520a value = it2.next().getValue();
                                    if (value == null || value.m115937l() == null) {
                                        j3 = jCurrentTimeMillis;
                                        it = it2;
                                        str3 = "task or task's campaign is NULL";
                                        it2 = it;
                                        jCurrentTimeMillis = j3;
                                    } else {
                                        CampaignEx campaignExM115937l = value.m115937l();
                                        boolean z4 = false;
                                        for (CampaignEx campaignEx : list) {
                                            if (campaignExM115937l != null && campaignEx != null && !TextUtils.isEmpty(campaignExM115937l.getRequestId()) && !TextUtils.isEmpty(campaignEx.getRequestId()) && campaignExM115937l.getId().equals(campaignEx.getId()) && campaignExM115937l.getRequestId().equals(campaignEx.getRequestId())) {
                                                if (!TextUtils.isEmpty(campaignEx.getNLRid())) {
                                                    campaignExM115937l.setNLRid(campaignEx.getNLRid());
                                                }
                                                z4 = true;
                                            }
                                        }
                                        if (z4) {
                                            if (!z2 || campaignExM115937l.isBidCampaign()) {
                                                if (z2 || !campaignExM115937l.isBidCampaign()) {
                                                    String str4 = campaignExM115937l.getendcard_url();
                                                    String videoUrlEncode = campaignExM115937l.getVideoUrlEncode();
                                                    String strM112255e = campaignExM115937l.getRewardTemplateMode() != null ? campaignExM115937l.getRewardTemplateMode().m112255e() : "";
                                                    campaignExM115937l.getRewardTemplateMode();
                                                    str2 = str3;
                                                    it = it2;
                                                    if (i3 != 94 && i3 != 287) {
                                                        str3 = str2;
                                                    } else if (!TextUtils.isEmpty(strM112255e) && !strM112255e.contains(CampaignEx.KEY_IS_CMPT_ENTRY) && !m115999a(i3, campaignExM115937l, strM112255e)) {
                                                        str3 = "template is null or download is not ready";
                                                    } else if (!m116008b(str4, campaignExM115937l)) {
                                                        str3 = "endcard is downloading or fail";
                                                    } else if (value.m115931f()) {
                                                        value.m115943r();
                                                        str3 = "task is displayed";
                                                    } else {
                                                        if (C16499ap.m113095a(videoUrlEncode)) {
                                                            arrayList.add(value);
                                                        } else if (m116001a(value, m116005b(campaignExM115937l), z3)) {
                                                            arrayList.add(value);
                                                        } else {
                                                            str3 = "video and image list is downloading or fail";
                                                        }
                                                        str3 = str2;
                                                    }
                                                    boolean zIsEmpty = TextUtils.isEmpty(value.m115942q());
                                                    int iM115936k = value.m115936k();
                                                    str2 = str3;
                                                    if (iM115936k == 5) {
                                                        try {
                                                            if (value.m115931f()) {
                                                                value.m115943r();
                                                                this.f127236i.remove(map);
                                                                i4--;
                                                                str3 = "task is displayed";
                                                            } else {
                                                                if (!zIsEmpty) {
                                                                    value.m115906a(0, 0);
                                                                    if (i3 == 95) {
                                                                        arrayList.add(value);
                                                                    } else {
                                                                        str3 = "resource path is not effective";
                                                                        it2 = it;
                                                                    }
                                                                } else {
                                                                    if (!m116003a(str4, campaignExM115937l)) {
                                                                        return null;
                                                                    }
                                                                    arrayList.add(value);
                                                                }
                                                                str3 = str2;
                                                            }
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            str3 = str2;
                                                            e.printStackTrace();
                                                            if (arrayList.size() == 0) {
                                                                c16458e.m112758a("is_ready_fail_reason", str3);
                                                            }
                                                            return arrayList;
                                                        }
                                                    } else {
                                                        int i5 = 1;
                                                        if (C16491ah.m112977a().m112988a("u_n_c_e_d", true)) {
                                                            j3 = jCurrentTimeMillis;
                                                            str3 = str2;
                                                        } else {
                                                            long jM115932g = value.m115932g();
                                                            if (value.m115936k() == 1) {
                                                                j3 = jCurrentTimeMillis;
                                                                if (jCurrentTimeMillis - jM115932g > this.f127238k * 1000) {
                                                                    value.m115916b(MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT);
                                                                    value.m115944s();
                                                                    this.f127236i.remove(map);
                                                                    i4--;
                                                                    str3 = "video download time over dlct";
                                                                    if (i3 != 1 && i3 != 94) {
                                                                    }
                                                                    it2 = it;
                                                                    jCurrentTimeMillis = j3;
                                                                }
                                                                if (iM115936k != 4 || iM115936k == 2) {
                                                                    this.f127236i.remove(map);
                                                                    value.m115944s();
                                                                    i4--;
                                                                    str3 = "video download stop or pause";
                                                                } else {
                                                                    i5 = 1;
                                                                }
                                                                it2 = it;
                                                                jCurrentTimeMillis = j3;
                                                            } else {
                                                                j3 = jCurrentTimeMillis;
                                                            }
                                                            str3 = str2;
                                                            if (iM115936k != 4) {
                                                            }
                                                            this.f127236i.remove(map);
                                                            value.m115944s();
                                                            i4--;
                                                            str3 = "video download stop or pause";
                                                            it2 = it;
                                                            jCurrentTimeMillis = j3;
                                                        }
                                                        if (iM115936k != i5) {
                                                            if (i3 != 94 || i3 == 287) {
                                                                if (!m116001a(value, m116005b(campaignExM115937l), z3) && m116003a(str4, campaignExM115937l)) {
                                                                    arrayList.add(value);
                                                                }
                                                            }
                                                        } else if (value.m115931f()) {
                                                            str3 = "video was displayed";
                                                        } else if (MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY) {
                                                            if (i3 != 94) {
                                                                str3 = !m116001a(value, m116005b(campaignExM115937l), z3) ? "video or endcard or image list is downloading or fail" : "video or endcard or image list is downloading or fail";
                                                            } else if (!m116001a(value, m116005b(campaignExM115937l), z3)) {
                                                            }
                                                        } else if (m116001a(value, m116005b(campaignExM115937l), z3) && m116003a(str4, campaignExM115937l)) {
                                                            arrayList.add(value);
                                                        } else {
                                                            str3 = "video or endcard or image list is downloading or fail";
                                                            if (i3 != 94) {
                                                                if (!m116001a(value, m116005b(campaignExM115937l), z3)) {
                                                                }
                                                            } else if (!m116001a(value, m116005b(campaignExM115937l), z3)) {
                                                            }
                                                        }
                                                        it2 = it;
                                                        jCurrentTimeMillis = j3;
                                                    }
                                                }
                                                it2 = it;
                                            }
                                            str2 = str3;
                                            it = it2;
                                            str3 = str2;
                                            it2 = it;
                                        } else {
                                            str3 = "campaign is not available";
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            }
                            i4++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            }
        }
        try {
            if (arrayList.size() == 0 && c16458e != null) {
                c16458e.m112758a("is_ready_fail_reason", str3);
            }
        } catch (Throwable th2) {
            C16489af.m112967b("UnitCacheCtroller", th2.getMessage());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX INFO: renamed from: a */
    public final void m116018a() {
        int iM115858s;
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            c17528i.m115989a();
            return;
        }
        m116011d();
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList = this.f127236i;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    if (!m116004a(this.f127236i)) {
                        this.f127231d = true;
                    }
                    for (Map<String, C17520a> map : this.f127236i) {
                        if (map != null) {
                            Iterator<Map.Entry<String, C17520a>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                C17520a value = it.next().getValue();
                                if (value != null && !value.m115931f()) {
                                    if (this.f127242o == 95) {
                                        this.f127231d = true;
                                    }
                                    int iM115936k = value.m115936k();
                                    final CampaignEx campaignExM115937l = value.m115937l();
                                    if (campaignExM115937l != null && iM115936k == 0) {
                                        iM115936k = C17521b.getInstance().m115954b(campaignExM115937l.getId(), campaignExM115937l.getVideoUrlEncode());
                                    }
                                    int i3 = iM115936k;
                                    value.m115910a(new InterfaceC17530a() { // from class: com.mbridge.msdk.videocommon.download.j.2
                                        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC17530a
                                        /* JADX INFO: renamed from: a */
                                        public final void mo114273a(String str) {
                                            InterfaceC17530a interfaceC17530a;
                                            if (C17529j.this.f127232e != null) {
                                                C17529j.this.f127232e.mo114273a(str);
                                            }
                                            if (C17529j.this.f127234g == null || C17529j.this.f127234g.size() <= 0 || campaignExM115937l == null || (interfaceC17530a = (InterfaceC17530a) C17529j.this.f127234g.get(campaignExM115937l.getRequestId())) == null) {
                                                return;
                                            }
                                            interfaceC17530a.mo114273a(str);
                                        }

                                        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC17530a
                                        /* JADX INFO: renamed from: a */
                                        public final void mo114274a(String str, String str2) {
                                            InterfaceC17530a interfaceC17530a;
                                            if (C17529j.this.f127232e != null) {
                                                C17529j.this.f127232e.mo114274a(str, str2);
                                            }
                                            CampaignEx campaignEx = campaignExM115937l;
                                            if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && campaignExM115937l.getRsIgnoreCheckRule().size() > 0 && campaignExM115937l.getRsIgnoreCheckRule().contains(0)) {
                                                C16489af.m112969c("UnitCacheCtroller", "Is not check video download status");
                                            } else {
                                                if (C17529j.this.f127234g == null || C17529j.this.f127234g.size() <= 0 || campaignExM115937l == null || (interfaceC17530a = (InterfaceC17530a) C17529j.this.f127234g.get(campaignExM115937l.getRequestId())) == null) {
                                                    return;
                                                }
                                                interfaceC17530a.mo114274a(str, str2);
                                            }
                                        }
                                    });
                                    int iM116005b = m116005b(campaignExM115937l);
                                    if (this.f127242o == 1) {
                                        if (this.f127228a == null) {
                                            this.f127228a = C16184k.m111519d(this.f127239l);
                                        }
                                        iM116005b = m116010d(campaignExM115937l);
                                    }
                                    int i4 = iM116005b;
                                    value.m115919c(i4);
                                    int i5 = this.f127242o;
                                    if (i5 == 94 || i5 == 287 || i5 == 95) {
                                        if (this.f127240m == null) {
                                            this.f127240m = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), this.f127239l, this.f127242o == 287);
                                        }
                                        C17519c c17519c = this.f127240m;
                                        iM115858s = c17519c != null ? c17519c.m115858s() : 0;
                                    } else {
                                        if (i5 != 298) {
                                            iM115858s = 0;
                                        } else {
                                            if (this.f127229b == null) {
                                                this.f127229b = C16181h.m111482a().m111492c(C16315c.m112030m().m111997k(), this.f127239l);
                                            }
                                            C16184k c16184k = this.f127229b;
                                            if (c16184k != null) {
                                                iM115858s = c16184k.m111437g();
                                            } else {
                                                iM115858s = 0;
                                            }
                                        }
                                        if (this.f127242o == 1) {
                                            if (this.f127228a == null) {
                                                this.f127228a = C16181h.m111482a().m111492c(C16315c.m112030m().m111997k(), this.f127239l);
                                            }
                                            C16184k c16184k2 = this.f127228a;
                                            if (c16184k2 != null) {
                                                iM115858s = c16184k2.m111437g();
                                            }
                                        }
                                    }
                                    value.m115914b(iM115858s);
                                    int videoCtnType = campaignExM115937l != null ? campaignExM115937l.getVideoCtnType() : 1;
                                    value.m115928e(videoCtnType);
                                    C16489af.m112967b("UnitCacheCtroller", "ready_rate : " + i4 + " cd_rate : " + iM115858s + " videoCtnType : " + videoCtnType);
                                    if (m116000a(value, m116005b(campaignExM115937l))) {
                                        String videoUrlEncode = campaignExM115937l != null ? campaignExM115937l.getVideoUrlEncode() : "";
                                        InterfaceC17530a interfaceC17530a = this.f127232e;
                                        if (interfaceC17530a != null) {
                                            int i6 = this.f127242o;
                                            if (i6 == 297 || i6 == 298) {
                                                try {
                                                    interfaceC17530a.mo114273a(videoUrlEncode);
                                                } catch (Exception e3) {
                                                    if (MBridgeConstans.DEBUG) {
                                                        C16489af.m112967b("UnitCacheCtroller", e3.getMessage());
                                                    }
                                                }
                                            }
                                        }
                                        ConcurrentHashMap<String, InterfaceC17530a> concurrentHashMap = this.f127234g;
                                        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                                            InterfaceC17530a interfaceC17530a2 = this.f127234g.get(campaignExM115937l != null ? campaignExM115937l.getRequestId() : "");
                                            if (interfaceC17530a2 != null && campaignExM115937l != null) {
                                                try {
                                                    interfaceC17530a2.mo114273a(videoUrlEncode);
                                                } catch (Exception e4) {
                                                    if (MBridgeConstans.DEBUG) {
                                                        C16489af.m112967b("UnitCacheCtroller", e4.getMessage());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i3 != 1 && (i3 != 5 || !m116000a(value, i4))) {
                                        if (i3 == 4) {
                                            continue;
                                        } else {
                                            if (C16485ab.m112914m(this.f127237j) != 9 && this.f127241n == 2) {
                                                return;
                                            }
                                            if (i3 == 2 || this.f127231d) {
                                                value.m115909a(this.f127235h);
                                                if (m116000a(value, i4)) {
                                                    int i7 = this.f127242o;
                                                    if (i7 == 94 || i7 == 287) {
                                                        value.m115940o();
                                                    }
                                                } else {
                                                    int i8 = this.f127242o;
                                                    if (i8 == 1 || i8 == 95 || i8 == 298) {
                                                        this.f127231d = false;
                                                    }
                                                    value.m115940o();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116019a(CampaignEx campaignEx) {
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            c17528i.m115990a(campaignEx);
            return;
        }
        List<CampaignEx> list = this.f127230c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        m116007b(this.f127230c);
    }

    /* JADX INFO: renamed from: a */
    public final void m116020a(InterfaceC17530a interfaceC17530a) {
        C17528i c17528i;
        if (!this.f127244q || (c17528i = this.f127243p) == null) {
            this.f127232e = interfaceC17530a;
        } else {
            c17528i.m115991a(interfaceC17530a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116021a(String str, InterfaceC17530a interfaceC17530a) {
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            c17528i.m115992a(str, interfaceC17530a);
            return;
        }
        if (this.f127234g == null) {
            this.f127234g = new ConcurrentHashMap<>();
        }
        if (interfaceC17530a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f127234g.put(str, interfaceC17530a);
    }

    /* JADX INFO: renamed from: a */
    public final void m116022a(List<CampaignEx> list) {
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            c17528i.m115993a(list);
            return;
        }
        List<CampaignEx> list2 = this.f127230c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        m116007b(this.f127230c);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116023a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            CampaignEx campaignEx = list.get(i3);
            if (campaignEx == null || !m116001a(new C17520a(C16315c.m112030m().m111984c(), campaignEx, str, this.f127241n), m116005b(campaignEx), false) || !m116003a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final C17520a m116024b(int i3, boolean z2) {
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            return c17528i.m115996c();
        }
        try {
            return m116015a(i3, z2);
        } catch (Throwable th) {
            C16489af.m112968b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m116025b() {
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList;
        if ((!this.f127244q || this.f127243p == null) && (copyOnWriteArrayList = this.f127236i) != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        for (Map<String, C17520a> map : this.f127236i) {
                            if (map != null) {
                                Iterator<Map.Entry<String, C17520a>> it = map.entrySet().iterator();
                                while (it.hasNext()) {
                                    C17520a value = it.next().getValue();
                                    if (value != null && value.m115936k() == 1) {
                                        value.m115916b("playing and stop download");
                                        value.m115944s();
                                        this.f127236i.remove(map);
                                        return;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("UnitCacheCtroller", th2.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m116026b(String str) {
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayList;
        C17528i c17528i;
        if (this.f127244q && (c17528i = this.f127243p) != null) {
            c17528i.m115995b(str);
            return;
        }
        try {
            synchronized (this.f127236i) {
                try {
                    if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.f127236i) != null && copyOnWriteArrayList.size() > 0) {
                        for (Map<String, C17520a> map : this.f127236i) {
                            if (map != null) {
                                for (Map.Entry<String, C17520a> entry : map.entrySet()) {
                                    if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                        this.f127236i.remove(map);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("UnitCacheCtroller", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList<Map<String, C17520a>> m116027c() {
        C17528i c17528i;
        return (!this.f127244q || (c17528i = this.f127243p) == null) ? this.f127236i : c17528i.m115997d();
    }
}
