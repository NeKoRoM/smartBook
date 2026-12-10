package com.kursx.smartbook.onboarding.view;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.kursx.smartbook.onboarding.OnboardingComponent;
import com.kursx.smartbook.onboarding.OnboardingStore;
import com.kursx.smartbook.p225ui.picker.language.LanguagePickerBottomSheetKt;
import com.kursx.smartbook.p225ui.picker.language.LanguagePickerState;
import com.kursx.smartbook.strings.LanguageString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class OnboardingScreenKt$OnboardingScreen$2 implements Function3<PaddingValues, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ OnboardingComponent f112154b;

    OnboardingScreenKt$OnboardingScreen$2(OnboardingComponent onboardingComponent) {
        this.f112154b = onboardingComponent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Unit m104662A(OnboardingComponent onboardingComponent) {
        onboardingComponent.m104513i(OnboardingStore.Intent.Next.f112047a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m104663C(OnboardingComponent onboardingComponent) {
        onboardingComponent.m104513i(OnboardingStore.Intent.HideLanguagePicker.f112046a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m104664G(OnboardingComponent onboardingComponent, State state, String language) {
        Intrinsics.m151744j(language, "language");
        OnboardingStore.State stateM104679p = m104679p(state);
        if (stateM104679p instanceof OnboardingStore.State.SecondPage) {
            onboardingComponent.m104513i(new OnboardingStore.Intent.AddSourceLanguage(language));
        } else if (stateM104679p instanceof OnboardingStore.State.FirstPage) {
            onboardingComponent.m104513i(new OnboardingStore.Intent.ChangeTranslationLanguage(language));
        }
        onboardingComponent.m104513i(new OnboardingStore.Intent.AddLanguageToHistory(language));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m104665I(OnboardingComponent onboardingComponent, String language) {
        Intrinsics.m151744j(language, "language");
        onboardingComponent.m104513i(new OnboardingStore.Intent.RemoveLanguageFromHistory(language));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final Unit m104666M(OnboardingComponent onboardingComponent) {
        onboardingComponent.m104513i(OnboardingStore.Intent.Skip.f112051a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m104667O(OnboardingComponent onboardingComponent) {
        onboardingComponent.m104513i(OnboardingStore.Intent.ShowLanguagePicker.f112050a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m104668R(OnboardingComponent onboardingComponent) {
        onboardingComponent.m104513i(OnboardingStore.Intent.ShowLanguagePicker.f112050a);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: p */
    private static final OnboardingStore.State m104679p(State state) {
        return (OnboardingStore.State) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m104680t(OnboardingComponent onboardingComponent, int i3) {
        onboardingComponent.m104513i(new OnboardingStore.Intent.CheckChanged(i3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m104681u(OnboardingComponent onboardingComponent, int i3) {
        onboardingComponent.m104513i(new OnboardingStore.Intent.ChangePage(i3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m104682x(OnboardingComponent onboardingComponent, boolean z2) {
        onboardingComponent.m104513i(new OnboardingStore.Intent.ChangePagesMode(z2));
        return Unit.f175455a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m104683o((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x0225  */
    /* JADX WARN: Code duplicated, block: B:81:0x024a  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public final void m104683o(PaddingValues innerPadding, Composer composer, int i3) {
        int i4;
        LanguagePickerState languagePickerState;
        LanguagePickerState languagePickerState2;
        final OnboardingComponent onboardingComponent;
        boolean zMo14911N;
        Object objMo14909L;
        boolean zMo14935p;
        Object objMo14909L2;
        boolean zMo14911N2;
        Object objMo14909L3;
        Intrinsics.m151744j(innerPadding, "innerPadding");
        if ((i3 & 6) == 0) {
            i4 = i3 | (composer.mo14935p(innerPadding) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i4 & 19) == 18 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(541960015, i4, -1, "com.kursx.smartbook.onboarding.view.OnboardingScreen.<anonymous> (OnboardingScreen.kt:30)");
        }
        final State stateM15819b = SnapshotStateKt.m15819b(this.f112154b.getState(), null, composer, 0, 1);
        OnboardingStore.State stateM104679p = m104679p(stateM15819b);
        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, innerPadding);
        LanguageString languageString = this.f112154b.getLanguageString();
        composer.mo14936q(-796990604);
        boolean zMo14911N3 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent2 = this.f112154b;
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14911N3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
            objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.onboarding.view.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OnboardingScreenKt$OnboardingScreen$2.m104662A(onboardingComponent2);
                }
            };
            composer.mo14902E(objMo14909L4);
        }
        Function0 function0 = (Function0) objMo14909L4;
        composer.mo14933n();
        composer.mo14936q(-796987212);
        boolean zMo14911N4 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent3 = this.f112154b;
        Object objMo14909L5 = composer.mo14909L();
        if (zMo14911N4 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
            objMo14909L5 = new Function0() { // from class: com.kursx.smartbook.onboarding.view.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OnboardingScreenKt$OnboardingScreen$2.m104666M(onboardingComponent3);
                }
            };
            composer.mo14902E(objMo14909L5);
        }
        Function0 function1 = (Function0) objMo14909L5;
        composer.mo14933n();
        composer.mo14936q(-796983838);
        boolean zMo14911N5 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent4 = this.f112154b;
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N5 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
            objMo14909L6 = new Function0() { // from class: com.kursx.smartbook.onboarding.view.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OnboardingScreenKt$OnboardingScreen$2.m104667O(onboardingComponent4);
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        Function0 function2 = (Function0) objMo14909L6;
        composer.mo14933n();
        composer.mo14936q(-796979870);
        boolean zMo14911N6 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent5 = this.f112154b;
        Object objMo14909L7 = composer.mo14909L();
        if (zMo14911N6 || objMo14909L7 == Composer.INSTANCE.m14946a()) {
            objMo14909L7 = new Function0() { // from class: com.kursx.smartbook.onboarding.view.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OnboardingScreenKt$OnboardingScreen$2.m104668R(onboardingComponent5);
                }
            };
            composer.mo14902E(objMo14909L7);
        }
        Function0 function3 = (Function0) objMo14909L7;
        composer.mo14933n();
        composer.mo14936q(-796975924);
        boolean zMo14911N7 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent6 = this.f112154b;
        Object objMo14909L8 = composer.mo14909L();
        if (zMo14911N7 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
            objMo14909L8 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OnboardingScreenKt$OnboardingScreen$2.m104680t(onboardingComponent6, ((Integer) obj).intValue());
                }
            };
            composer.mo14902E(objMo14909L8);
        }
        Function1 function4 = (Function1) objMo14909L8;
        composer.mo14933n();
        composer.mo14936q(-796968248);
        boolean zMo14911N8 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent7 = this.f112154b;
        Object objMo14909L9 = composer.mo14909L();
        if (zMo14911N8 || objMo14909L9 == Composer.INSTANCE.m14946a()) {
            objMo14909L9 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OnboardingScreenKt$OnboardingScreen$2.m104681u(onboardingComponent7, ((Integer) obj).intValue());
                }
            };
            composer.mo14902E(objMo14909L9);
        }
        Function1 function5 = (Function1) objMo14909L9;
        composer.mo14933n();
        composer.mo14936q(-796964019);
        boolean zMo14911N9 = composer.mo14911N(this.f112154b);
        final OnboardingComponent onboardingComponent8 = this.f112154b;
        Object objMo14909L10 = composer.mo14909L();
        if (zMo14911N9 || objMo14909L10 == Composer.INSTANCE.m14946a()) {
            objMo14909L10 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OnboardingScreenKt$OnboardingScreen$2.m104682x(onboardingComponent8, ((Boolean) obj).booleanValue());
                }
            };
            composer.mo14902E(objMo14909L10);
        }
        composer.mo14933n();
        OnboardingScreenContentKt.m104641w(stateM104679p, languageString, function0, function1, function2, function3, function4, function5, (Function1) objMo14909L10, modifierM5390h, composer, 0, 0);
        OnboardingStore.State stateM104679p2 = m104679p(stateM15819b);
        if (!(stateM104679p2 instanceof OnboardingStore.State.FirstPage)) {
            if (stateM104679p2 instanceof OnboardingStore.State.SecondPage) {
                languagePickerState2 = ((OnboardingStore.State.SecondPage) stateM104679p2).getLanguagePickerState();
            } else {
                languagePickerState = null;
            }
            if (languagePickerState != null) {
                onboardingComponent = this.f112154b;
                LanguageString languageString2 = onboardingComponent.getLanguageString();
                composer.mo14936q(1574681769);
                zMo14911N = composer.mo14911N(onboardingComponent);
                objMo14909L = composer.mo14909L();
                if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.onboarding.view.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OnboardingScreenKt$OnboardingScreen$2.m104663C(onboardingComponent);
                        }
                    };
                    composer.mo14902E(objMo14909L);
                }
                Function0 function6 = (Function0) objMo14909L;
                composer.mo14933n();
                composer.mo14936q(1574656767);
                zMo14935p = composer.mo14935p(stateM15819b) | composer.mo14911N(onboardingComponent);
                objMo14909L2 = composer.mo14909L();
                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenKt$OnboardingScreen$2.m104664G(onboardingComponent, stateM15819b, (String) obj);
                        }
                    };
                    composer.mo14902E(objMo14909L2);
                }
                Function1 function7 = (Function1) objMo14909L2;
                composer.mo14933n();
                composer.mo14936q(1574676710);
                zMo14911N2 = composer.mo14911N(onboardingComponent);
                objMo14909L3 = composer.mo14909L();
                if (zMo14911N2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenKt$OnboardingScreen$2.m104665I(onboardingComponent, (String) obj);
                        }
                    };
                    composer.mo14902E(objMo14909L3);
                }
                composer.mo14933n();
                LanguagePickerBottomSheetKt.m111158b(languageString2, languagePickerState, function6, function7, (Function1) objMo14909L3, null, composer, LanguagePickerState.f121554c << 3, 32);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        languagePickerState2 = ((OnboardingStore.State.FirstPage) stateM104679p2).getLanguagePickerState();
        languagePickerState = languagePickerState2;
        if (languagePickerState != null) {
            onboardingComponent = this.f112154b;
            LanguageString languageString3 = onboardingComponent.getLanguageString();
            composer.mo14936q(1574681769);
            zMo14911N = composer.mo14911N(onboardingComponent);
            objMo14909L = composer.mo14909L();
            if (zMo14911N) {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.onboarding.view.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OnboardingScreenKt$OnboardingScreen$2.m104663C(onboardingComponent);
                    }
                };
                composer.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.onboarding.view.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OnboardingScreenKt$OnboardingScreen$2.m104663C(onboardingComponent);
                    }
                };
                composer.mo14902E(objMo14909L);
            }
            Function0 function8 = (Function0) objMo14909L;
            composer.mo14933n();
            composer.mo14936q(1574656767);
            zMo14935p = composer.mo14935p(stateM15819b) | composer.mo14911N(onboardingComponent);
            objMo14909L2 = composer.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenKt$OnboardingScreen$2.m104664G(onboardingComponent, stateM15819b, (String) obj);
                    }
                };
                composer.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenKt$OnboardingScreen$2.m104664G(onboardingComponent, stateM15819b, (String) obj);
                    }
                };
                composer.mo14902E(objMo14909L2);
            }
            Function1 function9 = (Function1) objMo14909L2;
            composer.mo14933n();
            composer.mo14936q(1574676710);
            zMo14911N2 = composer.mo14911N(onboardingComponent);
            objMo14909L3 = composer.mo14909L();
            if (zMo14911N2) {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenKt$OnboardingScreen$2.m104665I(onboardingComponent, (String) obj);
                    }
                };
                composer.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenKt$OnboardingScreen$2.m104665I(onboardingComponent, (String) obj);
                    }
                };
                composer.mo14902E(objMo14909L3);
            }
            composer.mo14933n();
            LanguagePickerBottomSheetKt.m111158b(languageString3, languagePickerState, function8, function9, (Function1) objMo14909L3, null, composer, LanguagePickerState.f121554c << 3, 32);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }
}
