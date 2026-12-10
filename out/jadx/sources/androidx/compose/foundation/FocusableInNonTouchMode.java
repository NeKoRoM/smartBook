package androidx.compose.foundation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusProperties;
import androidx.compose.p005ui.focus.FocusPropertiesModifierNode;
import androidx.compose.p005ui.input.InputMode;
import androidx.compose.p005ui.input.InputModeManager;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/foundation/FocusableInNonTouchMode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "<init>", "()V", "Landroidx/compose/ui/focus/FocusProperties;", "focusProperties", "", "r1", "(Landroidx/compose/ui/focus/FocusProperties;)V", "", TtmlNode.TAG_P, "Z", "W1", "()Z", "shouldAutoInvalidate", "Landroidx/compose/ui/input/InputModeManager;", "r2", "()Landroidx/compose/ui/input/InputModeManager;", "inputModeManager", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusableInNonTouchMode extends Modifier.Node implements CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: r2 */
    private final InputModeManager m4056r2() {
        return (InputModeManager) CompositionLocalConsumerModifierNodeKt.m19983a(this, CompositionLocalsKt.m21164j());
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p005ui.focus.FocusPropertiesModifierNode
    /* JADX INFO: renamed from: r1 */
    public void mo4057r1(FocusProperties focusProperties) {
        focusProperties.mo17275e(!InputMode.m19144f(m4056r2().mo19150a(), InputMode.INSTANCE.m19149b()));
    }
}
