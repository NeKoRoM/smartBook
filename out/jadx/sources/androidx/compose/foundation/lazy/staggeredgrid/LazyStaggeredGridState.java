package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.Remeasurement;
import androidx.compose.p005ui.layout.RemeasurementModifier;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ¡\u00012\u00020\u0001:\u0002®\u0001B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!JA\u0010*\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2'\u0010)\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140&\u0012\u0006\u0012\u0004\u0018\u00010'0$¢\u0006\u0002\b(H\u0096@¢\u0006\u0004\b*\u0010+J\"\u0010.\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\t2\b\b\u0002\u0010-\u001a\u00020\tH\u0086@¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0002H\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010\u0010J!\u0010<\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00122\b\b\u0002\u0010;\u001a\u000200H\u0000¢\u0006\u0004\b<\u0010=R\u001a\u0010B\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00120C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010L\u001a\u00020G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR+\u0010R\u001a\u0002002\u0006\u0010M\u001a\u0002008V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010E\u001a\u0004\bH\u0010O\"\u0004\bP\u0010QR+\u0010T\u001a\u0002002\u0006\u0010M\u001a\u0002008V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010E\u001a\u0004\bN\u0010O\"\u0004\bS\u0010QR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR(\u0010^\u001a\u0004\u0018\u00010Y2\b\u0010M\u001a\u0004\u0018\u00010Y8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010d\u001a\u00020_8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010j\u001a\u00020e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010o\u001a\u00020k8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010l\u001a\u0004\bm\u0010nR\"\u0010t\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010O\"\u0004\bs\u0010QR\u001a\u0010y\u001a\u00020u8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010v\u001a\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010zR$\u0010~\u001a\u00020\r2\u0006\u0010M\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b \u0010|\u001a\u0004\b|\u0010}R&\u0010\u0083\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bh\u0010\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010\u000fR%\u0010\u0089\u0001\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\u008f\u0001\u001a\u00030\u008a\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R'\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u0091\u0001\u0010\u009a\u0001R$\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0004\bJ\u0010E\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R%\u0010¢\u0001\u001a\u00030\u009c\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b \u0001\u0010E\u001a\u0006\b¡\u0001\u0010\u009e\u0001R\u0014\u0010£\u0001\u001a\u00020\t8F¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0080\u0001R\u0014\u0010¤\u0001\u001a\u00020\t8F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0080\u0001R\u0014\u0010¦\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b \u0001\u0010¥\u0001R\u0016\u0010\u001f\u001a\u00020\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0080\u0001R!\u0010¬\u0001\u001a\u00030§\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¨\u0001\u0010©\u0001*\u0006\bª\u0001\u0010«\u0001R\u0015\u0010\u00ad\u0001\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010O\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¯\u0001"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "initialFirstVisibleItems", "initialFirstVisibleOffsets", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "prefetchScheduler", "<init>", "([I[ILandroidx/compose/foundation/lazy/layout/PrefetchScheduler;)V", "", "initialFirstVisibleItemIndex", "initialFirstVisibleItemOffset", "(II)V", "", "distance", "I", "(F)F", "delta", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "info", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(FLandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;)V", "", "prefetchHandlesUsed", "m", "(Ljava/util/Set;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "l", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;)V", "itemIndex", "laneCount", C13832nb.f102296q, "(II)[I", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "index", "scrollOffset", "J", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "N", "(IIZ)V", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "itemProvider", "firstItemIndex", "O", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;[I)[I", "a", "result", "visibleItemsStayedTheSame", "j", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;Z)V", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "E", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "scrollPosition", "Landroidx/compose/runtime/MutableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableState;", "layoutInfoState", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "c", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "u", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "laneInfo", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "M", "(Z)V", "canScrollForward", "L", "canScrollBackward", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope;", "f", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope;", "animateScrollScope", "Landroidx/compose/ui/layout/Remeasurement;", "g", "Landroidx/compose/ui/layout/Remeasurement;", "C", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "h", "Landroidx/compose/ui/layout/RemeasurementModifier;", "D", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "i", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "o", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", TtmlNode.TAG_P, "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "beyondBoundsInfo", CampaignEx.JSON_KEY_AD_K, "Z", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "prefetchingEnabled", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "B", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchState", "Landroidx/compose/foundation/gestures/ScrollableState;", "scrollableState", "F", "()F", "scrollToBeConsumed", "getMeasurePassCount$foundation_release", "()I", "setMeasurePassCount$foundation_release", "(I)V", "measurePassCount", "prefetchBaseIndex", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/Map;", "currentItemPrefetchHandles", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "r", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "x", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "mutableInteractionSource", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "s", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "z", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "t", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "A", "()Landroidx/compose/runtime/MutableState;", "placementScopeInvalidator", "v", "w", "measurementScopeInvalidator", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "layoutInfo", "Lkotlin/ranges/IntRange;", "y", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridState implements ScrollableState {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x */
    public static final int f9050x = 8;

    /* JADX INFO: renamed from: y */
    private static final Saver f9051y = ListSaverKt.m16547a(new Function2<SaverScope, LazyStaggeredGridState, List<? extends int[]>>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(SaverScope saverScope, LazyStaggeredGridState lazyStaggeredGridState) {
            return CollectionsKt.m151045q(lazyStaggeredGridState.getScrollPosition().getIndices(), lazyStaggeredGridState.getScrollPosition().getScrollOffsets());
        }
    }, new Function1<List<? extends int[]>, LazyStaggeredGridState>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LazyStaggeredGridState invoke(List list) {
            return new LazyStaggeredGridState((int[]) list.get(0), (int[]) list.get(1), null);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LazyStaggeredGridScrollPosition scrollPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState layoutInfoState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LazyStaggeredGridLaneInfo laneInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState canScrollForward;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState canScrollBackward;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LazyStaggeredGridAnimateScrollScope animateScrollScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Remeasurement remeasurement;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final RemeasurementModifier remeasurementModifier;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AwaitFirstLayoutModifier awaitLayoutModifier;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final LazyLayoutPrefetchState prefetchState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ScrollableState scrollableState;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float scrollToBeConsumed;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int measurePassCount;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int prefetchBaseIndex;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Map currentItemPrefetchHandles;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableInteractionSource mutableInteractionSource;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final LazyLayoutPinnedItemList pinnedItems;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final LazyLayoutItemAnimator itemAnimator;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableState placementScopeInvalidator;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MutableState measurementScopeInvalidator;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "a", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m6602a() {
            return LazyStaggeredGridState.f9051y;
        }
    }

    public LazyStaggeredGridState(int i3, int i4) {
        this(new int[]{i3}, new int[]{i4}, null);
    }

    public LazyStaggeredGridState(int[] iArr, int[] iArr2, PrefetchScheduler prefetchScheduler) {
        LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = new LazyStaggeredGridScrollPosition(iArr, iArr2, new LazyStaggeredGridState$scrollPosition$1(this));
        this.scrollPosition = lazyStaggeredGridScrollPosition;
        this.layoutInfoState = SnapshotStateKt.m15826i(LazyStaggeredGridMeasureResultKt.m6536b(), SnapshotStateKt.m15828k());
        this.laneInfo = new LazyStaggeredGridLaneInfo();
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.canScrollBackward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.animateScrollScope = new LazyStaggeredGridAnimateScrollScope(this);
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$remeasurementModifier$1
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
                this.f9076b.remeasurement = remeasurement;
            }

            @Override // androidx.compose.p005ui.Modifier
            /* JADX INFO: renamed from: j0 */
            public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
                return AbstractC1435a.m16988a(this, modifier);
            }
        };
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo();
        this.prefetchingEnabled = true;
        this.prefetchState = new LazyLayoutPrefetchState(prefetchScheduler, null, 2, null);
        this.scrollableState = ScrollableStateKt.m4760a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Float m6607b(float f3) {
                return Float.valueOf(-this.f9089g.m6568I(-f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m6607b(((Number) obj).floatValue());
            }
        });
        this.prefetchBaseIndex = -1;
        this.currentItemPrefetchHandles = new LinkedHashMap();
        this.mutableInteractionSource = InteractionSourceKt.m4968a();
        this.pinnedItems = new LazyLayoutPinnedItemList();
        this.itemAnimator = new LazyLayoutItemAnimator();
        lazyStaggeredGridScrollPosition.getNearestRangeState();
        this.placementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
    }

    /* JADX INFO: renamed from: G */
    private final void m6566G(float delta, LazyStaggeredGridMeasureResult info) {
        int i3;
        if (!this.prefetchingEnabled || info.getVisibleItemsInfo().isEmpty()) {
            return;
        }
        boolean z2 = delta < 0.0f;
        int index = z2 ? ((LazyStaggeredGridMeasuredItem) CollectionsKt.m151093G0(info.getVisibleItemsInfo())).getIndex() : ((LazyStaggeredGridMeasuredItem) CollectionsKt.m151148u0(info.getVisibleItemsInfo())).getIndex();
        if (index == this.prefetchBaseIndex) {
            return;
        }
        this.prefetchBaseIndex = index;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LazyStaggeredGridSlots slots = info.getSlots();
        int length = slots.getSizes().length;
        for (int i4 = 0; i4 < length; i4++) {
            index = z2 ? this.laneInfo.m6458e(index, i4) : this.laneInfo.m6459f(index, i4);
            if (index < 0 || index >= info.getTotalItemsCount() || linkedHashSet.contains(Integer.valueOf(index))) {
                break;
            }
            linkedHashSet.add(Integer.valueOf(index));
            if (!this.currentItemPrefetchHandles.containsKey(Integer.valueOf(index))) {
                boolean zM6565a = info.getSpanProvider().m6565a(index);
                int i5 = zM6565a ? 0 : i4;
                int i6 = zM6565a ? length : 1;
                if (i6 == 1) {
                    i3 = slots.getSizes()[i5];
                } else {
                    int i7 = slots.getPositions()[i5];
                    int i8 = (i5 + i6) - 1;
                    i3 = (slots.getPositions()[i8] + slots.getSizes()[i8]) - i7;
                }
                this.currentItemPrefetchHandles.put(Integer.valueOf(index), this.prefetchState.m6309e(index, info.getOrientation() == Orientation.Vertical ? Constraints.INSTANCE.m23529e(i3) : Constraints.INSTANCE.m23528d(i3)));
            }
        }
        m6578m(linkedHashSet);
    }

    /* JADX INFO: renamed from: H */
    static /* synthetic */ void m6567H(LazyStaggeredGridState lazyStaggeredGridState, float f3, LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            lazyStaggeredGridMeasureResult = (LazyStaggeredGridMeasureResult) lazyStaggeredGridState.layoutInfoState.getValue();
        }
        lazyStaggeredGridState.m6566G(f3, lazyStaggeredGridMeasureResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final float m6568I(float distance) {
        if ((distance < 0.0f && !mo4233c()) || (distance > 0.0f && !mo4234d())) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
        }
        float f3 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f3;
        if (Math.abs(f3) > 0.5f) {
            LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult = (LazyStaggeredGridMeasureResult) this.layoutInfoState.getValue();
            float f4 = this.scrollToBeConsumed;
            if (lazyStaggeredGridMeasureResult.m6534s(MathKt.m151831d(f4))) {
                m6589j(lazyStaggeredGridMeasureResult, true);
                ObservableScopeInvalidator.m6364f(this.placementScopeInvalidator);
                m6566G(f4 - this.scrollToBeConsumed, lazyStaggeredGridMeasureResult);
            } else {
                Remeasurement remeasurement = this.remeasurement;
                if (remeasurement != null) {
                    remeasurement.mo19823f();
                }
                m6567H(this, f4 - this.scrollToBeConsumed, null, 2, null);
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f5 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f5;
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ Object m6569K(LazyStaggeredGridState lazyStaggeredGridState, int i3, int i4, Continuation continuation, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return lazyStaggeredGridState.m6586J(i3, i4, continuation);
    }

    /* JADX INFO: renamed from: L */
    private void m6570L(boolean z2) {
        this.canScrollBackward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: M */
    private void m6571M(boolean z2) {
        this.canScrollForward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m6576k(LazyStaggeredGridState lazyStaggeredGridState, LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        lazyStaggeredGridState.m6589j(lazyStaggeredGridMeasureResult, z2);
    }

    /* JADX INFO: renamed from: l */
    private final void m6577l(LazyStaggeredGridLayoutInfo info) {
        List visibleItemsInfo = info.getVisibleItemsInfo();
        if (this.prefetchBaseIndex == -1 || visibleItemsInfo.isEmpty()) {
            return;
        }
        int index = ((LazyStaggeredGridItemInfo) CollectionsKt.m151148u0(visibleItemsInfo)).getIndex();
        int index2 = ((LazyStaggeredGridItemInfo) CollectionsKt.m151093G0(visibleItemsInfo)).getIndex();
        int i3 = this.prefetchBaseIndex;
        if (index > i3 || i3 > index2) {
            this.prefetchBaseIndex = -1;
            Iterator it = this.currentItemPrefetchHandles.values().iterator();
            while (it.hasNext()) {
                ((LazyLayoutPrefetchState.PrefetchHandle) it.next()).cancel();
            }
            this.currentItemPrefetchHandles.clear();
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m6578m(Set prefetchHandlesUsed) {
        Iterator it = this.currentItemPrefetchHandles.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!prefetchHandlesUsed.contains(entry.getKey())) {
                ((LazyLayoutPrefetchState.PrefetchHandle) entry.getValue()).cancel();
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final int[] m6579n(int itemIndex, int laneCount) {
        int iMin;
        int[] iArr = new int[laneCount];
        if (((LazyStaggeredGridMeasureResult) this.layoutInfoState.getValue()).getSpanProvider().m6565a(itemIndex)) {
            ArraysKt.m150846A(iArr, itemIndex, 0, 0, 6, null);
            return iArr;
        }
        this.laneInfo.m6457d(itemIndex + laneCount);
        int iM6461h = this.laneInfo.m6461h(itemIndex);
        if (iM6461h == -2 || iM6461h == -1) {
            iMin = 0;
        } else {
            if (iM6461h < 0) {
                throw new IllegalArgumentException(("Expected positive lane number, got " + iM6461h + " instead.").toString());
            }
            iMin = Math.min(iM6461h, laneCount);
        }
        int iM6459f = itemIndex;
        for (int i3 = iMin - 1; -1 < i3; i3--) {
            iM6459f = this.laneInfo.m6459f(iM6459f, i3);
            iArr[i3] = iM6459f;
            if (iM6459f == -1) {
                ArraysKt.m150846A(iArr, -1, 0, i3, 2, null);
                break;
            }
        }
        iArr[iMin] = itemIndex;
        while (true) {
            iMin++;
            if (iMin >= laneCount) {
                return iArr;
            }
            itemIndex = this.laneInfo.m6458e(itemIndex, iMin);
            iArr[iMin] = itemIndex;
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final MutableState getPlacementScopeInvalidator() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final LazyLayoutPrefetchState getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Remeasurement getRemeasurement() {
        return this.remeasurement;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final LazyStaggeredGridScrollPosition getScrollPosition() {
        return this.scrollPosition;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    /* JADX INFO: renamed from: J */
    public final Object m6586J(int i3, int i4, Continuation continuation) {
        Object objM4880c = AbstractC0651d.m4880c(this, null, new LazyStaggeredGridState$scrollToItem$2(this, i3, i4, null), continuation, 1, null);
        return objM4880c == IntrinsicsKt.m151432f() ? objM4880c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: N */
    public final void m6587N(int index, int scrollOffset, boolean forceRemeasure) {
        boolean z2 = (this.scrollPosition.m6553c() == index && this.scrollPosition.m6556f() == scrollOffset) ? false : true;
        if (z2) {
            this.itemAnimator.m6225o();
        }
        LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult = (LazyStaggeredGridMeasureResult) this.layoutInfoState.getValue();
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfoM6535a = LazyStaggeredGridMeasureResultKt.m6535a(lazyStaggeredGridMeasureResult, index);
        if (lazyStaggeredGridItemInfoM6535a == null || !z2) {
            this.scrollPosition.m6558h(index, scrollOffset);
        } else {
            int iM23602i = (lazyStaggeredGridMeasureResult.getOrientation() == Orientation.Vertical ? IntOffset.m23602i(lazyStaggeredGridItemInfoM6535a.getOffset()) : IntOffset.m23601h(lazyStaggeredGridItemInfoM6535a.getOffset())) + scrollOffset;
            int length = lazyStaggeredGridMeasureResult.getFirstVisibleItemScrollOffsets().length;
            int[] iArr = new int[length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = lazyStaggeredGridMeasureResult.getFirstVisibleItemScrollOffsets()[i3] + iM23602i;
            }
            this.scrollPosition.m6560m(iArr);
        }
        if (!forceRemeasure) {
            ObservableScopeInvalidator.m6364f(this.measurementScopeInvalidator);
            return;
        }
        Remeasurement remeasurement = this.remeasurement;
        if (remeasurement != null) {
            remeasurement.mo19823f();
        }
    }

    /* JADX INFO: renamed from: O */
    public final int[] m6588O(LazyLayoutItemProvider itemProvider, int[] firstItemIndex) {
        return this.scrollPosition.m6561n(itemProvider, firstItemIndex);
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
        LazyStaggeredGridState$scroll$1 lazyStaggeredGridState$scroll$1;
        LazyStaggeredGridState lazyStaggeredGridState;
        if (continuation instanceof LazyStaggeredGridState$scroll$1) {
            lazyStaggeredGridState$scroll$1 = (LazyStaggeredGridState$scroll$1) continuation;
            int i3 = lazyStaggeredGridState$scroll$1.f9084q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lazyStaggeredGridState$scroll$1.f9084q = i3 - Integer.MIN_VALUE;
            } else {
                lazyStaggeredGridState$scroll$1 = new LazyStaggeredGridState$scroll$1(this, continuation);
            }
        } else {
            lazyStaggeredGridState$scroll$1 = new LazyStaggeredGridState$scroll$1(this, continuation);
        }
        Object obj = lazyStaggeredGridState$scroll$1.f9082o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = lazyStaggeredGridState$scroll$1.f9084q;
        if (i4 != 0) {
            if (i4 == 1) {
                function2 = (Function2) lazyStaggeredGridState$scroll$1.f9081n;
                mutatePriority = (MutatePriority) lazyStaggeredGridState$scroll$1.f9080m;
                lazyStaggeredGridState = (LazyStaggeredGridState) lazyStaggeredGridState$scroll$1.f9079l;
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
        lazyStaggeredGridState$scroll$1.f9079l = this;
        lazyStaggeredGridState$scroll$1.f9080m = mutatePriority;
        lazyStaggeredGridState$scroll$1.f9081n = function2;
        lazyStaggeredGridState$scroll$1.f9084q = 1;
        if (awaitFirstLayoutModifier.m6113a(lazyStaggeredGridState$scroll$1) == objF) {
            return objF;
        }
        lazyStaggeredGridState = this;
        ScrollableState scrollableState = lazyStaggeredGridState.scrollableState;
        lazyStaggeredGridState$scroll$1.f9079l = null;
        lazyStaggeredGridState$scroll$1.f9080m = null;
        lazyStaggeredGridState$scroll$1.f9081n = null;
        lazyStaggeredGridState$scroll$1.f9084q = 2;
        if (scrollableState.mo4235e(mutatePriority, function2, lazyStaggeredGridState$scroll$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    public final void m6589j(LazyStaggeredGridMeasureResult result, boolean visibleItemsStayedTheSame) {
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m6560m(result.getFirstVisibleItemScrollOffsets());
        } else {
            this.scrollPosition.m6559l(result);
            m6577l(result);
        }
        m6570L(result.m6525f());
        m6571M(result.getCanScrollForward());
        this.measurePassCount++;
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
    public final int m6592q() {
        return this.scrollPosition.m6553c();
    }

    /* JADX INFO: renamed from: r */
    public final int m6593r() {
        return this.scrollPosition.m6556f();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final LazyLayoutItemAnimator getItemAnimator() {
        return this.itemAnimator;
    }

    /* JADX INFO: renamed from: t */
    public final int m6595t() {
        return ((LazyStaggeredGridMeasureResult) this.layoutInfoState.getValue()).getSlots().getSizes().length;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final LazyStaggeredGridLaneInfo getLaneInfo() {
        return this.laneInfo;
    }

    /* JADX INFO: renamed from: v */
    public final LazyStaggeredGridLayoutInfo m6597v() {
        return (LazyStaggeredGridLayoutInfo) this.layoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final MutableState getMeasurementScopeInvalidator() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final MutableInteractionSource getMutableInteractionSource() {
        return this.mutableInteractionSource;
    }

    /* JADX INFO: renamed from: y */
    public final IntRange m6600y() {
        return (IntRange) this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final LazyLayoutPinnedItemList getPinnedItems() {
        return this.pinnedItems;
    }
}
