package ru.sberbank.mobile.clickstream.network;

import com.json.C13832nb;
import java.util.HashMap;
import java.util.Map;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class SberbankAnalyticsRequest {

    /* JADX INFO: renamed from: a */
    private final Map f188003a;

    /* JADX INFO: renamed from: b */
    private final String f188004b;

    /* JADX INFO: renamed from: c */
    private AnalyticsRequestBean f188005c;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final Map f188006a;

        /* JADX INFO: renamed from: b */
        private final String f188007b;

        /* JADX INFO: renamed from: c */
        private AnalyticsRequestBean f188008c;

        public Builder(String str) {
            this.f188007b = (String) Preconditions.m165884a(str);
            HashMap map = new HashMap();
            this.f188006a = map;
            map.put("Content-Type", C13832nb.f102270L);
        }

        /* JADX INFO: renamed from: a */
        public SberbankAnalyticsRequest m165871a() {
            SberbankAnalyticsRequest sberbankAnalyticsRequest = new SberbankAnalyticsRequest(this.f188007b);
            sberbankAnalyticsRequest.m165866f(this.f188008c).m165867b(this.f188006a);
            return sberbankAnalyticsRequest;
        }

        /* JADX INFO: renamed from: b */
        public Builder m165872b(AnalyticsRequestBean analyticsRequestBean) {
            this.f188008c = (AnalyticsRequestBean) Preconditions.m165884a(analyticsRequestBean);
            return this;
        }
    }

    private SberbankAnalyticsRequest(String str) {
        this.f188004b = str;
        this.f188003a = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public SberbankAnalyticsRequest m165866f(AnalyticsRequestBean analyticsRequestBean) {
        this.f188005c = analyticsRequestBean;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m165867b(Map map) {
        this.f188003a.putAll((Map) Preconditions.m165884a(map));
    }

    /* JADX INFO: renamed from: c */
    public AnalyticsRequestBean m165868c() {
        return this.f188005c;
    }

    /* JADX INFO: renamed from: d */
    public Map m165869d() {
        return this.f188003a;
    }

    /* JADX INFO: renamed from: e */
    public String m165870e() {
        return this.f188004b;
    }
}
