package ru.sberbank.mobile.clickstream.inputhandler.processor;

import androidx.core.util.Pair;
import java.util.HashMap;
import java.util.Map;
import ru.sberbank.mobile.clickstream.inputhandler.callbacks.SberbankAnalyticsOnTextInputCallback;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.builders.AnalyticsDataBuilder;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class SberbankAnalyticsTextInputHandlerStorage {

    /* JADX INFO: renamed from: a */
    private final Map f187930a = new HashMap();

    /* JADX INFO: renamed from: b */
    private SberbankAnalyticsOnTextInputCallback f187931b;

    SberbankAnalyticsTextInputHandlerStorage() {
    }

    /* JADX INFO: renamed from: b */
    private AnalyticsData m165774b(String str, String str2, Map map) {
        AnalyticsDataBuilder analyticsDataBuilderM165849l = new AnalyticsDataBuilder().m165843f(str).m165849l(str2);
        String str3 = (String) map.get("eventType");
        String str4 = (String) map.get("eventCategory");
        if (str4 == null || str3 != null) {
            return str3 != null ? analyticsDataBuilderM165849l.m165845h(str3).m165844g(str4).m165839b() : analyticsDataBuilderM165849l.m165845h("unknown").m165839b();
        }
        return analyticsDataBuilderM165849l.m165845h(str + " " + str4).m165844g(str4).m165839b();
    }

    /* JADX INFO: renamed from: a */
    void m165775a(String str, String str2, Map map) {
        Preconditions.m165885b(str, "Key can't be null!");
        if (str2 == null) {
            str2 = "";
        }
        SberbankAnalyticsOnTextInputCallback sberbankAnalyticsOnTextInputCallback = this.f187931b;
        if (sberbankAnalyticsOnTextInputCallback != null) {
            sberbankAnalyticsOnTextInputCallback.mo165771a(m165774b(str, str2, map));
        } else {
            this.f187930a.put(str, Pair.m27659a(str2, new HashMap(map)));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m165776c(SberbankAnalyticsOnTextInputCallback sberbankAnalyticsOnTextInputCallback) {
        this.f187931b = (SberbankAnalyticsOnTextInputCallback) Preconditions.m165884a(sberbankAnalyticsOnTextInputCallback);
        if (this.f187930a.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.f187930a.entrySet()) {
            this.f187931b.mo165771a(m165774b((String) entry.getKey(), (String) ((Pair) entry.getValue()).f35869a, (Map) ((Pair) entry.getValue()).f35870b));
        }
        this.f187930a.clear();
    }
}
