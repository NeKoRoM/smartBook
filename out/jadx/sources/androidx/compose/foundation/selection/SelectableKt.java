package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aT\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "selected", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/Indication;", "indication", "enabled", "Landroidx/compose/ui/semantics/Role;", "role", "Lkotlin/Function0;", "", "onClick", "a", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectableKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m6835a(Modifier modifier, final boolean z2, MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z3, final Role role, final Function0 function0) {
        Modifier modifierMo2732j0;
        if (indication instanceof IndicationNodeFactory) {
            modifierMo2732j0 = new SelectableElement(z2, mutableInteractionSource, (IndicationNodeFactory) indication, z3, role, function0, null);
        } else if (indication == null) {
            modifierMo2732j0 = new SelectableElement(z2, mutableInteractionSource, null, z3, role, function0, null);
        } else {
            modifierMo2732j0 = mutableInteractionSource != null ? IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource, indication).mo2732j0(new SelectableElement(z2, mutableInteractionSource, null, z3, role, function0, null)) : ComposedModifierKt.m16932c(Modifier.INSTANCE, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.selection.SelectableKt$selectable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final Modifier m6838b(Modifier modifier2, Composer composer, int i3) {
                    composer.mo14936q(-1525724089);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1525724089, i3, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
                    }
                    Object objMo14909L = composer.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer.mo14902E(objMo14909L);
                    }
                    MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objMo14909L;
                    Modifier modifierMo2732j1 = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource2, indication).mo2732j0(new SelectableElement(z2, mutableInteractionSource2, null, z3, role, function0, null));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return modifierMo2732j1;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m6838b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
        }
        return modifier.mo2732j0(modifierMo2732j0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m6836b(Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z3, Role role, Function0 function0, int i3, Object obj) {
        boolean z4 = (i3 & 8) != 0 ? true : z3;
        if ((i3 & 16) != 0) {
            role = null;
        }
        return m6835a(modifier, z2, mutableInteractionSource, indication, z4, role, function0);
    }
}
