package com.yandex.metrica.impl.p356ob;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ti */
/* JADX INFO: loaded from: classes14.dex */
public final class C21027ti {

    /* JADX INFO: renamed from: a */
    private Map<String, ? extends List<String>> f148813a = MapsKt.m151206k();

    /* JADX INFO: renamed from: b */
    @NotNull
    private Map<String, ? extends C20659g1> f148814b = MapsKt.m151206k();

    /* JADX INFO: renamed from: c */
    @Nullable
    private C20659g1 f148815c;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C20659g1 m133061a() {
        return this.f148815c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m133062a(@NotNull C20659g1 c20659g1) {
        HashMap map;
        Map mapK;
        List<String> listM133487b;
        String str;
        try {
            C20659g1 c20659g2 = this.f148815c;
            String str2 = c20659g2 != null ? c20659g2.f147420a : null;
            if (str2 == null || str2.length() == 0 || ((str = c20659g1.f147420a) != null && str.length() != 0)) {
                this.f148815c = c20659g1;
                String str3 = c20659g1.f147420a;
                if (str3 == null) {
                    map = null;
                } else {
                    map = new HashMap();
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            try {
                                List<String> listM133487b2 = C21166ym.m133487b(new JSONArray(jSONObject.optString(next)));
                                if (listM133487b2 != null) {
                                    map.put(next, listM133487b2);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (map != null) {
                    mapK = new LinkedHashMap(MapsKt.m151195f(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        mapK.put(entry.getKey(), new C20659g1(String.valueOf(C21166ym.m133489b((List<?>) entry.getValue())), c20659g1.f147421b, c20659g1.f147422c));
                    }
                } else {
                    mapK = MapsKt.m151206k();
                }
                this.f148814b = mapK;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(mapK.size()));
                for (Map.Entry entry2 : mapK.entrySet()) {
                    Object key = entry2.getKey();
                    String str4 = ((C20659g1) entry2.getValue()).f147420a;
                    if (str4 == null) {
                        listM133487b = null;
                    } else {
                        try {
                            listM133487b = C21166ym.m133487b(new JSONArray(str4));
                        } catch (Throwable unused3) {
                            listM133487b = null;
                        }
                    }
                    if (listM133487b == null) {
                        listM133487b = CollectionsKt.m151042n();
                    }
                    linkedHashMap.put(key, listM133487b);
                }
                this.f148813a = linkedHashMap;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m133063a(@NotNull List<String> list, @NotNull Map<String, C20659g1> map) {
        EnumC20605e1 enumC20605e1;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : list) {
                List<String> list2 = this.f148813a.get(str);
                if (list2 != null && !list2.isEmpty()) {
                    linkedHashMap.put(str, list2);
                }
            }
            String strM133485b = C21166ym.m133485b(linkedHashMap);
            C20659g1 c20659g1 = this.f148815c;
            if (c20659g1 == null || (enumC20605e1 = c20659g1.f147421b) == null) {
                enumC20605e1 = EnumC20605e1.UNKNOWN;
            }
            map.put("yandex_mobile_metrica_custom_sdk_hosts", new C20659g1(strM133485b, enumC20605e1, c20659g1 != null ? c20659g1.f147422c : null));
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, C20659g1> m133064b() {
        return this.f148814b;
    }
}
