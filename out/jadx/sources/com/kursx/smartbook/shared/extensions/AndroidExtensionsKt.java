package com.kursx.smartbook.shared.extensions;

import android.content.res.Resources;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"", "dp", "c", "(I)I", "", "a", "(D)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)I", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AndroidExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final int m108709a(double d3) {
        return m108710b((float) d3);
    }

    /* JADX INFO: renamed from: b */
    public static final int m108710b(float f3) {
        return (int) TypedValue.applyDimension(1, f3, Resources.getSystem().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: c */
    public static final int m108711c(int i3) {
        return m108710b(i3);
    }
}
