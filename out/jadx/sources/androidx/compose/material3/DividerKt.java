package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a0\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a0\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/unit/Dp;", "thickness", "Landroidx/compose/ui/graphics/Color;", "color", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "c", "a", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DividerKt {
    /* JADX INFO: renamed from: a */
    public static final void m11636a(Modifier modifier, float f3, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1562471785);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(j3)) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if (i6 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    f3 = DividerDefaults.f17764a.m11635b();
                }
                if ((i4 & 4) != 0) {
                    j3 = DividerDefaults.f17764a.m11634a(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1562471785, i5, -1, "androidx.compose.material3.Divider (Divider.kt:101)");
            }
            composerMo14944y.mo14936q(-433645095);
            float fM23553h = C1840Dp.m23555j(f3, C1840Dp.INSTANCE.m23560a()) ? C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity()) : f3;
            composerMo14944y.mo14933n();
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier, 0.0f, 1, null), fM23553h), j3, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final float f4 = f3;
        final long j4 = j3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DividerKt$Divider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11639b(Composer composer2, int i8) {
                    DividerKt.m11636a(modifier2, f4, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11639b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11637b(Modifier modifier, final float f3, final long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(75144485);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(j3)) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if (i6 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    f3 = DividerDefaults.f17764a.m11635b();
                }
                if ((i4 & 4) != 0) {
                    j3 = DividerDefaults.f17764a.m11634a(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(75144485, i5, -1, "androidx.compose.material3.HorizontalDivider (Divider.kt:54)");
            }
            boolean z2 = true;
            Modifier modifierM5463i = SizeKt.m5463i(SizeKt.m5462h(modifier, 0.0f, 1, null), f3);
            boolean z3 = (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
            if ((((i5 & 896) ^ 384) <= 256 || !composerMo14944y.mo14941v(j3)) && (i5 & 384) != 256) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11640b(DrawScope drawScope) {
                        float f4 = 2;
                        DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(0.0f, drawScope.mo4383D1(f3) / f4), OffsetKt.m17475a(Size.m17537i(drawScope.mo18415b()), drawScope.mo4383D1(f3) / f4), drawScope.mo4383D1(f3), 0, null, 0.0f, null, 0, 496, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11640b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5463i, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final float f4 = f3;
        final long j4 = j3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11641b(Composer composer2, int i8) {
                    DividerKt.m11637b(modifier2, f4, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11641b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11638c(Modifier modifier, final float f3, final long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1534852205);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(j3)) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if (i6 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    f3 = DividerDefaults.f17764a.m11635b();
                }
                if ((i4 & 4) != 0) {
                    j3 = DividerDefaults.f17764a.m11634a(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1534852205, i5, -1, "androidx.compose.material3.VerticalDivider (Divider.kt:83)");
            }
            boolean z2 = true;
            Modifier modifierM5479y = SizeKt.m5479y(SizeKt.m5458d(modifier, 0.0f, 1, null), f3);
            boolean z3 = (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
            if ((((i5 & 896) ^ 384) <= 256 || !composerMo14944y.mo14941v(j3)) && (i5 & 384) != 256) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.DividerKt$VerticalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11642b(DrawScope drawScope) {
                        float f4 = 2;
                        DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(drawScope.mo4383D1(f3) / f4, 0.0f), OffsetKt.m17475a(drawScope.mo4383D1(f3) / f4, Size.m17535g(drawScope.mo18415b())), drawScope.mo4383D1(f3), 0, null, 0.0f, null, 0, 496, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11642b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierM5479y, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final float f4 = f3;
        final long j4 = j3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DividerKt$VerticalDivider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11643b(Composer composer2, int i8) {
                    DividerKt.m11638c(modifier2, f4, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11643b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
