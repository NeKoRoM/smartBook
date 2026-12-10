package com.google.firebase.remoteconfig;

/* JADX INFO: loaded from: classes8.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {

    /* JADX INFO: renamed from: c */
    private final int f91864c;

    public FirebaseRemoteConfigServerException(int i3, String str) {
        super(str);
        this.f91864c = i3;
    }

    public FirebaseRemoteConfigServerException(int i3, String str, FirebaseRemoteConfigException.Code code) {
        super(str, code);
        this.f91864c = i3;
    }

    public FirebaseRemoteConfigServerException(int i3, String str, Throwable th) {
        super(str, th);
        this.f91864c = i3;
    }

    public FirebaseRemoteConfigServerException(String str, FirebaseRemoteConfigException.Code code) {
        super(str, code);
        this.f91864c = -1;
    }

    /* JADX INFO: renamed from: a */
    public int m86420a() {
        return this.f91864c;
    }
}
