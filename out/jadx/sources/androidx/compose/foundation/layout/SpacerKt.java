package androidx.compose.foundation.layout;

import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SpacerKt {
    /* JADX INFO: renamed from: a */
    public static final void m5502a(Modifier modifier, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-72882467, i3, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:38)");
        }
        SpacerMeasurePolicy spacerMeasurePolicy = SpacerMeasurePolicy.f7777a;
        int iM14891a = ComposablesKt.m14891a(composer, 0);
        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, modifier);
        CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion.m19969a();
        if (!(composer.mo14945z() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composer.mo14928i();
        if (composer.mo14943x()) {
            composer.mo14915R(function0M19969a);
        } else {
            composer.mo14924e();
        }
        Composer composerM15873a = Updater.m15873a(composer);
        Updater.m15877e(composerM15873a, spacerMeasurePolicy, companion.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
        Function2 function2M19970b = companion.m19970b();
        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        composer.mo14926g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }
}
