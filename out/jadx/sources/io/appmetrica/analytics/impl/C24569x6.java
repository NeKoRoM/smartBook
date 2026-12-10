package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x6 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24569x6 {

    /* JADX INFO: renamed from: a */
    public final C23833Uk f165942a = new C23833Uk();

    /* JADX INFO: renamed from: b */
    public Map f165943b = MapsKt.m151206k();

    /* JADX INFO: renamed from: c */
    public Map f165944c = MapsKt.m151206k();

    /* JADX INFO: renamed from: d */
    public IdentifiersResult f165945d;

    /* JADX INFO: renamed from: a */
    public final synchronized void m145953a(IdentifiersResult identifiersResult) {
        HashMap map;
        Map mapK;
        List listM144924a;
        String str;
        try {
            IdentifiersResult identifiersResult2 = this.f165945d;
            String str2 = identifiersResult2 != null ? identifiersResult2.f166092id : null;
            if (str2 == null || str2.length() == 0 || ((str = identifiersResult.f166092id) != null && str.length() != 0)) {
                this.f165945d = identifiersResult;
                String str3 = identifiersResult.f166092id;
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
                                ArrayList arrayListM144924a = AbstractC23995bb.m144924a(new JSONArray(jSONObject.optString(next)));
                                if (arrayListM144924a != null) {
                                    map.put(next, arrayListM144924a);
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
                        Object key = entry.getKey();
                        List list = (List) entry.getValue();
                        mapK.put(key, new IdentifiersResult(String.valueOf(AbstractC24168hn.m145266a((Collection) list) ? null : new JSONArray((Collection) list)), identifiersResult.status, identifiersResult.errorExplanation));
                    }
                } else {
                    mapK = MapsKt.m151206k();
                }
                this.f165944c = mapK;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(mapK.size()));
                for (Map.Entry entry2 : mapK.entrySet()) {
                    Object key2 = entry2.getKey();
                    String str4 = ((IdentifiersResult) entry2.getValue()).f166092id;
                    if (str4 == null) {
                        listM144924a = null;
                    } else {
                        try {
                            listM144924a = AbstractC23995bb.m144924a(new JSONArray(str4));
                        } catch (Throwable unused3) {
                            listM144924a = null;
                        }
                    }
                    if (listM144924a == null) {
                        listM144924a = CollectionsKt.m151042n();
                    }
                    linkedHashMap.put(key2, listM144924a);
                }
                this.f165943b = linkedHashMap;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145954a(List list, HashMap map) {
        IdentifierStatus identifierStatus;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                List list2 = (List) this.f165943b.get(str);
                if (list2 != null && !list2.isEmpty()) {
                    linkedHashMap.put(str, list2);
                }
            }
            C23833Uk c23833Uk = this.f165942a;
            String strM144923a = AbstractC23995bb.m144923a((Map) linkedHashMap);
            IdentifiersResult identifiersResult = this.f165945d;
            if (identifiersResult == null || (identifierStatus = identifiersResult.status) == null) {
                identifierStatus = IdentifierStatus.UNKNOWN;
            }
            map.put("appmetrica_custom_sdk_hosts", c23833Uk.m144645a(new IdentifiersResult(strM144923a, identifierStatus, identifiersResult != null ? identifiersResult.errorExplanation : null)));
        } catch (Throwable th) {
            throw th;
        }
    }
}
