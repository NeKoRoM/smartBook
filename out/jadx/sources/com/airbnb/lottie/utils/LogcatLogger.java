package com.airbnb.lottie.utils;

import android.util.Log;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieLogger;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class LogcatLogger implements LottieLogger {

    /* JADX INFO: renamed from: a */
    private static final Set f51803a = new HashSet();

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: a */
    public void mo43767a(String str, Throwable th) {
        if (C3826L.f50868a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: b */
    public void mo43768b(String str) {
        m44306e(str, null);
    }

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: c */
    public void mo43769c(String str) {
        mo43770d(str, null);
    }

    @Override // com.airbnb.lottie.LottieLogger
    /* JADX INFO: renamed from: d */
    public void mo43770d(String str, Throwable th) {
        Set set = f51803a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    /* JADX INFO: renamed from: e */
    public void m44306e(String str, Throwable th) {
        if (C3826L.f50868a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
