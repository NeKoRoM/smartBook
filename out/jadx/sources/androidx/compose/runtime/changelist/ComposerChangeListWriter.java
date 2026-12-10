package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0002\u0095\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010,\u001a\u00020\u0018¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b3\u0010%J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\nJ\u0017\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010\nJ\r\u00109\u001a\u00020\b¢\u0006\u0004\b9\u0010\nJ\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\r\u0010;\u001a\u00020\b¢\u0006\u0004\b;\u0010\nJ\u001d\u0010=\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020<¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020<2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0018¢\u0006\u0004\bD\u0010%J)\u0010I\u001a\u00020\b2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\b0E2\u0006\u0010H\u001a\u00020F¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bL\u00107J@\u0010R\u001a\u00020\b\"\u0004\b\u0000\u0010M\"\u0004\b\u0001\u0010N2\u0006\u0010)\u001a\u00028\u00012\u001d\u0010Q\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0O¢\u0006\u0002\bP¢\u0006\u0004\bR\u0010SJ\u001d\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bU\u0010\u001cJ%\u0010V\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bV\u0010!J\r\u0010W\u001a\u00020\b¢\u0006\u0004\bW\u0010\nJ\r\u0010X\u001a\u00020\b¢\u0006\u0004\bX\u0010\nJ\u001d\u0010Z\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u0018¢\u0006\u0004\bZ\u0010\u001cJ\r\u0010[\u001a\u00020\b¢\u0006\u0004\b[\u0010\nJ\u0017\u0010\\\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\\\u00107J\u001b\u0010N\u001a\u00020\b2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0]¢\u0006\u0004\bN\u0010_J\u001d\u0010b\u001a\u00020\b2\u0006\u0010a\u001a\u00020`2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bb\u0010cJ%\u0010g\u001a\u00020\b2\u000e\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010d2\u0006\u0010f\u001a\u00020`¢\u0006\u0004\bg\u0010hJ/\u0010n\u001a\u00020\b2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k2\u0006\u0010\u001e\u001a\u00020m2\u0006\u0010\u001d\u001a\u00020m¢\u0006\u0004\bn\u0010oJ%\u0010r\u001a\u00020\b2\u0006\u0010H\u001a\u00020p2\u0006\u0010l\u001a\u00020k2\u0006\u0010q\u001a\u00020m¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\b¢\u0006\u0004\bt\u0010\nJ!\u0010v\u001a\u00020\b2\u0006\u0010u\u001a\u00020\u00042\n\b\u0002\u0010f\u001a\u0004\u0018\u00010`¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\b¢\u0006\u0004\bx\u0010\nJ\r\u0010y\u001a\u00020\b¢\u0006\u0004\by\u0010\nJ\r\u0010z\u001a\u00020\b¢\u0006\u0004\bz\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010{R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010|\u001a\u0004\b}\u0010~\"\u0004\bM\u0010\u007fR\u0017\u0010\u0080\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u00106R\u0017\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010\u0082\u0001R&\u0010\u0087\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bb\u00106\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0005\b\u0086\u0001\u0010\u000fR\u0017\u0010\u0088\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010\u0016R\u0017\u0010\u0089\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010\u0016R!\u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010\u008b\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010\u0016R\u0017\u0010\u008d\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010\u0016R\u0017\u0010\u008e\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0018\u0010\u0092\u0001\u001a\u00030\u008f\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0085\u0001¨\u0006\u0096\u0001"}, m150671d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "", "Landroidx/compose/runtime/ComposerImpl;", "composer", "Landroidx/compose/runtime/changelist/ChangeList;", "changeList", "<init>", "(Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/runtime/changelist/ChangeList;)V", "", "B", "()V", "D", "", "useParentSlot", "E", "(Z)V", "m", "Landroidx/compose/runtime/Anchor;", "anchor", "l", "(Landroidx/compose/runtime/Anchor;)V", "forParent", "I", "H", "", "removeFrom", "moveCount", "K", "(II)V", "to", "from", "count", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(III)V", "C", "location", "y", "(I)V", "z", "L", "Landroidx/compose/runtime/RememberObserver;", "value", "O", "(Landroidx/compose/runtime/RememberObserver;)V", "groupSlotIndex", "b0", "(Ljava/lang/Object;I)V", "Y", "(Ljava/lang/Object;Landroidx/compose/runtime/Anchor;I)V", "a", "(Landroidx/compose/runtime/Anchor;Ljava/lang/Object;)V", "X", "R", "data", "Z", "(Ljava/lang/Object;)V", CampaignEx.JSON_KEY_AD_K, "g", "W", "P", "Landroidx/compose/runtime/SlotTable;", "t", "(Landroidx/compose/runtime/Anchor;Landroidx/compose/runtime/SlotTable;)V", "Landroidx/compose/runtime/changelist/FixupList;", "fixups", "u", "(Landroidx/compose/runtime/Anchor;Landroidx/compose/runtime/SlotTable;Landroidx/compose/runtime/changelist/FixupList;)V", "offset", "v", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "action", "composition", "f", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composition;)V", "node", "c0", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "a0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "nodeIndex", "Q", "x", "M", "i", "group", "j", "A", "w", "Lkotlin/Function0;", "effect", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/internal/IntRef;", "effectiveNodeIndexOut", "e", "(Landroidx/compose/runtime/internal/IntRef;Landroidx/compose/runtime/Anchor;)V", "", "nodes", "effectiveNodeIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Landroidx/compose/runtime/internal/IntRef;)V", "Landroidx/compose/runtime/MovableContentState;", "resolvedState", "Landroidx/compose/runtime/CompositionContext;", "parentContext", "Landroidx/compose/runtime/MovableContentStateReference;", "c", "(Landroidx/compose/runtime/MovableContentState;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentStateReference;)V", "Landroidx/compose/runtime/ControlledComposition;", "reference", "N", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/MovableContentStateReference;)V", "h", "other", "s", "(Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/internal/IntRef;)V", C13832nb.f102296q, "S", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/changelist/ChangeList;", "o", "()Landroidx/compose/runtime/changelist/ChangeList;", "(Landroidx/compose/runtime/changelist/ChangeList;)V", "startedGroup", "Landroidx/compose/runtime/IntStack;", "Landroidx/compose/runtime/IntStack;", "startedGroups", TtmlNode.TAG_P, "()Z", "U", "implicitRootStart", "writersReaderDelta", "pendingUps", "Landroidx/compose/runtime/Stack;", "Landroidx/compose/runtime/Stack;", "pendingDownNodes", "moveFrom", "moveTo", "Landroidx/compose/runtime/SlotReader;", "r", "()Landroidx/compose/runtime/SlotReader;", "reader", CampaignEx.JSON_KEY_AD_Q, "pastParent", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComposerChangeListWriter {

    /* JADX INFO: renamed from: n */
    public static final int f25167n = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ComposerImpl composer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ChangeList changeList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean startedGroup;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int writersReaderDelta;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int pendingUps;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int moveCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final IntStack startedGroups = new IntStack();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean implicitRootStart = true;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Stack pendingDownNodes = new Stack();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int removeFrom = -1;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int moveFrom = -1;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int moveTo = -1;

    public ComposerChangeListWriter(ComposerImpl composerImpl, ChangeList changeList) {
        this.composer = composerImpl;
        this.changeList = changeList;
    }

    /* JADX INFO: renamed from: B */
    private final void m15922B() {
        m15923C();
    }

    /* JADX INFO: renamed from: C */
    private final void m15923C() {
        int i3 = this.pendingUps;
        if (i3 > 0) {
            this.changeList.m15894J(i3);
            this.pendingUps = 0;
        }
        if (this.pendingDownNodes.m15864d()) {
            this.changeList.m15908m(this.pendingDownNodes.m15869i());
            this.pendingDownNodes.m15861a();
        }
    }

    /* JADX INFO: renamed from: D */
    private final void m15924D() {
        m15930J(this, false, 1, null);
        m15936L();
    }

    /* JADX INFO: renamed from: E */
    private final void m15925E(boolean useParentSlot) {
        m15929I(useParentSlot);
    }

    /* JADX INFO: renamed from: F */
    static /* synthetic */ void m15926F(ComposerChangeListWriter composerChangeListWriter, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        composerChangeListWriter.m15925E(z2);
    }

    /* JADX INFO: renamed from: G */
    private final void m15927G(int to, int from, int count) {
        m15922B();
        this.changeList.m15918w(to, from, count);
    }

    /* JADX INFO: renamed from: H */
    private final void m15928H() {
        int i3 = this.moveCount;
        if (i3 > 0) {
            int i4 = this.removeFrom;
            if (i4 >= 0) {
                m15931K(i4, i3);
                this.removeFrom = -1;
            } else {
                m15927G(this.moveTo, this.moveFrom, i3);
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m15929I(boolean forParent) {
        int parent = forParent ? m15934r().getParent() : m15934r().getCurrent();
        int i3 = parent - this.writersReaderDelta;
        if (!(i3 >= 0)) {
            ComposerKt.m15097s("Tried to seek backward");
        }
        if (i3 > 0) {
            this.changeList.m15902g(i3);
            this.writersReaderDelta = parent;
        }
    }

    /* JADX INFO: renamed from: J */
    static /* synthetic */ void m15930J(ComposerChangeListWriter composerChangeListWriter, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        composerChangeListWriter.m15929I(z2);
    }

    /* JADX INFO: renamed from: K */
    private final void m15931K(int removeFrom, int moveCount) {
        m15922B();
        this.changeList.m15885A(removeFrom, moveCount);
    }

    /* JADX INFO: renamed from: l */
    private final void m15932l(Anchor anchor) {
        m15926F(this, false, 1, null);
        this.changeList.m15912q(anchor);
        this.startedGroup = true;
    }

    /* JADX INFO: renamed from: m */
    private final void m15933m() {
        if (this.startedGroup || !this.implicitRootStart) {
            return;
        }
        m15926F(this, false, 1, null);
        this.changeList.m15913r();
        this.startedGroup = true;
    }

    /* JADX INFO: renamed from: r */
    private final SlotReader m15934r() {
        return this.composer.getReader();
    }

    /* JADX INFO: renamed from: A */
    public final void m15935A() {
        m15928H();
        if (this.pendingDownNodes.m15864d()) {
            this.pendingDownNodes.m15867g();
        } else {
            this.pendingUps++;
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m15936L() {
        SlotReader slotReaderM15934r;
        int parent;
        if (m15934r().getGroupsSize() <= 0 || this.startedGroups.m15263h(-2) == (parent = (slotReaderM15934r = m15934r()).getParent())) {
            return;
        }
        m15933m();
        if (parent > 0) {
            Anchor anchorM15558a = slotReaderM15934r.m15558a(parent);
            this.startedGroups.m15265j(parent);
            m15932l(anchorM15558a);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m15937M() {
        m15923C();
        if (this.startedGroup) {
            m15947W();
            m15964k();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m15938N(ControlledComposition composition, CompositionContext parentContext, MovableContentStateReference reference) {
        this.changeList.m15919x(composition, parentContext, reference);
    }

    /* JADX INFO: renamed from: O */
    public final void m15939O(RememberObserver value) {
        this.changeList.m15920y(value);
    }

    /* JADX INFO: renamed from: P */
    public final void m15940P() {
        m15924D();
        this.changeList.m15921z();
        this.writersReaderDelta += m15934r().m15572p();
    }

    /* JADX INFO: renamed from: Q */
    public final void m15941Q(int nodeIndex, int count) {
        if (count > 0) {
            if (!(nodeIndex >= 0)) {
                ComposerKt.m15097s("Invalid remove index " + nodeIndex);
            }
            if (this.removeFrom == nodeIndex) {
                this.moveCount += count;
                return;
            }
            m15928H();
            this.removeFrom = nodeIndex;
            this.moveCount = count;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m15942R() {
        this.changeList.m15886B();
    }

    /* JADX INFO: renamed from: S */
    public final void m15943S() {
        this.startedGroup = false;
        this.startedGroups.m15256a();
        this.writersReaderDelta = 0;
    }

    /* JADX INFO: renamed from: T */
    public final void m15944T(ChangeList changeList) {
        this.changeList = changeList;
    }

    /* JADX INFO: renamed from: U */
    public final void m15945U(boolean z2) {
        this.implicitRootStart = z2;
    }

    /* JADX INFO: renamed from: V */
    public final void m15946V(Function0 effect) {
        this.changeList.m15887C(effect);
    }

    /* JADX INFO: renamed from: W */
    public final void m15947W() {
        this.changeList.m15888D();
    }

    /* JADX INFO: renamed from: X */
    public final void m15948X(int count) {
        if (count > 0) {
            m15924D();
            this.changeList.m15889E(count);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m15949Y(Object value, Anchor anchor, int groupSlotIndex) {
        this.changeList.m15890F(value, anchor, groupSlotIndex);
    }

    /* JADX INFO: renamed from: Z */
    public final void m15950Z(Object data) {
        m15926F(this, false, 1, null);
        this.changeList.m15891G(data);
    }

    /* JADX INFO: renamed from: a */
    public final void m15951a(Anchor anchor, Object value) {
        this.changeList.m15903h(anchor, value);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m15952a0(Object value, Function2 block) {
        m15922B();
        this.changeList.m15892H(value, block);
    }

    /* JADX INFO: renamed from: b */
    public final void m15953b(List nodes, IntRef effectiveNodeIndex) {
        this.changeList.m15904i(nodes, effectiveNodeIndex);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m15954b0(Object value, int groupSlotIndex) {
        m15925E(true);
        this.changeList.m15893I(value, groupSlotIndex);
    }

    /* JADX INFO: renamed from: c */
    public final void m15955c(MovableContentState resolvedState, CompositionContext parentContext, MovableContentStateReference from, MovableContentStateReference to) {
        this.changeList.m15905j(resolvedState, parentContext, from, to);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m15956c0(Object node) {
        m15922B();
        this.changeList.m15895K(node);
    }

    /* JADX INFO: renamed from: d */
    public final void m15957d() {
        m15926F(this, false, 1, null);
        this.changeList.m15906k();
    }

    /* JADX INFO: renamed from: e */
    public final void m15958e(IntRef effectiveNodeIndexOut, Anchor anchor) {
        m15923C();
        this.changeList.m15907l(effectiveNodeIndexOut, anchor);
    }

    /* JADX INFO: renamed from: f */
    public final void m15959f(Function1 action, Composition composition) {
        this.changeList.m15909n(action, composition);
    }

    /* JADX INFO: renamed from: g */
    public final void m15960g() {
        int parent = m15934r().getParent();
        if (!(this.startedGroups.m15263h(-1) <= parent)) {
            ComposerKt.m15097s("Missed recording an endGroup");
        }
        if (this.startedGroups.m15263h(-1) == parent) {
            m15926F(this, false, 1, null);
            this.startedGroups.m15264i();
            this.changeList.m15910o();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m15961h() {
        this.changeList.m15911p();
        this.writersReaderDelta = 0;
    }

    /* JADX INFO: renamed from: i */
    public final void m15962i() {
        m15928H();
    }

    /* JADX INFO: renamed from: j */
    public final void m15963j(int nodeIndex, int group) {
        m15962i();
        m15923C();
        int iM15550N = m15934r().m15547J(group) ? 1 : m15934r().m15550N(group);
        if (iM15550N > 0) {
            m15941Q(nodeIndex, iM15550N);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m15964k() {
        if (this.startedGroup) {
            m15926F(this, false, 1, null);
            m15926F(this, false, 1, null);
            this.changeList.m15910o();
            this.startedGroup = false;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m15965n() {
        m15923C();
        if (this.startedGroups.m15259d()) {
            return;
        }
        ComposerKt.m15097s("Missed recording an endGroup()");
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final ChangeList getChangeList() {
        return this.changeList;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getImplicitRootStart() {
        return this.implicitRootStart;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m15968q() {
        return m15934r().getParent() - this.writersReaderDelta < 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m15969s(ChangeList other, IntRef effectiveNodeIndex) {
        this.changeList.m15914s(other, effectiveNodeIndex);
    }

    /* JADX INFO: renamed from: t */
    public final void m15970t(Anchor anchor, SlotTable from) {
        m15923C();
        m15924D();
        m15928H();
        this.changeList.m15915t(anchor, from);
    }

    /* JADX INFO: renamed from: u */
    public final void m15971u(Anchor anchor, SlotTable from, FixupList fixups) {
        m15923C();
        m15924D();
        m15928H();
        this.changeList.m15916u(anchor, from, fixups);
    }

    /* JADX INFO: renamed from: v */
    public final void m15972v(int offset) {
        m15924D();
        this.changeList.m15917v(offset);
    }

    /* JADX INFO: renamed from: w */
    public final void m15973w(Object node) {
        m15928H();
        this.pendingDownNodes.m15868h(node);
    }

    /* JADX INFO: renamed from: x */
    public final void m15974x(int from, int to, int count) {
        if (count > 0) {
            int i3 = this.moveCount;
            if (i3 > 0 && this.moveFrom == from - i3 && this.moveTo == to - i3) {
                this.moveCount = i3 + count;
                return;
            }
            m15928H();
            this.moveFrom = from;
            this.moveTo = to;
            this.moveCount = count;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m15975y(int location) {
        this.writersReaderDelta += location - m15934r().getCurrent();
    }

    /* JADX INFO: renamed from: z */
    public final void m15976z(int location) {
        this.writersReaderDelta = location;
    }
}
