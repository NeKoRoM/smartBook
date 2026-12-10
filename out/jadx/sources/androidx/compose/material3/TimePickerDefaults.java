package androidx.compose.material3;

import androidx.compose.material3.tokens.TimePickerTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u0007H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u00020\u0004*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/material3/TimePickerDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/TimePickerColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TimePickerColors;", "Landroidx/compose/material3/TimePickerLayoutType;", "c", "(Landroidx/compose/runtime/Composer;I)I", "Landroidx/compose/material3/ColorScheme;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/TimePickerColors;", "defaultTimePickerColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class TimePickerDefaults {

    /* JADX INFO: renamed from: a */
    public static final TimePickerDefaults f21513a = new TimePickerDefaults();

    private TimePickerDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final TimePickerColors m13213a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2085808058, i3, -1, "androidx.compose.material3.TimePickerDefaults.colors (TimePicker.kt:270)");
        }
        TimePickerColors timePickerColorsM13214b = m13214b(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return timePickerColorsM13214b;
    }

    /* JADX INFO: renamed from: b */
    public final TimePickerColors m13214b(ColorScheme colorScheme) {
        TimePickerColors defaultTimePickerColorsCached = colorScheme.getDefaultTimePickerColorsCached();
        if (defaultTimePickerColorsCached != null) {
            return defaultTimePickerColorsCached;
        }
        TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
        TimePickerColors timePickerColors = new TimePickerColors(ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14690a()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14695f()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14699j()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14703n()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14693d()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14698i()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14705p()), Color.INSTANCE.m17841e(), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14706q()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14707r()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14714y()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14688A()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14715z()), ColorSchemeKt.m11249e(colorScheme, timePickerTokens.m14689B()), null);
        colorScheme.m11215l1(timePickerColors);
        return timePickerColors;
    }

    /* JADX INFO: renamed from: c */
    public final int m13215c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(517161502, i3, -1, "androidx.compose.material3.TimePickerDefaults.layoutType (TimePicker.kt:367)");
        }
        int iM13365a = TimePicker_androidKt.m13365a(composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iM13365a;
    }
}
