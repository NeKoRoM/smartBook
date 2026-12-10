package androidx.compose.material3;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ripple.RippleThemeKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a@\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aF\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0001¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\" \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/material3/ColorScheme;", "colorScheme", "Landroidx/compose/material3/Shapes;", "shapes", "Landroidx/compose/material3/Typography;", "typography", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "a", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "c", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalUsingExpressiveTheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalUsingExpressiveTheme", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MaterialThemeKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f18410a = CompositionLocalKt.m15174g(new Function0<Boolean>() { // from class: androidx.compose.material3.MaterialThemeKt$LocalUsingExpressiveTheme$1
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    });

    /* JADX INFO: renamed from: a */
    public static final void m12010a(final ColorScheme colorScheme, final Shapes shapes, final Typography typography, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1399457222);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(colorScheme) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(shapes) ? 32 : 16;
        }
        int i8 = i4 & 4;
        if (i8 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(typography) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                colorScheme = null;
            }
            if (i7 != 0) {
                shapes = null;
            }
            if (i8 != 0) {
                typography = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1399457222, i5, -1, "androidx.compose.material3.MaterialExpressiveTheme (MaterialTheme.kt:133)");
            }
            ProvidableCompositionLocal providableCompositionLocal = f18410a;
            if (((Boolean) composerMo14944y.mo14900C(providableCompositionLocal)).booleanValue()) {
                composerMo14944y.mo14936q(547059915);
                composerMo14944y.mo14936q(1126027167);
                ColorScheme colorSchemeM12007a = colorScheme == null ? MaterialTheme.f18408a.m12007a(composerMo14944y, 6) : colorScheme;
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1126029309);
                Typography typographyM12009c = typography == null ? MaterialTheme.f18408a.m12009c(composerMo14944y, 6) : typography;
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1126031253);
                Shapes shapesM12008b = shapes == null ? MaterialTheme.f18408a.m12008b(composerMo14944y, 6) : shapes;
                composerMo14944y.mo14933n();
                m12011b(colorSchemeM12007a, shapesM12008b, typographyM12009c, function2, composerMo14944y, i5 & 7168, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(547327197);
                CompositionLocalKt.m15169b(providableCompositionLocal.m15383d(Boolean.TRUE), ComposableLambdaKt.m16516e(2050809758, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialExpressiveTheme$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12013b(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2050809758, i9, -1, "androidx.compose.material3.MaterialExpressiveTheme.<anonymous> (MaterialTheme.kt:143)");
                        }
                        ColorScheme colorSchemeM11248d = colorScheme;
                        if (colorSchemeM11248d == null) {
                            colorSchemeM11248d = ColorSchemeKt.m11248d();
                        }
                        ColorScheme colorScheme2 = colorSchemeM11248d;
                        Shapes shapes2 = shapes;
                        Shapes shapes3 = shapes2 == null ? new Shapes(null, null, null, null, null, 31, null) : shapes2;
                        Typography typography2 = typography;
                        MaterialThemeKt.m12011b(colorScheme2, shapes3, typography2 == null ? new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null) : typography2, function2, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12013b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final ColorScheme colorScheme2 = colorScheme;
        final Shapes shapes2 = shapes;
        final Typography typography2 = typography;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialExpressiveTheme$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12014b(Composer composer2, int i9) {
                    MaterialThemeKt.m12010a(colorScheme2, shapes2, typography2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12014b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12011b(ColorScheme colorScheme, Shapes shapes, Typography typography, final Function2 function2, Composer composer, final int i3, final int i4) {
        ColorScheme colorSchemeM12007a;
        int i5;
        Shapes shapesM12008b;
        Typography typographyM12009c;
        final Shapes shapes2;
        final Typography typography2;
        final ColorScheme colorScheme2;
        Composer composerMo14944y = composer.mo14944y(-2127166334);
        if ((i3 & 6) == 0) {
            if ((i4 & 1) == 0) {
                colorSchemeM12007a = colorScheme;
                int i6 = composerMo14944y.mo14935p(colorSchemeM12007a) ? 4 : 2;
                i5 = i6 | i3;
            } else {
                colorSchemeM12007a = colorScheme;
            }
            i5 = i6 | i3;
        } else {
            colorSchemeM12007a = colorScheme;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                shapesM12008b = shapes;
                int i7 = composerMo14944y.mo14935p(shapesM12008b) ? 32 : 16;
                i5 |= i7;
            } else {
                shapesM12008b = shapes;
            }
            i5 |= i7;
        } else {
            shapesM12008b = shapes;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                typographyM12009c = typography;
                int i8 = composerMo14944y.mo14935p(typographyM12009c) ? 256 : 128;
                i5 |= i8;
            } else {
                typographyM12009c = typography;
            }
            i5 |= i8;
        } else {
            typographyM12009c = typography;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            colorScheme2 = colorSchemeM12007a;
            shapes2 = shapesM12008b;
            typography2 = typographyM12009c;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if ((i4 & 1) != 0) {
                    colorSchemeM12007a = MaterialTheme.f18408a.m12007a(composerMo14944y, 6);
                    i5 &= -15;
                }
                if ((i4 & 2) != 0) {
                    shapesM12008b = MaterialTheme.f18408a.m12008b(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    typographyM12009c = MaterialTheme.f18408a.m12009c(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 1) != 0) {
                    i5 &= -15;
                }
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            }
            ColorScheme colorScheme3 = colorSchemeM12007a;
            int i9 = i5;
            Shapes shapes3 = shapesM12008b;
            final Typography typography3 = typographyM12009c;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2127166334, i9, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:55)");
            }
            CompositionLocalKt.m15170c(new ProvidedValue[]{ColorSchemeKt.m11250f().m15383d(colorScheme3), IndicationKt.m4096a().m15383d(RippleKt.m12530d(false, 0.0f, 0L, composerMo14944y, 0, 7)), RippleThemeKt.m10677d().m15383d(CompatRippleTheme.f16978b), ShapesKt.m12686d().m15383d(shapes3), TextSelectionColorsKt.m9024b().m15383d(m12012c(colorScheme3, composerMo14944y, i9 & 14)), TypographyKt.m13459b().m15383d(typography3)}, ComposableLambdaKt.m16516e(-1066563262, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12015b(Composer composer2, int i10) {
                    if ((i10 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1066563262, i10, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:68)");
                    }
                    TextKt.m13177a(typography3.getBodyLarge(), function2, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12015b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shapes2 = shapes3;
            typography2 = typography3;
            colorScheme2 = colorScheme3;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MaterialThemeKt$MaterialTheme$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12016b(Composer composer2, int i10) {
                    MaterialThemeKt.m12011b(colorScheme2, shapes2, typography2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12016b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final SelectionColors m12012c(ColorScheme colorScheme, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1866455512, i3, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:159)");
        }
        long primary = colorScheme.getPrimary();
        boolean zMo14941v = composer.mo14941v(primary);
        Object objMo14909L = composer.mo14909L();
        if (zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new SelectionColors(primary, Color.m17826l(primary, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            composer.mo14902E(objMo14909L);
        }
        SelectionColors selectionColors = (SelectionColors) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectionColors;
    }
}
