package com.yandex.metrica;

import com.yandex.metrica.impl.p356ob.C20345U2;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.i */
/* JADX INFO: loaded from: classes11.dex */
public class C19817i extends ReporterConfig {

    /* JADX INFO: renamed from: a */
    public final Integer f144741a;

    /* JADX INFO: renamed from: b */
    public final Integer f144742b;

    /* JADX INFO: renamed from: c */
    public final Map f144743c;

    /* JADX INFO: renamed from: com.yandex.metrica.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        ReporterConfig.Builder f144744a;

        /* JADX INFO: renamed from: b */
        Integer f144745b;

        /* JADX INFO: renamed from: c */
        Integer f144746c;

        /* JADX INFO: renamed from: d */
        LinkedHashMap f144747d = new LinkedHashMap();

        public a(String str) {
            this.f144744a = ReporterConfig.newConfigBuilder(str);
        }

        /* JADX INFO: renamed from: a */
        public a m129987a(int i3) {
            this.f144744a.withMaxReportsInDatabaseCount(i3);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C19817i m129988b() {
            return new C19817i(this);
        }
    }

    private C19817i(ReporterConfig reporterConfig) {
        super(reporterConfig);
        if (!(reporterConfig instanceof C19817i)) {
            this.f144741a = null;
            this.f144742b = null;
            this.f144743c = null;
        } else {
            C19817i c19817i = (C19817i) reporterConfig;
            this.f144741a = c19817i.f144741a;
            this.f144742b = c19817i.f144742b;
            this.f144743c = c19817i.f144743c;
        }
    }

    C19817i(a aVar) {
        super(aVar.f144744a);
        this.f144742b = aVar.f144745b;
        this.f144741a = aVar.f144746c;
        LinkedHashMap linkedHashMap = aVar.f144747d;
        this.f144743c = linkedHashMap == null ? null : Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static a m129984a(C19817i c19817i) {
        a aVar = new a(c19817i.apiKey);
        if (C20345U2.m131418a(c19817i.sessionTimeout)) {
            aVar.f144744a.withSessionTimeout(c19817i.sessionTimeout.intValue());
        }
        if (C20345U2.m131418a(c19817i.logs) && c19817i.logs.booleanValue()) {
            aVar.f144744a.withLogs();
        }
        if (C20345U2.m131418a(c19817i.statisticsSending)) {
            aVar.f144744a.withStatisticsSending(c19817i.statisticsSending.booleanValue());
        }
        if (C20345U2.m131418a(c19817i.maxReportsInDatabaseCount)) {
            aVar.f144744a.withMaxReportsInDatabaseCount(c19817i.maxReportsInDatabaseCount.intValue());
        }
        if (C20345U2.m131418a(c19817i.f144741a)) {
            Integer num = c19817i.f144741a;
            num.intValue();
            aVar.f144746c = num;
        }
        if (C20345U2.m131418a(c19817i.f144742b)) {
            Integer num2 = c19817i.f144742b;
            num2.intValue();
            aVar.f144745b = num2;
        }
        if (C20345U2.m131418a((Object) c19817i.f144743c)) {
            for (Map.Entry entry : c19817i.f144743c.entrySet()) {
                aVar.f144747d.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (C20345U2.m131418a((Object) c19817i.userProfileID)) {
            aVar.f144744a.withUserProfileID(c19817i.userProfileID);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static a m129985b(String str) {
        return new a(str);
    }

    /* JADX INFO: renamed from: c */
    public static C19817i m129986c(ReporterConfig reporterConfig) {
        return new C19817i(reporterConfig);
    }
}
