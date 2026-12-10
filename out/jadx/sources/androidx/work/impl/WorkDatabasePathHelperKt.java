package androidx.work.impl;

import androidx.work.Logger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"", "a", "Ljava/lang/String;", "TAG", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/String;", "DATABASE_EXTRA_FILES", "work-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class WorkDatabasePathHelperKt {

    /* JADX INFO: renamed from: a */
    private static final String f48854a;

    /* JADX INFO: renamed from: b */
    private static final String[] f48855b;

    static {
        String strM41906i = Logger.m41906i("WrkDbPathHelper");
        Intrinsics.m151743i(strM41906i, "tagWithPrefix(\"WrkDbPathHelper\")");
        f48854a = strM41906i;
        f48855b = new String[]{"-journal", "-shm", "-wal"};
    }
}
