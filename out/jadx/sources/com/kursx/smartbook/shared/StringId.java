package com.kursx.smartbook.shared;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\u0088\u0001\u000f\u0092\u0001\u00020\u0005¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/shared/StringId;", "", "", "c", "(I)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "other", "", "a", "(ILjava/lang/Object;)Z", "I", "getValue", "()I", "value", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@JvmInline
public final class StringId {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: a */
    public static boolean m108508a(int i3, Object obj) {
        return (obj instanceof StringId) && i3 == ((StringId) obj).getValue();
    }

    /* JADX INFO: renamed from: b */
    public static int m108509b(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: c */
    public static String m108510c(int i3) {
        return "StringId(value=" + i3 + ")";
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return m108508a(this.value, obj);
    }

    public int hashCode() {
        return m108509b(this.value);
    }

    public String toString() {
        return m108510c(this.value);
    }
}
