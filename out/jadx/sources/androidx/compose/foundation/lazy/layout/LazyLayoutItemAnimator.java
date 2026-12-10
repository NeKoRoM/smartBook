package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.DrawModifierNodeKt;
import androidx.compose.p005ui.node.ModifierNodeElement;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003XYZB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0012\b\u0002\u0010\u000e\u001a\f0\rR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000b*\u00020\u00152\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0089\u0001\u0010+\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u0005J\u001f\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u000b¢\u0006\u0004\b0\u00101R*\u00105\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\rR\b\u0012\u0004\u0012\u00028\u00000\u0000028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010?R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020/0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010?R\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0017\u0010P\u001a\u00020M8\u0006¢\u0006\f\n\u0004\b\u000f\u0010N\u001a\u0004\bJ\u0010OR\u0018\u0010R\u001a\u00020\u0011*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010QR\u0018\u0010\f\u001a\u00020\u000b*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010SR\u0018\u0010T\u001a\u00020\u000b*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010SR\u0017\u0010W\u001a\u00020U8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bG\u0010V\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", C14170v8.h.f104159W, "", C13832nb.f102296q, "(Ljava/lang/Object;)V", "item", "", "mainAxisOffset", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "itemInfo", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;ILandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;)V", "", "isMovingAway", TtmlNode.TAG_P, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Z)V", "", "r", "([ILandroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "consumedScroll", "layoutWidth", "layoutHeight", "", "positionedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "itemProvider", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "m", "(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;ZZIZIILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;)V", "o", "placeableIndex", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "e", "(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "Landroidx/collection/MutableScatterMap;", "a", "Landroidx/collection/MutableScatterMap;", "keyToItemInfoMap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "c", "I", "firstVisibleIndex", "Landroidx/collection/MutableScatterSet;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/collection/MutableScatterSet;", "movingAwayKeys", "Ljava/util/List;", "movingInFromStartBound", "f", "movingInFromEndBound", "g", "movingAwayToStartBound", "h", "movingAwayToEndBound", "i", "disappearingItems", "Landroidx/compose/ui/node/DrawModifierNode;", "j", "Landroidx/compose/ui/node/DrawModifierNode;", "displayingNode", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)Z", "hasAnimations", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "crossAxisOffset", "Landroidx/compose/ui/unit/IntSize;", "()J", "minSizeToFitDisappearingItems", "DisplayingDisappearingItemsElement", "DisplayingDisappearingItemsNode", "ItemInfo", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyLayoutItemAnimator<T extends LazyLayoutMeasuredItem> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private LazyLayoutKeyIndexMap keyIndexMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int firstVisibleIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private DrawModifierNode displayingNode;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableScatterMap keyToItemInfoMap = ScatterMapKt.m2608d();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableScatterSet movingAwayKeys = ScatterSetKt.m2622a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List movingInFromStartBound = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List movingInFromEndBound = new ArrayList();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List movingAwayToStartBound = new ArrayList();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List movingAwayToEndBound = new ArrayList();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List disappearingItems = new ArrayList();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Modifier modifier = new DisplayingDisappearingItemsElement(this);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "c", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "node", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final /* data */ class DisplayingDisappearingItemsElement extends ModifierNodeElement<DisplayingDisappearingItemsNode> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final LazyLayoutItemAnimator animator;

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DisplayingDisappearingItemsNode getNode() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo2837b(DisplayingDisappearingItemsNode node) {
            node.m6228r2(this.animator);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsElement) && Intrinsics.m151739e(this.animator, ((DisplayingDisappearingItemsElement) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "b2", "()V", "c2", "r2", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", TtmlNode.TAG_P, "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private static final /* data */ class DisplayingDisappearingItemsNode extends Modifier.Node implements DrawModifierNode {

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        private LazyLayoutItemAnimator animator;

        public DisplayingDisappearingItemsNode(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        @Override // androidx.compose.ui.Modifier.Node
        /* JADX INFO: renamed from: b2 */
        public void mo2914b2() {
            this.animator.displayingNode = this;
        }

        @Override // androidx.compose.ui.Modifier.Node
        /* JADX INFO: renamed from: c2 */
        public void mo2965c2() {
            this.animator.m6225o();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsNode) && Intrinsics.m151739e(this.animator, ((DisplayingDisappearingItemsNode) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        /* JADX INFO: renamed from: r2 */
        public final void m6228r2(LazyLayoutItemAnimator animator) {
            if (Intrinsics.m151739e(this.animator, animator) || !getNode().getIsAttached()) {
                return;
            }
            this.animator.m6225o();
            animator.displayingNode = this;
            this.animator = animator;
        }

        @Override // androidx.compose.p005ui.node.DrawModifierNode
        /* JADX INFO: renamed from: t */
        public void mo2969t(ContentDrawScope contentDrawScope) {
            List list = this.animator.disappearingItems;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) list.get(i3);
                GraphicsLayer layer = lazyLayoutItemAnimation.getLayer();
                if (layer != null) {
                    float fM23601h = IntOffset.m23601h(lazyLayoutItemAnimation.getFinalOffset());
                    float fM23602i = IntOffset.m23602i(lazyLayoutItemAnimation.getFinalOffset());
                    float fM23601h2 = fM23601h - IntOffset.m23601h(layer.getTopLeft());
                    float fM23602i2 = fM23602i - IntOffset.m23602i(layer.getTopLeft());
                    contentDrawScope.getDrawContext().getTransform().mo18450b(fM23601h2, fM23602i2);
                    try {
                        GraphicsLayerKt.m18643a(contentDrawScope, layer);
                        contentDrawScope.getDrawContext().getTransform().mo18450b(-fM23601h2, -fM23602i2);
                    } catch (Throwable th) {
                        contentDrawScope.getDrawContext().getTransform().mo18450b(-fM23601h2, -fM23602i2);
                        throw th;
                    }
                }
            }
            contentDrawScope.mo18457J0();
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }

        @Override // androidx.compose.p005ui.node.DrawModifierNode
        /* JADX INFO: renamed from: w0 */
        public /* synthetic */ void mo2973w0() {
            AbstractC1640a.m20754a(this);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR4\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R*\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b*\u0010 R$\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b&\u0010 R\u0014\u0010.\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "positionedItem", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "", "layoutMinOffset", "layoutMaxOffset", "crossAxisOffset", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;III)V", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "<set-?>", "a", "[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "()[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "animations", "Landroidx/compose/ui/unit/Constraints;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/Constraints;", "()Landroidx/compose/ui/unit/Constraints;", "setConstraints-_Sx5XlM", "(Landroidx/compose/ui/unit/Constraints;)V", "constraints", "c", "I", "()I", "setCrossAxisOffset", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "lane", "e", "g", "j", TtmlNode.TAG_SPAN, "f", "", "h", "()Z", "isRunningPlacement", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class ItemInfo {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Constraints constraints;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int crossAxisOffset;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int lane;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int layoutMinOffset;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int layoutMaxOffset;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private LazyLayoutItemAnimation[] animations = LazyLayoutItemAnimatorKt.f8676a;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int span = 1;

        public ItemInfo() {
        }

        /* JADX INFO: renamed from: h */
        private final boolean m6229h() {
            for (LazyLayoutItemAnimation lazyLayoutItemAnimation : this.animations) {
                if (lazyLayoutItemAnimation != null && lazyLayoutItemAnimation.getIsRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ void m6230l(ItemInfo itemInfo, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 32) != 0) {
                i5 = LazyLayoutItemAnimator.this.m6212f(lazyLayoutMeasuredItem);
            }
            itemInfo.m6240k(lazyLayoutMeasuredItem, coroutineScope, graphicsContext, i3, i4, i5);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LazyLayoutItemAnimation[] getAnimations() {
            return this.animations;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Constraints getConstraints() {
            return this.constraints;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getLane() {
            return this.lane;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getSpan() {
            return this.span;
        }

        /* JADX INFO: renamed from: i */
        public final void m6238i(int i3) {
            this.lane = i3;
        }

        /* JADX INFO: renamed from: j */
        public final void m6239j(int i3) {
            this.span = i3;
        }

        /* JADX INFO: renamed from: k */
        public final void m6240k(LazyLayoutMeasuredItem positionedItem, CoroutineScope coroutineScope, GraphicsContext graphicsContext, int layoutMinOffset, int layoutMaxOffset, int crossAxisOffset) {
            if (!m6229h()) {
                this.layoutMinOffset = layoutMinOffset;
                this.layoutMaxOffset = layoutMaxOffset;
            }
            int length = this.animations.length;
            for (int iMo5806b = positionedItem.mo5806b(); iMo5806b < length; iMo5806b++) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation = this.animations[iMo5806b];
                if (lazyLayoutItemAnimation != null) {
                    lazyLayoutItemAnimation.m6202y();
                }
            }
            if (this.animations.length != positionedItem.mo5806b()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.animations, positionedItem.mo5806b());
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
                this.animations = (LazyLayoutItemAnimation[]) objArrCopyOf;
            }
            this.constraints = Constraints.m23507a(positionedItem.getConstraints());
            this.crossAxisOffset = crossAxisOffset;
            this.lane = positionedItem.getLane();
            this.span = positionedItem.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_SPAN java.lang.String();
            int iMo5806b2 = positionedItem.mo5806b();
            final LazyLayoutItemAnimator lazyLayoutItemAnimator = LazyLayoutItemAnimator.this;
            for (int i3 = 0; i3 < iMo5806b2; i3++) {
                LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNodeM6243c = LazyLayoutItemAnimatorKt.m6243c(positionedItem.mo5815l(i3));
                if (lazyLayoutAnimationSpecsNodeM6243c == null) {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.animations[i3];
                    if (lazyLayoutItemAnimation2 != null) {
                        lazyLayoutItemAnimation2.m6202y();
                    }
                    this.animations[i3] = null;
                } else {
                    LazyLayoutItemAnimation lazyLayoutItemAnimation3 = this.animations[i3];
                    if (lazyLayoutItemAnimation3 == null) {
                        lazyLayoutItemAnimation3 = new LazyLayoutItemAnimation(coroutineScope, graphicsContext, new Function0<Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168127invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168127invoke() {
                                DrawModifierNode drawModifierNode = lazyLayoutItemAnimator.displayingNode;
                                if (drawModifierNode != null) {
                                    DrawModifierNodeKt.m20034a(drawModifierNode);
                                }
                            }
                        });
                        this.animations[i3] = lazyLayoutItemAnimation3;
                    }
                    lazyLayoutItemAnimation3.m6182C(lazyLayoutAnimationSpecsNodeM6243c.getFadeInSpec());
                    lazyLayoutItemAnimation3.m6186I(lazyLayoutAnimationSpecsNodeM6243c.getPlacementSpec());
                    lazyLayoutItemAnimation3.m6183D(lazyLayoutAnimationSpecsNodeM6243c.getFadeOutSpec());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final int m6212f(LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        long jMo5816m = lazyLayoutMeasuredItem.mo5816m(0);
        return !lazyLayoutMeasuredItem.getIsVertical() ? IntOffset.m23602i(jMo5816m) : IntOffset.m23601h(jMo5816m);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m6213g(LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        int iMo5806b = lazyLayoutMeasuredItem.mo5806b();
        for (int i3 = 0; i3 < iMo5806b; i3++) {
            if (LazyLayoutItemAnimatorKt.m6243c(lazyLayoutMeasuredItem.mo5815l(i3)) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private final int m6214h(LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        long jMo5816m = lazyLayoutMeasuredItem.mo5816m(0);
        return lazyLayoutMeasuredItem.getIsVertical() ? IntOffset.m23602i(jMo5816m) : IntOffset.m23601h(jMo5816m);
    }

    /* JADX INFO: renamed from: k */
    private final void m6215k(LazyLayoutMeasuredItem item, int mainAxisOffset, ItemInfo itemInfo) {
        int i3 = 0;
        long jMo5816m = item.mo5816m(0);
        long jM23598e = item.getIsVertical() ? IntOffset.m23598e(jMo5816m, 0, mainAxisOffset, 1, null) : IntOffset.m23598e(jMo5816m, mainAxisOffset, 0, 2, null);
        LazyLayoutItemAnimation[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i4 = 0;
        while (i3 < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i3];
            int i5 = i4 + 1;
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.m6187J(IntOffset.m23605l(jM23598e, IntOffset.m23604k(item.mo5816m(i4), jMo5816m)));
            }
            i3++;
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ void m6216l(LazyLayoutItemAnimator lazyLayoutItemAnimator, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, int i3, ItemInfo itemInfo, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            Object objM2595d = lazyLayoutItemAnimator.keyToItemInfoMap.m2595d(lazyLayoutMeasuredItem.getCom.ironsource.v8.h.W java.lang.String());
            Intrinsics.m151741g(objM2595d);
            itemInfo = (ItemInfo) objM2595d;
        }
        lazyLayoutItemAnimator.m6215k(lazyLayoutMeasuredItem, i3, itemInfo);
    }

    /* JADX INFO: renamed from: n */
    private final void m6217n(Object key) {
        LazyLayoutItemAnimation[] animations;
        ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.m2514r(key);
        if (itemInfo == null || (animations = itemInfo.getAnimations()) == null) {
            return;
        }
        for (LazyLayoutItemAnimation lazyLayoutItemAnimation : animations) {
            if (lazyLayoutItemAnimation != null) {
                lazyLayoutItemAnimation.m6202y();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m6218p(LazyLayoutMeasuredItem item, boolean isMovingAway) {
        Object objM2595d = this.keyToItemInfoMap.m2595d(item.getCom.ironsource.v8.h.W java.lang.String());
        Intrinsics.m151741g(objM2595d);
        LazyLayoutItemAnimation[] animations = ((ItemInfo) objM2595d).getAnimations();
        int length = animations.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = animations[i3];
            int i5 = i4 + 1;
            if (lazyLayoutItemAnimation != null) {
                long jMo5816m = item.mo5816m(i4);
                long rawOffset = lazyLayoutItemAnimation.getRawOffset();
                if (!IntOffset.m23600g(rawOffset, LazyLayoutItemAnimation.INSTANCE.m6203a()) && !IntOffset.m23600g(rawOffset, jMo5816m)) {
                    lazyLayoutItemAnimation.m6190m(IntOffset.m23604k(jMo5816m, rawOffset), isMovingAway);
                }
                lazyLayoutItemAnimation.m6187J(jMo5816m);
            }
            i3++;
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ void m6219q(LazyLayoutItemAnimator lazyLayoutItemAnimator, LazyLayoutMeasuredItem lazyLayoutMeasuredItem, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        lazyLayoutItemAnimator.m6218p(lazyLayoutMeasuredItem, z2);
    }

    /* JADX INFO: renamed from: r */
    private final int m6220r(int[] iArr, LazyLayoutMeasuredItem lazyLayoutMeasuredItem) {
        int iMo5817n = lazyLayoutMeasuredItem.getLane();
        int iMo5813i = lazyLayoutMeasuredItem.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_SPAN java.lang.String() + iMo5817n;
        int iMax = 0;
        while (iMo5817n < iMo5813i) {
            int iMo5814k = iArr[iMo5817n] + lazyLayoutMeasuredItem.getMainAxisSizeWithSpacings();
            iArr[iMo5817n] = iMo5814k;
            iMax = Math.max(iMax, iMo5814k);
            iMo5817n++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: e */
    public final LazyLayoutItemAnimation m6221e(Object key, int placeableIndex) {
        LazyLayoutItemAnimation[] animations;
        ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.m2595d(key);
        if (itemInfo == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    /* JADX INFO: renamed from: i */
    public final long m6222i() {
        long jM23641a = IntSize.INSTANCE.m23641a();
        List list = this.disappearingItems;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) list.get(i3);
            GraphicsLayer layer = lazyLayoutItemAnimation.getLayer();
            if (layer != null) {
                jM23641a = IntSizeKt.m23642a(Math.max(IntSize.m23637g(jM23641a), IntOffset.m23601h(lazyLayoutItemAnimation.getRawOffset()) + IntSize.m23637g(layer.getSize())), Math.max(IntSize.m23636f(jM23641a), IntOffset.m23602i(lazyLayoutItemAnimation.getRawOffset()) + IntSize.m23636f(layer.getSize())));
            }
        }
        return jM23641a;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    /* JADX INFO: renamed from: m */
    public final void m6224m(int consumedScroll, int layoutWidth, int layoutHeight, List positionedItems, LazyLayoutKeyIndexMap keyIndexMap, LazyLayoutMeasuredItemProvider itemProvider, boolean isVertical, boolean isLookingAhead, int laneCount, boolean hasLookaheadOccurred, int layoutMinOffset, int layoutMaxOffset, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        Object[] objArr;
        int i3;
        long[] jArr2;
        Object[] objArr2;
        int[] iArr3;
        int i4;
        LazyLayoutItemAnimation[] lazyLayoutItemAnimationArr;
        int i5;
        int i6;
        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap3;
        int i7;
        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap4;
        int i8;
        long[] jArr3;
        Object[] objArr3;
        int i9;
        List list = positionedItems;
        int i10 = laneCount;
        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap5 = this.keyIndexMap;
        this.keyIndexMap = keyIndexMap;
        int size = positionedItems.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                if (!this.keyToItemInfoMap.m2598g()) {
                    break;
                }
                m6225o();
                return;
            } else if (m6213g((LazyLayoutMeasuredItem) list.get(i11))) {
                break;
            } else {
                i11++;
            }
        }
        int i12 = this.firstVisibleIndex;
        LazyLayoutMeasuredItem lazyLayoutMeasuredItem = (LazyLayoutMeasuredItem) CollectionsKt.m151152w0(positionedItems);
        this.firstVisibleIndex = lazyLayoutMeasuredItem != null ? lazyLayoutMeasuredItem.getIndex() : 0;
        long jM23610a = isVertical ? IntOffsetKt.m23610a(0, consumedScroll) : IntOffsetKt.m23610a(consumedScroll, 0);
        boolean z2 = isLookingAhead || !hasLookaheadOccurred;
        MutableScatterMap mutableScatterMap = this.keyToItemInfoMap;
        Object[] objArr4 = mutableScatterMap.keys;
        long[] jArr4 = mutableScatterMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr4.length - 2;
        boolean z3 = z2;
        if (length >= 0) {
            int i13 = 0;
            while (true) {
                long j3 = jArr4[i13];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j3 & 255) < 128) {
                            this.movingAwayKeys.m2535i(objArr4[(i13 << 3) + i15]);
                        }
                        j3 >>= 8;
                        i15++;
                        objArr4 = objArr4;
                        jArr4 = jArr4;
                    }
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                    i9 = 1;
                    if (i14 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                    i9 = 1;
                }
                if (i13 == length) {
                    break;
                }
                i13 += i9;
                objArr4 = objArr3;
                jArr4 = jArr3;
            }
        }
        int size2 = positionedItems.size();
        int i16 = 0;
        while (i16 < size2) {
            LazyLayoutMeasuredItem lazyLayoutMeasuredItem2 = (LazyLayoutMeasuredItem) list.get(i16);
            this.movingAwayKeys.m2546y(lazyLayoutMeasuredItem2.getCom.ironsource.v8.h.W java.lang.String());
            if (m6213g(lazyLayoutMeasuredItem2)) {
                ItemInfo itemInfo = (ItemInfo) this.keyToItemInfoMap.m2595d(lazyLayoutMeasuredItem2.getCom.ironsource.v8.h.W java.lang.String());
                int iMo6264b = lazyLayoutKeyIndexMap5 != null ? lazyLayoutKeyIndexMap5.mo6264b(lazyLayoutMeasuredItem2.getCom.ironsource.v8.h.W java.lang.String()) : -1;
                boolean z4 = iMo6264b == -1 && lazyLayoutKeyIndexMap5 != null;
                if (itemInfo == null) {
                    ItemInfo itemInfo2 = new ItemInfo();
                    ItemInfo.m6230l(itemInfo2, lazyLayoutMeasuredItem2, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                    this.keyToItemInfoMap.m2516u(lazyLayoutMeasuredItem2.getCom.ironsource.v8.h.W java.lang.String(), itemInfo2);
                    if (lazyLayoutMeasuredItem2.getIndex() == iMo6264b || iMo6264b == -1) {
                        long jMo5816m = lazyLayoutMeasuredItem2.mo5816m(0);
                        m6215k(lazyLayoutMeasuredItem2, lazyLayoutMeasuredItem2.getIsVertical() ? IntOffset.m23602i(jMo5816m) : IntOffset.m23601h(jMo5816m), itemInfo2);
                        if (z4) {
                            LazyLayoutItemAnimation[] animations = itemInfo2.getAnimations();
                            for (LazyLayoutItemAnimation lazyLayoutItemAnimation : animations) {
                                if (lazyLayoutItemAnimation != null) {
                                    lazyLayoutItemAnimation.m6188k();
                                    Unit unit = Unit.f175455a;
                                }
                            }
                        }
                    } else if (iMo6264b < i12) {
                        this.movingInFromStartBound.add(lazyLayoutMeasuredItem2);
                    } else {
                        this.movingInFromEndBound.add(lazyLayoutMeasuredItem2);
                    }
                } else if (z3) {
                    ItemInfo.m6230l(itemInfo, lazyLayoutMeasuredItem2, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                    LazyLayoutItemAnimation[] animations2 = itemInfo.getAnimations();
                    int i17 = 0;
                    for (int length2 = animations2.length; i17 < length2; length2 = i8) {
                        int i18 = size2;
                        LazyLayoutItemAnimation lazyLayoutItemAnimation2 = animations2[i17];
                        if (lazyLayoutItemAnimation2 != null) {
                            lazyLayoutKeyIndexMap4 = lazyLayoutKeyIndexMap5;
                            i8 = length2;
                            if (!IntOffset.m23600g(lazyLayoutItemAnimation2.getRawOffset(), LazyLayoutItemAnimation.INSTANCE.m6203a())) {
                                lazyLayoutItemAnimation2.m6187J(IntOffset.m23605l(lazyLayoutItemAnimation2.getRawOffset(), jM23610a));
                            }
                        } else {
                            lazyLayoutKeyIndexMap4 = lazyLayoutKeyIndexMap5;
                            i8 = length2;
                        }
                        i17++;
                        size2 = i18;
                        lazyLayoutKeyIndexMap5 = lazyLayoutKeyIndexMap4;
                    }
                    i6 = size2;
                    lazyLayoutKeyIndexMap3 = lazyLayoutKeyIndexMap5;
                    if (z4) {
                        for (LazyLayoutItemAnimation lazyLayoutItemAnimation3 : itemInfo.getAnimations()) {
                            if (lazyLayoutItemAnimation3 != null) {
                                if (lazyLayoutItemAnimation3.m6199v()) {
                                    this.disappearingItems.remove(lazyLayoutItemAnimation3);
                                    DrawModifierNode drawModifierNode = this.displayingNode;
                                    if (drawModifierNode != null) {
                                        DrawModifierNodeKt.m20034a(drawModifierNode);
                                        Unit unit2 = Unit.f175455a;
                                    }
                                }
                                lazyLayoutItemAnimation3.m6188k();
                            }
                        }
                    }
                    i7 = 1;
                    m6219q(this, lazyLayoutMeasuredItem2, false, 2, null);
                }
                i6 = size2;
                lazyLayoutKeyIndexMap3 = lazyLayoutKeyIndexMap5;
                i7 = 1;
            } else {
                i6 = size2;
                lazyLayoutKeyIndexMap3 = lazyLayoutKeyIndexMap5;
                i7 = 1;
                m6217n(lazyLayoutMeasuredItem2.getCom.ironsource.v8.h.W java.lang.String());
            }
            i16 += i7;
            list = positionedItems;
            size2 = i6;
            lazyLayoutKeyIndexMap5 = lazyLayoutKeyIndexMap3;
        }
        LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap6 = lazyLayoutKeyIndexMap5;
        int i19 = 0;
        int[] iArr4 = new int[i10];
        int i20 = 0;
        while (i20 < i10) {
            iArr4[i20] = i19;
            i20++;
            i19 = 0;
        }
        if (!z3 || lazyLayoutKeyIndexMap6 == null) {
            lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap6;
        } else {
            if (this.movingInFromStartBound.isEmpty()) {
                lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap6;
            } else {
                List list2 = this.movingInFromStartBound;
                if (list2.size() > 1) {
                    lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap6;
                    CollectionsKt.m151059D(list2, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return ComparisonsKt.m151394d(Integer.valueOf(lazyLayoutKeyIndexMap.mo6264b(((LazyLayoutMeasuredItem) obj2).getCom.ironsource.v8.h.W java.lang.String())), Integer.valueOf(lazyLayoutKeyIndexMap.mo6264b(((LazyLayoutMeasuredItem) obj).getCom.ironsource.v8.h.W java.lang.String())));
                        }
                    });
                } else {
                    lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap6;
                }
                List list3 = this.movingInFromStartBound;
                int size3 = list3.size();
                for (int i21 = 0; i21 < size3; i21++) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem3 = (LazyLayoutMeasuredItem) list3.get(i21);
                    m6216l(this, lazyLayoutMeasuredItem3, layoutMinOffset - m6220r(iArr4, lazyLayoutMeasuredItem3), null, 4, null);
                    m6219q(this, lazyLayoutMeasuredItem3, false, 2, null);
                }
                ArraysKt.m150846A(iArr4, 0, 0, 0, 6, null);
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List list4 = this.movingInFromEndBound;
                if (list4.size() > 1) {
                    CollectionsKt.m151059D(list4, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return ComparisonsKt.m151394d(Integer.valueOf(lazyLayoutKeyIndexMap.mo6264b(((LazyLayoutMeasuredItem) obj).getCom.ironsource.v8.h.W java.lang.String())), Integer.valueOf(lazyLayoutKeyIndexMap.mo6264b(((LazyLayoutMeasuredItem) obj2).getCom.ironsource.v8.h.W java.lang.String())));
                        }
                    });
                }
                List list5 = this.movingInFromEndBound;
                int size4 = list5.size();
                for (int i22 = 0; i22 < size4; i22++) {
                    LazyLayoutMeasuredItem lazyLayoutMeasuredItem4 = (LazyLayoutMeasuredItem) list5.get(i22);
                    m6216l(this, lazyLayoutMeasuredItem4, (layoutMaxOffset + m6220r(iArr4, lazyLayoutMeasuredItem4)) - lazyLayoutMeasuredItem4.getMainAxisSizeWithSpacings(), null, 4, null);
                    m6219q(this, lazyLayoutMeasuredItem4, false, 2, null);
                }
                ArraysKt.m150846A(iArr4, 0, 0, 0, 6, null);
            }
        }
        MutableScatterSet mutableScatterSet = this.movingAwayKeys;
        Object[] objArr5 = mutableScatterSet.elements;
        long[] jArr5 = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length3 = jArr5.length - 2;
        if (length3 >= 0) {
            int i23 = 0;
            while (true) {
                long j4 = jArr5[i23];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i24 = 8 - ((~(i23 - length3)) >>> 31);
                    int i25 = 0;
                    while (i25 < i24) {
                        if ((j4 & 255) < 128) {
                            Object obj = objArr5[(i23 << 3) + i25];
                            Object objM2595d = this.keyToItemInfoMap.m2595d(obj);
                            Intrinsics.m151741g(objM2595d);
                            ItemInfo itemInfo3 = (ItemInfo) objM2595d;
                            int iMo6264b2 = keyIndexMap.mo6264b(obj);
                            jArr2 = jArr5;
                            itemInfo3.m6239j(Math.min(i10, itemInfo3.getSpan()));
                            objArr2 = objArr5;
                            itemInfo3.m6238i(Math.min(i10 - itemInfo3.getSpan(), itemInfo3.getLane()));
                            if (iMo6264b2 == -1) {
                                LazyLayoutItemAnimation[] animations3 = itemInfo3.getAnimations();
                                int length4 = animations3.length;
                                int i26 = 0;
                                int i27 = 0;
                                boolean z5 = false;
                                while (i26 < length4) {
                                    LazyLayoutItemAnimation lazyLayoutItemAnimation4 = animations3[i26];
                                    int i28 = i27 + 1;
                                    if (lazyLayoutItemAnimation4 != null) {
                                        if (lazyLayoutItemAnimation4.m6199v()) {
                                            lazyLayoutItemAnimationArr = animations3;
                                        } else {
                                            if (lazyLayoutItemAnimation4.m6198u()) {
                                                lazyLayoutItemAnimation4.m6202y();
                                                itemInfo3.getAnimations()[i27] = null;
                                                lazyLayoutItemAnimationArr = animations3;
                                                this.disappearingItems.remove(lazyLayoutItemAnimation4);
                                                DrawModifierNode drawModifierNode2 = this.displayingNode;
                                                if (drawModifierNode2 != null) {
                                                    DrawModifierNodeKt.m20034a(drawModifierNode2);
                                                    Unit unit3 = Unit.f175455a;
                                                }
                                            } else {
                                                lazyLayoutItemAnimationArr = animations3;
                                                if (lazyLayoutItemAnimation4.getLayer() != null) {
                                                    lazyLayoutItemAnimation4.m6189l();
                                                }
                                                if (lazyLayoutItemAnimation4.m6199v()) {
                                                    this.disappearingItems.add(lazyLayoutItemAnimation4);
                                                    DrawModifierNode drawModifierNode3 = this.displayingNode;
                                                    if (drawModifierNode3 != null) {
                                                        DrawModifierNodeKt.m20034a(drawModifierNode3);
                                                        Unit unit4 = Unit.f175455a;
                                                    }
                                                } else {
                                                    lazyLayoutItemAnimation4.m6202y();
                                                    itemInfo3.getAnimations()[i27] = null;
                                                }
                                            }
                                            i5 = 1;
                                            i26 += i5;
                                            i27 = i28;
                                            animations3 = lazyLayoutItemAnimationArr;
                                        }
                                        i5 = 1;
                                        z5 = true;
                                        i26 += i5;
                                        i27 = i28;
                                        animations3 = lazyLayoutItemAnimationArr;
                                    } else {
                                        lazyLayoutItemAnimationArr = animations3;
                                    }
                                    i5 = 1;
                                    i26 += i5;
                                    i27 = i28;
                                    animations3 = lazyLayoutItemAnimationArr;
                                }
                                if (!z5) {
                                    m6217n(obj);
                                }
                            } else {
                                Constraints constraints = itemInfo3.getConstraints();
                                Intrinsics.m151741g(constraints);
                                LazyLayoutMeasuredItem lazyLayoutMeasuredItemMo5823a = itemProvider.mo5823a(iMo6264b2, itemInfo3.getLane(), itemInfo3.getSpan(), constraints.getValue());
                                lazyLayoutMeasuredItemMo5823a.mo5809e(true);
                                LazyLayoutItemAnimation[] animations4 = itemInfo3.getAnimations();
                                int length5 = animations4.length;
                                iArr3 = iArr4;
                                int i29 = 0;
                                while (true) {
                                    if (i29 < length5) {
                                        LazyLayoutItemAnimation lazyLayoutItemAnimation5 = animations4[i29];
                                        int i30 = length5;
                                        if (lazyLayoutItemAnimation5 != null) {
                                            i4 = 1;
                                            if (lazyLayoutItemAnimation5.m6200w()) {
                                            }
                                        } else {
                                            i4 = 1;
                                        }
                                        i29 += i4;
                                        animations4 = animations4;
                                        length5 = i30;
                                    } else if (lazyLayoutKeyIndexMap != null && iMo6264b2 == lazyLayoutKeyIndexMap.mo6264b(obj)) {
                                        m6217n(obj);
                                    }
                                    itemInfo3.m6240k(lazyLayoutMeasuredItemMo5823a, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, itemInfo3.getCrossAxisOffset());
                                    if (iMo6264b2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add(lazyLayoutMeasuredItemMo5823a);
                                    } else {
                                        this.movingAwayToEndBound.add(lazyLayoutMeasuredItemMo5823a);
                                    }
                                }
                            }
                            j4 >>= 8;
                            i25++;
                            objArr5 = objArr2;
                            i10 = laneCount;
                            jArr5 = jArr2;
                            iArr4 = iArr3;
                        } else {
                            jArr2 = jArr5;
                            objArr2 = objArr5;
                        }
                        iArr3 = iArr4;
                        j4 >>= 8;
                        i25++;
                        objArr5 = objArr2;
                        i10 = laneCount;
                        jArr5 = jArr2;
                        iArr4 = iArr3;
                    }
                    lazyLayoutKeyIndexMap2 = keyIndexMap;
                    jArr = jArr5;
                    objArr = objArr5;
                    iArr = iArr4;
                    i3 = 1;
                    if (i24 != 8) {
                        break;
                    }
                } else {
                    lazyLayoutKeyIndexMap2 = keyIndexMap;
                    jArr = jArr5;
                    objArr = objArr5;
                    iArr = iArr4;
                    i3 = 1;
                }
                if (i23 == length3) {
                    break;
                }
                i23 += i3;
                objArr5 = objArr;
                i10 = laneCount;
                jArr5 = jArr;
                iArr4 = iArr;
            }
        } else {
            lazyLayoutKeyIndexMap2 = keyIndexMap;
            iArr = iArr4;
        }
        if (this.movingAwayToStartBound.isEmpty()) {
            iArr2 = iArr;
        } else {
            List list6 = this.movingAwayToStartBound;
            if (list6.size() > 1) {
                CollectionsKt.m151059D(list6, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$2
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return ComparisonsKt.m151394d(Integer.valueOf(lazyLayoutKeyIndexMap2.mo6264b(((LazyLayoutMeasuredItem) obj3).getCom.ironsource.v8.h.W java.lang.String())), Integer.valueOf(lazyLayoutKeyIndexMap2.mo6264b(((LazyLayoutMeasuredItem) obj2).getCom.ironsource.v8.h.W java.lang.String())));
                    }
                });
            }
            List list7 = this.movingAwayToStartBound;
            int size5 = list7.size();
            int i31 = 0;
            while (i31 < size5) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem5 = (LazyLayoutMeasuredItem) list7.get(i31);
                Object objM2595d2 = this.keyToItemInfoMap.m2595d(lazyLayoutMeasuredItem5.getCom.ironsource.v8.h.W java.lang.String());
                Intrinsics.m151741g(objM2595d2);
                ItemInfo itemInfo4 = (ItemInfo) objM2595d2;
                int[] iArr5 = iArr;
                lazyLayoutMeasuredItem5.mo5812h((isLookingAhead ? m6214h((LazyLayoutMeasuredItem) CollectionsKt.m151148u0(positionedItems)) : itemInfo4.getLayoutMinOffset()) - m6220r(iArr5, lazyLayoutMeasuredItem5), itemInfo4.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z3) {
                    m6218p(lazyLayoutMeasuredItem5, true);
                }
                i31++;
                iArr = iArr5;
            }
            iArr2 = iArr;
            ArraysKt.m150846A(iArr2, 0, 0, 0, 6, null);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List list8 = this.movingAwayToEndBound;
            if (list8.size() > 1) {
                CollectionsKt.m151059D(list8, new Comparator() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$2
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return ComparisonsKt.m151394d(Integer.valueOf(lazyLayoutKeyIndexMap2.mo6264b(((LazyLayoutMeasuredItem) obj2).getCom.ironsource.v8.h.W java.lang.String())), Integer.valueOf(lazyLayoutKeyIndexMap2.mo6264b(((LazyLayoutMeasuredItem) obj3).getCom.ironsource.v8.h.W java.lang.String())));
                    }
                });
            }
            List list9 = this.movingAwayToEndBound;
            int size6 = list9.size();
            for (int i32 = 0; i32 < size6; i32++) {
                LazyLayoutMeasuredItem lazyLayoutMeasuredItem6 = (LazyLayoutMeasuredItem) list9.get(i32);
                Object objM2595d3 = this.keyToItemInfoMap.m2595d(lazyLayoutMeasuredItem6.getCom.ironsource.v8.h.W java.lang.String());
                Intrinsics.m151741g(objM2595d3);
                ItemInfo itemInfo5 = (ItemInfo) objM2595d3;
                lazyLayoutMeasuredItem6.mo5812h((isLookingAhead ? m6214h((LazyLayoutMeasuredItem) CollectionsKt.m151093G0(positionedItems)) : itemInfo5.getLayoutMaxOffset() - lazyLayoutMeasuredItem6.getMainAxisSizeWithSpacings()) + m6220r(iArr2, lazyLayoutMeasuredItem6), itemInfo5.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z3) {
                    m6218p(lazyLayoutMeasuredItem6, true);
                }
            }
        }
        List list10 = this.movingAwayToStartBound;
        CollectionsKt.m151085d0(list10);
        Unit unit5 = Unit.f175455a;
        positionedItems.addAll(0, list10);
        positionedItems.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.m2540n();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[LOOP:0: B:7:0x0015->B:22:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[EDGE_INSN: B:27:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:7:0x0015->B:22:0x005b], SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public final void m6225o() {
        if (this.keyToItemInfoMap.m2599h()) {
            MutableScatterMap mutableScatterMap = this.keyToItemInfoMap;
            Object[] objArr = mutableScatterMap.values;
            long[] jArr = mutableScatterMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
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
                                for (LazyLayoutItemAnimation lazyLayoutItemAnimation : ((ItemInfo) objArr[(i3 << 3) + i5]).getAnimations()) {
                                    if (lazyLayoutItemAnimation != null) {
                                        lazyLayoutItemAnimation.m6202y();
                                    }
                                }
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
            this.keyToItemInfoMap.m2511j();
        }
        this.keyIndexMap = LazyLayoutKeyIndexMap.INSTANCE;
        this.firstVisibleIndex = -1;
    }
}
