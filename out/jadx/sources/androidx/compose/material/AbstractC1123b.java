package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: androidx.compose.material.b */
/* JADX INFO: loaded from: classes12.dex */
public abstract /* synthetic */ class AbstractC1123b {
    /* JADX INFO: renamed from: a */
    public static State m10502a(TextFieldColors textFieldColors, boolean z2, boolean z3, InteractionSource interactionSource, Composer composer, int i3) {
        composer.mo14936q(-1036335134);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1036335134, i3, -1, "androidx.compose.material.TextFieldColors.leadingIconColor (TextFieldDefaults.kt:128)");
        }
        State stateMo9509b = textFieldColors.mo9509b(z2, z3, composer, (i3 & WebSocketProtocol.PAYLOAD_SHORT) | ((i3 >> 3) & 896));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return stateMo9509b;
    }
}
