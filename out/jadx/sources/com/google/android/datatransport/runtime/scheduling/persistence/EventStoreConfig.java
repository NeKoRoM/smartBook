package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes10.dex */
@AutoValue
abstract class EventStoreConfig {

    /* JADX INFO: renamed from: a */
    static final EventStoreConfig f73233a = m67014a().mo66998f(10485760).mo66996d(200).mo66994b(10000).mo66995c(604800000).mo66997e(81920).mo66993a();

    @AutoValue.Builder
    static abstract class Builder {
        Builder() {
        }

        /* JADX INFO: renamed from: a */
        abstract EventStoreConfig mo66993a();

        /* JADX INFO: renamed from: b */
        abstract Builder mo66994b(int i3);

        /* JADX INFO: renamed from: c */
        abstract Builder mo66995c(long j3);

        /* JADX INFO: renamed from: d */
        abstract Builder mo66996d(int i3);

        /* JADX INFO: renamed from: e */
        abstract Builder mo66997e(int i3);

        /* JADX INFO: renamed from: f */
        abstract Builder mo66998f(long j3);
    }

    EventStoreConfig() {
    }

    /* JADX INFO: renamed from: a */
    static Builder m67014a() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    /* JADX INFO: renamed from: b */
    abstract int mo66988b();

    /* JADX INFO: renamed from: c */
    abstract long mo66989c();

    /* JADX INFO: renamed from: d */
    abstract int mo66990d();

    /* JADX INFO: renamed from: e */
    abstract int mo66991e();

    /* JADX INFO: renamed from: f */
    abstract long mo66992f();
}
