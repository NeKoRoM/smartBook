package com.google.firebase.perf.util;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes10.dex */
public enum StorageUnit {
    TERABYTES(1099511627776L) { // from class: com.google.firebase.perf.util.StorageUnit.1
    },
    GIGABYTES(1073741824) { // from class: com.google.firebase.perf.util.StorageUnit.2
    },
    MEGABYTES(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) { // from class: com.google.firebase.perf.util.StorageUnit.3
    },
    KILOBYTES(1024) { // from class: com.google.firebase.perf.util.StorageUnit.4
    },
    BYTES(1) { // from class: com.google.firebase.perf.util.StorageUnit.5
    };


    /* JADX INFO: renamed from: b */
    long f91718b;

    StorageUnit(long j3) {
        this.f91718b = j3;
    }

    /* JADX INFO: renamed from: b */
    public long m86082b(long j3) {
        return (j3 * this.f91718b) / KILOBYTES.f91718b;
    }
}
