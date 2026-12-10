package com.google.android.datatransport.runtime.backends;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class BackendResponse {

    /* JADX INFO: loaded from: classes14.dex */
    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* JADX INFO: renamed from: a */
    public static BackendResponse m66839a() {
        return new AutoValue_BackendResponse(Status.FATAL_ERROR, -1L);
    }

    /* JADX INFO: renamed from: d */
    public static BackendResponse m66840d() {
        return new AutoValue_BackendResponse(Status.INVALID_PAYLOAD, -1L);
    }

    /* JADX INFO: renamed from: e */
    public static BackendResponse m66841e(long j3) {
        return new AutoValue_BackendResponse(Status.OK, j3);
    }

    /* JADX INFO: renamed from: f */
    public static BackendResponse m66842f() {
        return new AutoValue_BackendResponse(Status.TRANSIENT_ERROR, -1L);
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo66832b();

    /* JADX INFO: renamed from: c */
    public abstract Status mo66833c();
}
