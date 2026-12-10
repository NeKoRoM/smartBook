package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

/* JADX INFO: loaded from: classes8.dex */
final class BackgroundPoster implements Runnable {

    /* JADX INFO: renamed from: a */
    private final PendingPostQueue f122531a = new PendingPostQueue();

    /* JADX INFO: renamed from: b */
    private volatile boolean f122532b;

    /* JADX INFO: renamed from: c */
    private final EventBus f122533c;

    BackgroundPoster(EventBus eventBus) {
        this.f122533c = eventBus;
    }

    public final void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostM111815a = PendingPost.m111815a(subscription, obj);
        synchronized (this) {
            try {
                this.f122531a.m111819a(pendingPostM111815a);
                if (!this.f122532b) {
                    this.f122532b = true;
                    EventBus.f122534a.execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                try {
                    PendingPost pendingPostM111818a = this.f122531a.m111818a(1000);
                    if (pendingPostM111818a == null) {
                        synchronized (this) {
                            pendingPostM111818a = this.f122531a.m111817a();
                            if (pendingPostM111818a == null) {
                                this.f122532b = false;
                                this.f122532b = false;
                                return;
                            }
                        }
                    }
                    this.f122533c.m111813a(pendingPostM111818a);
                } catch (InterruptedException e3) {
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e3);
                    this.f122532b = false;
                    return;
                }
            } catch (Throwable th) {
                this.f122532b = false;
                throw th;
            }
        }
    }
}
