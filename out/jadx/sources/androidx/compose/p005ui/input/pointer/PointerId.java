package androidx.compose.p005ui.input.pointer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerId;", "", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "", "f", "(J)Ljava/lang/String;", "", "e", "(J)I", "other", "", "c", "(JLjava/lang/Object;)Z", "a", "J", "getValue", "()J", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class PointerId {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long value;

    private /* synthetic */ PointerId(long j3) {
        this.value = j3;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ PointerId m19388a(long j3) {
        return new PointerId(j3);
    }

    /* JADX INFO: renamed from: b */
    public static long m19389b(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19390c(long j3, Object obj) {
        return (obj instanceof PointerId) && j3 == ((PointerId) obj).getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19391d(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: e */
    public static int m19392e(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: f */
    public static String m19393f(long j3) {
        return "PointerId(value=" + j3 + ')';
    }

    public boolean equals(Object obj) {
        return m19390c(this.value, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    public int hashCode() {
        return m19392e(this.value);
    }

    public String toString() {
        return m19393f(this.value);
    }
}
