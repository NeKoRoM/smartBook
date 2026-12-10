package androidx.compose.foundation.content;

import androidx.compose.foundation.content.internal.DragAndDropRequestPermission_androidKt;
import androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt;
import androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt;
import androidx.compose.p005ui.draganddrop.DragAndDropEvent;
import androidx.compose.p005ui.modifier.AbstractC1633a;
import androidx.compose.p005ui.modifier.ModifierLocal;
import androidx.compose.p005ui.modifier.ModifierLocalMap;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNode;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/foundation/content/ReceiveContentNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/content/ReceiveContentListener;", "receiveContentListener", "<init>", "(Landroidx/compose/foundation/content/ReceiveContentListener;)V", "", "y2", "r", "Landroidx/compose/foundation/content/ReceiveContentListener;", "x2", "()Landroidx/compose/foundation/content/ReceiveContentListener;", "setReceiveContentListener", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "s", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "receiveContentConfiguration", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "t", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "Z", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "providedValues", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ReceiveContentNode extends DelegatingNode implements ModifierLocalModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private ReceiveContentListener receiveContentListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ReceiveContentConfiguration receiveContentConfiguration;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ModifierLocalMap providedValues;

    public ReceiveContentNode(ReceiveContentListener receiveContentListener) {
        this.receiveContentListener = receiveContentListener;
        DynamicReceiveContentConfiguration dynamicReceiveContentConfiguration = new DynamicReceiveContentConfiguration(this);
        this.receiveContentConfiguration = dynamicReceiveContentConfiguration;
        this.providedValues = ModifierLocalModifierNodeKt.m19896b(TuplesKt.m150704a(ReceiveContentConfigurationKt.m4297a(), dynamicReceiveContentConfiguration));
        m20001r2(ReceiveContentDragAndDropNode_androidKt.m4300a(dynamicReceiveContentConfiguration, new Function1<DragAndDropEvent, Unit>() { // from class: androidx.compose.foundation.content.ReceiveContentNode.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4274b(DragAndDropEvent dragAndDropEvent) {
                DragAndDropRequestPermission_androidKt.m4290b(ReceiveContentNode.this, dragAndDropEvent);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4274b((DragAndDropEvent) obj);
                return Unit.f175455a;
            }
        }));
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: Z, reason: from getter */
    public ModifierLocalMap getProvidedValues() {
        return this.providedValues;
    }

    @Override // androidx.compose.p005ui.modifier.ModifierLocalModifierNode, androidx.compose.p005ui.modifier.ModifierLocalReadScope
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object mo2966p(ModifierLocal modifierLocal) {
        return AbstractC1633a.m19900a(this, modifierLocal);
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public final ReceiveContentListener getReceiveContentListener() {
        return this.receiveContentListener;
    }

    /* JADX INFO: renamed from: y2 */
    public final void m4273y2(ReceiveContentListener receiveContentListener) {
        this.receiveContentListener = receiveContentListener;
    }
}
