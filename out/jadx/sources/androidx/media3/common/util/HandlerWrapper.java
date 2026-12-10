package androidx.media3.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public interface HandlerWrapper {

    /* JADX INFO: loaded from: classes3.dex */
    public interface Message {
        /* JADX INFO: renamed from: a */
        void mo32741a();
    }

    /* JADX INFO: renamed from: a */
    boolean mo32738a(int i3, int i4);

    /* JADX INFO: renamed from: b */
    boolean mo32739b(int i3);

    /* JADX INFO: renamed from: c */
    boolean mo32740c(Message message);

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
