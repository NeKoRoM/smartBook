package com.kursx.smartbook.onboarding.view;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$OnboardingScreenContentKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$OnboardingScreenContentKt f112122a = new ComposableSingletons$OnboardingScreenContentKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f112123b = ComposableLambdaKt.m16514c(2121664230, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.view.ComposableSingletons$OnboardingScreenContentKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m104609b(ColumnScope PageMode, Composer composer, int i3) {
            Intrinsics.m151744j(PageMode, "$this$PageMode");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2121664230, i3, -1, "com.kursx.smartbook.onboarding.view.ComposableSingletons$OnboardingScreenContentKt.lambda-1.<anonymous> (OnboardingScreenContent.kt:104)");
            }
            OnboardingScreenContentKt.m104613B(StringResKt.m109986d(StringRes.reading_mode_selection, new Object[0], composer, 6), null, composer, 0, 2);
            SpacersKt.m111133e(16, composer, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m104609b((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function3 f112124c = ComposableLambdaKt.m16514c(-1405948869, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.view.ComposableSingletons$OnboardingScreenContentKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m104610b(RowScope TextButton, Composer composer, int i3) {
            Intrinsics.m151744j(TextButton, "$this$TextButton");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1405948869, i3, -1, "com.kursx.smartbook.onboarding.view.ComposableSingletons$OnboardingScreenContentKt.lambda-2.<anonymous> (OnboardingScreenContent.kt:139)");
            }
            TextKt.m13179c(StringResKt.m109986d(StringRes.skip, new Object[0], composer, 6), PaddingKt.m5392j(Modifier.INSTANCE, C1840Dp.m23553h(16), C1840Dp.m23553h(10)), 0L, TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer, 199680, 6, 130004);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m104610b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m104607a() {
        return f112123b;
    }

    /* JADX INFO: renamed from: b */
    public final Function3 m104608b() {
        return f112124c;
    }
}
