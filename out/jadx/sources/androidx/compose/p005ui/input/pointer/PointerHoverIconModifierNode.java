package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.AbstractC1644e;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.p005ui.node.TraversableNode;
import androidx.compose.p005ui.node.TraversableNodeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ*\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\rR\u001a\u0010&\u001a\u00020!8\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00109\u001a\u0004\u0018\u0001068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006:"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/TraversableNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "icon", "", "overrideDescendants", "<init>", "(Landroidx/compose/ui/input/pointer/PointerIcon;Z)V", "", "C2", "()V", "D2", "t2", "s2", "w2", "x2", "()Landroidx/compose/ui/input/pointer/PointerHoverIconModifierNode;", "v2", "y2", "u2", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "Landroidx/compose/ui/unit/IntSize;", "bounds", "R0", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "u0", "c2", "", TtmlNode.TAG_P, "Ljava/lang/String;", "B2", "()Ljava/lang/String;", "traverseKey", "value", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/input/pointer/PointerIcon;", "getIcon", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "E2", "(Landroidx/compose/ui/input/pointer/PointerIcon;)V", "r", "Z", "z2", "()Z", "F2", "(Z)V", "s", "cursorInBoundsOfNode", "Landroidx/compose/ui/input/pointer/PointerIconService;", "A2", "()Landroidx/compose/ui/input/pointer/PointerIconService;", "pointerIconService", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PointerHoverIconModifierNode extends Modifier.Node implements TraversableNode, PointerInputModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String traverseKey = "androidx.compose.ui.input.pointer.PointerHoverIcon";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private PointerIcon icon;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean overrideDescendants;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean cursorInBoundsOfNode;

    public PointerHoverIconModifierNode(PointerIcon pointerIcon, boolean z2) {
        this.icon = pointerIcon;
        this.overrideDescendants = z2;
    }

    /* JADX INFO: renamed from: A2 */
    private final PointerIconService m19359A2() {
        return (PointerIconService) CompositionLocalConsumerModifierNodeKt.m19983a(this, CompositionLocalsKt.m21166l());
    }

    /* JADX INFO: renamed from: C2 */
    private final void m19360C2() {
        this.cursorInBoundsOfNode = true;
        m19367w2();
    }

    /* JADX INFO: renamed from: D2 */
    private final void m19361D2() {
        if (this.cursorInBoundsOfNode) {
            this.cursorInBoundsOfNode = false;
            if (getIsAttached()) {
                m19365u2();
            }
        }
    }

    /* JADX INFO: renamed from: s2 */
    private final void m19363s2() {
        PointerIconService pointerIconServiceM19359A2 = m19359A2();
        if (pointerIconServiceM19359A2 != null) {
            pointerIconServiceM19359A2.mo19382a(null);
        }
    }

    /* JADX INFO: renamed from: t2 */
    private final void m19364t2() {
        PointerIcon pointerIcon;
        PointerHoverIconModifierNode pointerHoverIconModifierNodeM19369y2 = m19369y2();
        if (pointerHoverIconModifierNodeM19369y2 == null || (pointerIcon = pointerHoverIconModifierNodeM19369y2.icon) == null) {
            pointerIcon = this.icon;
        }
        PointerIconService pointerIconServiceM19359A2 = m19359A2();
        if (pointerIconServiceM19359A2 != null) {
            pointerIconServiceM19359A2.mo19382a(pointerIcon);
        }
    }

    /* JADX INFO: renamed from: u2 */
    private final void m19365u2() {
        Unit unit;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.m20747d(this, new Function1<PointerHoverIconModifierNode, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                if (objectRef.f175969b == null && pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                    objectRef.f175969b = pointerHoverIconModifierNode;
                } else if (objectRef.f175969b != null && pointerHoverIconModifierNode.getOverrideDescendants() && pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                    objectRef.f175969b = pointerHoverIconModifierNode;
                }
                return Boolean.TRUE;
            }
        });
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) objectRef.f175969b;
        if (pointerHoverIconModifierNode != null) {
            pointerHoverIconModifierNode.m19364t2();
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m19363s2();
        }
    }

    /* JADX INFO: renamed from: v2 */
    private final void m19366v2() {
        PointerHoverIconModifierNode pointerHoverIconModifierNodeM19368x2;
        if (this.cursorInBoundsOfNode) {
            if (this.overrideDescendants || (pointerHoverIconModifierNodeM19368x2 = m19368x2()) == null) {
                pointerHoverIconModifierNodeM19368x2 = this;
            }
            pointerHoverIconModifierNodeM19368x2.m19364t2();
        }
    }

    /* JADX INFO: renamed from: w2 */
    private final void m19367w2() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f175962b = true;
        if (!this.overrideDescendants) {
            TraversableNodeKt.m20749f(this, new Function1<PointerHoverIconModifierNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final TraversableNode.Companion.TraverseDescendantsAction invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                    if (!pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                        return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                    }
                    booleanRef.f175962b = false;
                    return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
                }
            });
        }
        if (booleanRef.f175962b) {
            m19364t2();
        }
    }

    /* JADX INFO: renamed from: x2 */
    private final PointerHoverIconModifierNode m19368x2() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.m20749f(this, new Function1<PointerHoverIconModifierNode, TraversableNode.Companion.TraverseDescendantsAction>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findDescendantNodeWithCursorInBounds$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TraversableNode.Companion.TraverseDescendantsAction invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                if (!pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                    return traverseDescendantsAction;
                }
                objectRef.f175969b = pointerHoverIconModifierNode;
                return pointerHoverIconModifierNode.getOverrideDescendants() ? TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal : traverseDescendantsAction;
            }
        });
        return (PointerHoverIconModifierNode) objectRef.f175969b;
    }

    /* JADX INFO: renamed from: y2 */
    private final PointerHoverIconModifierNode m19369y2() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TraversableNodeKt.m20747d(this, new Function1<PointerHoverIconModifierNode, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PointerHoverIconModifierNode pointerHoverIconModifierNode) {
                if (pointerHoverIconModifierNode.getOverrideDescendants() && pointerHoverIconModifierNode.cursorInBoundsOfNode) {
                    objectRef.f175969b = pointerHoverIconModifierNode;
                }
                return Boolean.TRUE;
            }
        });
        return (PointerHoverIconModifierNode) objectRef.f175969b;
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: A1 */
    public /* synthetic */ void mo3774A1() {
        AbstractC1644e.m20763b(this);
    }

    @Override // androidx.compose.p005ui.node.TraversableNode
    /* JADX INFO: renamed from: B2, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }

    /* JADX INFO: renamed from: E2 */
    public final void m19371E2(PointerIcon pointerIcon) {
        if (Intrinsics.m151739e(this.icon, pointerIcon)) {
            return;
        }
        this.icon = pointerIcon;
        if (this.cursorInBoundsOfNode) {
            m19367w2();
        }
    }

    /* JADX INFO: renamed from: F2 */
    public final void m19372F2(boolean z2) {
        if (this.overrideDescendants != z2) {
            this.overrideDescendants = z2;
            if (z2) {
                if (this.cursorInBoundsOfNode) {
                    m19364t2();
                }
            } else if (this.cursorInBoundsOfNode) {
                m19366v2();
            }
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: J1 */
    public /* synthetic */ boolean mo3780J1() {
        return AbstractC1644e.m20765d(this);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: L1 */
    public /* synthetic */ void mo3783L1() {
        AbstractC1644e.m20764c(this);
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: R0 */
    public void mo3789R0(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        if (pass == PointerEventPass.Main) {
            int type = pointerEvent.getType();
            PointerEventType.Companion companion = PointerEventType.INSTANCE;
            if (PointerEventType.m19343j(type, companion.m19347a())) {
                m19360C2();
            } else if (PointerEventType.m19343j(pointerEvent.getType(), companion.m19348b())) {
                m19361D2();
            }
        }
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: W */
    public /* synthetic */ boolean mo3791W() {
        return AbstractC1644e.m20762a(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        m19361D2();
        super.mo2965c2();
    }

    @Override // androidx.compose.p005ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: u0 */
    public void mo3794u0() {
        m19361D2();
    }

    /* JADX INFO: renamed from: z2, reason: from getter */
    public final boolean getOverrideDescendants() {
        return this.overrideDescendants;
    }
}
