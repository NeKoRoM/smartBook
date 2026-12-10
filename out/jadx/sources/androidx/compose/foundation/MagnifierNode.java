package androidx.compose.foundation;

import android.view.View;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.node.AbstractC1640a;
import androidx.compose.p005ui.node.AbstractC1645f;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatableNode_androidKt;
import androidx.compose.p005ui.node.DrawModifierNode;
import androidx.compose.p005ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpSize;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14207w8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u009b\u0001\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0092\u0001\u0010 \u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0013\u0010&\u001a\u00020\r*\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020\r*\u00020,H\u0016¢\u0006\u0004\b-\u0010.R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R5\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bL\u0010<\u001a\u0004\bM\u0010>\"\u0004\bN\u0010@R(\u0010\u0016\u001a\u00020\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bO\u0010<\u001a\u0004\bP\u0010>\"\u0004\bQ\u0010@R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010A\u001a\u0004\bS\u0010C\"\u0004\bT\u0010ER\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR/\u0010k\u001a\u0004\u0018\u00010(2\b\u0010f\u001a\u0004\u0018\u00010(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\b5\u0010i\"\u0004\bj\u0010+R\u001e\u0010o\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010q\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bp\u0010GR\u001e\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b<\u0010sR\u001e\u0010x\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u001a\u0010z\u001a\u00020\b8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\by\u0010I\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006{"}, m150671d2 = {"Landroidx/compose/foundation/MagnifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Landroidx/compose/ui/unit/DpSize;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Landroidx/compose/ui/unit/Dp;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "platformMagnifierFactory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "x2", "()V", "A2", "B2", "z2", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/PlatformMagnifierFactory;)V", "b2", "c2", "Y0", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "M", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "getSourceCenter", "()Lkotlin/jvm/functions/Function1;", "setSourceCenter", "(Lkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_KEY_AD_Q, "getMagnifierCenter", "setMagnifierCenter", "r", "getOnSizeChanged", "setOnSizeChanged", "s", "F", "getZoom", "()F", "setZoom", "(F)V", "Z", "getUseTextDefault", "()Z", "setUseTextDefault", "(Z)V", "u", "J", "getSize-MYxV2XQ", "()J", "setSize-EaSLcWc", "(J)V", "v", "getCornerRadius-D9Ej5fM", "setCornerRadius-0680j_4", "w", "getElevation-D9Ej5fM", "setElevation-0680j_4", "x", "getClippingEnabled", "setClippingEnabled", "y", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "getPlatformMagnifierFactory", "()Landroidx/compose/foundation/PlatformMagnifierFactory;", "setPlatformMagnifierFactory", "(Landroidx/compose/foundation/PlatformMagnifierFactory;)V", "Landroid/view/View;", "z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "A", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/foundation/PlatformMagnifier;", "B", "Landroidx/compose/foundation/PlatformMagnifier;", "magnifier", "<set-?>", "C", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "y2", "layoutCoordinates", "Landroidx/compose/runtime/State;", "D", "Landroidx/compose/runtime/State;", "anchorPositionInRootState", "E", "sourceCenterInRoot", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/IntSize;", "previousSize", "Lkotlinx/coroutines/channels/Channel;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lkotlinx/coroutines/channels/Channel;", "drawSignalChannel", "w2", "anchorPositionInRoot", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MagnifierNode extends Modifier.Node implements GlobalPositionAwareModifierNode, DrawModifierNode, SemanticsModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Density density;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private PlatformMagnifier magnifier;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final MutableState layoutCoordinates;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private State anchorPositionInRootState;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private long sourceCenterInRoot;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private IntSize previousSize;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private Channel drawSignalChannel;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function1 sourceCenter;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Function1 magnifierCenter;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Function1 onSizeChanged;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float zoom;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean useTextDefault;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private float cornerRadius;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private float elevation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean clippingEnabled;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private PlatformMagnifierFactory platformMagnifierFactory;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private View view;

    private MagnifierNode(Function1 function1, Function1 function2, Function1 function3, float f3, boolean z2, long j3, float f4, float f5, boolean z3, PlatformMagnifierFactory platformMagnifierFactory) {
        this.sourceCenter = function1;
        this.magnifierCenter = function2;
        this.onSizeChanged = function3;
        this.zoom = f3;
        this.useTextDefault = z2;
        this.size = j3;
        this.cornerRadius = f4;
        this.elevation = f5;
        this.clippingEnabled = z3;
        this.platformMagnifierFactory = platformMagnifierFactory;
        this.layoutCoordinates = SnapshotStateKt.m15826i(null, SnapshotStateKt.m15828k());
        this.sourceCenterInRoot = Offset.INSTANCE.m17473b();
    }

    public /* synthetic */ MagnifierNode(Function1 function1, Function1 function2, Function1 function3, float f3, boolean z2, long j3, float f4, float f5, boolean z3, PlatformMagnifierFactory platformMagnifierFactory, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i3 & 2) != 0 ? null : function2, (i3 & 4) != 0 ? null : function3, (i3 & 8) != 0 ? Float.NaN : f3, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? DpSize.INSTANCE.m23590a() : j3, (i3 & 64) != 0 ? C1840Dp.INSTANCE.m23562c() : f4, (i3 & 128) != 0 ? C1840Dp.INSTANCE.m23562c() : f5, (i3 & 256) != 0 ? true : z3, (i3 & 512) != 0 ? PlatformMagnifierFactory.INSTANCE.m4191a() : platformMagnifierFactory, null);
    }

    public /* synthetic */ MagnifierNode(Function1 function1, Function1 function2, Function1 function3, float f3, boolean z2, long j3, float f4, float f5, boolean z3, PlatformMagnifierFactory platformMagnifierFactory, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, function3, f3, z2, j3, f4, f5, z3, platformMagnifierFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX INFO: renamed from: A2 */
    public final void m4106A2() {
        long jM17473b;
        Density densityM19992i = this.density;
        if (densityM19992i == null) {
            densityM19992i = DelegatableNodeKt.m19992i(this);
            this.density = densityM19992i;
        }
        long packedValue = ((Offset) this.sourceCenter.invoke(densityM19992i)).getPackedValue();
        if (!OffsetKt.m17477c(packedValue) || !OffsetKt.m17477c(m4114w2())) {
            this.sourceCenterInRoot = Offset.INSTANCE.m17473b();
            PlatformMagnifier platformMagnifier = this.magnifier;
            if (platformMagnifier != null) {
                platformMagnifier.dismiss();
                return;
            }
            return;
        }
        this.sourceCenterInRoot = Offset.m17467r(m4114w2(), packedValue);
        Function1 function1 = this.magnifierCenter;
        if (function1 != null) {
            Offset offsetM17453d = Offset.m17453d(((Offset) function1.invoke(densityM19992i)).getPackedValue());
            if (!OffsetKt.m17477c(offsetM17453d.getPackedValue())) {
                offsetM17453d = null;
            }
            if (offsetM17453d != null) {
                jM17473b = Offset.m17467r(m4114w2(), offsetM17453d.getPackedValue());
            } else {
                jM17473b = Offset.INSTANCE.m17473b();
            }
        } else {
            jM17473b = Offset.INSTANCE.m17473b();
        }
        long j3 = jM17473b;
        if (this.magnifier == null) {
            m4115x2();
        }
        PlatformMagnifier platformMagnifier2 = this.magnifier;
        if (platformMagnifier2 != null) {
            platformMagnifier2.mo4187b(this.sourceCenterInRoot, j3, this.zoom);
        }
        m4107B2();
    }

    /* JADX INFO: renamed from: B2 */
    private final void m4107B2() {
        Density density;
        PlatformMagnifier platformMagnifier = this.magnifier;
        if (platformMagnifier == null || (density = this.density) == null || IntSize.m23634d(platformMagnifier.mo4186a(), this.previousSize)) {
            return;
        }
        Function1 function1 = this.onSizeChanged;
        if (function1 != null) {
            function1.invoke(DpSize.m23579c(density.mo4388R(IntSizeKt.m23646e(platformMagnifier.mo4186a()))));
        }
        this.previousSize = IntSize.m23632b(platformMagnifier.mo4186a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final LayoutCoordinates m4108q() {
        return (LayoutCoordinates) this.layoutCoordinates.getValue();
    }

    /* JADX INFO: renamed from: w2 */
    private final long m4114w2() {
        if (this.anchorPositionInRootState == null) {
            this.anchorPositionInRootState = SnapshotStateKt.m15822e(new Function0<Offset>() { // from class: androidx.compose.foundation.MagnifierNode$anchorPositionInRoot$1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: b */
                public final long m4118b() {
                    LayoutCoordinates layoutCoordinatesM4108q = this.f5891g.m4108q();
                    return layoutCoordinatesM4108q != null ? LayoutCoordinatesKt.m19660e(layoutCoordinatesM4108q) : Offset.INSTANCE.m17473b();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    return Offset.m17453d(m4118b());
                }
            });
        }
        State state = this.anchorPositionInRootState;
        return state != null ? ((Offset) state.getValue()).getPackedValue() : Offset.INSTANCE.m17473b();
    }

    /* JADX INFO: renamed from: x2 */
    private final void m4115x2() {
        PlatformMagnifier platformMagnifier = this.magnifier;
        if (platformMagnifier != null) {
            platformMagnifier.dismiss();
        }
        View viewM19998a = this.view;
        if (viewM19998a == null) {
            viewM19998a = DelegatableNode_androidKt.m19998a(this);
        }
        View view = viewM19998a;
        this.view = view;
        Density densityM19992i = this.density;
        if (densityM19992i == null) {
            densityM19992i = DelegatableNodeKt.m19992i(this);
        }
        Density density = densityM19992i;
        this.density = density;
        this.magnifier = this.platformMagnifierFactory.mo4189a(view, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, density, this.zoom);
        m4107B2();
    }

    /* JADX INFO: renamed from: y2 */
    private final void m4116y2(LayoutCoordinates layoutCoordinates) {
        this.layoutCoordinates.setValue(layoutCoordinates);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: I0 */
    public /* synthetic */ boolean getMergeDescendants() {
        return AbstractC1645f.m20767b(this);
    }

    @Override // androidx.compose.p005ui.node.GlobalPositionAwareModifierNode
    /* JADX INFO: renamed from: K */
    public void mo4068K(LayoutCoordinates coordinates) {
        m4116y2(coordinates);
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: M */
    public void mo3785M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.mo21731a(Magnifier_androidKt.m4122b(), new Function0<Offset>() { // from class: androidx.compose.foundation.MagnifierNode$applySemantics$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: b */
            public final long m4119b() {
                return this.f5892g.sourceCenterInRoot;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return Offset.m17453d(m4119b());
            }
        });
    }

    @Override // androidx.compose.p005ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ boolean getIsClearingSemantics() {
        return AbstractC1645f.m20766a(this);
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.MagnifierNode$onObservedReadsChanged$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168113invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168113invoke() {
                this.f5896g.m4106A2();
            }
        });
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        mo3859Y0();
        this.drawSignalChannel = ChannelKt.m158891b(0, null, null, 7, null);
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new MagnifierNode$onAttach$1(this, null), 3, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        PlatformMagnifier platformMagnifier = this.magnifier;
        if (platformMagnifier != null) {
            platformMagnifier.dismiss();
        }
        this.magnifier = null;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        contentDrawScope.mo18457J0();
        Channel channel = this.drawSignalChannel;
        if (channel != null) {
            ChannelResult.m158893b(channel.mo147629A(Unit.f175455a));
        }
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public /* synthetic */ void mo2973w0() {
        AbstractC1640a.m20754a(this);
    }

    /* JADX INFO: renamed from: z2 */
    public final void m4117z2(Function1 sourceCenter, Function1 magnifierCenter, float zoom, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, Function1 onSizeChanged, PlatformMagnifierFactory platformMagnifierFactory) {
        float f3 = this.zoom;
        long j3 = this.size;
        float f4 = this.cornerRadius;
        boolean z2 = this.useTextDefault;
        float f5 = this.elevation;
        boolean z3 = this.clippingEnabled;
        PlatformMagnifierFactory platformMagnifierFactory2 = this.platformMagnifierFactory;
        View view = this.view;
        Density density = this.density;
        this.sourceCenter = sourceCenter;
        this.magnifierCenter = magnifierCenter;
        this.zoom = zoom;
        this.useTextDefault = useTextDefault;
        this.size = size;
        this.cornerRadius = cornerRadius;
        this.elevation = elevation;
        this.clippingEnabled = clippingEnabled;
        this.onSizeChanged = onSizeChanged;
        this.platformMagnifierFactory = platformMagnifierFactory;
        View viewM19998a = DelegatableNode_androidKt.m19998a(this);
        Density densityM19992i = DelegatableNodeKt.m19992i(this);
        if (this.magnifier != null && ((!Magnifier_androidKt.m4121a(zoom, f3) && !platformMagnifierFactory.mo4190b()) || !DpSize.m23584h(size, j3) || !C1840Dp.m23555j(cornerRadius, f4) || !C1840Dp.m23555j(elevation, f5) || useTextDefault != z2 || clippingEnabled != z3 || !Intrinsics.m151739e(platformMagnifierFactory, platformMagnifierFactory2) || !Intrinsics.m151739e(viewM19998a, view) || !Intrinsics.m151739e(densityM19992i, density))) {
            m4115x2();
        }
        m4106A2();
    }
}
