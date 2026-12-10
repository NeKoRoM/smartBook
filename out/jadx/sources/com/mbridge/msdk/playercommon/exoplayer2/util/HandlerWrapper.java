package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes13.dex */
public interface HandlerWrapper {
    Looper getLooper();

    Message obtainMessage(int i3);

    Message obtainMessage(int i3, int i4, int i5);

    Message obtainMessage(int i3, int i4, int i5, Object obj);

    Message obtainMessage(int i3, Object obj);

    boolean post(Runnable runnable);

    boolean postDelayed(Runnable runnable, long j3);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i3);

    boolean sendEmptyMessage(int i3);

    boolean sendEmptyMessageAtTime(int i3, long j3);
}
