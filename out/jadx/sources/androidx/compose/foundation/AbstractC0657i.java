package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;

/* JADX INFO: renamed from: androidx.compose.foundation.i */
/* JADX INFO: loaded from: classes14.dex */
public abstract /* synthetic */ class AbstractC0657i {
    /* JADX INFO: renamed from: a */
    public static IndicationInstance m4957a(Indication indication, InteractionSource interactionSource, Composer composer, int i3) {
        composer.mo14936q(1257603829);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1257603829, i3, -1, "androidx.compose.foundation.Indication.rememberUpdatedInstance (Indication.kt:75)");
        }
        NoIndicationInstance noIndicationInstance = NoIndicationInstance.f5968b;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return noIndicationInstance;
    }
}
