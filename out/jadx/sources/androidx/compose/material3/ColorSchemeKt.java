package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.PaletteTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.google.android.gms.drive.DriveFile;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aø\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u001e\u0010)\u001a\u00020\u0000*\u00020%2\u0006\u0010(\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u001a\u0010+\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a&\u0010/\u001a\u00020\u0000*\u00020%2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-H\u0001ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u001e\u00101\u001a\u00020\u0000*\u00020%2\u0006\u0010.\u001a\u00020-H\u0007ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a\u000f\u00103\u001a\u00020%H\u0000¢\u0006\u0004\b3\u00104\u001a\u001b\u00107\u001a\u00020\u0000*\u00020%2\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b7\u00108\" \u0010=\u001a\b\u0012\u0004\u0012\u00020%098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b;\u0010<\"\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020>098\u0006¢\u0006\f\n\u0004\b)\u0010:\u001a\u0004\b?\u0010<\"\u0018\u00106\u001a\u00020\u0000*\u0002058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, m150671d2 = {"Landroidx/compose/ui/graphics/Color;", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", C14170v8.h.f104161Y, "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", C23480G2.f163257g, "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "Landroidx/compose/material3/ColorScheme;", "h", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/ColorScheme;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/ColorScheme;J)J", "c", "(JLandroidx/compose/runtime/Composer;I)J", "Landroidx/compose/ui/unit/Dp;", "elevation", "a", "(Landroidx/compose/material3/ColorScheme;JFLandroidx/compose/runtime/Composer;I)J", "j", "(Landroidx/compose/material3/ColorScheme;F)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/material3/ColorScheme;", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "value", "e", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;)J", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "f", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalColorScheme", "", "getLocalTonalElevationEnabled", "LocalTonalElevationEnabled", "g", "(Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;Landroidx/compose/runtime/Composer;I)J", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorSchemeKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f16973a = CompositionLocalKt.m15174g(new Function0<ColorScheme>() { // from class: androidx.compose.material3.ColorSchemeKt$LocalColorScheme$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ColorScheme invoke() {
            return ColorSchemeKt.m11253i(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null);
        }
    });

    /* JADX INFO: renamed from: b */
    private static final ProvidableCompositionLocal f16974b = CompositionLocalKt.m15174g(new Function0<Boolean>() { // from class: androidx.compose.material3.ColorSchemeKt$LocalTonalElevationEnabled$1
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    });

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16977a;

        static {
            int[] iArr = new int[ColorSchemeKeyTokens.values().length];
            try {
                iArr[ColorSchemeKeyTokens.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorSchemeKeyTokens.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ColorSchemeKeyTokens.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[ColorSchemeKeyTokens.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            f16977a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m11245a(ColorScheme colorScheme, long j3, float f3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1610977682, i3, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:895)");
        }
        boolean zBooleanValue = ((Boolean) composer.mo14900C(f16974b)).booleanValue();
        if (Color.m17828n(j3, colorScheme.getSurface()) && zBooleanValue) {
            j3 = m11254j(colorScheme, f3);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return j3;
    }

    /* JADX INFO: renamed from: b */
    public static final long m11246b(ColorScheme colorScheme, long j3) {
        if (Color.m17828n(j3, colorScheme.getPrimary())) {
            return colorScheme.getOnPrimary();
        }
        if (Color.m17828n(j3, colorScheme.getSecondary())) {
            return colorScheme.getOnSecondary();
        }
        if (Color.m17828n(j3, colorScheme.getTertiary())) {
            return colorScheme.getOnTertiary();
        }
        if (Color.m17828n(j3, colorScheme.getBackground())) {
            return colorScheme.getOnBackground();
        }
        if (Color.m17828n(j3, colorScheme.getError())) {
            return colorScheme.getOnError();
        }
        if (Color.m17828n(j3, colorScheme.getPrimaryContainer())) {
            return colorScheme.getOnPrimaryContainer();
        }
        if (Color.m17828n(j3, colorScheme.getSecondaryContainer())) {
            return colorScheme.getOnSecondaryContainer();
        }
        if (Color.m17828n(j3, colorScheme.getTertiaryContainer())) {
            return colorScheme.getOnTertiaryContainer();
        }
        if (Color.m17828n(j3, colorScheme.getErrorContainer())) {
            return colorScheme.getOnErrorContainer();
        }
        if (Color.m17828n(j3, colorScheme.getInverseSurface())) {
            return colorScheme.getInverseOnSurface();
        }
        if (Color.m17828n(j3, colorScheme.getSurface())) {
            return colorScheme.getOnSurface();
        }
        if (Color.m17828n(j3, colorScheme.getSurfaceVariant())) {
            return colorScheme.getOnSurfaceVariant();
        }
        if (!Color.m17828n(j3, colorScheme.getSurfaceBright()) && !Color.m17828n(j3, colorScheme.getSurfaceContainer()) && !Color.m17828n(j3, colorScheme.getSurfaceContainerHigh()) && !Color.m17828n(j3, colorScheme.getSurfaceContainerHighest()) && !Color.m17828n(j3, colorScheme.getSurfaceContainerLow()) && !Color.m17828n(j3, colorScheme.getSurfaceContainerLowest())) {
            return Color.INSTANCE.m17842f();
        }
        return colorScheme.getOnSurface();
    }

    /* JADX INFO: renamed from: c */
    public static final long m11247c(long j3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(509589638, i3, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:878)");
        }
        composer.mo14936q(-1680936624);
        long jM11246b = m11246b(MaterialTheme.f18408a.m12007a(composer, 6), j3);
        if (jM11246b == 16) {
            jM11246b = ((Color) composer.mo14900C(ContentColorKt.m11360a())).getValue();
        }
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11246b;
    }

    /* JADX INFO: renamed from: d */
    public static final ColorScheme m11248d() {
        PaletteTokens paletteTokens = PaletteTokens.f23924a;
        return m11253i(0L, 0L, 0L, paletteTokens.m14487W(), 0L, 0L, 0L, 0L, paletteTokens.m14510j0(), 0L, 0L, 0L, paletteTokens.m14510j0(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -4361, 15, null);
    }

    /* JADX INFO: renamed from: e */
    public static final long m11249e(ColorScheme colorScheme, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (WhenMappings.f16977a[colorSchemeKeyTokens.ordinal()]) {
            case 1:
                return colorScheme.getBackground();
            case 2:
                return colorScheme.getError();
            case 3:
                return colorScheme.getErrorContainer();
            case 4:
                return colorScheme.getInverseOnSurface();
            case 5:
                return colorScheme.getInversePrimary();
            case 6:
                return colorScheme.getInverseSurface();
            case 7:
                return colorScheme.getOnBackground();
            case 8:
                return colorScheme.getOnError();
            case 9:
                return colorScheme.getOnErrorContainer();
            case 10:
                return colorScheme.getOnPrimary();
            case 11:
                return colorScheme.getOnPrimaryContainer();
            case 12:
                return colorScheme.getOnSecondary();
            case 13:
                return colorScheme.getOnSecondaryContainer();
            case 14:
                return colorScheme.getOnSurface();
            case 15:
                return colorScheme.getOnSurfaceVariant();
            case 16:
                return colorScheme.getSurfaceTint();
            case 17:
                return colorScheme.getOnTertiary();
            case 18:
                return colorScheme.getOnTertiaryContainer();
            case 19:
                return colorScheme.getOutline();
            case 20:
                return colorScheme.getOutlineVariant();
            case 21:
                return colorScheme.getPrimary();
            case 22:
                return colorScheme.getPrimaryContainer();
            case 23:
                return colorScheme.getScrim();
            case 24:
                return colorScheme.getSecondary();
            case 25:
                return colorScheme.getSecondaryContainer();
            case 26:
                return colorScheme.getSurface();
            case 27:
                return colorScheme.getSurfaceVariant();
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return colorScheme.getSurfaceBright();
            case 29:
                return colorScheme.getSurfaceContainer();
            case 30:
                return colorScheme.getSurfaceContainerHigh();
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return colorScheme.getSurfaceContainerHighest();
            case 32:
                return colorScheme.getSurfaceContainerLow();
            case 33:
                return colorScheme.getSurfaceContainerLowest();
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return colorScheme.getSurfaceDim();
            case C24020c9.f164483J /* 35 */:
                return colorScheme.getTertiary();
            case 36:
                return colorScheme.getTertiaryContainer();
            default:
                return Color.INSTANCE.m17842f();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final ProvidableCompositionLocal m11250f() {
        return f16973a;
    }

    /* JADX INFO: renamed from: g */
    public static final long m11251g(ColorSchemeKeyTokens colorSchemeKeyTokens, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-810780884, i3, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1009)");
        }
        long jM11249e = m11249e(MaterialTheme.f18408a.m12007a(composer, 6), colorSchemeKeyTokens);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11249e;
    }

    /* JADX INFO: renamed from: h */
    public static final ColorScheme m11252h(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38) {
        return new ColorScheme(j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j38, j33, j34, j35, j36, j37, null);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ ColorScheme m11253i(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, int i3, int i4, Object obj) {
        long jM14089t = (i3 & 1) != 0 ? ColorLightTokens.f22832a.m14089t() : j3;
        return m11252h(jM14089t, (i3 & 2) != 0 ? ColorLightTokens.f22832a.m14079j() : j4, (i3 & 4) != 0 ? ColorLightTokens.f22832a.m14090u() : j5, (i3 & 8) != 0 ? ColorLightTokens.f22832a.m14080k() : j6, (i3 & 16) != 0 ? ColorLightTokens.f22832a.m14074e() : j7, (i3 & 32) != 0 ? ColorLightTokens.f22832a.m14092w() : j8, (i3 & 64) != 0 ? ColorLightTokens.f22832a.m14081l() : j9, (i3 & 128) != 0 ? ColorLightTokens.f22832a.m14093x() : j10, (i3 & 256) != 0 ? ColorLightTokens.f22832a.m14082m() : j11, (i3 & 512) != 0 ? ColorLightTokens.f22832a.m14068H() : j12, (i3 & 1024) != 0 ? ColorLightTokens.f22832a.m14085p() : j13, (i3 & C13781a.f101803n) != 0 ? ColorLightTokens.f22832a.m14069I() : j14, (i3 & 4096) != 0 ? ColorLightTokens.f22832a.m14086q() : j15, (i3 & Segment.SIZE) != 0 ? ColorLightTokens.f22832a.m14070a() : j16, (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? ColorLightTokens.f22832a.m14076g() : j17, (i3 & 32768) != 0 ? ColorLightTokens.f22832a.m14094y() : j18, (i3 & 65536) != 0 ? ColorLightTokens.f22832a.m14083n() : j19, (i3 & 131072) != 0 ? ColorLightTokens.f22832a.m14067G() : j20, (i3 & 262144) != 0 ? ColorLightTokens.f22832a.m14084o() : j21, (i3 & 524288) != 0 ? jM14089t : j22, (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? ColorLightTokens.f22832a.m14075f() : j23, (i3 & 2097152) != 0 ? ColorLightTokens.f22832a.m14073d() : j24, (i3 & 4194304) != 0 ? ColorLightTokens.f22832a.m14071b() : j25, (i3 & 8388608) != 0 ? ColorLightTokens.f22832a.m14077h() : j26, (i3 & 16777216) != 0 ? ColorLightTokens.f22832a.m14072c() : j27, (i3 & 33554432) != 0 ? ColorLightTokens.f22832a.m14078i() : j28, (i3 & 67108864) != 0 ? ColorLightTokens.f22832a.m14087r() : j29, (i3 & 134217728) != 0 ? ColorLightTokens.f22832a.m14088s() : j30, (i3 & DriveFile.MODE_READ_ONLY) != 0 ? ColorLightTokens.f22832a.m14091v() : j31, (i3 & DriveFile.MODE_WRITE_ONLY) != 0 ? ColorLightTokens.f22832a.m14095z() : j32, (i3 & 1073741824) != 0 ? ColorLightTokens.f22832a.m14061A() : j33, (i3 & Integer.MIN_VALUE) != 0 ? ColorLightTokens.f22832a.m14062B() : j34, (i4 & 1) != 0 ? ColorLightTokens.f22832a.m14063C() : j35, (i4 & 2) != 0 ? ColorLightTokens.f22832a.m14064D() : j36, (i4 & 4) != 0 ? ColorLightTokens.f22832a.m14065E() : j37, (i4 & 8) != 0 ? ColorLightTokens.f22832a.m14066F() : j38);
    }

    /* JADX INFO: renamed from: j */
    public static final long m11254j(ColorScheme colorScheme, float f3) {
        if (C1840Dp.m23555j(f3, C1840Dp.m23553h(0))) {
            return colorScheme.getSurface();
        }
        return ColorKt.m17853g(Color.m17826l(colorScheme.getSurfaceTint(), ((((float) Math.log(f3 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface());
    }
}
