package com.kursx.smartbook.known.words.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.kursx.smartbook.known.words.component.AddKnownWordsComponent;
import com.kursx.smartbook.p225ui.TitleBarKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class AddKnownWordsScreenKt$AddKnownWordsScreen$2 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AddKnownWordsComponent f110893b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ long f110894c;

    AddKnownWordsScreenKt$AddKnownWordsScreen$2(AddKnownWordsComponent addKnownWordsComponent, long j3) {
        this.f110893b = addKnownWordsComponent;
        this.f110894c = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m103882f(AddKnownWordsComponent addKnownWordsComponent) {
        addKnownWordsComponent.m103774i(AddKnownWordsComponent.Output.NavigateBack.f110767a);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m103883c(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1935215250, i3, -1, "com.kursx.smartbook.known.words.view.AddKnownWordsScreen.<anonymous> (AddKnownWordsScreen.kt:43)");
        }
        String strM109986d = StringResKt.m109986d(StringRes.learnt_words, new Object[0], composer, 6);
        composer.mo14936q(302063467);
        boolean zMo14911N = composer.mo14911N(this.f110893b);
        final AddKnownWordsComponent addKnownWordsComponent = this.f110893b;
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.known.words.view.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AddKnownWordsScreenKt$AddKnownWordsScreen$2.m103882f(addKnownWordsComponent);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        TitleBarKt.m111143c((Function0) objMo14909L, null, strM109986d, null, this.f110894c, composer, 0, 10);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m103883c((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
