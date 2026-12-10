package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
final class xw1 implements eb0 {

    /* JADX INFO: renamed from: b */
    @GuardedBy
    private static final ArrayList f161085b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    private final Handler f161086a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xw1$a */
    /* JADX INFO: loaded from: classes6.dex */
    private static final class C22790a implements eb0.InterfaceC21532a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private Message f161087a;

        private C22790a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m142883b() {
            this.f161087a = null;
            ArrayList arrayList = xw1.f161085b;
            synchronized (arrayList) {
                try {
                    if (arrayList.size() < 50) {
                        arrayList.add(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.eb0.InterfaceC21532a
        /* JADX INFO: renamed from: a */
        public final void mo135748a() {
            Message message = this.f161087a;
            message.getClass();
            message.sendToTarget();
            m142883b();
        }
    }

    public xw1(Handler handler) {
        this.f161086a = handler;
    }

    /* JADX INFO: renamed from: d */
    private static C22790a m142880d() {
        C22790a c22790a;
        ArrayList arrayList = f161085b;
        synchronized (arrayList) {
            try {
                c22790a = arrayList.isEmpty() ? new C22790a() : (C22790a) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c22790a;
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final eb0.InterfaceC21532a mo135738a(int i3, int i4) {
        C22790a c22790aM142880d = m142880d();
        c22790aM142880d.f161087a = this.f161086a.obtainMessage(1, i3, i4);
        return c22790aM142880d;
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final eb0.InterfaceC21532a mo135739a(int i3, @Nullable Object obj) {
        C22790a c22790aM142880d = m142880d();
        c22790aM142880d.f161087a = this.f161086a.obtainMessage(i3, obj);
        return c22790aM142880d;
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final void mo135740a() {
        this.f161086a.removeCallbacksAndMessages(null);
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final boolean mo135741a(int i3) {
        return this.f161086a.sendEmptyMessage(i3);
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final boolean mo135742a(long j3) {
        return this.f161086a.sendEmptyMessageAtTime(2, j3);
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final boolean mo135743a(eb0.InterfaceC21532a interfaceC21532a) {
        C22790a c22790a = (C22790a) interfaceC21532a;
        Handler handler = this.f161086a;
        Message message = c22790a.f161087a;
        message.getClass();
        boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        c22790a.m142883b();
        return zSendMessageAtFrontOfQueue;
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: a */
    public final boolean mo135744a(Runnable runnable) {
        return this.f161086a.post(runnable);
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: b */
    public final eb0.InterfaceC21532a mo135745b(int i3) {
        C22790a c22790aM142880d = m142880d();
        c22790aM142880d.f161087a = this.f161086a.obtainMessage(i3);
        return c22790aM142880d;
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: b */
    public final boolean mo135746b() {
        return this.f161086a.hasMessages(0);
    }

    @Override // com.yandex.mobile.ads.impl.eb0
    /* JADX INFO: renamed from: c */
    public final void mo135747c() {
        this.f161086a.removeMessages(2);
    }
}
