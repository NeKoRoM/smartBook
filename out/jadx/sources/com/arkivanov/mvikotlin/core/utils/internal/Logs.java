package com.arkivanov.mvikotlin.core.utils.internal;

import android.util.Log;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"", "text", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", "Lcom/arkivanov/mvikotlin/core/utils/internal/Logger;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/arkivanov/mvikotlin/core/utils/internal/Logger;", "a", "", "c", "()Z", "Lcom/arkivanov/mvikotlin/core/utils/internal/Logger;", "logger", "", "Ljava/lang/Object;", "monitor", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class Logs {

    /* JADX INFO: renamed from: a */
    private static volatile Logger f61891a;

    /* JADX INFO: renamed from: b */
    private static final Object f61892b = new Object();

    /* JADX INFO: renamed from: a */
    private static final Logger m55269a() {
        return m55271c() ? new AndroidLogger() : new SystemLogger();
    }

    /* JADX INFO: renamed from: b */
    private static final Logger m55270b() {
        if (f61891a == null) {
            synchronized (f61892b) {
                try {
                    if (f61891a == null) {
                        f61891a = m55269a();
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Logger logger = f61891a;
        if (logger != null) {
            return logger;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m55271c() {
        try {
            Log.isLoggable("", 3);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m55272d(String text) {
        Intrinsics.m151744j(text, "text");
        m55270b().mo55264a(text);
    }
}
