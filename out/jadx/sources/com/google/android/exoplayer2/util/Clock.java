package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface Clock {

    /* JADX INFO: renamed from: a */
    public static final Clock f80427a = new SystemClock();

    /* JADX INFO: renamed from: a */
    void mo73612a();

    HandlerWrapper createHandler(Looper looper, Handler.Callback callback);

    long elapsedRealtime();

    long uptimeMillis();
}
