package com.kursx.smartbook.shared;

import com.kursx.smartbook.common.Expects_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\"$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"", "data", "", "a", "(Ljava/lang/String;)V", "", "exception", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/FileLogger;", "Lcom/kursx/smartbook/shared/FileLogger;", "getFilesLogger", "()Lcom/kursx/smartbook/shared/FileLogger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/shared/FileLogger;)V", "filesLogger", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LoggerKt {

    /* JADX INFO: renamed from: a */
    private static FileLogger f117355a;

    /* JADX INFO: renamed from: a */
    public static final void m108354a(String data) {
        Intrinsics.m151744j(data, "data");
        Expects_androidKt.m101039a(data);
        FileLogger fileLogger = f117355a;
        if (fileLogger != null) {
            fileLogger.m108279a("logData", data);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m108355b(Throwable exception, String data) {
        Intrinsics.m151744j(exception, "exception");
        Intrinsics.m151744j(data, "data");
        Expects_androidKt.m101040b(exception, data);
        FileLogger fileLogger = f117355a;
        if (fileLogger != null) {
            fileLogger.m108279a("loge", data);
        }
        FileLogger fileLogger2 = f117355a;
        if (fileLogger2 != null) {
            fileLogger2.m108279a("loge", ExceptionsKt.m150663b(exception));
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m108356c(Throwable th, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = "";
        }
        m108355b(th, str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m108357d(FileLogger fileLogger) {
        f117355a = fileLogger;
    }
}
