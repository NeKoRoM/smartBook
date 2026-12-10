package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.focus.FocusEventModifierNode;
import androidx.compose.p005ui.focus.FocusRequesterModifierNode;
import androidx.compose.p005ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.focus.FocusTargetModifierNodeKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.node.SemanticsModifierNodeKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14207w8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\n*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00178\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Landroidx/compose/foundation/FocusableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "", "x2", "Landroidx/compose/ui/focus/FocusState;", "focusState", "B", "(Landroidx/compose/ui/focus/FocusState;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "", "r", "Z", "W1", "()Z", "shouldAutoInvalidate", "s", "Landroidx/compose/ui/focus/FocusState;", "Landroidx/compose/foundation/FocusableInteractionNode;", "t", "Landroidx/compose/foundation/FocusableInteractionNode;", "focusableInteractionNode", "Landroidx/compose/foundation/FocusablePinnableContainerNode;", "u", "Landroidx/compose/foundation/FocusablePinnableContainerNode;", "focusablePinnableContainer", "Landroidx/compose/foundation/FocusedBoundsNode;", "v", "Landroidx/compose/foundation/FocusedBoundsNode;", "focusedBoundsNode", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusableNode extends DelegatingNode implements FocusEventModifierNode, SemanticsModifierNode, GlobalPositionAwareModifierNode, FocusRequesterModifierNode {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private FocusState focusState;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final FocusableInteractionNode focusableInteractionNode;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final FocusablePinnableContainerNode focusablePinnableContainer = (FocusablePinnableContainerNode) m20001r2(new FocusablePinnableContainerNode());

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final FocusedBoundsNode focusedBoundsNode = (FocusedBoundsNode) m20001r2(new FocusedBoundsNode());

    public FocusableNode(MutableInteractionSource mutableInteractionSource) {
        this.focusableInteractionNode = (FocusableInteractionNode) m20001r2(new FocusableInteractionNode(mutableInteractionSource));
        m20001r2(FocusTargetModifierNodeKt.m17336a());
    }

    @Override // androidx.compose.p005ui.focus.FocusEventModifierNode
    /* JADX INFO: renamed from: B */
    public void mo3775B(FocusState focusState) {
        if (Intrinsics.m151739e(this.focusState, focusState)) {
            return;
        }
        boolean zMo17333a = focusState.mo17333a();
        if (zMo17333a) {
            BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new FocusableNode$onFocusEvent$1(this, null), 3, null);
        }
        if (getIsAttached()) {
            SemanticsModifierNodeKt.m20726b(this);
        }
        this.focusableInteractionNode.m4060t2(zMo17333a);
        this.focusedBoundsNode.m4075t2(zMo17333a);
        this.focusablePinnableContainer.m4071s2(zMo17333a);
        this.focusState = focusState;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public /* synthetic */ boolean getMergeDescendants() {
        return AbstractC1645f.m20767b(this);
    }

    @Override // androidx.compose.p005ui.node.GlobalPositionAwareModifierNode
    /* JADX INFO: renamed from: K */
    public void mo4068K(LayoutCoordinates coordinates) {
        this.focusedBoundsNode.mo4068K(coordinates);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        FocusState focusState = this.focusState;
        boolean z2 = false;
        if (focusState != null && focusState.mo17333a()) {
            z2 = true;
        }
        SemanticsPropertiesKt.m21883e0(semanticsPropertyReceiver, z2);
        SemanticsPropertiesKt.m21865R(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.FocusableNode$applySemantics$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(FocusRequesterModifierNodeKt.m17316b(this.f5805g));
            }
        }, 1, null);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m4069x2(MutableInteractionSource interactionSource) {
        this.focusableInteractionNode.m4061u2(interactionSource);
    }
}
