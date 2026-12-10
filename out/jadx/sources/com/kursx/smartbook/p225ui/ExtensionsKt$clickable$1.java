package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.RippleKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@SourceDebugExtension
public final class ExtensionsKt$clickable$1 implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function0 f121270b;

    /* JADX INFO: renamed from: b */
    public final Modifier m111052b(Modifier composed, Composer composer, int i3) {
        Intrinsics.m151744j(composed, "$this$composed");
        composer.mo14936q(-760989790);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-760989790, i3, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
        }
        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
        composer.mo14936q(-2104082088);
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = InteractionSourceKt.m4968a();
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        final Function0 function0 = this.f121270b;
        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.ui.ExtensionsKt$clickable$1.2
            /* JADX INFO: renamed from: b */
            public final void m111053b() {
                function0.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m111053b();
                return Unit.f175455a;
            }
        });
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM3945a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m111052b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
