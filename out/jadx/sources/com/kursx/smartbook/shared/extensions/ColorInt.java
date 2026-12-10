package com.kursx.smartbook.shared.extensions;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/shared/extensions/ColorInt;", "", "", "int", "a", "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/String;", "c", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", "getInt", "()I", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@JvmInline
public final class ColorInt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int int;

    /* JADX INFO: renamed from: a */
    public static int m108714a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m108715b(int i3, Object obj) {
        return (obj instanceof ColorInt) && i3 == ((ColorInt) obj).getInt();
    }

    /* JADX INFO: renamed from: c */
    public static int m108716c(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static String m108717d(int i3) {
        return "ColorInt(int=" + i3 + ")";
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ int getInt() {
        return this.int;
    }

    public boolean equals(Object obj) {
        return m108715b(this.int, obj);
    }

    public int hashCode() {
        return m108716c(this.int);
    }

    public String toString() {
        return m108717d(this.int);
    }
}
