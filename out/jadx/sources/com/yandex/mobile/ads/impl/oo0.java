package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes8.dex */
public final class oo0 {

    /* JADX INFO: renamed from: a */
    private static final Object f156407a = new Object();

    @Pure
    /* JADX INFO: renamed from: a */
    private static String m139499a(String str, @Nullable Throwable th) {
        String strReplace;
        synchronized (f156407a) {
            try {
                if (th != null) {
                    Throwable cause = th;
                    while (true) {
                        if (cause == null) {
                            strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                            break;
                        }
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    }
                } else {
                    strReplace = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        return str + "\n  " + strReplace.replace("\n", "\n  ") + '\n';
    }

    @Pure
    /* JADX INFO: renamed from: a */
    public static void m139500a(String str, @Nullable Exception exc) {
        m139505c("BundleUtil", m139499a(str, (Throwable) exc));
    }

    @Pure
    /* JADX INFO: renamed from: a */
    public static void m139501a(@Size String str, String str2) {
        synchronized (f156407a) {
            Log.d(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: a */
    public static void m139502a(@Size String str, String str2, @Nullable Throwable th) {
        m139503b(str, m139499a(str2, th));
    }

    @Pure
    /* JADX INFO: renamed from: b */
    public static void m139503b(@Size String str, String str2) {
        synchronized (f156407a) {
            Log.e(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: b */
    public static void m139504b(@Size String str, String str2, @Nullable Throwable th) {
        m139506d(str, m139499a(str2, th));
    }

    @Pure
    /* JADX INFO: renamed from: c */
    public static void m139505c(@Size String str, String str2) {
        synchronized (f156407a) {
            Log.i(str, str2);
        }
    }

    @Pure
    /* JADX INFO: renamed from: d */
    public static void m139506d(@Size String str, String str2) {
        synchronized (f156407a) {
            Log.w(str, str2);
        }
    }
}
