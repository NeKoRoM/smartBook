package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aF\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aZ\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aT\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "value", "enabled", "Landroidx/compose/ui/semantics/Role;", "role", "Lkotlin/Function1;", "", "onValueChange", "c", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/Indication;", "indication", "a", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/state/ToggleableState;", "state", "Lkotlin/Function0;", "onClick", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/state/ToggleableState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ToggleableKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m6843a(Modifier modifier, final boolean z2, MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z3, final Role role, final Function1 function1) {
        Modifier modifierM16932c;
        if (indication instanceof IndicationNodeFactory) {
            modifierM16932c = new ToggleableElement(z2, mutableInteractionSource, (IndicationNodeFactory) indication, z3, role, function1, null);
        } else if (indication == null) {
            modifierM16932c = new ToggleableElement(z2, mutableInteractionSource, null, z3, role, function1, null);
        } else if (mutableInteractionSource != null) {
            modifierM16932c = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource, indication).mo2732j0(new ToggleableElement(z2, mutableInteractionSource, null, z3, role, function1, null));
        } else {
            modifierM16932c = ComposedModifierKt.m16932c(Modifier.INSTANCE, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final Modifier m6849b(Modifier modifier2, Composer composer, int i3) {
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
                    Modifier modifierMo2732j0 = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource2, indication).mo2732j0(new ToggleableElement(z2, mutableInteractionSource2, null, z3, role, function1, null));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return modifierMo2732j0;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m6849b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
        }
        return modifier.mo2732j0(modifierM16932c);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m6844b(Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z3, Role role, Function1 function1, int i3, Object obj) {
        boolean z4 = (i3 & 8) != 0 ? true : z3;
        if ((i3 & 16) != 0) {
            role = null;
        }
        return m6843a(modifier, z2, mutableInteractionSource, indication, z4, role, function1);
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m6845c(Modifier modifier, final boolean z2, final boolean z3, final Role role, final Function1 function1) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable-XHw0xAI$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m6850b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("toggleable");
                inspectorInfo.getProperties().m21411c("value", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z3));
                inspectorInfo.getProperties().m21411c("role", role);
                inspectorInfo.getProperties().m21411c("onValueChange", function1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m6850b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m6848b(Modifier modifier2, Composer composer, int i3) {
                MutableInteractionSource mutableInteractionSource;
                composer.mo14936q(290332169);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(290332169, i3, -1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:74)");
                }
                Indication indication = (Indication) composer.mo14900C(IndicationKt.m4096a());
                if (indication instanceof IndicationNodeFactory) {
                    composer.mo14936q(-2130154122);
                    composer.mo14933n();
                    mutableInteractionSource = null;
                } else {
                    composer.mo14936q(-2130046149);
                    Object objMo14909L = composer.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                    composer.mo14933n();
                }
                Modifier modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource, indication, z3, role, function1);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM6843a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m6848b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Modifier m6846d(Modifier modifier, boolean z2, boolean z3, Role role, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z3 = true;
        }
        if ((i3 & 4) != 0) {
            role = null;
        }
        return m6845c(modifier, z2, z3, role, function1);
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m6847e(Modifier modifier, final ToggleableState toggleableState, MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z2, final Role role, final Function0 function0) {
        Modifier modifierM16932c;
        if (indication instanceof IndicationNodeFactory) {
            modifierM16932c = new TriStateToggleableElement(toggleableState, mutableInteractionSource, (IndicationNodeFactory) indication, z2, role, function0, null);
        } else if (indication == null) {
            modifierM16932c = new TriStateToggleableElement(toggleableState, mutableInteractionSource, null, z2, role, function0, null);
        } else if (mutableInteractionSource != null) {
            modifierM16932c = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource, indication).mo2732j0(new TriStateToggleableElement(toggleableState, mutableInteractionSource, null, z2, role, function0, null));
        } else {
            modifierM16932c = ComposedModifierKt.m16932c(Modifier.INSTANCE, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final Modifier m6852b(Modifier modifier2, Composer composer, int i3) {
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
                    Modifier modifierMo2732j0 = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource2, indication).mo2732j0(new TriStateToggleableElement(toggleableState, mutableInteractionSource2, null, z2, role, function0, null));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return modifierMo2732j0;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m6852b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
        }
        return modifier.mo2732j0(modifierM16932c);
    }
}
