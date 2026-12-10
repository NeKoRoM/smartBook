package androidx.compose.foundation.layout;

import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/foundation/layout/IntrinsicMeasureBlocks;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "measurables", "", "availableHeight", "mainAxisSpacing", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;II)I", "h", "availableWidth", "c", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "a", "e", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IntrinsicMeasureBlocks {

    /* JADX INFO: renamed from: a */
    public static final IntrinsicMeasureBlocks f7622a = new IntrinsicMeasureBlocks();

    private IntrinsicMeasureBlocks() {
    }

    /* JADX INFO: renamed from: a */
    public final int m5327a(List measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        int size = measurables.size();
        float f3 = 0.0f;
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i3);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            if (fM5419e == 0.0f) {
                int iMin2 = Math.min(intrinsicMeasurable.mo19636c0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, intrinsicMeasurable.mo19633I(iMin2));
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
            }
        }
        int iRound = f3 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f3);
        int size2 = measurables.size();
        for (int i4 = 0; i4 < size2; i4++) {
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e2 = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable2));
            if (fM5419e2 > 0.0f) {
                iMax = Math.max(iMax, intrinsicMeasurable2.mo19633I(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM5419e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: b */
    public final int m5328b(List measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i3 = 0;
        float f3 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            int iMo19636c0 = intrinsicMeasurable.mo19636c0(availableHeight);
            if (fM5419e == 0.0f) {
                i3 += iMo19636c0;
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
                iMax = Math.max(iMax, Math.round(iMo19636c0 / fM5419e));
            }
        }
        return Math.round(iMax * f3) + i3 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* JADX INFO: renamed from: c */
    public final int m5329c(List measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableWidth);
        int size = measurables.size();
        float f3 = 0.0f;
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i3);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            if (fM5419e == 0.0f) {
                int iMin2 = Math.min(intrinsicMeasurable.mo19636c0(Integer.MAX_VALUE), availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableWidth - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, intrinsicMeasurable.mo19634W(iMin2));
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
            }
        }
        int iRound = f3 == 0.0f ? 0 : availableWidth == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableWidth - iMin, 0) / f3);
        int size2 = measurables.size();
        for (int i4 = 0; i4 < size2; i4++) {
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e2 = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable2));
            if (fM5419e2 > 0.0f) {
                iMax = Math.max(iMax, intrinsicMeasurable2.mo19634W(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM5419e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: d */
    public final int m5330d(List measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i3 = 0;
        float f3 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            int iMo19635a0 = intrinsicMeasurable.mo19635a0(availableHeight);
            if (fM5419e == 0.0f) {
                i3 += iMo19635a0;
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
                iMax = Math.max(iMax, Math.round(iMo19635a0 / fM5419e));
            }
        }
        return Math.round(iMax * f3) + i3 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* JADX INFO: renamed from: e */
    public final int m5331e(List measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i3 = 0;
        float f3 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            int iMo19633I = intrinsicMeasurable.mo19633I(availableWidth);
            if (fM5419e == 0.0f) {
                i3 += iMo19633I;
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
                iMax = Math.max(iMax, Math.round(iMo19633I / fM5419e));
            }
        }
        return Math.round(iMax * f3) + i3 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* JADX INFO: renamed from: f */
    public final int m5332f(List measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        int size = measurables.size();
        float f3 = 0.0f;
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i3);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            if (fM5419e == 0.0f) {
                int iMin2 = Math.min(intrinsicMeasurable.mo19633I(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, intrinsicMeasurable.mo19636c0(iMin2));
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
            }
        }
        int iRound = f3 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f3);
        int size2 = measurables.size();
        for (int i4 = 0; i4 < size2; i4++) {
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e2 = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable2));
            if (fM5419e2 > 0.0f) {
                iMax = Math.max(iMax, intrinsicMeasurable2.mo19636c0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM5419e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: g */
    public final int m5333g(List measurables, int availableWidth, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int size = measurables.size();
        int iMax = 0;
        int i3 = 0;
        float f3 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            int iMo19634W = intrinsicMeasurable.mo19634W(availableWidth);
            if (fM5419e == 0.0f) {
                i3 += iMo19634W;
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
                iMax = Math.max(iMax, Math.round(iMo19634W / fM5419e));
            }
        }
        return Math.round(iMax * f3) + i3 + ((measurables.size() - 1) * mainAxisSpacing);
    }

    /* JADX INFO: renamed from: h */
    public final int m5334h(List measurables, int availableHeight, int mainAxisSpacing) {
        if (measurables.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((measurables.size() - 1) * mainAxisSpacing, availableHeight);
        int size = measurables.size();
        float f3 = 0.0f;
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) measurables.get(i3);
            float fM5419e = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable));
            if (fM5419e == 0.0f) {
                int iMin2 = Math.min(intrinsicMeasurable.mo19633I(Integer.MAX_VALUE), availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : availableHeight - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, intrinsicMeasurable.mo19635a0(iMin2));
            } else if (fM5419e > 0.0f) {
                f3 += fM5419e;
            }
        }
        int iRound = f3 == 0.0f ? 0 : availableHeight == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(availableHeight - iMin, 0) / f3);
        int size2 = measurables.size();
        for (int i4 = 0; i4 < size2; i4++) {
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) measurables.get(i4);
            float fM5419e2 = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c(intrinsicMeasurable2));
            if (fM5419e2 > 0.0f) {
                iMax = Math.max(iMax, intrinsicMeasurable2.mo19635a0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fM5419e2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }
}
