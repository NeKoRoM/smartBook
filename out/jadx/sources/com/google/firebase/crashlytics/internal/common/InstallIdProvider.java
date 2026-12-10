package com.google.firebase.crashlytics.internal.common;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
public interface InstallIdProvider {

    /* JADX INFO: loaded from: classes11.dex */
    @AutoValue
    public static abstract class InstallIds {
        /* JADX INFO: renamed from: a */
        static InstallIds m82951a(String str, FirebaseInstallationId firebaseInstallationId) {
            return new AutoValue_InstallIdProvider_InstallIds(str, firebaseInstallationId.getFid(), firebaseInstallationId.getAuthToken());
        }

        /* JADX INFO: renamed from: b */
        public static InstallIds m82952b(String str) {
            return new AutoValue_InstallIdProvider_InstallIds(str, null, null);
        }

        /* JADX INFO: renamed from: c */
        public abstract String mo82729c();

        /* JADX INFO: renamed from: d */
        public abstract String mo82730d();

        /* JADX INFO: renamed from: e */
        public abstract String mo82731e();
    }

    /* JADX INFO: renamed from: a */
    InstallIds mo82944a();
}
