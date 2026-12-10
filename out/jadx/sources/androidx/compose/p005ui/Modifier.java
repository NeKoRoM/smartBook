package androidx.compose.p005ui;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.node.ObserverNodeOwnerScope;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes6.dex */
@Stable
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\bg\u0018\u0000 \u00112\u00020\u0001:\u0003\u0012\u0013\u0014J7\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier$Element;", "operation", "X", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "c0", "(Lkotlin/jvm/functions/Function1;)Z", "other", "j0", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Y7", "Companion", "Element", "Node", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Modifier {

    /* JADX INFO: renamed from: Y7, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f25938b;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0096\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/Modifier$Companion;", "Landroidx/compose/ui/Modifier;", "<init>", "()V", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier$Element;", "operation", "X", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "c0", "(Lkotlin/jvm/functions/Function1;)Z", "other", "j0", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "toString", "()Ljava/lang/String;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion implements Modifier {

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ Companion f25938b = new Companion();

        private Companion() {
        }

        @Override // androidx.compose.p005ui.Modifier
        /* JADX INFO: renamed from: X */
        public Object mo2728X(Object initial, Function2 operation) {
            return initial;
        }

        @Override // androidx.compose.p005ui.Modifier
        /* JADX INFO: renamed from: c0 */
        public boolean mo2731c0(Function1 predicate) {
            return true;
        }

        @Override // androidx.compose.p005ui.Modifier
        /* JADX INFO: renamed from: j0 */
        public Modifier mo2732j0(Modifier other) {
            return other;
        }

        public String toString() {
            return "Modifier";
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/Modifier;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Element extends Modifier {

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class DefaultImpls {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0019\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u001d\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u0016\u0010\u0017R*\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00008\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R$\u00102\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001a\u001a\u0004\b0\u0010\u001c\"\u0004\b1\u0010\u0017R$\u00106\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u0017R$\u0010>\u001a\u0004\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010J\u001a\u00020C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010N\u001a\u00020C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR\u0016\u0010P\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010ER\u0016\u0010R\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010ER$\u0010U\u001a\u00020C2\u0006\u0010\u0018\u001a\u00020C8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bS\u0010E\u001a\u0004\bT\u0010GR\u0011\u0010X\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\bV\u0010WR\u001a\u0010[\u001a\u00020C8VX\u0096\u0004¢\u0006\f\u0012\u0004\bZ\u0010\u0003\u001a\u0004\bY\u0010G¨\u0006\\"}, m150671d2 = {"Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "<init>", "()V", "Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "", "q2", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "Z1", "f2", "g2", "a2", "e2", "b2", "c2", "d2", "Lkotlin/Function0;", "effect", "p2", "(Lkotlin/jvm/functions/Function0;)V", "owner", "i2", "(Landroidx/compose/ui/Modifier$Node;)V", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/Modifier$Node;", "W0", "()Landroidx/compose/ui/Modifier$Node;", "getNode$annotations", "node", "Lkotlinx/coroutines/CoroutineScope;", "c", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "T1", "()I", "l2", "(I)V", "kindSet", "f", "O1", "h2", "aggregateChildKindSet", "g", "V1", "n2", "parent", "h", "P1", "j2", "child", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "i", "Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "U1", "()Landroidx/compose/ui/node/ObserverNodeOwnerScope;", "m2", "(Landroidx/compose/ui/node/ObserverNodeOwnerScope;)V", "ownerScope", "j", "Landroidx/compose/ui/node/NodeCoordinator;", "Q1", "()Landroidx/compose/ui/node/NodeCoordinator;", "", CampaignEx.JSON_KEY_AD_K, "Z", "S1", "()Z", "k2", "(Z)V", "insertedNodeAwaitingAttachForInvalidation", "l", "X1", "o2", "updatedNodeAwaitingAttachForInvalidation", "m", "onAttachRunExpected", C13832nb.f102296q, "onDetachRunExpected", "o", "Y1", "isAttached", "R1", "()Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "W1", "getShouldAutoInvalidate$annotations", "shouldAutoInvalidate", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static abstract class Node implements DelegatableNode {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private CoroutineScope scope;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int kindSet;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private Node parent;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private Node child;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private ObserverNodeOwnerScope ownerScope;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private NodeCoordinator coordinator;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private boolean insertedNodeAwaitingAttachForInvalidation;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private boolean updatedNodeAwaitingAttachForInvalidation;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private boolean onAttachRunExpected;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private boolean onDetachRunExpected;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private boolean isAttached;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Node node = this;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int aggregateChildKindSet = -1;

        /* JADX INFO: renamed from: O1, reason: from getter */
        public final int getAggregateChildKindSet() {
            return this.aggregateChildKindSet;
        }

        /* JADX INFO: renamed from: P1, reason: from getter */
        public final Node getChild() {
            return this.child;
        }

        /* JADX INFO: renamed from: Q1, reason: from getter */
        public final NodeCoordinator getCoordinator() {
            return this.coordinator;
        }

        /* JADX INFO: renamed from: R1 */
        public final CoroutineScope m16944R1() {
            CoroutineScope coroutineScope = this.scope;
            if (coroutineScope != null) {
                return coroutineScope;
            }
            CoroutineScope coroutineScopeM158407a = CoroutineScopeKt.m158407a(DelegatableNodeKt.m19997n(this).getCoroutineContext().plus(JobKt.m158522a((Job) DelegatableNodeKt.m19997n(this).getCoroutineContext().get(Job.INSTANCE))));
            this.scope = coroutineScopeM158407a;
            return coroutineScopeM158407a;
        }

        /* JADX INFO: renamed from: S1, reason: from getter */
        public final boolean getInsertedNodeAwaitingAttachForInvalidation() {
            return this.insertedNodeAwaitingAttachForInvalidation;
        }

        /* JADX INFO: renamed from: T1, reason: from getter */
        public final int getKindSet() {
            return this.kindSet;
        }

        /* JADX INFO: renamed from: U1, reason: from getter */
        public final ObserverNodeOwnerScope getOwnerScope() {
            return this.ownerScope;
        }

        /* JADX INFO: renamed from: V1, reason: from getter */
        public final Node getParent() {
            return this.parent;
        }

        @Override // androidx.compose.p005ui.node.DelegatableNode
        /* JADX INFO: renamed from: W0, reason: from getter */
        public final Node getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: W1 */
        public boolean mo3792W1() {
            return true;
        }

        /* JADX INFO: renamed from: X1, reason: from getter */
        public final boolean getUpdatedNodeAwaitingAttachForInvalidation() {
            return this.updatedNodeAwaitingAttachForInvalidation;
        }

        /* JADX INFO: renamed from: Y1, reason: from getter */
        public final boolean getIsAttached() {
            return this.isAttached;
        }

        /* JADX INFO: renamed from: Z1 */
        public void mo16952Z1() {
            if (this.isAttached) {
                InlineClassHelperKt.m19569b("node attached multiple times");
            }
            if (!(this.coordinator != null)) {
                InlineClassHelperKt.m19569b("attach invoked on a node without a coordinator");
            }
            this.isAttached = true;
            this.onAttachRunExpected = true;
        }

        /* JADX INFO: renamed from: a2 */
        public void mo16953a2() {
            if (!this.isAttached) {
                InlineClassHelperKt.m19569b("Cannot detach a node that is not attached");
            }
            if (this.onAttachRunExpected) {
                InlineClassHelperKt.m19569b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.onDetachRunExpected) {
                InlineClassHelperKt.m19569b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.isAttached = false;
            CoroutineScope coroutineScope = this.scope;
            if (coroutineScope != null) {
                CoroutineScopeKt.m158410d(coroutineScope, new ModifierNodeDetachedCancellationException());
                this.scope = null;
            }
        }

        /* JADX INFO: renamed from: b2 */
        public void mo2914b2() {
        }

        /* JADX INFO: renamed from: c2 */
        public void mo2965c2() {
        }

        /* JADX INFO: renamed from: d2 */
        public void mo3005d2() {
        }

        /* JADX INFO: renamed from: e2 */
        public void mo16954e2() {
            if (!this.isAttached) {
                InlineClassHelperKt.m19569b("reset() called on an unattached node");
            }
            mo3005d2();
        }

        /* JADX INFO: renamed from: f2 */
        public void mo16955f2() {
            if (!this.isAttached) {
                InlineClassHelperKt.m19569b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.onAttachRunExpected) {
                InlineClassHelperKt.m19569b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.onAttachRunExpected = false;
            mo2914b2();
            this.onDetachRunExpected = true;
        }

        /* JADX INFO: renamed from: g2 */
        public void mo16956g2() {
            if (!this.isAttached) {
                InlineClassHelperKt.m19569b("node detached multiple times");
            }
            if (!(this.coordinator != null)) {
                InlineClassHelperKt.m19569b("detach invoked on a node without a coordinator");
            }
            if (!this.onDetachRunExpected) {
                InlineClassHelperKt.m19569b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.onDetachRunExpected = false;
            mo2965c2();
        }

        /* JADX INFO: renamed from: h2 */
        public final void m16957h2(int i3) {
            this.aggregateChildKindSet = i3;
        }

        /* JADX INFO: renamed from: i2 */
        public void mo16958i2(Node owner) {
            this.node = owner;
        }

        /* JADX INFO: renamed from: j2 */
        public final void m16959j2(Node node) {
            this.child = node;
        }

        /* JADX INFO: renamed from: k2 */
        public final void m16960k2(boolean z2) {
            this.insertedNodeAwaitingAttachForInvalidation = z2;
        }

        /* JADX INFO: renamed from: l2 */
        public final void m16961l2(int i3) {
            this.kindSet = i3;
        }

        /* JADX INFO: renamed from: m2 */
        public final void m16962m2(ObserverNodeOwnerScope observerNodeOwnerScope) {
            this.ownerScope = observerNodeOwnerScope;
        }

        /* JADX INFO: renamed from: n2 */
        public final void m16963n2(Node node) {
            this.parent = node;
        }

        /* JADX INFO: renamed from: o2 */
        public final void m16964o2(boolean z2) {
            this.updatedNodeAwaitingAttachForInvalidation = z2;
        }

        /* JADX INFO: renamed from: p2 */
        public final void m16965p2(Function0 effect) {
            DelegatableNodeKt.m19997n(this).mo20680A(effect);
        }

        /* JADX INFO: renamed from: q2 */
        public void mo16966q2(NodeCoordinator coordinator) {
            this.coordinator = coordinator;
        }
    }

    /* JADX INFO: renamed from: X */
    Object mo2728X(Object initial, Function2 operation);

    /* JADX INFO: renamed from: c0 */
    boolean mo2731c0(Function1 predicate);

    /* JADX INFO: renamed from: j0 */
    Modifier mo2732j0(Modifier other);
}
