package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001e\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a$\u0010\u0016\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "a", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "j", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/geometry/Offset;", "g", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)J", "h", "ignoreConsumed", "i", "(Landroidx/compose/ui/input/pointer/PointerInputChange;Z)J", "Landroidx/compose/ui/unit/IntSize;", "size", "e", "(Landroidx/compose/ui/input/pointer/PointerInputChange;J)Z", "Landroidx/compose/ui/geometry/Size;", "extendedTouchPadding", "f", "(Landroidx/compose/ui/input/pointer/PointerInputChange;JJ)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PointerEventKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m19322a(PointerInputChange pointerInputChange) {
        return (pointerInputChange.m19410p() || pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19323b(PointerInputChange pointerInputChange) {
        return !pointerInputChange.getPreviousPressed() && pointerInputChange.getPressed();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m19324c(PointerInputChange pointerInputChange) {
        return (pointerInputChange.m19410p() || !pointerInputChange.getPreviousPressed() || pointerInputChange.getPressed()) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19325d(PointerInputChange pointerInputChange) {
        return pointerInputChange.getPreviousPressed() && !pointerInputChange.getPressed();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m19326e(PointerInputChange pointerInputChange, long j3) {
        long jM19402h = pointerInputChange.getPosition();
        float fM17462m = Offset.m17462m(jM19402h);
        float fM17463n = Offset.m17463n(jM19402h);
        return fM17462m < 0.0f || fM17462m > ((float) IntSize.m23637g(j3)) || fM17463n < 0.0f || fM17463n > ((float) IntSize.m23636f(j3));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m19327f(PointerInputChange pointerInputChange, long j3, long j4) {
        if (!PointerType.m19475h(pointerInputChange.getType(), PointerType.INSTANCE.m19482d())) {
            return m19326e(pointerInputChange, j3);
        }
        long jM19402h = pointerInputChange.getPosition();
        float fM17462m = Offset.m17462m(jM19402h);
        float fM17463n = Offset.m17463n(jM19402h);
        return fM17462m < (-Size.m17537i(j4)) || fM17462m > ((float) IntSize.m23637g(j3)) + Size.m17537i(j4) || fM17463n < (-Size.m17535g(j4)) || fM17463n > ((float) IntSize.m23636f(j3)) + Size.m17535g(j4);
    }

    /* JADX INFO: renamed from: g */
    public static final long m19328g(PointerInputChange pointerInputChange) {
        return m19330i(pointerInputChange, false);
    }

    /* JADX INFO: renamed from: h */
    public static final long m19329h(PointerInputChange pointerInputChange) {
        return m19330i(pointerInputChange, true);
    }

    /* JADX INFO: renamed from: i */
    private static final long m19330i(PointerInputChange pointerInputChange, boolean z2) {
        long jM17466q = Offset.m17466q(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition());
        return (z2 || !pointerInputChange.m19410p()) ? jM17466q : Offset.INSTANCE.m17474c();
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m19331j(PointerInputChange pointerInputChange) {
        return !Offset.m17459j(m19330i(pointerInputChange, false), Offset.INSTANCE.m17474c());
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m19332k(PointerInputChange pointerInputChange) {
        return !Offset.m17459j(m19330i(pointerInputChange, true), Offset.INSTANCE.m17474c());
    }
}
