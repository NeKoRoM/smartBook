package ru.sberbank.mobile.clickstream.p434db.processor;

import java.util.Date;
import java.util.List;
import java.util.Map;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;

/* JADX INFO: loaded from: classes9.dex */
public interface SberbankAnalyticsDBInteractor {
    /* JADX INFO: renamed from: a */
    void mo165662a(List list);

    /* JADX INFO: renamed from: b */
    void mo165663b(Date date);

    /* JADX INFO: renamed from: c */
    void mo165664c(List list);

    /* JADX INFO: renamed from: d */
    List mo165665d(List list, int i3);

    /* JADX INFO: renamed from: e */
    void mo165666e(Map map);

    /* JADX INFO: renamed from: f */
    AnalyticsRequestBean mo165667f(int i3);

    /* JADX INFO: renamed from: g */
    Map mo165668g(List list);

    /* JADX INFO: renamed from: h */
    void mo165669h(Map map);

    /* JADX INFO: renamed from: i */
    void mo165670i(List list);

    /* JADX INFO: renamed from: j */
    int mo165671j();

    /* JADX INFO: renamed from: k */
    long mo165672k(AnalyticsData analyticsData);
}
