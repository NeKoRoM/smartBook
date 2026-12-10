package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes6.dex */
@AutoValue
public abstract class ClientInfo {

    /* JADX INFO: loaded from: classes.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract ClientInfo mo66658a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo66659b(AndroidClientInfo androidClientInfo);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo66660c(ClientType clientType);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public enum ClientType {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: b */
        private final int f72895b;

        ClientType(int i3) {
            this.f72895b = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Builder m66719a() {
        return new AutoValue_ClientInfo.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract AndroidClientInfo mo66656b();

    /* JADX INFO: renamed from: c */
    public abstract ClientType mo66657c();
}
