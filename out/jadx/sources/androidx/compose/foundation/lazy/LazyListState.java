package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.NestedPrefetchScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.Remeasurement;
import androidx.compose.p005ui.layout.RemeasurementModifier;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Stable
@Metadata(m150670d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ¤\u00012\u00020\u0001:\u0002«\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0019\u001a\u00020\u000e2\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2'\u0010&\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0#\u0012\u0006\u0012\u0004\u0018\u00010$0!¢\u0006\u0002\b%H\u0096@¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nH\u0000¢\u0006\u0004\b,\u0010*J$\u0010-\u001a\u00020\u000e2\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b-\u0010\u001aJ)\u00102\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001bH\u0000¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0002H\u0000¢\u0006\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00109R$\u0010?\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R(\u0010D\u001a\u0004\u0018\u00010.2\b\u0010:\u001a\u0004\u0018\u00010.8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010JR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020.0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010U\u001a\u00020P8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010Z\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R$\u0010a\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b^\u0010,\u001a\u0004\b_\u0010`R\"\u0010e\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010<\u001a\u0004\bb\u0010>\"\u0004\bc\u0010dR(\u0010k\u001a\u0004\u0018\u00010f2\b\u0010:\u001a\u0004\u0018\u00010f8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010p\u001a\u00020l8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010v\u001a\u00020q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR \u0010|\u001a\b\u0012\u0004\u0012\u00020x0w8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010y\u001a\u0004\bz\u0010{R\u001c\u0010\u0081\u0001\u001a\u00020}8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b~\u0010\u007f\u001a\u0005\b~\u0010\u0080\u0001R \u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u0091\u0001\u001a\u00030\u008c\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R$\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0004\b=\u0010N\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R-\u0010\u0097\u0001\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b8V@RX\u0096\u008e\u0002¢\u0006\u0013\n\u0004\bS\u0010N\u001a\u0004\b@\u0010>\"\u0005\b\u0096\u0001\u0010dR-\u0010\u0099\u0001\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b8V@RX\u0096\u008e\u0002¢\u0006\u0013\n\u0004\bz\u0010N\u001a\u0004\bF\u0010>\"\u0005\b\u0098\u0001\u0010dR%\u0010\u009c\u0001\u001a\u00030\u0092\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b\u009a\u0001\u0010N\u001a\u0006\b\u009b\u0001\u0010\u0094\u0001R'\u0010 \u0001\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u009f\u0001R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010`R\u0012\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010`R\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010¡\u0001R\u0016\u0010\u0012\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010¢\u0001R!\u0010¨\u0001\u001a\u00030£\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010¥\u0001*\u0006\b¦\u0001\u0010§\u0001R\u0015\u0010©\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010>R\u0015\u0010ª\u0001\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010Y\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¬\u0001"}, m150671d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "prefetchStrategy", "<init>", "(IILandroidx/compose/foundation/lazy/LazyListPrefetchStrategy;)V", "(II)V", "", "delta", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "layoutInfo", "", "H", "(FLandroidx/compose/foundation/lazy/LazyListLayoutInfo;)V", "Landroidx/compose/ui/unit/Density;", "density", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "O", "(FLandroidx/compose/ui/unit/Density;Lkotlinx/coroutines/CoroutineScope;)V", "index", "scrollOffset", "J", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "N", "(IIZ)V", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(F)F", "distance", "I", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "result", "isLookingAhead", "visibleItemsStayedTheSame", "m", "(Landroidx/compose/foundation/lazy/LazyListMeasureResult;ZZ)V", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "itemProvider", "firstItemIndex", "P", "(Landroidx/compose/foundation/lazy/LazyListItemProvider;I)I", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "t", "()Z", "hasLookaheadPassOccurred", "c", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "B", "()Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "postLookaheadLayoutInfo", "Landroidx/compose/foundation/lazy/LazyListScrollPosition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/lazy/LazyListScrollPosition;", "scrollPosition", "Landroidx/compose/foundation/lazy/LazyListAnimateScrollScope;", "Landroidx/compose/foundation/lazy/LazyListAnimateScrollScope;", "animateScrollScope", "Landroidx/compose/runtime/MutableState;", "f", "Landroidx/compose/runtime/MutableState;", "layoutInfoState", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "g", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "u", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "internalInteractionSource", "h", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()F", "scrollToBeConsumed", "i", "Landroidx/compose/foundation/gestures/ScrollableState;", "scrollableState", "j", "getNumMeasurePasses$foundation_release", "()I", "numMeasurePasses", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "Landroidx/compose/ui/layout/Remeasurement;", "l", "Landroidx/compose/ui/layout/Remeasurement;", "D", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "Landroidx/compose/ui/layout/RemeasurementModifier;", "E", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", C13832nb.f102296q, "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "o", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "v", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", TtmlNode.TAG_P, "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "C", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchState", "Landroidx/compose/foundation/lazy/LazyListPrefetchScope;", "r", "Landroidx/compose/foundation/lazy/LazyListPrefetchScope;", "prefetchScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "s", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "z", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "x", "()Landroidx/compose/runtime/MutableState;", "measurementScopeInvalidator", "M", "canScrollForward", "L", "canScrollBackward", "w", "A", "placementScopeInvalidator", "Landroidx/compose/animation/core/AnimationState;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/AnimationState;", "_scrollDeltaBetweenPasses", "()Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "()Landroidx/compose/ui/unit/Density;", "Lkotlin/ranges/IntRange;", "y", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/LazyListState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "scrollDeltaBetweenPasses", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListState implements ScrollableState {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z */
    private static final Saver f8155z = ListSaverKt.m16547a(new Function2<SaverScope, LazyListState, List<? extends Integer>>() { // from class: androidx.compose.foundation.lazy.LazyListState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(SaverScope saverScope, LazyListState lazyListState) {
            return CollectionsKt.m151045q(Integer.valueOf(lazyListState.m5874r()), Integer.valueOf(lazyListState.m5875s()));
        }
    }, new Function1<List<? extends Integer>, LazyListState>() { // from class: androidx.compose.foundation.lazy.LazyListState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LazyListState invoke(List list) {
            return new LazyListState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LazyListPrefetchStrategy prefetchStrategy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean hasLookaheadPassOccurred;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private LazyListMeasureResult postLookaheadLayoutInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LazyListScrollPosition scrollPosition;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LazyListAnimateScrollScope animateScrollScope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState layoutInfoState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableInteractionSource internalInteractionSource;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float scrollToBeConsumed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ScrollableState scrollableState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int numMeasurePasses;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Remeasurement remeasurement;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final RemeasurementModifier remeasurementModifier;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final AwaitFirstLayoutModifier awaitLayoutModifier;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final LazyLayoutItemAnimator itemAnimator;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LazyLayoutPrefetchState prefetchState;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final LazyListPrefetchScope prefetchScope;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final LazyLayoutPinnedItemList pinnedItems;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final MutableState measurementScopeInvalidator;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableState canScrollForward;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MutableState canScrollBackward;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final MutableState placementScopeInvalidator;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private AnimationState _scrollDeltaBetweenPasses;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/lazy/LazyListState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/LazyListState;", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "a", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m5883a() {
            return LazyListState.f8155z;
        }
    }

    public LazyListState(int i3, int i4) {
        this(i3, i4, LazyListPrefetchStrategyKt.m5830b(0, 1, null));
    }

    public LazyListState(final int i3, int i4, LazyListPrefetchStrategy lazyListPrefetchStrategy) {
        this.prefetchStrategy = lazyListPrefetchStrategy;
        LazyListScrollPosition lazyListScrollPosition = new LazyListScrollPosition(i3, i4);
        this.scrollPosition = lazyListScrollPosition;
        this.animateScrollScope = new LazyListAnimateScrollScope(this);
        this.layoutInfoState = SnapshotStateKt.m15826i(LazyListStateKt.f8207b, SnapshotStateKt.m15828k());
        this.internalInteractionSource = InteractionSourceKt.m4968a();
        this.scrollableState = ScrollableStateKt.m4760a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.LazyListState$scrollableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Float m5892b(float f3) {
                return Float.valueOf(-this.f8201g.m5865I(-f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m5892b(((Number) obj).floatValue());
            }
        });
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1
            @Override // androidx.compose.p005ui.Modifier
            /* JADX INFO: renamed from: X */
            public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
                return AbstractC1436b.m17024b(this, obj, function2);
            }

            @Override // androidx.compose.p005ui.Modifier
            /* JADX INFO: renamed from: c0 */
            public /* synthetic */ boolean mo2731c0(Function1 function1) {
                return AbstractC1436b.m17023a(this, function1);
            }

            @Override // androidx.compose.p005ui.layout.RemeasurementModifier
            /* JADX INFO: renamed from: g1 */
            public void mo5889g1(Remeasurement remeasurement) {
                this.f8187b.remeasurement = remeasurement;
            }

            @Override // androidx.compose.p005ui.Modifier
            /* JADX INFO: renamed from: j0 */
            public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
                return AbstractC1435a.m16988a(this, modifier);
            }
        };
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.itemAnimator = new LazyLayoutItemAnimator();
        this.beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo();
        this.prefetchState = new LazyLayoutPrefetchState(lazyListPrefetchStrategy.mo5698b(), new Function1<NestedPrefetchScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListState$prefetchState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5888b(NestedPrefetchScope nestedPrefetchScope) {
                LazyListPrefetchStrategy lazyListPrefetchStrategy2 = this.f8185g.prefetchStrategy;
                int i5 = i3;
                Snapshot.Companion companion = Snapshot.INSTANCE;
                Snapshot snapshotM16668d = companion.m16668d();
                companion.m16675n(snapshotM16668d, companion.m16670f(snapshotM16668d), snapshotM16668d != null ? snapshotM16668d.mo16628h() : null);
                lazyListPrefetchStrategy2.mo5697a(nestedPrefetchScope, i5);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5888b((NestedPrefetchScope) obj);
                return Unit.f175455a;
            }
        });
        this.prefetchScope = new LazyListPrefetchScope() { // from class: androidx.compose.foundation.lazy.LazyListState$prefetchScope$1
            @Override // androidx.compose.foundation.lazy.LazyListPrefetchScope
            /* JADX INFO: renamed from: a */
            public LazyLayoutPrefetchState.PrefetchHandle mo5828a(int index) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                LazyListState lazyListState = this.f8184a;
                Snapshot snapshotM16668d = companion.m16668d();
                Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
                Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
                try {
                    return this.f8184a.getPrefetchState().m6309e(index, ((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).getChildConstraints());
                } finally {
                    companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
                }
            }
        };
        this.pinnedItems = new LazyLayoutPinnedItemList();
        lazyListScrollPosition.getNearestRangeState();
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.canScrollBackward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.placementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(FloatCompanionObject.f175956a);
        Float fValueOf = Float.valueOf(0.0f);
        this._scrollDeltaBetweenPasses = AnimationStateKt.m3271b(twoWayConverterM3696i, fValueOf, fValueOf, (56 & 8) != 0 ? Long.MIN_VALUE : 0L, (56 & 16) != 0 ? Long.MIN_VALUE : 0L, (56 & 32) != 0 ? false : false);
    }

    /* JADX INFO: renamed from: H */
    private final void m5846H(float delta, LazyListLayoutInfo layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.mo5699c(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ Object m5847K(LazyListState lazyListState, int i3, int i4, Continuation continuation, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return lazyListState.m5866J(i3, i4, continuation);
    }

    /* JADX INFO: renamed from: L */
    private void m5848L(boolean z2) {
        this.canScrollBackward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: M */
    private void m5849M(boolean z2) {
        this.canScrollForward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: O */
    private final void m5850O(float delta, Density density, CoroutineScope coroutineScope) {
        if (delta <= density.mo4383D1(LazyListStateKt.f8206a)) {
            return;
        }
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            float fFloatValue = ((Number) this._scrollDeltaBetweenPasses.getValue()).floatValue();
            if (this._scrollDeltaBetweenPasses.getIsRunning()) {
                this._scrollDeltaBetweenPasses = AnimationStateKt.m3276g(this._scrollDeltaBetweenPasses, fFloatValue - delta, 0.0f, 0L, 0L, false, 30, null);
                BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$1(this, null), 3, null);
            } else {
                this._scrollDeltaBetweenPasses = new AnimationState(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a), Float.valueOf(-delta), null, 0L, 0L, false, 60, null);
                BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$2(this, null), 3, null);
            }
        } finally {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m5856l(LazyListState lazyListState, int i3, int i4, Continuation continuation, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return lazyListState.m5869k(i3, i4, continuation);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m5857n(LazyListState lazyListState, LazyListMeasureResult lazyListMeasureResult, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        lazyListState.m5870m(lazyListMeasureResult, z2, z3);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final MutableState getPlacementScopeInvalidator() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final LazyListMeasureResult getPostLookaheadLayoutInfo() {
        return this.postLookaheadLayoutInfo;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final LazyLayoutPrefetchState getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Remeasurement getRemeasurement() {
        return this.remeasurement;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* JADX INFO: renamed from: F */
    public final float m5863F() {
        return ((Number) this._scrollDeltaBetweenPasses.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    /* JADX INFO: renamed from: I */
    public final float m5865I(float distance) {
        if ((distance < 0.0f && !mo4233c()) || (distance > 0.0f && !mo4234d())) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
        }
        float f3 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f3;
        if (Math.abs(f3) > 0.5f) {
            LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) this.layoutInfoState.getValue();
            float f4 = this.scrollToBeConsumed;
            int iRound = Math.round(f4);
            LazyListMeasureResult lazyListMeasureResult2 = this.postLookaheadLayoutInfo;
            boolean zM5803u = lazyListMeasureResult.m5803u(iRound, !this.hasLookaheadPassOccurred);
            if (zM5803u && lazyListMeasureResult2 != null) {
                zM5803u = lazyListMeasureResult2.m5803u(iRound, true);
            }
            if (zM5803u) {
                m5870m(lazyListMeasureResult, this.hasLookaheadPassOccurred, true);
                ObservableScopeInvalidator.m6364f(this.placementScopeInvalidator);
                m5846H(f4 - this.scrollToBeConsumed, lazyListMeasureResult);
            } else {
                Remeasurement remeasurement = this.remeasurement;
                if (remeasurement != null) {
                    remeasurement.mo19823f();
                }
                m5846H(f4 - this.scrollToBeConsumed, m5879w());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f5 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f5;
    }

    /* JADX INFO: renamed from: J */
    public final Object m5866J(int i3, int i4, Continuation continuation) {
        Object objM4880c = AbstractC0651d.m4880c(this, null, new LazyListState$scrollToItem$2(this, i3, i4, null), continuation, 1, null);
        return objM4880c == IntrinsicsKt.m151432f() ? objM4880c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: N */
    public final void m5867N(int index, int scrollOffset, boolean forceRemeasure) {
        if (this.scrollPosition.m5837a() != index || this.scrollPosition.m5839c() != scrollOffset) {
            this.itemAnimator.m6225o();
        }
        this.scrollPosition.m5840d(index, scrollOffset);
        if (!forceRemeasure) {
            ObservableScopeInvalidator.m6364f(this.measurementScopeInvalidator);
            return;
        }
        Remeasurement remeasurement = this.remeasurement;
        if (remeasurement != null) {
            remeasurement.mo19823f();
        }
    }

    /* JADX INFO: renamed from: P */
    public final int m5868P(LazyListItemProvider itemProvider, int firstItemIndex) {
        return this.scrollPosition.m5844j(itemProvider, firstItemIndex);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: a */
    public float mo4231a(float delta) {
        return this.scrollableState.mo4231a(delta);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: b */
    public boolean mo4232b() {
        return this.scrollableState.mo4232b();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: c */
    public boolean mo4233c() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: d */
    public boolean mo4234d() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: e */
    public Object mo4235e(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        LazyListState$scroll$1 lazyListState$scroll$1;
        LazyListState lazyListState;
        if (continuation instanceof LazyListState$scroll$1) {
            lazyListState$scroll$1 = (LazyListState$scroll$1) continuation;
            int i3 = lazyListState$scroll$1.f8196q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lazyListState$scroll$1.f8196q = i3 - Integer.MIN_VALUE;
            } else {
                lazyListState$scroll$1 = new LazyListState$scroll$1(this, continuation);
            }
        } else {
            lazyListState$scroll$1 = new LazyListState$scroll$1(this, continuation);
        }
        Object obj = lazyListState$scroll$1.f8194o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = lazyListState$scroll$1.f8196q;
        if (i4 != 0) {
            if (i4 == 1) {
                function2 = (Function2) lazyListState$scroll$1.f8193n;
                mutatePriority = (MutatePriority) lazyListState$scroll$1.f8192m;
                lazyListState = (LazyListState) lazyListState$scroll$1.f8191l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        AwaitFirstLayoutModifier awaitFirstLayoutModifier = this.awaitLayoutModifier;
        lazyListState$scroll$1.f8191l = this;
        lazyListState$scroll$1.f8192m = mutatePriority;
        lazyListState$scroll$1.f8193n = function2;
        lazyListState$scroll$1.f8196q = 1;
        if (awaitFirstLayoutModifier.m6113a(lazyListState$scroll$1) == objF) {
            return objF;
        }
        lazyListState = this;
        ScrollableState scrollableState = lazyListState.scrollableState;
        lazyListState$scroll$1.f8191l = null;
        lazyListState$scroll$1.f8192m = null;
        lazyListState$scroll$1.f8193n = null;
        lazyListState$scroll$1.f8196q = 2;
        if (scrollableState.mo4235e(mutatePriority, function2, lazyListState$scroll$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public final Object m5869k(int i3, int i4, Continuation continuation) {
        Object objM6128d = LazyAnimateScrollKt.m6128d(this.animateScrollScope, i3, i4, 100, m5873q(), continuation);
        return objM6128d == IntrinsicsKt.m151432f() ? objM6128d : Unit.f175455a;
    }

    /* JADX INFO: renamed from: m */
    public final void m5870m(LazyListMeasureResult result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        if (!isLookingAhead && this.hasLookaheadPassOccurred) {
            this.postLookaheadLayoutInfo = result;
            return;
        }
        if (isLookingAhead) {
            this.hasLookaheadPassOccurred = true;
        }
        m5848L(result.m5791i());
        m5849M(result.getCanScrollForward());
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m5843i(result.getFirstVisibleItemScrollOffset());
        } else {
            this.scrollPosition.m5842h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.mo5700d(this.prefetchScope, result);
            }
        }
        if (isLookingAhead) {
            m5850O(result.getScrollBackAmount(), result.getDensity(), result.getCoroutineScope());
        }
        this.numMeasurePasses++;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final AwaitFirstLayoutModifier getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final LazyLayoutBeyondBoundsInfo getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    /* JADX INFO: renamed from: q */
    public final Density m5873q() {
        return ((LazyListMeasureResult) this.layoutInfoState.getValue()).getDensity();
    }

    /* JADX INFO: renamed from: r */
    public final int m5874r() {
        return this.scrollPosition.m5837a();
    }

    /* JADX INFO: renamed from: s */
    public final int m5875s() {
        return this.scrollPosition.m5839c();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getHasLookaheadPassOccurred() {
        return this.hasLookaheadPassOccurred;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final MutableInteractionSource getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final LazyLayoutItemAnimator getItemAnimator() {
        return this.itemAnimator;
    }

    /* JADX INFO: renamed from: w */
    public final LazyListLayoutInfo m5879w() {
        return (LazyListLayoutInfo) this.layoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final MutableState getMeasurementScopeInvalidator() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: y */
    public final IntRange m5881y() {
        return (IntRange) this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final LazyLayoutPinnedItemList getPinnedItems() {
        return this.pinnedItems;
    }
}
