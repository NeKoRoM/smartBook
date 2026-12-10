package com.kursx.smartbook.settings.language;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.kursx.smartbook.p225ui.picker.language.LanguagePickerBottomSheetKt;
import com.kursx.smartbook.p225ui.picker.language.LanguagePickerState;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.LanguageStorage;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class LanguagePickerFragment$onCreateView$1$1 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ LanguagePickerFragment f116178b;

    LanguagePickerFragment$onCreateView$1$1(LanguagePickerFragment languagePickerFragment) {
        this.f116178b = languagePickerFragment;
    }

    /* JADX INFO: renamed from: h */
    private static final LanguagePickerState m107284h(State state) {
        return (LanguagePickerState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m107285i(LanguagePickerFragment languagePickerFragment) {
        FragmentManager supportFragmentManager = languagePickerFragment.requireActivity().getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.mo30765r(languagePickerFragment);
        fragmentTransactionM31024q.mo30758j();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m107286k(LanguagePickerFragment languagePickerFragment, String language) {
        Intrinsics.m151744j(language, "language");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(languagePickerFragment), null, null, new LanguagePickerFragment$onCreateView$1$1$2$1$1(languagePickerFragment, language, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m107287l(LanguagePickerFragment languagePickerFragment, String language) {
        Intrinsics.m151744j(language, "language");
        languagePickerFragment.m107279Y().m104931C(SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, CollectionsKt.m151091E0(CollectionsKt.m151103Q0(languagePickerFragment.m107276a0(), language), StringUtils.COMMA, null, null, 0, null, null, 62, null));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public final void m107288g(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2103400859, i3, -1, "com.kursx.smartbook.settings.language.LanguagePickerFragment.onCreateView.<anonymous>.<anonymous> (LanguagePickerFragment.kt:48)");
        }
        State stateM15819b = SnapshotStateKt.m15819b(this.f116178b.m107275Z(), null, composer, 0, 1);
        LanguageStorage languageStorageM107278X = this.f116178b.m107278X();
        LanguagePickerState languagePickerStateM107284h = m107284h(stateM15819b);
        composer.mo14936q(-238315764);
        boolean zMo14911N = composer.mo14911N(this.f116178b);
        final LanguagePickerFragment languagePickerFragment = this.f116178b;
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.settings.language.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LanguagePickerFragment$onCreateView$1$1.m107285i(languagePickerFragment);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function0 function0 = (Function0) objMo14909L;
        composer.mo14933n();
        composer.mo14936q(-238308859);
        boolean zMo14911N2 = composer.mo14911N(this.f116178b);
        final LanguagePickerFragment languagePickerFragment2 = this.f116178b;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.settings.language.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LanguagePickerFragment$onCreateView$1$1.m107286k(languagePickerFragment2, (String) obj);
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        Function1 function1 = (Function1) objMo14909L2;
        composer.mo14933n();
        composer.mo14936q(-238292483);
        boolean zMo14911N3 = composer.mo14911N(this.f116178b);
        final LanguagePickerFragment languagePickerFragment3 = this.f116178b;
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
            objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.settings.language.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LanguagePickerFragment$onCreateView$1$1.m107287l(languagePickerFragment3, (String) obj);
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        composer.mo14933n();
        LanguagePickerBottomSheetKt.m111158b(languageStorageM107278X, languagePickerStateM107284h, function0, function1, (Function1) objMo14909L3, null, composer, LanguagePickerState.f121554c << 3, 32);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m107288g((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
