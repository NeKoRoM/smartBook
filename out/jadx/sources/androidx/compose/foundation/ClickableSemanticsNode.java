package androidx.compose.foundation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJT\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\n*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m150671d2 = {"Landroidx/compose/foundation/ClickableSemanticsNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/Role;", "role", "Lkotlin/Function0;", "", "onClick", "onLongClickLabel", "onLongClick", "<init>", "(ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "t2", "(ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", TtmlNode.TAG_P, "Z", CampaignEx.JSON_KEY_AD_Q, "Ljava/lang/String;", "r", "Landroidx/compose/ui/semantics/Role;", "s", "Lkotlin/jvm/functions/Function0;", "t", "u", "I0", "()Z", "shouldMergeDescendantSemantics", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ClickableSemanticsNode extends Modifier.Node implements SemanticsModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private String onClickLabel;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Role role;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function0 onClick;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private String onLongClickLabel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Function0 onLongClick;

    private ClickableSemanticsNode(boolean z2, String str, Role role, Function0 function0, String str2, Function0 function1) {
        this.enabled = z2;
        this.onClickLabel = str;
        this.role = role;
        this.onClick = function0;
        this.onLongClickLabel = str2;
        this.onLongClick = function1;
    }

    public /* synthetic */ ClickableSemanticsNode(boolean z2, String str, Role role, Function0 function0, String str2, Function0 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, str, role, function0, str2, function1);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public boolean getMergeDescendants() {
        return true;
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Role role = this.role;
        if (role != null) {
            Intrinsics.m151741g(role);
            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, role.getValue());
        }
        SemanticsPropertiesKt.m21922y(semanticsPropertyReceiver, this.onClickLabel, new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableSemanticsNode$applySemantics$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.f5729g.onClick.invoke();
                return Boolean.TRUE;
            }
        });
        if (this.onLongClick != null) {
            SemanticsPropertiesKt.m21846C(semanticsPropertyReceiver, this.onLongClickLabel, new Function0<Boolean>() { // from class: androidx.compose.foundation.ClickableSemanticsNode$applySemantics$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    Function0 function0 = this.f5730g.onLongClick;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Boolean.TRUE;
                }
            });
        }
        if (this.enabled) {
            return;
        }
        SemanticsPropertiesKt.m21896l(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    /* JADX INFO: renamed from: t2 */
    public final void m3971t2(boolean enabled, String onClickLabel, Role role, Function0 onClick, String onLongClickLabel, Function0 onLongClick) {
        this.enabled = enabled;
        this.onClickLabel = onClickLabel;
        this.role = role;
        this.onClick = onClick;
        this.onLongClickLabel = onLongClickLabel;
        this.onLongClick = onLongClick;
    }
}
