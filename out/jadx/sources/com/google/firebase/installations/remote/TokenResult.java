package com.google.firebase.installations.remote;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class TokenResult {

    /* JADX INFO: loaded from: classes4.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract TokenResult mo85186a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo85187b(ResponseCode responseCode);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo85188c(String str);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo85189d(long j3);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    /* JADX INFO: renamed from: a */
    public static Builder m85217a() {
        return new AutoValue_TokenResult.Builder().mo85189d(0L);
    }

    /* JADX INFO: renamed from: b */
    public abstract ResponseCode mo85183b();

    /* JADX INFO: renamed from: c */
    public abstract String mo85184c();

    /* JADX INFO: renamed from: d */
    public abstract long mo85185d();
}
