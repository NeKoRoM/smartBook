package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$PageModeKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$PageModeKt f121254a = new ComposableSingletons$PageModeKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f121255b = ComposableLambdaKt.m16514c(-357435632, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.ComposableSingletons$PageModeKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m111030b(ColumnScope columnScope, Composer composer, int i3) {
            Intrinsics.m151744j(columnScope, "<this>");
            if ((i3 & 17) == 16 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-357435632, i3, -1, "com.kursx.smartbook.ui.ComposableSingletons$PageModeKt.lambda-1.<anonymous> (PageMode.kt:32)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m111030b((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m111029a() {
        return f121255b;
    }
}
