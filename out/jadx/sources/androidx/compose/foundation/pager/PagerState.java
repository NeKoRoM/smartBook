package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.foundation.lazy.layout.PrefetchScheduler;
import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.layout.Remeasurement;
import androidx.compose.p005ui.layout.RemeasurementModifier;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Stable
@Metadata(m150670d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\"\u0010%\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\b\b\u0003\u0010$\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u00020\u000e*\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0007¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0018H\u0000¢\u0006\u0004\b-\u0010.J2\u00101\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\b\b\u0003\u0010$\u001a\u00020\u00042\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040/H\u0086@¢\u0006\u0004\b1\u00102JA\u0010:\u001a\u00020\u000e2\u0006\u00104\u001a\u0002032'\u00109\u001a#\b\u0001\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e06\u0012\u0006\u0012\u0004\u0018\u00010705¢\u0006\u0002\b8H\u0096@¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b<\u0010\rJ!\u0010>\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010=\u001a\u00020\u0018H\u0000¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\bB\u0010CR1\u0010K\u001a\u00020D2\u0006\u0010E\u001a\u00020D8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b<\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010X\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR$\u0010Z\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b:\u0010U\u001a\u0004\bY\u0010WR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0014\u0010h\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010k\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bi\u0010U\u001a\u0004\bj\u0010WR\u0016\u0010l\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010UR\"\u0010r\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010\u001c\"\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010UR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010nR\u001c\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00110y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010FR$\u0010\u0081\u0001\u001a\u00020{8\u0000@\u0000X\u0080\u000e¢\u0006\u0013\n\u0004\b\u0015\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R1\u0010\u008d\u0001\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0005\b\u008a\u0001\u0010W\"\u0006\b\u008b\u0001\u0010\u008c\u0001R1\u0010\u0091\u0001\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u0089\u0001\u001a\u0005\b\u008f\u0001\u0010W\"\u0006\b\u0090\u0001\u0010\u008c\u0001R\u001f\u0010\u0095\u0001\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010WR\u001d\u0010(\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b}\u0010\u0093\u0001\u001a\u0005\b\u0096\u0001\u0010WR\u001f\u0010\u009b\u0001\u001a\u00030\u0097\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bV\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001f\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bY\u0010\u009d\u0001\u001a\u0006\b\u0088\u0001\u0010\u009e\u0001R \u0010£\u0001\u001a\u00030 \u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010¡\u0001\u001a\u0006\b\u0083\u0001\u0010¢\u0001R7\u0010ª\u0001\u001a\u0005\u0018\u00010¤\u00012\t\u0010E\u001a\u0005\u0018\u00010¤\u00018@@BX\u0080\u008e\u0002¢\u0006\u0017\n\u0005\b¥\u0001\u0010F\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R \u0010°\u0001\u001a\u00030«\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R-\u0010µ\u0001\u001a\u00030±\u00018\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0005\b²\u0001\u0010]\u001a\u0005\b³\u0001\u0010H\"\u0005\b´\u0001\u0010JR\u001f\u0010º\u0001\u001a\u00030¶\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0005\bU\u0010¹\u0001R$\u0010¾\u0001\u001a\u00030»\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¼\u0001\u0010F\u001a\u0005\b]\u0010½\u0001R$\u0010¿\u0001\u001a\u00030»\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0004\bb\u0010F\u001a\u0006\b²\u0001\u0010½\u0001R.\u0010Â\u0001\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0014\n\u0005\bÀ\u0001\u0010F\u001a\u0004\bQ\u0010\u001c\"\u0005\bÁ\u0001\u0010qR.\u0010Å\u0001\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u00188F@BX\u0086\u008e\u0002¢\u0006\u0014\n\u0005\bÃ\u0001\u0010F\u001a\u0004\bT\u0010\u001c\"\u0005\bÄ\u0001\u0010qR\u001b\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010FR\u001b\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010FR\u0016\u0010È\u0001\u001a\u00020\u00028&X¦\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010WR\u0014\u0010Ê\u0001\u001a\u00020\u001d8F¢\u0006\b\u001a\u0006\b¬\u0001\u0010É\u0001R\u0016\u0010Ë\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010WR\u0015\u0010Ì\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010WR\u0016\u0010Í\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010WR\u0017\u0010Ð\u0001\u001a\u00020\u00048@X\u0080\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Ï\u0001R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010WR\u0013\u0010\u0005\u001a\u00020\u00048F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010Ï\u0001R!\u0010Õ\u0001\u001a\u00030Ñ\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b·\u0001\u0010Ò\u0001*\u0006\bÓ\u0001\u0010Ô\u0001R\u0015\u0010Ö\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u001cR\u0016\u0010×\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Ø\u0001"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "currentPage", "", "currentPageOffsetFraction", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "prefetchScheduler", "<init>", "(IFLandroidx/compose/foundation/lazy/layout/PrefetchScheduler;)V", "(IF)V", "delta", "W", "(F)F", "", TtmlNode.TAG_P, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "result", "j0", "(Landroidx/compose/foundation/pager/PagerMeasureResult;)V", "r", "(I)I", "scrollDelta", "", "S", "(F)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Z", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "info", "V", "(FLandroidx/compose/foundation/pager/PagerLayoutInfo;)V", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/foundation/pager/PagerLayoutInfo;)V", "page", "pageOffsetFraction", "Y", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/ScrollScope;", "targetPage", "k0", "(Landroidx/compose/foundation/gestures/ScrollScope;I)V", "offsetFraction", "forceRemeasure", "i0", "(IFZ)V", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "l", "(IFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "visibleItemsStayedTheSame", C13832nb.f102296q, "(Landroidx/compose/foundation/pager/PagerMeasureResult;Z)V", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "itemProvider", "U", "(Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;I)I", "Landroidx/compose/ui/geometry/Offset;", "<set-?>", "Landroidx/compose/runtime/MutableState;", "R", "()J", "h0", "(J)V", "upDownDifference", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "animatedScrollScope", "Landroidx/compose/foundation/pager/PagerScrollPosition;", "c", "Landroidx/compose/foundation/pager/PagerScrollPosition;", "scrollPosition", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "x", "()I", "firstVisiblePage", "y", "firstVisiblePageOffset", "", "f", "J", "maxScrollOffset", "g", "minScrollOffset", "h", "F", "accumulator", "i", "previousPassDelta", "j", "Landroidx/compose/foundation/gestures/ScrollableState;", "scrollableState", CampaignEx.JSON_KEY_AD_K, "getLayoutWithMeasurement$foundation_release", "layoutWithMeasurement", "layoutWithoutMeasurement", "m", "Z", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "o", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "currentPrefetchHandle", "wasPrefetchingForward", "Landroidx/compose/runtime/MutableState;", "pagerLayoutInfoState", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "w", "()Landroidx/compose/ui/unit/Density;", "c0", "(Landroidx/compose/ui/unit/Density;)V", "density", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "s", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "z", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "internalInteractionSource", "t", "Landroidx/compose/runtime/MutableIntState;", "M", "e0", "(I)V", "programmaticScrollTargetPage", "u", "P", "g0", "settledPageState", "v", "Landroidx/compose/runtime/State;", "getSettledPage", "settledPage", "Q", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "L", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/ui/layout/Remeasurement;", "A", "N", "()Landroidx/compose/ui/layout/Remeasurement;", "f0", "(Landroidx/compose/ui/layout/Remeasurement;)V", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "B", "Landroidx/compose/ui/layout/RemeasurementModifier;", "O", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/ui/unit/Constraints;", "C", "getPremeasureConstraints-msEJaDk$foundation_release", "d0", "premeasureConstraints", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "D", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "pinnedPages", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "E", "()Landroidx/compose/runtime/MutableState;", "placementScopeInvalidator", "measurementScopeInvalidator", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "b0", "canScrollForward", "H", "a0", "canScrollBackward", "isLastScrollForwardState", "isLastScrollBackwardState", "pageCount", "()Landroidx/compose/foundation/pager/PagerLayoutInfo;", "layoutInfo", "pageSpacing", "pageSize", "pageSizeWithSpacing", "K", "()F", "positionThresholdFraction", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/pager/PagerState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "lastScrolledForward", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class PagerState implements ScrollableState {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableState remeasurement;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final RemeasurementModifier remeasurementModifier;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private long premeasureConstraints;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final LazyLayoutPinnedItemList pinnedPages;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final MutableState placementScopeInvalidator;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final MutableState measurementScopeInvalidator;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final MutableState canScrollForward;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final MutableState canScrollBackward;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final MutableState isLastScrollForwardState;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final MutableState isLastScrollBackwardState;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableState upDownDifference;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LazyLayoutAnimateScrollScope animatedScrollScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PagerScrollPosition scrollPosition;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int firstVisiblePage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int firstVisiblePageOffset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long maxScrollOffset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long minScrollOffset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ScrollableState scrollableState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int layoutWithMeasurement;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int layoutWithoutMeasurement;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean prefetchingEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int indexToPrefetch;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean wasPrefetchingForward;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private MutableState pagerLayoutInfoState;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Density density;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final MutableInteractionSource internalInteractionSource;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final MutableIntState programmaticScrollTargetPage;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableIntState settledPageState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final State settledPage;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final State targetPage;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final LazyLayoutPrefetchState prefetchState;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final AwaitFirstLayoutModifier awaitLayoutModifier;

    public PagerState(int i3, float f3) {
        this(i3, f3, null);
    }

    public PagerState(int i3, float f3, PrefetchScheduler prefetchScheduler) {
        double d3 = f3;
        if (-0.5d > d3 || d3 > 0.5d) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f3 + " is not within the range -0.5 to 0.5").toString());
        }
        this.upDownDifference = SnapshotStateKt__SnapshotStateKt.m15856e(Offset.m17453d(Offset.INSTANCE.m17474c()), null, 2, null);
        this.animatedScrollScope = PagerLazyAnimateScrollScopeKt.m6678a(this);
        PagerScrollPosition pagerScrollPosition = new PagerScrollPosition(i3, f3, this);
        this.scrollPosition = pagerScrollPosition;
        this.firstVisiblePage = i3;
        this.maxScrollOffset = Long.MAX_VALUE;
        this.scrollableState = ScrollableStateKt.m4760a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.pager.PagerState$scrollableState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Float m6780b(float f4) {
                return Float.valueOf(this.f9365g.m6726W(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m6780b(((Number) obj).floatValue());
            }
        });
        this.prefetchingEnabled = true;
        this.indexToPrefetch = -1;
        this.pagerLayoutInfoState = SnapshotStateKt.m15826i(PagerStateKt.m6793k(), SnapshotStateKt.m15828k());
        this.density = PagerStateKt.f9370c;
        this.internalInteractionSource = InteractionSourceKt.m4968a();
        this.programmaticScrollTargetPage = SnapshotIntStateKt.m15798a(-1);
        this.settledPageState = SnapshotIntStateKt.m15798a(i3);
        this.settledPage = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Integer>() { // from class: androidx.compose.foundation.pager.PagerState$settledPage$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(this.f9366g.mo4232b() ? this.f9366g.m6722P() : this.f9366g.m6772u());
            }
        });
        this.targetPage = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Integer>() { // from class: androidx.compose.foundation.pager.PagerState$targetPage$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                int iM6772u;
                if (!this.f9367g.mo4232b()) {
                    iM6772u = this.f9367g.m6772u();
                } else if (this.f9367g.m6721M() != -1) {
                    iM6772u = this.f9367g.m6721M();
                } else if (Math.abs(this.f9367g.m6773v()) >= Math.abs(this.f9367g.m6755K())) {
                    iM6772u = this.f9367g.m6746A() ? this.f9367g.getFirstVisiblePage() + 1 : this.f9367g.getFirstVisiblePage();
                } else {
                    iM6772u = this.f9367g.m6772u();
                }
                return Integer.valueOf(this.f9367g.m6745r(iM6772u));
            }
        });
        this.prefetchState = new LazyLayoutPrefetchState(prefetchScheduler, null, 2, null);
        this.beyondBoundsInfo = new LazyLayoutBeyondBoundsInfo();
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.remeasurement = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.pager.PagerState$remeasurementModifier$1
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
                this.f9352b.m6733f0(remeasurement);
            }

            @Override // androidx.compose.p005ui.Modifier
            /* JADX INFO: renamed from: j0 */
            public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
                return AbstractC1435a.m16988a(this, modifier);
            }
        };
        this.premeasureConstraints = ConstraintsKt.m23531b(0, 0, 0, 0, 15, null);
        this.pinnedPages = new LazyLayoutPinnedItemList();
        pagerScrollPosition.getNearestRangeState();
        this.placementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        this.measurementScopeInvalidator = ObservableScopeInvalidator.m6361c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.canScrollBackward = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.isLastScrollForwardState = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.isLastScrollBackwardState = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final int m6721M() {
        return this.programmaticScrollTargetPage.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final int m6722P() {
        return this.settledPageState.getIntValue();
    }

    /* JADX INFO: renamed from: S */
    private final boolean m6723S(float scrollDelta) {
        if (m6747B().getOrientation() != Orientation.Vertical ? Math.signum(scrollDelta) != Math.signum(-Offset.m17462m(m6760R())) : Math.signum(scrollDelta) != Math.signum(-Offset.m17463n(m6760R()))) {
            if (!m6724T()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    private final boolean m6724T() {
        return ((int) Offset.m17462m(m6760R())) == 0 && ((int) Offset.m17463n(m6760R())) == 0;
    }

    /* JADX INFO: renamed from: V */
    private final void m6725V(float delta, PagerLayoutInfo info) {
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle2;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle3;
        if (this.prefetchingEnabled && !info.getVisiblePagesInfo().isEmpty()) {
            boolean z2 = delta > 0.0f;
            int index = z2 ? ((PageInfo) CollectionsKt.m151093G0(info.getVisiblePagesInfo())).getIndex() + info.getBeyondViewportPageCount() + 1 : (((PageInfo) CollectionsKt.m151148u0(info.getVisiblePagesInfo())).getIndex() - info.getBeyondViewportPageCount()) - 1;
            if (index < 0 || index >= mo6622E()) {
                return;
            }
            if (index != this.indexToPrefetch) {
                if (this.wasPrefetchingForward != z2 && (prefetchHandle3 = this.currentPrefetchHandle) != null) {
                    prefetchHandle3.cancel();
                }
                this.wasPrefetchingForward = z2;
                this.indexToPrefetch = index;
                this.currentPrefetchHandle = this.prefetchState.m6309e(index, this.premeasureConstraints);
            }
            if (z2) {
                if ((((PageInfo) CollectionsKt.m151093G0(info.getVisiblePagesInfo())).getOffset() + (info.getPageSize() + info.getPageSpacing())) - info.getViewportEndOffset() >= delta || (prefetchHandle2 = this.currentPrefetchHandle) == null) {
                    return;
                }
                prefetchHandle2.mo6116a();
                return;
            }
            if (info.getViewportStartOffset() - ((PageInfo) CollectionsKt.m151148u0(info.getVisiblePagesInfo())).getOffset() >= (-delta) || (prefetchHandle = this.currentPrefetchHandle) == null) {
                return;
            }
            prefetchHandle.mo6116a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final float m6726W(float delta) {
        long jM6717a = PagerScrollPositionKt.m6717a(this);
        float f3 = this.accumulator + delta;
        long jF = MathKt.m151833f(f3);
        this.accumulator = f3 - jF;
        if (Math.abs(delta) < 1.0E-4f) {
            return delta;
        }
        long j3 = jF + jM6717a;
        long jO = RangesKt.m151914o(j3, this.minScrollOffset, this.maxScrollOffset);
        boolean z2 = j3 != jO;
        long j4 = jO - jM6717a;
        float f4 = j4;
        this.previousPassDelta = f4;
        if (Math.abs(j4) != 0) {
            this.isLastScrollForwardState.setValue(Boolean.valueOf(f4 > 0.0f));
            this.isLastScrollBackwardState.setValue(Boolean.valueOf(f4 < 0.0f));
        }
        PagerMeasureResult pagerMeasureResult = (PagerMeasureResult) this.pagerLayoutInfoState.getValue();
        int i3 = (int) j4;
        if (pagerMeasureResult.m6705l(-i3)) {
            m6769n(pagerMeasureResult, true);
            ObservableScopeInvalidator.m6364f(this.placementScopeInvalidator);
            this.layoutWithoutMeasurement++;
        } else {
            this.scrollPosition.m6709a(i3);
            Remeasurement remeasurementM6757N = m6757N();
            if (remeasurementM6757N != null) {
                remeasurementM6757N.mo19823f();
            }
            this.layoutWithMeasurement++;
        }
        return (z2 ? Long.valueOf(j4) : Float.valueOf(delta)).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: X */
    static /* synthetic */ Object m6727X(PagerState pagerState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        PagerState$scroll$1 pagerState$scroll$1;
        if (continuation instanceof PagerState$scroll$1) {
            pagerState$scroll$1 = (PagerState$scroll$1) continuation;
            int i3 = pagerState$scroll$1.f9360q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pagerState$scroll$1.f9360q = i3 - Integer.MIN_VALUE;
            } else {
                pagerState$scroll$1 = new PagerState$scroll$1(pagerState, continuation);
            }
        } else {
            pagerState$scroll$1 = new PagerState$scroll$1(pagerState, continuation);
        }
        Object obj = pagerState$scroll$1.f9358o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pagerState$scroll$1.f9360q;
        if (i4 != 0) {
            if (i4 == 1) {
                function2 = (Function2) pagerState$scroll$1.f9357n;
                mutatePriority = (MutatePriority) pagerState$scroll$1.f9356m;
                pagerState = (PagerState) pagerState$scroll$1.f9355l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pagerState = (PagerState) pagerState$scroll$1.f9355l;
                ResultKt.m150695b(obj);
            }
            pagerState.m6731e0(-1);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        pagerState$scroll$1.f9355l = pagerState;
        pagerState$scroll$1.f9356m = mutatePriority;
        pagerState$scroll$1.f9357n = function2;
        pagerState$scroll$1.f9360q = 1;
        if (pagerState.m6743p(pagerState$scroll$1) == objF) {
            return objF;
        }
        if (!pagerState.mo4232b()) {
            pagerState.m6735g0(pagerState.m6772u());
        }
        ScrollableState scrollableState = pagerState.scrollableState;
        pagerState$scroll$1.f9355l = pagerState;
        pagerState$scroll$1.f9356m = null;
        pagerState$scroll$1.f9357n = null;
        pagerState$scroll$1.f9360q = 2;
        if (scrollableState.mo4235e(mutatePriority, function2, pagerState$scroll$1) == objF) {
            return objF;
        }
        pagerState.m6731e0(-1);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ Object m6728Z(PagerState pagerState, int i3, float f3, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i4 & 2) != 0) {
            f3 = 0.0f;
        }
        return pagerState.m6762Y(i3, f3, continuation);
    }

    /* JADX INFO: renamed from: a0 */
    private final void m6729a0(boolean z2) {
        this.canScrollBackward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: b0 */
    private final void m6730b0(boolean z2) {
        this.canScrollForward.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: e0 */
    private final void m6731e0(int i3) {
        this.programmaticScrollTargetPage.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final void m6733f0(Remeasurement remeasurement) {
        this.remeasurement.setValue(remeasurement);
    }

    /* JADX INFO: renamed from: g0 */
    private final void m6735g0(int i3) {
        this.settledPageState.mo15326a(i3);
    }

    /* JADX INFO: renamed from: j0 */
    private final void m6739j0(PagerMeasureResult result) {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            if (Math.abs(this.previousPassDelta) > 0.5f && this.prefetchingEnabled && m6723S(this.previousPassDelta)) {
                m6725V(this.previousPassDelta, result);
            }
            Unit unit = Unit.f175455a;
        } finally {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m6741m(PagerState pagerState, int i3, float f3, AnimationSpec animationSpec, Continuation continuation, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i4 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i4 & 4) != 0) {
            animationSpec = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
        }
        return pagerState.m6768l(i3, f3, animationSpec, continuation);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m6742o(PagerState pagerState, PagerMeasureResult pagerMeasureResult, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        pagerState.m6769n(pagerMeasureResult, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final Object m6743p(Continuation continuation) {
        Object objM6113a = this.awaitLayoutModifier.m6113a(continuation);
        return objM6113a == IntrinsicsKt.m151432f() ? objM6113a : Unit.f175455a;
    }

    /* JADX INFO: renamed from: q */
    private final void m6744q(PagerLayoutInfo info) {
        if (this.indexToPrefetch == -1 || info.getVisiblePagesInfo().isEmpty()) {
            return;
        }
        if (this.indexToPrefetch != (this.wasPrefetchingForward ? ((PageInfo) CollectionsKt.m151093G0(info.getVisiblePagesInfo())).getIndex() + info.getBeyondViewportPageCount() + 1 : (((PageInfo) CollectionsKt.m151148u0(info.getVisiblePagesInfo())).getIndex() - info.getBeyondViewportPageCount()) - 1)) {
            this.indexToPrefetch = -1;
            LazyLayoutPrefetchState.PrefetchHandle prefetchHandle = this.currentPrefetchHandle;
            if (prefetchHandle != null) {
                prefetchHandle.cancel();
            }
            this.currentPrefetchHandle = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final int m6745r(int i3) {
        if (mo6622E() > 0) {
            return RangesKt.m151912m(i3, 0, mo6622E() - 1);
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public boolean m6746A() {
        return ((Boolean) this.isLastScrollForwardState.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: B */
    public final PagerLayoutInfo m6747B() {
        return (PagerLayoutInfo) this.pagerLayoutInfoState.getValue();
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final MutableState getMeasurementScopeInvalidator() {
        return this.measurementScopeInvalidator;
    }

    /* JADX INFO: renamed from: D */
    public final IntRange m6749D() {
        return (IntRange) this.scrollPosition.getNearestRangeState().getValue();
    }

    /* JADX INFO: renamed from: E */
    public abstract int mo6622E();

    /* JADX INFO: renamed from: F */
    public final int m6750F() {
        return ((PagerMeasureResult) this.pagerLayoutInfoState.getValue()).getPageSize();
    }

    /* JADX INFO: renamed from: G */
    public final int m6751G() {
        return m6750F() + m6752H();
    }

    /* JADX INFO: renamed from: H */
    public final int m6752H() {
        return ((PagerMeasureResult) this.pagerLayoutInfoState.getValue()).getPageSpacing();
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final LazyLayoutPinnedItemList getPinnedPages() {
        return this.pinnedPages;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final MutableState getPlacementScopeInvalidator() {
        return this.placementScopeInvalidator;
    }

    /* JADX INFO: renamed from: K */
    public final float m6755K() {
        return Math.min(this.density.mo4383D1(PagerStateKt.m6792j()), m6750F() / 2.0f) / m6750F();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final LazyLayoutPrefetchState getPrefetchState() {
        return this.prefetchState;
    }

    /* JADX INFO: renamed from: N */
    public final Remeasurement m6757N() {
        return (Remeasurement) this.remeasurement.getValue();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* JADX INFO: renamed from: Q */
    public final int m6759Q() {
        return ((Number) this.targetPage.getValue()).intValue();
    }

    /* JADX INFO: renamed from: R */
    public final long m6760R() {
        return ((Offset) this.upDownDifference.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: U */
    public final int m6761U(PagerLazyLayoutItemProvider itemProvider, int currentPage) {
        return this.scrollPosition.m6713e(itemProvider, currentPage);
    }

    /* JADX INFO: renamed from: Y */
    public final Object m6762Y(int i3, float f3, Continuation continuation) {
        Object objM4880c = AbstractC0651d.m4880c(this, null, new PagerState$scrollToPage$2(this, f3, i3, null), continuation, 1, null);
        return objM4880c == IntrinsicsKt.m151432f() ? objM4880c : Unit.f175455a;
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
    public final boolean mo4233c() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m6763c0(Density density) {
        this.density = density;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: d */
    public final boolean mo4234d() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m6764d0(long j3) {
        this.premeasureConstraints = j3;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: e */
    public Object mo4235e(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return m6727X(this, mutatePriority, function2, continuation);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m6765h0(long j3) {
        this.upDownDifference.setValue(Offset.m17453d(j3));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m6766i0(int page, float offsetFraction, boolean forceRemeasure) {
        this.scrollPosition.m6714f(page, offsetFraction);
        if (!forceRemeasure) {
            ObservableScopeInvalidator.m6364f(this.measurementScopeInvalidator);
            return;
        }
        Remeasurement remeasurementM6757N = m6757N();
        if (remeasurementM6757N != null) {
            remeasurementM6757N.mo19823f();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m6767k0(ScrollScope scrollScope, int i3) {
        m6731e0(m6745r(i3));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: l */
    public final Object m6768l(int i3, float f3, AnimationSpec animationSpec, Continuation continuation) {
        PagerState$animateScrollToPage$1 pagerState$animateScrollToPage$1;
        final PagerState pagerState;
        if (continuation instanceof PagerState$animateScrollToPage$1) {
            pagerState$animateScrollToPage$1 = (PagerState$animateScrollToPage$1) continuation;
            int i4 = pagerState$animateScrollToPage$1.f9350r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pagerState$animateScrollToPage$1.f9350r = i4 - Integer.MIN_VALUE;
            } else {
                pagerState$animateScrollToPage$1 = new PagerState$animateScrollToPage$1(this, continuation);
            }
        } else {
            pagerState$animateScrollToPage$1 = new PagerState$animateScrollToPage$1(this, continuation);
        }
        PagerState$animateScrollToPage$1 pagerState$animateScrollToPage$2 = pagerState$animateScrollToPage$1;
        Object obj = pagerState$animateScrollToPage$2.f9348p;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = pagerState$animateScrollToPage$2.f9350r;
        if (i5 != 0) {
            if (i5 == 1) {
                f3 = pagerState$animateScrollToPage$2.f9347o;
                i3 = pagerState$animateScrollToPage$2.f9346n;
                animationSpec = (AnimationSpec) pagerState$animateScrollToPage$2.f9345m;
                pagerState = (PagerState) pagerState$animateScrollToPage$2.f9344l;
                ResultKt.m150695b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        if ((i3 == m6772u() && m6773v() == f3) || mo6622E() == 0) {
            return Unit.f175455a;
        }
        pagerState$animateScrollToPage$2.f9344l = this;
        pagerState$animateScrollToPage$2.f9345m = animationSpec;
        pagerState$animateScrollToPage$2.f9346n = i3;
        pagerState$animateScrollToPage$2.f9347o = f3;
        pagerState$animateScrollToPage$2.f9350r = 1;
        if (m6743p(pagerState$animateScrollToPage$2) == objF) {
            return objF;
        }
        pagerState = this;
        AnimationSpec animationSpec2 = animationSpec;
        double d3 = f3;
        if (-0.5d > d3 || d3 > 0.5d) {
            throw new IllegalArgumentException(("pageOffsetFraction " + f3 + " is not within the range -0.5 to 0.5").toString());
        }
        int iM6745r = pagerState.m6745r(i3);
        float fM6751G = f3 * pagerState.m6751G();
        LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope = pagerState.animatedScrollScope;
        Function2<ScrollScope, Integer, Unit> function2 = new Function2<ScrollScope, Integer, Unit>() { // from class: androidx.compose.foundation.pager.PagerState$animateScrollToPage$3
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m6778b(ScrollScope scrollScope, int i6) {
                this.f9351g.m6767k0(scrollScope, i6);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                m6778b((ScrollScope) obj2, ((Number) obj3).intValue());
                return Unit.f175455a;
            }
        };
        pagerState$animateScrollToPage$2.f9344l = null;
        pagerState$animateScrollToPage$2.f9345m = null;
        pagerState$animateScrollToPage$2.f9350r = 2;
        if (PagerStateKt.m6787e(lazyLayoutAnimateScrollScope, iM6745r, fM6751G, animationSpec2, function2, pagerState$animateScrollToPage$2) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    public final void m6769n(PagerMeasureResult result, boolean visibleItemsStayedTheSame) {
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m6715j(result.getCurrentPageOffsetFraction());
        } else {
            this.scrollPosition.m6716k(result);
            m6744q(result);
        }
        this.pagerLayoutInfoState.setValue(result);
        m6730b0(result.getCanScrollForward());
        m6729a0(result.m6699d());
        MeasuredPage measuredPageM6703j = result.getFirstVisiblePage();
        if (measuredPageM6703j != null) {
            this.firstVisiblePage = measuredPageM6703j.getIndex();
        }
        this.firstVisiblePageOffset = result.getFirstVisiblePageScrollOffset();
        m6739j0(result);
        this.maxScrollOffset = PagerStateKt.m6790h(result, mo6622E());
        this.minScrollOffset = PagerStateKt.m6791i(result, mo6622E());
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final AwaitFirstLayoutModifier getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final LazyLayoutBeyondBoundsInfo getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    /* JADX INFO: renamed from: u */
    public final int m6772u() {
        return this.scrollPosition.m6710b();
    }

    /* JADX INFO: renamed from: v */
    public final float m6773v() {
        return this.scrollPosition.m6711c();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Density getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getFirstVisiblePage() {
        return this.firstVisiblePage;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getFirstVisiblePageOffset() {
        return this.firstVisiblePageOffset;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final MutableInteractionSource getInternalInteractionSource() {
        return this.internalInteractionSource;
    }
}
