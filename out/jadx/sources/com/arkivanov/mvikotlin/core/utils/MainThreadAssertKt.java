package com.arkivanov.mvikotlin.core.utils;

import com.arkivanov.mvikotlin.core.utils.internal.AtomicKt;
import com.arkivanov.mvikotlin.core.utils.internal.AtomicRef;
import com.arkivanov.mvikotlin.core.utils.internal.Logs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0001\u0010\u0006\u001a\u0004\b\u0007\u0010\u0005\"\u0004\b\b\u0010\t\"\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\u000e"}, m150671d2 = {"", "a", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Z", "isAssertOnMainThreadEnabled", "setAssertOnMainThreadEnabled", "(Z)V", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "Lcom/arkivanov/mvikotlin/core/utils/MainThreadIdHolder;", "Lcom/arkivanov/mvikotlin/core/utils/internal/AtomicRef;", "mainThreadIdRef", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MainThreadAssertKt {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f61887a = true;

    /* JADX INFO: renamed from: b */
    private static final AtomicRef f61888b = AtomicKt.m55268a(null);

    /* JADX INFO: renamed from: a */
    public static final void m55260a() {
        if (!f61887a || m55261b()) {
            return;
        }
        throw new IllegalArgumentException(("Not on Main thread, current thread is: " + MainThreadAssert.m55257a()).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m55261b() {
        Object value;
        if (!f61887a) {
            return true;
        }
        AtomicRef atomicRef = f61888b;
        while (true) {
            value = atomicRef.getValue();
            if (value != null) {
                break;
            }
            MainThreadId mainThreadIdM55258b = MainThreadAssert.m55258b();
            if (mainThreadIdM55258b == null) {
                Logs.m55272d("Main thread id is undefined, main thread assert is disabled");
            }
            MainThreadIdHolder mainThreadIdHolder = new MainThreadIdHolder(mainThreadIdM55258b);
            if (atomicRef.compareAndSet(null, mainThreadIdHolder)) {
                value = mainThreadIdHolder;
                break;
            }
        }
        MainThreadId id = ((MainThreadIdHolder) value).getId();
        if (id != null) {
            return MainThreadAssert.m55259c(id);
        }
        return true;
    }
}
