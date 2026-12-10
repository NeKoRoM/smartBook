package com.arkivanov.mvikotlin.core.utils;

import android.os.Looper;
import com.arkivanov.mvikotlin.core.utils.internal.Logs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/utils/MainThreadId;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/arkivanov/mvikotlin/core/utils/MainThreadId;", "mainThreadId", "", "c", "(Lcom/arkivanov/mvikotlin/core/utils/MainThreadId;)Z", "", "a", "()Ljava/lang/String;", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class MainThreadAssert {
    /* JADX INFO: renamed from: a */
    public static final String m55257a() {
        String string = Thread.currentThread().toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final MainThreadId m55258b() {
        try {
            return new MainThreadId(Looper.getMainLooper().getThread().getId());
        } catch (Throwable th) {
            Logs.m55272d("Unable to determine Main thread id: " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m55259c(MainThreadId mainThreadId) {
        Intrinsics.m151744j(mainThreadId, "mainThreadId");
        return mainThreadId.getId() == Thread.currentThread().getId();
    }
}
