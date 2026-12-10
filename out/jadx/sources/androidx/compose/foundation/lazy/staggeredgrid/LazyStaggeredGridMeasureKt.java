package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u008c\u0001\u0010\u001a\u001a\u00020\u0019*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\"\u001a\u00020\u0019*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\fH\u0003¢\u0006\u0004\b\"\u0010#\u001a=\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u0003*\u00020\u001c2\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010.\u001a\u00020-*\u00020\u001e2\u0006\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/\u001a\u001e\u00102\u001a\u00020\u0004*\u00020\u001e2\u0006\u00101\u001a\u000200H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u001d\u00105\u001a\u00020\u0004*\u00020\u001e2\b\b\u0002\u00104\u001a\u00020\u0004H\u0000¢\u0006\u0004\b5\u00106\u001a\u0013\u00107\u001a\u00020\u0004*\u00020\u001eH\u0002¢\u0006\u0004\b7\u00108\u001a#\u0010;\u001a\u00020-*\u00020\u001c2\u0006\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010<\u001a#\u0010?\u001a\u00020\u0004*\u00020\u001c2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0004H\u0002¢\u0006\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "", "pinnedItems", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "resolvedSlots", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "isVertical", "reverseLayout", "Landroidx/compose/ui/unit/IntOffset;", "contentOffset", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "initialScrollDelta", "", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "h", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;I[I[IZ)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "measuredItems", "itemScrollOffsets", "mainAxisLayoutSize", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "delta", "", "l", "([II)V", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "indexRange", "g", "([IJ)I", "minBound", "e", "([II)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([I)I", "indices", "itemCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[II)V", "item", "lane", "c", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;II)I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridMeasureKt {
    /* JADX INFO: renamed from: a */
    private static final List m6499a(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, ArrayDeque[] arrayDequeArr, int[] iArr, int i3) {
        int size = 0;
        for (ArrayDeque arrayDeque : arrayDequeArr) {
            size += arrayDeque.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (ArrayDeque arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i4 = -1;
                    int i5 = Integer.MAX_VALUE;
                    for (int i6 = 0; i6 < length; i6++) {
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) arrayDequeArr[i6].m150837m();
                        int index = lazyStaggeredGridMeasuredItem != null ? lazyStaggeredGridMeasuredItem.getIndex() : Integer.MAX_VALUE;
                        if (i5 > index) {
                            i4 = i6;
                            i5 = index;
                        }
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) arrayDequeArr[i4].removeFirst();
                    if (lazyStaggeredGridMeasuredItem2.getLane() == i4) {
                        long jM6610a = SpanRange.m6610a(lazyStaggeredGridMeasuredItem2.getLane(), lazyStaggeredGridMeasuredItem2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_SPAN java.lang.String());
                        int iM6505g = m6505g(iArr, jM6610a);
                        lazyStaggeredGridMeasuredItem2.m6544s(iM6505g, lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions()[i4], i3);
                        arrayList.add(lazyStaggeredGridMeasuredItem2);
                        int i7 = (int) (jM6610a & 4294967295L);
                        for (int i8 = (int) (jM6610a >> 32); i8 < i7; i8++) {
                            iArr[i8] = lazyStaggeredGridMeasuredItem2.getMainAxisSizeWithSpacings() + iM6505g;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: b */
    private static final void m6500b(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr, int i3) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i4 = length - 1;
            while (true) {
                if (iArr[length] < i3 && lazyStaggeredGridMeasureContext.getLaneInfo().m6456a(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = m6501c(lazyStaggeredGridMeasureContext, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !lazyStaggeredGridMeasureContext.m6496s(lazyStaggeredGridMeasureContext.getItemProvider(), iArr[length])) {
                lazyStaggeredGridMeasureContext.getLaneInfo().m6465l(iArr[length], length);
            }
            if (i4 < 0) {
                return;
            } else {
                length = i4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static final int m6501c(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i3, int i4) {
        return lazyStaggeredGridMeasureContext.getLaneInfo().m6459f(i3, i4);
    }

    /* JADX INFO: renamed from: d */
    private static final int m6502d(int[] iArr) {
        int length = iArr.length;
        int i3 = -1;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            if (i4 < i6) {
                i3 = i5;
                i4 = i6;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static final int m6503e(int[] iArr, int i3) {
        int length = iArr.length;
        int i4 = -1;
        int i5 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = i3 + 1;
            int i8 = iArr[i6];
            if (i7 <= i8 && i8 < i5) {
                i4 = i6;
                i5 = i8;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m6504f(int[] iArr, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = Integer.MIN_VALUE;
        }
        return m6503e(iArr, i3);
    }

    /* JADX INFO: renamed from: g */
    private static final int m6505g(int[] iArr, long j3) {
        int i3 = (int) (j3 & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i4 = (int) (j3 >> 32); i4 < i3; i4++) {
            iMax = Math.max(iMax, iArr[i4]);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:342:0x073e  */
    /* JADX INFO: renamed from: h */
    private static final LazyStaggeredGridMeasureResult m6506h(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i3, int[] iArr, int[] iArr2, boolean z2) {
        int iB0;
        int i4;
        int i5;
        int i6;
        int[] iArr3;
        final LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2;
        int i7;
        int i8;
        List listN;
        int i9;
        int i10;
        boolean z3;
        boolean z4;
        boolean z5;
        int[] iArr4;
        List list;
        int i11;
        boolean z6;
        boolean z7;
        int i12;
        int[] iArrM6460g;
        int i13;
        lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
        int i14 = i3;
        LazyLayoutMeasureScope measureScope = lazyStaggeredGridMeasureContext.getMeasureScope();
        int itemCount = lazyStaggeredGridMeasureContext.getItemProvider().getItemCount();
        if (itemCount <= 0 || lazyStaggeredGridMeasureContext.getLaneCount() == 0) {
            int iM23520n = Constraints.m23520n(lazyStaggeredGridMeasureContext.getConstraints());
            int iM23519m = Constraints.m23519m(lazyStaggeredGridMeasureContext.getConstraints());
            lazyStaggeredGridMeasureContext.getState().getItemAnimator().m6224m(0, iM23520n, iM23519m, new ArrayList(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6524f(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getLaneCount(), false, 0, 0, lazyStaggeredGridMeasureContext.getCoroutineScope(), lazyStaggeredGridMeasureContext.getGraphicsContext());
            long jM6222i = lazyStaggeredGridMeasureContext.getState().getItemAnimator().m6222i();
            if (!IntSize.m23635e(jM6222i, IntSize.INSTANCE.m23641a())) {
                iM23520n = ConstraintsKt.m23538i(lazyStaggeredGridMeasureContext.getConstraints(), IntSize.m23637g(jM6222i));
                iM23519m = ConstraintsKt.m23537h(lazyStaggeredGridMeasureContext.getConstraints(), IntSize.m23636f(jM6222i));
            }
            return new LazyStaggeredGridMeasureResult(iArr, iArr2, 0.0f, AbstractC1627e.m19872b(measureScope, iM23520n, iM23519m, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1
                /* JADX INFO: renamed from: b */
                public final void m6511b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m6511b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null), false, lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getResolvedSlots(), lazyStaggeredGridMeasureContext.getItemProvider().mo6445d(), measureScope, itemCount, CollectionsKt.m151042n(), IntSizeKt.m23642a(Constraints.m23520n(lazyStaggeredGridMeasureContext.getConstraints()), Constraints.m23519m(lazyStaggeredGridMeasureContext.getConstraints())), -lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), lazyStaggeredGridMeasureContext.getCoroutineScope(), null);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        String str = "copyOf(this, size)";
        Intrinsics.m151743i(iArrCopyOf, "copyOf(this, size)");
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.m151743i(iArrCopyOf2, "copyOf(this, size)");
        m6500b(lazyStaggeredGridMeasureContext, iArrCopyOf, itemCount);
        m6510l(iArrCopyOf2, -i14);
        int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[laneCount];
        for (int i15 = 0; i15 < laneCount; i15++) {
            arrayDequeArr[i15] = new ArrayDeque(16);
        }
        m6510l(iArrCopyOf2, -lazyStaggeredGridMeasureContext.getBeforeContentPadding());
        boolean z8 = false;
        while (true) {
            if (!m6507i(iArrCopyOf, iArrCopyOf2, lazyStaggeredGridMeasureContext)) {
                iB0 = -1;
                break;
            }
            iB0 = m6502d(iArrCopyOf);
            int i16 = iArrCopyOf[iB0];
            int length = iArrCopyOf2.length;
            for (int i17 = 0; i17 < length; i17++) {
                if (iArrCopyOf[i17] != iArrCopyOf[iB0]) {
                    int i18 = iArrCopyOf2[i17];
                    int i19 = iArrCopyOf2[iB0];
                    if (i18 < i19) {
                        iArrCopyOf2[i17] = i19;
                    }
                }
            }
            int iM6501c = m6501c(lazyStaggeredGridMeasureContext, i16, iB0);
            if (iM6501c < 0) {
                break;
            }
            long jM6494q = lazyStaggeredGridMeasureContext.m6494q(lazyStaggeredGridMeasureContext.getItemProvider(), iM6501c, iB0);
            int i20 = (int) (4294967295L & jM6494q);
            LazyLayoutMeasureScope lazyLayoutMeasureScope = measureScope;
            int i21 = itemCount;
            int i22 = (int) (jM6494q >> 32);
            int i23 = i20 - i22;
            lazyStaggeredGridMeasureContext.getLaneInfo().m6465l(iM6501c, i23 != 1 ? -2 : i22);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM6523e = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6523e(iM6501c, jM6494q);
            int iM6505g = m6505g(iArrCopyOf2, jM6494q);
            int[] iArrM6460g2 = i23 != 1 ? lazyStaggeredGridMeasureContext.getLaneInfo().m6460g(iM6501c) : null;
            while (i22 < i20) {
                iArrCopyOf[i22] = iM6501c;
                int mainAxisSizeWithSpacings = lazyStaggeredGridMeasuredItemM6523e.getMainAxisSizeWithSpacings() + iM6505g + (iArrM6460g2 == null ? 0 : iArrM6460g2[i22]);
                iArrCopyOf2[i22] = mainAxisSizeWithSpacings;
                if (lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + mainAxisSizeWithSpacings <= 0) {
                    z8 = true;
                }
                i22++;
            }
            measureScope = lazyLayoutMeasureScope;
            itemCount = i21;
        }
        int i24 = -lazyStaggeredGridMeasureContext.getBeforeContentPadding();
        int i25 = iArrCopyOf2[0];
        if (i25 < i24) {
            i14 += i25;
            m6510l(iArrCopyOf2, i24 - i25);
        }
        m6510l(iArrCopyOf2, lazyStaggeredGridMeasureContext.getBeforeContentPadding());
        int i26 = -1;
        if (iB0 == -1) {
            iB0 = ArraysKt.m150924B0(iArrCopyOf, 0);
        }
        if (iB0 != -1 && m6508j(iArrCopyOf, lazyStaggeredGridMeasureContext, iArrCopyOf2, iB0) && z2) {
            lazyStaggeredGridMeasureContext.getLaneInfo().m6463j();
            int length2 = iArrCopyOf.length;
            int[] iArr5 = new int[length2];
            int i27 = 0;
            while (i27 < length2) {
                iArr5[i27] = i26;
                i27++;
                i26 = -1;
            }
            int length3 = iArrCopyOf2.length;
            int[] iArr6 = new int[length3];
            for (int i28 = 0; i28 < length3; i28++) {
                iArr6[i28] = iArrCopyOf2[iB0];
            }
            return m6506h(lazyStaggeredGridMeasureContext, i14, iArr5, iArr6, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        Intrinsics.m151743i(iArrCopyOf3, "copyOf(this, size)");
        int length4 = iArrCopyOf2.length;
        int[] iArr7 = new int[length4];
        for (int i29 = 0; i29 < length4; i29++) {
            iArr7[i29] = -iArrCopyOf2[i29];
        }
        int mainAxisSpacing = i24 + lazyStaggeredGridMeasureContext.getMainAxisSpacing();
        int iD = RangesKt.m151903d(lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), 0);
        boolean z9 = z8;
        int iM6504f = m6504f(iArrCopyOf3, 0, 1, null);
        int laneCount2 = 0;
        int i30 = -1;
        boolean z10 = z9;
        while (iM6504f != i30 && laneCount2 < lazyStaggeredGridMeasureContext.getLaneCount()) {
            int i31 = iArrCopyOf3[iM6504f];
            iM6504f = m6503e(iArrCopyOf3, i31);
            laneCount2++;
            if (i31 >= 0) {
                long jM6494q2 = lazyStaggeredGridMeasureContext.m6494q(lazyStaggeredGridMeasureContext.getItemProvider(), i31, iM6504f);
                int i32 = i24;
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM6523e2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6523e(i31, jM6494q2);
                String str2 = str;
                int i33 = i14;
                int i34 = (int) (jM6494q2 & 4294967295L);
                int[] iArr8 = iArrCopyOf;
                int i35 = length4;
                int i36 = (int) (jM6494q2 >> 32);
                int i37 = i34 - i36;
                lazyStaggeredGridMeasureContext.getLaneInfo().m6465l(i31, i37 != 1 ? -2 : i36);
                int iM6505g2 = m6505g(iArr7, jM6494q2);
                for (int i38 = i36; i38 < i34; i38++) {
                    iArr7[i38] = lazyStaggeredGridMeasuredItemM6523e2.getMainAxisSizeWithSpacings() + iM6505g2;
                    iArrCopyOf3[i38] = i31;
                    arrayDequeArr[i38].addLast(lazyStaggeredGridMeasuredItemM6523e2);
                }
                if (iM6505g2 >= mainAxisSpacing || iArr7[i36] > mainAxisSpacing) {
                    i13 = 1;
                } else {
                    lazyStaggeredGridMeasuredItemM6523e2.m6545t(false);
                    i13 = 1;
                    z10 = true;
                }
                laneCount2 = i37 != i13 ? lazyStaggeredGridMeasureContext.getLaneCount() : laneCount2;
                i24 = i32;
                str = str2;
                i14 = i33;
                iArrCopyOf = iArr8;
                length4 = i35;
                i30 = -1;
            } else {
                i30 = -1;
                lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
            }
        }
        int i39 = i14;
        String str3 = str;
        int[] iArr9 = iArrCopyOf;
        int i40 = length4;
        int i41 = i24;
        loop9: while (true) {
            i4 = i40;
            int i42 = 0;
            while (true) {
                if (i42 >= i4) {
                    for (int i43 = 0; i43 < laneCount; i43++) {
                        if (!arrayDequeArr[i43].isEmpty()) {
                            i5 = itemCount;
                            i6 = 1;
                            break loop9;
                        }
                    }
                    break;
                }
                int i44 = iArr7[i42];
                if (i44 < iD || i44 <= 0) {
                    break;
                }
                i42++;
            }
            i6 = 1;
            int iM6504f2 = m6504f(iArr7, 0, 1, null);
            int iZ0 = ArraysKt.m150963Z0(iArrCopyOf3) + 1;
            i5 = itemCount;
            if (iZ0 >= i5) {
                break;
            }
            itemCount = i5;
            int i45 = iD;
            String str4 = str3;
            int i46 = i39;
            int i47 = i41;
            int[] iArr10 = iArr9;
            long jM6494q3 = lazyStaggeredGridMeasureContext.m6494q(lazyStaggeredGridMeasureContext.getItemProvider(), iZ0, iM6504f2);
            int i48 = (int) (jM6494q3 & 4294967295L);
            i40 = i4;
            int[] iArr11 = iArrCopyOf2;
            int i49 = (int) (jM6494q3 >> 32);
            int i50 = i48 - i49;
            lazyStaggeredGridMeasureContext.getLaneInfo().m6465l(iZ0, i50 != 1 ? -2 : i49);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM6523e3 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6523e(iZ0, jM6494q3);
            int iM6505g3 = m6505g(iArr7, jM6494q3);
            if (i50 != 1) {
                iArrM6460g = lazyStaggeredGridMeasureContext.getLaneInfo().m6460g(iZ0);
                if (iArrM6460g == null) {
                    iArrM6460g = new int[lazyStaggeredGridMeasureContext.getLaneCount()];
                }
            } else {
                iArrM6460g = null;
            }
            for (int i51 = i49; i51 < i48; i51++) {
                if (iArrM6460g != null) {
                    iArrM6460g[i51] = iM6505g3 - iArr7[i51];
                }
                iArrCopyOf3[i51] = iZ0;
                iArr7[i51] = iM6505g3 + lazyStaggeredGridMeasuredItemM6523e3.getMainAxisSizeWithSpacings();
                arrayDequeArr[i51].addLast(lazyStaggeredGridMeasuredItemM6523e3);
            }
            lazyStaggeredGridMeasureContext.getLaneInfo().m6464k(iZ0, iArrM6460g);
            if (iM6505g3 < mainAxisSpacing && iArr7[i49] <= mainAxisSpacing) {
                lazyStaggeredGridMeasuredItemM6523e3.m6545t(false);
            }
            iArr9 = iArr10;
            str3 = str4;
            iArrCopyOf2 = iArr11;
            i41 = i47;
            i39 = i46;
            iD = i45;
        }
        int i52 = 0;
        while (i52 < laneCount) {
            ArrayDeque arrayDeque = arrayDequeArr[i52];
            while (arrayDeque.size() > i6 && !((LazyStaggeredGridMeasuredItem) arrayDeque.first()).getCom.ironsource.if.k java.lang.String()) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) arrayDeque.removeFirst();
                int[] iArrM6460g3 = lazyStaggeredGridMeasuredItem.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_SPAN java.lang.String() != i6 ? lazyStaggeredGridMeasureContext.getLaneInfo().m6460g(lazyStaggeredGridMeasuredItem.getIndex()) : null;
                iArrCopyOf2[i52] = iArrCopyOf2[i52] - (lazyStaggeredGridMeasuredItem.getMainAxisSizeWithSpacings() + (iArrM6460g3 == null ? 0 : iArrM6460g3[i52]));
                i6 = 1;
            }
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) arrayDeque.m150837m();
            iArr9[i52] = lazyStaggeredGridMeasuredItem2 != null ? lazyStaggeredGridMeasuredItem2.getIndex() : -1;
            i52++;
            i6 = 1;
        }
        for (int i53 : iArrCopyOf3) {
            if (i53 == i5 - 1) {
                m6510l(iArr7, -lazyStaggeredGridMeasureContext.getMainAxisSpacing());
                break;
            }
        }
        int i54 = 0;
        while (true) {
            if (i54 >= i4) {
                int mainAxisAvailableSize = lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() - iArr7[m6502d(iArr7)];
                m6510l(iArrCopyOf2, -mainAxisAvailableSize);
                m6510l(iArr7, mainAxisAvailableSize);
                boolean z11 = false;
                loop26: while (true) {
                    int length5 = iArrCopyOf2.length;
                    int i55 = 0;
                    while (true) {
                        if (i55 >= length5) {
                            iArr3 = iArr9;
                            break loop26;
                        }
                        if (iArrCopyOf2[i55] < lazyStaggeredGridMeasureContext.getBeforeContentPadding()) {
                            break;
                        }
                        i55++;
                    }
                    int iM6504f3 = m6504f(iArrCopyOf2, 0, 1, null);
                    int iM6502d = m6502d(iArr9);
                    if (iM6504f3 != iM6502d) {
                        if (iArrCopyOf2[iM6504f3] == iArrCopyOf2[iM6502d]) {
                            iM6504f3 = iM6502d;
                        } else {
                            z11 = true;
                        }
                    }
                    int i56 = iArr9[iM6504f3];
                    if (i56 == -1) {
                        i56 = i5;
                    }
                    int iM6501c2 = m6501c(lazyStaggeredGridMeasureContext, i56, iM6504f3);
                    if (iM6501c2 < 0) {
                        iArr3 = iArr9;
                        if ((!z11 && !m6508j(iArr3, lazyStaggeredGridMeasureContext, iArrCopyOf2, iM6504f3)) || !z2) {
                            break;
                        }
                        lazyStaggeredGridMeasureContext.getLaneInfo().m6463j();
                        int length6 = iArr3.length;
                        int[] iArr12 = new int[length6];
                        for (int i57 = 0; i57 < length6; i57++) {
                            iArr12[i57] = -1;
                        }
                        int length7 = iArrCopyOf2.length;
                        int[] iArr13 = new int[length7];
                        for (int i58 = 0; i58 < length7; i58++) {
                            iArr13[i58] = iArrCopyOf2[iM6504f3];
                        }
                        return m6506h(lazyStaggeredGridMeasureContext, i39, iArr12, iArr13, false);
                    }
                    int i59 = i39;
                    int[] iArr14 = iArr9;
                    int i60 = iD;
                    long jM6494q4 = lazyStaggeredGridMeasureContext.m6494q(lazyStaggeredGridMeasureContext.getItemProvider(), iM6501c2, iM6504f3);
                    boolean z12 = z11;
                    int i61 = i4;
                    int i62 = (int) (jM6494q4 & 4294967295L);
                    int[] iArr15 = iArrCopyOf3;
                    int i63 = (int) (jM6494q4 >> 32);
                    int i64 = i62 - i63;
                    lazyStaggeredGridMeasureContext.getLaneInfo().m6465l(iM6501c2, i64 != 1 ? -2 : i63);
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM6523e4 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6523e(iM6501c2, jM6494q4);
                    int iM6505g4 = m6505g(iArrCopyOf2, jM6494q4);
                    int[] iArrM6460g4 = i64 != 1 ? lazyStaggeredGridMeasureContext.getLaneInfo().m6460g(iM6501c2) : null;
                    boolean z13 = z12;
                    while (i63 < i62) {
                        if (iArrCopyOf2[i63] != iM6505g4) {
                            z13 = true;
                        }
                        arrayDequeArr[i63].addFirst(lazyStaggeredGridMeasuredItemM6523e4);
                        iArr14[i63] = iM6501c2;
                        iArrCopyOf2[i63] = iM6505g4 + lazyStaggeredGridMeasuredItemM6523e4.getMainAxisSizeWithSpacings() + (iArrM6460g4 == null ? 0 : iArrM6460g4[i63]);
                        i63++;
                    }
                    iD = i60;
                    i39 = i59;
                    iArr9 = iArr14;
                    z11 = z13;
                    iArrCopyOf3 = iArr15;
                    i4 = i61;
                }
                if (!z11 || !z2) {
                    lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                    i7 = i39 + mainAxisAvailableSize;
                    int i65 = iArrCopyOf2[m6504f(iArrCopyOf2, 0, 1, null)];
                    if (i65 >= 0) {
                        break;
                    }
                    i7 += i65;
                    m6510l(iArr7, i65);
                    m6510l(iArrCopyOf2, -i65);
                    break;
                }
                lazyStaggeredGridMeasureContext.getLaneInfo().m6463j();
                return m6506h(lazyStaggeredGridMeasureContext, i39, iArr3, iArrCopyOf2, false);
            }
            if (iArr7[i54] >= lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                i4 = i4;
                iArrCopyOf3 = iArrCopyOf3;
                iD = iD;
                i7 = i39;
                iArr3 = iArr9;
                break;
            }
            i54++;
        }
        float scrollToBeConsumed = (MathKt.m151828a(Math.round(lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed())) != MathKt.m151828a(i7) || Math.abs(Math.round(lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed())) < Math.abs(i7)) ? lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed() : i7;
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf2, iArrCopyOf2.length);
        Intrinsics.m151743i(iArrCopyOf4, str3);
        int length8 = iArrCopyOf4.length;
        for (int i66 = 0; i66 < length8; i66++) {
            iArrCopyOf4[i66] = -iArrCopyOf4[i66];
        }
        if (lazyStaggeredGridMeasureContext.getBeforeContentPadding() > lazyStaggeredGridMeasureContext.getMainAxisSpacing()) {
            for (int i67 = 0; i67 < laneCount; i67++) {
                ArrayDeque arrayDeque2 = arrayDequeArr[i67];
                int size = arrayDeque2.size();
                int i68 = 0;
                while (i68 < size) {
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = (LazyStaggeredGridMeasuredItem) arrayDeque2.get(i68);
                    int[] iArrM6460g5 = lazyStaggeredGridMeasureContext.getLaneInfo().m6460g(lazyStaggeredGridMeasuredItem3.getIndex());
                    int mainAxisSizeWithSpacings2 = lazyStaggeredGridMeasuredItem3.getMainAxisSizeWithSpacings() + (iArrM6460g5 == null ? 0 : iArrM6460g5[i67]);
                    if (i68 == CollectionsKt.m151044p(arrayDeque2) || (i12 = iArrCopyOf2[i67]) == 0 || i12 < mainAxisSizeWithSpacings2) {
                        break;
                    }
                    iArrCopyOf2[i67] = i12 - mainAxisSizeWithSpacings2;
                    i68++;
                    iArr3[i67] = ((LazyStaggeredGridMeasuredItem) arrayDeque2.get(i68)).getIndex();
                }
            }
        }
        int beforeContentPadding = lazyStaggeredGridMeasureContext.getBeforeContentPadding() + lazyStaggeredGridMeasureContext.getAfterContentPadding();
        int iM23518l = lazyStaggeredGridMeasureContext.getIsVertical() ? Constraints.m23518l(lazyStaggeredGridMeasureContext.getConstraints()) : ConstraintsKt.m23538i(lazyStaggeredGridMeasureContext.getConstraints(), ArraysKt.m150963Z0(iArr7) + beforeContentPadding);
        int iM23537h = lazyStaggeredGridMeasureContext.getIsVertical() ? ConstraintsKt.m23537h(lazyStaggeredGridMeasureContext.getConstraints(), ArraysKt.m150963Z0(iArr7) + beforeContentPadding) : Constraints.m23517k(lazyStaggeredGridMeasureContext.getConstraints());
        int iMin = (Math.min(lazyStaggeredGridMeasureContext.getIsVertical() ? iM23537h : iM23518l, lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) - lazyStaggeredGridMeasureContext.getBeforeContentPadding()) + lazyStaggeredGridMeasureContext.getAfterContentPadding();
        int i69 = iArrCopyOf4[0];
        List pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        int size2 = pinnedItems.size() - 1;
        if (size2 >= 0) {
            int i70 = size2;
            int mainAxisSizeWithSpacings3 = i69;
            ArrayList arrayList = null;
            while (true) {
                int i71 = i70 - 1;
                int iIntValue = ((Number) pinnedItems.get(i70)).intValue();
                List list2 = pinnedItems;
                int iM6461h = lazyStaggeredGridMeasureContext.getLaneInfo().m6461h(iIntValue);
                i8 = iM23537h;
                if (iM6461h == -2 || iM6461h == -1) {
                    int length9 = iArr3.length;
                    int i72 = 0;
                    while (true) {
                        if (i72 < length9) {
                            int i73 = length9;
                            if (iArr3[i72] > iIntValue) {
                                i72++;
                                length9 = i73;
                            }
                        }
                    }
                } else {
                    z7 = iArr3[iM6461h] > iIntValue;
                }
                if (z7) {
                    long jM6494q5 = lazyStaggeredGridMeasureContext2.m6494q(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM6523e5 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6523e(iIntValue, jM6494q5);
                    mainAxisSizeWithSpacings3 -= lazyStaggeredGridMeasuredItemM6523e5.getMainAxisSizeWithSpacings();
                    lazyStaggeredGridMeasuredItemM6523e5.m6544s(mainAxisSizeWithSpacings3, 0, iMin);
                    arrayList.add(lazyStaggeredGridMeasuredItemM6523e5);
                }
                if (i71 < 0) {
                    break;
                }
                pinnedItems = list2;
                iM23537h = i8;
                i70 = i71;
                iM23518l = iM23518l;
            }
            listN = arrayList;
        } else {
            iM23518l = iM23518l;
            i8 = iM23537h;
            listN = null;
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List listM6499a = m6499a(lazyStaggeredGridMeasureContext2, arrayDequeArr, iArrCopyOf4, iMin);
        int mainAxisSizeWithSpacings4 = iArrCopyOf4[0];
        List pinnedItems2 = lazyStaggeredGridMeasureContext.getPinnedItems();
        int size3 = pinnedItems2.size();
        int i74 = 0;
        List listN2 = null;
        while (i74 < size3) {
            int iIntValue2 = ((Number) pinnedItems2.get(i74)).intValue();
            if (iIntValue2 < i5) {
                int iM6461h2 = lazyStaggeredGridMeasureContext.getLaneInfo().m6461h(iIntValue2);
                if (iM6461h2 == -2 || iM6461h2 == -1) {
                    iArr4 = iArrCopyOf3;
                    int length10 = iArr4.length;
                    list = pinnedItems2;
                    int i75 = 0;
                    while (true) {
                        if (i75 < length10) {
                            i11 = size3;
                            if (iArr4[i75] < iIntValue2) {
                                i75++;
                                size3 = i11;
                            } else {
                                z6 = false;
                            }
                        } else {
                            i11 = size3;
                        }
                    }
                } else {
                    if (iArrCopyOf3[iM6461h2] < iIntValue2) {
                        list = pinnedItems2;
                        i11 = size3;
                        iArr4 = iArrCopyOf3;
                    }
                    list = pinnedItems2;
                    i11 = size3;
                    iArr4 = iArrCopyOf3;
                    z6 = false;
                }
                z6 = true;
            } else {
                list = pinnedItems2;
                i11 = size3;
                iArr4 = iArrCopyOf3;
                z6 = false;
            }
            if (z6) {
                long jM6494q6 = lazyStaggeredGridMeasureContext2.m6494q(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                if (listN2 == null) {
                    listN2 = new ArrayList();
                }
                List list3 = listN2;
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM6523e6 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6523e(iIntValue2, jM6494q6);
                lazyStaggeredGridMeasuredItemM6523e6.m6544s(mainAxisSizeWithSpacings4, 0, iMin);
                mainAxisSizeWithSpacings4 += lazyStaggeredGridMeasuredItemM6523e6.getMainAxisSizeWithSpacings();
                list3.add(lazyStaggeredGridMeasuredItemM6523e6);
                listN2 = list3;
            }
            i74++;
            pinnedItems2 = list;
            size3 = i11;
            i5 = i5;
            iArr3 = iArr3;
            iArrCopyOf3 = iArr4;
        }
        int[] iArr16 = iArr3;
        int[] iArr17 = iArrCopyOf3;
        int i76 = i5;
        if (listN2 == null) {
            listN2 = CollectionsKt.m151042n();
        }
        final ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(listN);
        arrayList2.addAll(listM6499a);
        arrayList2.addAll(listN2);
        lazyStaggeredGridMeasureContext.getState().getItemAnimator().m6224m((int) scrollToBeConsumed, iM23518l, i8, arrayList2, lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m6524f(), lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), false, lazyStaggeredGridMeasureContext.getLaneCount(), false, ArraysKt.m150969c1(iArrCopyOf2), ArraysKt.m150963Z0(iArr7) + beforeContentPadding, lazyStaggeredGridMeasureContext.getCoroutineScope(), lazyStaggeredGridMeasureContext.getGraphicsContext());
        long jM6222i2 = lazyStaggeredGridMeasureContext.getState().getItemAnimator().m6222i();
        if (IntSize.m23635e(jM6222i2, IntSize.INSTANCE.m23641a())) {
            i9 = iM23518l;
            i10 = i8;
        } else {
            int i77 = lazyStaggeredGridMeasureContext.getIsVertical() ? i8 : iM23518l;
            int iM23538i = ConstraintsKt.m23538i(lazyStaggeredGridMeasureContext.getConstraints(), Math.max(iM23518l, IntSize.m23637g(jM6222i2)));
            int iM23537h2 = ConstraintsKt.m23537h(lazyStaggeredGridMeasureContext.getConstraints(), Math.max(i8, IntSize.m23636f(jM6222i2)));
            int i78 = lazyStaggeredGridMeasureContext.getIsVertical() ? iM23537h2 : iM23538i;
            if (i78 != i77) {
                int size4 = arrayList2.size();
                for (int i79 = 0; i79 < size4; i79++) {
                    ((LazyStaggeredGridMeasuredItem) arrayList2.get(i79)).m6546u(i78);
                }
            }
            i10 = iM23537h2;
            i9 = iM23538i;
        }
        int i80 = i4;
        int i81 = 0;
        while (true) {
            if (i81 >= i80) {
                z3 = false;
                break;
            }
            if (iArr7[i81] > lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                z3 = true;
                break;
            }
            i81++;
        }
        if (z3) {
            z4 = true;
        } else {
            int length11 = iArr17.length;
            int i82 = 0;
            while (true) {
                if (i82 >= length11) {
                    z5 = true;
                    break;
                }
                if (!(iArr17[i82] < i76 + (-1))) {
                    z5 = false;
                    break;
                }
                i82++;
            }
            if (z5) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        return new LazyStaggeredGridMeasureResult(iArr16, iArrCopyOf2, scrollToBeConsumed, AbstractC1627e.m19872b(measureScope, i9, i10, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$30
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m6512b(Placeable.PlacementScope placementScope) {
                List list4 = arrayList2;
                LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext2;
                int size5 = list4.size();
                for (int i83 = 0; i83 < size5; i83++) {
                    ((LazyStaggeredGridMeasuredItem) list4.get(i83)).m6543r(placementScope, lazyStaggeredGridMeasureContext3);
                }
                ObservableScopeInvalidator.m6359a(lazyStaggeredGridMeasureContext2.getState().getPlacementScopeInvalidator());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m6512b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null), z4, lazyStaggeredGridMeasureContext.getIsVertical(), z10, lazyStaggeredGridMeasureContext.getResolvedSlots(), lazyStaggeredGridMeasureContext.getItemProvider().mo6445d(), measureScope, i76, listM6499a, IntSizeKt.m23642a(i9, i10), i41, iD, lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), lazyStaggeredGridMeasureContext.getCoroutineScope(), null);
    }

    /* JADX INFO: renamed from: i */
    private static final boolean m6507i(int[] iArr, int[] iArr2, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (iArr2[i3] < Math.max(-lazyStaggeredGridMeasureContext.getMainAxisSpacing(), 0) && i4 > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    private static final boolean m6508j(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i3) {
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (m6501c(lazyStaggeredGridMeasureContext, iArr[i4], i4) == -1 && iArr2[i4] != iArr2[i3]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i5 = 0; i5 < length2; i5++) {
            if (m6501c(lazyStaggeredGridMeasureContext, iArr[i5], i5) != -1 && iArr2[i5] >= iArr2[i3]) {
                return true;
            }
        }
        int iM6461h = lazyStaggeredGridMeasureContext.getLaneInfo().m6461h(0);
        return (iM6461h == 0 || iM6461h == -1 || iM6461h == -2) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public static final LazyStaggeredGridMeasureResult m6509k(LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridState lazyStaggeredGridState, List list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j3, boolean z2, boolean z3, long j4, int i3, int i4, int i5, int i6, CoroutineScope coroutineScope, GraphicsContext graphicsContext) {
        int i7;
        int iM6505g;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j3, z2, lazyLayoutMeasureScope, i3, j4, i5, i6, z3, i4, coroutineScope, graphicsContext, null);
        int[] iArrM6588O = lazyStaggeredGridState.m6588O(lazyStaggeredGridItemProvider, lazyStaggeredGridState.getScrollPosition().getIndices());
        int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition().getScrollOffsets();
        if (iArrM6588O.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            lazyStaggeredGridMeasureContext.getLaneInfo().m6463j();
            int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr = new int[laneCount];
            int i8 = 0;
            while (i8 < laneCount) {
                if (i8 >= iArrM6588O.length || (iM6505g = iArrM6588O[i8]) == -1) {
                    iM6505g = i8 == 0 ? 0 : m6505g(iArr, SpanRange.m6610a(0, i8)) + 1;
                }
                iArr[i8] = iM6505g;
                lazyStaggeredGridMeasureContext.getLaneInfo().m6465l(iArr[i8], i8);
                i8++;
            }
            iArrM6588O = iArr;
        }
        if (scrollOffsets.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            int laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr2 = new int[laneCount2];
            int i9 = 0;
            while (i9 < laneCount2) {
                if (i9 < scrollOffsets.length) {
                    i7 = scrollOffsets[i9];
                } else {
                    i7 = i9 == 0 ? 0 : iArr2[i9 - 1];
                }
                iArr2[i9] = i7;
                i9++;
            }
            scrollOffsets = iArr2;
        }
        return m6506h(lazyStaggeredGridMeasureContext, Math.round(lazyStaggeredGridState.getScrollToBeConsumed()), iArrM6588O, scrollOffsets, true);
    }

    /* JADX INFO: renamed from: l */
    private static final void m6510l(int[] iArr, int i3) {
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = iArr[i4] + i3;
        }
    }
}
