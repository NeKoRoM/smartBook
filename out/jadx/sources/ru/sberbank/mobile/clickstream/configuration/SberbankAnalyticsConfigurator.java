package ru.sberbank.mobile.clickstream.configuration;

import java.util.List;
import ru.sberbank.mobile.clickstream.meta.AnalyticsMetaCollector;
import ru.sberbank.mobile.clickstream.meta.AnalyticsProfileCollector;
import ru.sberbank.mobile.clickstream.network.AnalyticsEventSender;

/* JADX INFO: loaded from: classes13.dex */
public interface SberbankAnalyticsConfigurator {
    /* JADX INFO: renamed from: a */
    AnalyticsEventSender mo165605a();

    /* JADX INFO: renamed from: b */
    String mo165606b();

    /* JADX INFO: renamed from: c */
    AnalyticsProfileCollector mo165607c();

    /* JADX INFO: renamed from: d */
    long mo165608d();

    /* JADX INFO: renamed from: e */
    AnalyticsMetaCollector mo165609e();

    /* JADX INFO: renamed from: f */
    List mo165610f();

    /* JADX INFO: renamed from: g */
    boolean mo165611g();

    /* JADX INFO: renamed from: h */
    int mo165612h();

    /* JADX INFO: renamed from: i */
    int mo165613i();
}
