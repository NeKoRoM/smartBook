package androidx.compose.p005ui.node;

import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002vwB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\rJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\rJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010(\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR$\u0010+\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001eR\u0016\u0010-\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001cR$\u00100\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001eR$\u00103\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b2\u0010\u001eR\u0016\u00105\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u001cR\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R*\u0010@\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u001c\u001a\u0004\b>\u0010\u001e\"\u0004\b\u001c\u0010?R*\u0010D\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001c\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010?R*\u0010J\u001a\u0002062\u0006\u0010<\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00108\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010N\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u001c\u001a\u0004\bL\u0010\u001e\"\u0004\bM\u0010?R*\u0010R\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\u001c\u001a\u0004\bP\u0010\u001e\"\u0004\bQ\u0010?R*\u0010U\u001a\u0002062\u0006\u0010<\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00108\u001a\u0004\bS\u0010G\"\u0004\bT\u0010IR\u001e\u0010Z\u001a\u00060VR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\b8\u0010YR0\u0010_\u001a\b\u0018\u00010[R\u00020\u00002\f\u0010\u001a\u001a\b\u0018\u00010[R\u00020\u00008\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bF\u0010\\\u001a\u0004\b]\u0010^R\u001c\u0010`\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bS\u0010'R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010bR\u0011\u0010g\u001a\u00020d8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0019\u0010j\u001a\u0004\u0018\u00010\u00068Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0019\u0010l\u001a\u0004\u0018\u00010\u00068Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010n\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010GR\u0014\u0010p\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010GR\u0014\u0010s\u001a\u00020q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010rR\u0016\u0010u\u001a\u0004\u0018\u00010q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006x"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "U", "(J)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "O", "()V", "R", "P", "Q", "S", CampaignEx.JSON_KEY_AD_Q, "c0", "M", "V", "N", "a", "Landroidx/compose/ui/node/LayoutNode;", "", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "w", "()Z", "detachedFromParentLookaheadPass", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "c", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "B", "()Landroidx/compose/ui/node/LayoutNode$LayoutState;", "layoutState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "measurePending", "e", "A", "layoutPending", "f", "layoutPendingForAlignment", "g", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "lookaheadMeasurePending", "h", "F", "lookaheadLayoutPending", "i", "lookaheadLayoutPendingForAlignment", "", "j", "I", "nextChildLookaheadPlaceOrder", CampaignEx.JSON_KEY_AD_K, "nextChildPlaceOrder", "value", "l", "v", "(Z)V", "coordinatesAccessedDuringPlacement", "m", "u", "Y", "coordinatesAccessedDuringModifierPlacement", C13832nb.f102296q, "s", "()I", "W", "(I)V", "childrenAccessingCoordinatesDuringPlacement", "o", "E", "b0", "lookaheadCoordinatesAccessedDuringPlacement", TtmlNode.TAG_P, "D", "a0", "lookaheadCoordinatesAccessedDuringModifierPlacement", "t", "X", "childrenAccessingLookaheadCoordinatesDuringPlacement", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "r", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measurePassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "H", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "lookaheadPassDelegate", "performMeasureConstraints", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "performMeasureBlock", "Landroidx/compose/ui/node/NodeCoordinator;", "K", "()Landroidx/compose/ui/node/NodeCoordinator;", "outerCoordinator", "y", "()Landroidx/compose/ui/unit/Constraints;", "lastConstraints", "z", "lastLookaheadConstraints", "x", "height", "L", "width", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "alignmentLinesOwner", "C", "lookaheadAlignmentLinesOwner", "LookaheadPassDelegate", "MeasurePassDelegate", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutNodeLayoutDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutNode layoutNode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean detachedFromParentLookaheadPass;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean measurePending;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean layoutPending;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean layoutPendingForAlignment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean lookaheadMeasurePending;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean lookaheadLayoutPending;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean lookaheadLayoutPendingForAlignment;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int nextChildLookaheadPlaceOrder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int nextChildPlaceOrder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean coordinatesAccessedDuringPlacement;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean coordinatesAccessedDuringModifierPlacement;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int childrenAccessingCoordinatesDuringPlacement;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean lookaheadCoordinatesAccessedDuringPlacement;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean lookaheadCoordinatesAccessedDuringModifierPlacement;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int childrenAccessingLookaheadCoordinatesDuringPlacement;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private LookaheadPassDelegate lookaheadPassDelegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private LayoutNode.LayoutState layoutState = LayoutNode.LayoutState.Idle;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MeasurePassDelegate measurePassDelegate = new MeasurePassDelegate();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long performMeasureConstraints = ConstraintsKt.m23531b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Function0 performMeasureBlock = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performMeasureBlock$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168256invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168256invoke() {
            this.f28485g.m20295K().mo19637f0(this.f28485g.performMeasureConstraints);
        }
    };

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\tJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\tJ\u001b\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0016¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u00020\u00072\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0013H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\tJ\r\u0010*\u001a\u00020\u0007¢\u0006\u0004\b*\u0010\tJ\u001a\u0010-\u001a\u00020\u00012\u0006\u0010,\u001a\u00020+H\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+ø\u0001\u0000¢\u0006\u0004\b0\u00101J=\u00102\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u0015H\u0014ø\u0001\u0000¢\u0006\u0004\b2\u00103J*\u00104\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0014ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0018\u00107\u001a\u00020\"2\u0006\u00106\u001a\u00020!H\u0096\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\"2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\"2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010;J\u0017\u0010?\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b?\u0010;J\u0015\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020/¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0007¢\u0006\u0004\bC\u0010\tJ\r\u0010D\u001a\u00020/¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0007H\u0000¢\u0006\u0004\bF\u0010\tJ\r\u0010G\u001a\u00020\u0007¢\u0006\u0004\bG\u0010\tJ\r\u0010H\u001a\u00020\u0007¢\u0006\u0004\bH\u0010\tR\u0016\u0010K\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001e\u0010N\u001a\u00020\"2\u0006\u0010L\u001a\u00020\"8\u0002@BX\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010?R\"\u0010T\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010?\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010`\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010J\u001a\u0004\b^\u0010E\"\u0004\b_\u0010BR\"\u0010d\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010J\u001a\u0004\bb\u0010E\"\u0004\bc\u0010BR\u0016\u0010f\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010JR\u001e\u0010i\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bg\u0010hR*\u0010n\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000f8\u0000@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR$\u0010r\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b#\u0010o\u001a\u0004\bp\u0010qRJ\u0010w\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0019\u0010L\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR(\u0010|\u001a\u0004\u0018\u00010\u00172\b\u0010L\u001a\u0004\u0018\u00010\u00178\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\"\u0010\u007f\u001a\u00020/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b}\u0010J\u001a\u0004\bj\u0010E\"\u0004\b~\u0010BR\u001f\u0010\u0084\u0001\u001a\u00030\u0080\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\be\u0010\u0083\u0001R#\u0010\u0089\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0086\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008d\u0001\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010J\u001a\u0005\b\u008b\u0001\u0010E\"\u0005\b\u008c\u0001\u0010BR'\u0010\u0090\u0001\u001a\u00020/2\u0006\u0010L\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010J\u001a\u0005\b\u008f\u0001\u0010ER\u0018\u0010\u0092\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010JR/\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0093\u00012\t\u0010L\u001a\u0005\u0018\u00010\u0093\u00018\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0087\u0001\u0010\u0096\u0001R/\u0010\u009a\u0001\u001a\u00020/2\u0007\u0010\u0098\u0001\u001a\u00020/8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010J\u001a\u0005\b\u009a\u0001\u0010E\"\u0005\b\u009b\u0001\u0010BR\u0018\u0010\u009d\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010JR\u001d\u0010¡\u0001\u001a\b0\u009e\u0001R\u00030\u0086\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¤\u0001\u001a\u0004\u0018\u00010+8Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¨\u0001\u001a\u00030¥\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R#\u0010¬\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0086\u00010©\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u0019\u0010¯\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010±\u0001\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010QR\u0016\u0010³\u0001\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010Q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006´\u0001"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "Landroidx/compose/ui/node/MotionReferencePlacementDelegate;", "<init>", "(Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;)V", "", "T0", "()V", "p1", "Landroidx/compose/ui/node/LayoutNode;", "node", "M1", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "x1", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "u1", "U0", "n1", "s1", "V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/Map;", "block", "h0", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "D", "r1", "Landroidx/compose/ui/unit/Constraints;", "constraints", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "", "y1", "(J)Z", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "I0", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "alignmentLine", "g0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "height", "a0", "(I)I", "c0", "width", "W", "I", "forceRequest", "j1", "(Z)V", "m1", "N1", "()Z", "w1", "A1", "v1", "h", "Z", "relayoutWithoutParentInProgress", "<set-?>", "i", "previousPlaceOrder", "j", "getPlaceOrder$ui_release", "()I", "J1", "(I)V", "placeOrder", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "g1", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "E1", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "measuredByParent", "l", "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "duringAlignmentLinesQuery", "m", "i1", "setPlacedOnce$ui_release", "placedOnce", C13832nb.f102296q, "measuredOnce", "o", "Landroidx/compose/ui/unit/Constraints;", "lookaheadConstraints", TtmlNode.TAG_P, "J", "getLastPosition-nOcc-ac$ui_release", "()J", "lastPosition", "F", "getLastZIndex$ui_release", "()F", "lastZIndex", "r", "Lkotlin/jvm/functions/Function1;", "getLastLayerBlock$ui_release", "()Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "s", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "getLastExplicitLayer$ui_release", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "lastExplicitLayer", "t", "L1", "isPlaced", "Landroidx/compose/ui/node/AlignmentLines;", "u", "Landroidx/compose/ui/node/AlignmentLines;", "()Landroidx/compose/ui/node/AlignmentLines;", "alignmentLines", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "v", "Landroidx/compose/runtime/collection/MutableVector;", "_childDelegates", "w", "getChildDelegatesDirty$ui_release", "B1", "childDelegatesDirty", "x", "Z0", "layingOutChildren", "y", "parentDataDirty", "", "z", "Ljava/lang/Object;", "()Ljava/lang/Object;", "parentData", "new", "A", "isPlacedUnderMotionFrameOfReference", "i0", "B", "onNodePlacedCalled", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "e1", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measurePassDelegate", "Y0", "()Landroidx/compose/ui/unit/Constraints;", "lastConstraints", "Landroidx/compose/ui/node/NodeCoordinator;", "X", "()Landroidx/compose/ui/node/NodeCoordinator;", "innerCoordinator", "", "W0", "()Ljava/util/List;", "childDelegates", "O", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "parentAlignmentLinesOwner", "x0", "measuredWidth", "u0", "measuredHeight", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class LookaheadPassDelegate extends Placeable implements Measurable, AlignmentLinesOwner, MotionReferencePlacementDelegate {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        private boolean isPlacedUnderMotionFrameOfReference;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        private boolean onNodePlacedCalled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean relayoutWithoutParentInProgress;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private boolean duringAlignmentLinesQuery;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private boolean placedOnce;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private boolean measuredOnce;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private Constraints lookaheadConstraints;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private float lastZIndex;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private Function1 lastLayerBlock;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private GraphicsLayer lastExplicitLayer;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private boolean isPlaced;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        private boolean layingOutChildren;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private int previousPlaceOrder = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private int placeOrder = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private LayoutNode.UsageByParent measuredByParent = LayoutNode.UsageByParent.NotUsed;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private long lastPosition = IntOffset.INSTANCE.m23609a();

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private final AlignmentLines alignmentLines = new LookaheadAlignmentLines(this);

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        private final MutableVector _childDelegates = new MutableVector(new LookaheadPassDelegate[16], 0);

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        private boolean childDelegatesDirty = true;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        private boolean parentDataDirty = true;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        private Object parentData = m20341e1().getParentData();

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f28434a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f28435b;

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
                    iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f28434a = iArr;
                int[] iArr2 = new int[LayoutNode.UsageByParent.values().length];
                try {
                    iArr2[LayoutNode.UsageByParent.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[LayoutNode.UsageByParent.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                f28435b = iArr2;
            }
        }

        public LookaheadPassDelegate() {
        }

        /* JADX INFO: renamed from: M1 */
        private final void m20322M1(LayoutNode node) {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode layoutNodeM20224p0 = node.m20224p0();
            if (layoutNodeM20224p0 == null) {
                this.measuredByParent = LayoutNode.UsageByParent.NotUsed;
                return;
            }
            if (!(this.measuredByParent == LayoutNode.UsageByParent.NotUsed || node.getCanMultiMeasure())) {
                InlineClassHelperKt.m19569b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i3 = WhenMappings.f28434a[layoutNodeM20224p0.m20194X().ordinal()];
            if (i3 == 1 || i3 == 2) {
                usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
            } else {
                if (i3 != 3 && i3 != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + layoutNodeM20224p0.m20194X());
                }
                usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
            }
            this.measuredByParent = usageByParent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: T0 */
        public final void m20325T0() {
            MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LookaheadPassDelegate lookaheadPassDelegate = ((LayoutNode) content[i3]).getLayoutDelegate().getLookaheadPassDelegate();
                    Intrinsics.m151741g(lookaheadPassDelegate);
                    int i4 = lookaheadPassDelegate.previousPlaceOrder;
                    int i5 = lookaheadPassDelegate.placeOrder;
                    if (i4 != i5 && i5 == Integer.MAX_VALUE) {
                        lookaheadPassDelegate.m20328p1();
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U0 */
        public final void m20326U0() {
            int i3 = 0;
            LayoutNodeLayoutDelegate.this.nextChildLookaheadPlaceOrder = 0;
            MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                do {
                    LookaheadPassDelegate lookaheadPassDelegate = ((LayoutNode) content[i3]).getLayoutDelegate().getLookaheadPassDelegate();
                    Intrinsics.m151741g(lookaheadPassDelegate);
                    lookaheadPassDelegate.previousPlaceOrder = lookaheadPassDelegate.placeOrder;
                    lookaheadPassDelegate.placeOrder = Integer.MAX_VALUE;
                    if (lookaheadPassDelegate.measuredByParent == LayoutNode.UsageByParent.InLayoutBlock) {
                        lookaheadPassDelegate.measuredByParent = LayoutNode.UsageByParent.NotUsed;
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: renamed from: n1 */
        private final void m20327n1() {
            boolean isPlaced = getIsPlaced();
            m20336L1(true);
            if (!isPlaced && LayoutNodeLayoutDelegate.this.getLookaheadMeasurePending()) {
                LayoutNode.m20132t1(LayoutNodeLayoutDelegate.this.layoutNode, true, false, false, 6, null);
            }
            MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode = (LayoutNode) content[i3];
                    if (layoutNode.m20226q0() != Integer.MAX_VALUE) {
                        LookaheadPassDelegate lookaheadPassDelegateM20200a0 = layoutNode.m20200a0();
                        Intrinsics.m151741g(lookaheadPassDelegateM20200a0);
                        lookaheadPassDelegateM20200a0.m20327n1();
                        layoutNode.m20240y1(layoutNode);
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: renamed from: p1 */
        private final void m20328p1() {
            if (getIsPlaced()) {
                int i3 = 0;
                m20336L1(false);
                MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
                int size = mutableVectorM20238x0.getSize();
                if (size > 0) {
                    Object[] content = mutableVectorM20238x0.getContent();
                    do {
                        LookaheadPassDelegate lookaheadPassDelegate = ((LayoutNode) content[i3]).getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m151741g(lookaheadPassDelegate);
                        lookaheadPassDelegate.m20328p1();
                        i3++;
                    } while (i3 < size);
                }
            }
        }

        /* JADX INFO: renamed from: s1 */
        private final void m20329s1() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) content[i3];
                    if (layoutNode2.m20198Z() && layoutNode2.m20213h0() == LayoutNode.UsageByParent.InMeasureBlock) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode2.getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m151741g(lookaheadPassDelegate);
                        Constraints constraintsM20321z = layoutNode2.getLayoutDelegate().m20321z();
                        Intrinsics.m151741g(constraintsM20321z);
                        if (lookaheadPassDelegate.m20350y1(constraintsM20321z.getValue())) {
                            LayoutNode.m20132t1(layoutNodeLayoutDelegate.layoutNode, false, false, false, 7, null);
                        }
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: renamed from: u1 */
        private final void m20330u1() {
            LayoutNode.UsageByParent intrinsicsUsageByParent;
            LayoutNode.m20132t1(LayoutNodeLayoutDelegate.this.layoutNode, false, false, false, 7, null);
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if (layoutNodeM20224p0 == null || LayoutNodeLayoutDelegate.this.layoutNode.getIntrinsicsUsageByParent() != LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            int i3 = WhenMappings.f28434a[layoutNodeM20224p0.m20194X().ordinal()];
            if (i3 != 2) {
                intrinsicsUsageByParent = i3 != 3 ? layoutNodeM20224p0.getIntrinsicsUsageByParent() : LayoutNode.UsageByParent.InLayoutBlock;
            } else {
                intrinsicsUsageByParent = LayoutNode.UsageByParent.InMeasureBlock;
            }
            layoutNode.m20153E1(intrinsicsUsageByParent);
        }

        /* JADX INFO: renamed from: x1 */
        private final void m20331x1(final long position, float zIndex, Function1 layerBlock, GraphicsLayer layer) {
            if (LayoutNodeLayoutDelegate.this.layoutNode.getIsDeactivated()) {
                InlineClassHelperKt.m19568a("place is called on a deactivated node");
            }
            LayoutNodeLayoutDelegate.this.layoutState = LayoutNode.LayoutState.LookaheadLayingOut;
            this.placedOnce = true;
            this.onNodePlacedCalled = false;
            if (!IntOffset.m23600g(position, this.lastPosition)) {
                if (LayoutNodeLayoutDelegate.this.getLookaheadCoordinatesAccessedDuringModifierPlacement() || LayoutNodeLayoutDelegate.this.getLookaheadCoordinatesAccessedDuringPlacement()) {
                    LayoutNodeLayoutDelegate.this.lookaheadLayoutPending = true;
                }
                m20347r1();
            }
            final Owner ownerM20266b = LayoutNodeKt.m20266b(LayoutNodeLayoutDelegate.this.layoutNode);
            if (LayoutNodeLayoutDelegate.this.getLookaheadLayoutPending() || !getIsPlaced()) {
                LayoutNodeLayoutDelegate.this.m20309a0(false);
                getAlignmentLines().m19920r(false);
                OwnerSnapshotObserver snapshotObserver = ownerM20266b.getSnapshotObserver();
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
                final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                OwnerSnapshotObserver.m20699d(snapshotObserver, layoutNode, false, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$placeSelf$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168252invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168252invoke() {
                        LookaheadDelegate lookaheadDelegate;
                        Placeable.PlacementScope placementScope = null;
                        if (LayoutNodeLayoutDelegateKt.m20391a(layoutNodeLayoutDelegate.layoutNode)) {
                            NodeCoordinator wrappedBy = layoutNodeLayoutDelegate.m20295K().getWrappedBy();
                            if (wrappedBy != null) {
                                placementScope = wrappedBy.getPlacementScope();
                            }
                        } else {
                            NodeCoordinator wrappedBy2 = layoutNodeLayoutDelegate.m20295K().getWrappedBy();
                            if (wrappedBy2 != null && (lookaheadDelegate = wrappedBy2.getLookaheadDelegate()) != null) {
                                placementScope = lookaheadDelegate.getPlacementScope();
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ownerM20266b.getPlacementScope();
                        }
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNodeLayoutDelegate;
                        long j3 = position;
                        LookaheadDelegate lookaheadDelegate2 = layoutNodeLayoutDelegate2.m20295K().getLookaheadDelegate();
                        Intrinsics.m151741g(lookaheadDelegate2);
                        Placeable.PlacementScope.m19799k(placementScope, lookaheadDelegate2, j3, 0.0f, 2, null);
                    }
                }, 2, null);
            } else {
                LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
                Intrinsics.m151741g(lookaheadDelegate);
                lookaheadDelegate.m20432T1(position);
                m20349w1();
            }
            this.lastPosition = position;
            this.lastZIndex = zIndex;
            this.lastLayerBlock = layerBlock;
            this.lastExplicitLayer = layer;
            LayoutNodeLayoutDelegate.this.layoutState = LayoutNode.LayoutState.Idle;
        }

        /* JADX INFO: renamed from: A1 */
        public final void m20332A1() {
            LayoutNode layoutNodeM20224p0;
            try {
                this.relayoutWithoutParentInProgress = true;
                if (!this.placedOnce) {
                    InlineClassHelperKt.m19569b("replace() called on item that was not placed");
                }
                this.onNodePlacedCalled = false;
                boolean isPlaced = getIsPlaced();
                m20331x1(this.lastPosition, 0.0f, this.lastLayerBlock, this.lastExplicitLayer);
                if (isPlaced && !this.onNodePlacedCalled && (layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0()) != null) {
                    LayoutNode.m20129r1(layoutNodeM20224p0, false, 1, null);
                }
            } finally {
                this.relayoutWithoutParentInProgress = false;
            }
        }

        /* JADX INFO: renamed from: B1 */
        public final void m20333B1(boolean z2) {
            this.childDelegatesDirty = z2;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: D */
        public void mo19925D() {
            LayoutNode.m20132t1(LayoutNodeLayoutDelegate.this.layoutNode, false, false, false, 7, null);
        }

        /* JADX INFO: renamed from: E1 */
        public final void m20334E1(LayoutNode.UsageByParent usageByParent) {
            this.measuredByParent = usageByParent;
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: I */
        public int mo19633I(int width) {
            m20330u1();
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return lookaheadDelegate.mo19633I(width);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: I0 */
        public void mo19784I0(long position, float zIndex, GraphicsLayer layer) {
            m20331x1(position, zIndex, null, layer);
        }

        /* JADX INFO: renamed from: J1 */
        public final void m20335J1(int i3) {
            this.placeOrder = i3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: K0 */
        public void mo19639K0(long position, float zIndex, Function1 layerBlock) {
            m20331x1(position, zIndex, layerBlock, null);
        }

        /* JADX INFO: renamed from: L1 */
        public void m20336L1(boolean z2) {
            this.isPlaced = z2;
        }

        /* JADX INFO: renamed from: N1 */
        public final boolean m20337N1() {
            if (getParentData() == null) {
                LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
                Intrinsics.m151741g(lookaheadDelegate);
                if (lookaheadDelegate.getParentData() == null) {
                    return false;
                }
            }
            if (!this.parentDataDirty) {
                return false;
            }
            this.parentDataDirty = false;
            LookaheadDelegate lookaheadDelegate2 = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate2);
            this.parentData = lookaheadDelegate2.getParentData();
            return true;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: O */
        public AlignmentLinesOwner mo19926O() {
            LayoutNodeLayoutDelegate layoutDelegate;
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if (layoutNodeM20224p0 == null || (layoutDelegate = layoutNodeM20224p0.getLayoutDelegate()) == null) {
                return null;
            }
            return layoutDelegate.m20287C();
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: V */
        public void mo19927V() {
            this.layingOutChildren = true;
            getAlignmentLines().m19917o();
            if (LayoutNodeLayoutDelegate.this.getLookaheadLayoutPending()) {
                m20329s1();
            }
            final LookaheadDelegate lookaheadDelegate = mo19928X().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            if (LayoutNodeLayoutDelegate.this.lookaheadLayoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !lookaheadDelegate.getIsPlacingForAlignment() && LayoutNodeLayoutDelegate.this.getLookaheadLayoutPending())) {
                LayoutNodeLayoutDelegate.this.lookaheadLayoutPending = false;
                LayoutNode.LayoutState layoutState = LayoutNodeLayoutDelegate.this.getLayoutState();
                LayoutNodeLayoutDelegate.this.layoutState = LayoutNode.LayoutState.LookaheadLayingOut;
                Owner ownerM20266b = LayoutNodeKt.m20266b(LayoutNodeLayoutDelegate.this.layoutNode);
                LayoutNodeLayoutDelegate.this.m20310b0(false);
                OwnerSnapshotObserver snapshotObserver = ownerM20266b.getSnapshotObserver();
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
                final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                OwnerSnapshotObserver.m20700f(snapshotObserver, layoutNode, false, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168251invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168251invoke() {
                        this.f28436g.m20326U0();
                        this.f28436g.mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m20351b(AlignmentLinesOwner alignmentLinesOwner) {
                                alignmentLinesOwner.getAlignmentLines().m19922t(false);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m20351b((AlignmentLinesOwner) obj);
                                return Unit.f175455a;
                            }
                        });
                        LookaheadDelegate lookaheadDelegate2 = this.f28436g.mo19928X().getLookaheadDelegate();
                        if (lookaheadDelegate2 != null) {
                            boolean isPlacingForAlignment = lookaheadDelegate2.getIsPlacingForAlignment();
                            List listM20159H = layoutNodeLayoutDelegate.layoutNode.m20159H();
                            int size = listM20159H.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                LookaheadDelegate lookaheadDelegate3 = ((LayoutNode) listM20159H.get(i3)).m20220n0().getLookaheadDelegate();
                                if (lookaheadDelegate3 != null) {
                                    lookaheadDelegate3.m20419y1(isPlacingForAlignment);
                                }
                            }
                        }
                        lookaheadDelegate.mo20409g1().mo5798p();
                        LookaheadDelegate lookaheadDelegate4 = this.f28436g.mo19928X().getLookaheadDelegate();
                        if (lookaheadDelegate4 != null) {
                            lookaheadDelegate4.getIsPlacingForAlignment();
                            List listM20159H2 = layoutNodeLayoutDelegate.layoutNode.m20159H();
                            int size2 = listM20159H2.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                LookaheadDelegate lookaheadDelegate5 = ((LayoutNode) listM20159H2.get(i4)).m20220n0().getLookaheadDelegate();
                                if (lookaheadDelegate5 != null) {
                                    lookaheadDelegate5.m20419y1(false);
                                }
                            }
                        }
                        this.f28436g.m20325T0();
                        this.f28436g.mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1.4
                            /* JADX INFO: renamed from: b */
                            public final void m20352b(AlignmentLinesOwner alignmentLinesOwner) {
                                alignmentLinesOwner.getAlignmentLines().m19919q(alignmentLinesOwner.getAlignmentLines().getUsedDuringParentLayout());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m20352b((AlignmentLinesOwner) obj);
                                return Unit.f175455a;
                            }
                        });
                    }
                }, 2, null);
                LayoutNodeLayoutDelegate.this.layoutState = layoutState;
                if (LayoutNodeLayoutDelegate.this.getLookaheadCoordinatesAccessedDuringPlacement() && lookaheadDelegate.getIsPlacingForAlignment()) {
                    requestLayout();
                }
                LayoutNodeLayoutDelegate.this.lookaheadLayoutPendingForAlignment = false;
            }
            if (getAlignmentLines().getUsedDuringParentLayout()) {
                getAlignmentLines().m19919q(true);
            }
            if (getAlignmentLines().getDirty() && getAlignmentLines().m19913k()) {
                getAlignmentLines().m19916n();
            }
            this.layingOutChildren = false;
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: W */
        public int mo19634W(int width) {
            m20330u1();
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return lookaheadDelegate.mo19634W(width);
        }

        /* JADX INFO: renamed from: W0 */
        public final List m20338W0() {
            LayoutNodeLayoutDelegate.this.layoutNode.m20159H();
            if (!this.childDelegatesDirty) {
                return this._childDelegates.m16064g();
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            MutableVector mutableVector = this._childDelegates;
            MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) content[i3];
                    if (mutableVector.getSize() <= i3) {
                        LookaheadPassDelegate lookaheadPassDelegate = layoutNode2.getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m151741g(lookaheadPassDelegate);
                        mutableVector.m16059b(lookaheadPassDelegate);
                    } else {
                        LookaheadPassDelegate lookaheadPassDelegate2 = layoutNode2.getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m151741g(lookaheadPassDelegate2);
                        mutableVector.m16082y(i3, lookaheadPassDelegate2);
                    }
                    i3++;
                } while (i3 < size);
            }
            mutableVector.m16080w(layoutNode.m20159H().size(), mutableVector.getSize());
            this.childDelegatesDirty = false;
            return this._childDelegates.m16064g();
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: X */
        public NodeCoordinator mo19928X() {
            return LayoutNodeLayoutDelegate.this.layoutNode.m20182Q();
        }

        /* JADX INFO: renamed from: Y0, reason: from getter */
        public final Constraints getLookaheadConstraints() {
            return this.lookaheadConstraints;
        }

        /* JADX INFO: renamed from: Z0, reason: from getter */
        public final boolean getLayingOutChildren() {
            return this.layingOutChildren;
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: a0 */
        public int mo19635a0(int height) {
            m20330u1();
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return lookaheadDelegate.mo19635a0(height);
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: c0 */
        public int mo19636c0(int height) {
            m20330u1();
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return lookaheadDelegate.mo19636c0(height);
        }

        /* JADX INFO: renamed from: e1 */
        public final MeasurePassDelegate m20341e1() {
            return LayoutNodeLayoutDelegate.this.getMeasurePassDelegate();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002b  */
        @Override // androidx.compose.p005ui.layout.Measurable
        /* JADX INFO: renamed from: f0 */
        public Placeable mo19637f0(long constraints) {
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if ((layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20194X() : null) == LayoutNode.LayoutState.LookaheadMeasuring) {
                LayoutNodeLayoutDelegate.this.detachedFromParentLookaheadPass = false;
            } else {
                LayoutNode layoutNodeM20224p1 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
                if ((layoutNodeM20224p1 != null ? layoutNodeM20224p1.m20194X() : null) == LayoutNode.LayoutState.LookaheadLayingOut) {
                    LayoutNodeLayoutDelegate.this.detachedFromParentLookaheadPass = false;
                }
            }
            m20322M1(LayoutNodeLayoutDelegate.this.layoutNode);
            if (LayoutNodeLayoutDelegate.this.layoutNode.getIntrinsicsUsageByParent() == LayoutNode.UsageByParent.NotUsed) {
                LayoutNodeLayoutDelegate.this.layoutNode.m20235v();
            }
            m20350y1(constraints);
            return this;
        }

        @Override // androidx.compose.p005ui.layout.Measured
        /* JADX INFO: renamed from: g0 */
        public int mo19640g0(AlignmentLine alignmentLine) {
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if ((layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20194X() : null) == LayoutNode.LayoutState.LookaheadMeasuring) {
                getAlignmentLines().m19923u(true);
            } else {
                LayoutNode layoutNodeM20224p1 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
                if ((layoutNodeM20224p1 != null ? layoutNodeM20224p1.m20194X() : null) == LayoutNode.LayoutState.LookaheadLayingOut) {
                    getAlignmentLines().m19922t(true);
                }
            }
            this.duringAlignmentLinesQuery = true;
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            int iMo19640g0 = lookaheadDelegate.mo19640g0(alignmentLine);
            this.duringAlignmentLinesQuery = false;
            return iMo19640g0;
        }

        /* JADX INFO: renamed from: g1, reason: from getter */
        public final LayoutNode.UsageByParent getMeasuredByParent() {
            return this.measuredByParent;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: h0 */
        public void mo19929h0(Function1 block) {
            MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    AlignmentLinesOwner alignmentLinesOwnerM20287C = ((LayoutNode) content[i3]).getLayoutDelegate().m20287C();
                    Intrinsics.m151741g(alignmentLinesOwnerM20287C);
                    block.invoke(alignmentLinesOwnerM20287C);
                    i3++;
                } while (i3 < size);
            }
        }

        @Override // androidx.compose.p005ui.node.MotionReferencePlacementDelegate
        /* JADX INFO: renamed from: i0 */
        public void mo20343i0(boolean z2) {
            LookaheadDelegate lookaheadDelegate;
            LookaheadDelegate lookaheadDelegate2 = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            if (!Intrinsics.m151739e(Boolean.valueOf(z2), lookaheadDelegate2 != null ? Boolean.valueOf(lookaheadDelegate2.getIsPlacedUnderMotionFrameOfReference()) : null) && (lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate()) != null) {
                lookaheadDelegate.mo20343i0(z2);
            }
            this.isPlacedUnderMotionFrameOfReference = z2;
        }

        /* JADX INFO: renamed from: i1, reason: from getter */
        public final boolean getPlacedOnce() {
            return this.placedOnce;
        }

        /* JADX INFO: renamed from: j1 */
        public final void m20345j1(boolean forceRequest) {
            LayoutNode layoutNode;
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            LayoutNode.UsageByParent intrinsicsUsageByParent = LayoutNodeLayoutDelegate.this.layoutNode.getIntrinsicsUsageByParent();
            if (layoutNodeM20224p0 == null || intrinsicsUsageByParent == LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            do {
                layoutNode = layoutNodeM20224p0;
                if (layoutNode.getIntrinsicsUsageByParent() != intrinsicsUsageByParent) {
                    break;
                } else {
                    layoutNodeM20224p0 = layoutNode.m20224p0();
                }
            } while (layoutNodeM20224p0 != null);
            int i3 = WhenMappings.f28435b[intrinsicsUsageByParent.ordinal()];
            if (i3 == 1) {
                if (layoutNode.getLookaheadRoot() != null) {
                    LayoutNode.m20132t1(layoutNode, forceRequest, false, false, 6, null);
                    return;
                } else {
                    LayoutNode.m20137x1(layoutNode, forceRequest, false, false, 6, null);
                    return;
                }
            }
            if (i3 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (layoutNode.getLookaheadRoot() != null) {
                layoutNode.m20227q1(forceRequest);
            } else {
                layoutNode.m20234u1(forceRequest);
            }
        }

        /* JADX INFO: renamed from: m1 */
        public final void m20346m1() {
            this.parentDataDirty = true;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: n, reason: from getter */
        public AlignmentLines getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: p, reason: from getter */
        public boolean getIsPlaced() {
            return this.isPlaced;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: q */
        public Map mo19932q() {
            if (!this.duringAlignmentLinesQuery) {
                if (LayoutNodeLayoutDelegate.this.getLayoutState() == LayoutNode.LayoutState.LookaheadMeasuring) {
                    getAlignmentLines().m19921s(true);
                    if (getAlignmentLines().getDirty()) {
                        LayoutNodeLayoutDelegate.this.m20300P();
                    }
                } else {
                    getAlignmentLines().m19920r(true);
                }
            }
            LookaheadDelegate lookaheadDelegate = mo19928X().getLookaheadDelegate();
            if (lookaheadDelegate != null) {
                lookaheadDelegate.m20419y1(true);
            }
            mo19927V();
            LookaheadDelegate lookaheadDelegate2 = mo19928X().getLookaheadDelegate();
            if (lookaheadDelegate2 != null) {
                lookaheadDelegate2.m20419y1(false);
            }
            return getAlignmentLines().getAlignmentLineMap();
        }

        /* JADX INFO: renamed from: r1 */
        public final void m20347r1() {
            MutableVector mutableVectorM20238x0;
            int size;
            if (LayoutNodeLayoutDelegate.this.getChildrenAccessingLookaheadCoordinatesDuringPlacement() <= 0 || (size = (mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0()).getSize()) <= 0) {
                return;
            }
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) content[i3];
                LayoutNodeLayoutDelegate layoutDelegate = layoutNode.getLayoutDelegate();
                if ((layoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement() || layoutDelegate.getLookaheadCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.getLookaheadLayoutPending()) {
                    LayoutNode.m20129r1(layoutNode, false, 1, null);
                }
                LookaheadPassDelegate lookaheadPassDelegate = layoutDelegate.getLookaheadPassDelegate();
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.m20347r1();
                }
                i3++;
            } while (i3 < size);
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        public void requestLayout() {
            LayoutNode.m20129r1(LayoutNodeLayoutDelegate.this.layoutNode, false, 1, null);
        }

        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: u0 */
        public int mo19789u0() {
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return lookaheadDelegate.mo19789u0();
        }

        @Override // androidx.compose.p005ui.layout.Placeable, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: v, reason: from getter */
        public Object getParentData() {
            return this.parentData;
        }

        /* JADX INFO: renamed from: v1 */
        public final void m20348v1() {
            this.placeOrder = Integer.MAX_VALUE;
            this.previousPlaceOrder = Integer.MAX_VALUE;
            m20336L1(false);
        }

        /* JADX INFO: renamed from: w1 */
        public final void m20349w1() {
            this.onNodePlacedCalled = true;
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if (!getIsPlaced()) {
                m20327n1();
                if (this.relayoutWithoutParentInProgress && layoutNodeM20224p0 != null) {
                    LayoutNode.m20129r1(layoutNodeM20224p0, false, 1, null);
                }
            }
            if (layoutNodeM20224p0 == null) {
                this.placeOrder = 0;
            } else if (!this.relayoutWithoutParentInProgress && (layoutNodeM20224p0.m20194X() == LayoutNode.LayoutState.LayingOut || layoutNodeM20224p0.m20194X() == LayoutNode.LayoutState.LookaheadLayingOut)) {
                if (!(this.placeOrder == Integer.MAX_VALUE)) {
                    InlineClassHelperKt.m19569b("Place was called on a node which was placed already");
                }
                this.placeOrder = layoutNodeM20224p0.getLayoutDelegate().nextChildLookaheadPlaceOrder;
                layoutNodeM20224p0.getLayoutDelegate().nextChildLookaheadPlaceOrder++;
            }
            mo19927V();
        }

        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: x0 */
        public int mo19791x0() {
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            Intrinsics.m151741g(lookaheadDelegate);
            return lookaheadDelegate.mo19791x0();
        }

        /* JADX INFO: renamed from: y1 */
        public final boolean m20350y1(long constraints) {
            if (LayoutNodeLayoutDelegate.this.layoutNode.getIsDeactivated()) {
                InlineClassHelperKt.m19568a("measure is called on a deactivated node");
            }
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            LayoutNodeLayoutDelegate.this.layoutNode.m20145B1(LayoutNodeLayoutDelegate.this.layoutNode.getCanMultiMeasure() || (layoutNodeM20224p0 != null && layoutNodeM20224p0.getCanMultiMeasure()));
            if (!LayoutNodeLayoutDelegate.this.layoutNode.m20198Z()) {
                Constraints constraints2 = this.lookaheadConstraints;
                if (constraints2 == null ? false : Constraints.m23512f(constraints2.getValue(), constraints)) {
                    Owner owner = LayoutNodeLayoutDelegate.this.layoutNode.getOwner();
                    if (owner != null) {
                        owner.mo20694v(LayoutNodeLayoutDelegate.this.layoutNode, true);
                    }
                    LayoutNodeLayoutDelegate.this.layoutNode.m20143A1();
                    return false;
                }
            }
            this.lookaheadConstraints = Constraints.m23507a(constraints);
            m19786M0(constraints);
            getAlignmentLines().m19921s(false);
            mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$remeasure$2
                /* JADX INFO: renamed from: b */
                public final void m20353b(AlignmentLinesOwner alignmentLinesOwner) {
                    alignmentLinesOwner.getAlignmentLines().m19923u(false);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m20353b((AlignmentLinesOwner) obj);
                    return Unit.f175455a;
                }
            });
            long measuredSize = this.measuredOnce ? getMeasuredSize() : IntSizeKt.m23642a(Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.measuredOnce = true;
            LookaheadDelegate lookaheadDelegate = LayoutNodeLayoutDelegate.this.m20295K().getLookaheadDelegate();
            if (!(lookaheadDelegate != null)) {
                InlineClassHelperKt.m19569b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            LayoutNodeLayoutDelegate.this.m20267T(constraints);
            m19785L0(IntSizeKt.m23642a(lookaheadDelegate.getWidth(), lookaheadDelegate.getHeight()));
            return (IntSize.m23637g(measuredSize) == lookaheadDelegate.getWidth() && IntSize.m23636f(measuredSize) == lookaheadDelegate.getHeight()) ? false : true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\tJ\u000f\u0010 \u001a\u00020\u0007H\u0000¢\u0006\u0004\b \u0010\tJ\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\"\u0010\tJ\u001a\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0018\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0096\u0002¢\u0006\u0004\b-\u0010.J=\u0010/\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u0017H\u0014ø\u0001\u0000¢\u0006\u0004\b/\u00100J*\u00101\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0014ø\u0001\u0000¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u0010\tJ\u0017\u00105\u001a\u00020,2\u0006\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020,2\u0006\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b7\u00106J\u0017\u00109\u001a\u00020,2\u0006\u00108\u001a\u00020,H\u0016¢\u0006\u0004\b9\u00106J\u0017\u0010:\u001a\u00020,2\u0006\u00108\u001a\u00020,H\u0016¢\u0006\u0004\b:\u00106J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\tJ\r\u0010<\u001a\u00020'¢\u0006\u0004\b<\u0010=J\u001b\u0010?\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020,0>H\u0016¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u00072\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\tJ\u000f\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bE\u0010\tJ\r\u0010F\u001a\u00020\u0007¢\u0006\u0004\bF\u0010\tJ\u0015\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020'¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\tR\u0016\u0010M\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010R\u001a\u00020,2\u0006\u0010N\u001a\u00020,8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bO\u0010:\u001a\u0004\bP\u0010QR$\u0010U\u001a\u00020,2\u0006\u0010N\u001a\u00020,8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bS\u0010:\u001a\u0004\bT\u0010QR\u0016\u0010W\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010LR\u0016\u0010Y\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010LR\"\u0010a\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010e\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010L\u001a\u0004\bc\u0010=\"\u0004\bd\u0010IR\u001c\u0010h\u001a\u00020\u00118\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bf\u0010gR)\u0010k\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010lR\u0016\u0010p\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010LR(\u0010x\u001a\u0004\u0018\u00010s2\b\u0010N\u001a\u0004\u0018\u00010s8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR*\u0010{\u001a\u00020'2\u0006\u0010N\u001a\u00020'8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010L\u001a\u0004\bi\u0010=\"\u0004\bz\u0010IR*\u0010~\u001a\u00020'2\u0006\u0010N\u001a\u00020'8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010L\u001a\u0004\b|\u0010=\"\u0004\b}\u0010IR\u001e\u0010\u0083\u0001\u001a\u00020\u007f8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\bb\u0010\u0082\u0001R#\u0010\u0088\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0085\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010\u008c\u0001\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010L\u001a\u0005\b\u008a\u0001\u0010=\"\u0005\b\u008b\u0001\u0010IR'\u0010\u008f\u0001\u001a\u00020'2\u0006\u0010N\u001a\u00020'8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010L\u001a\u0005\b\u008e\u0001\u0010=R\u001e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R'\u0010\u0014\u001a\u00020\u00132\u0006\u0010N\u001a\u00020\u00138\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010o\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010LR*\u0010\u0099\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010jR\u001a\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010lR\u001d\u0010\u009c\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bo\u0010gR\u0018\u0010\u009e\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010oR\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0092\u0001R\u0017\u0010¡\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010LR.\u0010£\u0001\u001a\u00020'2\u0007\u0010¢\u0001\u001a\u00020'8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\bg\u0010L\u001a\u0005\b£\u0001\u0010=\"\u0005\b¤\u0001\u0010IR\u001c\u0010§\u0001\u001a\u0004\u0018\u00010#8Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010«\u0001\u001a\u00030¨\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R#\u0010¯\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0085\u00010¬\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010±\u0001\u001a\u00020,8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010QR\u0016\u0010³\u0001\u001a\u00020,8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010QR\u0019\u0010¶\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006·\u0001"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "Landroidx/compose/ui/node/MotionReferencePlacementDelegate;", "<init>", "(Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;)V", "", "Z0", "()V", "x1", "w1", "e1", "Landroidx/compose/ui/node/LayoutNode;", "node", "S1", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/unit/IntOffset;", C14170v8.h.f104147L, "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "M1", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "L1", "B1", "A1", "v1", "V", "J1", "Landroidx/compose/ui/unit/Constraints;", "constraints", "f0", "(J)Landroidx/compose/ui/layout/Placeable;", "", "N1", "(J)Z", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", "g0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "K0", "(JFLkotlin/jvm/functions/Function1;)V", "I0", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "O1", "height", "a0", "(I)I", "c0", "width", "W", "I", "s1", "T1", "()Z", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/Map;", "block", "h0", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "D", "y1", "forceRequest", "r1", "(Z)V", "E1", "h", "Z", "relayoutWithoutParentInProgress", "<set-?>", "i", "getPreviousPlaceOrder$ui_release", "()I", "previousPlaceOrder", "j", "n1", "placeOrder", CampaignEx.JSON_KEY_AD_K, "measuredOnce", "l", "placedOnce", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "m", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "m1", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "Q1", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "measuredByParent", C13832nb.f102296q, "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "duringAlignmentLinesQuery", "o", "J", "lastPosition", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "lastExplicitLayer", "r", "F", "lastZIndex", "s", "parentDataDirty", "", "t", "Ljava/lang/Object;", "v", "()Ljava/lang/Object;", "parentData", "u", "R1", "isPlaced", "u1", "setPlacedByParent$ui_release", "isPlacedByParent", "Landroidx/compose/ui/node/AlignmentLines;", "w", "Landroidx/compose/ui/node/AlignmentLines;", "()Landroidx/compose/ui/node/AlignmentLines;", "alignmentLines", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "x", "Landroidx/compose/runtime/collection/MutableVector;", "_childDelegates", "y", "getChildDelegatesDirty$ui_release", "P1", "childDelegatesDirty", "z", "j1", "layingOutChildren", "Lkotlin/Function0;", "A", "Lkotlin/jvm/functions/Function0;", "layoutChildrenBlock", "B", "p1", "()F", "C", "onNodePlacedCalled", "placeOuterCoordinatorLayerBlock", "E", "placeOuterCoordinatorLayer", "placeOuterCoordinatorPosition", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "placeOuterCoordinatorZIndex", "H", "placeOuterCoordinatorBlock", "needsCoordinatesUpdate", "new", "isPlacedUnderMotionFrameOfReference", "i0", "i1", "()Landroidx/compose/ui/unit/Constraints;", "lastConstraints", "Landroidx/compose/ui/node/NodeCoordinator;", "X", "()Landroidx/compose/ui/node/NodeCoordinator;", "innerCoordinator", "", "g1", "()Ljava/util/List;", "childDelegates", "x0", "measuredWidth", "u0", "measuredHeight", "O", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "parentAlignmentLinesOwner", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class MeasurePassDelegate extends Placeable implements Measurable, AlignmentLinesOwner, MotionReferencePlacementDelegate {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        private final Function0 layoutChildrenBlock;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        private float zIndex;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        private boolean onNodePlacedCalled;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        private Function1 placeOuterCoordinatorLayerBlock;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        private GraphicsLayer placeOuterCoordinatorLayer;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        private long placeOuterCoordinatorPosition;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata */
        private float placeOuterCoordinatorZIndex;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata */
        private final Function0 placeOuterCoordinatorBlock;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata */
        private boolean needsCoordinatesUpdate;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata */
        private boolean isPlacedUnderMotionFrameOfReference;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean relayoutWithoutParentInProgress;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private boolean measuredOnce;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private boolean placedOnce;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private boolean duringAlignmentLinesQuery;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private long lastPosition;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private Function1 lastLayerBlock;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private GraphicsLayer lastExplicitLayer;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private float lastZIndex;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private boolean parentDataDirty;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private Object parentData;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private boolean isPlaced;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        private boolean isPlacedByParent;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        private final AlignmentLines alignmentLines;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        private final MutableVector _childDelegates;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        private boolean childDelegatesDirty;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        private boolean layingOutChildren;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private int previousPlaceOrder = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private int placeOrder = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private LayoutNode.UsageByParent measuredByParent = LayoutNode.UsageByParent.NotUsed;

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f28475a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f28476b;

            static {
                int[] iArr = new int[LayoutNode.LayoutState.values().length];
                try {
                    iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f28475a = iArr;
                int[] iArr2 = new int[LayoutNode.UsageByParent.values().length];
                try {
                    iArr2[LayoutNode.UsageByParent.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[LayoutNode.UsageByParent.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                f28476b = iArr2;
            }
        }

        public MeasurePassDelegate() {
            IntOffset.Companion companion = IntOffset.INSTANCE;
            this.lastPosition = companion.m23609a();
            this.parentDataDirty = true;
            this.alignmentLines = new LayoutNodeAlignmentLines(this);
            this._childDelegates = new MutableVector(new MeasurePassDelegate[16], 0);
            this.childDelegatesDirty = true;
            this.layoutChildrenBlock = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168253invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168253invoke() {
                    this.f28477g.m20366e1();
                    this.f28477g.mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m20388b(AlignmentLinesOwner alignmentLinesOwner) {
                            alignmentLinesOwner.getAlignmentLines().m19922t(false);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m20388b((AlignmentLinesOwner) obj);
                            return Unit.f175455a;
                        }
                    });
                    this.f28477g.mo19928X().mo20409g1().mo5798p();
                    this.f28477g.m20365Z0();
                    this.f28477g.mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1.2
                        /* JADX INFO: renamed from: b */
                        public final void m20389b(AlignmentLinesOwner alignmentLinesOwner) {
                            alignmentLinesOwner.getAlignmentLines().m19919q(alignmentLinesOwner.getAlignmentLines().getUsedDuringParentLayout());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m20389b((AlignmentLinesOwner) obj);
                            return Unit.f175455a;
                        }
                    });
                }
            };
            this.placeOuterCoordinatorPosition = companion.m23609a();
            this.placeOuterCoordinatorBlock = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinatorBlock$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168254invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168254invoke() {
                    Placeable.PlacementScope placementScope;
                    NodeCoordinator wrappedBy = layoutNodeLayoutDelegate.m20295K().getWrappedBy();
                    if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                        placementScope = LayoutNodeKt.m20266b(layoutNodeLayoutDelegate.layoutNode).getPlacementScope();
                    }
                    Placeable.PlacementScope placementScope2 = placementScope;
                    LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = this;
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNodeLayoutDelegate;
                    Function1 function1 = measurePassDelegate.placeOuterCoordinatorLayerBlock;
                    GraphicsLayer graphicsLayer = measurePassDelegate.placeOuterCoordinatorLayer;
                    if (graphicsLayer != null) {
                        placementScope2.m19817y(layoutNodeLayoutDelegate.m20295K(), measurePassDelegate.placeOuterCoordinatorPosition, graphicsLayer, measurePassDelegate.placeOuterCoordinatorZIndex);
                    } else if (function1 == null) {
                        placementScope2.m19809j(layoutNodeLayoutDelegate.m20295K(), measurePassDelegate.placeOuterCoordinatorPosition, measurePassDelegate.placeOuterCoordinatorZIndex);
                    } else {
                        placementScope2.m19816x(layoutNodeLayoutDelegate.m20295K(), measurePassDelegate.placeOuterCoordinatorPosition, measurePassDelegate.placeOuterCoordinatorZIndex, function1);
                    }
                }
            };
        }

        /* JADX INFO: renamed from: A1 */
        private final void m20354A1() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) content[i3];
                    if (layoutNode2.m20208e0() && layoutNode2.m20212g0() == LayoutNode.UsageByParent.InMeasureBlock && LayoutNode.m20125m1(layoutNode2, null, 1, null)) {
                        LayoutNode.m20137x1(layoutNodeLayoutDelegate.layoutNode, false, false, false, 7, null);
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: renamed from: B1 */
        private final void m20355B1() {
            LayoutNode.UsageByParent intrinsicsUsageByParent;
            LayoutNode.m20137x1(LayoutNodeLayoutDelegate.this.layoutNode, false, false, false, 7, null);
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if (layoutNodeM20224p0 == null || LayoutNodeLayoutDelegate.this.layoutNode.getIntrinsicsUsageByParent() != LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            int i3 = WhenMappings.f28475a[layoutNodeM20224p0.m20194X().ordinal()];
            if (i3 != 1) {
                intrinsicsUsageByParent = i3 != 2 ? layoutNodeM20224p0.getIntrinsicsUsageByParent() : LayoutNode.UsageByParent.InLayoutBlock;
            } else {
                intrinsicsUsageByParent = LayoutNode.UsageByParent.InMeasureBlock;
            }
            layoutNode.m20153E1(intrinsicsUsageByParent);
        }

        /* JADX INFO: renamed from: L1 */
        private final void m20356L1(long position, float zIndex, Function1 layerBlock, GraphicsLayer layer) {
            if (LayoutNodeLayoutDelegate.this.layoutNode.getIsDeactivated()) {
                InlineClassHelperKt.m19568a("place is called on a deactivated node");
            }
            LayoutNodeLayoutDelegate.this.layoutState = LayoutNode.LayoutState.LayingOut;
            this.lastPosition = position;
            this.lastZIndex = zIndex;
            this.lastLayerBlock = layerBlock;
            this.lastExplicitLayer = layer;
            this.placedOnce = true;
            this.onNodePlacedCalled = false;
            Owner ownerM20266b = LayoutNodeKt.m20266b(LayoutNodeLayoutDelegate.this.layoutNode);
            if (LayoutNodeLayoutDelegate.this.getLayoutPending() || !getIsPlaced()) {
                getAlignmentLines().m19920r(false);
                LayoutNodeLayoutDelegate.this.m20307Y(false);
                this.placeOuterCoordinatorLayerBlock = layerBlock;
                this.placeOuterCoordinatorPosition = position;
                this.placeOuterCoordinatorZIndex = zIndex;
                this.placeOuterCoordinatorLayer = layer;
                ownerM20266b.getSnapshotObserver().m20704c(LayoutNodeLayoutDelegate.this.layoutNode, false, this.placeOuterCoordinatorBlock);
            } else {
                LayoutNodeLayoutDelegate.this.m20295K().m20589P2(position, zIndex, layerBlock, layer);
                m20370J1();
            }
            LayoutNodeLayoutDelegate.this.layoutState = LayoutNode.LayoutState.Idle;
        }

        /* JADX INFO: renamed from: M1 */
        private final void m20357M1(long position, float zIndex, Function1 layerBlock, GraphicsLayer layer) {
            Placeable.PlacementScope placementScope;
            this.isPlacedByParent = true;
            if (!IntOffset.m23600g(position, this.lastPosition) || this.needsCoordinatesUpdate) {
                if (LayoutNodeLayoutDelegate.this.getCoordinatesAccessedDuringModifierPlacement() || LayoutNodeLayoutDelegate.this.getCoordinatesAccessedDuringPlacement() || this.needsCoordinatesUpdate) {
                    LayoutNodeLayoutDelegate.this.layoutPending = true;
                    this.needsCoordinatesUpdate = false;
                }
                m20387y1();
            }
            if (LayoutNodeLayoutDelegateKt.m20391a(LayoutNodeLayoutDelegate.this.layoutNode)) {
                NodeCoordinator wrappedBy = LayoutNodeLayoutDelegate.this.m20295K().getWrappedBy();
                if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                    placementScope = LayoutNodeKt.m20266b(LayoutNodeLayoutDelegate.this.layoutNode).getPlacementScope();
                }
                Placeable.PlacementScope placementScope2 = placementScope;
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.getLookaheadPassDelegate();
                Intrinsics.m151741g(lookaheadPassDelegate);
                LayoutNode layoutNodeM20224p0 = layoutNodeLayoutDelegate.layoutNode.m20224p0();
                if (layoutNodeM20224p0 != null) {
                    layoutNodeM20224p0.getLayoutDelegate().nextChildLookaheadPlaceOrder = 0;
                }
                lookaheadPassDelegate.m20335J1(Integer.MAX_VALUE);
                Placeable.PlacementScope.m19798i(placementScope2, lookaheadPassDelegate, IntOffset.m23601h(position), IntOffset.m23602i(position), 0.0f, 4, null);
            }
            LookaheadPassDelegate lookaheadPassDelegate2 = LayoutNodeLayoutDelegate.this.getLookaheadPassDelegate();
            if ((lookaheadPassDelegate2 == null || lookaheadPassDelegate2.getPlacedOnce()) ? false : true) {
                InlineClassHelperKt.m19569b("Error: Placement happened before lookahead.");
            }
            m20356L1(position, zIndex, layerBlock, layer);
        }

        /* JADX INFO: renamed from: S1 */
        private final void m20360S1(LayoutNode node) {
            LayoutNode.UsageByParent usageByParent;
            LayoutNode layoutNodeM20224p0 = node.m20224p0();
            if (layoutNodeM20224p0 == null) {
                this.measuredByParent = LayoutNode.UsageByParent.NotUsed;
                return;
            }
            if (!(this.measuredByParent == LayoutNode.UsageByParent.NotUsed || node.getCanMultiMeasure())) {
                InlineClassHelperKt.m19569b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i3 = WhenMappings.f28475a[layoutNodeM20224p0.m20194X().ordinal()];
            if (i3 == 1) {
                usageByParent = LayoutNode.UsageByParent.InMeasureBlock;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + layoutNodeM20224p0.m20194X());
                }
                usageByParent = LayoutNode.UsageByParent.InLayoutBlock;
            }
            this.measuredByParent = usageByParent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Z0 */
        public final void m20365Z0() {
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) content[i3];
                    if (layoutNode2.m20206d0().previousPlaceOrder != layoutNode2.m20226q0()) {
                        layoutNode.m20215i1();
                        layoutNode.m20152E0();
                        if (layoutNode2.m20226q0() == Integer.MAX_VALUE) {
                            layoutNode2.m20206d0().m20368x1();
                        }
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e1 */
        public final void m20366e1() {
            LayoutNodeLayoutDelegate.this.nextChildPlaceOrder = 0;
            MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    MeasurePassDelegate measurePassDelegateM20206d0 = ((LayoutNode) content[i3]).m20206d0();
                    measurePassDelegateM20206d0.previousPlaceOrder = measurePassDelegateM20206d0.placeOrder;
                    measurePassDelegateM20206d0.placeOrder = Integer.MAX_VALUE;
                    measurePassDelegateM20206d0.isPlacedByParent = false;
                    if (measurePassDelegateM20206d0.measuredByParent == LayoutNode.UsageByParent.InLayoutBlock) {
                        measurePassDelegateM20206d0.measuredByParent = LayoutNode.UsageByParent.NotUsed;
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: renamed from: w1 */
        private final void m20367w1() {
            boolean isPlaced = getIsPlaced();
            m20375R1(true);
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            if (!isPlaced) {
                if (layoutNode.m20208e0()) {
                    LayoutNode.m20137x1(layoutNode, true, false, false, 6, null);
                } else if (layoutNode.m20198Z()) {
                    LayoutNode.m20132t1(layoutNode, true, false, false, 6, null);
                }
            }
            NodeCoordinator wrapped = layoutNode.m20182Q().getWrapped();
            for (NodeCoordinator nodeCoordinatorM20220n0 = layoutNode.m20220n0(); !Intrinsics.m151739e(nodeCoordinatorM20220n0, wrapped) && nodeCoordinatorM20220n0 != null; nodeCoordinatorM20220n0 = nodeCoordinatorM20220n0.getWrapped()) {
                if (nodeCoordinatorM20220n0.getLastLayerDrawingWasSkipped()) {
                    nodeCoordinatorM20220n0.m20579C2();
                }
            }
            MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) content[i3];
                    if (layoutNode2.m20226q0() != Integer.MAX_VALUE) {
                        layoutNode2.m20206d0().m20367w1();
                        layoutNode.m20240y1(layoutNode2);
                    }
                    i3++;
                } while (i3 < size);
            }
        }

        /* JADX INFO: renamed from: x1 */
        private final void m20368x1() {
            if (getIsPlaced()) {
                int i3 = 0;
                m20375R1(false);
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
                NodeCoordinator wrapped = layoutNode.m20182Q().getWrapped();
                for (NodeCoordinator nodeCoordinatorM20220n0 = layoutNode.m20220n0(); !Intrinsics.m151739e(nodeCoordinatorM20220n0, wrapped) && nodeCoordinatorM20220n0 != null; nodeCoordinatorM20220n0 = nodeCoordinatorM20220n0.getWrapped()) {
                    nodeCoordinatorM20220n0.m20591S2();
                }
                MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
                int size = mutableVectorM20238x0.getSize();
                if (size > 0) {
                    Object[] content = mutableVectorM20238x0.getContent();
                    do {
                        ((LayoutNode) content[i3]).m20206d0().m20368x1();
                        i3++;
                    } while (i3 < size);
                }
            }
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: D */
        public void mo19925D() {
            LayoutNode.m20137x1(LayoutNodeLayoutDelegate.this.layoutNode, false, false, false, 7, null);
        }

        /* JADX INFO: renamed from: E1 */
        public final void m20369E1() {
            this.placeOrder = Integer.MAX_VALUE;
            this.previousPlaceOrder = Integer.MAX_VALUE;
            m20375R1(false);
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: I */
        public int mo19633I(int width) {
            m20355B1();
            return LayoutNodeLayoutDelegate.this.m20295K().mo19633I(width);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: I0 */
        public void mo19784I0(long position, float zIndex, GraphicsLayer layer) {
            m20357M1(position, zIndex, null, layer);
        }

        /* JADX INFO: renamed from: J1 */
        public final void m20370J1() {
            this.onNodePlacedCalled = true;
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            float zIndex = mo19928X().getZIndex();
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            NodeCoordinator nodeCoordinatorM20220n0 = layoutNode.m20220n0();
            NodeCoordinator nodeCoordinatorM20182Q = layoutNode.m20182Q();
            while (nodeCoordinatorM20220n0 != nodeCoordinatorM20182Q) {
                Intrinsics.m151742h(nodeCoordinatorM20220n0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinatorM20220n0;
                zIndex += layoutModifierNodeCoordinator.getZIndex();
                nodeCoordinatorM20220n0 = layoutModifierNodeCoordinator.getWrapped();
            }
            if (zIndex != this.zIndex) {
                this.zIndex = zIndex;
                if (layoutNodeM20224p0 != null) {
                    layoutNodeM20224p0.m20215i1();
                }
                if (layoutNodeM20224p0 != null) {
                    layoutNodeM20224p0.m20152E0();
                }
            }
            if (!getIsPlaced()) {
                if (layoutNodeM20224p0 != null) {
                    layoutNodeM20224p0.m20152E0();
                }
                m20367w1();
                if (this.relayoutWithoutParentInProgress && layoutNodeM20224p0 != null) {
                    LayoutNode.m20134v1(layoutNodeM20224p0, false, 1, null);
                }
            }
            if (layoutNodeM20224p0 == null) {
                this.placeOrder = 0;
            } else if (!this.relayoutWithoutParentInProgress && layoutNodeM20224p0.m20194X() == LayoutNode.LayoutState.LayingOut) {
                if (!(this.placeOrder == Integer.MAX_VALUE)) {
                    InlineClassHelperKt.m19569b("Place was called on a node which was placed already");
                }
                this.placeOrder = layoutNodeM20224p0.getLayoutDelegate().nextChildPlaceOrder;
                layoutNodeM20224p0.getLayoutDelegate().nextChildPlaceOrder++;
            }
            mo19927V();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: K0 */
        public void mo19639K0(long position, float zIndex, Function1 layerBlock) {
            m20357M1(position, zIndex, layerBlock, null);
        }

        /* JADX INFO: renamed from: N1 */
        public final boolean m20371N1(long constraints) {
            if (LayoutNodeLayoutDelegate.this.layoutNode.getIsDeactivated()) {
                InlineClassHelperKt.m19568a("measure is called on a deactivated node");
            }
            Owner ownerM20266b = LayoutNodeKt.m20266b(LayoutNodeLayoutDelegate.this.layoutNode);
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            boolean z2 = true;
            LayoutNodeLayoutDelegate.this.layoutNode.m20145B1(LayoutNodeLayoutDelegate.this.layoutNode.getCanMultiMeasure() || (layoutNodeM20224p0 != null && layoutNodeM20224p0.getCanMultiMeasure()));
            if (!LayoutNodeLayoutDelegate.this.layoutNode.m20208e0() && Constraints.m23512f(getMeasurementConstraints(), constraints)) {
                AbstractC1643d.m20758b(ownerM20266b, LayoutNodeLayoutDelegate.this.layoutNode, false, 2, null);
                LayoutNodeLayoutDelegate.this.layoutNode.m20143A1();
                return false;
            }
            getAlignmentLines().m19921s(false);
            mo19929h0(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$remeasure$2
                /* JADX INFO: renamed from: b */
                public final void m20390b(AlignmentLinesOwner alignmentLinesOwner) {
                    alignmentLinesOwner.getAlignmentLines().m19923u(false);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m20390b((AlignmentLinesOwner) obj);
                    return Unit.f175455a;
                }
            });
            this.measuredOnce = true;
            long jMo19651a = LayoutNodeLayoutDelegate.this.m20295K().mo19651a();
            m19786M0(constraints);
            LayoutNodeLayoutDelegate.this.m20268U(constraints);
            if (IntSize.m23635e(LayoutNodeLayoutDelegate.this.m20295K().mo19651a(), jMo19651a) && LayoutNodeLayoutDelegate.this.m20295K().getWidth() == getWidth() && LayoutNodeLayoutDelegate.this.m20295K().getHeight() == getHeight()) {
                z2 = false;
            }
            m19785L0(IntSizeKt.m23642a(LayoutNodeLayoutDelegate.this.m20295K().getWidth(), LayoutNodeLayoutDelegate.this.m20295K().getHeight()));
            return z2;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: O */
        public AlignmentLinesOwner mo19926O() {
            LayoutNodeLayoutDelegate layoutDelegate;
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if (layoutNodeM20224p0 == null || (layoutDelegate = layoutNodeM20224p0.getLayoutDelegate()) == null) {
                return null;
            }
            return layoutDelegate.m20313r();
        }

        /* JADX INFO: renamed from: O1 */
        public final void m20372O1() {
            LayoutNode layoutNodeM20224p0;
            try {
                this.relayoutWithoutParentInProgress = true;
                if (!this.placedOnce) {
                    InlineClassHelperKt.m19569b("replace called on unplaced item");
                }
                boolean isPlaced = getIsPlaced();
                m20356L1(this.lastPosition, this.lastZIndex, this.lastLayerBlock, this.lastExplicitLayer);
                if (isPlaced && !this.onNodePlacedCalled && (layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0()) != null) {
                    LayoutNode.m20134v1(layoutNodeM20224p0, false, 1, null);
                }
            } finally {
                this.relayoutWithoutParentInProgress = false;
            }
        }

        /* JADX INFO: renamed from: P1 */
        public final void m20373P1(boolean z2) {
            this.childDelegatesDirty = z2;
        }

        /* JADX INFO: renamed from: Q1 */
        public final void m20374Q1(LayoutNode.UsageByParent usageByParent) {
            this.measuredByParent = usageByParent;
        }

        /* JADX INFO: renamed from: R1 */
        public void m20375R1(boolean z2) {
            this.isPlaced = z2;
        }

        /* JADX INFO: renamed from: T1 */
        public final boolean m20376T1() {
            if ((getParentData() == null && LayoutNodeLayoutDelegate.this.m20295K().getParentData() == null) || !this.parentDataDirty) {
                return false;
            }
            this.parentDataDirty = false;
            this.parentData = LayoutNodeLayoutDelegate.this.m20295K().getParentData();
            return true;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: V */
        public void mo19927V() {
            this.layingOutChildren = true;
            getAlignmentLines().m19917o();
            if (LayoutNodeLayoutDelegate.this.getLayoutPending()) {
                m20354A1();
            }
            if (LayoutNodeLayoutDelegate.this.layoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !mo19928X().getIsPlacingForAlignment() && LayoutNodeLayoutDelegate.this.getLayoutPending())) {
                LayoutNodeLayoutDelegate.this.layoutPending = false;
                LayoutNode.LayoutState layoutState = LayoutNodeLayoutDelegate.this.getLayoutState();
                LayoutNodeLayoutDelegate.this.layoutState = LayoutNode.LayoutState.LayingOut;
                LayoutNodeLayoutDelegate.this.m20308Z(false);
                LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
                LayoutNodeKt.m20266b(layoutNode).getSnapshotObserver().m20705e(layoutNode, false, this.layoutChildrenBlock);
                LayoutNodeLayoutDelegate.this.layoutState = layoutState;
                if (mo19928X().getIsPlacingForAlignment() && LayoutNodeLayoutDelegate.this.getCoordinatesAccessedDuringPlacement()) {
                    requestLayout();
                }
                LayoutNodeLayoutDelegate.this.layoutPendingForAlignment = false;
            }
            if (getAlignmentLines().getUsedDuringParentLayout()) {
                getAlignmentLines().m19919q(true);
            }
            if (getAlignmentLines().getDirty() && getAlignmentLines().m19913k()) {
                getAlignmentLines().m19916n();
            }
            this.layingOutChildren = false;
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: W */
        public int mo19634W(int width) {
            m20355B1();
            return LayoutNodeLayoutDelegate.this.m20295K().mo19634W(width);
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: X */
        public NodeCoordinator mo19928X() {
            return LayoutNodeLayoutDelegate.this.layoutNode.m20182Q();
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: a0 */
        public int mo19635a0(int height) {
            m20355B1();
            return LayoutNodeLayoutDelegate.this.m20295K().mo19635a0(height);
        }

        @Override // androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: c0 */
        public int mo19636c0(int height) {
            m20355B1();
            return LayoutNodeLayoutDelegate.this.m20295K().mo19636c0(height);
        }

        @Override // androidx.compose.p005ui.layout.Measurable
        /* JADX INFO: renamed from: f0 */
        public Placeable mo19637f0(long constraints) {
            LayoutNode.UsageByParent intrinsicsUsageByParent = LayoutNodeLayoutDelegate.this.layoutNode.getIntrinsicsUsageByParent();
            LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
            if (intrinsicsUsageByParent == usageByParent) {
                LayoutNodeLayoutDelegate.this.layoutNode.m20235v();
            }
            if (LayoutNodeLayoutDelegateKt.m20391a(LayoutNodeLayoutDelegate.this.layoutNode)) {
                LookaheadPassDelegate lookaheadPassDelegate = LayoutNodeLayoutDelegate.this.getLookaheadPassDelegate();
                Intrinsics.m151741g(lookaheadPassDelegate);
                lookaheadPassDelegate.m20334E1(usageByParent);
                lookaheadPassDelegate.mo19637f0(constraints);
            }
            m20360S1(LayoutNodeLayoutDelegate.this.layoutNode);
            m20371N1(constraints);
            return this;
        }

        @Override // androidx.compose.p005ui.layout.Measured
        /* JADX INFO: renamed from: g0 */
        public int mo19640g0(AlignmentLine alignmentLine) {
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            if ((layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20194X() : null) == LayoutNode.LayoutState.Measuring) {
                getAlignmentLines().m19923u(true);
            } else {
                LayoutNode layoutNodeM20224p1 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
                if ((layoutNodeM20224p1 != null ? layoutNodeM20224p1.m20194X() : null) == LayoutNode.LayoutState.LayingOut) {
                    getAlignmentLines().m19922t(true);
                }
            }
            this.duringAlignmentLinesQuery = true;
            int iMo19640g0 = LayoutNodeLayoutDelegate.this.m20295K().mo19640g0(alignmentLine);
            this.duringAlignmentLinesQuery = false;
            return iMo19640g0;
        }

        /* JADX INFO: renamed from: g1 */
        public final List m20377g1() {
            LayoutNodeLayoutDelegate.this.layoutNode.m20175M1();
            if (!this.childDelegatesDirty) {
                return this._childDelegates.m16064g();
            }
            LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.layoutNode;
            MutableVector mutableVector = this._childDelegates;
            MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) content[i3];
                    if (mutableVector.getSize() <= i3) {
                        mutableVector.m16059b(layoutNode2.getLayoutDelegate().getMeasurePassDelegate());
                    } else {
                        mutableVector.m16082y(i3, layoutNode2.getLayoutDelegate().getMeasurePassDelegate());
                    }
                    i3++;
                } while (i3 < size);
            }
            mutableVector.m16080w(layoutNode.m20159H().size(), mutableVector.getSize());
            this.childDelegatesDirty = false;
            return this._childDelegates.m16064g();
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: h0 */
        public void mo19929h0(Function1 block) {
            MutableVector mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0();
            int size = mutableVectorM20238x0.getSize();
            if (size > 0) {
                Object[] content = mutableVectorM20238x0.getContent();
                int i3 = 0;
                do {
                    block.invoke(((LayoutNode) content[i3]).getLayoutDelegate().m20313r());
                    i3++;
                } while (i3 < size);
            }
        }

        @Override // androidx.compose.p005ui.node.MotionReferencePlacementDelegate
        /* JADX INFO: renamed from: i0 */
        public void mo20343i0(boolean z2) {
            boolean isPlacedUnderMotionFrameOfReference = LayoutNodeLayoutDelegate.this.m20295K().getIsPlacedUnderMotionFrameOfReference();
            if (z2 != isPlacedUnderMotionFrameOfReference) {
                LayoutNodeLayoutDelegate.this.m20295K().mo20343i0(isPlacedUnderMotionFrameOfReference);
                this.needsCoordinatesUpdate = true;
            }
            this.isPlacedUnderMotionFrameOfReference = z2;
        }

        /* JADX INFO: renamed from: i1 */
        public final Constraints m20378i1() {
            if (this.measuredOnce) {
                return Constraints.m23507a(getMeasurementConstraints());
            }
            return null;
        }

        /* JADX INFO: renamed from: j1, reason: from getter */
        public final boolean getLayingOutChildren() {
            return this.layingOutChildren;
        }

        /* JADX INFO: renamed from: m1, reason: from getter */
        public final LayoutNode.UsageByParent getMeasuredByParent() {
            return this.measuredByParent;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: n, reason: from getter */
        public AlignmentLines getAlignmentLines() {
            return this.alignmentLines;
        }

        /* JADX INFO: renamed from: n1, reason: from getter */
        public final int getPlaceOrder() {
            return this.placeOrder;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: p, reason: from getter */
        public boolean getIsPlaced() {
            return this.isPlaced;
        }

        /* JADX INFO: renamed from: p1, reason: from getter */
        public final float getZIndex() {
            return this.zIndex;
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        /* JADX INFO: renamed from: q */
        public Map mo19932q() {
            if (!this.duringAlignmentLinesQuery) {
                if (LayoutNodeLayoutDelegate.this.getLayoutState() == LayoutNode.LayoutState.Measuring) {
                    getAlignmentLines().m19921s(true);
                    if (getAlignmentLines().getDirty()) {
                        LayoutNodeLayoutDelegate.this.m20299O();
                    }
                } else {
                    getAlignmentLines().m19920r(true);
                }
            }
            mo19928X().m20419y1(true);
            mo19927V();
            mo19928X().m20419y1(false);
            return getAlignmentLines().getAlignmentLineMap();
        }

        /* JADX INFO: renamed from: r1 */
        public final void m20383r1(boolean forceRequest) {
            LayoutNode layoutNode;
            LayoutNode layoutNodeM20224p0 = LayoutNodeLayoutDelegate.this.layoutNode.m20224p0();
            LayoutNode.UsageByParent intrinsicsUsageByParent = LayoutNodeLayoutDelegate.this.layoutNode.getIntrinsicsUsageByParent();
            if (layoutNodeM20224p0 == null || intrinsicsUsageByParent == LayoutNode.UsageByParent.NotUsed) {
                return;
            }
            do {
                layoutNode = layoutNodeM20224p0;
                if (layoutNode.getIntrinsicsUsageByParent() != intrinsicsUsageByParent) {
                    break;
                } else {
                    layoutNodeM20224p0 = layoutNode.m20224p0();
                }
            } while (layoutNodeM20224p0 != null);
            int i3 = WhenMappings.f28476b[intrinsicsUsageByParent.ordinal()];
            if (i3 == 1) {
                LayoutNode.m20137x1(layoutNode, forceRequest, false, false, 6, null);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                layoutNode.m20234u1(forceRequest);
            }
        }

        @Override // androidx.compose.p005ui.node.AlignmentLinesOwner
        public void requestLayout() {
            LayoutNode.m20134v1(LayoutNodeLayoutDelegate.this.layoutNode, false, 1, null);
        }

        /* JADX INFO: renamed from: s1 */
        public final void m20384s1() {
            this.parentDataDirty = true;
        }

        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: u0 */
        public int mo19789u0() {
            return LayoutNodeLayoutDelegate.this.m20295K().mo19789u0();
        }

        /* JADX INFO: renamed from: u1, reason: from getter */
        public final boolean getIsPlacedByParent() {
            return this.isPlacedByParent;
        }

        @Override // androidx.compose.p005ui.layout.Placeable, androidx.compose.p005ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: v, reason: from getter */
        public Object getParentData() {
            return this.parentData;
        }

        /* JADX INFO: renamed from: v1 */
        public final void m20386v1() {
            LayoutNodeLayoutDelegate.this.detachedFromParentLookaheadPass = true;
        }

        @Override // androidx.compose.p005ui.layout.Placeable
        /* JADX INFO: renamed from: x0 */
        public int mo19791x0() {
            return LayoutNodeLayoutDelegate.this.m20295K().mo19791x0();
        }

        /* JADX INFO: renamed from: y1 */
        public final void m20387y1() {
            MutableVector mutableVectorM20238x0;
            int size;
            if (LayoutNodeLayoutDelegate.this.getChildrenAccessingCoordinatesDuringPlacement() <= 0 || (size = (mutableVectorM20238x0 = LayoutNodeLayoutDelegate.this.layoutNode.m20238x0()).getSize()) <= 0) {
                return;
            }
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                LayoutNode layoutNode = (LayoutNode) content[i3];
                LayoutNodeLayoutDelegate layoutDelegate = layoutNode.getLayoutDelegate();
                if ((layoutDelegate.getCoordinatesAccessedDuringPlacement() || layoutDelegate.getCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.getLayoutPending()) {
                    LayoutNode.m20134v1(layoutNode, false, 1, null);
                }
                layoutDelegate.getMeasurePassDelegate().m20387y1();
                i3++;
            } while (i3 < size);
        }
    }

    public LayoutNodeLayoutDelegate(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final void m20267T(final long constraints) {
        this.layoutState = LayoutNode.LayoutState.LookaheadMeasuring;
        this.lookaheadMeasurePending = false;
        OwnerSnapshotObserver.m20701h(LayoutNodeKt.m20266b(this.layoutNode).getSnapshotObserver(), this.layoutNode, false, new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$performLookaheadMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168255invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168255invoke() {
                LookaheadDelegate lookaheadDelegate = this.f28483g.m20295K().getLookaheadDelegate();
                Intrinsics.m151741g(lookaheadDelegate);
                lookaheadDelegate.mo19637f0(constraints);
            }
        }, 2, null);
        m20300P();
        if (LayoutNodeLayoutDelegateKt.m20391a(this.layoutNode)) {
            m20299O();
        } else {
            m20302R();
        }
        this.layoutState = LayoutNode.LayoutState.Idle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m20268U(long constraints) {
        LayoutNode.LayoutState layoutState = this.layoutState;
        LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.Idle;
        if (!(layoutState == layoutState2)) {
            InlineClassHelperKt.m19569b("layout state is not idle before measure starts");
        }
        LayoutNode.LayoutState layoutState3 = LayoutNode.LayoutState.Measuring;
        this.layoutState = layoutState3;
        this.measurePending = false;
        this.performMeasureConstraints = constraints;
        LayoutNodeKt.m20266b(this.layoutNode).getSnapshotObserver().m20706g(this.layoutNode, false, this.performMeasureBlock);
        if (this.layoutState == layoutState3) {
            m20299O();
            this.layoutState = layoutState2;
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getLayoutPending() {
        return this.layoutPending;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final LayoutNode.LayoutState getLayoutState() {
        return this.layoutState;
    }

    /* JADX INFO: renamed from: C */
    public final AlignmentLinesOwner m20287C() {
        return this.lookaheadPassDelegate;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
        return this.lookaheadCoordinatesAccessedDuringModifierPlacement;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
        return this.lookaheadCoordinatesAccessedDuringPlacement;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getLookaheadLayoutPending() {
        return this.lookaheadLayoutPending;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getLookaheadMeasurePending() {
        return this.lookaheadMeasurePending;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final LookaheadPassDelegate getLookaheadPassDelegate() {
        return this.lookaheadPassDelegate;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final MeasurePassDelegate getMeasurePassDelegate() {
        return this.measurePassDelegate;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final boolean getMeasurePending() {
        return this.measurePending;
    }

    /* JADX INFO: renamed from: K */
    public final NodeCoordinator m20295K() {
        return this.layoutNode.getNodes().getOuterCoordinator();
    }

    /* JADX INFO: renamed from: L */
    public final int m20296L() {
        return this.measurePassDelegate.getWidth();
    }

    /* JADX INFO: renamed from: M */
    public final void m20297M() {
        this.measurePassDelegate.m20384s1();
        LookaheadPassDelegate lookaheadPassDelegate = this.lookaheadPassDelegate;
        if (lookaheadPassDelegate != null) {
            lookaheadPassDelegate.m20346m1();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m20298N() {
        this.measurePassDelegate.m20373P1(true);
        LookaheadPassDelegate lookaheadPassDelegate = this.lookaheadPassDelegate;
        if (lookaheadPassDelegate != null) {
            lookaheadPassDelegate.m20333B1(true);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m20299O() {
        this.layoutPending = true;
        this.layoutPendingForAlignment = true;
    }

    /* JADX INFO: renamed from: P */
    public final void m20300P() {
        this.lookaheadLayoutPending = true;
        this.lookaheadLayoutPendingForAlignment = true;
    }

    /* JADX INFO: renamed from: Q */
    public final void m20301Q() {
        this.lookaheadMeasurePending = true;
    }

    /* JADX INFO: renamed from: R */
    public final void m20302R() {
        this.measurePending = true;
    }

    /* JADX INFO: renamed from: S */
    public final void m20303S() {
        LayoutNode.LayoutState layoutStateM20194X = this.layoutNode.m20194X();
        if (layoutStateM20194X == LayoutNode.LayoutState.LayingOut || layoutStateM20194X == LayoutNode.LayoutState.LookaheadLayingOut) {
            if (this.measurePassDelegate.getLayingOutChildren()) {
                m20308Z(true);
            } else {
                m20307Y(true);
            }
        }
        if (layoutStateM20194X == LayoutNode.LayoutState.LookaheadLayingOut) {
            LookaheadPassDelegate lookaheadPassDelegate = this.lookaheadPassDelegate;
            if (lookaheadPassDelegate == null || !lookaheadPassDelegate.getLayingOutChildren()) {
                m20309a0(true);
            } else {
                m20310b0(true);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m20304V() {
        AlignmentLines alignmentLines;
        this.measurePassDelegate.getAlignmentLines().m19918p();
        LookaheadPassDelegate lookaheadPassDelegate = this.lookaheadPassDelegate;
        if (lookaheadPassDelegate == null || (alignmentLines = lookaheadPassDelegate.getAlignmentLines()) == null) {
            return;
        }
        alignmentLines.m19918p();
    }

    /* JADX INFO: renamed from: W */
    public final void m20305W(int i3) {
        int i4 = this.childrenAccessingCoordinatesDuringPlacement;
        this.childrenAccessingCoordinatesDuringPlacement = i3;
        if ((i4 == 0) != (i3 == 0)) {
            LayoutNode layoutNodeM20224p0 = this.layoutNode.m20224p0();
            LayoutNodeLayoutDelegate layoutDelegate = layoutNodeM20224p0 != null ? layoutNodeM20224p0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i3 == 0) {
                    layoutDelegate.m20305W(layoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.m20305W(layoutDelegate.childrenAccessingCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m20306X(int i3) {
        int i4 = this.childrenAccessingLookaheadCoordinatesDuringPlacement;
        this.childrenAccessingLookaheadCoordinatesDuringPlacement = i3;
        if ((i4 == 0) != (i3 == 0)) {
            LayoutNode layoutNodeM20224p0 = this.layoutNode.m20224p0();
            LayoutNodeLayoutDelegate layoutDelegate = layoutNodeM20224p0 != null ? layoutNodeM20224p0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i3 == 0) {
                    layoutDelegate.m20306X(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.m20306X(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m20307Y(boolean z2) {
        if (this.coordinatesAccessedDuringModifierPlacement != z2) {
            this.coordinatesAccessedDuringModifierPlacement = z2;
            if (z2 && !this.coordinatesAccessedDuringPlacement) {
                m20305W(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z2 || this.coordinatesAccessedDuringPlacement) {
                    return;
                }
                m20305W(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m20308Z(boolean z2) {
        if (this.coordinatesAccessedDuringPlacement != z2) {
            this.coordinatesAccessedDuringPlacement = z2;
            if (z2 && !this.coordinatesAccessedDuringModifierPlacement) {
                m20305W(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z2 || this.coordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                m20305W(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m20309a0(boolean z2) {
        if (this.lookaheadCoordinatesAccessedDuringModifierPlacement != z2) {
            this.lookaheadCoordinatesAccessedDuringModifierPlacement = z2;
            if (z2 && !this.lookaheadCoordinatesAccessedDuringPlacement) {
                m20306X(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z2 || this.lookaheadCoordinatesAccessedDuringPlacement) {
                    return;
                }
                m20306X(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m20310b0(boolean z2) {
        if (this.lookaheadCoordinatesAccessedDuringPlacement != z2) {
            this.lookaheadCoordinatesAccessedDuringPlacement = z2;
            if (z2 && !this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                m20306X(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z2 || this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                m20306X(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m20311c0() {
        LayoutNode layoutNodeM20224p0;
        if (this.measurePassDelegate.m20376T1() && (layoutNodeM20224p0 = this.layoutNode.m20224p0()) != null) {
            LayoutNode.m20137x1(layoutNodeM20224p0, false, false, false, 7, null);
        }
        LookaheadPassDelegate lookaheadPassDelegate = this.lookaheadPassDelegate;
        if (lookaheadPassDelegate == null || !lookaheadPassDelegate.m20337N1()) {
            return;
        }
        if (LayoutNodeLayoutDelegateKt.m20391a(this.layoutNode)) {
            LayoutNode layoutNodeM20224p1 = this.layoutNode.m20224p0();
            if (layoutNodeM20224p1 != null) {
                LayoutNode.m20137x1(layoutNodeM20224p1, false, false, false, 7, null);
                return;
            }
            return;
        }
        LayoutNode layoutNodeM20224p2 = this.layoutNode.m20224p0();
        if (layoutNodeM20224p2 != null) {
            LayoutNode.m20132t1(layoutNodeM20224p2, false, false, false, 7, null);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m20312q() {
        if (this.lookaheadPassDelegate == null) {
            this.lookaheadPassDelegate = new LookaheadPassDelegate();
        }
    }

    /* JADX INFO: renamed from: r */
    public final AlignmentLinesOwner m20313r() {
        return this.measurePassDelegate;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final int getChildrenAccessingCoordinatesDuringPlacement() {
        return this.childrenAccessingCoordinatesDuringPlacement;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
        return this.childrenAccessingLookaheadCoordinatesDuringPlacement;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
        return this.coordinatesAccessedDuringModifierPlacement;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getCoordinatesAccessedDuringPlacement() {
        return this.coordinatesAccessedDuringPlacement;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getDetachedFromParentLookaheadPass() {
        return this.detachedFromParentLookaheadPass;
    }

    /* JADX INFO: renamed from: x */
    public final int m20319x() {
        return this.measurePassDelegate.getHeight();
    }

    /* JADX INFO: renamed from: y */
    public final Constraints m20320y() {
        return this.measurePassDelegate.m20378i1();
    }

    /* JADX INFO: renamed from: z */
    public final Constraints m20321z() {
        LookaheadPassDelegate lookaheadPassDelegate = this.lookaheadPassDelegate;
        if (lookaheadPassDelegate != null) {
            return lookaheadPassDelegate.getLookaheadConstraints();
        }
        return null;
    }
}
