package ru.sberbank.mobile.clickstream.configuration;

import java.util.ArrayList;
import java.util.List;
import ru.sberbank.mobile.clickstream.meta.AnalyticsMetaCollector;
import ru.sberbank.mobile.clickstream.meta.AnalyticsProfileCollector;
import ru.sberbank.mobile.clickstream.models.data.converters.ConverterToAnalyticsRequestBean;
import ru.sberbank.mobile.clickstream.network.AnalyticsEventSender;
import ru.sberbank.mobile.clickstream.utils.CollectionUtils;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class SberbankAnalyticsDefaultConfiguratorManager {

    /* JADX INFO: renamed from: e */
    private AnalyticsEventSender f187867e;

    /* JADX INFO: renamed from: f */
    private AnalyticsMetaCollector f187868f;

    /* JADX INFO: renamed from: g */
    private AnalyticsProfileCollector f187869g;

    /* JADX INFO: renamed from: h */
    private ConverterToAnalyticsRequestBean f187870h;

    /* JADX INFO: renamed from: i */
    private boolean f187871i;

    /* JADX INFO: renamed from: a */
    private final List f187863a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private String f187864b = "https://clickstream.online.sberbank.ru:8097/metrics/sbol";

    /* JADX INFO: renamed from: c */
    private int f187865c = 10;

    /* JADX INFO: renamed from: d */
    private long f187866d = 10000;

    /* JADX INFO: renamed from: j */
    private int f187872j = 1;

    /* JADX INFO: renamed from: a */
    AnalyticsMetaCollector m165614a() {
        return (AnalyticsMetaCollector) Preconditions.m165885b(this.f187868f, "Meta getter must be set!");
    }

    /* JADX INFO: renamed from: b */
    AnalyticsProfileCollector m165615b() {
        return (AnalyticsProfileCollector) Preconditions.m165885b(this.f187869g, "Meta getter must be set!");
    }

    /* JADX INFO: renamed from: c */
    int m165616c() {
        return this.f187865c;
    }

    /* JADX INFO: renamed from: d */
    int m165617d() {
        return this.f187872j;
    }

    /* JADX INFO: renamed from: e */
    AnalyticsEventSender m165618e() {
        return (AnalyticsEventSender) Preconditions.m165885b(this.f187867e, "EventSeder was not set!");
    }

    /* JADX INFO: renamed from: f */
    boolean m165619f() {
        return this.f187871i;
    }

    /* JADX INFO: renamed from: g */
    List m165620g() {
        return this.f187863a;
    }

    /* JADX INFO: renamed from: h */
    long m165621h() {
        return this.f187866d;
    }

    /* JADX INFO: renamed from: i */
    String m165622i() {
        return this.f187864b;
    }

    /* JADX INFO: renamed from: j */
    public void m165623j(AnalyticsMetaCollector analyticsMetaCollector, AnalyticsProfileCollector analyticsProfileCollector) {
        this.f187868f = (AnalyticsMetaCollector) Preconditions.m165884a(analyticsMetaCollector);
        this.f187869g = (AnalyticsProfileCollector) Preconditions.m165884a(analyticsProfileCollector);
    }

    /* JADX INFO: renamed from: k */
    public void m165624k(ConverterToAnalyticsRequestBean converterToAnalyticsRequestBean) {
        this.f187870h = (ConverterToAnalyticsRequestBean) Preconditions.m165884a(converterToAnalyticsRequestBean);
    }

    /* JADX INFO: renamed from: l */
    public void m165625l(boolean z2) {
        this.f187871i = z2;
    }

    /* JADX INFO: renamed from: m */
    public void m165626m(AnalyticsEventSender analyticsEventSender) {
        this.f187867e = (AnalyticsEventSender) Preconditions.m165884a(analyticsEventSender);
    }

    /* JADX INFO: renamed from: n */
    public void m165627n(List list) {
        if (CollectionUtils.m165879c(list)) {
            this.f187863a.addAll(list);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m165628o(String str) {
        this.f187864b = (String) Preconditions.m165884a(str);
    }
}
