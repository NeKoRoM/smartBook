package com.google.firebase.installations;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes11.dex */
@AutoValue
public abstract class InstallationTokenResult {

    /* JADX INFO: loaded from: classes7.dex */
    @AutoValue.Builder
    public static abstract class Builder {
        /* JADX INFO: renamed from: a */
        public abstract InstallationTokenResult mo85075a();

        /* JADX INFO: renamed from: b */
        public abstract Builder mo85076b(String str);

        /* JADX INFO: renamed from: c */
        public abstract Builder mo85077c(long j3);

        /* JADX INFO: renamed from: d */
        public abstract Builder mo85078d(long j3);
    }

    /* JADX INFO: renamed from: a */
    public static Builder m85117a() {
        return new AutoValue_InstallationTokenResult.Builder();
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo85072b();

    /* JADX INFO: renamed from: c */
    public abstract long mo85073c();

    /* JADX INFO: renamed from: d */
    public abstract long mo85074d();
}
