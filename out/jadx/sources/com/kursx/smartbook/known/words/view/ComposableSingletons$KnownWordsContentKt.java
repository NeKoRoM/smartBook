package com.kursx.smartbook.known.words.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$KnownWordsContentKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$KnownWordsContentKt f110906a = new ComposableSingletons$KnownWordsContentKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f110907b = ComposableLambdaKt.m16514c(-1140765237, false, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.known.words.view.ComposableSingletons$KnownWordsContentKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m103894b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1140765237, i3, -1, "com.kursx.smartbook.known.words.view.ComposableSingletons$KnownWordsContentKt.lambda-1.<anonymous> (KnownWordsContent.kt:168)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m103894b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m103893a() {
        return f110907b;
    }
}
