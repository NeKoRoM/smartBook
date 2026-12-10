package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public interface Clock {

    /* JADX INFO: renamed from: a */
    public static final Clock f39840a = new SystemClock();

    /* JADX INFO: renamed from: a */
    void mo32670a();

    HandlerWrapper createHandler(Looper looper, Handler.Callback callback);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();

    long uptimeMillis();
}
