package androidx.compose.p005ui.node;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/node/DistanceAndInLayer;", "", "", "packedValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "other", "", "a", "(JJ)I", "", "g", "(J)Ljava/lang/String;", "e", "(J)I", "", "c", "(JLjava/lang/Object;)Z", "J", "getPackedValue", "()J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)F", "distance", "f", "(J)Z", "isInLayer", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
final class DistanceAndInLayer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long packedValue;

    /* JADX INFO: renamed from: a */
    public static final int m20026a(long j3, long j4) {
        boolean zM20031f = m20031f(j3);
        if (zM20031f != m20031f(j4)) {
            return zM20031f ? -1 : 1;
        }
        return (int) Math.signum(m20029d(j3) - m20029d(j4));
    }

    /* JADX INFO: renamed from: b */
    public static long m20027b(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20028c(long j3, Object obj) {
        return (obj instanceof DistanceAndInLayer) && j3 == ((DistanceAndInLayer) obj).getPackedValue();
    }

    /* JADX INFO: renamed from: d */
    public static final float m20029d(long j3) {
        return Float.intBitsToFloat((int) (j3 >> 32));
    }

    /* JADX INFO: renamed from: e */
    public static int m20030e(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m20031f(long j3) {
        return ((int) (j3 & 4294967295L)) != 0;
    }

    /* JADX INFO: renamed from: g */
    public static String m20032g(long j3) {
        return "DistanceAndInLayer(packedValue=" + j3 + ')';
    }

    public boolean equals(Object obj) {
        return m20028c(this.packedValue, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m20030e(this.packedValue);
    }

    public String toString() {
        return m20032g(this.packedValue);
    }
}
