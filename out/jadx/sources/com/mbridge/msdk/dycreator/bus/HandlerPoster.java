package com.mbridge.msdk.dycreator.bus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
final class HandlerPoster extends Handler {

    /* JADX INFO: renamed from: a */
    private final PendingPostQueue f122554a;

    /* JADX INFO: renamed from: b */
    private final int f122555b;

    /* JADX INFO: renamed from: c */
    private final EventBus f122556c;

    /* JADX INFO: renamed from: d */
    private boolean f122557d;

    HandlerPoster(EventBus eventBus, Looper looper, int i3) {
        super(looper);
        this.f122556c = eventBus;
        this.f122555b = i3;
        this.f122554a = new PendingPostQueue();
    }

    /* JADX INFO: renamed from: a */
    final void m111814a(Subscription subscription, Object obj) {
        PendingPost pendingPostM111815a = PendingPost.m111815a(subscription, obj);
        synchronized (this) {
            try {
                this.f122554a.m111819a(pendingPostM111815a);
                if (!this.f122557d) {
                    this.f122557d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost pendingPostM111817a = this.f122554a.m111817a();
                if (pendingPostM111817a == null) {
                    synchronized (this) {
                        pendingPostM111817a = this.f122554a.m111817a();
                        if (pendingPostM111817a == null) {
                            this.f122557d = false;
                            return;
                        }
                    }
                }
                this.f122556c.m111813a(pendingPostM111817a);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f122555b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f122557d = true;
        } catch (Throwable th) {
            this.f122557d = false;
            throw th;
        }
    }
}
