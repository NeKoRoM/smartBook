package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.videocommon.listener.InterfaceC17530a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.b */
/* JADX INFO: loaded from: classes6.dex */
public class C17521b {

    /* JADX INFO: renamed from: a */
    private static volatile C17521b f127193a;

    /* JADX INFO: renamed from: b */
    private boolean f127194b = false;

    /* JADX INFO: renamed from: c */
    private ConcurrentHashMap<String, C17529j> f127195c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, C17520a>>> f127196d;

    /* JADX INFO: renamed from: e */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f127197e;

    /* JADX INFO: renamed from: f */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<C17520a>> f127198f;

    private C17521b() {
    }

    public static C17521b getInstance() {
        if (f127193a == null) {
            synchronized (C17521b.class) {
                try {
                    if (f127193a == null) {
                        f127193a = new C17521b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f127193a;
    }

    /* JADX INFO: renamed from: a */
    public final C17520a m115946a(String str, String str2) {
        C17529j c17529jM115958c = m115958c(str);
        if (c17529jM115958c != null) {
            return c17529jM115958c.m116016a(str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m115947a(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap = this.f127197e;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f127197e.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m115948a() {
        ConcurrentHashMap<String, C17529j> concurrentHashMap = this.f127195c;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, C17529j> entry : concurrentHashMap.entrySet()) {
                C17529j value = entry.getValue();
                String key = entry.getKey();
                try {
                    C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), key);
                    if (c17519cM115785a != null) {
                        if (c17519cM115785a.m115866w() == 2) {
                            value.m116025b();
                        } else {
                            value.m116018a();
                        }
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("DownLoadManager", e3.getMessage());
                    try {
                        if (!TextUtils.isEmpty(key)) {
                            C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), key);
                            if (c16184kM111494d == null) {
                                c16184kM111494d = C16184k.m111520e(key);
                            }
                            if (c16184kM111494d.m111445k() == 2) {
                                value.m116025b();
                            } else {
                                value.m116018a();
                            }
                        }
                    } catch (Exception e4) {
                        C16489af.m112967b("DownLoadManager", e4.getMessage());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115949a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap = this.f127197e;
        if (concurrentHashMap == null) {
            this.f127197e = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap.clear();
        }
        this.f127197e.put(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m115950a(boolean z2) {
        this.f127194b = z2;
        ConcurrentHashMap<String, C17529j> concurrentHashMap = this.f127195c;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, C17529j>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C17529j value = it.next().getValue();
                if (value != null) {
                    value.m116025b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m115951a(int i3, String str, boolean z2) {
        try {
            C17529j c17529jM115958c = m115958c(str);
            return (c17529jM115958c == null || c17529jM115958c.m116015a(i3, z2) == null) ? false : true;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m115952a(int i3, String str, boolean z2, int i4, boolean z3, int i5, List<CampaignEx> list) {
        return m115953a(i3, str, z2, i4, z3, i5, list, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0190  */
    /* JADX INFO: renamed from: a */
    public final boolean m115953a(int i3, String str, boolean z2, int i4, boolean z3, int i5, List<CampaignEx> list, boolean z4, C16458e c16458e) {
        C17529j c17529jM115958c;
        boolean z5;
        CampaignEx campaignEx;
        boolean z6 = false;
        if (list != null) {
            try {
                if (list.size() != 0 && (c17529jM115958c = m115958c(str)) != null) {
                    List<C17520a> listM116017a = c17529jM115958c.m116017a(str, i3, z2, list, z4, c16458e);
                    if (listM116017a != null && listM116017a.size() != 0) {
                        if (z3) {
                            if (list.size() <= 0 || (campaignEx = list.get(0)) == null || campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(0)) {
                                z5 = false;
                            } else {
                                C16489af.m112969c("DownLoadManager", "Is not check video download status with TPL");
                                z5 = true;
                            }
                            try {
                                if (i5 == 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (C17520a c17520a : listM116017a) {
                                        for (CampaignEx campaignEx2 : list) {
                                            if (c17520a != null && c17520a.m115937l() != null && campaignEx2 != null && campaignEx2.getId().equals(c17520a.m115937l().getId()) && campaignEx2.getRequestId().equals(c17520a.m115937l().getRequestId())) {
                                                arrayList.add(c17520a);
                                            }
                                        }
                                    }
                                    if (arrayList.size() > 0) {
                                        z6 = true;
                                    } else {
                                        z6 = z5;
                                    }
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (C17520a c17520a2 : listM116017a) {
                                        for (CampaignEx campaignEx3 : list) {
                                            if (c17520a2 != null && c17520a2.m115937l() != null && campaignEx3 != null && campaignEx3.getId().equals(c17520a2.m115937l().getId()) && campaignEx3.getRequestId().equals(c17520a2.m115937l().getRequestId())) {
                                                arrayList2.add(c17520a2);
                                            }
                                        }
                                    }
                                    if (arrayList2.size() >= i4) {
                                        z6 = true;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                z6 = z5;
                                if (MBridgeConstans.DEBUG) {
                                    e.printStackTrace();
                                }
                            }
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            for (C17520a c17520a3 : listM116017a) {
                                for (CampaignEx campaignEx4 : list) {
                                    if (c17520a3 != null && c17520a3.m115937l() != null && campaignEx4 != null && campaignEx4.getId().equals(c17520a3.m115937l().getId()) && campaignEx4.getRequestId().equals(c17520a3.m115937l().getRequestId())) {
                                        arrayList3.add(c17520a3);
                                    }
                                }
                            }
                            if (arrayList3.size() > 0) {
                                z6 = true;
                            }
                        }
                    }
                    if (z6) {
                        ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, C17520a>>> concurrentHashMap = this.f127196d;
                        if (concurrentHashMap == null) {
                            this.f127196d = new ConcurrentHashMap<>();
                        } else if (concurrentHashMap.containsKey(str)) {
                            this.f127196d.remove(str);
                        }
                        ConcurrentHashMap<String, CopyOnWriteArrayList<C17520a>> concurrentHashMap2 = this.f127198f;
                        if (concurrentHashMap2 == null) {
                            this.f127198f = new ConcurrentHashMap<>();
                        } else if (concurrentHashMap2.containsKey(str)) {
                            this.f127198f.remove(str);
                        }
                        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap3 = this.f127197e;
                        if (concurrentHashMap3 == null) {
                            this.f127197e = new ConcurrentHashMap<>();
                        } else if (concurrentHashMap3.containsKey(str)) {
                            this.f127197e.remove(str);
                        }
                        if (listM116017a != null && listM116017a.size() > 0) {
                            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                            CopyOnWriteArrayList<C17520a> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
                            for (C17520a c17520a4 : listM116017a) {
                                ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
                                CampaignEx campaignExM115937l = c17520a4.m115937l();
                                concurrentHashMap4.put(campaignExM115937l.getId() + campaignExM115937l.getVideoUrlEncode() + campaignExM115937l.getBidToken(), c17520a4);
                                copyOnWriteArrayList.add(concurrentHashMap4);
                                copyOnWriteArrayList2.add(campaignExM115937l);
                                copyOnWriteArrayList3.add(c17520a4);
                            }
                            this.f127196d.put(str, (CopyOnWriteArrayList<Map<String, C17520a>>) copyOnWriteArrayList);
                            this.f127197e.put(str, copyOnWriteArrayList2);
                            this.f127198f.put(str, copyOnWriteArrayList3);
                        }
                    }
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
        return z6;
    }

    /* JADX INFO: renamed from: b */
    public final int m115954b(String str, String str2) {
        CopyOnWriteArrayList<Map<String, C17520a>> copyOnWriteArrayListM116027c;
        C17520a value;
        CampaignEx campaignExM115937l;
        ConcurrentHashMap<String, C17529j> concurrentHashMap = this.f127195c;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, C17529j>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C17529j value2 = it.next().getValue();
                if (value2 != null && (copyOnWriteArrayListM116027c = value2.m116027c()) != null) {
                    int size = copyOnWriteArrayListM116027c.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Map<String, C17520a> map = copyOnWriteArrayListM116027c.get(i3);
                        if (map != null) {
                            Iterator<Map.Entry<String, C17520a>> it2 = map.entrySet().iterator();
                            if (it2.hasNext() && (value = it2.next().getValue()) != null && (campaignExM115937l = value.m115937l()) != null) {
                                String videoUrlEncode = campaignExM115937l.getVideoUrlEncode();
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                                    return value.m115936k();
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<C17520a> m115955b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<C17520a>> concurrentHashMap = this.f127198f;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f127198f.get(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m115956b(String str, CopyOnWriteArrayList<C17520a> copyOnWriteArrayList) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<C17520a>> concurrentHashMap = this.f127198f;
        if (concurrentHashMap == null) {
            this.f127198f = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap.clear();
        }
        this.f127198f.put(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: b */
    public final void m115957b(boolean z2) {
        if (!z2) {
            this.f127194b = false;
        } else if (this.f127194b) {
            return;
        }
        ConcurrentHashMap<String, C17529j> concurrentHashMap = this.f127195c;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, C17529j>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().m116018a();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C17529j m115958c(String str) {
        ConcurrentHashMap<String, C17529j> concurrentHashMap = this.f127195c;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f127195c.get(str);
    }

    public C17529j createUnitCache(Context context, String str, CampaignEx campaignEx, int i3, InterfaceC17530a interfaceC17530a) {
        C17529j c17529j;
        if (TextUtils.isEmpty(str) || campaignEx == null) {
            return null;
        }
        if (this.f127195c.containsKey(str)) {
            c17529j = this.f127195c.get(str);
            if (c17529j == null) {
                c17529j = new C17529j(context, campaignEx, str, i3);
                this.f127195c.put(str, c17529j);
            }
            if (i3 == 94 || i3 == 287) {
                c17529j.m116021a(campaignEx.getRequestId(), interfaceC17530a);
            } else {
                c17529j.m116020a(interfaceC17530a);
            }
            c17529j.m116019a(campaignEx);
        } else {
            c17529j = new C17529j(context, campaignEx, str, i3);
            if (interfaceC17530a != null) {
                c17529j.m116020a(interfaceC17530a);
            }
            this.f127195c.put(str, c17529j);
        }
        return c17529j;
    }

    public C17529j createUnitCache(Context context, String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, int i3, InterfaceC17530a interfaceC17530a) {
        C17529j c17529j;
        if (TextUtils.isEmpty(str) || copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return null;
        }
        if (this.f127195c.containsKey(str)) {
            c17529j = this.f127195c.get(str);
            if (c17529j == null) {
                c17529j = new C17529j(context, copyOnWriteArrayList, str, i3);
                this.f127195c.put(str, c17529j);
            }
            if (i3 == 94 || i3 == 287) {
                c17529j.m116021a(copyOnWriteArrayList.get(0).getRequestId(), interfaceC17530a);
            } else {
                c17529j.m116020a(interfaceC17530a);
            }
            c17529j.m116022a(copyOnWriteArrayList);
        } else {
            c17529j = new C17529j(context, copyOnWriteArrayList, str, i3);
            if (interfaceC17530a != null) {
                c17529j.m116020a(interfaceC17530a);
            }
            this.f127195c.put(str, c17529j);
        }
        return c17529j;
    }

    public void load(String str) {
        C17529j c17529jM115958c = m115958c(str);
        if (c17529jM115958c != null) {
            c17529jM115958c.m116018a();
        }
    }
}
