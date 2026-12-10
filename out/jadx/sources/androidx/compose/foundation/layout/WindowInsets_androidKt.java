package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.core.graphics.Insets;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u0006\u0013"}, m150671d2 = {"Landroidx/core/graphics/Insets;", "Landroidx/compose/foundation/layout/InsetsValues;", "e", "(Landroidx/core/graphics/Insets;)Landroidx/compose/foundation/layout/InsetsValues;", "insets", "", "name", "Landroidx/compose/foundation/layout/ValueInsets;", "a", "(Landroidx/core/graphics/Insets;Ljava/lang/String;)Landroidx/compose/foundation/layout/ValueInsets;", "Landroidx/compose/foundation/layout/WindowInsets$Companion;", "Landroidx/compose/foundation/layout/WindowInsets;", "c", "(Landroidx/compose/foundation/layout/WindowInsets$Companion;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "statusBars", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "systemBars", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "safeDrawing", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class WindowInsets_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ValueInsets m5657a(Insets insets, String str) {
        return new ValueInsets(m5661e(insets), str);
    }

    /* JADX INFO: renamed from: b */
    public static final WindowInsets m5658b(WindowInsets.Companion companion, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-49441252, i3, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:234)");
        }
        WindowInsets windowInsetsM5534j = WindowInsetsHolder.INSTANCE.m5549c(composer, 6).getSafeDrawing();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5534j;
    }

    /* JADX INFO: renamed from: c */
    public static final WindowInsets m5659c(WindowInsets.Companion companion, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-675090670, i3, -1, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:192)");
        }
        AndroidWindowInsets androidWindowInsetsM5536l = WindowInsetsHolder.INSTANCE.m5549c(composer, 6).getStatusBars();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return androidWindowInsetsM5536l;
    }

    /* JADX INFO: renamed from: d */
    public static final WindowInsets m5660d(WindowInsets.Companion companion, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-282936756, i3, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:200)");
        }
        AndroidWindowInsets androidWindowInsetsM5537m = WindowInsetsHolder.INSTANCE.m5549c(composer, 6).getSystemBars();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return androidWindowInsetsM5537m;
    }

    /* JADX INFO: renamed from: e */
    public static final InsetsValues m5661e(Insets insets) {
        return new InsetsValues(insets.f35484a, insets.f35485b, insets.f35486c, insets.f35487d);
    }
}
