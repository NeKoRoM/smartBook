package androidx.compose.material;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ripple.RippleThemeKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.mediationsdk.metadata.C13781a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/material/Colors;", "colors", "Landroidx/compose/material/Typography;", "typography", "Landroidx/compose/material/Shapes;", "shapes", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/material/Colors;Landroidx/compose/material/Typography;Landroidx/compose/material/Shapes;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MaterialThemeKt {
    /* JADX INFO: renamed from: a */
    public static final void m9759a(Colors colors, Typography typography, Shapes shapes, final Function2 function2, Composer composer, final int i3, final int i4) {
        Colors colorsM9756a;
        int i5;
        Typography typographyM9758c;
        Shapes shapesM9757b;
        final Shapes shapes2;
        final Typography typography2;
        final Colors colors2;
        Composer composerMo14944y = composer.mo14944y(-891417079);
        if ((i3 & 6) == 0) {
            if ((i4 & 1) == 0) {
                colorsM9756a = colors;
                int i6 = composerMo14944y.mo14935p(colorsM9756a) ? 4 : 2;
                i5 = i6 | i3;
            } else {
                colorsM9756a = colors;
            }
            i5 = i6 | i3;
        } else {
            colorsM9756a = colors;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                typographyM9758c = typography;
                int i7 = composerMo14944y.mo14935p(typographyM9758c) ? 32 : 16;
                i5 |= i7;
            } else {
                typographyM9758c = typography;
            }
            i5 |= i7;
        } else {
            typographyM9758c = typography;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                shapesM9757b = shapes;
                int i8 = composerMo14944y.mo14935p(shapesM9757b) ? 256 : 128;
                i5 |= i8;
            } else {
                shapesM9757b = shapes;
            }
            i5 |= i8;
        } else {
            shapesM9757b = shapes;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            colors2 = colorsM9756a;
            typography2 = typographyM9758c;
            shapes2 = shapesM9757b;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if ((i4 & 1) != 0) {
                    colorsM9756a = MaterialTheme.f13391a.m9756a(composerMo14944y, 6);
                    i5 &= -15;
                }
                if ((i4 & 2) != 0) {
                    typographyM9758c = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    shapesM9757b = MaterialTheme.f13391a.m9757b(composerMo14944y, 6);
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
            Colors colors3 = colorsM9756a;
            final Typography typography3 = typographyM9758c;
            Shapes shapes3 = shapesM9757b;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-891417079, i5, -1, "androidx.compose.material.MaterialTheme (MaterialTheme.kt:59)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = colors3.m9408a((8191 & 1) != 0 ? colors3.m9416j() : 0L, (8191 & 2) != 0 ? colors3.m9417k() : 0L, (8191 & 4) != 0 ? colors3.m9418l() : 0L, (8191 & 8) != 0 ? colors3.m9419m() : 0L, (8191 & 16) != 0 ? colors3.m9409c() : 0L, (8191 & 32) != 0 ? colors3.m9420n() : 0L, (8191 & 64) != 0 ? colors3.m9410d() : 0L, (8191 & 128) != 0 ? colors3.m9413g() : 0L, (8191 & 256) != 0 ? colors3.m9414h() : 0L, (8191 & 512) != 0 ? colors3.m9411e() : 0L, (8191 & 1024) != 0 ? colors3.m9415i() : 0L, (8191 & C13781a.f101803n) != 0 ? colors3.m9412f() : 0L, (8191 & 4096) != 0 ? colors3.m9421o() : false);
                composerMo14944y.mo14902E(objMo14909L);
            }
            Colors colors4 = (Colors) objMo14909L;
            ColorsKt.m9439g(colors4, colors3);
            CompositionLocalKt.m15170c(new ProvidedValue[]{ColorsKt.m9435c().m15383d(colors4), ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composerMo14944y, 6))), IndicationKt.m4096a().m15383d(RippleKt.m9987f(false, 0.0f, 0L, composerMo14944y, 0, 7)), RippleThemeKt.m10677d().m15383d(CompatRippleTheme.f12788b), ShapesKt.m10019a().m15383d(shapes3), TextSelectionColorsKt.m9024b().m15383d(MaterialTextSelectionColorsKt.m9755e(colors4, composerMo14944y, 0)), TypographyKt.m10498c().m15383d(typography3)}, ComposableLambdaKt.m16516e(-1740102967, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MaterialThemeKt$MaterialTheme$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9760b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1740102967, i9, -1, "androidx.compose.material.MaterialTheme.<anonymous> (MaterialTheme.kt:78)");
                    }
                    TextStyle body1 = typography3.getBody1();
                    final Function2 function3 = function2;
                    TextKt.m10465a(body1, ComposableLambdaKt.m16516e(181426554, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MaterialThemeKt$MaterialTheme$1.1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9761b(Composer composer3, int i10) {
                            if ((i10 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(181426554, i10, -1, "androidx.compose.material.MaterialTheme.<anonymous>.<anonymous> (MaterialTheme.kt:79)");
                            }
                            MaterialTheme_androidKt.m9763a(function3, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9761b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9760b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shapes2 = shapes3;
            typography2 = typography3;
            colors2 = colors3;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MaterialThemeKt$MaterialTheme$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9762b(Composer composer2, int i9) {
                    MaterialThemeKt.m9759a(colors2, typography2, shapes2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9762b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
