package ru.sberbank.mobile.clickstream.meta;

import java.util.HashMap;
import java.util.Map;
import p395j2.C24783a;
import ru.sberbank.mobile.clickstream.models.data.reactive.SberbankAnalyticsObservable;

/* JADX INFO: loaded from: classes7.dex */
public class AnalyticsMetaCollector {

    /* JADX INFO: renamed from: a */
    protected SberbankAnalyticsObservable f187949a = new SberbankAnalyticsObservable();

    /* JADX INFO: renamed from: b */
    private final Map f187950b = new HashMap();

    /* JADX INFO: renamed from: b */
    private boolean m165796b(Map map, Map map2) {
        boolean z2 = false;
        for (Map.Entry entry : map2.entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                map.put(entry.getKey(), entry.getValue());
            } else if (!((String) entry.getValue()).equals(map.get(entry.getKey()))) {
                map.put(entry.getKey(), entry.getValue());
            }
            z2 = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public void m165797a(Map map) {
        if (m165796b(this.f187950b, map)) {
            this.f187949a.m165851b(map);
        }
    }

    /* JADX INFO: renamed from: c */
    final void m165798c(SberbankAnalyticsObservable sberbankAnalyticsObservable) {
        SberbankAnalyticsObservable sberbankAnalyticsObservable2 = this.f187949a;
        sberbankAnalyticsObservable.getClass();
        sberbankAnalyticsObservable2.m165850a(new C24783a(sberbankAnalyticsObservable));
    }
}
