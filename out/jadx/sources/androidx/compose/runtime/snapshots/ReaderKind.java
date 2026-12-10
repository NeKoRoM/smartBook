package androidx.compose.runtime.snapshots;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u0000 \f2\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/ReaderKind;", "", "", "mask", "a", "(I)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/String;", "c", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/lang/Object;)Z", "I", "getMask", "()I", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class ReaderKind {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int mask;

    /* JADX INFO: renamed from: a */
    public static int m16641a(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m16642b(int i3, Object obj) {
        return (obj instanceof ReaderKind) && i3 == ((ReaderKind) obj).getMask();
    }

    /* JADX INFO: renamed from: c */
    public static int m16643c(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static String m16644d(int i3) {
        return "ReaderKind(mask=" + i3 + ')';
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ int getMask() {
        return this.mask;
    }

    public boolean equals(Object obj) {
        return m16642b(this.mask, obj);
    }

    public int hashCode() {
        return m16643c(this.mask);
    }

    public String toString() {
        return m16644d(this.mask);
    }
}
