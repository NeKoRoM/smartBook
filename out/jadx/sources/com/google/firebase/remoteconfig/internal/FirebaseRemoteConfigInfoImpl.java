package com.google.firebase.remoteconfig.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;

/* JADX INFO: loaded from: classes3.dex */
public class FirebaseRemoteConfigInfoImpl implements FirebaseRemoteConfigInfo {

    /* JADX INFO: renamed from: a */
    private final long f92006a;

    /* JADX INFO: renamed from: b */
    private final int f92007b;

    /* JADX INFO: renamed from: c */
    private final FirebaseRemoteConfigSettings f92008c;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private long f92009a;

        /* JADX INFO: renamed from: b */
        private int f92010b;

        /* JADX INFO: renamed from: c */
        private FirebaseRemoteConfigSettings f92011c;

        private Builder() {
        }

        /* JADX INFO: renamed from: a */
        public FirebaseRemoteConfigInfoImpl m86625a() {
            return new FirebaseRemoteConfigInfoImpl(this.f92009a, this.f92010b, this.f92011c);
        }

        /* JADX INFO: renamed from: b */
        Builder m86626b(FirebaseRemoteConfigSettings firebaseRemoteConfigSettings) {
            this.f92011c = firebaseRemoteConfigSettings;
            return this;
        }

        /* JADX INFO: renamed from: c */
        Builder m86627c(int i3) {
            this.f92010b = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m86628d(long j3) {
            this.f92009a = j3;
            return this;
        }
    }

    private FirebaseRemoteConfigInfoImpl(long j3, int i3, FirebaseRemoteConfigSettings firebaseRemoteConfigSettings) {
        this.f92006a = j3;
        this.f92007b = i3;
        this.f92008c = firebaseRemoteConfigSettings;
    }

    /* JADX INFO: renamed from: b */
    static Builder m86624b() {
        return new Builder();
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo
    /* JADX INFO: renamed from: a */
    public int mo86419a() {
        return this.f92007b;
    }
}
