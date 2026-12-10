package com.kursx.smartbook.trial.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.trial.TrialComponent;
import com.kursx.smartbook.trial.TrialStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialComponent;", "component", "Lkotlin/Function0;", "", "closeScreen", "Lkotlin/Function1;", "", "showMessage", "showStore", "e", "(Lcom/kursx/smartbook/trial/TrialComponent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/kursx/smartbook/trial/TrialStore$State;", "state", "trial_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TrialScreenKt {
    /* JADX INFO: renamed from: e */
    public static final void m110979e(final TrialComponent component, final Function0 closeScreen, final Function1 showMessage, final Function0 showStore, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Intrinsics.m151744j(component, "component");
        Intrinsics.m151744j(closeScreen, "closeScreen");
        Intrinsics.m151744j(showMessage, "showMessage");
        Intrinsics.m151744j(showStore, "showStore");
        Composer composerMo14944y = composer.mo14944y(1826702465);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(component) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(closeScreen) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(showMessage) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(showStore) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1826702465, i4, -1, "com.kursx.smartbook.trial.view.TrialScreen (TrialScreen.kt:31)");
            }
            Unit unit = Unit.f175455a;
            composerMo14944y.mo14936q(726424042);
            boolean zMo14911N = composerMo14944y.mo14911N(component) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                TrialScreenKt$TrialScreen$1$1 trialScreenKt$TrialScreen$1$1 = new TrialScreenKt$TrialScreen$1$1(component, closeScreen, showMessage, showStore, null);
                composerMo14944y.mo14902E(trialScreenKt$TrialScreen$1$1);
                objMo14909L = trialScreenKt$TrialScreen$1$1;
            }
            composerMo14944y.mo14933n();
            EffectsKt.m15220e(unit, (Function2) objMo14909L, composerMo14944y, 6);
            TrialStore.State stateM110980f = m110980f(SnapshotStateKt.m15819b(component.getState(), null, composerMo14944y, 0, 1));
            composerMo14944y.mo14936q(726437452);
            boolean zMo14911N2 = composerMo14944y.mo14911N(component);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.trial.view.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TrialScreenKt.m110981g(component);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Function0 function0 = (Function0) objMo14909L2;
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(726439821);
            boolean zMo14911N3 = composerMo14944y.mo14911N(component);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.trial.view.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TrialScreenKt.m110982h(component);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Function0 function1 = (Function0) objMo14909L3;
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(726442217);
            boolean zMo14911N4 = composerMo14944y.mo14911N(component);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14911N4 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.trial.view.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TrialScreenKt.m110983i(component);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            composerMo14944y.mo14933n();
            float f3 = 16;
            composer2 = composerMo14944y;
            TrialScreenContentKt.m110970c(stateM110980f, function0, function1, (Function0) objMo14909L4, BackgroundKt.m3851a(Modifier.INSTANCE, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getDialogBackground(), RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 0.0f, 0.0f, 12, null)), composer2, 0, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.trial.view.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TrialScreenKt.m110984j(component, closeScreen, showMessage, showStore, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    private static final TrialStore.State m110980f(State state) {
        return (TrialStore.State) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m110981g(TrialComponent trialComponent) {
        trialComponent.m110908h(TrialStore.Intent.Activate.f121117a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m110982h(TrialComponent trialComponent) {
        trialComponent.m110908h(TrialStore.Intent.ShowStore.f121119a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110983i(TrialComponent trialComponent) {
        trialComponent.m110908h(TrialStore.Intent.Close.f121118a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m110984j(TrialComponent trialComponent, Function0 function0, Function1 function1, Function0 function2, int i3, Composer composer, int i4) {
        m110979e(trialComponent, function0, function1, function2, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }
}
