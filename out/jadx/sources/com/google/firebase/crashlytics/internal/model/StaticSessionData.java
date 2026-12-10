package com.google.firebase.crashlytics.internal.model;

import com.google.auto.value.AutoValue;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;

/* JADX INFO: loaded from: classes12.dex */
@AutoValue
public abstract class StaticSessionData {

    /* JADX INFO: loaded from: classes10.dex */
    @AutoValue
    public static abstract class AppData {
        /* JADX INFO: renamed from: b */
        public static AppData m83495b(String str, String str2, String str3, String str4, int i3, DevelopmentPlatformProvider developmentPlatformProvider) {
            return new AutoValue_StaticSessionData_AppData(str, str2, str3, str4, i3, developmentPlatformProvider);
        }

        /* JADX INFO: renamed from: a */
        public abstract String mo83435a();

        /* JADX INFO: renamed from: c */
        public abstract int mo83436c();

        /* JADX INFO: renamed from: d */
        public abstract DevelopmentPlatformProvider mo83437d();

        /* JADX INFO: renamed from: e */
        public abstract String mo83438e();

        /* JADX INFO: renamed from: f */
        public abstract String mo83439f();

        /* JADX INFO: renamed from: g */
        public abstract String mo83440g();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @AutoValue
    public static abstract class DeviceData {
        /* JADX INFO: renamed from: c */
        public static DeviceData m83496c(int i3, String str, int i4, long j3, long j4, boolean z2, int i5, String str2, String str3) {
            return new AutoValue_StaticSessionData_DeviceData(i3, str, i4, j3, j4, z2, i5, str2, str3);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo83441a();

        /* JADX INFO: renamed from: b */
        public abstract int mo83442b();

        /* JADX INFO: renamed from: d */
        public abstract long mo83443d();

        /* JADX INFO: renamed from: e */
        public abstract boolean mo83444e();

        /* JADX INFO: renamed from: f */
        public abstract String mo83445f();

        /* JADX INFO: renamed from: g */
        public abstract String mo83446g();

        /* JADX INFO: renamed from: h */
        public abstract String mo83447h();

        /* JADX INFO: renamed from: i */
        public abstract int mo83448i();

        /* JADX INFO: renamed from: j */
        public abstract long mo83449j();
    }

    /* JADX INFO: loaded from: classes14.dex */
    @AutoValue
    public static abstract class OsData {
        /* JADX INFO: renamed from: a */
        public static OsData m83497a(String str, String str2, boolean z2) {
            return new AutoValue_StaticSessionData_OsData(str, str2, z2);
        }

        /* JADX INFO: renamed from: b */
        public abstract boolean mo83450b();

        /* JADX INFO: renamed from: c */
        public abstract String mo83451c();

        /* JADX INFO: renamed from: d */
        public abstract String mo83452d();
    }

    /* JADX INFO: renamed from: b */
    public static StaticSessionData m83494b(AppData appData, OsData osData, DeviceData deviceData) {
        return new AutoValue_StaticSessionData(appData, osData, deviceData);
    }

    /* JADX INFO: renamed from: a */
    public abstract AppData mo83432a();

    /* JADX INFO: renamed from: c */
    public abstract DeviceData mo83433c();

    /* JADX INFO: renamed from: d */
    public abstract OsData mo83434d();
}
