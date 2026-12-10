package androidx.compose.p005ui.viewinterop;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusProperties;
import androidx.compose.p005ui.focus.FocusPropertiesModifierNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/viewinterop/FocusTargetPropertiesNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "<init>", "()V", "Landroidx/compose/ui/focus/FocusProperties;", "focusProperties", "", "r1", "(Landroidx/compose/ui/focus/FocusProperties;)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class FocusTargetPropertiesNode extends Modifier.Node implements FocusPropertiesModifierNode {
    @Override // androidx.compose.p005ui.focus.FocusPropertiesModifierNode
    /* JADX INFO: renamed from: r1 */
    public void mo4057r1(FocusProperties focusProperties) {
        focusProperties.mo17275e(getNode().getIsAttached() && FocusGroupNode_androidKt.m23796g(this).hasFocusable());
    }
}
