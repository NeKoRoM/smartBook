package androidx.compose.p005ui.node;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/ui/node/CenteredArray;", "", "", "data", "a", "([I)[I", "", "index", "c", "([II)I", "value", "", "f", "([III)V", "", "g", "([I)Ljava/lang/String;", "e", "([I)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([ILjava/lang/Object;)Z", "[I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mid", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
final class CenteredArray {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int[] data;

    /* JADX INFO: renamed from: a */
    public static int[] m19954a(int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19955b(int[] iArr, Object obj) {
        return (obj instanceof CenteredArray) && Intrinsics.m151739e(iArr, ((CenteredArray) obj).getData());
    }

    /* JADX INFO: renamed from: c */
    public static final int m19956c(int[] iArr, int i3) {
        return iArr[i3 + m19957d(iArr)];
    }

    /* JADX INFO: renamed from: d */
    private static final int m19957d(int[] iArr) {
        return iArr.length / 2;
    }

    /* JADX INFO: renamed from: e */
    public static int m19958e(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: f */
    public static final void m19959f(int[] iArr, int i3, int i4) {
        iArr[i3 + m19957d(iArr)] = i4;
    }

    /* JADX INFO: renamed from: g */
    public static String m19960g(int[] iArr) {
        return "CenteredArray(data=" + Arrays.toString(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m19955b(this.data, obj);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final /* synthetic */ int[] getData() {
        return this.data;
    }

    public int hashCode() {
        return m19958e(this.data);
    }

    public String toString() {
        return m19960g(this.data);
    }
}
