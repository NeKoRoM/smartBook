package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"", "dp", "", "e", "(ILandroidx/compose/runtime/Composer;I)V", "c", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SpacersKt {
    /* JADX INFO: renamed from: c */
    public static final void m111131c(final int i3, Composer composer, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-493756018);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-493756018, i5, -1, "com.kursx.smartbook.ui.HorizontalSpace (Spacers.kt:15)");
            }
            SpacerKt.m5502a(SizeKt.m5479y(Modifier.INSTANCE, C1840Dp.m23553h(i3)), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpacersKt.m111132d(i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m111132d(int i3, int i4, Composer composer, int i5) {
        m111131c(i3, composer, RecomposeScopeImplKt.m15433a(i4 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public static final void m111133e(final int i3, Composer composer, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-684700932);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-684700932, i5, -1, "com.kursx.smartbook.ui.VerticalSpace (Spacers.kt:10)");
            }
            SpacerKt.m5502a(SizeKt.m5463i(Modifier.INSTANCE, C1840Dp.m23553h(i3)), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpacersKt.m111134f(i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111134f(int i3, int i4, Composer composer, int i5) {
        m111133e(i3, composer, RecomposeScopeImplKt.m15433a(i4 | 1));
        return Unit.f175455a;
    }
}
