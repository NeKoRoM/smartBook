package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.h9, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m150671d2 = {"Lcom/ironsource/h9;", "", "", "a", "throwable", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Throwable;", "c", "()Ljava/lang/Throwable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "stackTrace", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "isIronsourceCrash", "<init>", "(Ljava/lang/Throwable;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class CrashReportWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final Throwable throwable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String stackTrace;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isIronsourceCrash;

    public CrashReportWrapper(@NotNull Throwable throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        this.throwable = throwable;
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        Intrinsics.m151743i(stackTrace, "throwable.stackTrace");
        sb.append(throwable.toString());
        sb.append(System.lineSeparator());
        boolean z2 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString());
            sb.append(';' + System.lineSeparator());
            String string = stackTraceElement.toString();
            Intrinsics.m151743i(string, "elem.toString()");
            String strM95348e = C13582i9.m95343d().m95348e();
            Intrinsics.m151743i(strM95348e, "getInstance().keyword");
            if (StringsKt.m158007W(string, strM95348e, false, 2, null)) {
                z2 = true;
            }
        }
        Throwable cause = this.throwable.getCause();
        if (cause != null) {
            sb.append("--CAUSE");
            sb.append(System.lineSeparator());
            sb.append(cause.toString());
            sb.append(System.lineSeparator());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            Intrinsics.m151743i(stackTrace2, "cause.stackTrace");
            for (StackTraceElement stackTraceElement2 : stackTrace2) {
                sb.append(stackTraceElement2.toString());
                sb.append(';' + System.lineSeparator());
                String string2 = stackTraceElement2.toString();
                Intrinsics.m151743i(string2, "elem.toString()");
                String strM95348e2 = C13582i9.m95343d().m95348e();
                Intrinsics.m151743i(strM95348e2, "getInstance().keyword");
                if (StringsKt.m158007W(string2, strM95348e2, false, 2, null)) {
                    z2 = true;
                }
            }
        }
        String string3 = sb.toString();
        Intrinsics.m151743i(string3, "builder.toString()");
        this.stackTrace = string3;
        this.isIronsourceCrash = z2;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ CrashReportWrapper m95090a(CrashReportWrapper crashReportWrapper, Throwable th, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            th = crashReportWrapper.throwable;
        }
        return crashReportWrapper.m95091a(th);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final CrashReportWrapper m95091a(@NotNull Throwable throwable) {
        Intrinsics.m151744j(throwable, "throwable");
        return new CrashReportWrapper(throwable);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStackTrace() {
        return this.stackTrace;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Throwable m95094c() {
        return this.throwable;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsIronsourceCrash() {
        return this.isIronsourceCrash;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CrashReportWrapper) && Intrinsics.m151739e(this.throwable, ((CrashReportWrapper) other).throwable);
    }

    public int hashCode() {
        return this.throwable.hashCode();
    }

    @NotNull
    public String toString() {
        return "CrashReportWrapper(throwable=" + this.throwable + ')';
    }
}
