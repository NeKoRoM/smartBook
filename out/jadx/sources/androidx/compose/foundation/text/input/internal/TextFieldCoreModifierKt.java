package androidx.compose.foundation.text.input.internal;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0003*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Rect;", "cursorRect", "", "rtl", "", "textLayoutSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/geometry/Rect;ZI)Landroidx/compose/ui/geometry/Rect;", "", "f", "(F)F", "Landroidx/compose/ui/unit/Dp;", "a", "F", "DefaultCursorThickness", "Landroidx/compose/ui/graphics/Brush;", "e", "(Landroidx/compose/ui/graphics/Brush;)Z", "isSpecified", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldCoreModifierKt {

    /* JADX INFO: renamed from: a */
    private static final float f10848a = C1840Dp.m23553h(2);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Rect m7879d(Density density, Rect rect, boolean z2, int i3) {
        return Rect.m17481h(rect, z2 ? i3 - rect.m17497p() : rect.m17496o(), 0.0f, (z2 ? i3 - rect.m17497p() : rect.m17496o()) + density.mo4391b1(f10848a), 0.0f, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m7880e(Brush brush) {
        return ((brush instanceof SolidColor) && ((SolidColor) brush).getValue() == 16) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m7881f(float f3) {
        if (Float.isNaN(f3) || Float.isInfinite(f3)) {
            return f3;
        }
        return (float) (f3 > 0.0f ? Math.ceil(f3) : Math.floor(f3));
    }
}
