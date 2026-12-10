package androidx.compose.p005ui.modifier;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.BackwardsCompatNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.Owner;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/modifier/ModifierLocalManager;", "", "Landroidx/compose/ui/node/Owner;", "owner", "<init>", "(Landroidx/compose/ui/node/Owner;)V", "Landroidx/compose/ui/Modifier$Node;", "node", "Landroidx/compose/ui/modifier/ModifierLocal;", C14170v8.h.f104159W, "", "Landroidx/compose/ui/node/BackwardsCompatNode;", "set", "", "c", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/modifier/ModifierLocal;Ljava/util/Set;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "e", "f", "(Landroidx/compose/ui/node/BackwardsCompatNode;Landroidx/compose/ui/modifier/ModifierLocal;)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/node/Owner;", "getOwner", "()Landroidx/compose/ui/node/Owner;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "inserted", "insertedLocal", "Landroidx/compose/ui/node/LayoutNode;", "removed", "removedLocal", "", "Z", "invalidated", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModifierLocalManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Owner owner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableVector inserted = new MutableVector(new BackwardsCompatNode[16], 0);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableVector insertedLocal = new MutableVector(new ModifierLocal[16], 0);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableVector removed = new MutableVector(new LayoutNode[16], 0);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableVector removedLocal = new MutableVector(new ModifierLocal[16], 0);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean invalidated;

    public ModifierLocalManager(Owner owner) {
        this.owner = owner;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: c */
    private final void m19889c(Modifier.Node node, ModifierLocal key, Set set) {
        int iM20631a = NodeKind.m20631a(32);
        if (!node.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = node.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, node.getNode());
        } else {
            mutableVector.m16059b(child);
        }
        while (mutableVector.m16074q()) {
            Modifier.Node node2 = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
            if ((node2.getAggregateChildKindSet() & iM20631a) != 0) {
                Modifier.Node child2 = node2;
                while (true) {
                    if (child2 != null) {
                        if ((child2.getKindSet() & iM20631a) != 0) {
                            ?? M19990g = child2;
                            ?? mutableVector2 = 0;
                            while (M19990g != 0) {
                                if (M19990g instanceof ModifierLocalModifierNode) {
                                    ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) M19990g;
                                    if (modifierLocalModifierNode instanceof BackwardsCompatNode) {
                                        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) modifierLocalModifierNode;
                                        if ((backwardsCompatNode.getElement() instanceof ModifierLocalConsumer) && backwardsCompatNode.getReadValues().contains(key)) {
                                            set.add(modifierLocalModifierNode);
                                        }
                                    }
                                    if (modifierLocalModifierNode.getProvidedValues().mo19881a(key)) {
                                        break;
                                    }
                                } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i3 = 0;
                                    M19990g = M19990g;
                                    mutableVector2 = mutableVector2;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i3++;
                                            mutableVector2 = mutableVector2;
                                            if (i3 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector2 == 0) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector2.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector2.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector2 = mutableVector2;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector2);
                            }
                        }
                        child2 = child2.getChild();
                    }
                }
            }
            DelegatableNodeKt.m19986c(mutableVector, node2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19890a(BackwardsCompatNode node, ModifierLocal key) {
        this.inserted.m16059b(node);
        this.insertedLocal.m16059b(key);
        m19891b();
    }

    /* JADX INFO: renamed from: b */
    public final void m19891b() {
        if (this.invalidated) {
            return;
        }
        this.invalidated = true;
        this.owner.mo20680A(new Function0<Unit>() { // from class: androidx.compose.ui.modifier.ModifierLocalManager$invalidate$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168245invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168245invoke() {
                this.f28220g.m19893e();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m19892d(BackwardsCompatNode node, ModifierLocal key) {
        this.removed.m16059b(DelegatableNodeKt.m19996m(node));
        this.removedLocal.m16059b(key);
        m19891b();
    }

    /* JADX INFO: renamed from: e */
    public final void m19893e() {
        int i3 = 0;
        this.invalidated = false;
        HashSet hashSet = new HashSet();
        MutableVector mutableVector = this.removed;
        int size = mutableVector.getSize();
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i4 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) content[i4];
                ModifierLocal modifierLocal = (ModifierLocal) this.removedLocal.getContent()[i4];
                if (layoutNode.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getIsAttached()) {
                    m19889c(layoutNode.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String(), modifierLocal, hashSet);
                }
                i4++;
            } while (i4 < size);
        }
        this.removed.m16065h();
        this.removedLocal.m16065h();
        MutableVector mutableVector2 = this.inserted;
        int size2 = mutableVector2.getSize();
        if (size2 > 0) {
            Object[] content2 = mutableVector2.getContent();
            do {
                BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) content2[i3];
                ModifierLocal modifierLocal2 = (ModifierLocal) this.insertedLocal.getContent()[i3];
                if (backwardsCompatNode.getIsAttached()) {
                    m19889c(backwardsCompatNode, modifierLocal2, hashSet);
                }
                i3++;
            } while (i3 < size2);
        }
        this.inserted.m16065h();
        this.insertedLocal.m16065h();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((BackwardsCompatNode) it.next()).m19943z2();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m19894f(BackwardsCompatNode node, ModifierLocal key) {
        this.inserted.m16059b(node);
        this.insertedLocal.m16059b(key);
        m19891b();
    }
}
