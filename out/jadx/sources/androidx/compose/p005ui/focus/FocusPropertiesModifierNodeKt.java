package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.node.DelegatableNodeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "", "a", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusPropertiesModifierNodeKt {
    /* JADX INFO: renamed from: a */
    public static final void m17300a(FocusPropertiesModifierNode focusPropertiesModifierNode) {
        DelegatableNodeKt.m19997n(focusPropertiesModifierNode).getFocusOwner().mo17253m(focusPropertiesModifierNode);
    }
}
