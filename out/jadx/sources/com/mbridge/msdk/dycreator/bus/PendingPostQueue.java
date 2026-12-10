package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes6.dex */
final class PendingPostQueue {

    /* JADX INFO: renamed from: a */
    private PendingPost f122562a;

    /* JADX INFO: renamed from: b */
    private PendingPost f122563b;

    PendingPostQueue() {
    }

    /* JADX INFO: renamed from: a */
    final synchronized PendingPost m111817a() {
        PendingPost pendingPost;
        pendingPost = this.f122562a;
        if (pendingPost != null) {
            PendingPost pendingPost2 = pendingPost.f122561c;
            this.f122562a = pendingPost2;
            if (pendingPost2 == null) {
                this.f122563b = null;
            }
        }
        return pendingPost;
    }

    /* JADX INFO: renamed from: a */
    final synchronized PendingPost m111818a(int i3) throws InterruptedException {
        try {
            if (this.f122562a == null) {
                wait(i3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m111817a();
    }

    /* JADX INFO: renamed from: a */
    final synchronized void m111819a(PendingPost pendingPost) {
        try {
            if (pendingPost == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            PendingPost pendingPost2 = this.f122563b;
            if (pendingPost2 != null) {
                pendingPost2.f122561c = pendingPost;
                this.f122563b = pendingPost;
            } else {
                if (this.f122562a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f122563b = pendingPost;
                this.f122562a = pendingPost;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
