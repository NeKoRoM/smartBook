package androidx.compose.p005ui.input.pointer;

import com.json.C13832nb;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005J\u001a\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PositionCalculator;", "", "Landroidx/compose/ui/geometry/Offset;", "positionOnScreen", "m", "(J)J", "localPosition", "z", "Landroidx/compose/ui/graphics/Matrix;", "localTransform", "", C13832nb.f102296q, "([F)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface PositionCalculator {
    /* JADX INFO: renamed from: m */
    long mo19484m(long positionOnScreen);

    /* JADX INFO: renamed from: n */
    void mo19485n(float[] localTransform);

    /* JADX INFO: renamed from: z */
    long mo19486z(long localPosition);
}
