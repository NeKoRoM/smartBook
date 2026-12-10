package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.input.internal.ComposeInputMethodManager;
import androidx.compose.foundation.text.input.internal.ComposeInputMethodManager_androidKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusEventModifierNode;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.node.DelegatableNode_androidKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/foundation/text/handwriting/HandwritingHandlerNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "Landroidx/compose/ui/focus/FocusState;", "focusState", "", "B", "(Landroidx/compose/ui/focus/FocusState;)V", TtmlNode.TAG_P, "Landroidx/compose/ui/focus/FocusState;", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/Lazy;", "s2", "()Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "composeImm", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class HandwritingHandlerNode extends Modifier.Node implements FocusEventModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private FocusState focusState;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Lazy composeImm = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<ComposeInputMethodManager>() { // from class: androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$composeImm$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComposeInputMethodManager invoke() {
            return ComposeInputMethodManager_androidKt.m7622a(DelegatableNode_androidKt.m19998a(this.f10542g));
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s2 */
    public final ComposeInputMethodManager m7432s2() {
        return (ComposeInputMethodManager) this.composeImm.getValue();
    }

    @Override // androidx.compose.p005ui.focus.FocusEventModifierNode
    /* JADX INFO: renamed from: B */
    public void mo3775B(FocusState focusState) {
        if (Intrinsics.m151739e(this.focusState, focusState)) {
            return;
        }
        this.focusState = focusState;
        if (focusState.mo17334b()) {
            BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new HandwritingHandlerNode$onFocusEvent$1(this, null), 3, null);
        }
    }
}
