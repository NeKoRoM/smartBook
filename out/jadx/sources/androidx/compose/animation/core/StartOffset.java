package androidx.compose.animation.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015\u0088\u0001\t\u0092\u0001\u00020\b¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/animation/core/StartOffset;", "", "", "offsetMillis", "Landroidx/compose/animation/core/StartOffsetType;", "offsetType", "a", "(II)J", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "", "g", "(J)Ljava/lang/String;", "f", "(J)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLjava/lang/Object;)Z", "J", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class StartOffset {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long value;

    /* JADX INFO: renamed from: a */
    public static long m3531a(int i3, int i4) {
        return m3532b(i3 * i4);
    }

    /* JADX INFO: renamed from: b */
    private static long m3532b(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m3533c(int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i5 & 2) != 0) {
            i4 = StartOffsetType.INSTANCE.m3545a();
        }
        return m3531a(i3, i4);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3534d(long j3, Object obj) {
        return (obj instanceof StartOffset) && j3 == ((StartOffset) obj).getValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m3535e(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: f */
    public static int m3536f(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: g */
    public static String m3537g(long j3) {
        return "StartOffset(value=" + j3 + ')';
    }

    public boolean equals(Object obj) {
        return m3534d(this.value, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    public int hashCode() {
        return m3536f(this.value);
    }

    public String toString() {
        return m3537g(this.value);
    }
}
