package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.modifier.ModifierLocal;
import androidx.compose.p005ui.modifier.ModifierLocalReadScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\" \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/node/BackwardsCompatNode;", "", "e", "(Landroidx/compose/ui/node/BackwardsCompatNode;)Z", "androidx/compose/ui/node/BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1", "a", "Landroidx/compose/ui/node/BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1;", "DetachedModifierLocalReadScope", "Lkotlin/Function1;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "onDrawCacheReadsChanged", "c", "updateModifierLocalConsumer", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BackwardsCompatNodeKt {

    /* JADX INFO: renamed from: a */
    private static final BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 f28248a = new ModifierLocalReadScope() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1
        @Override // androidx.compose.p005ui.modifier.ModifierLocalReadScope
        /* JADX INFO: renamed from: p */
        public Object mo2966p(ModifierLocal modifierLocal) {
            return modifierLocal.getDefaultFactory().invoke();
        }
    };

    /* JADX INFO: renamed from: b */
    private static final Function1 f28249b = new Function1<BackwardsCompatNode, Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$onDrawCacheReadsChanged$1
        /* JADX INFO: renamed from: b */
        public final void m19950b(BackwardsCompatNode backwardsCompatNode) {
            backwardsCompatNode.m19941v2();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19950b((BackwardsCompatNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: c */
    private static final Function1 f28250c = new Function1<BackwardsCompatNode, Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNodeKt$updateModifierLocalConsumer$1
        /* JADX INFO: renamed from: b */
        public final void m19951b(BackwardsCompatNode backwardsCompatNode) {
            backwardsCompatNode.m19943z2();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19951b((BackwardsCompatNode) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m19949e(BackwardsCompatNode backwardsCompatNode) {
        Modifier.Node tail = DelegatableNodeKt.m19996m(backwardsCompatNode).getNodes().getTail();
        Intrinsics.m151742h(tail, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((TailModifierNode) tail).getAttachHasBeenRun();
    }
}
