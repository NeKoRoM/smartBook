package com.kursx.smartbook.known.words.view;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.entities.Language;
import com.kursx.smartbook.known.words.component.KnownWordsComponent;
import com.kursx.smartbook.known.words.store.KnownWordsStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class KnownWordsScreenKt$KnownWordsScreen$2 implements Function3<PaddingValues, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ KnownWordsComponent f110915b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Modifier f110916c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function2 f110917d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Function0 f110918f;

    KnownWordsScreenKt$KnownWordsScreen$2(KnownWordsComponent knownWordsComponent, Modifier modifier, Function2 function2, Function0 function0) {
        this.f110915b = knownWordsComponent;
        this.f110916c = modifier;
        this.f110917d = function2;
        this.f110918f = function0;
    }

    /* JADX INFO: renamed from: k */
    private static final KnownWordsStore.State m103920k(State state) {
        return (KnownWordsStore.State) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m103921l(KnownWordsComponent knownWordsComponent, Language language, String it) {
        Intrinsics.m151744j(it, "it");
        knownWordsComponent.m103780h(new KnownWordsStore.Intent.Remove(language.getId(), it));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m103922m(KnownWordsComponent knownWordsComponent, String it) {
        Intrinsics.m151744j(it, "it");
        knownWordsComponent.m103780h(new KnownWordsStore.Intent.ShowWords(it));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m103923n(KnownWordsComponent knownWordsComponent, boolean z2) {
        knownWordsComponent.m103780h(new KnownWordsStore.Intent.ChangeHighlightSetting(z2));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m103924o(KnownWordsComponent knownWordsComponent, Language language) {
        knownWordsComponent.m103781i(new KnownWordsComponent.Output.ShowInput(language.getId()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m103925p(Function2 function2, Language language, State state) {
        function2.invoke(language.getId(), CollectionsKt.m151091E0(m103920k(state).getWords(), "\n", null, null, 0, null, null, 62, null));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    public final void m103926i(PaddingValues innerPadding, Composer composer, int i3) {
        int i4;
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
            ComposerKt.m15078S(-2104080499, i4, -1, "com.kursx.smartbook.known.words.view.KnownWordsScreen.<anonymous> (KnownWordsScreen.kt:37)");
        }
        final State stateM15819b = SnapshotStateKt.m15819b(this.f110915b.getState(), null, composer, 0, 1);
        List languages = m103920k(stateM15819b).getLanguages();
        if (!languages.isEmpty()) {
            final Language language = m103920k(stateM15819b).getLanguage();
            if (language == null) {
                language = (Language) CollectionsKt.m151148u0(languages);
            }
            boolean highlightSetting = m103920k(stateM15819b).getHighlightSetting();
            Language language2 = m103920k(stateM15819b).getLanguages().size() > 1 ? language : null;
            List words = m103920k(stateM15819b).getWords();
            List languages2 = m103920k(stateM15819b).getLanguages();
            boolean loading = m103920k(stateM15819b).getLoading();
            Modifier modifierM5390h = PaddingKt.m5390h(this.f110916c, innerPadding);
            ColorPreferences colorPreferences = this.f110915b.getColorPreferences();
            boolean isPremium = m103920k(stateM15819b).getIsPremium();
            composer.mo14936q(-565289212);
            boolean zMo14911N = composer.mo14911N(this.f110915b);
            final KnownWordsComponent knownWordsComponent = this.f110915b;
            Object objMo14909L = composer.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.known.words.view.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KnownWordsScreenKt$KnownWordsScreen$2.m103922m(knownWordsComponent, (String) obj);
                    }
                };
                composer.mo14902E(objMo14909L);
            }
            Function1 function1 = (Function1) objMo14909L;
            composer.mo14933n();
            composer.mo14936q(-565277743);
            boolean zMo14911N2 = composer.mo14911N(this.f110915b);
            final KnownWordsComponent knownWordsComponent2 = this.f110915b;
            Object objMo14909L2 = composer.mo14909L();
            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.known.words.view.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KnownWordsScreenKt$KnownWordsScreen$2.m103923n(knownWordsComponent2, ((Boolean) obj).booleanValue());
                    }
                };
                composer.mo14902E(objMo14909L2);
            }
            Function1 function2 = (Function1) objMo14909L2;
            composer.mo14933n();
            composer.mo14936q(-565287255);
            boolean zMo14911N3 = composer.mo14911N(this.f110915b) | composer.mo14911N(language);
            final KnownWordsComponent knownWordsComponent3 = this.f110915b;
            Object objMo14909L3 = composer.mo14909L();
            if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.known.words.view.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KnownWordsScreenKt$KnownWordsScreen$2.m103924o(knownWordsComponent3, language);
                    }
                };
                composer.mo14902E(objMo14909L3);
            }
            Function0 function0 = (Function0) objMo14909L3;
            composer.mo14933n();
            composer.mo14936q(-565284073);
            boolean zMo14935p = composer.mo14935p(this.f110917d) | composer.mo14911N(language) | composer.mo14935p(stateM15819b);
            final Function2 function3 = this.f110917d;
            Object objMo14909L4 = composer.mo14909L();
            if (zMo14935p || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                objMo14909L4 = new Function0() { // from class: com.kursx.smartbook.known.words.view.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KnownWordsScreenKt$KnownWordsScreen$2.m103925p(function3, language, stateM15819b);
                    }
                };
                composer.mo14902E(objMo14909L4);
            }
            Function0 function4 = (Function0) objMo14909L4;
            composer.mo14933n();
            composer.mo14936q(-565281307);
            boolean zMo14911N4 = composer.mo14911N(this.f110915b) | composer.mo14911N(language);
            final KnownWordsComponent knownWordsComponent4 = this.f110915b;
            Object objMo14909L5 = composer.mo14909L();
            if (zMo14911N4 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                objMo14909L5 = new Function1() { // from class: com.kursx.smartbook.known.words.view.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KnownWordsScreenKt$KnownWordsScreen$2.m103921l(knownWordsComponent4, language, (String) obj);
                    }
                };
                composer.mo14902E(objMo14909L5);
            }
            composer.mo14933n();
            KnownWordsContentKt.m103900f(highlightSetting, colorPreferences, isPremium, language2, loading, words, languages2, function1, function2, function0, function4, (Function1) objMo14909L5, this.f110918f, modifierM5390h, composer, ColorPreferences.f107054e << 3, 0, 0);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m103926i((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
