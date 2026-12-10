package com.mbridge.msdk.foundation.same.p254a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16379c;
import com.mbridge.msdk.foundation.entity.C16380d;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16327e;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.same.p257d.C16411a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16499ap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.a.b */
/* JADX INFO: loaded from: classes14.dex */
public class C16395b {

    /* JADX INFO: renamed from: d */
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, C16379c>> f123109d = null;

    /* JADX INFO: renamed from: e */
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f123110e = null;

    /* JADX INFO: renamed from: f */
    public static ConcurrentHashMap<String, CopyOnWriteArrayList<String>> f123111f = null;

    /* JADX INFO: renamed from: n */
    private static final String f123119n = "b";

    /* JADX INFO: renamed from: a */
    public static Map<String, List<C16411a>> f123106a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static Map<String, List<C16411a>> f123107b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static Map<String, List<C16411a>> f123108c = new HashMap();

    /* JADX INFO: renamed from: g */
    public static Map<String, List<C16411a>> f123112g = new HashMap();

    /* JADX INFO: renamed from: h */
    public static Map<String, List<C16411a>> f123113h = new HashMap();

    /* JADX INFO: renamed from: i */
    public static Map<String, List<C16411a>> f123114i = new HashMap();

    /* JADX INFO: renamed from: j */
    public static Map<String, List<C16411a>> f123115j = new HashMap();

    /* JADX INFO: renamed from: k */
    public static Map<String, Long> f123116k = new HashMap();

    /* JADX INFO: renamed from: l */
    public static Map<String, List<C16411a>> f123117l = new HashMap();

    /* JADX INFO: renamed from: m */
    public static Map<String, List<C16411a>> f123118m = new HashMap();

    /* JADX INFO: renamed from: a */
    public static String m112475a(String str, String str2) {
        Map<String, List<C16411a>> mapM112485d;
        List<C16411a> list;
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(str2)) {
            mapM112485d = m112485d(str2);
        } else if (f123114i.containsKey(str)) {
            mapM112485d = f123114i;
        } else if (f123115j.containsKey(str)) {
            mapM112485d = f123115j;
        } else if (f123112g.containsKey(str)) {
            mapM112485d = f123112g;
        } else if (f123118m.containsKey(str)) {
            mapM112485d = f123118m;
        } else if (f123113h.containsKey(str)) {
            mapM112485d = f123113h;
        } else if (f123107b.containsKey(str)) {
            mapM112485d = f123107b;
        } else if (f123117l.containsKey(str)) {
            mapM112485d = f123117l;
        } else {
            mapM112485d = f123108c.containsKey(str) ? f123108c : null;
        }
        if (mapM112485d != null) {
            try {
                if (C16499ap.m113096b(str) && mapM112485d.containsKey(str) && (list = mapM112485d.get(str)) != null && list.size() > 0) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("2", list.get(i3).m112542a());
                        jSONObject.put("1", list.get(i3).m112544c());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: a */
    public static ConcurrentHashMap<String, C16379c> m112476a(String str) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, C16379c>> concurrentHashMap = f123109d;
        if (concurrentHashMap == null) {
            C16327e c16327eM112141a = C16327e.m112141a(C16329g.m112189a(C16315c.m112030m().m111984c()));
            if (c16327eM112141a != null) {
                c16327eM112141a.m112177d(str, "");
                f123109d = new ConcurrentHashMap<>();
            }
        } else if (concurrentHashMap.containsKey(str)) {
            return f123109d.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m112477a(String str, CampaignEx campaignEx, String str2) {
        Map<String, List<C16411a>> mapM112485d = m112485d(str2);
        if (campaignEx == null || mapM112485d == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(campaignEx.getId())) {
                return;
            }
            C16411a c16411a = new C16411a(campaignEx.getId(), campaignEx.getRequestIdNotice());
            if (!mapM112485d.containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(c16411a);
                mapM112485d.put(str, arrayList);
                return;
            }
            List<C16411a> list = mapM112485d.get(str);
            if (list != null && list.size() == 20) {
                list.remove(0);
            }
            if (list != null) {
                list.add(c16411a);
            }
        } catch (Throwable th) {
            C16489af.m112968b(f123119n, th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112478a(String str, String str2, int i3) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        if (f123111f == null) {
            f123111f = new ConcurrentHashMap<>();
        }
        try {
            if (f123111f.containsKey(str)) {
                copyOnWriteArrayList = f123111f.get(str);
                copyOnWriteArrayList.add(str2);
            } else {
                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList2.add(str2);
                f123111f.put(str, copyOnWriteArrayList2);
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
            int size = copyOnWriteArrayList.size() - i3;
            if (size >= 0) {
                for (int i4 = 0; i4 < size; i4++) {
                    copyOnWriteArrayList.remove(i4);
                }
            }
        } catch (Exception e3) {
            C16489af.m112964a(f123119n, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112479a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            if (f123110e == null) {
                f123110e = new ConcurrentHashMap<>();
            }
            if (!f123110e.containsKey(str)) {
                ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                concurrentHashMap.put(str2, str3);
                f123110e.put(str, concurrentHashMap);
            } else if (f123110e.get(str) == null) {
                ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap2.put(str2, str3);
                f123110e.put(str, concurrentHashMap2);
            }
        } catch (Exception e3) {
            C16489af.m112964a(f123119n, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112480a(String str, String str2, String str3, long j3, long j4, long j5) {
        if (f123109d == null) {
            f123109d = new ConcurrentHashMap<>();
        }
        try {
            if (!f123109d.containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str3);
                ConcurrentHashMap<String, C16379c> concurrentHashMap = new ConcurrentHashMap<>();
                C16379c c16379c = new C16379c();
                c16379c.m112263a(arrayList);
                c16379c.m112261a(j3);
                c16379c.m112266b(j4);
                c16379c.m112270c(j5);
                concurrentHashMap.put(str2, c16379c);
                f123109d.put(str, concurrentHashMap);
                return;
            }
            ConcurrentHashMap<String, C16379c> concurrentHashMap2 = f123109d.get(str);
            if (concurrentHashMap2 != null) {
                C16379c c16379c2 = concurrentHashMap2.get(str2);
                if (c16379c2 != null) {
                    if (c16379c2.m112268c() != null) {
                        c16379c2.m112261a(j3);
                        c16379c2.m112266b(j4);
                        c16379c2.m112270c(j5);
                        c16379c2.m112268c().add(str3);
                        return;
                    }
                    return;
                }
                C16379c c16379c3 = new C16379c();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str3);
                c16379c3.m112263a(arrayList2);
                c16379c3.m112261a(j3);
                c16379c3.m112266b(j4);
                c16379c3.m112270c(j5);
                concurrentHashMap2.put(str2, c16379c3);
            }
        } catch (Throwable th) {
            C16489af.m112967b(f123119n, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static C16380d m112481b(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        C16380d c16380d = new C16380d();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return c16380d;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f123110e;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str) && (concurrentHashMap = f123110e.get(str)) != null && concurrentHashMap.containsKey(str2)) {
                c16380d.m112276a(1);
                c16380d.m112282c(concurrentHashMap.get(str2));
            }
        } catch (Exception e3) {
            C16489af.m112964a(f123119n, e3.getMessage());
        }
        return c16380d;
    }

    /* JADX INFO: renamed from: b */
    public static String m112482b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        return (TextUtils.isEmpty(str) || (concurrentHashMap = f123111f) == null || !concurrentHashMap.containsKey(str) || (copyOnWriteArrayList = f123111f.get(str)) == null || copyOnWriteArrayList.size() <= 0) ? "" : copyOnWriteArrayList.get(0);
    }

    /* JADX INFO: renamed from: c */
    public static void m112483c(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = f123111f) == null || !concurrentHashMap.containsKey(str) || (copyOnWriteArrayList = f123111f.get(str)) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        copyOnWriteArrayList.remove(0);
    }

    /* JADX INFO: renamed from: c */
    public static void m112484c(String str, String str2) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, C16379c>> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = f123109d) == null || !concurrentHashMap.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            f123109d.remove(str);
            return;
        }
        ConcurrentHashMap<String, C16379c> concurrentHashMap2 = f123109d.get(str);
        if (concurrentHashMap2 == null || !concurrentHashMap2.containsKey(str2)) {
            return;
        }
        concurrentHashMap2.remove(str2);
    }

    /* JADX INFO: renamed from: d */
    private static Map<String, List<C16411a>> m112485d(String str) {
        str.hashCode();
        switch (str) {
            case "banner":
                return f123107b;
            case "native":
                return f123114i;
            case "reward":
                return f123115j;
            case "splash":
                return f123117l;
            case "h5_native":
                return f123108c;
            case "interstitial":
                return f123113h;
            case "interactive":
                return f123112g;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m112486d(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f123110e;
            if (concurrentHashMap2 == null || !concurrentHashMap2.containsKey(str) || (concurrentHashMap = f123110e.get(str2)) == null || !concurrentHashMap.containsKey(str2)) {
                return;
            }
            concurrentHashMap.remove(str2);
        } catch (Exception e3) {
            C16489af.m112964a(f123119n, e3.getMessage());
        }
    }
}
