package ru.sberbank.mobile.clickstream.models.data.builders;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import ru.sberbank.mobile.clickstream.models.data.AnalyticsData;
import ru.sberbank.mobile.clickstream.utils.AnalyticsTimeFormatUtils;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public class AnalyticsDataBuilder {

    /* JADX INFO: renamed from: a */
    private final List f187979a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private String f187980b;

    /* JADX INFO: renamed from: c */
    private String f187981c;

    /* JADX INFO: renamed from: d */
    private String f187982d;

    /* JADX INFO: renamed from: e */
    private String f187983e;

    /* JADX INFO: renamed from: f */
    private String f187984f;

    /* JADX INFO: renamed from: g */
    private String f187985g;

    /* JADX INFO: renamed from: h */
    private String f187986h;

    /* JADX INFO: renamed from: i */
    private String f187987i;

    /* JADX INFO: renamed from: j */
    private String f187988j;

    /* JADX INFO: renamed from: k */
    private String f187989k;

    /* JADX INFO: renamed from: a */
    public AnalyticsDataBuilder m165838a(List list) {
        this.f187979a.addAll(list);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public AnalyticsData m165839b() {
        return this.f187979a.isEmpty() ? new AnalyticsData(this.f187982d, this.f187980b, this.f187981c, this.f187983e, AnalyticsTimeFormatUtils.m165876a(Calendar.getInstance().getTime()), this.f187984f, this.f187985g, this.f187986h, this.f187987i, this.f187988j, this.f187989k, null) : new AnalyticsData(this.f187982d, this.f187980b, this.f187981c, this.f187983e, AnalyticsTimeFormatUtils.m165876a(Calendar.getInstance().getTime()), this.f187984f, this.f187985g, this.f187986h, this.f187987i, this.f187988j, this.f187989k, this.f187979a);
    }

    /* JADX INFO: renamed from: c */
    public AnalyticsDataBuilder m165840c(String str) {
        this.f187987i = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public AnalyticsDataBuilder m165841d(String str) {
        this.f187986h = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public AnalyticsDataBuilder m165842e(String str) {
        this.f187988j = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public AnalyticsDataBuilder m165843f(String str) {
        this.f187980b = (String) Preconditions.m165884a(str);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public AnalyticsDataBuilder m165844g(String str) {
        this.f187982d = str;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public AnalyticsDataBuilder m165845h(String str) {
        this.f187981c = str;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public AnalyticsDataBuilder m165846i(String str) {
        this.f187984f = str;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public AnalyticsDataBuilder m165847j(String str) {
        this.f187985g = str;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public AnalyticsDataBuilder m165848k(String str) {
        this.f187989k = str;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public AnalyticsDataBuilder m165849l(String str) {
        this.f187983e = str;
        return this;
    }
}
