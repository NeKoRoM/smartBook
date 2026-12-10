package com.kursx.smartbook.shared.extensions;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"", "", "a", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "list", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;Ljava/util/List;)Ljava/util/List;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExceptionExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final String m108726a(Throwable th) {
        Intrinsics.m151744j(th, "<this>");
        if (th.getCause() == null) {
            return th.getMessage();
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            return m108726a(cause);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List m108727b(Throwable th, List list) {
        Intrinsics.m151744j(th, "<this>");
        Intrinsics.m151744j(list, "list");
        String message = th.getMessage();
        Throwable cause = th.getCause();
        if (cause != null) {
            List listM108727b = m108727b(cause, CollectionsKt.m151107U0(list, message == null ? "" : message));
            if (listM108727b != null) {
                return listM108727b;
            }
        }
        List list2 = list;
        if (message == null) {
            message = "";
        }
        return CollectionsKt.m151107U0(list2, message);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ List m108728c(Throwable th, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = CollectionsKt.m151042n();
        }
        return m108727b(th, list);
    }
}
