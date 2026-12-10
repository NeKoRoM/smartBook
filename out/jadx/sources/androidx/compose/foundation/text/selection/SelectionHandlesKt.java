package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyKey;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.C1840Dp;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "a", "(J)J", "", "isStartHandle", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "direction", "handlesCrossed", "f", "(ZLandroidx/compose/ui/text/style/ResolvedTextDirection;Z)Z", "areHandlesCrossed", "e", "(Landroidx/compose/ui/text/style/ResolvedTextDirection;Z)Z", "Landroidx/compose/ui/unit/Dp;", "F", "c", "()F", "HandleWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "HandleHeight", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/foundation/text/selection/SelectionHandleInfo;", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "SelectionHandleInfoKey", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectionHandlesKt {

    /* JADX INFO: renamed from: a */
    private static final float f11707a;

    /* JADX INFO: renamed from: b */
    private static final float f11708b;

    /* JADX INFO: renamed from: c */
    private static final SemanticsPropertyKey f11709c = new SemanticsPropertyKey("SelectionHandleInfo", null, 2, null);

    static {
        float f3 = 25;
        f11707a = C1840Dp.m23553h(f3);
        f11708b = C1840Dp.m23553h(f3);
    }

    /* JADX INFO: renamed from: a */
    public static final long m8746a(long j3) {
        return OffsetKt.m17475a(Offset.m17462m(j3), Offset.m17463n(j3) - 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public static final float m8747b() {
        return f11708b;
    }

    /* JADX INFO: renamed from: c */
    public static final float m8748c() {
        return f11707a;
    }

    /* JADX INFO: renamed from: d */
    public static final SemanticsPropertyKey m8749d() {
        return f11709c;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8750e(ResolvedTextDirection resolvedTextDirection, boolean z2) {
        return (resolvedTextDirection == ResolvedTextDirection.Ltr && !z2) || (resolvedTextDirection == ResolvedTextDirection.Rtl && z2);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m8751f(boolean z2, ResolvedTextDirection resolvedTextDirection, boolean z3) {
        if (z2) {
            return m8750e(resolvedTextDirection, z3);
        }
        return !m8750e(resolvedTextDirection, z3);
    }
}
