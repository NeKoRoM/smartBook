package com.google.firebase.perf.network;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import java.util.regex.Pattern;
import org.apache.http.Header;
import org.apache.http.HttpMessage;
import org.apache.http.HttpResponse;

/* JADX INFO: loaded from: classes14.dex */
public final class NetworkRequestMetricBuilderUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f91583a = Pattern.compile("(^|.*\\s)datatransport/\\S+ android/($|\\s.*)");

    /* JADX INFO: renamed from: a */
    public static Long m85956a(HttpMessage httpMessage) {
        try {
            Header firstHeader = httpMessage.getFirstHeader("content-length");
            if (firstHeader != null) {
                return Long.valueOf(Long.parseLong(firstHeader.getValue()));
            }
            return null;
        } catch (NumberFormatException unused) {
            AndroidLogger.m85770e().m85771a("The content-length value is not a valid number");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m85957b(HttpResponse httpResponse) {
        String value;
        Header firstHeader = httpResponse.getFirstHeader("content-type");
        if (firstHeader == null || (value = firstHeader.getValue()) == null) {
            return null;
        }
        return value;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85958c(String str) {
        return str == null || !f91583a.matcher(str).matches();
    }

    /* JADX INFO: renamed from: d */
    public static void m85959d(NetworkRequestMetricBuilder networkRequestMetricBuilder) {
        if (!networkRequestMetricBuilder.m85834g()) {
            networkRequestMetricBuilder.m85837o();
        }
        networkRequestMetricBuilder.m85831c();
    }
}
