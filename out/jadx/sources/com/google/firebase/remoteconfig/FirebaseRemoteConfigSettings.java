package com.google.firebase.remoteconfig;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;

/* JADX INFO: loaded from: classes6.dex */
public class FirebaseRemoteConfigSettings {

    /* JADX INFO: renamed from: a */
    private final long f91865a;

    /* JADX INFO: renamed from: b */
    private final long f91866b;

    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private long f91867a = 60;

        /* JADX INFO: renamed from: b */
        private long f91868b = ConfigFetchHandler.f91927j;

        /* JADX INFO: renamed from: c */
        public FirebaseRemoteConfigSettings m86423c() {
            return new FirebaseRemoteConfigSettings(this);
        }

        /* JADX INFO: renamed from: d */
        public Builder m86424d(long j3) {
            if (j3 < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j3)));
            }
            this.f91867a = j3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m86425e(long j3) {
            if (j3 >= 0) {
                this.f91868b = j3;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j3 + " is an invalid argument");
        }
    }

    private FirebaseRemoteConfigSettings(Builder builder) {
        this.f91865a = builder.f91867a;
        this.f91866b = builder.f91868b;
    }
}
