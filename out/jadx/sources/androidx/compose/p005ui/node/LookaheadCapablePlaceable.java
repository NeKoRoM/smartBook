package androidx.compose.p005ui.node;

import androidx.collection.MutableObjectFloatMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.PlaceableKt;
import androidx.compose.p005ui.layout.Ruler;
import androidx.compose.p005ui.layout.RulerScope;
import androidx.compose.p005ui.layout.VerticalAlignmentLine;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\b \u0018\u0000 o2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001pB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\n2\u001c\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00140\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH ¢\u0006\u0004\b\u001e\u0010\u0005J\u0013\u0010 \u001a\u00020\n*\u00020\u001fH\u0004¢\u0006\u0004\b \u0010!Jg\u0010-\u001a\u00020,2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001a2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a0$2\u0019\u0010)\u001a\u0015\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n\u0018\u00010&¢\u0006\u0002\b(2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\n0&¢\u0006\u0002\b(H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\"\u0010D\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R\u0017\u0010I\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR:\u0010S\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00140\u0011\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010W\u001a\u00020T8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010YR\u0014\u0010^\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u00109R\u0014\u0010a\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010h\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020,8 X \u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u001a\u0010n\u001a\u0002058VX\u0096\u0004¢\u0006\f\u0012\u0004\bm\u0010\u0005\u001a\u0004\bl\u00109\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006q"}, m150671d2 = {"Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/MeasureScopeWithLayoutNode;", "Landroidx/compose/ui/node/MotionReferencePlacementDelegate;", "<init>", "()V", "Landroidx/compose/ui/layout/Ruler;", "ruler", "W0", "(Landroidx/compose/ui/layout/Ruler;)Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "", "r1", "(Landroidx/compose/ui/layout/Ruler;)V", "Landroidx/compose/ui/node/PlaceableResult;", "placeableResult", "T0", "(Landroidx/compose/ui/node/PlaceableResult;)V", "Landroidx/collection/MutableScatterSet;", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/WeakReference;", "layoutNodes", "w1", "(Landroidx/collection/MutableScatterSet;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "", "g0", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "R0", "x1", "Landroidx/compose/ui/node/NodeCoordinator;", "p1", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "width", "height", "", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placementBlock", "Landroidx/compose/ui/layout/MeasureResult;", "I1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "result", "U0", "(Landroidx/compose/ui/layout/MeasureResult;)V", "h", "Landroidx/compose/ui/layout/RulerScope;", "_rulerScope", "", "i", "Z", "s1", "()Z", "i0", "(Z)V", "isPlacedUnderMotionFrameOfReference", "j", "v1", "A1", "isShallowPlacing", CampaignEx.JSON_KEY_AD_K, "u1", "y1", "isPlacingForAlignment", "l", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "j1", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placementScope", "Landroidx/collection/MutableObjectFloatMap;", "m", "Landroidx/collection/MutableObjectFloatMap;", "rulerValues", C13832nb.f102296q, "rulerValuesCache", "Landroidx/collection/MutableScatterMap;", "o", "Landroidx/collection/MutableScatterMap;", "rulerReaders", "Landroidx/compose/ui/unit/IntOffset;", "m1", "()J", C14170v8.h.f104147L, "Y0", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "child", "i1", "parent", "e1", "hasMeasureResult", "F0", "()Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Z0", "()Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "n1", "()Landroidx/compose/ui/layout/RulerScope;", "rulerScope", "g1", "()Landroidx/compose/ui/layout/MeasureResult;", "measureResult", "V0", "isLookingAhead$annotations", "isLookingAhead", TtmlNode.TAG_P, "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class LookaheadCapablePlaceable extends Placeable implements MeasureScopeWithLayoutNode, MotionReferencePlacementDelegate {

    /* JADX INFO: renamed from: q */
    private static final Function1 f28490q = new Function1<PlaceableResult, Unit>() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1
        /* JADX INFO: renamed from: b */
        public final void m20420b(PlaceableResult placeableResult) {
            if (placeableResult.mo19938l0()) {
                placeableResult.getPlaceable().m20399T0(placeableResult);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20420b((PlaceableResult) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private RulerScope _rulerScope;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isPlacedUnderMotionFrameOfReference;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isShallowPlacing;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isPlacingForAlignment;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Placeable.PlacementScope placementScope = PlaceableKt.m19818a(this);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private MutableObjectFloatMap rulerValues;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private MutableObjectFloatMap rulerValuesCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private MutableScatterMap rulerReaders;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005d A[LOOP:0: B:11:0x002a->B:21:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 A[LOOP:2: B:38:0x00ab->B:54:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0060 A[EDGE_INSN: B:79:0x0060->B:22:0x0060 BREAK  A[LOOP:0: B:11:0x002a->B:21:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x010b A[EDGE_INSN: B:84:0x010b->B:55:0x010b BREAK  A[LOOP:2: B:38:0x00ab->B:54:0x0100], SYNTHETIC] */
    /* JADX INFO: renamed from: T0 */
    public final void m20399T0(final PlaceableResult placeableResult) {
        LookaheadCapablePlaceable lookaheadCapablePlaceableMo20410i1;
        MutableScatterSet mutableScatterSet;
        OwnerSnapshotObserver snapshotObserver;
        if (this.isPlacingForAlignment) {
            return;
        }
        Function1 f28054d = placeableResult.getResult().getF28505d();
        MutableScatterMap mutableScatterMap = this.rulerReaders;
        char c3 = 7;
        long j3 = -9187201950435737472L;
        if (f28054d == null) {
            if (mutableScatterMap != null) {
                Object[] objArr = mutableScatterMap.values;
                long[] jArr = mutableScatterMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j4 = jArr[i3];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j4 & 255) < 128) {
                                    m20402w1((MutableScatterSet) objArr[(i3 << 3) + i5]);
                                }
                                j4 >>= 8;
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
                mutableScatterMap.m2511j();
                return;
            }
            return;
        }
        MutableObjectFloatMap mutableObjectFloatMap = this.rulerValuesCache;
        if (mutableObjectFloatMap == null) {
            mutableObjectFloatMap = new MutableObjectFloatMap(0, 1, null);
            this.rulerValuesCache = mutableObjectFloatMap;
        }
        MutableObjectFloatMap mutableObjectFloatMap2 = this.rulerValues;
        if (mutableObjectFloatMap2 == null) {
            mutableObjectFloatMap2 = new MutableObjectFloatMap(0, 1, null);
            this.rulerValues = mutableObjectFloatMap2;
        }
        mutableObjectFloatMap.m2465q(mutableObjectFloatMap2);
        mutableObjectFloatMap2.m2464j();
        Owner owner = getLayoutNode().getOwner();
        if (owner != null && (snapshotObserver = owner.getSnapshotObserver()) != null) {
            snapshotObserver.m20707i(placeableResult, f28490q, new Function0<Unit>() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$captureRulers$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168257invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168257invoke() {
                    Function1 f28054d2 = placeableResult.getResult().getF28505d();
                    if (f28054d2 != null) {
                        f28054d2.invoke(this.m20413n1());
                    }
                }
            });
        }
        if (mutableScatterMap != null) {
            Object[] objArr2 = mutableObjectFloatMap.keys;
            float[] fArr = mutableObjectFloatMap.values;
            long[] jArr2 = mutableObjectFloatMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i6 = 0;
                while (true) {
                    long j5 = jArr2[i6];
                    if ((((~j5) << 7) & j5 & j3) != j3) {
                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                        long j6 = j5;
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((j6 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                Ruler ruler = (Ruler) objArr2[i9];
                                if (mutableObjectFloatMap2.m2554f(ruler, Float.NaN) != fArr[i9] && (mutableScatterSet = (MutableScatterSet) mutableScatterMap.m2514r(ruler)) != null) {
                                    m20402w1(mutableScatterSet);
                                }
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        }
                        if (i6 != length2) {
                            break;
                        }
                        i6++;
                        j3 = -9187201950435737472L;
                    } else if (i6 != length2) {
                        break;
                        break;
                    } else {
                        i6++;
                        j3 = -9187201950435737472L;
                    }
                }
            }
        }
        Object[] objArr3 = mutableObjectFloatMap2.keys;
        long[] jArr3 = mutableObjectFloatMap2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length3 = jArr3.length - 2;
        if (length3 >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr3[i10];
                if ((((~j7) << c3) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length3)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j7 & 255) < 128) {
                            Ruler ruler2 = (Ruler) objArr3[(i10 << 3) + i12];
                            if (!mutableObjectFloatMap.m2549a(ruler2) && (lookaheadCapablePlaceableMo20410i1 = mo20410i1()) != null) {
                                lookaheadCapablePlaceableMo20410i1.m20401r1(ruler2);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length3) {
                    break;
                }
                i10++;
                c3 = 7;
            }
        }
        mutableObjectFloatMap.m2464j();
    }

    /* JADX INFO: renamed from: W0 */
    private final LookaheadCapablePlaceable m20400W0(Ruler ruler) {
        LookaheadCapablePlaceable lookaheadCapablePlaceableMo20410i1;
        LookaheadCapablePlaceable lookaheadCapablePlaceable = this;
        while (true) {
            MutableObjectFloatMap mutableObjectFloatMap = lookaheadCapablePlaceable.rulerValues;
            if ((mutableObjectFloatMap != null && mutableObjectFloatMap.m2549a(ruler)) || (lookaheadCapablePlaceableMo20410i1 = lookaheadCapablePlaceable.mo20410i1()) == null) {
                return lookaheadCapablePlaceable;
            }
            lookaheadCapablePlaceable = lookaheadCapablePlaceableMo20410i1;
        }
    }

    /* JADX INFO: renamed from: r1 */
    private final void m20401r1(Ruler ruler) {
        MutableScatterMap mutableScatterMap = m20400W0(ruler).rulerReaders;
        MutableScatterSet mutableScatterSet = mutableScatterMap != null ? (MutableScatterSet) mutableScatterMap.m2514r(ruler) : null;
        if (mutableScatterSet != null) {
            m20402w1(mutableScatterSet);
        }
    }

    /* JADX INFO: renamed from: w1 */
    private final void m20402w1(MutableScatterSet layoutNodes) {
        LayoutNode layoutNode;
        Object[] objArr = layoutNodes.elements;
        long[] jArr = layoutNodes.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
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
                    if ((255 & j3) < 128 && (layoutNode = (LayoutNode) ((WeakReference) objArr[(i3 << 3) + i5]).get()) != null) {
                        if (mo6277V0()) {
                            layoutNode.m20227q1(false);
                        } else {
                            layoutNode.m20234u1(false);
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

    /* JADX INFO: renamed from: A1 */
    public final void m20403A1(boolean z2) {
        this.isShallowPlacing = z2;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public /* synthetic */ float mo4383D1(float f3) {
        return AbstractC1841a.m23707g(this, f3);
    }

    @Override // androidx.compose.p005ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: F0 */
    public abstract LayoutNode getLayoutNode();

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
        return new MeasureResult() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1
            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: getHeight, reason: from getter */
            public int getF28503b() {
                return height;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: getWidth, reason: from getter */
            public int getF28502a() {
                return width;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: n, reason: from getter */
            public Map getF28504c() {
                return alignmentLines;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: o, reason: from getter */
            public Function1 getF28505d() {
                return rulers;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: p */
            public void mo5798p() {
                placementBlock.invoke(this.getPlacementScope());
            }
        };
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

    /* JADX INFO: renamed from: R0 */
    public abstract int mo20065R0(AlignmentLine alignmentLine);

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

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[LOOP:0: B:9:0x001a->B:19:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[EDGE_INSN: B:28:0x0054->B:20:0x0054 BREAK  A[LOOP:0: B:9:0x001a->B:19:0x0051], SYNTHETIC] */
    /* JADX INFO: renamed from: U0 */
    public final void m20405U0(MeasureResult result) {
        if (result != null) {
            m20399T0(new PlaceableResult(result, this));
            return;
        }
        MutableScatterMap mutableScatterMap = this.rulerReaders;
        if (mutableScatterMap != null) {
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
                                m20402w1((MutableScatterSet) objArr[(i3 << 3) + i5]);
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
        }
        MutableScatterMap mutableScatterMap2 = this.rulerReaders;
        if (mutableScatterMap2 != null) {
            mutableScatterMap2.m2511j();
        }
        MutableObjectFloatMap mutableObjectFloatMap = this.rulerValues;
        if (mutableObjectFloatMap != null) {
            mutableObjectFloatMap.m2464j();
        }
    }

    @Override // androidx.compose.p005ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: V0 */
    public boolean mo6277V0() {
        return false;
    }

    /* JADX INFO: renamed from: Y0 */
    public abstract LookaheadCapablePlaceable mo20406Y0();

    /* JADX INFO: renamed from: Z0 */
    public abstract LayoutCoordinates mo20407Z0();

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public /* synthetic */ int mo4391b1(float f3) {
        return AbstractC1841a.m23702b(this, f3);
    }

    /* JADX INFO: renamed from: e1 */
    public abstract boolean mo20408e1();

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public /* synthetic */ float mo4392f1(long j3) {
        return AbstractC1841a.m23706f(this, j3);
    }

    @Override // androidx.compose.p005ui.layout.Measured
    /* JADX INFO: renamed from: g0 */
    public final int mo19640g0(AlignmentLine alignmentLine) {
        int iMo20065R0;
        if (mo20408e1() && (iMo20065R0 = mo20065R0(alignmentLine)) != Integer.MIN_VALUE) {
            return iMo20065R0 + (alignmentLine instanceof VerticalAlignmentLine ? IntOffset.m23601h(getApparentToRealOffset()) : IntOffset.m23602i(getApparentToRealOffset()));
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: g1 */
    public abstract MeasureResult mo20409g1();

    @Override // androidx.compose.p005ui.node.MotionReferencePlacementDelegate
    /* JADX INFO: renamed from: i0 */
    public void mo20343i0(boolean z2) {
        this.isPlacedUnderMotionFrameOfReference = z2;
    }

    /* JADX INFO: renamed from: i1 */
    public abstract LookaheadCapablePlaceable mo20410i1();

    /* JADX INFO: renamed from: j1, reason: from getter */
    public final Placeable.PlacementScope getPlacementScope() {
        return this.placementScope;
    }

    /* JADX INFO: renamed from: m1 */
    public abstract long getPosition();

    /* JADX INFO: renamed from: n1 */
    public final RulerScope m20413n1() {
        RulerScope rulerScope = this._rulerScope;
        return rulerScope == null ? new RulerScope() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$rulerScope$1
            @Override // androidx.compose.p005ui.unit.FontScaling
            /* JADX INFO: renamed from: C1 */
            public float getFontScale() {
                return this.f28508b.getFontScale();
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
                return this.f28508b.getDensity();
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
        } : rulerScope;
    }

    @Override // androidx.compose.p005ui.layout.MeasureScope
    /* JADX INFO: renamed from: o1 */
    public /* synthetic */ MeasureResult mo6278o1(int i3, int i4, Map map, Function1 function1) {
        return AbstractC1627e.m19871a(this, i3, i4, map, function1);
    }

    /* JADX INFO: renamed from: p1 */
    protected final void m20414p1(NodeCoordinator nodeCoordinator) {
        AlignmentLines alignmentLinesMo19930n;
        NodeCoordinator wrapped = nodeCoordinator.getWrapped();
        if (!Intrinsics.m151739e(wrapped != null ? wrapped.getLayoutNode() : null, nodeCoordinator.getLayoutNode())) {
            nodeCoordinator.m20608i2().mo19930n().m19915m();
            return;
        }
        AlignmentLinesOwner alignmentLinesOwnerMo19926O = nodeCoordinator.m20608i2().mo19926O();
        if (alignmentLinesOwnerMo19926O == null || (alignmentLinesMo19930n = alignmentLinesOwnerMo19926O.mo19930n()) == null) {
            return;
        }
        alignmentLinesMo19930n.m19915m();
    }

    /* JADX INFO: renamed from: s1, reason: from getter */
    public boolean getIsPlacedUnderMotionFrameOfReference() {
        return this.isPlacedUnderMotionFrameOfReference;
    }

    /* JADX INFO: renamed from: u1, reason: from getter */
    public final boolean getIsPlacingForAlignment() {
        return this.isPlacingForAlignment;
    }

    /* JADX INFO: renamed from: v1, reason: from getter */
    public final boolean getIsShallowPlacing() {
        return this.isShallowPlacing;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public /* synthetic */ float mo4394w(int i3) {
        return AbstractC1841a.m23704d(this, i3);
    }

    /* JADX INFO: renamed from: x1 */
    public abstract void mo20418x1();

    /* JADX INFO: renamed from: y1 */
    public final void m20419y1(boolean z2) {
        this.isPlacingForAlignment = z2;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ float mo4395z0(float f3) {
        return AbstractC1841a.m23703c(this, f3);
    }
}
