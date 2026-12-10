package androidx.compose.foundation.relocation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.DelegatableNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"androidx/compose/foundation/relocation/BringIntoViewRequesterKt__BringIntoViewRequesterKt", "androidx/compose/foundation/relocation/BringIntoViewRequesterKt__BringIntoViewResponderKt"}, m150672k = 4, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BringIntoViewRequesterKt {
    /* JADX INFO: renamed from: a */
    public static final BringIntoViewRequester m6805a() {
        return BringIntoViewRequesterKt__BringIntoViewRequesterKt.m6808a();
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m6806b(Modifier modifier, BringIntoViewRequester bringIntoViewRequester) {
        return BringIntoViewRequesterKt__BringIntoViewRequesterKt.m6809b(modifier, bringIntoViewRequester);
    }

    /* JADX INFO: renamed from: c */
    public static final BringIntoViewParent m6807c(DelegatableNode delegatableNode) {
        return BringIntoViewRequesterKt__BringIntoViewResponderKt.m6811b(delegatableNode);
    }
}
