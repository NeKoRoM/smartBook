package ru.sberbank.mobile.clickstream.gateways;

import java.util.Date;
import java.util.List;
import java.util.Map;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsRequestBean;

/* JADX INFO: loaded from: classes6.dex */
public interface SberbankAnalyticsDBGateway {

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnAnalyticsRequestReady {
    }

    /* JADX INFO: renamed from: a */
    void mo165651a(List list);

    /* JADX INFO: renamed from: b */
    void mo165652b(Date date);

    /* JADX INFO: renamed from: c */
    void mo165653c(List list);

    /* JADX INFO: renamed from: d */
    List mo165654d(List list, int i3);

    /* JADX INFO: renamed from: e */
    long mo165655e(AnalyticsData analyticsData);

    /* JADX INFO: renamed from: f */
    void mo165656f(List list);

    /* JADX INFO: renamed from: g */
    void mo165657g(Map map);

    /* JADX INFO: renamed from: h */
    AnalyticsRequestBean mo165658h(int i3);

    /* JADX INFO: renamed from: i */
    void mo165659i(Map map);

    /* JADX INFO: renamed from: j */
    Map mo165660j(List list);
}
