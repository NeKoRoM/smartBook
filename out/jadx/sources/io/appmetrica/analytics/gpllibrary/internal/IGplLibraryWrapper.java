package io.appmetrica.analytics.gpllibrary.internal;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface IGplLibraryWrapper {
    void startLocationUpdates(@NonNull GplLibraryWrapper.Priority priority) throws Throwable;

    void stopLocationUpdates() throws Throwable;

    void updateLastKnownLocation() throws Throwable;
}
