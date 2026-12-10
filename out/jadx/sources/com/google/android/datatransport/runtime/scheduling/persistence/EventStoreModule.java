package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.Module;

/* JADX INFO: loaded from: classes7.dex */
@Module
public abstract class EventStoreModule {
    /* JADX INFO: renamed from: a */
    static String m67015a() {
        return "com.google.android.datatransport.events";
    }

    /* JADX INFO: renamed from: b */
    static String m67016b(Context context) {
        return context.getPackageName();
    }

    /* JADX INFO: renamed from: c */
    static int m67017c() {
        return SchemaManager.f73252f;
    }

    /* JADX INFO: renamed from: d */
    static EventStoreConfig m67018d() {
        return EventStoreConfig.f73233a;
    }
}
