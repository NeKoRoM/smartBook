package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class SystemHandlerWrapper implements HandlerWrapper {

    /* JADX INFO: renamed from: b */
    private static final List f80605b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    private final Handler f80606a;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class SystemMessage implements HandlerWrapper.Message {

        /* JADX INFO: renamed from: a */
        private Message f80607a;

        /* JADX INFO: renamed from: b */
        private SystemHandlerWrapper f80608b;

        private SystemMessage() {
        }

        /* JADX INFO: renamed from: b */
        private void m73922b() {
            this.f80607a = null;
            this.f80608b = null;
            SystemHandlerWrapper.m73921f(this);
        }

        @Override // com.google.android.exoplayer2.util.HandlerWrapper.Message
        /* JADX INFO: renamed from: a */
        public void mo73722a() {
            ((Message) Assertions.m73586e(this.f80607a)).sendToTarget();
            m73922b();
        }

        /* JADX INFO: renamed from: c */
        public boolean m73923c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) Assertions.m73586e(this.f80607a));
            m73922b();
            return zSendMessageAtFrontOfQueue;
        }

        /* JADX INFO: renamed from: d */
        public SystemMessage m73924d(Message message, SystemHandlerWrapper systemHandlerWrapper) {
            this.f80607a = message;
            this.f80608b = systemHandlerWrapper;
            return this;
        }
    }

    public SystemHandlerWrapper(Handler handler) {
        this.f80606a = handler;
    }

    /* JADX INFO: renamed from: e */
    private static SystemMessage m73920e() {
        SystemMessage systemMessage;
        List list = f80605b;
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
    public static void m73921f(SystemMessage systemMessage) {
        List list = f80605b;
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

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* JADX INFO: renamed from: a */
    public boolean mo73719a(int i3, int i4) {
        return this.f80606a.sendEmptyMessageDelayed(i3, i4);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* JADX INFO: renamed from: b */
    public boolean mo73720b(int i3) {
        return this.f80606a.hasMessages(i3);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* JADX INFO: renamed from: c */
    public boolean mo73721c(HandlerWrapper.Message message) {
        return ((SystemMessage) message).m73923c(this.f80606a);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public Looper getLooper() {
        return this.f80606a.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3) {
        return m73920e().m73924d(this.f80606a.obtainMessage(i3), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3, int i4, int i5) {
        return m73920e().m73924d(this.f80606a.obtainMessage(i3, i4, i5), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3, int i4, int i5, Object obj) {
        return m73920e().m73924d(this.f80606a.obtainMessage(i3, i4, i5, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int i3, Object obj) {
        return m73920e().m73924d(this.f80606a.obtainMessage(i3, obj), this);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean post(Runnable runnable) {
        return this.f80606a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public void removeCallbacksAndMessages(Object obj) {
        this.f80606a.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public void removeMessages(int i3) {
        this.f80606a.removeMessages(i3);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessage(int i3) {
        return this.f80606a.sendEmptyMessage(i3);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    public boolean sendEmptyMessageAtTime(int i3, long j3) {
        return this.f80606a.sendEmptyMessageAtTime(i3, j3);
    }
}
