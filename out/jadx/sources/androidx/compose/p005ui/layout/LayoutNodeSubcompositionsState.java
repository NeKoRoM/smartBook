package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.LayoutNodeKt;
import androidx.compose.p005ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.p005ui.node.LookaheadDelegate;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.TraversableNodeKt;
import androidx.compose.p005ui.platform.Wrapper_androidKt;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ReusableComposition;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0006\u0084\u0001\u0085\u0001\u0086\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u001d\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010(\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010'J\u0017\u0010-\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\b\b\u0002\u00101\u001a\u00020\u001fH\u0002¢\u0006\u0004\b2\u00103J2\u00106\u001a\b\u0012\u0004\u0012\u000205042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010'J\u000f\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b9\u0010'J\u000f\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010'J0\u0010;\u001a\b\u0012\u0004\u0012\u000205042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b;\u00107J\u0015\u0010=\u001a\u00020\f2\u0006\u0010<\u001a\u00020\u001f¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010'J,\u0010G\u001a\u00020F2\u001d\u0010E\u001a\u0019\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C0@¢\u0006\u0002\bD¢\u0006\u0004\bG\u0010HJ*\u0010J\u001a\u00020I2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\f¢\u0006\u0004\bL\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010MR$\u0010T\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010RR\u0016\u0010_\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010RR0\u0010d\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110`j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011`a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR4\u0010f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020`j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0002`a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010j\u001a\u00060gR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u00060kR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010lR4\u0010o\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020`j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0002`a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010cR\u0014\u0010s\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\"\u0010w\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020I0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010RR\u0016\u0010\u007f\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010RR\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0087\u0001"}, m150671d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/node/LayoutNode;", "root", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "slotReusePolicy", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "node", "", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "M", "(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "nodeState", "L", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;)V", "Landroidx/compose/runtime/ReusableComposition;", "existing", "container", "", "reuseContent", "Landroidx/compose/runtime/CompositionContext;", "parent", "composable", "N", "(Landroidx/compose/runtime/ReusableComposition;Landroidx/compose/ui/node/LayoutNode;ZLandroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/ReusableComposition;", "", "index", "A", "(I)Ljava/lang/Object;", "deactivate", "C", "(Z)V", "w", "()V", "H", "(Landroidx/compose/ui/node/LayoutNode;)V", "O", "(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;", "y", "v", "(I)Landroidx/compose/ui/node/LayoutNode;", "from", "to", "count", "D", "(III)V", "", "Landroidx/compose/ui/layout/Measurable;", "F", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "K", "startIndex", "x", "(I)V", "B", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/ui/layout/MeasurePolicy;", "u", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/MeasurePolicy;", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "z", "Landroidx/compose/ui/node/LayoutNode;", "c", "Landroidx/compose/runtime/CompositionContext;", "getCompositionContext", "()Landroidx/compose/runtime/CompositionContext;", "I", "(Landroidx/compose/runtime/CompositionContext;)V", "compositionContext", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "getSlotReusePolicy", "()Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "J", "(Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "f", "currentIndex", "g", "currentPostLookaheadIndex", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "nodeToNodeState", "i", "slotIdToNode", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "j", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "scope", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "postLookaheadMeasureScope", "l", "precomposeMap", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "m", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "reusableSlotIdsSet", "", C13832nb.f102296q, "Ljava/util/Map;", "postLookaheadPrecomposeSlotHandleMap", "Landroidx/compose/runtime/collection/MutableVector;", "o", "Landroidx/compose/runtime/collection/MutableVector;", "postLookaheadComposedSlotIds", TtmlNode.TAG_P, "reusableCount", CampaignEx.JSON_KEY_AD_Q, "precomposedCount", "", "r", "Ljava/lang/String;", "NoIntrinsicsMessage", "NodeState", "PostLookaheadMeasureScopeImpl", "Scope", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutNodeSubcompositionsState implements ComposeNodeLifecycleCallback {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LayoutNode root;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private CompositionContext compositionContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private SubcomposeSlotReusePolicy slotReusePolicy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int currentPostLookaheadIndex;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int reusableCount;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int precomposedCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final HashMap nodeToNodeState = new HashMap();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final HashMap slotIdToNode = new HashMap();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Scope scope = new Scope();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final PostLookaheadMeasureScopeImpl postLookaheadMeasureScope = new PostLookaheadMeasureScopeImpl();

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final HashMap precomposeMap = new HashMap();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final SubcomposeSlotReusePolicy.SlotIdsSet reusableSlotIdsSet = new SubcomposeSlotReusePolicy.SlotIdsSet(null, 1, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Map postLookaheadPrecomposeSlotHandleMap = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableVector postLookaheadComposedSlotIds = new MutableVector(new Object[16], 0);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B0\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R-\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001b0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010.\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u001e\"\u0004\b-\u0010 ¨\u0006/"}, m150671d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "Landroidx/compose/runtime/ReusableComposition;", "composition", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/ReusableComposition;)V", "a", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "m", "(Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "c", "()Lkotlin/jvm/functions/Function2;", "j", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/ReusableComposition;", "()Landroidx/compose/runtime/ReusableComposition;", "i", "(Landroidx/compose/runtime/ReusableComposition;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", CampaignEx.JSON_KEY_AD_K, "(Z)V", "forceRecompose", "e", "l", "forceReuse", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "getActiveState", "()Landroidx/compose/runtime/MutableState;", "h", "(Landroidx/compose/runtime/MutableState;)V", "activeState", "value", "g", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class NodeState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Object slotId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Function2 content;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private ReusableComposition composition;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean forceRecompose;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean forceReuse;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private MutableState activeState;

        public NodeState(Object obj, Function2 function2, ReusableComposition reusableComposition) {
            this.slotId = obj;
            this.content = function2;
            this.composition = reusableComposition;
            this.activeState = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);
        }

        public /* synthetic */ NodeState(Object obj, Function2 function2, ReusableComposition reusableComposition, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i3 & 4) != 0 ? null : reusableComposition);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m19720a() {
            return ((Boolean) this.activeState.getValue()).booleanValue();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ReusableComposition getComposition() {
            return this.composition;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function2 getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getForceRecompose() {
            return this.forceRecompose;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getForceReuse() {
            return this.forceReuse;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Object getSlotId() {
            return this.slotId;
        }

        /* JADX INFO: renamed from: g */
        public final void m19726g(boolean z2) {
            this.activeState.setValue(Boolean.valueOf(z2));
        }

        /* JADX INFO: renamed from: h */
        public final void m19727h(MutableState mutableState) {
            this.activeState = mutableState;
        }

        /* JADX INFO: renamed from: i */
        public final void m19728i(ReusableComposition reusableComposition) {
            this.composition = reusableComposition;
        }

        /* JADX INFO: renamed from: j */
        public final void m19729j(Function2 function2) {
            this.content = function2;
        }

        /* JADX INFO: renamed from: k */
        public final void m19730k(boolean z2) {
            this.forceRecompose = z2;
        }

        /* JADX INFO: renamed from: l */
        public final void m19731l(boolean z2) {
            this.forceReuse = z2;
        }

        /* JADX INFO: renamed from: m */
        public final void m19732m(Object obj) {
            this.slotId = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004Jl\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u001b\b\u0002\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014JO\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u0005*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u0005*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u0017*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u0017*\u00020\u001fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u0017*\u00020\u0005H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%*\u00020$H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001f*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010!J\u0017\u0010)\u001a\u00020\u001f*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010\u001eJ\u0017\u0010*\u001a\u00020$*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010'J\u0017\u0010+\u001a\u00020\u001a*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\u001a*\u00020\u001fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b-\u0010,J2\u00105\u001a\b\u0012\u0004\u0012\u000204032\b\u0010/\u001a\u0004\u0018\u00010.2\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020\r00¢\u0006\u0002\b1H\u0016¢\u0006\u0004\b5\u00106R\u0014\u00109\u001a\u00020\u001f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u001f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b:\u00108R\u0014\u0010?\u001a\u00020<8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bA\u0010B\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006D"}, m150671d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "<init>", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "", "width", "height", "", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placementBlock", "Landroidx/compose/ui/layout/MeasureResult;", "I1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "o1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/Dp;", "b1", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "H1", "(J)I", "S", "(J)F", "", "z0", "(F)F", "w", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "R", "(J)J", "D1", "f1", "G0", "O0", "(F)J", "U", "", "slotId", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "", "Landroidx/compose/ui/layout/Measurable;", "N0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "getDensity", "()F", "density", "C1", "fontScale", "", "V0", "()Z", "isLookingAhead", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    final class PostLookaheadMeasureScopeImpl implements SubcomposeMeasureScope, MeasureScope {

        /* JADX INFO: renamed from: b */
        private final /* synthetic */ Scope f28090b;

        public PostLookaheadMeasureScopeImpl() {
            this.f28090b = LayoutNodeSubcompositionsState.this.scope;
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: C1 */
        public float getFontScale() {
            return this.f28090b.getFontScale();
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: D1 */
        public float mo4383D1(float f3) {
            return this.f28090b.mo4383D1(f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: G0 */
        public long mo4384G0(long j3) {
            return this.f28090b.mo4384G0(j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: H1 */
        public int mo4385H1(long j3) {
            return this.f28090b.mo4385H1(j3);
        }

        @Override // androidx.compose.p005ui.layout.MeasureScope
        /* JADX INFO: renamed from: I1 */
        public MeasureResult mo6276I1(int width, int height, Map alignmentLines, Function1 rulers, Function1 placementBlock) {
            return this.f28090b.mo6276I1(width, height, alignmentLines, rulers, placementBlock);
        }

        @Override // androidx.compose.p005ui.layout.SubcomposeMeasureScope
        /* JADX INFO: renamed from: N0 */
        public List mo19733N0(Object slotId, Function2 content) {
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.slotIdToNode.get(slotId);
            List listM20156G = layoutNode != null ? layoutNode.m20156G() : null;
            return listM20156G != null ? listM20156G : LayoutNodeSubcompositionsState.this.m19686F(slotId, content);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: O0 */
        public long mo4386O0(float f3) {
            return this.f28090b.mo4386O0(f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: R */
        public long mo4388R(long j3) {
            return this.f28090b.mo4388R(j3);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: S */
        public float mo4389S(long j3) {
            return this.f28090b.mo4389S(j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: U */
        public long mo4390U(float f3) {
            return this.f28090b.mo4390U(f3);
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: V0 */
        public boolean mo6277V0() {
            return this.f28090b.mo6277V0();
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: b1 */
        public int mo4391b1(float f3) {
            return this.f28090b.mo4391b1(f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: f1 */
        public float mo4392f1(long j3) {
            return this.f28090b.mo4392f1(j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        public float getDensity() {
            return this.f28090b.getDensity();
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
        public LayoutDirection getLayoutDirection() {
            return this.f28090b.getLayoutDirection();
        }

        @Override // androidx.compose.p005ui.layout.MeasureScope
        /* JADX INFO: renamed from: o1 */
        public MeasureResult mo6278o1(int width, int height, Map alignmentLines, Function1 placementBlock) {
            return this.f28090b.mo6278o1(width, height, alignmentLines, placementBlock);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: w */
        public float mo4394w(int i3) {
            return this.f28090b.mo4394w(i3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: z0 */
        public float mo4395z0(float f3) {
            return this.f28090b.mo4395z0(f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\f\u0010\rJg\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u0014\u00104\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, m150671d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "<init>", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "", "Landroidx/compose/ui/layout/Measurable;", "N0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placementBlock", "Landroidx/compose/ui/layout/MeasureResult;", "I1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/LayoutDirection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", TtmlNode.TAG_P, "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection", "", "c", "F", "getDensity", "()F", "m", "(F)V", "density", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "C1", C13832nb.f102296q, "fontScale", "", "V0", "()Z", "isLookingAhead", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class Scope implements SubcomposeMeasureScope {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private LayoutDirection layoutDirection = LayoutDirection.Rtl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private float density;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private float fontScale;

        public Scope() {
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: C1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: D1 */
        public /* synthetic */ float mo4383D1(float f3) {
            return AbstractC1841a.m23707g(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: G0 */
        public /* synthetic */ long mo4384G0(long j3) {
            return AbstractC1841a.m23708h(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: H1 */
        public /* synthetic */ int mo4385H1(long j3) {
            return AbstractC1841a.m23701a(this, j3);
        }

        @Override // androidx.compose.p005ui.layout.MeasureScope
        /* JADX INFO: renamed from: I1 */
        public MeasureResult mo6276I1(final int width, final int height, final Map alignmentLines, final Function1 rulers, final Function1 placementBlock) {
            if (!((width & (-16777216)) == 0 && ((-16777216) & height) == 0)) {
                InlineClassHelperKt.m19569b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
            return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$Scope$layout$1
                @Override // androidx.compose.p005ui.layout.MeasureResult
                /* JADX INFO: renamed from: getHeight, reason: from getter */
                public int getF28097b() {
                    return height;
                }

                @Override // androidx.compose.p005ui.layout.MeasureResult
                /* JADX INFO: renamed from: getWidth, reason: from getter */
                public int getF28096a() {
                    return width;
                }

                @Override // androidx.compose.p005ui.layout.MeasureResult
                /* JADX INFO: renamed from: n, reason: from getter */
                public Map getF28098c() {
                    return alignmentLines;
                }

                @Override // androidx.compose.p005ui.layout.MeasureResult
                /* JADX INFO: renamed from: o, reason: from getter */
                public Function1 getF28099d() {
                    return rulers;
                }

                @Override // androidx.compose.p005ui.layout.MeasureResult
                /* JADX INFO: renamed from: p */
                public void mo5798p() {
                    LookaheadDelegate lookaheadDelegate;
                    if (!this.mo6277V0() || (lookaheadDelegate = layoutNodeSubcompositionsState.root.m20182Q().getLookaheadDelegate()) == null) {
                        placementBlock.invoke(layoutNodeSubcompositionsState.root.m20182Q().getPlacementScope());
                    } else {
                        placementBlock.invoke(lookaheadDelegate.getPlacementScope());
                    }
                }
            };
        }

        @Override // androidx.compose.p005ui.layout.SubcomposeMeasureScope
        /* JADX INFO: renamed from: N0 */
        public List mo19733N0(Object slotId, Function2 content) {
            return LayoutNodeSubcompositionsState.this.m19716K(slotId, content);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: O0 */
        public /* synthetic */ long mo4386O0(float f3) {
            return AbstractC1842b.m23711b(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: R */
        public /* synthetic */ long mo4388R(long j3) {
            return AbstractC1841a.m23705e(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: S */
        public /* synthetic */ float mo4389S(long j3) {
            return AbstractC1842b.m23710a(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: U */
        public /* synthetic */ long mo4390U(float f3) {
            return AbstractC1841a.m23709i(this, f3);
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: V0 */
        public boolean mo6277V0() {
            return LayoutNodeSubcompositionsState.this.root.m20194X() == LayoutNode.LayoutState.LookaheadLayingOut || LayoutNodeSubcompositionsState.this.root.m20194X() == LayoutNode.LayoutState.LookaheadMeasuring;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: b1 */
        public /* synthetic */ int mo4391b1(float f3) {
            return AbstractC1841a.m23702b(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: f1 */
        public /* synthetic */ float mo4392f1(long j3) {
            return AbstractC1841a.m23706f(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        public float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
        public LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: m */
        public void m19734m(float f3) {
            this.density = f3;
        }

        /* JADX INFO: renamed from: n */
        public void m19735n(float f3) {
            this.fontScale = f3;
        }

        @Override // androidx.compose.p005ui.layout.MeasureScope
        /* JADX INFO: renamed from: o1 */
        public /* synthetic */ MeasureResult mo6278o1(int i3, int i4, Map map, Function1 function1) {
            return AbstractC1627e.m19871a(this, i3, i4, map, function1);
        }

        /* JADX INFO: renamed from: p */
        public void m19736p(LayoutDirection layoutDirection) {
            this.layoutDirection = layoutDirection;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: w */
        public /* synthetic */ float mo4394w(int i3) {
            return AbstractC1841a.m23704d(this, i3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: z0 */
        public /* synthetic */ float mo4395z0(float f3) {
            return AbstractC1841a.m23703c(this, f3);
        }
    }

    public LayoutNodeSubcompositionsState(LayoutNode layoutNode, SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.root = layoutNode;
        this.slotReusePolicy = subcomposeSlotReusePolicy;
    }

    /* JADX INFO: renamed from: A */
    private final Object m19682A(int index) {
        Object obj = this.nodeToNodeState.get((LayoutNode) this.root.m20176N().get(index));
        Intrinsics.m151741g(obj);
        return ((NodeState) obj).getSlotId();
    }

    /* JADX INFO: renamed from: C */
    private final void m19683C(boolean deactivate) {
        this.precomposedCount = 0;
        this.precomposeMap.clear();
        int size = this.root.m20176N().size();
        if (this.reusableCount != size) {
            this.reusableCount = size;
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotM16668d = companion.m16668d();
            Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
            Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    LayoutNode layoutNode = (LayoutNode) this.root.m20176N().get(i3);
                    NodeState nodeState = (NodeState) this.nodeToNodeState.get(layoutNode);
                    if (nodeState != null && nodeState.m19720a()) {
                        m19687H(layoutNode);
                        if (deactivate) {
                            ReusableComposition composition = nodeState.getComposition();
                            if (composition != null) {
                                composition.deactivate();
                            }
                            nodeState.m19727h(SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null));
                        } else {
                            nodeState.m19726g(false);
                        }
                        nodeState.m19732m(SubcomposeLayoutKt.f28182a);
                    }
                } catch (Throwable th) {
                    companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
                    throw th;
                }
            }
            Unit unit = Unit.f175455a;
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            this.slotIdToNode.clear();
        }
        m19712B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m19684D(int from, int to, int count) {
        LayoutNode layoutNode = this.root;
        layoutNode.ignoreRemeasureRequests = true;
        this.root.m20211f1(from, to, count);
        layoutNode.ignoreRemeasureRequests = false;
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ void m19685E(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i5 = 1;
        }
        layoutNodeSubcompositionsState.m19684D(i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final List m19686F(Object slotId, Function2 content) {
        if (this.postLookaheadComposedSlotIds.getSize() < this.currentPostLookaheadIndex) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        int iM16071n = this.postLookaheadComposedSlotIds.getSize();
        int i3 = this.currentPostLookaheadIndex;
        if (iM16071n == i3) {
            this.postLookaheadComposedSlotIds.m16059b(slotId);
        } else {
            this.postLookaheadComposedSlotIds.m16082y(i3, slotId);
        }
        this.currentPostLookaheadIndex++;
        if (!this.precomposeMap.containsKey(slotId)) {
            this.postLookaheadPrecomposeSlotHandleMap.put(slotId, m19713G(slotId, content));
            if (this.root.m20194X() == LayoutNode.LayoutState.LayingOut) {
                this.root.m20227q1(true);
            } else {
                LayoutNode.m20132t1(this.root, true, false, false, 6, null);
            }
        }
        LayoutNode layoutNode = (LayoutNode) this.precomposeMap.get(slotId);
        if (layoutNode == null) {
            return CollectionsKt.m151042n();
        }
        List listM20377g1 = layoutNode.m20206d0().m20377g1();
        int size = listM20377g1.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((LayoutNodeLayoutDelegate.MeasurePassDelegate) listM20377g1.get(i4)).m20386v1();
        }
        return listM20377g1;
    }

    /* JADX INFO: renamed from: H */
    private final void m19687H(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegateM20206d0 = layoutNode.m20206d0();
        LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
        measurePassDelegateM20206d0.m20374Q1(usageByParent);
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegateM20200a0 = layoutNode.m20200a0();
        if (lookaheadPassDelegateM20200a0 != null) {
            lookaheadPassDelegateM20200a0.m20334E1(usageByParent);
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m19688L(LayoutNode node, final NodeState nodeState) {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            LayoutNode layoutNode = this.root;
            layoutNode.ignoreRemeasureRequests = true;
            final Function2 content = nodeState.getContent();
            ReusableComposition composition = nodeState.getComposition();
            CompositionContext compositionContext = this.compositionContext;
            if (compositionContext == null) {
                throw new IllegalStateException("parent composition reference not set");
            }
            nodeState.m19728i(m19690N(composition, node, nodeState.getForceReuse(), compositionContext, ComposableLambdaKt.m16514c(-1750409193, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$3$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m19741b(Composer composer, int i3) {
                    if ((i3 & 3) == 2 && composer.mo14921b()) {
                        composer.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1750409193, i3, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:493)");
                    }
                    boolean zM19720a = nodeState.m19720a();
                    Function2 function2 = content;
                    composer.mo14929j(207, Boolean.valueOf(zM19720a));
                    boolean zMo14938s = composer.mo14938s(zM19720a);
                    composer.mo14936q(-869707859);
                    if (zM19720a) {
                        function2.invoke(composer, 0);
                    } else {
                        composer.mo14920a(zMo14938s);
                    }
                    composer.mo14933n();
                    composer.mo14907J();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m19741b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            })));
            nodeState.m19731l(false);
            layoutNode.ignoreRemeasureRequests = false;
            Unit unit = Unit.f175455a;
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        } catch (Throwable th) {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            throw th;
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m19689M(LayoutNode node, Object slotId, Function2 content) {
        HashMap map = this.nodeToNodeState;
        Object nodeState = map.get(node);
        if (nodeState == null) {
            nodeState = new NodeState(slotId, ComposableSingletons$SubcomposeLayoutKt.f28026a.m19616a(), null, 4, null);
            map.put(node, nodeState);
        }
        NodeState nodeState2 = (NodeState) nodeState;
        ReusableComposition composition = nodeState2.getComposition();
        boolean zMo15107y = composition != null ? composition.mo15107y() : true;
        if (nodeState2.getContent() != content || zMo15107y || nodeState2.getForceRecompose()) {
            nodeState2.m19729j(content);
            m19688L(node, nodeState2);
            nodeState2.m19730k(false);
        }
    }

    /* JADX INFO: renamed from: N */
    private final ReusableComposition m19690N(ReusableComposition existing, LayoutNode container, boolean reuseContent, CompositionContext parent, Function2 composable) {
        if (existing == null || existing.getDisposed()) {
            existing = Wrapper_androidKt.m21476a(container, parent);
        }
        if (reuseContent) {
            existing.mo15133h(composable);
        } else {
            existing.mo15106e(composable);
        }
        return existing;
    }

    /* JADX INFO: renamed from: O */
    private final LayoutNode m19691O(Object slotId) {
        int i3;
        if (this.reusableCount == 0) {
            return null;
        }
        int size = this.root.m20176N().size() - this.precomposedCount;
        int i4 = size - this.reusableCount;
        int i5 = size - 1;
        int i6 = i5;
        while (true) {
            if (i6 < i4) {
                i3 = -1;
                break;
            }
            if (Intrinsics.m151739e(m19682A(i6), slotId)) {
                i3 = i6;
                break;
            }
            i6--;
        }
        if (i3 == -1) {
            while (true) {
                if (i5 < i4) {
                    i6 = i5;
                    break;
                }
                Object obj = this.nodeToNodeState.get((LayoutNode) this.root.m20176N().get(i5));
                Intrinsics.m151741g(obj);
                NodeState nodeState = (NodeState) obj;
                if (nodeState.getSlotId() == SubcomposeLayoutKt.f28182a || this.slotReusePolicy.mo6263b(slotId, nodeState.getSlotId())) {
                    nodeState.m19732m(slotId);
                    i6 = i5;
                    i3 = i6;
                    break;
                }
                i5--;
            }
        }
        if (i3 == -1) {
            return null;
        }
        if (i6 != i4) {
            m19684D(i6, i4, 1);
        }
        this.reusableCount--;
        LayoutNode layoutNode = (LayoutNode) this.root.m20176N().get(i4);
        Object obj2 = this.nodeToNodeState.get(layoutNode);
        Intrinsics.m151741g(obj2);
        NodeState nodeState2 = (NodeState) obj2;
        nodeState2.m19727h(SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null));
        nodeState2.m19731l(true);
        nodeState2.m19730k(true);
        return layoutNode;
    }

    /* JADX INFO: renamed from: v */
    private final LayoutNode m19709v(int index) {
        LayoutNode layoutNode = new LayoutNode(true, 0, 2, null);
        LayoutNode layoutNode2 = this.root;
        layoutNode2.ignoreRemeasureRequests = true;
        this.root.m20147C0(index, layoutNode);
        layoutNode2.ignoreRemeasureRequests = false;
        return layoutNode;
    }

    /* JADX INFO: renamed from: w */
    private final void m19710w() {
        LayoutNode layoutNode = this.root;
        layoutNode.ignoreRemeasureRequests = true;
        Iterator it = this.nodeToNodeState.values().iterator();
        while (it.hasNext()) {
            ReusableComposition composition = ((NodeState) it.next()).getComposition();
            if (composition != null) {
                composition.dispose();
            }
        }
        this.root.m20221n1();
        layoutNode.ignoreRemeasureRequests = false;
        this.nodeToNodeState.clear();
        this.slotIdToNode.clear();
        this.precomposedCount = 0;
        this.reusableCount = 0;
        this.precomposeMap.clear();
        m19712B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m19711y() {
        CollectionsKt.m151066K(this.postLookaheadPrecomposeSlotHandleMap.entrySet(), new Function1<Map.Entry<Object, SubcomposeLayoutState.PrecomposedSlotHandle>, Boolean>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$disposeUnusedSlotsInPostLookahead$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Map.Entry entry) {
                boolean z2;
                Object key = entry.getKey();
                SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) entry.getValue();
                int iM16072o = this.f28115g.postLookaheadComposedSlotIds.m16072o(key);
                if (iM16072o < 0 || iM16072o >= this.f28115g.currentPostLookaheadIndex) {
                    precomposedSlotHandle.dispose();
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public final void m19712B() {
        int size = this.root.m20176N().size();
        if (this.nodeToNodeState.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.reusableCount) - this.precomposedCount >= 0) {
            if (this.precomposeMap.size() == this.precomposedCount) {
                return;
            }
            throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.size()).toString());
        }
        throw new IllegalArgumentException(("Incorrect state. Total children " + size + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount).toString());
    }

    /* JADX INFO: renamed from: G */
    public final SubcomposeLayoutState.PrecomposedSlotHandle m19713G(final Object slotId, Function2 content) {
        if (!this.root.m20171L0()) {
            return new SubcomposeLayoutState.PrecomposedSlotHandle() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$1
                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                /* JADX INFO: renamed from: a */
                public /* synthetic */ void mo19738a(Object obj, Function1 function1) {
                    AbstractC1630h.m19880c(this, obj, function1);
                }

                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                /* JADX INFO: renamed from: b */
                public /* synthetic */ int mo19739b() {
                    return AbstractC1630h.m19878a(this);
                }

                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                /* JADX INFO: renamed from: c */
                public /* synthetic */ void mo19740c(int i3, long j3) {
                    AbstractC1630h.m19879b(this, i3, j3);
                }

                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                public void dispose() {
                }
            };
        }
        m19712B();
        if (!this.slotIdToNode.containsKey(slotId)) {
            this.postLookaheadPrecomposeSlotHandleMap.remove(slotId);
            HashMap map = this.precomposeMap;
            Object objM19691O = map.get(slotId);
            if (objM19691O == null) {
                objM19691O = m19691O(slotId);
                if (objM19691O != null) {
                    m19684D(this.root.m20176N().indexOf(objM19691O), this.root.m20176N().size(), 1);
                    this.precomposedCount++;
                } else {
                    objM19691O = m19709v(this.root.m20176N().size());
                    this.precomposedCount++;
                }
                map.put(slotId, objM19691O);
            }
            m19689M((LayoutNode) objM19691O, slotId, content);
        }
        return new SubcomposeLayoutState.PrecomposedSlotHandle() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$2
            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            /* JADX INFO: renamed from: a */
            public void mo19738a(Object key, Function1 block) {
                NodeChain nodes;
                Modifier.Node node;
                LayoutNode layoutNode = (LayoutNode) this.f28116a.precomposeMap.get(slotId);
                if (layoutNode == null || (nodes = layoutNode.getNodes()) == null || (node = nodes.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String()) == null) {
                    return;
                }
                TraversableNodeKt.m20748e(node, key, block);
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            /* JADX INFO: renamed from: b */
            public int mo19739b() {
                List listM20159H;
                LayoutNode layoutNode = (LayoutNode) this.f28116a.precomposeMap.get(slotId);
                if (layoutNode == null || (listM20159H = layoutNode.m20159H()) == null) {
                    return 0;
                }
                return listM20159H.size();
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            /* JADX INFO: renamed from: c */
            public void mo19740c(int index, long constraints) {
                LayoutNode layoutNode = (LayoutNode) this.f28116a.precomposeMap.get(slotId);
                if (layoutNode == null || !layoutNode.m20171L0()) {
                    return;
                }
                int size = layoutNode.m20159H().size();
                if (index < 0 || index >= size) {
                    throw new IndexOutOfBoundsException("Index (" + index + ") is out of bound of [0, " + size + ')');
                }
                if (layoutNode.mo19670p()) {
                    throw new IllegalArgumentException("Pre-measure called on node that is not placed");
                }
                LayoutNode layoutNode2 = this.f28116a.root;
                layoutNode2.ignoreRemeasureRequests = true;
                LayoutNodeKt.m20266b(layoutNode).mo20687h((LayoutNode) layoutNode.m20159H().get(index), constraints);
                layoutNode2.ignoreRemeasureRequests = false;
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public void dispose() {
                this.f28116a.m19712B();
                LayoutNode layoutNode = (LayoutNode) this.f28116a.precomposeMap.remove(slotId);
                if (layoutNode != null) {
                    if (this.f28116a.precomposedCount <= 0) {
                        throw new IllegalStateException("No pre-composed items to dispose");
                    }
                    int iIndexOf = this.f28116a.root.m20176N().indexOf(layoutNode);
                    if (iIndexOf < this.f28116a.root.m20176N().size() - this.f28116a.precomposedCount) {
                        throw new IllegalStateException("Item is not in pre-composed item range");
                    }
                    this.f28116a.reusableCount++;
                    this.f28116a.precomposedCount--;
                    int size = (this.f28116a.root.m20176N().size() - this.f28116a.precomposedCount) - this.f28116a.reusableCount;
                    this.f28116a.m19684D(iIndexOf, size, 1);
                    this.f28116a.m19718x(size);
                }
            }
        };
    }

    /* JADX INFO: renamed from: I */
    public final void m19714I(CompositionContext compositionContext) {
        this.compositionContext = compositionContext;
    }

    /* JADX INFO: renamed from: J */
    public final void m19715J(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        if (this.slotReusePolicy != subcomposeSlotReusePolicy) {
            this.slotReusePolicy = subcomposeSlotReusePolicy;
            m19683C(false);
            LayoutNode.m20137x1(this.root, false, false, false, 7, null);
        }
    }

    /* JADX INFO: renamed from: K */
    public final List m19716K(Object slotId, Function2 content) {
        m19712B();
        LayoutNode.LayoutState layoutStateM20194X = this.root.m20194X();
        LayoutNode.LayoutState layoutState = LayoutNode.LayoutState.Measuring;
        if (!(layoutStateM20194X == layoutState || layoutStateM20194X == LayoutNode.LayoutState.LayingOut || layoutStateM20194X == LayoutNode.LayoutState.LookaheadMeasuring || layoutStateM20194X == LayoutNode.LayoutState.LookaheadLayingOut)) {
            InlineClassHelperKt.m19569b("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap map = this.slotIdToNode;
        Object obj = map.get(slotId);
        if (obj == null) {
            obj = (LayoutNode) this.precomposeMap.remove(slotId);
            if (obj != null) {
                if (!(this.precomposedCount > 0)) {
                    InlineClassHelperKt.m19569b("Check failed.");
                }
                this.precomposedCount--;
            } else {
                LayoutNode layoutNodeM19691O = m19691O(slotId);
                if (layoutNodeM19691O == null) {
                    layoutNodeM19691O = m19709v(this.currentIndex);
                }
                obj = layoutNodeM19691O;
            }
            map.put(slotId, obj);
        }
        LayoutNode layoutNode = (LayoutNode) obj;
        if (CollectionsKt.m151154x0(this.root.m20176N(), this.currentIndex) != layoutNode) {
            int iIndexOf = this.root.m20176N().indexOf(layoutNode);
            int i3 = this.currentIndex;
            if (iIndexOf < i3) {
                throw new IllegalArgumentException(("Key \"" + slotId + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i3 != iIndexOf) {
                m19685E(this, iIndexOf, i3, 0, 4, null);
            }
        }
        this.currentIndex++;
        m19689M(layoutNode, slotId, content);
        return (layoutStateM20194X == layoutState || layoutStateM20194X == LayoutNode.LayoutState.LayingOut) ? layoutNode.m20156G() : layoutNode.m20154F();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /* JADX INFO: renamed from: b */
    public void mo14895b() {
        m19710w();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /* JADX INFO: renamed from: e */
    public void mo14896e() {
        m19683C(true);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    /* JADX INFO: renamed from: k */
    public void mo14897k() {
        m19683C(false);
    }

    /* JADX INFO: renamed from: u */
    public final MeasurePolicy m19717u(final Function2 block) {
        final String str = this.NoIntrinsicsMessage;
        return new LayoutNode.NoIntrinsicsMeasurePolicy(str) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
            @Override // androidx.compose.p005ui.layout.MeasurePolicy
            /* JADX INFO: renamed from: a */
            public MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                this.f28103b.scope.m19736p(measureScope.getLayoutDirection());
                this.f28103b.scope.m19734m(measureScope.getDensity());
                this.f28103b.scope.m19735n(measureScope.getFontScale());
                if (measureScope.mo6277V0() || this.f28103b.root.getLookaheadRoot() == null) {
                    this.f28103b.currentIndex = 0;
                    final MeasureResult measureResult = (MeasureResult) block.invoke(this.f28103b.scope, Constraints.m23507a(j3));
                    final int i3 = this.f28103b.currentIndex;
                    final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.f28103b;
                    return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$2
                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: getHeight */
                        public int getF28097b() {
                            return measureResult.getF28097b();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: getWidth */
                        public int getF28096a() {
                            return measureResult.getF28096a();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: n */
                        public Map getF28098c() {
                            return measureResult.getF28098c();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: o */
                        public Function1 getF28099d() {
                            return measureResult.getF28099d();
                        }

                        @Override // androidx.compose.p005ui.layout.MeasureResult
                        /* JADX INFO: renamed from: p */
                        public void mo5798p() {
                            layoutNodeSubcompositionsState.currentIndex = i3;
                            measureResult.mo5798p();
                            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = layoutNodeSubcompositionsState;
                            layoutNodeSubcompositionsState2.m19718x(layoutNodeSubcompositionsState2.currentIndex);
                        }
                    };
                }
                this.f28103b.currentPostLookaheadIndex = 0;
                final MeasureResult measureResult2 = (MeasureResult) block.invoke(this.f28103b.postLookaheadMeasureScope, Constraints.m23507a(j3));
                final int i4 = this.f28103b.currentPostLookaheadIndex;
                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = this.f28103b;
                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1
                    @Override // androidx.compose.p005ui.layout.MeasureResult
                    /* JADX INFO: renamed from: getHeight */
                    public int getF28097b() {
                        return measureResult2.getF28097b();
                    }

                    @Override // androidx.compose.p005ui.layout.MeasureResult
                    /* JADX INFO: renamed from: getWidth */
                    public int getF28096a() {
                        return measureResult2.getF28096a();
                    }

                    @Override // androidx.compose.p005ui.layout.MeasureResult
                    /* JADX INFO: renamed from: n */
                    public Map getF28098c() {
                        return measureResult2.getF28098c();
                    }

                    @Override // androidx.compose.p005ui.layout.MeasureResult
                    /* JADX INFO: renamed from: o */
                    public Function1 getF28099d() {
                        return measureResult2.getF28099d();
                    }

                    @Override // androidx.compose.p005ui.layout.MeasureResult
                    /* JADX INFO: renamed from: p */
                    public void mo5798p() {
                        layoutNodeSubcompositionsState2.currentPostLookaheadIndex = i4;
                        measureResult2.mo5798p();
                        layoutNodeSubcompositionsState2.m19711y();
                    }
                };
            }
        };
    }

    /* JADX INFO: renamed from: x */
    public final void m19718x(int startIndex) {
        boolean z2 = false;
        this.reusableCount = 0;
        int size = (this.root.m20176N().size() - this.precomposedCount) - 1;
        if (startIndex <= size) {
            this.reusableSlotIdsSet.clear();
            if (startIndex <= size) {
                int i3 = startIndex;
                while (true) {
                    this.reusableSlotIdsSet.add(m19682A(i3));
                    if (i3 == size) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.slotReusePolicy.mo6262a(this.reusableSlotIdsSet);
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotM16668d = companion.m16668d();
            Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.getReadObserver() : null;
            Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
            boolean z3 = false;
            while (size >= startIndex) {
                try {
                    LayoutNode layoutNode = (LayoutNode) this.root.m20176N().get(size);
                    Object obj = this.nodeToNodeState.get(layoutNode);
                    Intrinsics.m151741g(obj);
                    NodeState nodeState = (NodeState) obj;
                    Object slotId = nodeState.getSlotId();
                    if (this.reusableSlotIdsSet.contains(slotId)) {
                        this.reusableCount++;
                        if (nodeState.m19720a()) {
                            m19687H(layoutNode);
                            nodeState.m19726g(false);
                            z3 = true;
                        }
                    } else {
                        LayoutNode layoutNode2 = this.root;
                        layoutNode2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.remove(layoutNode);
                        ReusableComposition composition = nodeState.getComposition();
                        if (composition != null) {
                            composition.dispose();
                        }
                        this.root.m20223o1(size, 1);
                        layoutNode2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.remove(slotId);
                    size--;
                } catch (Throwable th) {
                    companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
                    throw th;
                }
            }
            Unit unit = Unit.f175455a;
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
            z2 = z3;
        }
        if (z2) {
            Snapshot.INSTANCE.m16676o();
        }
        m19712B();
    }

    /* JADX INFO: renamed from: z */
    public final void m19719z() {
        if (this.reusableCount != this.root.m20176N().size()) {
            Iterator it = this.nodeToNodeState.entrySet().iterator();
            while (it.hasNext()) {
                ((NodeState) ((Map.Entry) it.next()).getValue()).m19730k(true);
            }
            if (this.root.m20208e0()) {
                return;
            }
            LayoutNode.m20137x1(this.root, false, false, false, 7, null);
        }
    }
}
