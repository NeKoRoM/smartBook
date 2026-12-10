package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
interface NativeSessionFile {
    /* JADX INFO: renamed from: a */
    String mo82743a();

    /* JADX INFO: renamed from: b */
    CrashlyticsReport.FilesPayload.File mo82744b();

    InputStream getStream();
}
