package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b\"\u001a\u0010\u000e\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalTextSelectionColors", "Landroidx/compose/ui/graphics/Color;", "J", "DefaultSelectionColor", "c", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "getDefaultTextSelectionColors$annotations", "()V", "DefaultTextSelectionColors", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextSelectionColorsKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f11905a = CompositionLocalKt.m15172e(null, new Function0<SelectionColors>() { // from class: androidx.compose.foundation.text.selection.TextSelectionColorsKt$LocalTextSelectionColors$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SelectionColors invoke() {
            return TextSelectionColorsKt.f11907c;
        }
    }, 1, null);

    /* JADX INFO: renamed from: b */
    private static final long f11906b;

    /* JADX INFO: renamed from: c */
    private static final SelectionColors f11907c;

    static {
        long jM17850d = ColorKt.m17850d(4282550004L);
        f11906b = jM17850d;
        f11907c = new SelectionColors(jM17850d, Color.m17826l(jM17850d, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX INFO: renamed from: b */
    public static final ProvidableCompositionLocal m9024b() {
        return f11905a;
    }
}
