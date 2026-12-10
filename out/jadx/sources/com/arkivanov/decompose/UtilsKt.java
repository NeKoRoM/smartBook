package com.arkivanov.decompose;

import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"", "", "a", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle;)Z", "isDestroyed", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m54639a(Object obj) {
        Intrinsics.m151744j(obj, "<this>");
        StringBuilder sb = new StringBuilder();
        String strM54641a = Utils_nonJsKt.m54641a(Reflection.m151767b(obj.getClass()));
        if (strM54641a == null) {
            strM54641a = Reflection.m151767b(obj.getClass()).mo151714I();
        }
        sb.append(strM54641a);
        sb.append('_');
        String string = Integer.toString(obj.hashCode(), CharsKt.m157860a(36));
        Intrinsics.m151743i(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m54640b(Lifecycle lifecycle) {
        Intrinsics.m151744j(lifecycle, "<this>");
        return lifecycle.get_state() == Lifecycle.State.DESTROYED;
    }
}
