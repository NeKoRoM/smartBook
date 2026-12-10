package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes6.dex */
@AutoValue
public abstract class PersistedEvent {
    /* JADX INFO: renamed from: a */
    public static PersistedEvent m67034a(long j3, TransportContext transportContext, EventInternal eventInternal) {
        return new AutoValue_PersistedEvent(j3, transportContext, eventInternal);
    }

    /* JADX INFO: renamed from: b */
    public abstract EventInternal mo66999b();

    /* JADX INFO: renamed from: c */
    public abstract long mo67000c();

    /* JADX INFO: renamed from: d */
    public abstract TransportContext mo67001d();
}
