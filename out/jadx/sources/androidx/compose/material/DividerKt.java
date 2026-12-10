package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.mediationsdk.metadata.C13781a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a:\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/unit/Dp;", "thickness", "startIndent", "", "a", "(Landroidx/compose/ui/Modifier;JFFLandroidx/compose/runtime/Composer;II)V", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DividerKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0115  */
    /* JADX WARN: Code duplicated, block: B:81:0x0134  */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m9534a(Modifier modifier, long j3, float f3, float f4, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM17826l;
        float fM23553h;
        int i6;
        float fM23553h2;
        int i7;
        Modifier modifier3;
        Modifier modifierM5395m;
        float fM23553h3;
        final float f5;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1249392198);
        int i8 = i4 & 1;
        if (i8 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            jM17826l = j3;
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14941v(jM17826l)) ? 32 : 16;
        } else {
            jM17826l = j3;
        }
        int i9 = i4 & 4;
        if (i9 == 0) {
            if ((i3 & 384) == 0) {
                fM23553h = f3;
                i5 |= composerMo14944y.mo14939t(fM23553h) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    fM23553h2 = f4;
                    if (composerMo14944y.mo14939t(fM23553h2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i8 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                            i5 &= -113;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(1);
                        }
                        if (i6 != 0) {
                            fM23553h2 = C1840Dp.m23553h(0);
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                        }
                        modifier3 = modifier2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                    }
                    if (fM23553h2 == 0.0f) {
                        modifierM5395m = Modifier.INSTANCE;
                    } else {
                        modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
                    }
                    if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                        composerMo14944y.mo14936q(-129374855);
                        fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-129316234);
                        composerMo14944y.mo14933n();
                        fM23553h3 = fM23553h;
                    }
                    BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                }
                f5 = fM23553h;
                f6 = fM23553h2;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final long j4 = jM17826l;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DividerKt$Divider$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9535b(Composer composer2, int i10) {
                            DividerKt.m9534a(modifier4, j4, f5, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9535b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            fM23553h2 = f4;
            if ((i5 & 1171) == 1170) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fM23553h2 == 0.0f) {
                    modifierM5395m = Modifier.INSTANCE;
                } else {
                    modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                    composerMo14944y.mo14936q(-129374855);
                    fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-129316234);
                    composerMo14944y.mo14933n();
                    fM23553h3 = fM23553h;
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fM23553h2 == 0.0f) {
                    modifierM5395m = Modifier.INSTANCE;
                } else {
                    modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                    composerMo14944y.mo14936q(-129374855);
                    fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-129316234);
                    composerMo14944y.mo14933n();
                    fM23553h3 = fM23553h;
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = fM23553h;
            f6 = fM23553h2;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final long j5 = jM17826l;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DividerKt$Divider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9535b(Composer composer2, int i10) {
                        DividerKt.m9534a(modifier5, j5, f5, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9535b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        fM23553h = f3;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                fM23553h2 = f4;
                if (composerMo14944y.mo14939t(fM23553h2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i5 & 1171) == 1170) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fM23553h2 == 0.0f) {
                    modifierM5395m = Modifier.INSTANCE;
                } else {
                    modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                    composerMo14944y.mo14936q(-129374855);
                    fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-129316234);
                    composerMo14944y.mo14933n();
                    fM23553h3 = fM23553h;
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i5 &= -113;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(1);
                    }
                    if (i6 != 0) {
                        fM23553h2 = C1840Dp.m23553h(0);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fM23553h2 == 0.0f) {
                    modifierM5395m = Modifier.INSTANCE;
                } else {
                    modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                    composerMo14944y.mo14936q(-129374855);
                    fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-129316234);
                    composerMo14944y.mo14933n();
                    fM23553h3 = fM23553h;
                }
                BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = fM23553h;
            f6 = fM23553h2;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final long j6 = jM17826l;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DividerKt$Divider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9535b(Composer composer2, int i10) {
                        DividerKt.m9534a(modifier6, j6, f5, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9535b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        fM23553h2 = f4;
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(1);
                }
                if (i6 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(1);
                }
                if (i6 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
            }
            if (fM23553h2 == 0.0f) {
                modifierM5395m = Modifier.INSTANCE;
            } else {
                modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
            }
            if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                composerMo14944y.mo14936q(-129374855);
                fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-129316234);
                composerMo14944y.mo14933n();
                fM23553h3 = fM23553h;
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(1);
                }
                if (i6 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM17826l = Color.m17826l(MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i5 &= -113;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(1);
                }
                if (i6 != 0) {
                    fM23553h2 = C1840Dp.m23553h(0);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1249392198, i5, -1, "androidx.compose.material.Divider (Divider.kt:48)");
            }
            if (fM23553h2 == 0.0f) {
                modifierM5395m = Modifier.INSTANCE;
            } else {
                modifierM5395m = PaddingKt.m5395m(Modifier.INSTANCE, fM23553h2, 0.0f, 0.0f, 0.0f, 14, null);
            }
            if (C1840Dp.m23555j(fM23553h, C1840Dp.INSTANCE.m23560a())) {
                composerMo14944y.mo14936q(-129374855);
                fM23553h3 = C1840Dp.m23553h(1.0f / ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-129316234);
                composerMo14944y.mo14933n();
                fM23553h3 = fM23553h;
            }
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(modifier3.mo2732j0(modifierM5395m), 0.0f, 1, null), fM23553h3), jM17826l, null, 2, null), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        f5 = fM23553h;
        f6 = fM23553h2;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final long j7 = jM17826l;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DividerKt$Divider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9535b(Composer composer2, int i10) {
                    DividerKt.m9534a(modifier7, j7, f5, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9535b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
