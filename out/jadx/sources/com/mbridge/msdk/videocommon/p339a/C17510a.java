package com.mbridge.msdk.videocommon.p339a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16379c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16327e;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.videocommon.C17509a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.a.a */
/* JADX INFO: loaded from: classes14.dex */
public class C17510a {

    /* JADX INFO: renamed from: a */
    private static final String f127058a = "com.mbridge.msdk.videocommon.a.a";

    /* JADX INFO: renamed from: b */
    private static C17510a f127059b;

    /* JADX INFO: renamed from: c */
    private C16327e f127060c;

    private C17510a() {
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            if (contextM111984c != null) {
                this.f127060c = C16327e.m112141a(C16329g.m112189a(contextM111984c));
            } else {
                C16489af.m112967b(f127058a, "RewardCampaignCache get Context is null");
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17510a m115721a() {
        if (f127059b == null) {
            synchronized (C17510a.class) {
                try {
                    if (f127059b == null) {
                        f127059b = new C17510a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f127059b;
    }

    /* JADX INFO: renamed from: a */
    public final List<C16379c> m115722a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f127060c.m112176d(str);
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<CampaignEx> m115723a(String str, int i3, boolean z2) {
        return m115726a(str, i3, z2, "");
    }

    /* JADX INFO: renamed from: a */
    public final List<CampaignEx> m115724a(List<CampaignEx> list) {
        ArrayList arrayList = null;
        if (list == null) {
            return null;
        }
        try {
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            long jM115774f = c17517aM115791b != null ? c17517aM115791b.m115774f() : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (list.size() <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : list) {
                    if (campaignEx != null) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = jCurrentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && jM115774f >= timestamp)) {
                            arrayList2.add(campaignEx);
                        }
                    }
                }
                return arrayList2;
            } catch (Exception e3) {
                e = e3;
                arrayList = arrayList2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        e.printStackTrace();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m115725a(String str, int i3) {
        List<CampaignEx> listM112146a;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (listM112146a = this.f127060c.m112146a(str, 0, 0, i3)) == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : listM112146a) {
                    if (campaignEx != null) {
                        copyOnWriteArrayList2.add(campaignEx);
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e3) {
                e = e3;
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        e.printStackTrace();
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m115726a(String str, int i3, boolean z2, String str2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            long jM115774f = c17517aM115791b != null ? c17517aM115791b.m115774f() : 0L;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            List<CampaignEx> listM112147a = z2 ? this.f127060c.m112147a(str, 0, 0, i3, str2) : this.f127060c.m112148a(str, 0, 0, i3, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (listM112147a == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : listM112147a) {
                    if (campaignEx != null && (campaignEx.getReadyState() == 0 || campaignEx.getLoadTimeoutState() == 1)) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = jCurrentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && jM115774f >= timestamp)) {
                            copyOnWriteArrayList2.add(campaignEx);
                        }
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e3) {
                e = e3;
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        e.printStackTrace();
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m115727a(long j3, String str) {
        try {
            this.f127060c.m112150a(j3, str);
        } catch (Exception e3) {
            e3.printStackTrace();
            C16489af.m112967b(f127058a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115728a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getId())) {
                    return;
                }
                this.f127060c.m112171b(campaignEx.getId(), campaignEx.getRequestId());
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115729a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (campaignEx.isBidCampaign()) {
                    C16395b.m112484c(str, campaignEx.getRequestId());
                }
                this.f127060c.m112158a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115730a(String str, String str2) {
        if (this.f127060c == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f127060c.m112181f(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m115731a(String str, String str2, List<CampaignEx> list) {
        try {
            if (TextUtils.isEmpty(str2) || list == null || list.size() <= 0) {
                return;
            }
            this.f127060c.m112165a(list, str, str2, 0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115732a(String str, List<CampaignEx> list) {
        C16327e c16327e;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (c16327e = this.f127060c) == null) {
            return;
        }
        c16327e.m112172b(str, list);
    }

    /* JADX INFO: renamed from: a */
    public final void m115733a(String str, List<CampaignEx> list, String str2) {
        C16327e c16327e;
        try {
            if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (c16327e = this.f127060c) == null) {
                return;
            }
            c16327e.m112160a(str, list, str2);
        } catch (Exception e3) {
            C16489af.m112967b(f127058a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115734a(String str, List<CampaignEx> list, String str2, int i3) {
        C16327e c16327e;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || TextUtils.isEmpty(str2) || (c16327e = this.f127060c) == null) {
            return;
        }
        c16327e.m112161a(str, list, str2, i3);
    }

    /* JADX INFO: renamed from: b */
    public final int m115735b(String str, int i3, boolean z2, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            List<CampaignEx> listM112147a = z2 ? this.f127060c.m112147a(str, 0, 0, i3, str2) : this.f127060c.m112148a(str, 0, 0, i3, false);
            if (listM112147a == null) {
                return 0;
            }
            for (CampaignEx campaignEx : listM112147a) {
                if (campaignEx != null && campaignEx.getReadyState() == 0) {
                    arrayList.add(campaignEx);
                }
            }
            return arrayList.size();
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<CampaignEx> m115736b(String str, int i3, boolean z2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f127060c.m112148a(str, 0, 0, i3, z2);
        } catch (Exception e3) {
            C16489af.m112967b(f127058a, e3.getLocalizedMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115737b(String str) {
        ConcurrentHashMap<String, C16379c> concurrentHashMapM112180f;
        try {
            if (TextUtils.isEmpty(str) || (concurrentHashMapM112180f = this.f127060c.m112180f(str)) == null || concurrentHashMapM112180f.size() <= 0) {
                return;
            }
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            long jM111307ad = c16180gM111490b != null ? c16180gM111490b.m111307ad() : 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (C16379c c16379c : concurrentHashMapM112180f.values()) {
                if (c16379c != null) {
                    long jM112273e = c16379c.m112273e();
                    if (jM112273e <= 0) {
                        jM112273e = jM111307ad;
                    }
                    if (c16379c.m112274f() + (jM112273e * 1000) < jCurrentTimeMillis && !TextUtils.isEmpty(c16379c.m112259a())) {
                        C16489af.m112967b("HBOPTIMIZE", "不在有效期范围内 删除" + c16379c.m112259a());
                        m115742c(str, c16379c.m112259a());
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115738b(String str, int i3) {
        int size;
        try {
            List<C16379c> listM112176d = this.f127060c.m112176d(str);
            if (listM112176d == null || listM112176d.size() <= 0 || (size = listM112176d.size() - i3) <= 0) {
                return;
            }
            for (int i4 = 0; i4 < size; i4++) {
                m115742c(str, listM112176d.get(i4).m112259a());
                C16395b.m112484c(str, listM112176d.get(i4).m112259a());
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115739b(String str, String str2) {
        C16327e c16327e = this.f127060c;
        if (c16327e != null) {
            c16327e.m112179e(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<CampaignEx> m115740c(String str, int i3, boolean z2, String str2) {
        long jM111307ad;
        ArrayList arrayList = null;
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null) {
                jM111307ad = c16180gM111490b.m111307ad();
            } else {
                C16181h.m111482a();
                jM111307ad = C16182i.m111503a().m111307ad();
            }
            long j3 = jM111307ad * 1000;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            List<CampaignEx> listM112147a = z2 ? this.f127060c.m112147a(str, 0, 0, i3, str2) : this.f127060c.m112148a(str, 0, 0, i3, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (listM112147a == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : listM112147a) {
                    if (campaignEx != null && campaignEx.getReadyState() == 0) {
                        long plctb = campaignEx.getPlctb() * 1000;
                        long timestamp = jCurrentTimeMillis - campaignEx.getTimestamp();
                        if ((plctb <= 0 && j3 >= timestamp) || (plctb > 0 && plctb >= timestamp)) {
                            arrayList2.add(campaignEx);
                        }
                    }
                }
                return arrayList2;
            } catch (Exception e3) {
                e = e3;
                arrayList = arrayList2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        e.printStackTrace();
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m115741c(String str, int i3) {
        try {
            try {
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                if (c16180gM111490b == null) {
                    C16181h.m111482a();
                    c16180gM111490b = C16182i.m111503a();
                }
                int iM111365m = c16180gM111490b.m111365m();
                if (iM111365m == 0) {
                    return;
                }
                List<CampaignEx> listM112169b = this.f127060c.m112169b(str, i3, iM111365m == 2);
                if (listM112169b != null && listM112169b.size() > 0) {
                    for (CampaignEx campaignEx : listM112169b) {
                        String requestIdNotice = campaignEx.getRequestIdNotice();
                        String id = campaignEx.getId();
                        C17509a.m115711b(campaignEx.getCampaignUnitId() + "_" + id + "_" + requestIdNotice + "_" + campaignEx.getCMPTEntryUrl());
                    }
                }
                this.f127060c.m112154a(str, i3, iM111365m == 2);
            } catch (Exception e3) {
                C16489af.m112967b(f127058a, e3.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m115742c(String str, String str2) {
        try {
            this.f127060c.m112174c(str2, str);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
