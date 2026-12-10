package androidx.compose.foundation.layout;

import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081@\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\n\u0010\rB\u0011\b\u0002\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\rJ;\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d\u0088\u0001\u000e\u0092\u0001\u00020\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/foundation/layout/OrientationIndependentConstraints;", "", "", "mainAxisMin", "mainAxisMax", "crossAxisMin", "crossAxisMax", "a", "(IIII)J", "Landroidx/compose/ui/unit/Constraints;", "c", "Landroidx/compose/foundation/layout/LayoutOrientation;", "orientation", "(JLandroidx/compose/foundation/layout/LayoutOrientation;)J", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JIIII)J", "", "i", "(J)Ljava/lang/String;", "g", "(J)I", "other", "", "f", "(JLjava/lang/Object;)Z", "J", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class OrientationIndependentConstraints {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long value;

    /* JADX INFO: renamed from: a */
    public static long m5371a(int i3, int i4, int i5, int i6) {
        return m5372b(ConstraintsKt.m23530a(i3, i4, i5, i6));
    }

    /* JADX INFO: renamed from: b */
    private static long m5372b(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: c */
    public static long m5373c(long j3, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return m5371a(layoutOrientation == layoutOrientation2 ? Constraints.m23520n(j3) : Constraints.m23519m(j3), layoutOrientation == layoutOrientation2 ? Constraints.m23518l(j3) : Constraints.m23517k(j3), layoutOrientation == layoutOrientation2 ? Constraints.m23519m(j3) : Constraints.m23520n(j3), layoutOrientation == layoutOrientation2 ? Constraints.m23517k(j3) : Constraints.m23518l(j3));
    }

    /* JADX INFO: renamed from: d */
    public static final long m5374d(long j3, int i3, int i4, int i5, int i6) {
        return m5371a(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ long m5375e(long j3, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i3 = Constraints.m23520n(j3);
        }
        int i8 = i3;
        if ((i7 & 2) != 0) {
            i4 = Constraints.m23518l(j3);
        }
        int i9 = i4;
        if ((i7 & 4) != 0) {
            i5 = Constraints.m23519m(j3);
        }
        int i10 = i5;
        if ((i7 & 8) != 0) {
            i6 = Constraints.m23517k(j3);
        }
        return m5374d(j3, i8, i9, i10, i6);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5376f(long j3, Object obj) {
        return (obj instanceof OrientationIndependentConstraints) && Constraints.m23512f(j3, ((OrientationIndependentConstraints) obj).getValue());
    }

    /* JADX INFO: renamed from: g */
    public static int m5377g(long j3) {
        return Constraints.m23521o(j3);
    }

    /* JADX INFO: renamed from: h */
    public static final long m5378h(long j3, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? ConstraintsKt.m23530a(Constraints.m23520n(j3), Constraints.m23518l(j3), Constraints.m23519m(j3), Constraints.m23517k(j3)) : ConstraintsKt.m23530a(Constraints.m23519m(j3), Constraints.m23517k(j3), Constraints.m23520n(j3), Constraints.m23518l(j3));
    }

    /* JADX INFO: renamed from: i */
    public static String m5379i(long j3) {
        return "OrientationIndependentConstraints(value=" + ((Object) Constraints.m23523q(j3)) + ')';
    }

    public boolean equals(Object obj) {
        return m5376f(this.value, obj);
    }

    public int hashCode() {
        return m5377g(this.value);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    public String toString() {
        return m5379i(this.value);
    }
}
