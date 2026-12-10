package com.google.android.exoplayer2.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public interface HandlerWrapper {

    public interface Message {
        /* JADX INFO: renamed from: a */
        void mo73722a();
    }

    /* JADX INFO: renamed from: a */
    boolean mo73719a(int i3, int i4);

    /* JADX INFO: renamed from: b */
    boolean mo73720b(int i3);

    /* JADX INFO: renamed from: c */
    boolean mo73721c(Message message);

    Looper getLooper();

    Message obtainMessage(int i3);

    Message obtainMessage(int i3, int i4, int i5);

    Message obtainMessage(int i3, int i4, int i5, Object obj);

    Message obtainMessage(int i3, Object obj);

    boolean post(Runnable runnable);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i3);

    boolean sendEmptyMessage(int i3);

    boolean sendEmptyMessageAtTime(int i3, long j3);
}
