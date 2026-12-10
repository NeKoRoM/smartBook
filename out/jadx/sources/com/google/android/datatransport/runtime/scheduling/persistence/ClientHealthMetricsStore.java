package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;

/* JADX INFO: loaded from: classes14.dex */
public interface ClientHealthMetricsStore {
    /* JADX INFO: renamed from: a */
    void mo67002a();

    /* JADX INFO: renamed from: b */
    ClientMetrics mo67003b();

    /* JADX INFO: renamed from: c */
    void mo67004c(long j3, LogEventDropped.Reason reason, String str);
}
