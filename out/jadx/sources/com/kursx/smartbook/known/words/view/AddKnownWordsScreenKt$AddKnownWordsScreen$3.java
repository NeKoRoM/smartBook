package com.kursx.smartbook.known.words.view;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.kursx.smartbook.known.words.add.AddKnownWordsStore;
import com.kursx.smartbook.known.words.component.AddKnownWordsComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class AddKnownWordsScreenKt$AddKnownWordsScreen$3 implements Function3<PaddingValues, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AddKnownWordsComponent f110895b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function2 f110896c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Modifier f110897d;

    AddKnownWordsScreenKt$AddKnownWordsScreen$3(AddKnownWordsComponent addKnownWordsComponent, Function2 function2, Modifier modifier) {
        this.f110895b = addKnownWordsComponent;
        this.f110896c = function2;
        this.f110897d = modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final AddKnownWordsStore.State m103887h(State state) {
        return (AddKnownWordsStore.State) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m103888i(AddKnownWordsComponent addKnownWordsComponent, State state, String it) {
        Intrinsics.m151744j(it, "it");
        addKnownWordsComponent.m103773h(new AddKnownWordsStore.Intent.SaveWords(m103887h(state).getLanguage(), it));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m103889k(AddKnownWordsComponent addKnownWordsComponent, State state, String it) {
        Intrinsics.m151744j(it, "it");
        addKnownWordsComponent.m103773h(new AddKnownWordsStore.Intent.ParseBigText(m103887h(state).getLanguage(), it));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public final void m103890g(PaddingValues innerPadding, Composer composer, int i3) {
        Intrinsics.m151744j(innerPadding, "innerPadding");
        if ((i3 & 6) == 0) {
            i3 |= composer.mo14935p(innerPadding) ? 4 : 2;
        }
        if ((i3 & 19) == 18 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1006543427, i3, -1, "com.kursx.smartbook.known.words.view.AddKnownWordsScreen.<anonymous> (AddKnownWordsScreen.kt:52)");
        }
        final State stateM15819b = SnapshotStateKt.m15819b(this.f110895b.getState(), null, composer, 0, 1);
        String text = m103887h(stateM15819b).getText();
        boolean loading = m103887h(stateM15819b).getLoading();
        composer.mo14936q(302074711);
        boolean zMo14911N = composer.mo14911N(this.f110895b) | composer.mo14935p(stateM15819b);
        final AddKnownWordsComponent addKnownWordsComponent = this.f110895b;
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1() { // from class: com.kursx.smartbook.known.words.view.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddKnownWordsScreenKt$AddKnownWordsScreen$3.m103888i(addKnownWordsComponent, stateM15819b, (String) obj);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function1 function1 = (Function1) objMo14909L;
        composer.mo14933n();
        composer.mo14936q(302077336);
        boolean zMo14911N2 = composer.mo14911N(this.f110895b) | composer.mo14911N(this.f110896c) | composer.mo14935p(stateM15819b);
        AddKnownWordsComponent addKnownWordsComponent2 = this.f110895b;
        Function2 function2 = this.f110896c;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new AddKnownWordsScreenKt$AddKnownWordsScreen$3$2$1(addKnownWordsComponent2, function2, stateM15819b, null);
            composer.mo14902E(objMo14909L2);
        }
        Function1 function3 = (Function1) objMo14909L2;
        composer.mo14933n();
        composer.mo14936q(302079962);
        boolean zMo14911N3 = composer.mo14911N(this.f110895b) | composer.mo14935p(stateM15819b);
        final AddKnownWordsComponent addKnownWordsComponent3 = this.f110895b;
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14911N3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
            objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.known.words.view.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AddKnownWordsScreenKt$AddKnownWordsScreen$3.m103889k(addKnownWordsComponent3, stateM15819b, (String) obj);
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        composer.mo14933n();
        AddKnowWordsContentKt.m103870e(text, loading, function1, function3, (Function1) objMo14909L3, PaddingKt.m5390h(this.f110897d, innerPadding), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m103890g((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
