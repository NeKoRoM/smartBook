package com.google.firebase.abt;

import android.text.TextUtils;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AbtExperimentInfo {

    /* JADX INFO: renamed from: g */
    private static final String[] f88786g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: h */
    static final DateFormat f88787h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a */
    private final String f88788a;

    /* JADX INFO: renamed from: b */
    private final String f88789b;

    /* JADX INFO: renamed from: c */
    private final String f88790c;

    /* JADX INFO: renamed from: d */
    private final Date f88791d;

    /* JADX INFO: renamed from: e */
    private final long f88792e;

    /* JADX INFO: renamed from: f */
    private final long f88793f;

    public AbtExperimentInfo(String str, String str2, String str3, Date date, long j3, long j4) {
        this.f88788a = str;
        this.f88789b = str2;
        this.f88790c = str3;
        this.f88791d = date;
        this.f88792e = j3;
        this.f88793f = j4;
    }

    /* JADX INFO: renamed from: a */
    static AbtExperimentInfo m82320a(AnalyticsConnector.ConditionalUserProperty conditionalUserProperty) {
        String str = conditionalUserProperty.f88822d;
        if (str == null) {
            str = "";
        }
        return new AbtExperimentInfo(conditionalUserProperty.f88820b, String.valueOf(conditionalUserProperty.f88821c), str, new Date(conditionalUserProperty.f88831m), conditionalUserProperty.f88823e, conditionalUserProperty.f88828j);
    }

    /* JADX INFO: renamed from: b */
    static AbtExperimentInfo m82321b(Map map) throws AbtException {
        m82322g(map);
        try {
            return new AbtExperimentInfo((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", f88787h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis")));
        } catch (NumberFormatException e3) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e3);
        } catch (ParseException e4) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e4);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m82322g(Map map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : f88786g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    /* JADX INFO: renamed from: c */
    String m82323c() {
        return this.f88788a;
    }

    /* JADX INFO: renamed from: d */
    long m82324d() {
        return this.f88791d.getTime();
    }

    /* JADX INFO: renamed from: e */
    String m82325e() {
        return this.f88789b;
    }

    /* JADX INFO: renamed from: f */
    AnalyticsConnector.ConditionalUserProperty m82326f(String str) {
        AnalyticsConnector.ConditionalUserProperty conditionalUserProperty = new AnalyticsConnector.ConditionalUserProperty();
        conditionalUserProperty.f88819a = str;
        conditionalUserProperty.f88831m = m82324d();
        conditionalUserProperty.f88820b = this.f88788a;
        conditionalUserProperty.f88821c = this.f88789b;
        conditionalUserProperty.f88822d = TextUtils.isEmpty(this.f88790c) ? null : this.f88790c;
        conditionalUserProperty.f88823e = this.f88792e;
        conditionalUserProperty.f88828j = this.f88793f;
        return conditionalUserProperty;
    }
}
