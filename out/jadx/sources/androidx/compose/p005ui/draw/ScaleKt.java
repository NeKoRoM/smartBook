package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u001a#\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "scaleX", "scaleY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "scale", "a", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ScaleKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m17166a(Modifier modifier, float f3) {
        return m17167b(modifier, f3, f3);
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m17167b(Modifier modifier, float f3, float f4) {
        return (f3 == 1.0f && f4 == 1.0f) ? modifier : GraphicsLayerModifierKt.m17911c(modifier, f3, f4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131068, null);
    }
}
