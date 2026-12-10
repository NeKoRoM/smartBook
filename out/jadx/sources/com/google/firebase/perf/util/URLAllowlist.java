package com.google.firebase.perf.util;

import android.content.Context;
import android.content.res.Resources;
import com.google.firebase.perf.logging.AndroidLogger;
import java.net.URI;

/* JADX INFO: loaded from: classes2.dex */
public class URLAllowlist {

    /* JADX INFO: renamed from: a */
    private static String[] f91721a;

    /* JADX INFO: renamed from: a */
    public static boolean m86093a(URI uri, Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier == 0) {
            return true;
        }
        AndroidLogger.m85770e().m85771a("Detected domain allowlist, only allowlisted domains will be measured.");
        if (f91721a == null) {
            f91721a = resources.getStringArray(identifier);
        }
        String host = uri.getHost();
        if (host == null) {
            return true;
        }
        for (String str : f91721a) {
            if (host.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
