package androidx.compose.foundation.shape;

import androidx.compose.p005ui.unit.C1840Dp;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/foundation/shape/CornerSize;", "corner", "Landroidx/compose/foundation/shape/RoundedCornerShape;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/shape/CornerSize;)Landroidx/compose/foundation/shape/RoundedCornerShape;", "Landroidx/compose/ui/unit/Dp;", "size", "c", "(F)Landroidx/compose/foundation/shape/RoundedCornerShape;", "", "percent", "a", "(I)Landroidx/compose/foundation/shape/RoundedCornerShape;", "topStart", "topEnd", "bottomEnd", "bottomStart", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFF)Landroidx/compose/foundation/shape/RoundedCornerShape;", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "f", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "CircleShape", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RoundedCornerShapeKt {

    /* JADX INFO: renamed from: a */
    private static final RoundedCornerShape f9509a = m6876a(50);

    /* JADX INFO: renamed from: a */
    public static final RoundedCornerShape m6876a(int i3) {
        return m6877b(CornerSizeKt.m6871a(i3));
    }

    /* JADX INFO: renamed from: b */
    public static final RoundedCornerShape m6877b(CornerSize cornerSize) {
        return new RoundedCornerShape(cornerSize, cornerSize, cornerSize, cornerSize);
    }

    /* JADX INFO: renamed from: c */
    public static final RoundedCornerShape m6878c(float f3) {
        return m6877b(CornerSizeKt.m6872b(f3));
    }

    /* JADX INFO: renamed from: d */
    public static final RoundedCornerShape m6879d(float f3, float f4, float f5, float f6) {
        return new RoundedCornerShape(CornerSizeKt.m6872b(f3), CornerSizeKt.m6872b(f4), CornerSizeKt.m6872b(f5), CornerSizeKt.m6872b(f6));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ RoundedCornerShape m6880e(float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        if ((i3 & 4) != 0) {
            f5 = C1840Dp.m23553h(0);
        }
        if ((i3 & 8) != 0) {
            f6 = C1840Dp.m23553h(0);
        }
        return m6879d(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: f */
    public static final RoundedCornerShape m6881f() {
        return f9509a;
    }
}
