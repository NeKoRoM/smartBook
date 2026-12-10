package ru.sberbank.mobile.clickstream.models.data;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.sberbank.mobile.clickstream.models.data.callbacks.ReadyToSendToNetworkCallback;
import ru.sberbank.mobile.clickstream.utils.AnalyticsTimeFormatUtils;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class SberbankAnalyticsEntity {

    /* JADX INFO: renamed from: a */
    private final Map f187972a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f187973b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final List f187974c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final Deque f187975d = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    private final int f187976e;

    /* JADX INFO: renamed from: f */
    private ReadyToSendToNetworkCallback f187977f;

    public SberbankAnalyticsEntity(int i3) {
        this.f187976e = i3;
    }

    /* JADX INFO: renamed from: c */
    private void m165822c(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            if (map.containsKey(str) && !((String) entry.getValue()).equals(map.get(str))) {
                m165828m();
                break;
            }
        }
        map.putAll(map2);
    }

    /* JADX INFO: renamed from: e */
    private void m165823e() {
        this.f187974c.clear();
    }

    /* JADX INFO: renamed from: f */
    private List m165824f() {
        return CollectionUtils.m165883g(this.f187974c);
    }

    /* JADX INFO: renamed from: g */
    private Map m165825g() {
        this.f187972a.put("timeStamp", AnalyticsTimeFormatUtils.m165876a(Calendar.getInstance().getTime()));
        return Collections.unmodifiableMap(this.f187972a);
    }

    /* JADX INFO: renamed from: h */
    private Map m165826h() {
        return Collections.unmodifiableMap(this.f187973b);
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m165827i() {
        try {
            if (CollectionUtils.m165877a(this.f187974c)) {
                this.f187977f.mo165794b(null);
            } else {
                this.f187975d.add(new AnalyticsRequestBean(m165825g(), m165826h(), m165824f()));
                this.f187977f.mo165794b((AnalyticsRequestBean) this.f187975d.poll());
                m165823e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m165828m() {
        if (this.f187972a.isEmpty() || this.f187973b.isEmpty() || this.f187974c.isEmpty()) {
            return;
        }
        m165827i();
    }

    /* JADX INFO: renamed from: a */
    public void m165829a(AnalyticsData analyticsData) {
        this.f187974c.add(analyticsData);
        if (this.f187976e <= this.f187974c.size()) {
            m165827i();
        }
    }

    /* JADX INFO: renamed from: b */
    public Map m165830b(Map map) {
        m165822c(this.f187972a, map);
        return this.f187972a;
    }

    /* JADX INFO: renamed from: d */
    public Map m165831d(Map map) {
        m165822c(this.f187973b, map);
        return this.f187973b;
    }

    /* JADX INFO: renamed from: j */
    public void m165832j(AnalyticsRequestBean analyticsRequestBean) {
        analyticsRequestBean.getMeta().put("timeStamp", AnalyticsTimeFormatUtils.m165876a(Calendar.getInstance().getTime()));
        this.f187977f.mo165793a(analyticsRequestBean);
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m165833k() {
        m165827i();
    }

    /* JADX INFO: renamed from: l */
    public void m165834l(ReadyToSendToNetworkCallback readyToSendToNetworkCallback) {
        this.f187977f = (ReadyToSendToNetworkCallback) Preconditions.m165884a(readyToSendToNetworkCallback);
    }
}
