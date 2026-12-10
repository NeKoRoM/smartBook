package androidx.compose.material3.tokens;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u001d\u0010\u0017\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\u001c\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u001d\u0010\u001f\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material3/tokens/SheetBottomTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "a", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "DockedContainerColor", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "c", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "DockedContainerShape", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "DockedDragHandleColor", "Landroidx/compose/ui/unit/Dp;", "e", "F", "()F", "DockedDragHandleHeight", "f", "DockedDragHandleWidth", "g", "getDockedMinimizedContainerShape", "DockedMinimizedContainerShape", "h", "DockedModalContainerElevation", "i", "getDockedStandardContainerElevation-D9Ej5fM", "DockedStandardContainerElevation", "j", "getFocusIndicatorColor", "FocusIndicatorColor", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SheetBottomTokens {

    /* JADX INFO: renamed from: a */
    public static final SheetBottomTokens f24121a = new SheetBottomTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DockedContainerColor = ColorSchemeKeyTokens.SurfaceContainerLow;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final ShapeKeyTokens DockedContainerShape = ShapeKeyTokens.CornerExtraLargeTop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DockedDragHandleColor = ColorSchemeKeyTokens.OnSurfaceVariant;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float DockedDragHandleHeight = C1840Dp.m23553h((float) 4.0d);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float DockedDragHandleWidth = C1840Dp.m23553h((float) 32.0d);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final ShapeKeyTokens DockedMinimizedContainerShape = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float DockedModalContainerElevation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float DockedStandardContainerElevation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusIndicatorColor;

    static {
        ElevationTokens elevationTokens = ElevationTokens.f23024a;
        DockedModalContainerElevation = elevationTokens.m14165b();
        DockedStandardContainerElevation = elevationTokens.m14165b();
        FocusIndicatorColor = ColorSchemeKeyTokens.Secondary;
    }

    private SheetBottomTokens() {
    }

    /* JADX INFO: renamed from: a */
    public final ColorSchemeKeyTokens m14594a() {
        return DockedContainerColor;
    }

    /* JADX INFO: renamed from: b */
    public final ShapeKeyTokens m14595b() {
        return DockedContainerShape;
    }

    /* JADX INFO: renamed from: c */
    public final ColorSchemeKeyTokens m14596c() {
        return DockedDragHandleColor;
    }

    /* JADX INFO: renamed from: d */
    public final float m14597d() {
        return DockedDragHandleHeight;
    }

    /* JADX INFO: renamed from: e */
    public final float m14598e() {
        return DockedDragHandleWidth;
    }

    /* JADX INFO: renamed from: f */
    public final float m14599f() {
        return DockedModalContainerElevation;
    }
}
