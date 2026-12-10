package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes2.dex */
class AsyncPoster implements Runnable {

    /* JADX INFO: renamed from: a */
    private final PendingPostQueue f122529a = new PendingPostQueue();

    /* JADX INFO: renamed from: b */
    private final EventBus f122530b;

    AsyncPoster(EventBus eventBus) {
        this.f122530b = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        this.f122529a.m111819a(PendingPost.m111815a(subscription, obj));
        EventBus.f122534a.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostM111817a = this.f122529a.m111817a();
        if (pendingPostM111817a == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f122530b.m111813a(pendingPostM111817a);
    }
}
