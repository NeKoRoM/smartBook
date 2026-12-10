package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes13.dex */
public class FirebaseRemoteConfigFetchThrottledException extends FirebaseRemoteConfigException {

    /* JADX INFO: renamed from: c */
    private final long f91863c;

    public FirebaseRemoteConfigFetchThrottledException(long j3) {
        this("Fetch was throttled.", j3);
    }

    public FirebaseRemoteConfigFetchThrottledException(String str, long j3) {
        super(str);
        this.f91863c = j3;
    }
}
