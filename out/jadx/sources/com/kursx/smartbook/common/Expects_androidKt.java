package com.kursx.smartbook.common;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"", "throwable", "", "data", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)V", "common_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Expects_androidKt {
    /* JADX INFO: renamed from: a */
    public static final void m101039a(String data) {
        Intrinsics.m151744j(data, "data");
        FirebaseCrashlytics.m82667b().m82670e(data);
    }

    /* JADX INFO: renamed from: b */
    public static final void m101040b(Throwable throwable, String data) {
        Intrinsics.m151744j(throwable, "throwable");
        Intrinsics.m151744j(data, "data");
        if (data.length() > 0) {
            FirebaseCrashlytics.m82667b().m82670e(throwable.getClass().getSimpleName() + ": " + data);
        }
        FirebaseCrashlytics.m82667b().m82671f(throwable);
        throwable.printStackTrace();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m101041c(Throwable th, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = "";
        }
        m101040b(th, str);
    }
}
