package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$TitleBarKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$TitleBarKt f121257a = new ComposableSingletons$TitleBarKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f121258b = ComposableLambdaKt.m16514c(-1411797336, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ComposableSingletons$TitleBarKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m111032b(RowScope rowScope, Composer composer, int i3) {
            Intrinsics.m151744j(rowScope, "<this>");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1411797336, i3, -1, "com.kursx.smartbook.ui.ComposableSingletons$TitleBarKt.lambda-1.<anonymous> (TitleBar.kt:34)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m111032b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m111031a() {
        return f121258b;
    }
}
