package androidx.compose.p005ui.graphics.vector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\r\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u000f\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/PathNode;", "Lkotlin/collections/ArrayList;", "nodes", "", "args", "", "count", "", "a", "(CLjava/util/ArrayList;[FI)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;[FI)V", "c", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PathNodeKt {
    /* JADX INFO: renamed from: a */
    public static final void m18941a(char c3, ArrayList arrayList, float[] fArr, int i3) {
        if (c3 == 'z' || c3 == 'Z') {
            arrayList.add(PathNode.Close.f27191c);
            return;
        }
        if (c3 == 'm') {
            m18943c(arrayList, fArr, i3);
            return;
        }
        if (c3 == 'M') {
            m18942b(arrayList, fArr, i3);
            return;
        }
        int i4 = 0;
        if (c3 == 'l') {
            int i5 = i3 - 2;
            while (i4 <= i5) {
                arrayList.add(new PathNode.RelativeLineTo(fArr[i4], fArr[i4 + 1]));
                i4 += 2;
            }
            return;
        }
        if (c3 == 'L') {
            int i6 = i3 - 2;
            while (i4 <= i6) {
                arrayList.add(new PathNode.LineTo(fArr[i4], fArr[i4 + 1]));
                i4 += 2;
            }
            return;
        }
        if (c3 == 'h') {
            int i7 = i3 - 1;
            while (i4 <= i7) {
                arrayList.add(new PathNode.RelativeHorizontalTo(fArr[i4]));
                i4++;
            }
            return;
        }
        if (c3 == 'H') {
            int i8 = i3 - 1;
            while (i4 <= i8) {
                arrayList.add(new PathNode.HorizontalTo(fArr[i4]));
                i4++;
            }
            return;
        }
        if (c3 == 'v') {
            int i9 = i3 - 1;
            while (i4 <= i9) {
                arrayList.add(new PathNode.RelativeVerticalTo(fArr[i4]));
                i4++;
            }
            return;
        }
        if (c3 == 'V') {
            int i10 = i3 - 1;
            while (i4 <= i10) {
                arrayList.add(new PathNode.VerticalTo(fArr[i4]));
                i4++;
            }
            return;
        }
        if (c3 == 'c') {
            int i11 = i3 - 6;
            while (i4 <= i11) {
                arrayList.add(new PathNode.RelativeCurveTo(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3], fArr[i4 + 4], fArr[i4 + 5]));
                i4 += 6;
            }
            return;
        }
        if (c3 == 'C') {
            int i12 = i3 - 6;
            while (i4 <= i12) {
                arrayList.add(new PathNode.CurveTo(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3], fArr[i4 + 4], fArr[i4 + 5]));
                i4 += 6;
            }
            return;
        }
        if (c3 == 's') {
            int i13 = i3 - 4;
            while (i4 <= i13) {
                arrayList.add(new PathNode.RelativeReflectiveCurveTo(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]));
                i4 += 4;
            }
            return;
        }
        if (c3 == 'S') {
            int i14 = i3 - 4;
            while (i4 <= i14) {
                arrayList.add(new PathNode.ReflectiveCurveTo(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]));
                i4 += 4;
            }
            return;
        }
        if (c3 == 'q') {
            int i15 = i3 - 4;
            while (i4 <= i15) {
                arrayList.add(new PathNode.RelativeQuadTo(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]));
                i4 += 4;
            }
            return;
        }
        if (c3 == 'Q') {
            int i16 = i3 - 4;
            while (i4 <= i16) {
                arrayList.add(new PathNode.QuadTo(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]));
                i4 += 4;
            }
            return;
        }
        if (c3 == 't') {
            int i17 = i3 - 2;
            while (i4 <= i17) {
                arrayList.add(new PathNode.RelativeReflectiveQuadTo(fArr[i4], fArr[i4 + 1]));
                i4 += 2;
            }
            return;
        }
        if (c3 == 'T') {
            int i18 = i3 - 2;
            while (i4 <= i18) {
                arrayList.add(new PathNode.ReflectiveQuadTo(fArr[i4], fArr[i4 + 1]));
                i4 += 2;
            }
            return;
        }
        if (c3 == 'a') {
            int i19 = i3 - 7;
            for (int i20 = 0; i20 <= i19; i20 += 7) {
                arrayList.add(new PathNode.RelativeArcTo(fArr[i20], fArr[i20 + 1], fArr[i20 + 2], Float.compare(fArr[i20 + 3], 0.0f) != 0, Float.compare(fArr[i20 + 4], 0.0f) != 0, fArr[i20 + 5], fArr[i20 + 6]));
            }
            return;
        }
        if (c3 != 'A') {
            throw new IllegalArgumentException("Unknown command for: " + c3);
        }
        int i21 = i3 - 7;
        for (int i22 = 0; i22 <= i21; i22 += 7) {
            arrayList.add(new PathNode.ArcTo(fArr[i22], fArr[i22 + 1], fArr[i22 + 2], Float.compare(fArr[i22 + 3], 0.0f) != 0, Float.compare(fArr[i22 + 4], 0.0f) != 0, fArr[i22 + 5], fArr[i22 + 6]));
        }
    }

    /* JADX INFO: renamed from: b */
    private static final void m18942b(List list, float[] fArr, int i3) {
        int i4 = i3 - 2;
        if (i4 >= 0) {
            list.add(new PathNode.MoveTo(fArr[0], fArr[1]));
            for (int i5 = 2; i5 <= i4; i5 += 2) {
                list.add(new PathNode.LineTo(fArr[i5], fArr[i5 + 1]));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static final void m18943c(List list, float[] fArr, int i3) {
        int i4 = i3 - 2;
        if (i4 >= 0) {
            list.add(new PathNode.RelativeMoveTo(fArr[0], fArr[1]));
            for (int i5 = 2; i5 <= i4; i5 += 2) {
                list.add(new PathNode.RelativeLineTo(fArr[i5], fArr[i5 + 1]));
            }
        }
    }
}
