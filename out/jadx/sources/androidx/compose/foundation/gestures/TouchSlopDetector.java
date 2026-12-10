package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u000b\u001a\u00020\u0006*\u00020\bø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\u00020\u0006*\u00020\bø\u0001\u0001¢\u0006\u0004\b\r\u0010\fJ%\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\t\u0010\u0018\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/gestures/TouchSlopDetector;", "", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "<init>", "(Landroidx/compose/foundation/gestures/Orientation;)V", "", "touchSlop", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)F", "c", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "dragEvent", "a", "(Landroidx/compose/ui/input/pointer/PointerInputChange;F)Landroidx/compose/ui/geometry/Offset;", "", "e", "()V", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "J", "totalPositionChange", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class TouchSlopDetector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Orientation orientation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long totalPositionChange = Offset.INSTANCE.m17474c();

    public TouchSlopDetector(Orientation orientation) {
        this.orientation = orientation;
    }

    /* JADX INFO: renamed from: b */
    private final long m4818b(float touchSlop) {
        if (this.orientation == null) {
            long j3 = this.totalPositionChange;
            return Offset.m17466q(this.totalPositionChange, Offset.m17468s(Offset.m17457h(j3, Offset.m17460k(j3)), touchSlop));
        }
        float fM4821d = m4821d(this.totalPositionChange) - (Math.signum(m4821d(this.totalPositionChange)) * touchSlop);
        float fM4820c = m4820c(this.totalPositionChange);
        return this.orientation == Orientation.Horizontal ? OffsetKt.m17475a(fM4821d, fM4820c) : OffsetKt.m17475a(fM4820c, fM4821d);
    }

    /* JADX INFO: renamed from: a */
    public final Offset m4819a(PointerInputChange dragEvent, float touchSlop) {
        long jM17467r = Offset.m17467r(this.totalPositionChange, Offset.m17466q(dragEvent.getPosition(), dragEvent.getPreviousPosition()));
        this.totalPositionChange = jM17467r;
        if ((this.orientation == null ? Offset.m17460k(jM17467r) : Math.abs(m4821d(jM17467r))) >= touchSlop) {
            return Offset.m17453d(m4818b(touchSlop));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final float m4820c(long j3) {
        return this.orientation == Orientation.Horizontal ? Offset.m17463n(j3) : Offset.m17462m(j3);
    }

    /* JADX INFO: renamed from: d */
    public final float m4821d(long j3) {
        return this.orientation == Orientation.Horizontal ? Offset.m17462m(j3) : Offset.m17463n(j3);
    }

    /* JADX INFO: renamed from: e */
    public final void m4822e() {
        this.totalPositionChange = Offset.INSTANCE.m17474c();
    }
}
