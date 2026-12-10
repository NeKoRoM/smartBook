package ru.sberbank.mobile.clickstream.models.data;

import android.util.Log;
import com.json.C13832nb;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ru.sberbank.mobile.clickstream.models.data.builders.AnalyticsDataBuilder;
import ru.sberbank.mobile.clickstream.utils.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class SberbankAnalyticsEvent {

    /* JADX INFO: renamed from: a */
    private final AnalyticsDataBuilder f187978a;

    public SberbankAnalyticsEvent(String str) {
        this.f187978a = new AnalyticsDataBuilder().m165843f(str);
    }

    /* JADX INFO: renamed from: c */
    private List m165835c(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (StringUtils.m165888c((CharSequence) entry.getKey())) {
                arrayList.add(new AnalyticsProperty((String) entry.getKey(), entry.getValue() != null ? ((String) entry.getValue()).replace(C13832nb.f102278T, '-').replaceAll("\\r\\n|\\r|\\n", " ") : ""));
            } else {
                Log.d("SberbankAnalyticsEvent", "Попытка добавить property с пустым key");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m165836a(Map map) {
        if (map.containsKey("value")) {
            this.f187978a.m165849l((String) map.remove("value"));
        }
        if (map.containsKey("eventType")) {
            this.f187978a.m165845h((String) map.remove("eventType"));
        }
        if (map.containsKey("eventCategory")) {
            this.f187978a.m165849l((String) map.remove("eventCategory"));
        }
        if (map.containsKey("geoLatitude")) {
            this.f187978a.m165846i((String) map.remove("geoLatitude"));
        }
        if (map.containsKey("geoLongitude")) {
            this.f187978a.m165847j((String) map.remove("geoLongitude"));
        }
        if (map.containsKey("cellularProvider")) {
            this.f187978a.m165841d((String) map.remove("cellularProvider"));
        }
        if (map.containsKey(C14170v8.i.f104239Y)) {
            this.f187978a.m165840c((String) map.remove(C14170v8.i.f104239Y));
        }
        if (map.containsKey(C14170v8.i.f104277t)) {
            this.f187978a.m165842e((String) map.remove(C14170v8.i.f104277t));
        }
        if (map.containsKey("internalIP")) {
            this.f187978a.m165848k((String) map.remove("internalIP"));
        }
        this.f187978a.m165838a(m165835c(map));
    }

    /* JADX INFO: renamed from: b */
    public AnalyticsData m165837b() {
        return this.f187978a.m165839b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SberbankAnalyticsEvent sberbankAnalyticsEvent = (SberbankAnalyticsEvent) obj;
        AnalyticsDataBuilder analyticsDataBuilder = this.f187978a;
        if (analyticsDataBuilder == null || sberbankAnalyticsEvent.f187978a == null) {
            return analyticsDataBuilder == null && sberbankAnalyticsEvent.f187978a == null;
        }
        return analyticsDataBuilder.m165839b().equals(sberbankAnalyticsEvent.f187978a.m165839b());
    }

    public int hashCode() {
        AnalyticsDataBuilder analyticsDataBuilder = this.f187978a;
        if (analyticsDataBuilder != null) {
            return analyticsDataBuilder.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "SberbankAnalyticsEvent{mDataBuilder=" + this.f187978a.m165839b() + '}';
    }
}
