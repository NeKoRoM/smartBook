package androidx.compose.foundation.text;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.SolidColor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/text/BasicTextFieldDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/SolidColor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/SolidColor;", "a", "()Landroidx/compose/ui/graphics/SolidColor;", "CursorBrush", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class BasicTextFieldDefaults {

    /* JADX INFO: renamed from: a */
    public static final BasicTextFieldDefaults f9578a = new BasicTextFieldDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final SolidColor CursorBrush = new SolidColor(Color.INSTANCE.m17837a(), null);

    private BasicTextFieldDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final SolidColor m6913a() {
        return CursorBrush;
    }
}
