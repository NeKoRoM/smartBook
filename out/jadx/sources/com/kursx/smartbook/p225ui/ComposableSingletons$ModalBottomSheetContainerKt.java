package com.kursx.smartbook.p225ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$ModalBottomSheetContainerKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$ModalBottomSheetContainerKt f121251a = new ComposableSingletons$ModalBottomSheetContainerKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f121252b = ComposableLambdaKt.m16514c(-182554231, false, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ComposableSingletons$ModalBottomSheetContainerKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m111028b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-182554231, i3, -1, "com.kursx.smartbook.ui.ComposableSingletons$ModalBottomSheetContainerKt.lambda-1.<anonymous> (ModalBottomSheetContainer.kt:36)");
            }
            DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composer, 0, 31);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m111028b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m111027a() {
        return f121252b;
    }
}
