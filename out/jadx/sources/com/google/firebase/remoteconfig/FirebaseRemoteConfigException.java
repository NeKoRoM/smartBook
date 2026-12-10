package com.google.firebase.remoteconfig;

import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes14.dex */
public class FirebaseRemoteConfigException extends FirebaseException {

    /* JADX INFO: renamed from: b */
    private final Code f91855b;

    /* JADX INFO: loaded from: classes5.dex */
    public enum Code {
        UNKNOWN(0),
        CONFIG_UPDATE_STREAM_ERROR(1),
        CONFIG_UPDATE_MESSAGE_INVALID(2),
        CONFIG_UPDATE_NOT_FETCHED(3),
        CONFIG_UPDATE_UNAVAILABLE(4);


        /* JADX INFO: renamed from: b */
        private final int f91862b;

        Code(int i3) {
            this.f91862b = i3;
        }
    }

    public FirebaseRemoteConfigException(String str) {
        super(str);
        this.f91855b = Code.UNKNOWN;
    }

    public FirebaseRemoteConfigException(String str, Code code) {
        super(str);
        this.f91855b = code;
    }

    public FirebaseRemoteConfigException(String str, Throwable th) {
        super(str, th);
        this.f91855b = Code.UNKNOWN;
    }

    public FirebaseRemoteConfigException(String str, Throwable th, Code code) {
        super(str, th);
        this.f91855b = code;
    }
}
