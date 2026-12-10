package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u0014\u0010\r\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/Orientation;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "MaxSupportedElevation", "Landroidx/compose/ui/Modifier;", "HorizontalScrollableClipModifier", "c", "VerticalScrollableClipModifier", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ClipScrollableContainerKt {

    /* JADX INFO: renamed from: a */
    private static final float f5732a = C1840Dp.m23553h(30);

    /* JADX INFO: renamed from: b */
    private static final Modifier f5733b;

    /* JADX INFO: renamed from: c */
    private static final Modifier f5734c;

    static {
        Modifier.Companion companion = Modifier.INSTANCE;
        f5733b = ClipKt.m17131a(companion, new Shape() { // from class: androidx.compose.foundation.ClipScrollableContainerKt$HorizontalScrollableClipModifier$1
            @Override // androidx.compose.p005ui.graphics.Shape
            /* JADX INFO: renamed from: a */
            public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                float fMo4391b1 = density.mo4391b1(ClipScrollableContainerKt.m3979b());
                return new Outline.Rectangle(new Rect(0.0f, -fMo4391b1, Size.m17537i(size), Size.m17535g(size) + fMo4391b1));
            }
        });
        f5734c = ClipKt.m17131a(companion, new Shape() { // from class: androidx.compose.foundation.ClipScrollableContainerKt$VerticalScrollableClipModifier$1
            @Override // androidx.compose.p005ui.graphics.Shape
            /* JADX INFO: renamed from: a */
            public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                float fMo4391b1 = density.mo4391b1(ClipScrollableContainerKt.m3979b());
                return new Outline.Rectangle(new Rect(-fMo4391b1, 0.0f, Size.m17537i(size) + fMo4391b1, Size.m17535g(size)));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static final Modifier m3978a(Modifier modifier, Orientation orientation) {
        return modifier.mo2732j0(orientation == Orientation.Vertical ? f5734c : f5733b);
    }

    /* JADX INFO: renamed from: b */
    public static final float m3979b() {
        return f5732a;
    }
}
