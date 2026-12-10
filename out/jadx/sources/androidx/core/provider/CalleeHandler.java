package androidx.core.provider;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes10.dex */
class CalleeHandler {
    /* JADX INFO: renamed from: a */
    static Handler m27492a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
