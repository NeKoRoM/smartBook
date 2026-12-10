package com.mbridge.msdk.dycreator.bus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
final class PendingPost {

    /* JADX INFO: renamed from: d */
    private static final List<PendingPost> f122558d = new ArrayList();

    /* JADX INFO: renamed from: a */
    Object f122559a;

    /* JADX INFO: renamed from: b */
    Subscription f122560b;

    /* JADX INFO: renamed from: c */
    PendingPost f122561c;

    private PendingPost(Object obj, Subscription subscription) {
        this.f122559a = obj;
        this.f122560b = subscription;
    }

    /* JADX INFO: renamed from: a */
    static PendingPost m111815a(Subscription subscription, Object obj) {
        List<PendingPost> list = f122558d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new PendingPost(obj, subscription);
                }
                PendingPost pendingPostRemove = list.remove(size - 1);
                pendingPostRemove.f122559a = obj;
                pendingPostRemove.f122560b = subscription;
                pendingPostRemove.f122561c = null;
                return pendingPostRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static void m111816a(PendingPost pendingPost) {
        pendingPost.f122559a = null;
        pendingPost.f122560b = null;
        pendingPost.f122561c = null;
        List<PendingPost> list = f122558d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(pendingPost);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
