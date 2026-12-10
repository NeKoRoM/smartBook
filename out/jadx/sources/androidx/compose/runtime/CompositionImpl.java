package androidx.compose.runtime;

import androidx.collection.MutableIntList;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMap;
import androidx.collection.ScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.animation.core.AbstractC0565k;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.ReaderKind;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.tooling.CompositionObserver;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¨\u0001B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0011\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0014J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J!\u0010*\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b*\u0010+J)\u0010/\u001a\u00020.2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020,2\b\u0010)\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001601H\u0002¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b5\u00106J\"\u00107\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0016¢\u0006\u0004\b7\u0010\u0012J\"\u00108\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0016¢\u0006\u0004\b8\u0010\u0012J\"\u00109\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0016¢\u0006\u0004\b9\u0010\u0012J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010\u0014J\u001d\u0010;\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cH\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010=\u001a\u00020\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020\u000e2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010\"J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bC\u0010\"J\u000f\u0010D\u001a\u00020\u0018H\u0016¢\u0006\u0004\bD\u0010EJ+\u0010J\u001a\u00020\u000e2\u001a\u0010I\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020H\u0012\u0006\u0012\u0004\u0018\u00010H0G0FH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000eH\u0016¢\u0006\u0004\bP\u0010\u0014J\u000f\u0010Q\u001a\u00020\u000eH\u0016¢\u0006\u0004\bQ\u0010\u0014J\u000f\u0010R\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010\u0014J\u000f\u0010S\u001a\u00020\u000eH\u0016¢\u0006\u0004\bS\u0010\u0014J\u000f\u0010T\u001a\u00020\u000eH\u0016¢\u0006\u0004\bT\u0010\u0014J5\u0010Y\u001a\u00028\u0000\"\u0004\b\u0000\u0010U2\b\u0010V\u001a\u0004\u0018\u00010\u00012\u0006\u0010X\u001a\u00020W2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\bY\u0010ZJ!\u0010[\u001a\u00020.2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b_\u0010`J\u001b\u0010b\u001a\u00020\u000e2\n\u0010M\u001a\u0006\u0012\u0002\b\u00030aH\u0000¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u000eH\u0016¢\u0006\u0004\bd\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010eR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010fR(\u0010k\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160gj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0016`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010lR \u0010r\u001a\b\u0012\u0004\u0012\u00020o0n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b[\u0010p\u0012\u0004\bq\u0010\u0014R \u0010x\u001a\u00020s8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b8\u0010t\u0012\u0004\bw\u0010\u0014\u001a\u0004\bu\u0010vR \u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020'018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020'0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010}R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020'0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010}R%\u0010\u0080\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030a018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010zR\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010\u0081\u0001R\u0016\u0010\u0082\u0001\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010\u0081\u0001R!\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020'018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010zR#\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0016018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010zR.\u0010\u008a\u0001\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u001d\n\u0005\b%\u0010\u0085\u0001\u0012\u0005\b\u0089\u0001\u0010\u0014\u001a\u0005\b\u0086\u0001\u0010E\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u008b\u0001R\u0017\u0010\u008d\u0001\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010!R\u001f\u0010\u0092\u0001\u001a\u00030\u008e\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b@\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0017\u0010\u0095\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010\u0094\u0001R\u0018\u0010\u0097\u0001\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0096\u0001R\u001b\u0010\u0099\u0001\u001a\u00020\u00188\u0006¢\u0006\u000f\n\u0006\b\u0098\u0001\u0010\u0085\u0001\u001a\u0005\b\u0099\u0001\u0010ER\u0018\u0010\u009a\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0085\u0001R3\u0010 \u0001\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0005\b\u009f\u0001\u0010\u0012R\u0016\u0010¢\u0001\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010ER\u0013\u0010\n\u001a\u00020\t8F¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010¥\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010ER\u0015\u0010¦\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010ER\u0016\u0010§\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010E¨\u0006©\u0001"}, m150671d2 = {"Landroidx/compose/runtime/CompositionImpl;", "Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/ReusableComposition;", "Landroidx/compose/runtime/RecomposeScopeOwner;", "Landroidx/compose/runtime/CompositionServices;", "Landroidx/compose/runtime/CompositionContext;", "parent", "Landroidx/compose/runtime/Applier;", "applier", "Lkotlin/coroutines/CoroutineContext;", "recomposeContext", "<init>", "(Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/Applier;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "B", "(Lkotlin/jvm/functions/Function2;)V", "C", "()V", "D", "", "value", "", "forgetConditionalScopes", "j", "(Ljava/lang/Object;Z)V", "", "values", TtmlNode.TAG_P, "(Ljava/util/Set;Z)V", "r", "I", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/changelist/ChangeList;", "changes", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/runtime/changelist/ChangeList;)V", "Landroidx/compose/runtime/RecomposeScopeImpl;", "scope", C13467f5.f100128o, "N", "(Landroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)Z", "Landroidx/compose/runtime/Anchor;", "anchor", "Landroidx/compose/runtime/InvalidationResult;", "H", "(Landroidx/compose/runtime/RecomposeScopeImpl;Landroidx/compose/runtime/Anchor;Ljava/lang/Object;)Landroidx/compose/runtime/InvalidationResult;", "Landroidx/compose/runtime/collection/ScopeMap;", "M", "()Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/tooling/CompositionObserver;", "J", "()Landroidx/compose/runtime/tooling/CompositionObserver;", "e", "h", "l", "dispose", "u", "(Ljava/util/Set;)V", "f", "(Ljava/util/Set;)Z", "block", "t", "(Lkotlin/jvm/functions/Function0;)V", "a", "x", "s", "()Z", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "references", C13832nb.f102296q, "(Ljava/util/List;)V", "Landroidx/compose/runtime/MovableContentState;", "state", "c", "(Landroidx/compose/runtime/MovableContentState;)V", "v", "m", CampaignEx.JSON_KEY_AD_K, "z", "A", "R", "to", "", "groupIndex", "o", "(Landroidx/compose/runtime/ControlledComposition;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "g", "(Landroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)Landroidx/compose/runtime/InvalidationResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/RecomposeScopeImpl;)V", "L", "(Ljava/lang/Object;Landroidx/compose/runtime/RecomposeScopeImpl;)V", "Landroidx/compose/runtime/DerivedState;", "K", "(Landroidx/compose/runtime/DerivedState;)V", "deactivate", "Landroidx/compose/runtime/CompositionContext;", "Landroidx/compose/runtime/Applier;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/concurrent/atomic/AtomicReference;", "pendingModifications", "Ljava/lang/Object;", "lock", "", "Landroidx/compose/runtime/RememberObserver;", "Ljava/util/Set;", "getAbandonSet$annotations", "abandonSet", "Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/SlotTable;", "getSlotTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "getSlotTable$runtime_release$annotations", "slotTable", "i", "Landroidx/compose/runtime/collection/ScopeMap;", "observations", "Landroidx/collection/MutableScatterSet;", "Landroidx/collection/MutableScatterSet;", "invalidatedScopes", "conditionallyInvalidatedScopes", "derivedStates", "Landroidx/compose/runtime/changelist/ChangeList;", "lateChanges", "observationsProcessed", "invalidations", "Z", "getPendingInvalidScopes$runtime_release", "setPendingInvalidScopes$runtime_release", "(Z)V", "getPendingInvalidScopes$runtime_release$annotations", "pendingInvalidScopes", "Landroidx/compose/runtime/CompositionImpl;", "invalidationDelegate", "invalidationDelegateGroup", "Landroidx/compose/runtime/CompositionObserverHolder;", "Landroidx/compose/runtime/CompositionObserverHolder;", "F", "()Landroidx/compose/runtime/CompositionObserverHolder;", "observerHolder", "Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/ComposerImpl;", "composer", "Lkotlin/coroutines/CoroutineContext;", "_recomposeContext", "w", "isRoot", "disposed", "y", "Lkotlin/jvm/functions/Function2;", "getComposable", "()Lkotlin/jvm/functions/Function2;", "setComposable", "composable", "E", "areChildrenComposing", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Lkotlin/coroutines/CoroutineContext;", "isComposing", "isDisposed", "hasInvalidations", "RememberEventDispatcher", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CompositionImpl implements ControlledComposition, ReusableComposition, RecomposeScopeOwner, CompositionServices {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CompositionContext parent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Applier applier;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicReference pendingModifications;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Set abandonSet;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SlotTable slotTable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ScopeMap observations;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableScatterSet invalidatedScopes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableScatterSet conditionallyInvalidatedScopes;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ScopeMap derivedStates;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ChangeList changes;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ChangeList lateChanges;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ScopeMap observationsProcessed;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private ScopeMap invalidations;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean pendingInvalidScopes;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private CompositionImpl invalidationDelegate;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int invalidationDelegateGroup;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final CompositionObserverHolder observerHolder;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final ComposerImpl composer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final CoroutineContext _recomposeContext;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final boolean isRoot;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean disposed;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Function2 composable;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00160#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-¨\u00060"}, m150671d2 = {"Landroidx/compose/runtime/CompositionImpl$RememberEventDispatcher;", "Landroidx/compose/runtime/RememberManager;", "", "Landroidx/compose/runtime/RememberObserver;", "abandoning", "<init>", "(Ljava/util/Set;)V", "", C13467f5.f100128o, "", "endRelativeOrder", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "endRelativeAfter", "", "j", "(Ljava/lang/Object;III)V", "i", "(I)V", "e", "(Landroidx/compose/runtime/RememberObserver;)V", "c", "(Landroidx/compose/runtime/RememberObserver;III)V", "Lkotlin/Function0;", "effect", "a", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/ComposeNodeLifecycleCallback;III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "()V", "h", "f", "Ljava/util/Set;", "", "Ljava/util/List;", "remembering", "leaving", "sideEffects", "Landroidx/collection/MutableScatterSet;", "Landroidx/collection/MutableScatterSet;", "releasing", "pending", "Landroidx/collection/MutableIntList;", "Landroidx/collection/MutableIntList;", "priorities", "afters", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private static final class RememberEventDispatcher implements RememberManager {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Set abandoning;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private MutableScatterSet releasing;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List remembering = new ArrayList();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List leaving = new ArrayList();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List sideEffects = new ArrayList();

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final List pending = new ArrayList();

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final MutableIntList priorities = new MutableIntList(0, 1, null);

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final MutableIntList afters = new MutableIntList(0, 1, null);

        public RememberEventDispatcher(Set set) {
            this.abandoning = set;
        }

        /* JADX INFO: renamed from: i */
        private final void m15146i(int endRelativeOrder) {
            int i3 = 0;
            if (this.pending.isEmpty()) {
                return;
            }
            List listT = null;
            MutableIntList mutableIntList = null;
            MutableIntList mutableIntList2 = null;
            int i4 = 0;
            while (i4 < this.afters.get_size()) {
                if (endRelativeOrder <= this.afters.m2263a(i4)) {
                    Object objRemove = this.pending.remove(i4);
                    int iM2383n = this.afters.m2383n(i4);
                    int iM2383n2 = this.priorities.m2383n(i4);
                    if (listT == null) {
                        listT = CollectionsKt.m151048t(objRemove);
                        mutableIntList2 = new MutableIntList(0, 1, null);
                        mutableIntList2.m2378i(iM2383n);
                        mutableIntList = new MutableIntList(0, 1, null);
                        mutableIntList.m2378i(iM2383n2);
                    } else {
                        Intrinsics.m151742h(mutableIntList, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        Intrinsics.m151742h(mutableIntList2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        listT.add(objRemove);
                        mutableIntList2.m2378i(iM2383n);
                        mutableIntList.m2378i(iM2383n2);
                    }
                } else {
                    i4++;
                }
            }
            if (listT != null) {
                Intrinsics.m151742h(mutableIntList, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                Intrinsics.m151742h(mutableIntList2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = listT.size() - 1;
                while (i3 < size) {
                    int i5 = i3 + 1;
                    int size2 = listT.size();
                    for (int i6 = i5; i6 < size2; i6++) {
                        int iM2263a = mutableIntList2.m2263a(i3);
                        int iM2263a2 = mutableIntList2.m2263a(i6);
                        if (iM2263a < iM2263a2 || (iM2263a2 == iM2263a && mutableIntList.m2263a(i3) < mutableIntList.m2263a(i6))) {
                            CompositionKt.m15163h(listT, i3, i6);
                            CompositionKt.m15162g(mutableIntList, i3, i6);
                            CompositionKt.m15162g(mutableIntList2, i3, i6);
                        }
                    }
                    i3 = i5;
                }
                this.leaving.addAll(listT);
            }
        }

        /* JADX INFO: renamed from: j */
        private final void m15147j(Object instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            m15146i(endRelativeOrder);
            if (endRelativeAfter < 0 || endRelativeAfter >= endRelativeOrder) {
                this.leaving.add(instance);
                return;
            }
            this.pending.add(instance);
            this.priorities.m2378i(priority);
            this.afters.m2378i(endRelativeAfter);
        }

        @Override // androidx.compose.runtime.RememberManager
        /* JADX INFO: renamed from: a */
        public void mo15148a(Function0 effect) {
            this.sideEffects.add(effect);
        }

        @Override // androidx.compose.runtime.RememberManager
        /* JADX INFO: renamed from: b */
        public void mo15149b(ComposeNodeLifecycleCallback instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            m15147j(instance, endRelativeOrder, priority, endRelativeAfter);
        }

        @Override // androidx.compose.runtime.RememberManager
        /* JADX INFO: renamed from: c */
        public void mo15150c(RememberObserver instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            m15147j(instance, endRelativeOrder, priority, endRelativeAfter);
        }

        @Override // androidx.compose.runtime.RememberManager
        /* JADX INFO: renamed from: d */
        public void mo15151d(ComposeNodeLifecycleCallback instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            MutableScatterSet mutableScatterSetM2622a = this.releasing;
            if (mutableScatterSetM2622a == null) {
                mutableScatterSetM2622a = ScatterSetKt.m2622a();
                this.releasing = mutableScatterSetM2622a;
            }
            mutableScatterSetM2622a.m2545x(instance);
            m15147j(instance, endRelativeOrder, priority, endRelativeAfter);
        }

        @Override // androidx.compose.runtime.RememberManager
        /* JADX INFO: renamed from: e */
        public void mo15152e(RememberObserver instance) {
            this.remembering.add(instance);
        }

        /* JADX INFO: renamed from: f */
        public final void m15153f() {
            if (this.abandoning.isEmpty()) {
                return;
            }
            Object objM15871a = Trace.f25157a.m15871a("Compose:abandons");
            try {
                Iterator it = this.abandoning.iterator();
                while (it.hasNext()) {
                    RememberObserver rememberObserver = (RememberObserver) it.next();
                    it.remove();
                    rememberObserver.mo3051c();
                }
                Unit unit = Unit.f175455a;
            } finally {
                Trace.f25157a.m15872b(objM15871a);
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m15154g() {
            m15146i(Integer.MIN_VALUE);
            if (!this.leaving.isEmpty()) {
                Object objM15871a = Trace.f25157a.m15871a("Compose:onForgotten");
                try {
                    MutableScatterSet mutableScatterSet = this.releasing;
                    for (int size = this.leaving.size() - 1; -1 < size; size--) {
                        Object obj = this.leaving.get(size);
                        if (obj instanceof RememberObserver) {
                            this.abandoning.remove(obj);
                            ((RememberObserver) obj).mo3052d();
                        }
                        if (obj instanceof ComposeNodeLifecycleCallback) {
                            if (mutableScatterSet == null || !mutableScatterSet.m2614b(obj)) {
                                ((ComposeNodeLifecycleCallback) obj).mo14896e();
                            } else {
                                ((ComposeNodeLifecycleCallback) obj).mo14895b();
                            }
                        }
                    }
                    Unit unit = Unit.f175455a;
                    Trace.f25157a.m15872b(objM15871a);
                } catch (Throwable th) {
                    Trace.f25157a.m15872b(objM15871a);
                    throw th;
                }
            }
            if (this.remembering.isEmpty()) {
                return;
            }
            Object objM15871a2 = Trace.f25157a.m15871a("Compose:onRemembered");
            try {
                List list = this.remembering;
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    RememberObserver rememberObserver = (RememberObserver) list.get(i3);
                    this.abandoning.remove(rememberObserver);
                    rememberObserver.mo3050b();
                }
                Unit unit2 = Unit.f175455a;
            } finally {
                Trace.f25157a.m15872b(objM15871a2);
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m15155h() {
            if (this.sideEffects.isEmpty()) {
                return;
            }
            Object objM15871a = Trace.f25157a.m15871a("Compose:sideeffects");
            try {
                List list = this.sideEffects;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Function0) list.get(i3)).invoke();
                }
                this.sideEffects.clear();
                Unit unit = Unit.f175455a;
            } finally {
                Trace.f25157a.m15872b(objM15871a);
            }
        }
    }

    public CompositionImpl(CompositionContext compositionContext, Applier applier, CoroutineContext coroutineContext) {
        this.parent = compositionContext;
        this.applier = applier;
        this.pendingModifications = new AtomicReference(null);
        this.lock = new Object();
        Set setM2539m = new MutableScatterSet(0, 1, null).m2539m();
        this.abandonSet = setM2539m;
        SlotTable slotTable = new SlotTable();
        if (compositionContext.mo15036d()) {
            slotTable.m15593g();
        }
        if (compositionContext.getCollectingSourceInformation()) {
            slotTable.m15594h();
        }
        this.slotTable = slotTable;
        this.observations = new ScopeMap();
        this.invalidatedScopes = new MutableScatterSet(0, 1, null);
        this.conditionallyInvalidatedScopes = new MutableScatterSet(0, 1, null);
        this.derivedStates = new ScopeMap();
        ChangeList changeList = new ChangeList();
        this.changes = changeList;
        ChangeList changeList2 = new ChangeList();
        this.lateChanges = changeList2;
        this.observationsProcessed = new ScopeMap();
        this.invalidations = new ScopeMap();
        this.observerHolder = new CompositionObserverHolder(null, false, 3, null);
        ComposerImpl composerImpl = new ComposerImpl(applier, compositionContext, slotTable, setM2539m, changeList, changeList2, this);
        compositionContext.mo15049q(composerImpl);
        this.composer = composerImpl;
        this._recomposeContext = coroutineContext;
        this.isRoot = compositionContext instanceof Recomposer;
        this.composable = ComposableSingletons$CompositionKt.f24592a.m14886a();
    }

    public /* synthetic */ CompositionImpl(CompositionContext compositionContext, Applier applier, CoroutineContext coroutineContext, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(compositionContext, applier, (i3 & 4) != 0 ? null : coroutineContext);
    }

    /* JADX INFO: renamed from: B */
    private final void m15109B(Function2 content) {
        if (this.disposed) {
            PreconditionsKt.m15369b("The composition is disposed");
        }
        this.composable = content;
        this.parent.mo15033a(this, content);
    }

    /* JADX INFO: renamed from: C */
    private final void m15110C() {
        Object andSet = this.pendingModifications.getAndSet(CompositionKt.f24707a);
        if (andSet != null) {
            if (Intrinsics.m151739e(andSet, CompositionKt.f24707a)) {
                ComposerKt.m15098t("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                m15120p((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ComposerKt.m15098t("corrupt pendingModifications drain: " + this.pendingModifications);
                throw new KotlinNothingValueException();
            }
            for (Set set : (Set[]) andSet) {
                m15120p(set, true);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private final void m15111D() {
        Object andSet = this.pendingModifications.getAndSet(null);
        if (Intrinsics.m151739e(andSet, CompositionKt.f24707a)) {
            return;
        }
        if (andSet instanceof Set) {
            m15120p((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m15120p(set, false);
            }
            return;
        }
        if (andSet == null) {
            ComposerKt.m15098t("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        ComposerKt.m15098t("corrupt pendingModifications drain: " + this.pendingModifications);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: E */
    private final boolean m15112E() {
        return this.composer.m15008D0();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[Catch: all -> 0x001e, LOOP:0: B:33:0x0066->B:46:0x00a5, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0033, B:23:0x003e, B:25:0x0042, B:26:0x004a, B:28:0x0056, B:30:0x005a, B:33:0x0066, B:35:0x0076, B:37:0x0082, B:39:0x008c, B:42:0x0097, B:46:0x00a5, B:47:0x00a8, B:50:0x00ad), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad A[Catch: all -> 0x001e, EDGE_INSN: B:50:0x00ad->B:51:0x00b2 BREAK  A[LOOP:0: B:33:0x0066->B:46:0x00a5], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0033, B:23:0x003e, B:25:0x0042, B:26:0x004a, B:28:0x0056, B:30:0x005a, B:33:0x0066, B:35:0x0076, B:37:0x0082, B:39:0x008c, B:42:0x0097, B:46:0x00a5, B:47:0x00a8, B:50:0x00ad), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad A[SYNTHETIC] */
    /* JADX INFO: renamed from: H */
    private final InvalidationResult m15113H(RecomposeScopeImpl scope, Anchor anchor, Object instance) {
        synchronized (this.lock) {
            try {
                CompositionImpl compositionImpl = this.invalidationDelegate;
                CompositionImpl compositionImpl2 = null;
                if (compositionImpl != null) {
                    if (!this.slotTable.m15605y(this.invalidationDelegateGroup, anchor)) {
                        compositionImpl = null;
                    }
                    compositionImpl2 = compositionImpl;
                }
                if (compositionImpl2 == null) {
                    if (m15117N(scope, instance)) {
                        return InvalidationResult.IMMINENT;
                    }
                    CompositionObserver compositionObserverM15115J = m15115J();
                    if (instance == null) {
                        this.invalidations.m16103i(scope, ScopeInvalidated.f25010a);
                    } else if (compositionObserverM15115J != null || (instance instanceof DerivedState)) {
                        Object objM2595d = this.invalidations.getMap().m2595d(scope);
                        if (objM2595d == null) {
                            this.invalidations.m16095a(scope, instance);
                            break;
                        }
                        if (objM2595d instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet = (MutableScatterSet) objM2595d;
                            Object[] objArr = mutableScatterSet.elements;
                            long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                            int length = jArr.length - 2;
                            if (length < 0) {
                                this.invalidations.m16095a(scope, instance);
                                break;
                            }
                            int i3 = 0;
                            loop0: while (true) {
                                long j3 = jArr[i3];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        if ((j3 & 255) < 128 && objArr[(i3 << 3) + i5] == ScopeInvalidated.f25010a) {
                                            break loop0;
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i4 == 8) {
                                        if (i3 == length) {
                                            i3++;
                                        }
                                    }
                                    this.invalidations.m16095a(scope, instance);
                                    break;
                                }
                                if (i3 == length) {
                                    this.invalidations.m16095a(scope, instance);
                                    break;
                                }
                                i3++;
                            }
                        } else {
                            if (objM2595d != ScopeInvalidated.f25010a) {
                                this.invalidations.m16095a(scope, instance);
                                break;
                            }
                        }
                    } else {
                        this.invalidations.m16103i(scope, ScopeInvalidated.f25010a);
                    }
                }
                if (compositionImpl2 != null) {
                    return compositionImpl2.m15113H(scope, anchor, instance);
                }
                this.parent.mo15045m(this);
                return mo15143w() ? InvalidationResult.DEFERRED : InvalidationResult.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m15114I(Object value) {
        Object objM2595d = this.observations.getMap().m2595d(value);
        if (objM2595d == null) {
            return;
        }
        if (!(objM2595d instanceof MutableScatterSet)) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objM2595d;
            if (recomposeScopeImpl.m15422s(value) == InvalidationResult.IMMINENT) {
                this.observationsProcessed.m16095a(value, recomposeScopeImpl);
                return;
            }
            return;
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) objM2595d;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objArr[(i3 << 3) + i5];
                        if (recomposeScopeImpl2.m15422s(value) == InvalidationResult.IMMINENT) {
                            this.observationsProcessed.m16095a(value, recomposeScopeImpl2);
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private final CompositionObserver m15115J() {
        CompositionObserverHolder compositionObserverHolder = this.observerHolder;
        if (compositionObserverHolder.getRoot()) {
            return compositionObserverHolder.getObserver();
        }
        CompositionObserverHolder compositionObserverHolderMo15042j = this.parent.getObserverHolder();
        CompositionObserver observer = compositionObserverHolderMo15042j != null ? compositionObserverHolderMo15042j.getObserver() : null;
        if (!Intrinsics.m151739e(observer, compositionObserverHolder.getObserver())) {
            compositionObserverHolder.m15186c(observer);
        }
        return observer;
    }

    /* JADX INFO: renamed from: M */
    private final ScopeMap m15116M() {
        ScopeMap scopeMap = this.invalidations;
        this.invalidations = new ScopeMap();
        return scopeMap;
    }

    /* JADX INFO: renamed from: N */
    private final boolean m15117N(RecomposeScopeImpl scope, Object instance) {
        return mo15143w() && this.composer.m15026r1(scope, instance);
    }

    /* JADX INFO: renamed from: j */
    private final void m15119j(Object value, boolean forgetConditionalScopes) {
        Object objM2595d = this.observations.getMap().m2595d(value);
        if (objM2595d == null) {
            return;
        }
        if (!(objM2595d instanceof MutableScatterSet)) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objM2595d;
            if (this.observationsProcessed.m16101g(value, recomposeScopeImpl) || recomposeScopeImpl.m15422s(value) == InvalidationResult.IGNORED) {
                return;
            }
            if (!recomposeScopeImpl.m15423t() || forgetConditionalScopes) {
                this.invalidatedScopes.m2535i(recomposeScopeImpl);
                return;
            } else {
                this.conditionallyInvalidatedScopes.m2535i(recomposeScopeImpl);
                return;
            }
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) objM2595d;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objArr[(i3 << 3) + i5];
                        if (!this.observationsProcessed.m16101g(value, recomposeScopeImpl2) && recomposeScopeImpl2.m15422s(value) != InvalidationResult.IGNORED) {
                            if (!recomposeScopeImpl2.m15423t() || forgetConditionalScopes) {
                                this.invalidatedScopes.m2535i(recomposeScopeImpl2);
                            } else {
                                this.conditionallyInvalidatedScopes.m2535i(recomposeScopeImpl2);
                            }
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x00cc A[EDGE_INSN: B:190:0x00cc->B:36:0x00cc BREAK  A[LOOP:2: B:23:0x0074->B:34:0x00b8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0109 A[EDGE_INSN: B:218:0x0109->B:213:0x0109 BREAK  A[LOOP:13: B:58:0x013e->B:69:0x017a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[LOOP:2: B:23:0x0074->B:34:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x017a A[LOOP:13: B:58:0x013e->B:69:0x017a, LOOP_END] */
    /* JADX INFO: renamed from: p */
    private final void m15120p(Set values, boolean forgetConditionalScopes) {
        long[] jArr;
        String str;
        int i3;
        int i4;
        String str2;
        boolean zM2614b;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        long[] jArr3;
        String str3;
        long[] jArr4;
        int i5;
        String str4;
        long[] jArr5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean zM2617e;
        Object[] objArr3;
        long[] jArr6;
        Object[] objArr4;
        long[] jArr7;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        char c3 = 7;
        long j3 = -9187201950435737472L;
        if (values instanceof ScatterSetWrapper) {
            ScatterSet set = ((ScatterSetWrapper) values).getSet();
            Object[] objArr5 = set.elements;
            long[] jArr8 = set.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i15 = 0;
                while (true) {
                    long j4 = jArr8[i15];
                    if ((((~j4) << c3) & j4 & j3) != j3) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j4 & 255) < 128) {
                                Object obj = objArr5[(i15 << 3) + i17];
                                if (obj instanceof RecomposeScopeImpl) {
                                    ((RecomposeScopeImpl) obj).m15422s(null);
                                } else {
                                    m15119j(obj, forgetConditionalScopes);
                                    Object objM2595d = this.derivedStates.getMap().m2595d(obj);
                                    if (objM2595d != null) {
                                        if (objM2595d instanceof MutableScatterSet) {
                                            MutableScatterSet mutableScatterSet = (MutableScatterSet) objM2595d;
                                            Object[] objArr6 = mutableScatterSet.elements;
                                            long[] jArr9 = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                i13 = length;
                                                i14 = i15;
                                                int i18 = 0;
                                                while (true) {
                                                    long j5 = jArr9[i18];
                                                    i11 = i16;
                                                    i12 = i17;
                                                    if ((((~j5) << c3) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i18 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i18++;
                                                        i16 = i11;
                                                        i17 = i12;
                                                        c3 = 7;
                                                    } else {
                                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                        for (int i20 = 0; i20 < i19; i20++) {
                                                            if ((j5 & 255) < 128) {
                                                                m15119j((DerivedState) objArr6[(i18 << 3) + i20], forgetConditionalScopes);
                                                            }
                                                            j5 >>= 8;
                                                        }
                                                        if (i19 != 8) {
                                                            break;
                                                        }
                                                        if (i18 != length2) {
                                                            break;
                                                        }
                                                        i18++;
                                                        i16 = i11;
                                                        i17 = i12;
                                                        c3 = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            i11 = i16;
                                            i12 = i17;
                                            i13 = length;
                                            i14 = i15;
                                            m15119j((DerivedState) objM2595d, forgetConditionalScopes);
                                        }
                                    }
                                }
                                i11 = i16;
                                i12 = i17;
                                i13 = length;
                                i14 = i15;
                            } else {
                                i11 = i16;
                                i12 = i17;
                                i13 = length;
                                i14 = i15;
                            }
                            j4 >>= 8;
                            i17 = i12 + 1;
                            length = i13;
                            i15 = i14;
                            i16 = i11;
                            c3 = 7;
                        }
                        int i21 = length;
                        i10 = i15;
                        if (i16 != 8) {
                            break;
                        } else {
                            length = i21;
                        }
                    } else {
                        i10 = i15;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i15 = i10 + 1;
                    c3 = 7;
                    j3 = -9187201950435737472L;
                }
            }
        } else {
            for (Object obj2 : values) {
                if (obj2 instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj2).m15422s(null);
                } else {
                    m15119j(obj2, forgetConditionalScopes);
                    Object objM2595d2 = this.derivedStates.getMap().m2595d(obj2);
                    if (objM2595d2 != null) {
                        if (objM2595d2 instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet2 = (MutableScatterSet) objM2595d2;
                            Object[] objArr7 = mutableScatterSet2.elements;
                            long[] jArr10 = mutableScatterSet2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                            int length3 = jArr10.length - 2;
                            if (length3 >= 0) {
                                int i22 = 0;
                                while (true) {
                                    long j6 = jArr10[i22];
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i22 != length3) {
                                            break;
                                            break;
                                        }
                                        i22++;
                                    } else {
                                        int i23 = 8 - ((~(i22 - length3)) >>> 31);
                                        for (int i24 = 0; i24 < i23; i24++) {
                                            if ((j6 & 255) < 128) {
                                                m15119j((DerivedState) objArr7[(i22 << 3) + i24], forgetConditionalScopes);
                                            }
                                            j6 >>= 8;
                                        }
                                        if (i23 != 8) {
                                            break;
                                        } else if (i22 != length3) {
                                            break;
                                        } else {
                                            i22++;
                                        }
                                    }
                                }
                            }
                        } else {
                            m15119j((DerivedState) objM2595d2, forgetConditionalScopes);
                        }
                    }
                }
            }
        }
        MutableScatterSet mutableScatterSet3 = this.conditionallyInvalidatedScopes;
        MutableScatterSet mutableScatterSet4 = this.invalidatedScopes;
        String str5 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (!forgetConditionalScopes || !mutableScatterSet3.m2618f()) {
            String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
            if (mutableScatterSet4.m2618f()) {
                MutableScatterMap mutableScatterMapM16099e = this.observations.getMap();
                long[] jArr11 = mutableScatterMapM16099e.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length4 = jArr11.length - 2;
                if (length4 >= 0) {
                    int i25 = 0;
                    while (true) {
                        long j7 = jArr11[i25];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i26 = 8 - ((~(i25 - length4)) >>> 31);
                            int i27 = 0;
                            while (i27 < i26) {
                                if ((j7 & 255) < 128) {
                                    int i28 = (i25 << 3) + i27;
                                    Object obj3 = mutableScatterMapM16099e.keys[i28];
                                    Object obj4 = mutableScatterMapM16099e.values[i28];
                                    if (obj4 instanceof MutableScatterSet) {
                                        String str7 = str6;
                                        Intrinsics.m151742h(obj4, str7);
                                        MutableScatterSet mutableScatterSet5 = (MutableScatterSet) obj4;
                                        Object[] objArr8 = mutableScatterSet5.elements;
                                        long[] jArr12 = mutableScatterSet5.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                        int length5 = jArr12.length - 2;
                                        if (length5 >= 0) {
                                            int i29 = 0;
                                            while (true) {
                                                long j8 = jArr12[i29];
                                                str2 = str7;
                                                i4 = i26;
                                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i30 = 8 - ((~(i29 - length5)) >>> 31);
                                                    int i31 = 0;
                                                    while (i31 < i30) {
                                                        if ((j8 & 255) < 128) {
                                                            jArr3 = jArr12;
                                                            int i32 = (i29 << 3) + i31;
                                                            objArr2 = objArr8;
                                                            if (mutableScatterSet4.m2614b((RecomposeScopeImpl) objArr8[i32])) {
                                                                mutableScatterSet5.m2547z(i32);
                                                            }
                                                        } else {
                                                            objArr2 = objArr8;
                                                            jArr3 = jArr12;
                                                        }
                                                        j8 >>= 8;
                                                        i31++;
                                                        jArr12 = jArr3;
                                                        objArr8 = objArr2;
                                                    }
                                                    objArr = objArr8;
                                                    jArr2 = jArr12;
                                                    if (i30 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    objArr = objArr8;
                                                    jArr2 = jArr12;
                                                }
                                                if (i29 == length5) {
                                                    break;
                                                }
                                                i29++;
                                                i26 = i4;
                                                str7 = str2;
                                                jArr12 = jArr2;
                                                objArr8 = objArr;
                                            }
                                        } else {
                                            str2 = str7;
                                            i4 = i26;
                                        }
                                        zM2614b = mutableScatterSet5.m2617e();
                                    } else {
                                        i4 = i26;
                                        str2 = str6;
                                        Intrinsics.m151742h(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        zM2614b = mutableScatterSet4.m2614b((RecomposeScopeImpl) obj4);
                                    }
                                    if (zM2614b) {
                                        mutableScatterMapM16099e.m2515s(i28);
                                    }
                                } else {
                                    jArr11 = jArr11;
                                    length4 = length4;
                                    i4 = i26;
                                    str2 = str6;
                                    i25 = i25;
                                }
                                j7 >>= 8;
                                i27++;
                                length4 = length4;
                                jArr11 = jArr11;
                                i25 = i25;
                                i26 = i4;
                                str6 = str2;
                            }
                            jArr = jArr11;
                            int i33 = length4;
                            str = str6;
                            int i34 = i25;
                            if (i26 != 8) {
                                break;
                            }
                            length4 = i33;
                            i3 = i34;
                        } else {
                            jArr = jArr11;
                            str = str6;
                            i3 = i25;
                        }
                        if (i3 == length4) {
                            break;
                        }
                        i25 = i3 + 1;
                        jArr11 = jArr;
                        str6 = str;
                    }
                }
                m15122r();
                mutableScatterSet4.m2540n();
                return;
            }
            return;
        }
        MutableScatterMap mutableScatterMapM16099e2 = this.observations.getMap();
        long[] jArr13 = mutableScatterMapM16099e2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length6 = jArr13.length - 2;
        if (length6 >= 0) {
            int i35 = 0;
            while (true) {
                long j9 = jArr13[i35];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i36 = 8 - ((~(i35 - length6)) >>> 31);
                    int i37 = 0;
                    while (i37 < i36) {
                        if ((j9 & 255) < 128) {
                            int i38 = (i35 << 3) + i37;
                            Object obj5 = mutableScatterMapM16099e2.keys[i38];
                            Object obj6 = mutableScatterMapM16099e2.values[i38];
                            if (obj6 instanceof MutableScatterSet) {
                                Intrinsics.m151742h(obj6, str5);
                                MutableScatterSet mutableScatterSet6 = (MutableScatterSet) obj6;
                                Object[] objArr9 = mutableScatterSet6.elements;
                                jArr5 = jArr13;
                                long[] jArr14 = mutableScatterSet6.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                str4 = str5;
                                int length7 = jArr14.length - 2;
                                i6 = length6;
                                i7 = i35;
                                if (length7 >= 0) {
                                    int i39 = 0;
                                    while (true) {
                                        long j10 = jArr14[i39];
                                        i8 = i36;
                                        i9 = i37;
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                            int i41 = 0;
                                            while (i41 < i40) {
                                                if ((j10 & 255) < 128) {
                                                    jArr7 = jArr14;
                                                    int i42 = (i39 << 3) + i41;
                                                    objArr4 = objArr9;
                                                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objArr9[i42];
                                                    if (mutableScatterSet3.m2614b(recomposeScopeImpl) || mutableScatterSet4.m2614b(recomposeScopeImpl)) {
                                                        mutableScatterSet6.m2547z(i42);
                                                    }
                                                } else {
                                                    objArr4 = objArr9;
                                                    jArr7 = jArr14;
                                                }
                                                j10 >>= 8;
                                                i41++;
                                                jArr14 = jArr7;
                                                objArr9 = objArr4;
                                            }
                                            objArr3 = objArr9;
                                            jArr6 = jArr14;
                                            if (i40 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr3 = objArr9;
                                            jArr6 = jArr14;
                                        }
                                        if (i39 == length7) {
                                            break;
                                        }
                                        i39++;
                                        i36 = i8;
                                        i37 = i9;
                                        jArr14 = jArr6;
                                        objArr9 = objArr3;
                                    }
                                } else {
                                    i8 = i36;
                                    i9 = i37;
                                }
                                zM2617e = mutableScatterSet6.m2617e();
                            } else {
                                str4 = str5;
                                jArr5 = jArr13;
                                i6 = length6;
                                i7 = i35;
                                i8 = i36;
                                i9 = i37;
                                Intrinsics.m151742h(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) obj6;
                                zM2617e = mutableScatterSet3.m2614b(recomposeScopeImpl2) || mutableScatterSet4.m2614b(recomposeScopeImpl2);
                            }
                            if (zM2617e) {
                                mutableScatterMapM16099e2.m2515s(i38);
                            }
                        } else {
                            str4 = str5;
                            jArr5 = jArr13;
                            i6 = length6;
                            i7 = i35;
                            i8 = i36;
                            i9 = i37;
                        }
                        j9 >>= 8;
                        i37 = i9 + 1;
                        length6 = i6;
                        jArr13 = jArr5;
                        str5 = str4;
                        i35 = i7;
                        i36 = i8;
                    }
                    str3 = str5;
                    jArr4 = jArr13;
                    int i43 = length6;
                    int i44 = i35;
                    if (i36 != 8) {
                        break;
                    }
                    length6 = i43;
                    i5 = i44;
                } else {
                    str3 = str5;
                    jArr4 = jArr13;
                    i5 = i35;
                }
                if (i5 == length6) {
                    break;
                }
                i35 = i5 + 1;
                jArr13 = jArr4;
                str5 = str3;
            }
        }
        mutableScatterSet3.m2540n();
        m15122r();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e4  */
    /* JADX INFO: renamed from: q */
    private final void m15121q(ChangeList changes) throws Throwable {
        RememberEventDispatcher rememberEventDispatcher;
        long[] jArr;
        int i3;
        RememberEventDispatcher rememberEventDispatcher2;
        long[] jArr2;
        int i4;
        int i5;
        long j3;
        boolean zM2617e;
        long[] jArr3;
        long[] jArr4;
        CompositionImpl compositionImpl = this;
        RememberEventDispatcher rememberEventDispatcher3 = new RememberEventDispatcher(compositionImpl.abandonSet);
        try {
            if (changes.m15900e()) {
                if (compositionImpl.lateChanges.m15900e()) {
                    rememberEventDispatcher3.m15153f();
                    return;
                }
                return;
            }
            Trace trace = Trace.f25157a;
            Object objM15871a = trace.m15871a("Compose:applyChanges");
            compositionImpl.applier.mo14838d();
            SlotWriter slotWriterM15584A = compositionImpl.slotTable.m15584A();
            int i6 = 0;
            try {
                changes.m15898c(compositionImpl.applier, slotWriterM15584A, rememberEventDispatcher3);
                Unit unit = Unit.f175455a;
                slotWriterM15584A.m15740L(true);
                compositionImpl.applier.mo14837c();
                trace.m15872b(objM15871a);
                rememberEventDispatcher3.m15154g();
                rememberEventDispatcher3.m15155h();
                if (compositionImpl.pendingInvalidScopes) {
                    try {
                        try {
                            Object objM15871a2 = trace.m15871a("Compose:unobserve");
                            try {
                                compositionImpl.pendingInvalidScopes = false;
                                MutableScatterMap mutableScatterMapM16099e = compositionImpl.observations.getMap();
                                long[] jArr5 = mutableScatterMapM16099e.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j4 = jArr5[i7];
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i8 = 8 - ((~(i7 - length)) >>> 31);
                                            while (i6 < i8) {
                                                if ((j4 & 255) < 128) {
                                                    int i9 = (i7 << 3) + i6;
                                                    Object obj = mutableScatterMapM16099e.keys[i9];
                                                    Object obj2 = mutableScatterMapM16099e.values[i9];
                                                    if (obj2 instanceof MutableScatterSet) {
                                                        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
                                                        Object[] objArr = mutableScatterSet.elements;
                                                        long[] jArr6 = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                                        int length2 = jArr6.length - 2;
                                                        rememberEventDispatcher2 = rememberEventDispatcher3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr6[i10];
                                                                    i4 = length;
                                                                    i5 = i7;
                                                                    j3 = -9187201950435737472L;
                                                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        int i12 = 0;
                                                                        while (i12 < i11) {
                                                                            if ((j6 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((RecomposeScopeImpl) objArr[i13]).m15421r()) {
                                                                                    mutableScatterSet.m2547z(i13);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j6 >>= 8;
                                                                            i12++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        if (i11 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                    }
                                                                    if (i10 == length2) {
                                                                        break;
                                                                    }
                                                                    i10++;
                                                                    length = i4;
                                                                    i7 = i5;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.f25157a.m15872b(objM15871a2);
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i4 = length;
                                                            i5 = i7;
                                                            j3 = -9187201950435737472L;
                                                        }
                                                        zM2617e = mutableScatterSet.m2617e();
                                                    } else {
                                                        rememberEventDispatcher2 = rememberEventDispatcher3;
                                                        jArr2 = jArr5;
                                                        i4 = length;
                                                        i5 = i7;
                                                        j3 = -9187201950435737472L;
                                                        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zM2617e = !((RecomposeScopeImpl) obj2).m15421r();
                                                    }
                                                    if (zM2617e) {
                                                        mutableScatterMapM16099e.m2515s(i9);
                                                    }
                                                } else {
                                                    rememberEventDispatcher2 = rememberEventDispatcher3;
                                                    jArr2 = jArr5;
                                                    i4 = length;
                                                    i5 = i7;
                                                    j3 = j5;
                                                }
                                                j4 >>= 8;
                                                i6++;
                                                j5 = j3;
                                                jArr5 = jArr2;
                                                rememberEventDispatcher3 = rememberEventDispatcher2;
                                                length = i4;
                                                i7 = i5;
                                            }
                                            rememberEventDispatcher = rememberEventDispatcher3;
                                            jArr = jArr5;
                                            int i14 = length;
                                            int i15 = i7;
                                            if (i8 != 8) {
                                                break;
                                            }
                                            length = i14;
                                            i3 = i15;
                                        } else {
                                            rememberEventDispatcher = rememberEventDispatcher3;
                                            jArr = jArr5;
                                            i3 = i7;
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i7 = i3 + 1;
                                        jArr5 = jArr;
                                        rememberEventDispatcher3 = rememberEventDispatcher;
                                        i6 = 0;
                                    }
                                } else {
                                    rememberEventDispatcher = rememberEventDispatcher3;
                                }
                                m15122r();
                                Unit unit2 = Unit.f175455a;
                                Trace.f25157a.m15872b(objM15871a2);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            rememberEventDispatcher3 = rememberEventDispatcher3;
                            compositionImpl = this;
                            if (compositionImpl.lateChanges.m15900e()) {
                                rememberEventDispatcher3.m15153f();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        compositionImpl = this;
                        if (compositionImpl.lateChanges.m15900e()) {
                            rememberEventDispatcher3.m15153f();
                        }
                        throw th;
                    }
                } else {
                    rememberEventDispatcher = rememberEventDispatcher3;
                }
                if (this.lateChanges.m15900e()) {
                    rememberEventDispatcher.m15153f();
                    return;
                }
                return;
            } catch (Throwable th5) {
                try {
                    slotWriterM15584A.m15740L(false);
                    throw th5;
                } catch (Throwable th6) {
                    th = th6;
                    try {
                        Trace.f25157a.m15872b(objM15871a);
                        throw th;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            }
        } catch (Throwable th8) {
            th = th8;
            rememberEventDispatcher3 = rememberEventDispatcher3;
        }
        if (compositionImpl.lateChanges.m15900e()) {
            rememberEventDispatcher3.m15153f();
        }
        throw th;
    }

    /* JADX INFO: renamed from: r */
    private final void m15122r() {
        long[] jArr;
        int i3;
        long[] jArr2;
        int i4;
        int i5;
        boolean zM2617e;
        Object[] objArr;
        long[] jArr3;
        long[] jArr4;
        MutableScatterMap mutableScatterMapM16099e = this.derivedStates.getMap();
        long[] jArr5 = mutableScatterMapM16099e.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr5.length - 2;
        char c3 = 7;
        long j3 = -9187201950435737472L;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr5[i6];
                if ((((~j4) << c3) & j4 & j3) != j3) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j4 & 255) < 128) {
                            int i9 = (i6 << 3) + i8;
                            Object obj = mutableScatterMapM16099e.keys[i9];
                            Object obj2 = mutableScatterMapM16099e.values[i9];
                            if (obj2 instanceof MutableScatterSet) {
                                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
                                Object[] objArr2 = mutableScatterSet.elements;
                                long[] jArr6 = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i4 = length;
                                if (length2 >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j5 = jArr6[i10];
                                        i5 = i6;
                                        Object[] objArr3 = objArr2;
                                        if ((((~j5) << c3) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                int i13 = i12;
                                                Object[] objArr4 = objArr3;
                                                if ((j5 & 255) < 128) {
                                                    int i14 = (i10 << 3) + i13;
                                                    jArr4 = jArr6;
                                                    if (!this.observations.m16098d((DerivedState) objArr4[i14])) {
                                                        mutableScatterSet.m2547z(i14);
                                                    }
                                                } else {
                                                    jArr4 = jArr6;
                                                }
                                                j5 >>= 8;
                                                i12 = i13 + 1;
                                                jArr6 = jArr4;
                                                objArr3 = objArr4;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        jArr6 = jArr3;
                                        objArr2 = objArr;
                                        i6 = i5;
                                        c3 = 7;
                                    }
                                } else {
                                    i5 = i6;
                                }
                                zM2617e = mutableScatterSet.m2617e();
                            } else {
                                jArr2 = jArr5;
                                i4 = length;
                                i5 = i6;
                                Intrinsics.m151742h(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zM2617e = !this.observations.m16098d((DerivedState) obj2);
                            }
                            if (zM2617e) {
                                mutableScatterMapM16099e.m2515s(i9);
                            }
                        } else {
                            jArr2 = jArr5;
                            i4 = length;
                            i5 = i6;
                        }
                        j4 >>= 8;
                        i8++;
                        jArr5 = jArr2;
                        length = i4;
                        i6 = i5;
                        c3 = 7;
                    }
                    jArr = jArr5;
                    int i15 = length;
                    int i16 = i6;
                    if (i7 != 8) {
                        break;
                    }
                    length = i15;
                    i3 = i16;
                } else {
                    jArr = jArr5;
                    i3 = i6;
                }
                if (i3 == length) {
                    break;
                }
                i6 = i3 + 1;
                jArr5 = jArr;
                c3 = 7;
                j3 = -9187201950435737472L;
            }
        }
        if (!this.conditionallyInvalidatedScopes.m2618f()) {
            return;
        }
        MutableScatterSet mutableScatterSet2 = this.conditionallyInvalidatedScopes;
        Object[] objArr5 = mutableScatterSet2.elements;
        long[] jArr7 = mutableScatterSet2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j6 = jArr7[i17];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j6 & 255) < 128) {
                        int i20 = (i17 << 3) + i19;
                        if (!((RecomposeScopeImpl) objArr5[i20]).m15423t()) {
                            mutableScatterSet2.m2547z(i20);
                        }
                    }
                    j6 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: A */
    public void mo15123A() {
        synchronized (this.lock) {
            try {
                for (Object obj : this.slotTable.getSlots()) {
                    RecomposeScopeImpl recomposeScopeImpl = obj instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) obj : null;
                    if (recomposeScopeImpl != null) {
                        recomposeScopeImpl.invalidate();
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final CompositionObserverHolder getObserverHolder() {
        return this.observerHolder;
    }

    /* JADX INFO: renamed from: G */
    public final CoroutineContext m15125G() {
        CoroutineContext coroutineContext = this._recomposeContext;
        return coroutineContext == null ? this.parent.mo15043k() : coroutineContext;
    }

    /* JADX INFO: renamed from: K */
    public final void m15126K(DerivedState state) {
        if (this.observations.m16098d(state)) {
            return;
        }
        this.derivedStates.m16102h(state);
    }

    /* JADX INFO: renamed from: L */
    public final void m15127L(Object instance, RecomposeScopeImpl scope) {
        this.observations.m16101g(instance, scope);
    }

    @Override // androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.RecomposeScopeOwner
    /* JADX INFO: renamed from: a */
    public void mo15128a(Object value) {
        RecomposeScopeImpl recomposeScopeImplM15010F0;
        long[] jArr;
        if (m15112E() || (recomposeScopeImplM15010F0 = this.composer.m15010F0()) == null) {
            return;
        }
        recomposeScopeImplM15010F0.m15407H(true);
        if (recomposeScopeImplM15010F0.m15426w(value)) {
            return;
        }
        if (value instanceof StateObjectImpl) {
            ((StateObjectImpl) value).m16871z(ReaderKind.m16641a(1));
        }
        this.observations.m16095a(value, recomposeScopeImplM15010F0);
        if (value instanceof DerivedState) {
            DerivedState derivedState = (DerivedState) value;
            DerivedState.Record recordMo15201t = derivedState.mo15201t();
            this.derivedStates.m16102h(value);
            ObjectIntMap objectIntMapMo15204b = recordMo15201t.getDependencies();
            Object[] objArr = objectIntMapMo15204b.keys;
            long[] jArr2 = objectIntMapMo15204b.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr2[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j3 & 255) < 128) {
                                StateObject stateObject = (StateObject) objArr[(i3 << 3) + i5];
                                if (stateObject instanceof StateObjectImpl) {
                                    ((StateObjectImpl) stateObject).m16871z(ReaderKind.m16641a(1));
                                }
                                this.derivedStates.m16095a(stateObject, value);
                            } else {
                                jArr2 = jArr2;
                            }
                            j3 >>= 8;
                            i5++;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i4 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                    jArr2 = jArr;
                }
            }
            recomposeScopeImplM15010F0.m15425v(derivedState, recordMo15201t.getResult());
        }
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    /* JADX INFO: renamed from: b */
    public void mo15129b(RecomposeScopeImpl scope) {
        this.pendingInvalidScopes = true;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: c */
    public void mo15130c(MovableContentState state) {
        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.abandonSet);
        SlotWriter slotWriterM15584A = state.getSlotTable().m15584A();
        try {
            ComposerKt.m15072M(slotWriterM15584A, rememberEventDispatcher);
            Unit unit = Unit.f175455a;
            slotWriterM15584A.m15740L(true);
            rememberEventDispatcher.m15154g();
        } catch (Throwable th) {
            slotWriterM15584A.m15740L(false);
            throw th;
        }
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getDisposed() {
        return this.disposed;
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public void deactivate() {
        synchronized (this.lock) {
            try {
                boolean z2 = this.slotTable.getGroupsSize() > 0;
                if (z2 || !this.abandonSet.isEmpty()) {
                    Trace trace = Trace.f25157a;
                    Object objM15871a = trace.m15871a("Compose:deactivate");
                    try {
                        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.abandonSet);
                        if (z2) {
                            this.applier.mo14838d();
                            SlotWriter slotWriterM15584A = this.slotTable.m15584A();
                            try {
                                ComposerKt.m15099u(slotWriterM15584A, rememberEventDispatcher);
                                Unit unit = Unit.f175455a;
                                slotWriterM15584A.m15740L(true);
                                this.applier.mo14837c();
                                rememberEventDispatcher.m15154g();
                            } catch (Throwable th) {
                                slotWriterM15584A.m15740L(false);
                                throw th;
                            }
                        }
                        rememberEventDispatcher.m15153f();
                        Unit unit2 = Unit.f175455a;
                        trace.m15872b(objM15871a);
                    } catch (Throwable th2) {
                        Trace.f25157a.m15872b(objM15871a);
                        throw th2;
                    }
                }
                this.observations.m16097c();
                this.derivedStates.m16097c();
                this.invalidations.m16097c();
                this.changes.m15897b();
                this.lateChanges.m15897b();
                this.composer.m15024q0();
                Unit unit3 = Unit.f175455a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    public void dispose() {
        synchronized (this.lock) {
            try {
                if (this.composer.getIsComposing()) {
                    PreconditionsKt.m15369b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.disposed) {
                    this.disposed = true;
                    this.composable = ComposableSingletons$CompositionKt.f24592a.m14887b();
                    ChangeList changeListM15011G0 = this.composer.getDeferredChanges();
                    if (changeListM15011G0 != null) {
                        m15121q(changeListM15011G0);
                    }
                    boolean z2 = this.slotTable.getGroupsSize() > 0;
                    if (z2 || !this.abandonSet.isEmpty()) {
                        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.abandonSet);
                        if (z2) {
                            this.applier.mo14838d();
                            SlotWriter slotWriterM15584A = this.slotTable.m15584A();
                            try {
                                ComposerKt.m15072M(slotWriterM15584A, rememberEventDispatcher);
                                Unit unit = Unit.f175455a;
                                slotWriterM15584A.m15740L(true);
                                this.applier.clear();
                                this.applier.mo14837c();
                                rememberEventDispatcher.m15154g();
                            } catch (Throwable th) {
                                slotWriterM15584A.m15740L(false);
                                throw th;
                            }
                        }
                        rememberEventDispatcher.m15153f();
                    }
                    this.composer.m15025r0();
                }
                Unit unit2 = Unit.f175455a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.parent.mo15053u(this);
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: e */
    public void mo15106e(Function2 content) {
        m15109B(content);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005d A[LOOP:0: B:7:0x001a->B:21:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[SYNTHETIC] */
    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: f */
    public boolean mo15131f(Set values) {
        if (values instanceof ScatterSetWrapper) {
            ScatterSet set = ((ScatterSetWrapper) values).getSet();
            Object[] objArr = set.elements;
            long[] jArr = set.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                loop0: while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j3) < 128) {
                                Object obj = objArr[(i3 << 3) + i5];
                                if (this.observations.m16098d(obj) || this.derivedStates.m16098d(obj)) {
                                    break loop0;
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i4 == 8) {
                            if (i3 != length) {
                                i3++;
                            }
                        }
                    } else if (i3 != length) {
                        i3++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : values) {
                if (this.observations.m16098d(obj2) || this.derivedStates.m16098d(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    /* JADX INFO: renamed from: g */
    public InvalidationResult mo15132g(RecomposeScopeImpl scope, Object instance) {
        CompositionImpl compositionImpl;
        if (scope.m15415k()) {
            scope.m15404C(true);
        }
        Anchor anchor = scope.getAnchor();
        if (anchor == null || !anchor.m14856b()) {
            return InvalidationResult.IGNORED;
        }
        if (this.slotTable.m15585B(anchor)) {
            return !scope.m15414j() ? InvalidationResult.IGNORED : m15113H(scope, anchor, instance);
        }
        synchronized (this.lock) {
            compositionImpl = this.invalidationDelegate;
        }
        return (compositionImpl == null || !compositionImpl.m15117N(scope, instance)) ? InvalidationResult.IGNORED : InvalidationResult.IMMINENT;
    }

    @Override // androidx.compose.runtime.ReusableComposition
    /* JADX INFO: renamed from: h */
    public void mo15133h(Function2 content) {
        this.composer.m15023p1();
        m15109B(content);
        this.composer.m15028w0();
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: k */
    public void mo15134k() {
        synchronized (this.lock) {
            try {
                this.composer.m15020i0();
                if (!this.abandonSet.isEmpty()) {
                    new RememberEventDispatcher(this.abandonSet).m15153f();
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new RememberEventDispatcher(this.abandonSet).m15153f();
                        }
                        throw th;
                    } catch (Exception e3) {
                        mo15145z();
                        throw e3;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: l */
    public void mo15135l(Function2 content) throws Exception {
        try {
            synchronized (this.lock) {
                try {
                    m15110C();
                    ScopeMap scopeMapM15116M = m15116M();
                    try {
                        CompositionObserver compositionObserverM15115J = m15115J();
                        if (compositionObserverM15115J != null) {
                            Map mapM16096b = scopeMapM15116M.m16096b();
                            Intrinsics.m151742h(mapM16096b, "null cannot be cast to non-null type kotlin.collections.Map<androidx.compose.runtime.RecomposeScope, kotlin.collections.Set<kotlin.Any>?>");
                            compositionObserverM15115J.m16896b(this, mapM16096b);
                        }
                        this.composer.m15022l0(scopeMapM15116M, content);
                        if (compositionObserverM15115J != null) {
                            compositionObserverM15115J.m16895a(this);
                            Unit unit = Unit.f175455a;
                        }
                    } catch (Exception e3) {
                        this.invalidations = scopeMapM15116M;
                        throw e3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.abandonSet.isEmpty()) {
                    new RememberEventDispatcher(this.abandonSet).m15153f();
                }
                throw th2;
            } catch (Exception e4) {
                mo15145z();
                throw e4;
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: m */
    public void mo15136m() {
        synchronized (this.lock) {
            try {
                if (this.lateChanges.m15901f()) {
                    m15121q(this.lateChanges);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new RememberEventDispatcher(this.abandonSet).m15153f();
                        }
                        throw th;
                    } catch (Exception e3) {
                        mo15145z();
                        throw e3;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: n */
    public void mo15137n(List references) throws Exception {
        boolean z2 = true;
        int size = references.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!Intrinsics.m151739e(((MovableContentStateReference) ((Pair) references.get(i3)).m150681e()).getComposition(), this)) {
                z2 = false;
                break;
            }
        }
        ComposerKt.m15076Q(z2);
        try {
            this.composer.m15013L0(references);
            Unit unit = Unit.f175455a;
        } catch (Throwable th) {
            try {
                if (!this.abandonSet.isEmpty()) {
                    new RememberEventDispatcher(this.abandonSet).m15153f();
                }
                throw th;
            } catch (Exception e3) {
                mo15145z();
                throw e3;
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: o */
    public Object mo15138o(ControlledComposition to, int groupIndex, Function0 block) {
        if (to == null || Intrinsics.m151739e(to, this) || groupIndex < 0) {
            return block.invoke();
        }
        this.invalidationDelegate = (CompositionImpl) to;
        this.invalidationDelegateGroup = groupIndex;
        try {
            return block.invoke();
        } finally {
            this.invalidationDelegate = null;
            this.invalidationDelegateGroup = 0;
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: s */
    public boolean mo15139s() {
        boolean zM15018V0;
        synchronized (this.lock) {
            try {
                m15110C();
                try {
                    ScopeMap scopeMapM15116M = m15116M();
                    try {
                        CompositionObserver compositionObserverM15115J = m15115J();
                        if (compositionObserverM15115J != null) {
                            Map mapM16096b = scopeMapM15116M.m16096b();
                            Intrinsics.m151742h(mapM16096b, "null cannot be cast to non-null type kotlin.collections.Map<androidx.compose.runtime.RecomposeScope, kotlin.collections.Set<kotlin.Any>?>");
                            compositionObserverM15115J.m16896b(this, mapM16096b);
                        }
                        zM15018V0 = this.composer.m15018V0(scopeMapM15116M);
                        if (!zM15018V0) {
                            m15111D();
                        }
                        if (compositionObserverM15115J != null) {
                            compositionObserverM15115J.m16895a(this);
                        }
                    } catch (Exception e3) {
                        this.invalidations = scopeMapM15116M;
                        throw e3;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new RememberEventDispatcher(this.abandonSet).m15153f();
                        }
                        throw th;
                    } catch (Exception e4) {
                        mo15145z();
                        throw e4;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zM15018V0;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: t */
    public void mo15140t(Function0 block) {
        this.composer.m15017T0(block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: u */
    public void mo15141u(Set values) {
        Object obj;
        Object objJ;
        do {
            obj = this.pendingModifications.get();
            if (obj == null ? true : Intrinsics.m151739e(obj, CompositionKt.f24707a)) {
                objJ = values;
            } else if (obj instanceof Set) {
                objJ = new Set[]{obj, values};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.pendingModifications).toString());
                }
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objJ = ArraysKt.m150855J((Set[]) obj, values);
            }
        } while (!AbstractC0565k.m3758a(this.pendingModifications, obj, objJ));
        if (obj == null) {
            synchronized (this.lock) {
                m15111D();
                Unit unit = Unit.f175455a;
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: v */
    public void mo15142v() {
        synchronized (this.lock) {
            try {
                m15121q(this.changes);
                m15111D();
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new RememberEventDispatcher(this.abandonSet).m15153f();
                        }
                        throw th;
                    } catch (Exception e3) {
                        mo15145z();
                        throw e3;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: w */
    public boolean mo15143w() {
        return this.composer.getIsComposing();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[Catch: all -> 0x0057, LOOP:0: B:11:0x0027->B:23:0x0061, LOOP_END, TryCatch #0 {all -> 0x0057, blocks: (B:4:0x0005, B:6:0x0016, B:8:0x001a, B:11:0x0027, B:13:0x0037, B:15:0x0043, B:17:0x004c, B:20:0x0059, B:23:0x0061, B:24:0x0064, B:25:0x0069), top: B:30:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[EDGE_INSN: B:33:0x0069->B:25:0x0069 BREAK  A[LOOP:0: B:11:0x0027->B:23:0x0061], SYNTHETIC] */
    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: x */
    public void mo15144x(Object value) {
        synchronized (this.lock) {
            try {
                m15114I(value);
                Object objM2595d = this.derivedStates.getMap().m2595d(value);
                if (objM2595d != null) {
                    if (objM2595d instanceof MutableScatterSet) {
                        MutableScatterSet mutableScatterSet = (MutableScatterSet) objM2595d;
                        Object[] objArr = mutableScatterSet.elements;
                        long[] jArr = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j3 = jArr[i3];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i3 != length) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        if ((255 & j3) < 128) {
                                            m15114I((DerivedState) objArr[(i3 << 3) + i5]);
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i4 != 8) {
                                        break;
                                    } else if (i3 != length) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    } else {
                        m15114I((DerivedState) objM2595d);
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: y */
    public boolean mo15107y() {
        boolean z2;
        synchronized (this.lock) {
            z2 = this.invalidations.m16100f() > 0;
        }
        return z2;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    /* JADX INFO: renamed from: z */
    public void mo15145z() {
        this.pendingModifications.set(null);
        this.changes.m15897b();
        this.lateChanges.m15897b();
        if (this.abandonSet.isEmpty()) {
            return;
        }
        new RememberEventDispatcher(this.abandonSet).m15153f();
    }
}
