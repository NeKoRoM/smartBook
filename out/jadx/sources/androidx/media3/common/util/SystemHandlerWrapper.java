package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class SystemHandlerWrapper implements HandlerWrapper {

    /* JADX INFO: renamed from: b */
    private static final List f39931b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    private final Handler f39932a;

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SystemMessage implements HandlerWrapper.Message {

        /* JADX INFO: renamed from: a */
        private Message f39933a;

        /* JADX INFO: renamed from: b */
        private SystemHandlerWrapper f39934b;

        private SystemMessage() {
        }

        /* JADX INFO: renamed from: b */
        private void m32887b() {
            this.f39933a = null;
            this.f39934b = null;
            SystemHandlerWrapper.m32886f(this);
        }

        @Override // androidx.media3.common.util.HandlerWrapper.Message
        /* JADX INFO: renamed from: a */
        public void mo32741a() {
            ((Message) Assertions.m32644e(this.f39933a)).sendToTarget();
            m32887b();
        }

        /* JADX INFO: renamed from: c */
        public boolean m32888c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) Assertions.m32644e(this.f39933a));
            m32887b();
            return zSendMessageAtFrontOfQueue;
        }

        /* JADX INFO: renamed from: d */
        public SystemMessage m32889d(Message message, SystemHandlerWrapper systemHandlerWrapper) {
            this.f39933a = message;
            this.f39934b = systemHandlerWrapper;
            return this;
        }
    }

    public SystemHandlerWrapper(Handler handler) {
        this.f39932a = handler;
    }

    /* JADX INFO: renamed from: e */
    private static SystemMessage m32885e() {
        SystemMessage systemMessage;
        List list = f39931b;
        synchronized (list) {
            try {
                systemMessage = list.isEmpty() ? new SystemMessage() : (SystemMessage) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return systemMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static void m32886f(SystemMessage systemMessage) {
        List list = f39931b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(systemMessage);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    /* JADX INFO: renamed from: a */
    public boolean mo32738a(int i3, int i4) {
        return this.f39932a.sendEmptyMessageDelayed(i3, i4);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    /* JADX INFO: renamed from: b */
    public boolean mo32739b(int i3) {
        return this.f39932a.hasMessages(i3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    /* JADX INFO: renamed from: c */
    public boolean mo32740c(HandlerWrapper.Message message) {
        return ((SystemMessage) message).m32888c(this.f39932a);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public Looper getLooper() {
        return this.f39932a.getLooper();
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3) {
        return m32885e().m32889d(this.f39932a.obtainMessage(i3), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3, int i4, int i5) {
        return m32885e().m32889d(this.f39932a.obtainMessage(i3, i4, i5), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3, int i4, int i5, Object obj) {
        return m32885e().m32889d(this.f39932a.obtainMessage(i3, i4, i5, obj), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3, Object obj) {
        return m32885e().m32889d(this.f39932a.obtainMessage(i3, obj), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean post(Runnable runnable) {
        return this.f39932a.post(runnable);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public void removeCallbacksAndMessages(Object obj) {
        this.f39932a.removeCallbacksAndMessages(obj);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public void removeMessages(int i3) {
        this.f39932a.removeMessages(i3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean sendEmptyMessage(int i3) {
        return this.f39932a.sendEmptyMessage(i3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean sendEmptyMessageAtTime(int i3, long j3) {
        return this.f39932a.sendEmptyMessageAtTime(i3, j3);
    }
}
