package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt;
import androidx.compose.material3.tokens.TopAppBarLargeTokens;
import androidx.compose.material3.tokens.TopAppBarMediumTokens;
import androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens;
import androidx.compose.material3.tokens.TopAppBarSmallTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JD\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006R\u001d\u0010\u0017\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001a\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\u001d\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001d\u0010 \u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001d\u0010\"\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b!\u0010\u0016R\u0018\u0010%\u001a\u00020\u0004*\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010$R\u0011\u0010)\u001a\u00020&8G¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0018\u0010*\u001a\u00020\u0004*\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010$R\u0018\u0010+\u001a\u00020\u0004*\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010$R\u0018\u0010,\u001a\u00020\u0004*\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, m150671d2 = {"Landroidx/compose/material3/TopAppBarDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/TopAppBarColors;", C13832nb.f102296q, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;", "Landroidx/compose/ui/graphics/Color;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "o", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarColors;", "a", "m", "l", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "j", "()F", "TopAppBarExpandedHeight", "c", "h", "MediumAppBarCollapsedHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "MediumAppBarExpandedHeight", "e", "f", "LargeAppBarCollapsedHeight", "g", "LargeAppBarExpandedHeight", "Landroidx/compose/material3/ColorScheme;", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/TopAppBarColors;", "defaultTopAppBarColors", "Landroidx/compose/foundation/layout/WindowInsets;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "defaultCenterAlignedTopAppBarColors", "defaultMediumTopAppBarColors", "defaultLargeTopAppBarColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TopAppBarDefaults {

    /* JADX INFO: renamed from: a */
    public static final TopAppBarDefaults f21924a = new TopAppBarDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float TopAppBarExpandedHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float MediumAppBarCollapsedHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float MediumAppBarExpandedHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float LargeAppBarCollapsedHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float LargeAppBarExpandedHeight;

    /* JADX INFO: renamed from: g */
    public static final int f21930g = 0;

    static {
        TopAppBarSmallTokens topAppBarSmallTokens = TopAppBarSmallTokens.f24442a;
        TopAppBarExpandedHeight = topAppBarSmallTokens.m14734b();
        MediumAppBarCollapsedHeight = topAppBarSmallTokens.m14734b();
        MediumAppBarExpandedHeight = TopAppBarMediumTokens.f24414a.m14723b();
        LargeAppBarCollapsedHeight = topAppBarSmallTokens.m14734b();
        LargeAppBarExpandedHeight = TopAppBarLargeTokens.f24402a.m14717b();
    }

    private TopAppBarDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final TopAppBarColors m13418a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(513940029, i3, -1, "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1035)");
        }
        TopAppBarColors topAppBarColorsM13419b = m13419b(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return topAppBarColorsM13419b;
    }

    /* JADX INFO: renamed from: b */
    public final TopAppBarColors m13419b(ColorScheme colorScheme) {
        TopAppBarColors defaultCenterAlignedTopAppBarColorsCached = colorScheme.getDefaultCenterAlignedTopAppBarColorsCached();
        if (defaultCenterAlignedTopAppBarColorsCached != null) {
            return defaultCenterAlignedTopAppBarColorsCached;
        }
        TopAppBarSmallCenteredTokens topAppBarSmallCenteredTokens = TopAppBarSmallCenteredTokens.f24426a;
        TopAppBarColors topAppBarColors = new TopAppBarColors(ColorSchemeKt.m11249e(colorScheme, topAppBarSmallCenteredTokens.m14728a()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallCenteredTokens.m14731d()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallCenteredTokens.m14730c()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallCenteredTokens.m14729b()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallCenteredTokens.m14732e()), null);
        colorScheme.m11131B0(topAppBarColors);
        return topAppBarColors;
    }

    /* JADX INFO: renamed from: c */
    public final TopAppBarColors m13420c(ColorScheme colorScheme) {
        TopAppBarColors defaultLargeTopAppBarColorsCached = colorScheme.getDefaultLargeTopAppBarColorsCached();
        if (defaultLargeTopAppBarColorsCached != null) {
            return defaultLargeTopAppBarColorsCached;
        }
        TopAppBarLargeTokens topAppBarLargeTokens = TopAppBarLargeTokens.f24402a;
        TopAppBarColors topAppBarColors = new TopAppBarColors(ColorSchemeKt.m11249e(colorScheme, topAppBarLargeTokens.m14716a()), ColorSchemeKt.m11249e(colorScheme, TopAppBarSmallTokens.f24442a.m14738f()), ColorSchemeKt.m11249e(colorScheme, topAppBarLargeTokens.m14720e()), ColorSchemeKt.m11249e(colorScheme, topAppBarLargeTokens.m14718c()), ColorSchemeKt.m11249e(colorScheme, topAppBarLargeTokens.m14721f()), null);
        colorScheme.m11167T0(topAppBarColors);
        return topAppBarColors;
    }

    /* JADX INFO: renamed from: d */
    public final TopAppBarColors m13421d(ColorScheme colorScheme) {
        TopAppBarColors defaultMediumTopAppBarColorsCached = colorScheme.getDefaultMediumTopAppBarColorsCached();
        if (defaultMediumTopAppBarColorsCached != null) {
            return defaultMediumTopAppBarColorsCached;
        }
        TopAppBarMediumTokens topAppBarMediumTokens = TopAppBarMediumTokens.f24414a;
        TopAppBarColors topAppBarColors = new TopAppBarColors(ColorSchemeKt.m11249e(colorScheme, topAppBarMediumTokens.m14722a()), ColorSchemeKt.m11249e(colorScheme, TopAppBarSmallTokens.f24442a.m14738f()), ColorSchemeKt.m11249e(colorScheme, topAppBarMediumTokens.m14726e()), ColorSchemeKt.m11249e(colorScheme, topAppBarMediumTokens.m14724c()), ColorSchemeKt.m11249e(colorScheme, topAppBarMediumTokens.m14727f()), null);
        colorScheme.m11169U0(topAppBarColors);
        return topAppBarColors;
    }

    /* JADX INFO: renamed from: e */
    public final TopAppBarColors m13422e(ColorScheme colorScheme) {
        TopAppBarColors defaultTopAppBarColorsCached = colorScheme.getDefaultTopAppBarColorsCached();
        if (defaultTopAppBarColorsCached != null) {
            return defaultTopAppBarColorsCached;
        }
        TopAppBarSmallTokens topAppBarSmallTokens = TopAppBarSmallTokens.f24442a;
        TopAppBarColors topAppBarColors = new TopAppBarColors(ColorSchemeKt.m11249e(colorScheme, topAppBarSmallTokens.m14733a()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallTokens.m14738f()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallTokens.m14737e()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallTokens.m14735c()), ColorSchemeKt.m11249e(colorScheme, topAppBarSmallTokens.m14739g()), null);
        colorScheme.m11218m1(topAppBarColors);
        return topAppBarColors;
    }

    /* JADX INFO: renamed from: f */
    public final float m13423f() {
        return LargeAppBarCollapsedHeight;
    }

    /* JADX INFO: renamed from: g */
    public final float m13424g() {
        return LargeAppBarExpandedHeight;
    }

    /* JADX INFO: renamed from: h */
    public final float m13425h() {
        return MediumAppBarCollapsedHeight;
    }

    /* JADX INFO: renamed from: i */
    public final float m13426i() {
        return MediumAppBarExpandedHeight;
    }

    /* JADX INFO: renamed from: j */
    public final float m13427j() {
        return TopAppBarExpandedHeight;
    }

    /* JADX INFO: renamed from: k */
    public final WindowInsets m13428k(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2143182847, i3, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1025)");
        }
        WindowInsets windowInsetsM13857a = SystemBarsDefaultInsets_androidKt.m13857a(WindowInsets.INSTANCE, composer, 6);
        WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsM5558h = WindowInsetsKt.m5558h(windowInsetsM13857a, WindowInsetsSides.m5632r(companion.m5643g(), companion.m5647k()));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5558h;
    }

    /* JADX INFO: renamed from: l */
    public final TopAppBarColors m13429l(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1744932393, i3, -1, "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1135)");
        }
        TopAppBarColors topAppBarColorsM13420c = m13420c(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return topAppBarColorsM13420c;
    }

    /* JADX INFO: renamed from: m */
    public final TopAppBarColors m13430m(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1268886463, i3, -1, "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1085)");
        }
        TopAppBarColors topAppBarColorsM13421d = m13421d(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return topAppBarColorsM13421d;
    }

    /* JADX INFO: renamed from: n */
    public final TopAppBarColors m13431n(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1388520854, i3, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:977)");
        }
        TopAppBarColors topAppBarColorsM13422e = m13422e(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return topAppBarColorsM13422e;
    }

    /* JADX INFO: renamed from: o */
    public final TopAppBarColors m13432o(long j3, long j4, long j5, long j6, long j7, Composer composer, int i3, int i4) {
        long jM17842f = (i4 & 1) != 0 ? Color.INSTANCE.m17842f() : j3;
        long jM17842f2 = (i4 & 2) != 0 ? Color.INSTANCE.m17842f() : j4;
        long jM17842f3 = (i4 & 4) != 0 ? Color.INSTANCE.m17842f() : j5;
        long jM17842f4 = (i4 & 8) != 0 ? Color.INSTANCE.m17842f() : j6;
        long jM17842f5 = (i4 & 16) != 0 ? Color.INSTANCE.m17842f() : j7;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2142919275, i3, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:998)");
        }
        TopAppBarColors topAppBarColorsM13414b = m13422e(MaterialTheme.f18408a.m12007a(composer, 6)).m13414b(jM17842f, jM17842f2, jM17842f3, jM17842f4, jM17842f5);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return topAppBarColorsM13414b;
    }
}
