package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ExtensionsKt$noRippleClickable$1 implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f121275b;

    ExtensionsKt$noRippleClickable$1(Function0 function0) {
        this.f121275b = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111056f(Function0 function0) {
        function0.invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final Modifier m111057c(Modifier composed, Composer composer, int i3) {
        Intrinsics.m151744j(composed, "$this$composed");
        composer.mo14936q(-1863670573);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1863670573, i3, -1, "com.kursx.smartbook.ui.noRippleClickable.<anonymous> (Extensions.kt:15)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.mo14936q(1953637351);
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion2 = Composer.INSTANCE;
        if (objMo14909L == companion2.m14946a()) {
            objMo14909L = InteractionSourceKt.m4968a();
            composer.mo14902E(objMo14909L);
        }
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L;
        composer.mo14933n();
        composer.mo14936q(1953638809);
        boolean zMo14935p = composer.mo14935p(this.f121275b);
        final Function0 function0 = this.f121275b;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14935p || objMo14909L2 == companion2.m14946a()) {
            objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ExtensionsKt$noRippleClickable$1.m111056f(function0);
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        composer.mo14933n();
        Modifier modifierM3945a = ClickableKt.m3945a(companion, mutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) objMo14909L2);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM3945a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m111057c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
