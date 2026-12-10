package com.google.firebase.perf.metrics.validator;

import android.content.Context;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.PerfMetric;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
public abstract class PerfMetricValidator {
    /* JADX INFO: renamed from: a */
    private static List m85885a(PerfMetric perfMetric, Context context) {
        ArrayList arrayList = new ArrayList();
        if (perfMetric.mo86293e()) {
            arrayList.add(new FirebasePerfTraceValidator(perfMetric.mo86294f()));
        }
        if (perfMetric.mo86292d()) {
            arrayList.add(new FirebasePerfNetworkValidator(perfMetric.mo86289a(), context));
        }
        if (perfMetric.m86296m()) {
            arrayList.add(new FirebasePerfApplicationInfoValidator(perfMetric.m86295l()));
        }
        if (perfMetric.mo86291c()) {
            arrayList.add(new FirebasePerfGaugeMetricValidator(perfMetric.mo86290b()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m85886b(PerfMetric perfMetric, Context context) {
        List listM85885a = m85885a(perfMetric, context);
        if (listM85885a.isEmpty()) {
            AndroidLogger.m85770e().m85771a("No validators found for PerfMetric.");
            return false;
        }
        Iterator it = listM85885a.iterator();
        while (it.hasNext()) {
            if (!((PerfMetricValidator) it.next()).mo85861c()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static void m85887d(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Attribute key must not be null or empty");
        }
        if (str2 == null || str2.length() == 0) {
            throw new IllegalArgumentException("Attribute value must not be null or empty");
        }
        if (str.length() > 40) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute key length must not exceed %d characters", 40));
        }
        if (str2.length() > 100) {
            throw new IllegalArgumentException(String.format(Locale.US, "Attribute value length must not exceed %d characters", 100));
        }
        if (!str.matches("^(?!(firebase_|google_|ga_))[A-Za-z][A-Za-z_0-9]*")) {
            throw new IllegalArgumentException("Attribute key must start with letter, must only contain alphanumeric characters and underscore and must not start with \"firebase_\", \"google_\" and \"ga_");
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m85888e(String str) {
        if (str == null) {
            return "Metric name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Metric name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (Constants.CounterNames counterNames : Constants.CounterNames.values()) {
            if (counterNames.toString().equals(str)) {
                return null;
            }
        }
        return "Metric name must not start with '_'";
    }

    /* JADX INFO: renamed from: f */
    public static String m85889f(String str) {
        if (str == null) {
            return "Trace name must not be null";
        }
        if (str.length() > 100) {
            return String.format(Locale.US, "Trace name must not exceed %d characters", 100);
        }
        if (!str.startsWith("_")) {
            return null;
        }
        for (Constants.TraceNames traceNames : Constants.TraceNames.values()) {
            if (traceNames.toString().equals(str)) {
                return null;
            }
        }
        if (str.startsWith("_st_")) {
            return null;
        }
        return "Trace name must not start with '_'";
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo85861c();
}
