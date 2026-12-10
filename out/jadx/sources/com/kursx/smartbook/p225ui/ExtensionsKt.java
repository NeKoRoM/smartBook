package com.kursx.smartbook.p225ui;

import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "", "onClick", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m111051a(Modifier modifier, Function0 onClick, Composer composer, int i3) {
        Intrinsics.m151744j(modifier, "<this>");
        Intrinsics.m151744j(onClick, "onClick");
        composer.mo14936q(854563739);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(854563739, i3, -1, "com.kursx.smartbook.ui.noRippleClickable (Extensions.kt:14)");
        }
        Modifier modifierM16932c = ComposedModifierKt.m16932c(modifier, null, new ExtensionsKt$noRippleClickable$1(onClick), 1, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM16932c;
    }
}
