package com.miui.referrer.commons;

import android.util.Log;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/miui/referrer/commons/LogUtils;", "", "<init>", "()V", "", "tag", "strMess", "", "a", "(Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "referrer_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class LogUtils {

    /* JADX INFO: renamed from: a */
    public static final LogUtils f127298a = new LogUtils();

    private LogUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m116039a(String tag, String strMess) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(strMess, "strMess");
        if (Log.isLoggable(tag, 2)) {
            Log.v(tag, strMess);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m116040b(String tag, String strMess) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(strMess, "strMess");
        if (Log.isLoggable(tag, 5)) {
            Log.w(tag, strMess);
        }
    }
}
