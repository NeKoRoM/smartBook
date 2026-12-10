package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
final class TopicsStore {

    /* JADX INFO: renamed from: d */
    private static WeakReference f91236d;

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f91237a;

    /* JADX INFO: renamed from: b */
    private SharedPreferencesQueue f91238b;

    /* JADX INFO: renamed from: c */
    private final Executor f91239c;

    private TopicsStore(SharedPreferences sharedPreferences, Executor executor) {
        this.f91239c = executor;
        this.f91237a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized TopicsStore m85495a(Context context, Executor executor) {
        TopicsStore topicsStore;
        try {
            WeakReference weakReference = f91236d;
            topicsStore = weakReference != null ? (TopicsStore) weakReference.get() : null;
            if (topicsStore == null) {
                topicsStore = new TopicsStore(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                topicsStore.m85496c();
                f91236d = new WeakReference(topicsStore);
            }
        } catch (Throwable th) {
            throw th;
        }
        return topicsStore;
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m85496c() {
        this.f91238b = SharedPreferencesQueue.m85468c(this.f91237a, "topic_operation_queue", StringUtils.COMMA, this.f91239c);
    }

    /* JADX INFO: renamed from: b */
    synchronized TopicOperation m85497b() {
        return TopicOperation.m85490a(this.f91238b.m85472e());
    }

    /* JADX INFO: renamed from: d */
    synchronized boolean m85498d(TopicOperation topicOperation) {
        return this.f91238b.m85473f(topicOperation.m85494e());
    }
}
