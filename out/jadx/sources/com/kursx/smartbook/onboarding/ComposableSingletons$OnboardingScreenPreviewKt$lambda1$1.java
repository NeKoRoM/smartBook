package com.kursx.smartbook.onboarding;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt;
import com.kursx.smartbook.strings.LanguageString;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: com.kursx.smartbook.onboarding.ComposableSingletons$OnboardingScreenPreviewKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    public static final ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1 f112002b = new ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1();

    ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m104499m() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m104500n(int i3) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m104501o(boolean z2) {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m104502p() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m104503t() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m104504u() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m104505x(int i3) {
        return Unit.f175455a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m104506l((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    public final void m104506l(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-677152816, i3, -1, "com.kursx.smartbook.onboarding.ComposableSingletons$OnboardingScreenPreviewKt.lambda-1.<anonymous> (OnboardingScreenPreview.kt:12)");
        }
        OnboardingStore.State.SecondPage secondPage = new OnboardingStore.State.SecondPage(2, CollectionsKt.m151042n(), true, null, 8, null);
        LanguageString languageString = new LanguageString() { // from class: com.kursx.smartbook.onboarding.ComposableSingletons$OnboardingScreenPreviewKt$lambda-1$1.1
            @Override // com.kursx.smartbook.strings.LanguageString
            /* JADX INFO: renamed from: a */
            public String mo104507a(String key) {
                Intrinsics.m151744j(key, "key");
                return "";
            }

            @Override // com.kursx.smartbook.strings.LanguageString
            public ArrayList getKeys() {
                return new ArrayList();
            }
        };
        composer.mo14936q(528597878);
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.onboarding.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104499m();
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function0 function0 = (Function0) objMo14909L;
        composer.mo14933n();
        composer.mo14936q(528598838);
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.onboarding.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104502p();
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        Function0 function1 = (Function0) objMo14909L2;
        composer.mo14933n();
        composer.mo14936q(528599766);
        Object objMo14909L3 = composer.mo14909L();
        if (objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.onboarding.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104503t();
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        Function0 function2 = (Function0) objMo14909L3;
        composer.mo14933n();
        composer.mo14936q(528600854);
        Object objMo14909L4 = composer.mo14909L();
        if (objMo14909L4 == companion.m14946a()) {
            objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.onboarding.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104504u();
                }
            };
            composer.mo14902E(objMo14909L4);
        }
        Function0 function3 = (Function0) objMo14909L4;
        composer.mo14933n();
        composer.mo14936q(528601910);
        Object objMo14909L5 = composer.mo14909L();
        if (objMo14909L5 == companion.m14946a()) {
            objMo14909L5 = new Function1() { // from class: com.kursx.smartbook.onboarding.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104505x(((Integer) obj).intValue());
                }
            };
            composer.mo14902E(objMo14909L5);
        }
        Function1 function4 = (Function1) objMo14909L5;
        composer.mo14933n();
        composer.mo14936q(528610422);
        Object objMo14909L6 = composer.mo14909L();
        if (objMo14909L6 == companion.m14946a()) {
            objMo14909L6 = new Function1() { // from class: com.kursx.smartbook.onboarding.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104500n(((Integer) obj).intValue());
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        Function1 function5 = (Function1) objMo14909L6;
        composer.mo14933n();
        composer.mo14936q(528611574);
        Object objMo14909L7 = composer.mo14909L();
        if (objMo14909L7 == companion.m14946a()) {
            objMo14909L7 = new Function1() { // from class: com.kursx.smartbook.onboarding.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposableSingletons$OnboardingScreenPreviewKt$lambda1$1.m104501o(((Boolean) obj).booleanValue());
                }
            };
            composer.mo14902E(objMo14909L7);
        }
        composer.mo14933n();
        OnboardingScreenContentKt.m104641w(secondPage, languageString, function0, function1, function2, function3, function4, function5, (Function1) objMo14909L7, null, composer, 115043712, 512);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }
}
