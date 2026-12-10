package androidx.compose.p005ui.node;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001:\u0001`B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001f\u0010\u0016\u001a\u00020\f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010\u0005J$\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J$\u0010*\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u0019J+\u0010/\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0019J\u001f\u00102\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\"J\u001f\u00103\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\"J\u001f\u00104\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\"J\u001b\u00105\u001a\u00020\f*\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00109R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010;R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001c0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010CR$\u0010J\u001a\u00020E2\u0006\u0010F\u001a\u00020E8F@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020K0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010CR\u001e\u0010N\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010MR\u0016\u0010Q\u001a\u0004\u0018\u00010O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010PR\u0011\u0010T\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0011\u0010V\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bU\u0010SR\u0018\u0010Y\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0018\u0010[\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0018\u0010]\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010XR\u0018\u0010_\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010X\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006a"}, m150671d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "", "Landroidx/compose/ui/node/LayoutNode;", "root", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "I", "(J)V", "layoutNode", "", "forced", "D", "(Landroidx/compose/ui/node/LayoutNode;Z)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "C", "F", "E", "Lkotlin/Function0;", "onLayout", "r", "(Lkotlin/jvm/functions/Function0;)Z", "t", "()V", "s", "(Landroidx/compose/ui/node/LayoutNode;J)V", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "x", "(Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;)V", "affectsLookahead", "i", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "forceDispatch", "c", "(Z)V", "node", "v", "e", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/unit/Constraints;)Z", "f", "A", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "relayoutNeeded", "y", "(Landroidx/compose/ui/node/LayoutNode;ZZ)Z", "g", "B", "w", "j", "u", "a", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "Landroidx/compose/ui/node/DepthSortedSetsForDifferentPasses;", "relayoutNodes", "Z", "duringMeasureLayout", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "duringFullMeasureLayoutPass", "Landroidx/compose/ui/node/OnPositionedDispatcher;", "Landroidx/compose/ui/node/OnPositionedDispatcher;", "onPositionedDispatcher", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "onLayoutCompletedListeners", "", "<set-?>", "J", CampaignEx.JSON_KEY_AD_Q, "()J", "measureIteration", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "postponedMeasureRequests", "Landroidx/compose/ui/unit/Constraints;", "rootConstraints", "Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "Landroidx/compose/ui/node/LayoutTreeConsistencyChecker;", "consistencyChecker", "m", "()Z", "hasPendingMeasureOrLayout", C13832nb.f102296q, "hasPendingOnPositionedCallbacks", "o", "(Landroidx/compose/ui/node/LayoutNode;)Z", "measureAffectsParent", CampaignEx.JSON_KEY_AD_K, "canAffectParent", "l", "canAffectParentInLookahead", TtmlNode.TAG_P, "measureAffectsParentLookahead", "PostponedRequest", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MeasureAndLayoutDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutNode root;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DepthSortedSetsForDifferentPasses relayoutNodes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean duringMeasureLayout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean duringFullMeasureLayoutPass;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final OnPositionedDispatcher onPositionedDispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableVector onLayoutCompletedListeners;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long measureIteration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableVector postponedMeasureRequests;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Constraints rootConstraints;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LayoutTreeConsistencyChecker consistencyChecker;

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/node/MeasureAndLayoutDelegate$PostponedRequest;", "", "Landroidx/compose/ui/node/LayoutNode;", "node", "", "isLookahead", "isForced", "<init>", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", "a", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class PostponedRequest {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final LayoutNode node;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean isLookahead;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean isForced;

        public PostponedRequest(LayoutNode layoutNode, boolean z2, boolean z3) {
            this.node = layoutNode;
            this.isLookahead = z2;
            this.isForced = z3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LayoutNode getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsForced() {
            return this.isForced;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsLookahead() {
            return this.isLookahead;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28528a;

        static {
            int[] iArr = new int[LayoutNode.LayoutState.values().length];
            try {
                iArr[LayoutNode.LayoutState.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutNode.LayoutState.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f28528a = iArr;
        }
    }

    public MeasureAndLayoutDelegate(LayoutNode layoutNode) {
        this.root = layoutNode;
        Owner.Companion companion = Owner.INSTANCE;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = new DepthSortedSetsForDifferentPasses(companion.m20698a());
        this.relayoutNodes = depthSortedSetsForDifferentPasses;
        this.onPositionedDispatcher = new OnPositionedDispatcher();
        this.onLayoutCompletedListeners = new MutableVector(new Owner.OnLayoutCompletedListener[16], 0);
        this.measureIteration = 1L;
        MutableVector mutableVector = new MutableVector(new PostponedRequest[16], 0);
        this.postponedMeasureRequests = mutableVector;
        this.consistencyChecker = companion.m20698a() ? new LayoutTreeConsistencyChecker(layoutNode, depthSortedSetsForDifferentPasses, mutableVector.m16064g()) : null;
    }

    /* JADX INFO: renamed from: A */
    private final void m20435A(LayoutNode layoutNode) {
        MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) content[i3];
                if (m20448o(layoutNode2)) {
                    if (LayoutNodeLayoutDelegateKt.m20391a(layoutNode2)) {
                        m20436B(layoutNode2, true);
                    } else {
                        m20435A(layoutNode2);
                    }
                }
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m20436B(LayoutNode layoutNode, boolean affectsLookahead) {
        Constraints constraints;
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (layoutNode == this.root) {
            constraints = this.rootConstraints;
            Intrinsics.m151741g(constraints);
        } else {
            constraints = null;
        }
        if (affectsLookahead) {
            m20441e(layoutNode, constraints);
        } else {
            m20442f(layoutNode, constraints);
        }
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ boolean m20437H(MeasureAndLayoutDelegate measureAndLayoutDelegate, LayoutNode layoutNode, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return measureAndLayoutDelegate.m20458G(layoutNode, z2);
    }

    /* JADX INFO: renamed from: b */
    private final void m20439b() {
        MutableVector mutableVector = this.onLayoutCompletedListeners;
        int size = mutableVector.getSize();
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i3 = 0;
            do {
                ((Owner.OnLayoutCompletedListener) content[i3]).mo19944l();
                i3++;
            } while (i3 < size);
        }
        this.onLayoutCompletedListeners.m16065h();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m20440d(MeasureAndLayoutDelegate measureAndLayoutDelegate, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        measureAndLayoutDelegate.m20460c(z2);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m20441e(LayoutNode layoutNode, Constraints constraints) {
        if (layoutNode.getLookaheadRoot() == null) {
            return false;
        }
        boolean zM20183Q0 = constraints != null ? layoutNode.m20183Q0(constraints) : LayoutNode.m20119R0(layoutNode, null, 1, null);
        LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
        if (zM20183Q0 && layoutNodeM20224p0 != null) {
            if (layoutNodeM20224p0.getLookaheadRoot() == null) {
                LayoutNode.m20137x1(layoutNodeM20224p0, false, false, false, 3, null);
            } else if (layoutNode.m20213h0() == LayoutNode.UsageByParent.InMeasureBlock) {
                LayoutNode.m20132t1(layoutNodeM20224p0, false, false, false, 3, null);
            } else if (layoutNode.m20213h0() == LayoutNode.UsageByParent.InLayoutBlock) {
                LayoutNode.m20129r1(layoutNodeM20224p0, false, 1, null);
            }
        }
        return zM20183Q0;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m20442f(LayoutNode layoutNode, Constraints constraints) {
        boolean zM20219l1 = constraints != null ? layoutNode.m20219l1(constraints) : LayoutNode.m20125m1(layoutNode, null, 1, null);
        LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
        if (zM20219l1 && layoutNodeM20224p0 != null) {
            if (layoutNode.m20212g0() == LayoutNode.UsageByParent.InMeasureBlock) {
                LayoutNode.m20137x1(layoutNodeM20224p0, false, false, false, 3, null);
            } else if (layoutNode.m20212g0() == LayoutNode.UsageByParent.InLayoutBlock) {
                LayoutNode.m20134v1(layoutNodeM20224p0, false, 1, null);
            }
        }
        return zM20219l1;
    }

    /* JADX INFO: renamed from: g */
    private final void m20443g() {
        if (this.postponedMeasureRequests.m16074q()) {
            MutableVector mutableVector = this.postponedMeasureRequests;
            int size = mutableVector.getSize();
            if (size > 0) {
                Object[] content = mutableVector.getContent();
                int i3 = 0;
                do {
                    PostponedRequest postponedRequest = (PostponedRequest) content[i3];
                    if (postponedRequest.getNode().m20171L0()) {
                        if (postponedRequest.getIsLookahead()) {
                            LayoutNode.m20132t1(postponedRequest.getNode(), postponedRequest.getIsForced(), false, false, 2, null);
                        } else {
                            LayoutNode.m20137x1(postponedRequest.getNode(), postponedRequest.getIsForced(), false, false, 2, null);
                        }
                    }
                    i3++;
                } while (i3 < size);
            }
            this.postponedMeasureRequests.m16065h();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m20444h(LayoutNode layoutNode) {
        MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) content[i3];
                if (Intrinsics.m151739e(layoutNode2.m20179O0(), Boolean.TRUE) && !layoutNode2.getIsDeactivated()) {
                    if (this.relayoutNodes.m20017e(layoutNode2, true)) {
                        layoutNode2.m20185S0();
                    }
                    m20444h(layoutNode2);
                }
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m20445j(LayoutNode layoutNode, boolean affectsLookahead) {
        MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) content[i3];
                if ((!affectsLookahead && m20448o(layoutNode2)) || (affectsLookahead && m20449p(layoutNode2))) {
                    if (LayoutNodeLayoutDelegateKt.m20391a(layoutNode2) && !affectsLookahead) {
                        if (layoutNode2.m20198Z() && this.relayoutNodes.m20017e(layoutNode2, true)) {
                            m20452y(layoutNode2, true, false);
                        } else {
                            m20461i(layoutNode2, true);
                        }
                    }
                    m20451w(layoutNode2, affectsLookahead);
                    if (!m20450u(layoutNode2, affectsLookahead)) {
                        m20445j(layoutNode2, affectsLookahead);
                    }
                }
                i3++;
            } while (i3 < size);
        }
        m20451w(layoutNode, affectsLookahead);
    }

    /* JADX INFO: renamed from: k */
    private final boolean m20446k(LayoutNode layoutNode) {
        return layoutNode.m20208e0() && m20448o(layoutNode);
    }

    /* JADX INFO: renamed from: l */
    private final boolean m20447l(LayoutNode layoutNode) {
        return layoutNode.m20198Z() && m20449p(layoutNode);
    }

    /* JADX INFO: renamed from: o */
    private final boolean m20448o(LayoutNode layoutNode) {
        return layoutNode.m20212g0() == LayoutNode.UsageByParent.InMeasureBlock || layoutNode.getLayoutDelegate().m20313r().getAlignmentLines().m19913k();
    }

    /* JADX INFO: renamed from: p */
    private final boolean m20449p(LayoutNode layoutNode) {
        AlignmentLines alignmentLinesMo19930n;
        if (layoutNode.m20213h0() == LayoutNode.UsageByParent.InMeasureBlock) {
            return true;
        }
        AlignmentLinesOwner alignmentLinesOwnerM20287C = layoutNode.getLayoutDelegate().m20287C();
        return (alignmentLinesOwnerM20287C == null || (alignmentLinesMo19930n = alignmentLinesOwnerM20287C.getAlignmentLines()) == null || !alignmentLinesMo19930n.m19913k()) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    private final boolean m20450u(LayoutNode layoutNode, boolean z2) {
        return z2 ? layoutNode.m20198Z() : layoutNode.m20208e0();
    }

    /* JADX INFO: renamed from: w */
    private final void m20451w(LayoutNode node, boolean affectsLookahead) {
        if (m20450u(node, affectsLookahead) && this.relayoutNodes.m20017e(node, affectsLookahead)) {
            m20452y(node, affectsLookahead, false);
        }
    }

    /* JADX INFO: renamed from: y */
    private final boolean m20452y(LayoutNode layoutNode, boolean affectsLookahead, boolean relayoutNeeded) {
        Constraints constraints;
        LayoutNode layoutNodeM20224p0;
        boolean zM20441e = false;
        if (layoutNode.getIsDeactivated()) {
            return false;
        }
        if (layoutNode.mo19670p() || layoutNode.m20177N0() || m20446k(layoutNode) || Intrinsics.m151739e(layoutNode.m20179O0(), Boolean.TRUE) || m20447l(layoutNode) || layoutNode.m20146C()) {
            if (layoutNode == this.root) {
                constraints = this.rootConstraints;
                Intrinsics.m151741g(constraints);
            } else {
                constraints = null;
            }
            if (affectsLookahead) {
                zM20441e = layoutNode.m20198Z() ? m20441e(layoutNode, constraints) : false;
                if (relayoutNeeded && ((zM20441e || layoutNode.m20196Y()) && Intrinsics.m151739e(layoutNode.m20179O0(), Boolean.TRUE))) {
                    layoutNode.m20185S0();
                }
            } else {
                boolean zM20442f = layoutNode.m20208e0() ? m20442f(layoutNode, constraints) : false;
                if (relayoutNeeded && layoutNode.m20192W() && (layoutNode == this.root || ((layoutNodeM20224p0 = layoutNode.m20224p0()) != null && layoutNodeM20224p0.mo19670p() && layoutNode.m20177N0()))) {
                    if (layoutNode == this.root) {
                        layoutNode.m20217j1(0, 0);
                    } else {
                        layoutNode.m20225p1();
                    }
                    this.onPositionedDispatcher.m20665d(layoutNode);
                    LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                    if (layoutTreeConsistencyChecker != null) {
                        layoutTreeConsistencyChecker.m20397a();
                    }
                }
                zM20441e = zM20442f;
            }
            m20443g();
        }
        return zM20441e;
    }

    /* JADX INFO: renamed from: z */
    static /* synthetic */ boolean m20453z(MeasureAndLayoutDelegate measureAndLayoutDelegate, LayoutNode layoutNode, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        if ((i3 & 4) != 0) {
            z3 = true;
        }
        return measureAndLayoutDelegate.m20452y(layoutNode, z2, z3);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m20454C(LayoutNode layoutNode, boolean forced) {
        int i3 = WhenMappings.f28528a[layoutNode.m20194X().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4 && i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((layoutNode.m20198Z() || layoutNode.m20196Y()) && !forced) {
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker == null) {
                    return false;
                }
                layoutTreeConsistencyChecker.m20397a();
                return false;
            }
            layoutNode.m20189U0();
            layoutNode.m20187T0();
            if (layoutNode.getIsDeactivated()) {
                return false;
            }
            LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
            if (Intrinsics.m151739e(layoutNode.m20179O0(), Boolean.TRUE) && ((layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20198Z()) && (layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20196Y()))) {
                this.relayoutNodes.m20015c(layoutNode, true);
            } else if (layoutNode.mo19670p() && ((layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20192W()) && (layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20208e0()))) {
                this.relayoutNodes.m20015c(layoutNode, false);
            }
            return !this.duringFullMeasureLayoutPass;
        }
        LayoutTreeConsistencyChecker layoutTreeConsistencyChecker2 = this.consistencyChecker;
        if (layoutTreeConsistencyChecker2 == null) {
            return false;
        }
        layoutTreeConsistencyChecker2.m20397a();
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m20455D(LayoutNode layoutNode, boolean forced) {
        LayoutNode layoutNodeM20224p0;
        LayoutNode layoutNodeM20224p1;
        if (!(layoutNode.getLookaheadRoot() != null)) {
            InlineClassHelperKt.m19569b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i3 = WhenMappings.f28528a[layoutNode.m20194X().ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 == 2 || i3 == 3 || i3 == 4) {
            this.postponedMeasureRequests.m16059b(new PostponedRequest(layoutNode, true, forced));
            LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
            if (layoutTreeConsistencyChecker == null) {
                return false;
            }
            layoutTreeConsistencyChecker.m20397a();
            return false;
        }
        if (i3 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (layoutNode.m20198Z() && !forced) {
            return false;
        }
        layoutNode.m20191V0();
        layoutNode.m20193W0();
        if (layoutNode.getIsDeactivated()) {
            return false;
        }
        if ((Intrinsics.m151739e(layoutNode.m20179O0(), Boolean.TRUE) || m20447l(layoutNode)) && ((layoutNodeM20224p0 = layoutNode.m20224p0()) == null || !layoutNodeM20224p0.m20198Z())) {
            this.relayoutNodes.m20015c(layoutNode, true);
        } else if ((layoutNode.mo19670p() || m20446k(layoutNode)) && ((layoutNodeM20224p1 = layoutNode.m20224p0()) == null || !layoutNodeM20224p1.m20208e0())) {
            this.relayoutNodes.m20015c(layoutNode, false);
        }
        return !this.duringFullMeasureLayoutPass;
    }

    /* JADX INFO: renamed from: E */
    public final void m20456E(LayoutNode layoutNode) {
        this.onPositionedDispatcher.m20665d(layoutNode);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m20457F(LayoutNode layoutNode, boolean forced) {
        int i3 = WhenMappings.f28528a[layoutNode.m20194X().ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
            if (layoutTreeConsistencyChecker != null) {
                layoutTreeConsistencyChecker.m20397a();
            }
        } else {
            if (i3 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            if (!forced && layoutNode.mo19670p() == layoutNode.m20177N0() && (layoutNode.m20208e0() || layoutNode.m20192W())) {
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker2 = this.consistencyChecker;
                if (layoutTreeConsistencyChecker2 != null) {
                    layoutTreeConsistencyChecker2.m20397a();
                }
            } else {
                layoutNode.m20187T0();
                if (!layoutNode.getIsDeactivated() && layoutNode.m20177N0()) {
                    LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
                    if ((layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20192W()) && (layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20208e0())) {
                        this.relayoutNodes.m20015c(layoutNode, false);
                    }
                    if (!this.duringFullMeasureLayoutPass) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m20458G(LayoutNode layoutNode, boolean forced) {
        int i3 = WhenMappings.f28528a[layoutNode.m20194X().ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3 || i3 == 4) {
                this.postponedMeasureRequests.m16059b(new PostponedRequest(layoutNode, false, forced));
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker != null) {
                    layoutTreeConsistencyChecker.m20397a();
                }
            } else {
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!layoutNode.m20208e0() || forced) {
                    layoutNode.m20193W0();
                    if (!layoutNode.getIsDeactivated() && (layoutNode.mo19670p() || m20446k(layoutNode))) {
                        LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
                        if (layoutNodeM20224p0 == null || !layoutNodeM20224p0.m20208e0()) {
                            this.relayoutNodes.m20015c(layoutNode, false);
                        }
                        if (!this.duringFullMeasureLayoutPass) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    public final void m20459I(long constraints) {
        Constraints constraints2 = this.rootConstraints;
        if (constraints2 == null ? false : Constraints.m23512f(constraints2.getValue(), constraints)) {
            return;
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.m19568a("updateRootConstraints called while measuring");
        }
        this.rootConstraints = Constraints.m23507a(constraints);
        if (this.root.getLookaheadRoot() != null) {
            this.root.m20191V0();
        }
        this.root.m20193W0();
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
        LayoutNode layoutNode = this.root;
        depthSortedSetsForDifferentPasses.m20015c(layoutNode, layoutNode.getLookaheadRoot() != null);
    }

    /* JADX INFO: renamed from: c */
    public final void m20460c(boolean forceDispatch) {
        if (forceDispatch) {
            this.onPositionedDispatcher.m20666e(this.root);
        }
        this.onPositionedDispatcher.m20663a();
    }

    /* JADX INFO: renamed from: i */
    public final void m20461i(LayoutNode layoutNode, boolean affectsLookahead) {
        if (this.relayoutNodes.m20019g(affectsLookahead)) {
            return;
        }
        if (!this.duringMeasureLayout) {
            InlineClassHelperKt.m19569b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (m20450u(layoutNode, affectsLookahead)) {
            InlineClassHelperKt.m19568a("node not yet measured");
        }
        m20445j(layoutNode, affectsLookahead);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m20462m() {
        return this.relayoutNodes.m20020h();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m20463n() {
        return this.onPositionedDispatcher.m20664c();
    }

    /* JADX INFO: renamed from: q */
    public final long m20464q() {
        if (!this.duringMeasureLayout) {
            InlineClassHelperKt.m19568a("measureIteration should be only used during the measure/layout pass");
        }
        return this.measureIteration;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m20465r(Function0 onLayout) {
        boolean z2;
        if (!this.root.m20171L0()) {
            InlineClassHelperKt.m19568a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.mo19670p()) {
            InlineClassHelperKt.m19568a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.m19568a("performMeasureAndLayout called during measure layout");
        }
        boolean z3 = false;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = true;
            try {
                if (this.relayoutNodes.m20020h()) {
                    DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
                    z2 = false;
                    while (depthSortedSetsForDifferentPasses.m20020h()) {
                        boolean zM20008d = depthSortedSetsForDifferentPasses.lookaheadSet.m20008d();
                        boolean z4 = !zM20008d;
                        LayoutNode layoutNodeM20009e = (!zM20008d ? depthSortedSetsForDifferentPasses.lookaheadSet : depthSortedSetsForDifferentPasses.set).m20009e();
                        boolean zM20453z = m20453z(this, layoutNodeM20009e, z4, false, 4, null);
                        if (layoutNodeM20009e == this.root && zM20453z) {
                            z2 = true;
                        }
                    }
                    if (onLayout != null) {
                        onLayout.invoke();
                    }
                } else {
                    z2 = false;
                }
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker != null) {
                    layoutTreeConsistencyChecker.m20397a();
                }
                z3 = z2;
            } catch (Throwable th) {
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                throw th;
            }
        }
        m20439b();
        return z3;
    }

    /* JADX INFO: renamed from: s */
    public final void m20466s(LayoutNode layoutNode, long constraints) {
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (Intrinsics.m151739e(layoutNode, this.root)) {
            InlineClassHelperKt.m19568a("measureAndLayout called on root");
        }
        if (!this.root.m20171L0()) {
            InlineClassHelperKt.m19568a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.mo19670p()) {
            InlineClassHelperKt.m19568a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.m19568a("performMeasureAndLayout called during measure layout");
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = false;
            try {
                this.relayoutNodes.m20021i(layoutNode);
                if (m20441e(layoutNode, Constraints.m23507a(constraints)) || layoutNode.m20196Y()) {
                    if (Intrinsics.m151739e(layoutNode.m20179O0(), Boolean.TRUE)) {
                        layoutNode.m20185S0();
                    }
                }
                m20444h(layoutNode);
                m20442f(layoutNode, Constraints.m23507a(constraints));
                if (layoutNode.m20192W() && layoutNode.mo19670p()) {
                    layoutNode.m20225p1();
                    this.onPositionedDispatcher.m20665d(layoutNode);
                }
                m20443g();
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                if (layoutTreeConsistencyChecker != null) {
                    layoutTreeConsistencyChecker.m20397a();
                }
            } catch (Throwable th) {
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                throw th;
            }
        }
        m20439b();
    }

    /* JADX INFO: renamed from: t */
    public final void m20467t() {
        if (this.relayoutNodes.m20020h()) {
            if (!this.root.m20171L0()) {
                InlineClassHelperKt.m19568a("performMeasureAndLayout called with unattached root");
            }
            if (!this.root.mo19670p()) {
                InlineClassHelperKt.m19568a("performMeasureAndLayout called with unplaced root");
            }
            if (this.duringMeasureLayout) {
                InlineClassHelperKt.m19568a("performMeasureAndLayout called during measure layout");
            }
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                this.duringFullMeasureLayoutPass = false;
                try {
                    if (!this.relayoutNodes.m20019g(true)) {
                        if (this.root.getLookaheadRoot() != null) {
                            m20436B(this.root, true);
                        } else {
                            m20435A(this.root);
                        }
                    }
                    m20436B(this.root, false);
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = this.consistencyChecker;
                    if (layoutTreeConsistencyChecker != null) {
                        layoutTreeConsistencyChecker.m20397a();
                    }
                } catch (Throwable th) {
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m20468v(LayoutNode node) {
        this.relayoutNodes.m20021i(node);
        this.onPositionedDispatcher.m20667f(node);
    }

    /* JADX INFO: renamed from: x */
    public final void m20469x(Owner.OnLayoutCompletedListener listener) {
        this.onLayoutCompletedListeners.m16059b(listener);
    }
}
