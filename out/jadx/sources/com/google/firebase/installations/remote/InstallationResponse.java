package com.google.firebase.installations.remote;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes10.dex */
@AutoValue
public abstract class InstallationResponse {

    /* JADX INFO: loaded from: classes.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract InstallationResponse mo85177a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo85178b(TokenResult tokenResult);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo85179c(String str);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo85180d(String str);

        /* JADX INFO: renamed from: e */
        public abstract Builder mo85181e(ResponseCode responseCode);

        /* JADX INFO: renamed from: f */
        public abstract Builder mo85182f(String str);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum ResponseCode {
        OK,
        BAD_CONFIG
    }

    /* JADX INFO: renamed from: a */
    public static Builder m85209a() {
        return new AutoValue_InstallationResponse.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract TokenResult mo85172b();

    /* JADX INFO: renamed from: c */
    public abstract String mo85173c();

    /* JADX INFO: renamed from: d */
    public abstract String mo85174d();

    /* JADX INFO: renamed from: e */
    public abstract ResponseCode mo85175e();

    /* JADX INFO: renamed from: f */
    public abstract String mo85176f();
}
