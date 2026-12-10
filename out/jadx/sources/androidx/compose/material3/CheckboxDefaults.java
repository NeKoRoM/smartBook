package androidx.compose.material3;

import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JN\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u00020\u0004*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/material3/CheckboxDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/CheckboxColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CheckboxColors;", "Landroidx/compose/ui/graphics/Color;", "checkedColor", "uncheckedColor", "checkmarkColor", "disabledCheckedColor", "disabledUncheckedColor", "disabledIndeterminateColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CheckboxColors;", "Landroidx/compose/material3/ColorScheme;", "c", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CheckboxColors;", "defaultCheckboxColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CheckboxDefaults {

    /* JADX INFO: renamed from: a */
    public static final CheckboxDefaults f16555a = new CheckboxDefaults();

    /* JADX INFO: renamed from: b */
    public static final int f16556b = 0;

    private CheckboxDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final CheckboxColors m11037a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-9530498, i3, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:193)");
        }
        CheckboxColors checkboxColorsM11039c = m11039c(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return checkboxColorsM11039c;
    }

    /* JADX INFO: renamed from: b */
    public final CheckboxColors m11038b(long j3, long j4, long j5, long j6, long j7, long j8, Composer composer, int i3, int i4) {
        long jM17842f = (i4 & 1) != 0 ? Color.INSTANCE.m17842f() : j3;
        long jM17842f2 = (i4 & 2) != 0 ? Color.INSTANCE.m17842f() : j4;
        long jM17842f3 = (i4 & 4) != 0 ? Color.INSTANCE.m17842f() : j5;
        long jM17842f4 = (i4 & 8) != 0 ? Color.INSTANCE.m17842f() : j6;
        long jM17842f5 = (i4 & 16) != 0 ? Color.INSTANCE.m17842f() : j7;
        long jM17842f6 = (i4 & 32) != 0 ? Color.INSTANCE.m17842f() : j8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-89536160, i3, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:219)");
        }
        CheckboxColors checkboxColorsM11039c = m11039c(MaterialTheme.f18408a.m12007a(composer, 6));
        Color.Companion companion = Color.INSTANCE;
        CheckboxColors checkboxColorsM11036d = checkboxColorsM11039c.m11036d(jM17842f3, companion.m17841e(), jM17842f, companion.m17841e(), jM17842f4, companion.m17841e(), jM17842f6, jM17842f, jM17842f2, jM17842f4, jM17842f5, jM17842f6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return checkboxColorsM11036d;
    }

    /* JADX INFO: renamed from: c */
    public final CheckboxColors m11039c(ColorScheme colorScheme) {
        CheckboxColors defaultCheckboxColorsCached = colorScheme.getDefaultCheckboxColorsCached();
        if (defaultCheckboxColorsCached != null) {
            return defaultCheckboxColorsCached;
        }
        CheckboxTokens checkboxTokens = CheckboxTokens.f22734a;
        long jM11249e = ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14057c());
        Color.Companion companion = Color.INSTANCE;
        CheckboxColors checkboxColors = new CheckboxColors(jM11249e, companion.m17841e(), ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14055a()), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14056b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14056b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14055a()), ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14060f()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14056b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14059e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, checkboxTokens.m14056b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11133C0(checkboxColors);
        return checkboxColors;
    }
}
