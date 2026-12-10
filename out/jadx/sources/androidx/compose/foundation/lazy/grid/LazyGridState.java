package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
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
import androidx.compose.p005ui.unit.Constraints;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Stable
@Metadata(m150670d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0002\u009a\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010!\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192'\u0010 \u001a#\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001b¢\u0006\u0002\b\u001fH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH\u0000¢\u0006\u0004\b&\u0010$J!\u0010*\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\u0015H\u0000¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0002H\u0000¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020'068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010?\u001a\u00020:8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R$\u0010D\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010K\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bH\u0010\u0017\u001a\u0004\bI\u0010JR\"\u0010R\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR(\u0010X\u001a\u0004\u0018\u00010S2\b\u0010@\u001a\u0004\u0018\u00010S8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010]\u001a\u00020Y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010c\u001a\u00020^8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR \u0010i\u001a\b\u0012\u0004\u0012\u00020e0d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\ba\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010n\u001a\u00020j8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bk\u0010mR\u001a\u0010t\u001a\u00020o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001c\u0010\u0081\u0001\u001a\u00020}8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b=\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R$\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0004\bg\u00108\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R%\u0010\u0088\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b\u0086\u0001\u00108\u001a\u0006\b\u0087\u0001\u0010\u0084\u0001R.\u0010\u008a\u0001\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b\u0087\u0001\u00108\u001a\u0004\b7\u0010O\"\u0005\b\u0089\u0001\u0010QR.\u0010\u008d\u0001\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b\u008b\u0001\u00108\u001a\u0004\b;\u0010O\"\u0005\b\u008c\u0001\u0010QR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bv\u0010JR\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bz\u0010JR\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u008e\u0001R\u0016\u0010\u0090\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010JR\u0017\u0010\u0093\u0001\u001a\u00030\u0091\u00018@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bp\u0010\u0092\u0001R!\u0010\u0098\u0001\u001a\u00030\u0094\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b\u008b\u0001\u0010\u0095\u0001*\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0015\u0010\u0099\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010O\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009b\u0001"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "prefetchStrategy", "<init>", "(IILandroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;)V", "(II)V", "", "delta", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "layoutInfo", "", "C", "(FLandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)V", "index", "scrollOffset", "E", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "I", "(IIZ)V", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(F)F", "distance", "D", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "result", "visibleItemsStayedTheSame", "j", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;Z)V", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "itemProvider", "firstItemIndex", "J", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;I)I", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", "scrollPosition", "Landroidx/compose/runtime/MutableState;", "c", "Landroidx/compose/runtime/MutableState;", "layoutInfoState", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/interaction/MutableInteractionSource;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "internalInteractionSource", "<set-?>", "F", "A", "()F", "scrollToBeConsumed", "f", "Landroidx/compose/foundation/gestures/ScrollableState;", "scrollableState", "g", "getNumMeasurePasses$foundation_release", "()I", "numMeasurePasses", "h", "Z", "getPrefetchingEnabled$foundation_release", "()Z", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "Landroidx/compose/ui/layout/Remeasurement;", "i", "Landroidx/compose/ui/layout/Remeasurement;", "y", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "Landroidx/compose/ui/layout/RemeasurementModifier;", "z", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "l", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "r", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "m", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", C13832nb.f102296q, "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "x", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchState", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "o", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "prefetchScope", "Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", TtmlNode.TAG_P, "Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", "animateScrollScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "v", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "w", "()Landroidx/compose/runtime/MutableState;", "placementScopeInvalidator", "s", "t", "measurementScopeInvalidator", "H", "canScrollForward", "u", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "canScrollBackward", "()Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "B", "slotsPerLine", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "density", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridState implements ScrollableState {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w */
    private static final Saver f8463w = ListSaverKt.m16547a(new Function2<SaverScope, LazyGridState, List<? extends Integer>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(SaverScope saverScope, LazyGridState lazyGridState) {
            return CollectionsKt.m151045q(Integer.valueOf(lazyGridState.m6079o()), Integer.valueOf(lazyGridState.m6080p()));
        }
    }, new Function1<List<? extends Integer>, LazyGridState>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LazyGridState invoke(List list) {
            return new LazyGridState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LazyGridPrefetchStrategy prefetchStrategy;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LazyGridScrollPosition scrollPosition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState layoutInfoState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableInteractionSource internalInteractionSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float scrollToBeConsumed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ScrollableState scrollableState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int numMeasurePasses;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Remeasurement remeasurement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final RemeasurementModifier remeasurementModifier;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AwaitFirstLayoutModifier awaitLayoutModifier;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LazyLayoutItemAnimator itemAnimator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final LazyLayoutPrefetchState prefetchState;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final LazyGridPrefetchScope prefetchScope;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LazyGridAnimateScrollScope animateScrollScope;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LazyLayoutPinnedItemList pinnedItems;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableState placementScopeInvalidator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final MutableState measurementScopeInvalidator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final MutableState canScrollForward;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableState canScrollBackward;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "a", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m6091a() {
            return LazyGridState.f8463w;
        }
    }

    public LazyGridState(int i3, int i4) {
        this(i3, i4, LazyGridPrefetchStrategyKt.m6028b(0, 1, null));
    }

    public LazyGridState(final int i3, int i4, LazyGridPrefetchStrategy lazyGridPrefetchStrategy) {
        this.prefetchStrategy = lazyGridPrefetchStrategy;
        LazyGridScrollPosition lazyGridScrollPosition = new LazyGridScrollPosition(i3, i4);
        this.scrollPosition = lazyGridScrollPosition;
        this.layoutInfoState = SnapshotStateKt.m15826i(LazyGridStateKt.f8506a, SnapshotStateKt.m15828k());
        this.internalInteractionSource = InteractionSourceKt.m4968a();
        this.scrollableState = ScrollableStateKt.m4760a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Float m6098b(float f3) {
                return Float.valueOf(-this.f8505g.m6071D(-f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m6098b(((Number) obj).floatValue());
            }
        });
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1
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
                this.f8492b.remeasurement = remeasurement;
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
        this.prefetchState = new LazyLayoutPrefetchState(lazyGridPrefetchStrategy.mo5907b(), new Function1<NestedPrefetchScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$prefetchState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m6096b(NestedPrefetchScope nestedPrefetchScope) {
                LazyGridPrefetchStrategy lazyGridPrefetchStrategy2 = this.f8490g.prefetchStrategy;
                int i5 = i3;
                Snapshot.Companion companion = Snapshot.INSTANCE;
                Snapshot snapshotM16668d = companion.m16668d();
                companion.m16675n(snapshotM16668d, companion.m16670f(snapshotM16668d), snapshotM16668d != null ? snapshotM16668d.mo16628h() : null);
                lazyGridPrefetchStrategy2.mo5906a(nestedPrefetchScope, i5);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m6096b((NestedPrefetchScope) obj);
                return Unit.f175455a;
            }
        });
        this.prefetchScope = new LazyGridPrefetchScope() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$prefetchScope$1
            @Override // androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope
            /* JADX INFO: renamed from: a */
            public List mo6026a(int lineIndex) {
                ArrayList arrayList = new ArrayList();
                Snapshot.Companion companion = Snapshot.INSTANCE;
                LazyGridState lazyGridState = this.f8489a;
                Snapshot snapshotM16668d = companion.m16668d();
                Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
                Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
                try {
                    List list = (List) ((LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue()).getPrefetchInfoRetriever().invoke(Integer.valueOf(lineIndex));
                    int size = list.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        Pair pair = (Pair) list.get(i5);
                        arrayList.add(lazyGridState.getPrefetchState().m6309e(((Number) pair.m150681e()).intValue(), ((Constraints) pair.m150682f()).getValue()));
                    }
                    Unit unit = Unit.f175455a;
                    return arrayList;
                } finally {
                    companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
                }
            }
        };
        this.animateScrollScope = new LazyGridAnimateScrollScope(this);
        this.pinnedItems = new LazyLayoutPinnedItemList();
        lazyGridScrollPosition.getNearestRangeState();
        this.placementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.canScrollBackward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
    }

    /* JADX INFO: renamed from: C */
    private final void m6060C(float delta, LazyGridLayoutInfo layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.mo5908c(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ Object m6061F(LazyGridState lazyGridState, int i3, int i4, Continuation continuation, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return lazyGridState.m6072E(i3, i4, continuation);
    }

    /* JADX INFO: renamed from: G */
    private void m6062G(boolean z2) {
        this.canScrollBackward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: H */
    private void m6063H(boolean z2) {
        this.canScrollForward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m6068k(LazyGridState lazyGridState, LazyGridMeasureResult lazyGridMeasureResult, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        lazyGridState.m6075j(lazyGridMeasureResult, z2);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    /* JADX INFO: renamed from: B */
    public final int m6070B() {
        return ((LazyGridMeasureResult) this.layoutInfoState.getValue()).getSlotsPerLine();
    }

    /* JADX INFO: renamed from: D */
    public final float m6071D(float distance) {
        if ((distance < 0.0f && !mo4233c()) || (distance > 0.0f && !mo4234d())) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
        }
        float f3 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f3;
        if (Math.abs(f3) > 0.5f) {
            LazyGridMeasureResult lazyGridMeasureResult = (LazyGridMeasureResult) this.layoutInfoState.getValue();
            float f4 = this.scrollToBeConsumed;
            if (lazyGridMeasureResult.m6005t(MathKt.m151831d(f4))) {
                m6075j(lazyGridMeasureResult, true);
                ObservableScopeInvalidator.m6364f(this.placementScopeInvalidator);
                m6060C(f4 - this.scrollToBeConsumed, lazyGridMeasureResult);
            } else {
                Remeasurement remeasurement = this.remeasurement;
                if (remeasurement != null) {
                    remeasurement.mo19823f();
                }
                m6060C(f4 - this.scrollToBeConsumed, m6083s());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f5 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f5;
    }

    /* JADX INFO: renamed from: E */
    public final Object m6072E(int i3, int i4, Continuation continuation) {
        Object objM4880c = AbstractC0651d.m4880c(this, null, new LazyGridState$scrollToItem$2(this, i3, i4, null), continuation, 1, null);
        return objM4880c == IntrinsicsKt.m151432f() ? objM4880c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: I */
    public final void m6073I(int index, int scrollOffset, boolean forceRemeasure) {
        if (this.scrollPosition.m6034a() != index || this.scrollPosition.m6036c() != scrollOffset) {
            this.itemAnimator.m6225o();
        }
        this.scrollPosition.m6037d(index, scrollOffset);
        if (!forceRemeasure) {
            ObservableScopeInvalidator.m6364f(this.measurementScopeInvalidator);
            return;
        }
        Remeasurement remeasurement = this.remeasurement;
        if (remeasurement != null) {
            remeasurement.mo19823f();
        }
    }

    /* JADX INFO: renamed from: J */
    public final int m6074J(LazyGridItemProvider itemProvider, int firstItemIndex) {
        return this.scrollPosition.m6040j(itemProvider, firstItemIndex);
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
        LazyGridState$scroll$1 lazyGridState$scroll$1;
        LazyGridState lazyGridState;
        if (continuation instanceof LazyGridState$scroll$1) {
            lazyGridState$scroll$1 = (LazyGridState$scroll$1) continuation;
            int i3 = lazyGridState$scroll$1.f8500q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lazyGridState$scroll$1.f8500q = i3 - Integer.MIN_VALUE;
            } else {
                lazyGridState$scroll$1 = new LazyGridState$scroll$1(this, continuation);
            }
        } else {
            lazyGridState$scroll$1 = new LazyGridState$scroll$1(this, continuation);
        }
        Object obj = lazyGridState$scroll$1.f8498o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = lazyGridState$scroll$1.f8500q;
        if (i4 != 0) {
            if (i4 == 1) {
                function2 = (Function2) lazyGridState$scroll$1.f8497n;
                mutatePriority = (MutatePriority) lazyGridState$scroll$1.f8496m;
                lazyGridState = (LazyGridState) lazyGridState$scroll$1.f8495l;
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
        lazyGridState$scroll$1.f8495l = this;
        lazyGridState$scroll$1.f8496m = mutatePriority;
        lazyGridState$scroll$1.f8497n = function2;
        lazyGridState$scroll$1.f8500q = 1;
        if (awaitFirstLayoutModifier.m6113a(lazyGridState$scroll$1) == objF) {
            return objF;
        }
        lazyGridState = this;
        ScrollableState scrollableState = lazyGridState.scrollableState;
        lazyGridState$scroll$1.f8495l = null;
        lazyGridState$scroll$1.f8496m = null;
        lazyGridState$scroll$1.f8497n = null;
        lazyGridState$scroll$1.f8500q = 2;
        if (scrollableState.mo4235e(mutatePriority, function2, lazyGridState$scroll$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    public final void m6075j(LazyGridMeasureResult result, boolean visibleItemsStayedTheSame) {
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        m6062G(result.m5997i());
        m6063H(result.getCanScrollForward());
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m6039i(result.getFirstVisibleLineScrollOffset());
        } else {
            this.scrollPosition.m6038h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.mo5909d(this.prefetchScope, result);
            }
        }
        this.numMeasurePasses++;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final AwaitFirstLayoutModifier getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final LazyLayoutBeyondBoundsInfo getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    /* JADX INFO: renamed from: n */
    public final Density m6078n() {
        return ((LazyGridMeasureResult) this.layoutInfoState.getValue()).getDensity();
    }

    /* JADX INFO: renamed from: o */
    public final int m6079o() {
        return this.scrollPosition.m6034a();
    }

    /* JADX INFO: renamed from: p */
    public final int m6080p() {
        return this.scrollPosition.m6036c();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final MutableInteractionSource getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final LazyLayoutItemAnimator getItemAnimator() {
        return this.itemAnimator;
    }

    /* JADX INFO: renamed from: s */
    public final LazyGridLayoutInfo m6083s() {
        return (LazyGridLayoutInfo) this.layoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final MutableState getMeasurementScopeInvalidator() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: u */
    public final IntRange m6085u() {
        return (IntRange) this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final LazyLayoutPinnedItemList getPinnedItems() {
        return this.pinnedItems;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final MutableState getPlacementScopeInvalidator() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final LazyLayoutPrefetchState getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Remeasurement getRemeasurement() {
        return this.remeasurement;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }
}
