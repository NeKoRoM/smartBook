package io.appmetrica.analytics.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kc */
/* JADX INFO: loaded from: classes6.dex */
public final class C24237kc {
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX INFO: renamed from: a */
    public static final C24572x9 m145396a(C24237kc c24237kc, EnumC23487G9 enumC23487G9, Map map) {
        int i3;
        Object value;
        c24237kc.getClass();
        C24572x9 c24572x9 = new C24572x9();
        switch (enumC23487G9) {
            case UNKNOWN:
                i3 = 0;
                break;
            case APPSFLYER:
                i3 = 1;
                break;
            case ADJUST:
                i3 = 2;
                break;
            case KOCHAVA:
                i3 = 3;
                break;
            case TENJIN:
                i3 = 4;
                break;
            case AIRBRIDGE:
                i3 = 5;
                break;
            case SINGULAR:
                i3 = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        c24572x9.f165956a = i3;
        C24263lc.f165273b.getClass();
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            if (entry.getValue() instanceof Number) {
                Object value2 = entry.getValue();
                if (value2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Number");
                }
                double dDoubleValue = ((Number) value2).doubleValue();
                if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
                    value = null;
                } else {
                    value = entry.getValue();
                }
            } else {
                value = entry.getValue();
            }
            Pair pairM150704a = TuplesKt.m150704a(key, value);
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        String string = new JSONObject(linkedHashMap).toString();
        if (string != null) {
            c24572x9.f165957b = string.getBytes(Charsets.UTF_8);
        }
        return c24572x9;
    }
}
