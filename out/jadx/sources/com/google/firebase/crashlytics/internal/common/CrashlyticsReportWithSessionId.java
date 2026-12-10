package com.google.firebase.crashlytics.internal.common;

import com.google.auto.value.AutoValue;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: classes14.dex */
@AutoValue
public abstract class CrashlyticsReportWithSessionId {
    /* JADX INFO: renamed from: a */
    public static CrashlyticsReportWithSessionId m82912a(CrashlyticsReport crashlyticsReport, String str, File file) {
        return new AutoValue_CrashlyticsReportWithSessionId(crashlyticsReport, str, file);
    }

    /* JADX INFO: renamed from: b */
    public abstract CrashlyticsReport mo82726b();

    /* JADX INFO: renamed from: c */
    public abstract File mo82727c();

    /* JADX INFO: renamed from: d */
    public abstract String mo82728d();
}
