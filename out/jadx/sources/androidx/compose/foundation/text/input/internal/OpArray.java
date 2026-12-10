package androidx.compose.foundation.text.input.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u0000 \b2\u00020\u0001:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018\u0088\u0001\u0007\u0092\u0001\u00020\u0006\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/OpArray;", "", "", "size", "a", "(I)[I", "", "values", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I)[I", "index", "offset", "srcLen", "destLen", "", "g", "([IIIII)V", "newSize", "c", "([II)[I", "", "h", "([I)Ljava/lang/String;", "f", "([I)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([ILjava/lang/Object;)Z", "[I", "e", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
final class OpArray {

    /* JADX INFO: renamed from: b */
    private static final Companion f10795b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int[] values;

    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/OpArray$Companion;", "", "()V", "ElementSize", "", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int[] m7827a(int i3) {
        return m7828b(new int[i3 * 3]);
    }

    /* JADX INFO: renamed from: b */
    private static int[] m7828b(int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public static final int[] m7829c(int[] iArr, int i3) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, i3 * 3);
        Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
        return m7828b(iArrCopyOf);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m7830d(int[] iArr, Object obj) {
        return (obj instanceof OpArray) && Intrinsics.m151739e(iArr, ((OpArray) obj).getValues());
    }

    /* JADX INFO: renamed from: e */
    public static final int m7831e(int[] iArr) {
        return iArr.length / 3;
    }

    /* JADX INFO: renamed from: f */
    public static int m7832f(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: g */
    public static final void m7833g(int[] iArr, int i3, int i4, int i5, int i6) {
        int i7 = i3 * 3;
        iArr[i7] = i4;
        iArr[i7 + 1] = i5;
        iArr[i7 + 2] = i6;
    }

    /* JADX INFO: renamed from: h */
    public static String m7834h(int[] iArr) {
        return "OpArray(values=" + Arrays.toString(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m7830d(this.values, obj);
    }

    public int hashCode() {
        return m7832f(this.values);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final /* synthetic */ int[] getValues() {
        return this.values;
    }

    public String toString() {
        return m7834h(this.values);
    }
}
