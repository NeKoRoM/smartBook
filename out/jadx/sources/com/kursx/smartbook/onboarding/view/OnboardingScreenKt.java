package com.kursx.smartbook.onboarding.view;

import androidx.compose.material3.ScaffoldKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.onboarding.OnboardingComponent;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/onboarding/OnboardingComponent;", "component", "Lkotlin/Function0;", "", "closeScreen", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/onboarding/OnboardingComponent;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/kursx/smartbook/onboarding/OnboardingStore$State;", "state", "onboarding_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OnboardingScreenKt {
    /* JADX INFO: renamed from: b */
    public static final void m104659b(final OnboardingComponent component, final Function0 closeScreen, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Intrinsics.m151744j(component, "component");
        Intrinsics.m151744j(closeScreen, "closeScreen");
        Composer composerMo14944y = composer.mo14944y(-4003906);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(component) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(closeScreen) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-4003906, i4, -1, "com.kursx.smartbook.onboarding.view.OnboardingScreen (OnboardingScreen.kt:18)");
            }
            Unit unit = Unit.f175455a;
            composerMo14944y.mo14936q(478453073);
            boolean zMo14911N = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14911N(component);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new OnboardingScreenKt$OnboardingScreen$1$1(component, closeScreen, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            EffectsKt.m15220e(unit, (Function2) objMo14909L, composerMo14944y, 6);
            composer2 = composerMo14944y;
            ScaffoldKt.m12534a(Modifier.INSTANCE, null, null, null, null, 0, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getIo.appmetrica.analytics.impl.G2.g java.lang.String(), 0L, null, ComposableLambdaKt.m16516e(541960015, true, new OnboardingScreenKt$OnboardingScreen$2(component), composerMo14944y, 54), composer2, 805306374, 446);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenKt.m104660c(component, closeScreen, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m104660c(OnboardingComponent onboardingComponent, Function0 function0, int i3, Composer composer, int i4) {
        m104659b(onboardingComponent, function0, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }
}
