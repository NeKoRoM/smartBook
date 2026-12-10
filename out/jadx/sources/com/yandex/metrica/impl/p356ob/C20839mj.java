package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mj */
/* JADX INFO: loaded from: classes3.dex */
public class C20839mj {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Integer> f148223a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mj$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a extends HashMap<String, Integer> {
        a() {
            put("BACKGROUND", 0);
            put("FOREGROUND", 2);
            put("VISIBLE", 2);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static C20782kg.k.a.C28388a m132622a(@Nullable JSONObject jSONObject, boolean z2) {
        C20782kg.k.a.C28388a c28388a = new C20782kg.k.a.C28388a();
        Boolean boolM133483b = C21166ym.m133483b(jSONObject, "last_known_enabled");
        Boolean boolValueOf = Boolean.valueOf(c28388a.f148002b);
        if (boolM133483b == null) {
            boolM133483b = boolValueOf;
        }
        c28388a.f148002b = boolM133483b.booleanValue();
        Boolean boolM133483b2 = C21166ym.m133483b(jSONObject, "scanning_enabled");
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        if (boolM133483b2 == null) {
            boolM133483b2 = boolValueOf2;
        }
        boolean zBooleanValue = boolM133483b2.booleanValue();
        c28388a.f148003c = zBooleanValue;
        if (jSONObject != null && zBooleanValue) {
            C20782kg.k.a.C28388a.C28389a c28389a = new C20782kg.k.a.C28388a.C28389a();
            Long lM133496d = C21166ym.m133496d(jSONObject, "duration_seconds");
            Long lValueOf = Long.valueOf(c28389a.f148005b);
            if (lM133496d == null) {
                lM133496d = lValueOf;
            }
            c28389a.f148005b = lM133496d.longValue();
            Long lM133496d2 = C21166ym.m133496d(jSONObject, "interval_seconds");
            Long lValueOf2 = Long.valueOf(c28389a.f148006c);
            if (lM133496d2 == null) {
                lM133496d2 = lValueOf2;
            }
            c28389a.f148006c = lM133496d2.longValue();
            c28388a.f148004d = c28389a;
        }
        return c28388a;
    }

    /* JADX INFO: renamed from: a */
    public void m132623a(@NonNull C21082vj c21082vj, @NonNull JSONObject jSONObject) {
        Float fValueOf;
        C20992sa c20992sa = new C20992sa();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("location_collecting");
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    C21000si c21000siM133262e = c21082vj.m133262e();
                    C20782kg.k kVar = new C20782kg.k();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("config");
                    C20782kg.k.a aVar = new C20782kg.k.a();
                    kVar.f147983b = aVar;
                    if (jSONObjectOptJSONObject2 != null) {
                        aVar.f147985b = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject2, "min_update_interval_seconds"), TimeUnit.SECONDS, kVar.f147983b.f147985b);
                        C20782kg.k.a aVar2 = kVar.f147983b;
                        Integer num = null;
                        if (jSONObjectOptJSONObject2.has("min_update_distance_meters")) {
                            try {
                                fValueOf = Float.valueOf((float) jSONObjectOptJSONObject2.getDouble("min_update_distance_meters"));
                            } catch (Throwable unused) {
                                fValueOf = null;
                            }
                        } else {
                            fValueOf = null;
                        }
                        Float fValueOf2 = Float.valueOf(kVar.f147983b.f147986c);
                        if (fValueOf == null) {
                            fValueOf = fValueOf2;
                        }
                        aVar2.f147986c = fValueOf.floatValue();
                        C20782kg.k.a aVar3 = kVar.f147983b;
                        Integer numM133492c = C21166ym.m133492c(jSONObjectOptJSONObject2, "records_count_to_force_flush");
                        Integer numValueOf = Integer.valueOf(kVar.f147983b.f147987d);
                        if (numM133492c == null) {
                            numM133492c = numValueOf;
                        }
                        aVar3.f147987d = numM133492c.intValue();
                        C20782kg.k.a aVar4 = kVar.f147983b;
                        Integer numM133492c2 = C21166ym.m133492c(jSONObjectOptJSONObject2, "max_records_count_in_batch");
                        Integer numValueOf2 = Integer.valueOf(kVar.f147983b.f147988e);
                        if (numM133492c2 == null) {
                            numM133492c2 = numValueOf2;
                        }
                        aVar4.f147988e = numM133492c2.intValue();
                        C20782kg.k.a aVar5 = kVar.f147983b;
                        Long lM133496d = C21166ym.m133496d(jSONObjectOptJSONObject2, "max_age_seconds_to_force_flush");
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        aVar5.f147989f = C21166ym.m133463a(lM133496d, timeUnit, kVar.f147983b.f147989f);
                        C20782kg.k.a aVar6 = kVar.f147983b;
                        Integer numM133492c3 = C21166ym.m133492c(jSONObjectOptJSONObject2, "max_records_to_store_locally");
                        Integer numValueOf3 = Integer.valueOf(kVar.f147983b.f147990g);
                        if (numM133492c3 == null) {
                            numM133492c3 = numValueOf3;
                        }
                        aVar6.f147990g = numM133492c3.intValue();
                        kVar.f147983b.f147994k = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject2, "lbs_min_update_interval_seconds"), timeUnit, kVar.f147983b.f147994k);
                        C20782kg.k.a aVar7 = kVar.f147983b;
                        Boolean boolM133483b = C21166ym.m133483b(jSONObjectOptJSONObject2, "location_collecting_enabled");
                        Boolean boolValueOf = Boolean.valueOf(kVar.f147983b.f147991h);
                        if (boolM133483b == null) {
                            boolM133483b = boolValueOf;
                        }
                        aVar7.f147991h = boolM133483b.booleanValue() && c21000siM133262e.f148672g;
                        C20782kg.k.a aVar8 = kVar.f147983b;
                        Boolean boolM133483b2 = C21166ym.m133483b(jSONObjectOptJSONObject2, "lbs_collecting_enabled");
                        Boolean boolValueOf2 = Boolean.valueOf(kVar.f147983b.f147992i);
                        if (boolM133483b2 == null) {
                            boolM133483b2 = boolValueOf2;
                        }
                        aVar8.f147992i = boolM133483b2.booleanValue() && c21000siM133262e.f148673h;
                        C20782kg.k.a aVar9 = kVar.f147983b;
                        Boolean boolM133483b3 = C21166ym.m133483b(jSONObjectOptJSONObject2, "passive_collecting_enabled");
                        Boolean boolValueOf3 = Boolean.valueOf(kVar.f147983b.f147993j);
                        if (boolM133483b3 == null) {
                            boolM133483b3 = boolValueOf3;
                        }
                        aVar9.f147993j = boolM133483b3.booleanValue() && c21000siM133262e.f148672g;
                        C20782kg.k.a aVar10 = kVar.f147983b;
                        Boolean boolM133483b4 = C21166ym.m133483b(jSONObjectOptJSONObject2, "all_cells_collecting_enabled");
                        Boolean boolValueOf4 = Boolean.valueOf(kVar.f147983b.f148000q);
                        if (boolM133483b4 == null) {
                            boolM133483b4 = boolValueOf4;
                        }
                        aVar10.f148000q = boolM133483b4.booleanValue() && c21000siM133262e.f148684s;
                        C20782kg.k.a aVar11 = kVar.f147983b;
                        Boolean boolM133483b5 = C21166ym.m133483b(jSONObjectOptJSONObject2, "connected_cell_collecting_enabled");
                        Boolean boolValueOf5 = Boolean.valueOf(kVar.f147983b.f148001r);
                        if (boolM133483b5 == null) {
                            boolM133483b5 = boolValueOf5;
                        }
                        aVar11.f148001r = boolM133483b5.booleanValue() && c21000siM133262e.f148684s;
                        if (c21000siM133262e.f148682q) {
                            kVar.f147983b.f147995l = m132622a(jSONObjectOptJSONObject2.optJSONObject("wifi_access_config"), false);
                        }
                        C20782kg.k.a aVar12 = kVar.f147983b;
                        if (aVar12.f147992i) {
                            aVar12.f147996m = m132622a(jSONObjectOptJSONObject2.optJSONObject("lbs_access_config"), false);
                        }
                        C20782kg.k.a aVar13 = kVar.f147983b;
                        if (aVar13.f147991h) {
                            aVar13.f147997n = m132622a(jSONObjectOptJSONObject2.optJSONObject("gps_access_config"), false);
                        }
                        C20782kg.k.a aVar14 = kVar.f147983b;
                        if (aVar14.f147993j) {
                            aVar14.f147998o = m132622a(jSONObjectOptJSONObject2.optJSONObject("passive_access_config"), true);
                        }
                        if (c21000siM133262e.f148675j) {
                            C20782kg.k.a aVar15 = kVar.f147983b;
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("gpl_access_config");
                            C20782kg.k.a.b bVar = new C20782kg.k.a.b();
                            Boolean boolM133483b6 = C21166ym.m133483b(jSONObjectOptJSONObject3, "scanning_enabled");
                            Boolean boolValueOf6 = Boolean.valueOf(bVar.f148008c);
                            if (boolM133483b6 == null) {
                                boolM133483b6 = boolValueOf6;
                            }
                            bVar.f148008c = boolM133483b6.booleanValue();
                            Boolean boolM133483b7 = C21166ym.m133483b(jSONObjectOptJSONObject3, "last_known_enabled");
                            Boolean boolValueOf7 = Boolean.valueOf(bVar.f148007b);
                            if (boolM133483b7 == null) {
                                boolM133483b7 = boolValueOf7;
                            }
                            bVar.f148007b = boolM133483b7.booleanValue();
                            if (bVar.f148008c) {
                                String strM133499e = C21166ym.m133499e(jSONObjectOptJSONObject3, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
                                Long lM133496d2 = C21166ym.m133496d(jSONObjectOptJSONObject3, "duration_seconds");
                                Long lM133496d3 = C21166ym.m133496d(jSONObjectOptJSONObject3, "interval_seconds");
                                if (strM133499e != null) {
                                    if (strM133499e.equals("PRIORITY_NO_POWER")) {
                                        num = 0;
                                    } else if (strM133499e.equals("PRIORITY_LOW_POWER")) {
                                        num = 1;
                                    } else if (strM133499e.equals("PRIORITY_BALANCED_POWER_ACCURACY")) {
                                        num = 2;
                                    } else if (strM133499e.equals("PRIORITY_HIGH_ACCURACY")) {
                                        num = 3;
                                    }
                                }
                                if (num != null && lM133496d2 != null && lM133496d3 != null) {
                                    C20782kg.k.a.b.C28390a c28390a = new C20782kg.k.a.b.C28390a();
                                    c28390a.f148010b = lM133496d2.longValue();
                                    c28390a.f148011c = lM133496d3.longValue();
                                    c28390a.f148012d = num.intValue();
                                    bVar.f148009d = c28390a;
                                }
                            }
                            aVar15.f147999p = bVar;
                        }
                    }
                    kVar.f147984c = new C20782kg.k.b();
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("preconditions");
                    if (jSONObjectOptJSONObject4 != null) {
                        C20782kg.k.b bVar2 = kVar.f147984c;
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("charge_types");
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                String strOptString = jSONArrayOptJSONArray2.optString(i4);
                                if ("USB".equals(strOptString)) {
                                    arrayList2.add(1);
                                } else if ("AC".equals(strOptString)) {
                                    arrayList2.add(3);
                                } else if ("NONE".equals(strOptString)) {
                                    arrayList2.add(0);
                                } else if ("WIRELESS".equals(strOptString)) {
                                    arrayList2.add(2);
                                }
                            }
                        }
                        int[] iArr = new int[arrayList2.size()];
                        Iterator it = arrayList2.iterator();
                        int i5 = 0;
                        while (it.hasNext()) {
                            iArr[i5] = ((Integer) it.next()).intValue();
                            i5++;
                        }
                        bVar2.f148013b = iArr;
                        C20782kg.k.b bVar3 = kVar.f147984c;
                        ArrayList arrayList3 = new ArrayList();
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("app_statuses");
                        if (jSONArrayOptJSONArray3 != null) {
                            for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                                Integer num2 = f148223a.get(jSONArrayOptJSONArray3.optString(i6, ""));
                                if (num2 != null) {
                                    arrayList3.add(num2);
                                }
                            }
                        }
                        int[] iArr2 = new int[arrayList3.size()];
                        Iterator it2 = arrayList3.iterator();
                        int i7 = 0;
                        while (it2.hasNext()) {
                            iArr2[i7] = ((Integer) it2.next()).intValue();
                            i7++;
                        }
                        bVar3.f148014c = iArr2;
                    }
                    arrayList.add(c20992sa.mo130023a(kVar));
                }
            }
        }
        c21082vj.m133254b(arrayList);
    }
}
