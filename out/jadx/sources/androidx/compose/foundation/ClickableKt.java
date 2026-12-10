package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ScrollableContainerNode;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.TraversableNode;
import androidx.compose.p005ui.node.TraversableNodeKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aX\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001av\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u008a\u0001\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0001*\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/Role;", "role", "Lkotlin/Function0;", "", "onClick", "c", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/Indication;", "indication", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "onLongClickLabel", "onLongClick", "onDoubleClick", "g", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/node/TraversableNode;", "i", "(Landroidx/compose/ui/node/TraversableNode;)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ClickableKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m3945a(Modifier modifier, MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z2, final String str, final Role role, final Function0 function0) {
        Modifier modifierM16932c;
        if (indication instanceof IndicationNodeFactory) {
            modifierM16932c = new ClickableElement(mutableInteractionSource, (IndicationNodeFactory) indication, z2, str, role, function0, null);
        } else if (indication == null) {
            modifierM16932c = new ClickableElement(mutableInteractionSource, null, z2, str, role, function0, null);
        } else if (mutableInteractionSource != null) {
            modifierM16932c = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource, indication).mo2732j0(new ClickableElement(mutableInteractionSource, null, z2, str, role, function0, null));
        } else {
            modifierM16932c = ComposedModifierKt.m16932c(Modifier.INSTANCE, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ClickableKt$clickable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final Modifier m3955b(Modifier modifier2, Composer composer, int i3) {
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
                    Modifier modifierMo2732j0 = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource2, indication).mo2732j0(new ClickableElement(mutableInteractionSource2, null, z2, str, role, function0, null));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return modifierMo2732j0;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m3955b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
        }
        return modifier.mo2732j0(modifierM16932c);
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m3947c(Modifier modifier, final boolean z2, final String str, final Role role, final Function0 function0) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.ClickableKt$clickable-XHw0xAI$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3956b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("clickable");
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("onClickLabel", str);
                inspectorInfo.getProperties().m21411c("role", role);
                inspectorInfo.getProperties().m21411c("onClick", function0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3956b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ClickableKt$clickable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m3954b(Modifier modifier2, Composer composer, int i3) {
                MutableInteractionSource mutableInteractionSource;
                composer.mo14936q(-756081143);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-756081143, i3, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:112)");
                }
                Indication indication = (Indication) composer.mo14900C(IndicationKt.m4096a());
                if (indication instanceof IndicationNodeFactory) {
                    composer.mo14936q(617140216);
                    composer.mo14933n();
                    mutableInteractionSource = null;
                } else {
                    composer.mo14936q(617248189);
                    Object objMo14909L = composer.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                    composer.mo14933n();
                }
                Modifier modifierM3945a = ClickableKt.m3945a(Modifier.INSTANCE, mutableInteractionSource, indication, z2, str, role, function0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM3945a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m3954b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Modifier m3948d(Modifier modifier, boolean z2, String str, Role role, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            role = null;
        }
        return m3947c(modifier, z2, str, role, function0);
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m3949e(Modifier modifier, MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z2, final String str, final Role role, final String str2, final Function0 function0, final Function0 function1, final Function0 function2) {
        Modifier modifierM16932c;
        if (indication instanceof IndicationNodeFactory) {
            modifierM16932c = new CombinedClickableElement(mutableInteractionSource, (IndicationNodeFactory) indication, z2, str, role, function2, str2, function0, function1, null);
        } else if (indication == null) {
            modifierM16932c = new CombinedClickableElement(mutableInteractionSource, null, z2, str, role, function2, str2, function0, function1, null);
        } else if (mutableInteractionSource != null) {
            modifierM16932c = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource, indication).mo2732j0(new CombinedClickableElement(mutableInteractionSource, null, z2, str, role, function2, str2, function0, function1, null));
        } else {
            modifierM16932c = ComposedModifierKt.m16932c(Modifier.INSTANCE, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$clickableWithIndicationIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final Modifier m3959b(Modifier modifier2, Composer composer, int i3) {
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
                    Modifier modifierMo2732j0 = IndicationKt.m4097b(Modifier.INSTANCE, mutableInteractionSource2, indication).mo2732j0(new CombinedClickableElement(mutableInteractionSource2, null, z2, str, role, function2, str2, function0, function1, null));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer.mo14933n();
                    return modifierMo2732j0;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m3959b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
        }
        return modifier.mo2732j0(modifierM16932c);
    }

    /* JADX INFO: renamed from: g */
    public static final Modifier m3951g(Modifier modifier, final boolean z2, final String str, final Role role, final String str2, final Function0 function0, final Function0 function1, final Function0 function2) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.ClickableKt$combinedClickable-cJG_KMw$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3960b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("combinedClickable");
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("onClickLabel", str);
                inspectorInfo.getProperties().m21411c("role", role);
                inspectorInfo.getProperties().m21411c("onClick", function2);
                inspectorInfo.getProperties().m21411c("onDoubleClick", function1);
                inspectorInfo.getProperties().m21411c("onLongClick", function0);
                inspectorInfo.getProperties().m21411c("onLongClickLabel", str2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3960b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ClickableKt$combinedClickable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m3958b(Modifier modifier2, Composer composer, int i3) {
                MutableInteractionSource mutableInteractionSource;
                composer.mo14936q(1969174843);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1969174843, i3, -1, "androidx.compose.foundation.combinedClickable.<anonymous> (Clickable.kt:252)");
                }
                Indication indication = (Indication) composer.mo14900C(IndicationKt.m4096a());
                if (indication instanceof IndicationNodeFactory) {
                    composer.mo14936q(-1726989699);
                    composer.mo14933n();
                    mutableInteractionSource = null;
                } else {
                    composer.mo14936q(-1726881726);
                    Object objMo14909L = composer.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                    composer.mo14933n();
                }
                Modifier modifierM3949e = ClickableKt.m3949e(Modifier.INSTANCE, mutableInteractionSource, indication, z2, str, role, str2, function0, function1, function2);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM3949e;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m3958b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m3953i(TraversableNode traversableNode) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TraversableNodeKt.m20746c(traversableNode, ScrollableContainerNode.INSTANCE, new Function1<TraversableNode, Boolean>() { // from class: androidx.compose.foundation.ClickableKt$hasScrollableContainer$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:8:0x0017  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(TraversableNode traversableNode2) {
                boolean z2;
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.f175962b) {
                    z2 = true;
                } else {
                    Intrinsics.m151742h(traversableNode2, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
                    if (((ScrollableContainerNode) traversableNode2).getEnabled()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                booleanRef2.f175962b = z2;
                return Boolean.valueOf(!booleanRef.f175962b);
            }
        });
        return booleanRef.f175962b;
    }
}
