package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Stable
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0004\b\f\u0010\rR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusRequester;", "", "<init>", "()V", "", "f", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", "c", "(Lkotlin/jvm/functions/Function1;)Z", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "a", "Landroidx/compose/runtime/collection/MutableVector;", "e", "()Landroidx/compose/runtime/collection/MutableVector;", "focusRequesterNodes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusRequester {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final FocusRequester f26309c = new FocusRequester();

    /* JADX INFO: renamed from: d */
    private static final FocusRequester f26310d = new FocusRequester();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableVector focusRequesterNodes = new MutableVector(new FocusRequesterModifierNode[16], 0);

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00048GX\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\n\u0010\b¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusRequester$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/focus/FocusRequester;", "Default", "Landroidx/compose/ui/focus/FocusRequester;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/ui/focus/FocusRequester;", "Cancel", "a", "getCancel$annotations", "FocusRequesterFactory", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: loaded from: classes13.dex */
        @StabilityInferred
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusRequester$Companion$FocusRequesterFactory;", "", "<init>", "()V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class FocusRequesterFactory {

            /* JADX INFO: renamed from: a */
            public static final FocusRequesterFactory f26312a = new FocusRequesterFactory();

            private FocusRequesterFactory() {
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FocusRequester m17308a() {
            return FocusRequester.f26310d;
        }

        /* JADX INFO: renamed from: b */
        public final FocusRequester m17309b() {
            return FocusRequester.f26309c;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m17304c(Function1 onFound) {
        Companion companion = INSTANCE;
        if (this == companion.m17309b()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == companion.m17308a()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (!this.focusRequesterNodes.m16074q()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        MutableVector mutableVector = this.focusRequesterNodes;
        int iM16071n = mutableVector.getSize();
        if (iM16071n <= 0) {
            return false;
        }
        Object[] objArrM16070m = mutableVector.getContent();
        int i3 = 0;
        boolean z2 = false;
        do {
            FocusRequesterModifierNode focusRequesterModifierNode = (FocusRequesterModifierNode) objArrM16070m[i3];
            int iM20631a = NodeKind.m20631a(1024);
            if (!focusRequesterModifierNode.getNode().getIsAttached()) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
            Modifier.Node child = focusRequesterModifierNode.getNode().getChild();
            if (child == null) {
                DelegatableNodeKt.m19986c(mutableVector2, focusRequesterModifierNode.getNode());
            } else {
                mutableVector2.m16059b(child);
            }
            while (mutableVector2.m16074q()) {
                Modifier.Node nodeM19990g = (Modifier.Node) mutableVector2.m16079v(mutableVector2.getSize() - 1);
                if ((nodeM19990g.getAggregateChildKindSet() & iM20631a) == 0) {
                    DelegatableNodeKt.m19986c(mutableVector2, nodeM19990g);
                } else {
                    while (nodeM19990g != null) {
                        if ((nodeM19990g.getKindSet() & iM20631a) != 0) {
                            MutableVector mutableVector3 = null;
                            while (nodeM19990g != null) {
                                if (nodeM19990g instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode = (FocusTargetNode) nodeM19990g;
                                    if (focusTargetNode.m17349w2().mo17279i() ? ((Boolean) onFound.invoke(focusTargetNode)).booleanValue() : TwoDimensionalFocusSearchKt.m17412k(focusTargetNode, FocusDirection.INSTANCE.m17206b(), onFound)) {
                                        z2 = true;
                                        break;
                                    }
                                } else if (((nodeM19990g.getKindSet() & iM20631a) != 0) && (nodeM19990g instanceof DelegatingNode)) {
                                    int i4 = 0;
                                    for (Modifier.Node nodeM20002s2 = ((DelegatingNode) nodeM19990g).getDelegate(); nodeM20002s2 != null; nodeM20002s2 = nodeM20002s2.getChild()) {
                                        if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nodeM19990g = nodeM20002s2;
                                            } else {
                                                if (mutableVector3 == null) {
                                                    mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeM19990g != null) {
                                                    mutableVector3.m16059b(nodeM19990g);
                                                    nodeM19990g = null;
                                                }
                                                mutableVector3.m16059b(nodeM20002s2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nodeM19990g = DelegatableNodeKt.m19990g(mutableVector3);
                            }
                            break;
                        }
                        nodeM19990g = nodeM19990g.getChild();
                    }
                }
            }
            i3++;
        } while (i3 < iM16071n);
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m17305d() {
        return m17304c(new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusRequester$focus$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                return Boolean.valueOf(FocusTransactionsKt.m17378j(focusTargetNode));
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final MutableVector getFocusRequesterNodes() {
        return this.focusRequesterNodes;
    }

    /* JADX INFO: renamed from: f */
    public final void m17307f() {
        m17305d();
    }
}
