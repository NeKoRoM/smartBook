package com.applovin.impl;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.wl */
/* JADX INFO: loaded from: classes3.dex */
final class C5247wl implements InterfaceC4467ia {

    /* JADX INFO: renamed from: b */
    private static final List f60106b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    private final Handler f60107a;

    /* JADX INFO: renamed from: com.applovin.impl.wl$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class b implements InterfaceC4467ia.a {

        /* JADX INFO: renamed from: a */
        private Message f60108a;

        /* JADX INFO: renamed from: b */
        private C5247wl f60109b;

        private b() {
        }

        /* JADX INFO: renamed from: b */
        private void m53532b() {
            this.f60108a = null;
            this.f60109b = null;
            C5247wl.m53531b(this);
        }

        /* JADX INFO: renamed from: a */
        public b m53533a(Message message, C5247wl c5247wl) {
            this.f60108a = message;
            this.f60109b = c5247wl;
            return this;
        }

        @Override // com.applovin.impl.InterfaceC4467ia.a
        /* JADX INFO: renamed from: a */
        public void mo48766a() {
            ((Message) AbstractC4198b1.m46363a(this.f60108a)).sendToTarget();
            m53532b();
        }

        /* JADX INFO: renamed from: a */
        public boolean m53534a(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) AbstractC4198b1.m46363a(this.f60108a));
            m53532b();
            return zSendMessageAtFrontOfQueue;
        }
    }

    public C5247wl(Handler handler) {
        this.f60107a = handler;
    }

    /* JADX INFO: renamed from: a */
    private static b m53529a() {
        b bVar;
        List list = f60106b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : (b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m53531b(b bVar) {
        List list = f60106b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public InterfaceC4467ia.a mo48755a(int i3, int i4, int i5) {
        return m53529a().m53533a(this.f60107a.obtainMessage(i3, i4, i5), this);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public InterfaceC4467ia.a mo48756a(int i3, int i4, int i5, Object obj) {
        return m53529a().m53533a(this.f60107a.obtainMessage(i3, i4, i5, obj), this);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public InterfaceC4467ia.a mo48757a(int i3, Object obj) {
        return m53529a().m53533a(this.f60107a.obtainMessage(i3, obj), this);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public void mo48758a(Object obj) {
        this.f60107a.removeCallbacksAndMessages(obj);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public boolean mo48759a(int i3) {
        return this.f60107a.hasMessages(i3);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public boolean mo48760a(int i3, long j3) {
        return this.f60107a.sendEmptyMessageAtTime(i3, j3);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public boolean mo48761a(InterfaceC4467ia.a aVar) {
        return ((b) aVar).m53534a(this.f60107a);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: a */
    public boolean mo48762a(Runnable runnable) {
        return this.f60107a.post(runnable);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: b */
    public void mo48763b(int i3) {
        this.f60107a.removeMessages(i3);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: c */
    public boolean mo48764c(int i3) {
        return this.f60107a.sendEmptyMessage(i3);
    }

    @Override // com.applovin.impl.InterfaceC4467ia
    /* JADX INFO: renamed from: d */
    public InterfaceC4467ia.a mo48765d(int i3) {
        return m53529a().m53533a(this.f60107a.obtainMessage(i3), this);
    }
}
