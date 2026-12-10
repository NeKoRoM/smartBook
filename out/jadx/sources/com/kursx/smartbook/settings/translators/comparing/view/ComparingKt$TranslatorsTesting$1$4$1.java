package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.kursx.smartbook.settings.translators.comparing.ComparingState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ComparingKt$TranslatorsTesting$1$4$1 implements Function1<LazyListScope, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ComparingState f116817b;

    ComparingKt$TranslatorsTesting$1$4$1(ComparingState comparingState) {
        this.f116817b = comparingState;
    }

    /* JADX INFO: renamed from: b */
    public final void m107897b(LazyListScope LazyColumn) {
        Intrinsics.m151744j(LazyColumn, "$this$LazyColumn");
        final List translations = this.f116817b.getTranslations();
        final ComparingState comparingState = this.f116817b;
        LazyColumn.mo5750c(translations.size(), null, new Function1<Integer, Object>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$1$4$1$invoke$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m107899b(int i3) {
                translations.get(i3);
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m107899b(((Number) obj).intValue());
            }
        }, ComposableLambdaKt.m16514c(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$1$4$1$invoke$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final void m107900b(LazyItemScope lazyItemScope, int i3, Composer composer, int i4) {
                int i5;
                if ((i4 & 6) == 0) {
                    i5 = (composer.mo14935p(lazyItemScope) ? 4 : 2) | i4;
                } else {
                    i5 = i4;
                }
                if ((i4 & 48) == 0) {
                    i5 |= composer.mo14940u(i3) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1091073711, i5, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                ComparingState.Translation translation = (ComparingState.Translation) translations.get(i3);
                composer.mo14936q(-130800331);
                ComparingItemKt.m107881g(translation, i3 < comparingState.getTranslations().size() - 1, composer, 0);
                composer.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                m107900b((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        }));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m107897b((LazyListScope) obj);
        return Unit.f175455a;
    }
}
