package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.gestures.snapping.SnapPositionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u001añ\u0001\u0010)\u001a\u00020(*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2/\u0010'\u001a+\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%\u0012\u0004\u0012\u00020&0!H\u0000ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001aO\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020-0\"H\u0002¢\u0006\u0004\b/\u00100\u001aG\u00102\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020-0\"H\u0002¢\u0006\u0004\b2\u00103\u001aO\u00107\u001a\u0004\u0018\u00010-2\u0006\u00104\u001a\u00020\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b7\u00108\u001aj\u0010=\u001a\u00020-*\u00020\u00002\u0006\u00109\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a\u0093\u0001\u0010J\u001a\b\u0012\u0004\u0012\u00020-0I*\u00020\u00002\f\u0010?\u001a\b\u0012\u0004\u0012\u00020-0\u00192\f\u0010@\u001a\b\u0012\u0004\u0012\u00020-0\u00192\f\u0010A\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010B\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\bJ\u0010K\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "", "pageCount", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "pagerItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenPages", "currentPage", "currentPageOffset", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/ui/Alignment$Vertical;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "horizontalAlignment", "", "reverseLayout", "Landroidx/compose/ui/unit/IntOffset;", "visualPageOffset", "pageAvailableSize", "beyondViewportPageCount", "", "pinnedPages", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "snapPosition", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "placementScopeInvalidator", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/foundation/pager/PagerMeasureResult;", "h", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/PagerMeasureResult;", "currentLastPage", "pagesCount", "Landroidx/compose/foundation/pager/MeasuredPage;", "getAndMeasure", "e", "(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "currentFirstPage", "f", "(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "viewportSize", "visiblePagesInfo", "itemSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILjava/util/List;IIILandroidx/compose/foundation/gestures/snapping/SnapPosition;I)Landroidx/compose/foundation/pager/MeasuredPage;", "index", "childConstraints", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "g", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZI)Landroidx/compose/foundation/pager/MeasuredPage;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "Landroidx/compose/ui/unit/Density;", "density", "", "c", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILandroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/unit/Density;II)Ljava/util/List;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagerMeasureKt {
    /* JADX INFO: renamed from: b */
    private static final MeasuredPage m6685b(int i3, List list, int i4, int i5, int i6, SnapPosition snapPosition, int i7) {
        Object obj;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            MeasuredPage measuredPage = (MeasuredPage) obj2;
            float f3 = -Math.abs(SnapPositionKt.m4953a(i3, i4, i5, i6, measuredPage.getOffset(), measuredPage.getIndex(), snapPosition, i7));
            int iP = CollectionsKt.m151044p(list);
            int i8 = 1;
            if (1 <= iP) {
                while (true) {
                    Object obj3 = list.get(i8);
                    MeasuredPage measuredPage2 = (MeasuredPage) obj3;
                    float f4 = -Math.abs(SnapPositionKt.m4953a(i3, i4, i5, i6, measuredPage2.getOffset(), measuredPage2.getIndex(), snapPosition, i7));
                    if (Float.compare(f3, f4) < 0) {
                        obj2 = obj3;
                        f3 = f4;
                    }
                    if (i8 == iP) {
                        break;
                    }
                    i8++;
                }
            }
            obj = obj2;
        }
        return (MeasuredPage) obj;
    }

    /* JADX INFO: renamed from: c */
    private static final List m6686c(LazyLayoutMeasureScope lazyLayoutMeasureScope, List list, List list2, List list3, int i3, int i4, int i5, int i6, int i7, Orientation orientation, boolean z2, Density density, int i8, int i9) {
        int i10 = i7;
        int i11 = i9 + i8;
        int i12 = orientation == Orientation.Vertical ? i4 : i3;
        boolean z3 = i5 < Math.min(i12, i6);
        if (z3 && i10 != 0) {
            throw new IllegalStateException(("non-zero pagesScrollOffset=" + i10).toString());
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z3) {
            int size = list2.size();
            int i13 = i10;
            for (int i14 = 0; i14 < size; i14++) {
                MeasuredPage measuredPage = (MeasuredPage) list2.get(i14);
                i13 -= i11;
                measuredPage.m6647i(i13, i3, i4);
                arrayList.add(measuredPage);
            }
            int size2 = list.size();
            for (int i15 = 0; i15 < size2; i15++) {
                MeasuredPage measuredPage2 = (MeasuredPage) list.get(i15);
                measuredPage2.m6647i(i10, i3, i4);
                arrayList.add(measuredPage2);
                i10 += i11;
            }
            int size3 = list3.size();
            for (int i16 = 0; i16 < size3; i16++) {
                MeasuredPage measuredPage3 = (MeasuredPage) list3.get(i16);
                measuredPage3.m6647i(i10, i3, i4);
                arrayList.add(measuredPage3);
                i10 += i11;
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("No extra pages");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i17 = 0; i17 < size4; i17++) {
                iArr[i17] = i9;
            }
            int[] iArr2 = new int[size4];
            for (int i18 = 0; i18 < size4; i18++) {
                iArr2[i18] = 0;
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5038c = Arrangement.Absolute.f7240a.m5038c(lazyLayoutMeasureScope.mo4394w(i8));
            if (orientation == Orientation.Vertical) {
                horizontalOrVerticalM5038c.mo5044c(density, i12, iArr, iArr2);
            } else {
                horizontalOrVerticalM5038c.mo5040b(density, i12, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntProgression intProgressionR0 = ArraysKt.m150998r0(iArr2);
            if (z2) {
                intProgressionR0 = RangesKt.m151918s(intProgressionR0);
            }
            int first = intProgressionR0.getFirst();
            int last = intProgressionR0.getLast();
            int step = intProgressionR0.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size5 = iArr2[first];
                    MeasuredPage measuredPage4 = (MeasuredPage) list.get(m6687d(first, z2, size4));
                    if (z2) {
                        size5 = (i12 - size5) - measuredPage4.getSize();
                    }
                    measuredPage4.m6647i(size5, i3, i4);
                    arrayList.add(measuredPage4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static final int m6687d(int i3, boolean z2, int i4) {
        return !z2 ? i3 : (i4 - i3) - 1;
    }

    /* JADX INFO: renamed from: e */
    private static final List m6688e(int i3, int i4, int i5, List list, Function1 function1) {
        int iMin = Math.min(i5 + i3, i4 - 1);
        int i6 = i3 + 1;
        ArrayList arrayList = null;
        if (i6 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i6)));
                if (i6 == iMin) {
                    break;
                }
                i6++;
            }
        }
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            int iIntValue = ((Number) list.get(i7)).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i4) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? CollectionsKt.m151042n() : arrayList;
    }

    /* JADX INFO: renamed from: f */
    private static final List m6689f(int i3, int i4, List list, Function1 function1) {
        int iMax = Math.max(0, i3 - i4);
        int i5 = i3 - 1;
        ArrayList arrayList = null;
        if (iMax <= i5) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i5)));
                if (i5 == iMax) {
                    break;
                }
                i5--;
            }
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            int iIntValue = ((Number) list.get(i6)).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? CollectionsKt.m151042n() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final MeasuredPage m6690g(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i3, long j3, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j4, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i4) {
        return new MeasuredPage(i3, i4, lazyLayoutMeasureScope.mo6275Y(i3, j3), j4, pagerLazyLayoutItemProvider.getKey(i3), orientation, horizontal, vertical, layoutDirection, z2, null);
    }

    /* JADX INFO: renamed from: h */
    public static final PagerMeasureResult m6691h(final LazyLayoutMeasureScope lazyLayoutMeasureScope, int i3, final PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, int i4, int i5, int i6, int i7, int i8, int i9, long j3, final Orientation orientation, final Alignment.Vertical vertical, final Alignment.Horizontal horizontal, final boolean z2, final long j4, final int i10, int i11, List list, SnapPosition snapPosition, final MutableState mutableState, CoroutineScope coroutineScope, Function3 function3) {
        int i12;
        int i13;
        int i14;
        int i15;
        MeasuredPage measuredPage;
        int i16;
        List list2;
        List arrayList;
        List arrayList2;
        if (i5 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        int iD = RangesKt.m151903d(i10 + i7, 0);
        if (i3 <= 0) {
            return new PagerMeasureResult(CollectionsKt.m151042n(), i10, i7, i6, orientation, -i5, i4 + i6, false, i11, null, null, 0.0f, 0, false, snapPosition, (MeasureResult) function3.invoke(Integer.valueOf(Constraints.m23520n(j3)), Integer.valueOf(Constraints.m23519m(j3)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4
                /* JADX INFO: renamed from: b */
                public final void m6693b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m6693b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }), false, null, null, coroutineScope, 393216, null);
        }
        Orientation orientation2 = Orientation.Vertical;
        final long jM23531b = ConstraintsKt.m23531b(0, orientation == orientation2 ? Constraints.m23518l(j3) : i10, 0, orientation != orientation2 ? Constraints.m23517k(j3) : i10, 5, null);
        int i17 = i8;
        int i18 = i9;
        while (i17 > 0 && i18 > 0) {
            i17--;
            i18 -= iD;
        }
        int i19 = i18 * (-1);
        if (i17 >= i3) {
            i17 = i3 - 1;
            i19 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i20 = -i5;
        int i21 = (i7 < 0 ? i7 : 0) + i20;
        int i22 = i19 + i21;
        int iMax = 0;
        while (i22 < 0 && i17 > 0) {
            int i23 = i17 - 1;
            ArrayDeque arrayDeque2 = arrayDeque;
            int i24 = iD;
            MeasuredPage measuredPageM6690g = m6690g(lazyLayoutMeasureScope, i23, jM23531b, pagerLazyLayoutItemProvider, j4, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z2, i10);
            arrayDeque2.add(0, measuredPageM6690g);
            iMax = Math.max(iMax, measuredPageM6690g.getCrossAxisSize());
            i22 += i24;
            i17 = i23;
            i21 = i21;
            arrayDeque = arrayDeque2;
            iD = i24;
            i20 = i20;
        }
        int i25 = i22;
        int i26 = i20;
        int i27 = i21;
        ArrayDeque arrayDeque3 = arrayDeque;
        int i28 = iD;
        int i29 = (i25 < i27 ? i27 : i25) - i27;
        int i30 = i4 + i6;
        int iD2 = RangesKt.m151903d(i30, 0);
        int i31 = -i29;
        int i32 = i17;
        int i33 = 0;
        boolean z3 = false;
        while (i33 < arrayDeque3.size()) {
            if (i31 >= iD2) {
                arrayDeque3.remove(i33);
                z3 = true;
            } else {
                i32++;
                i31 += i28;
                i33++;
            }
        }
        int i34 = i17;
        int i35 = i29;
        boolean z4 = z3;
        int i36 = i32;
        int i37 = i31;
        while (i36 < i3 && (i37 < iD2 || i37 <= 0 || arrayDeque3.isEmpty())) {
            int i38 = i30;
            int i39 = i36;
            int i40 = i34;
            int i41 = iD2;
            int i42 = i37;
            int i43 = i28;
            MeasuredPage measuredPageM6690g2 = m6690g(lazyLayoutMeasureScope, i36, jM23531b, pagerLazyLayoutItemProvider, j4, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z2, i10);
            int i44 = i3 - 1;
            i37 = (i39 == i44 ? i10 : i43) + i42;
            if (i37 > i27 || i39 == i44) {
                iMax = Math.max(iMax, measuredPageM6690g2.getCrossAxisSize());
                arrayDeque3.add(measuredPageM6690g2);
                i34 = i40;
            } else {
                i35 -= i43;
                i34 = i39 + 1;
                z4 = true;
            }
            i36 = i39 + 1;
            i30 = i38;
            i28 = i43;
            iD2 = i41;
        }
        int i45 = i34;
        int i46 = i30;
        int i47 = i36;
        int i48 = i37;
        int i49 = i28;
        if (i48 < i4) {
            int i50 = i4 - i48;
            int i51 = i35 - i50;
            int i52 = i50 + i48;
            i15 = i45;
            int i53 = i49;
            int i54 = i51;
            while (i54 < i5 && i15 > 0) {
                i15--;
                int i55 = i53;
                MeasuredPage measuredPageM6690g3 = m6690g(lazyLayoutMeasureScope, i15, jM23531b, pagerLazyLayoutItemProvider, j4, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z2, i10);
                arrayDeque3.add(0, measuredPageM6690g3);
                iMax = Math.max(iMax, measuredPageM6690g3.getCrossAxisSize());
                i54 += i55;
                i53 = i55;
            }
            i12 = i53;
            if (i54 < 0) {
                i13 = i52 + i54;
                i14 = 0;
            } else {
                i14 = i54;
                i13 = i52;
            }
        } else {
            i12 = i49;
            i13 = i48;
            i14 = i35;
            i15 = i45;
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        int i56 = -i14;
        MeasuredPage measuredPage2 = (MeasuredPage) arrayDeque3.first();
        if (i5 > 0 || i7 < 0) {
            int size = arrayDeque3.size();
            int i57 = i14;
            int i58 = 0;
            while (i58 < size && i57 != 0 && i12 <= i57 && i58 != CollectionsKt.m151044p(arrayDeque3)) {
                i57 -= i12;
                i58++;
                measuredPage2 = (MeasuredPage) arrayDeque3.get(i58);
            }
            measuredPage = measuredPage2;
            i16 = i57;
        } else {
            i16 = i14;
            measuredPage = measuredPage2;
        }
        int i59 = iMax;
        MeasuredPage measuredPage3 = measuredPage;
        List listM6689f = m6689f(i15, i11, list, new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final MeasuredPage m6695b(int i60) {
                LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                return PagerMeasureKt.m6690g(lazyLayoutMeasureScope2, i60, jM23531b, pagerLazyLayoutItemProvider, j4, orientation, horizontal, vertical, lazyLayoutMeasureScope2.getLayoutDirection(), z2, i10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m6695b(((Number) obj).intValue());
            }
        });
        int size2 = listM6689f.size();
        int iMax2 = i59;
        for (int i60 = 0; i60 < size2; i60++) {
            iMax2 = Math.max(iMax2, ((MeasuredPage) listM6689f.get(i60)).getCrossAxisSize());
        }
        int i61 = i12;
        List listM6688e = m6688e(((MeasuredPage) arrayDeque3.last()).getIndex(), i3, i11, list, new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final MeasuredPage m6694b(int i62) {
                LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                return PagerMeasureKt.m6690g(lazyLayoutMeasureScope2, i62, jM23531b, pagerLazyLayoutItemProvider, j4, orientation, horizontal, vertical, lazyLayoutMeasureScope2.getLayoutDirection(), z2, i10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m6694b(((Number) obj).intValue());
            }
        });
        int size3 = listM6688e.size();
        int iMax3 = iMax2;
        for (int i62 = 0; i62 < size3; i62++) {
            iMax3 = Math.max(iMax3, ((MeasuredPage) listM6688e.get(i62)).getCrossAxisSize());
        }
        boolean z5 = Intrinsics.m151739e(measuredPage3, arrayDeque3.first()) && listM6689f.isEmpty() && listM6688e.isEmpty();
        Orientation orientation3 = Orientation.Vertical;
        int iM23538i = ConstraintsKt.m23538i(j3, orientation == orientation3 ? iMax3 : i13);
        if (orientation == orientation3) {
            iMax3 = i13;
        }
        int iM23537h = ConstraintsKt.m23537h(j3, iMax3);
        final List listM6686c = m6686c(lazyLayoutMeasureScope, arrayDeque3, listM6689f, listM6688e, iM23538i, iM23537h, i13, i4, i56, orientation, z2, lazyLayoutMeasureScope, i7, i10);
        if (z5) {
            list2 = listM6686c;
        } else {
            ArrayList arrayList3 = new ArrayList(listM6686c.size());
            int size4 = listM6686c.size();
            for (int i63 = 0; i63 < size4; i63++) {
                Object obj = listM6686c.get(i63);
                MeasuredPage measuredPage4 = (MeasuredPage) obj;
                if (measuredPage4.getIndex() >= ((MeasuredPage) arrayDeque3.first()).getIndex() && measuredPage4.getIndex() <= ((MeasuredPage) arrayDeque3.last()).getIndex()) {
                    arrayList3.add(obj);
                }
            }
            list2 = arrayList3;
        }
        if (listM6689f.isEmpty()) {
            arrayList = CollectionsKt.m151042n();
        } else {
            arrayList = new ArrayList(listM6686c.size());
            int size5 = listM6686c.size();
            for (int i64 = 0; i64 < size5; i64++) {
                Object obj2 = listM6686c.get(i64);
                if (((MeasuredPage) obj2).getIndex() < ((MeasuredPage) arrayDeque3.first()).getIndex()) {
                    arrayList.add(obj2);
                }
            }
        }
        List list3 = arrayList;
        if (listM6688e.isEmpty()) {
            arrayList2 = CollectionsKt.m151042n();
        } else {
            arrayList2 = new ArrayList(listM6686c.size());
            int size6 = listM6686c.size();
            for (int i65 = 0; i65 < size6; i65++) {
                Object obj3 = listM6686c.get(i65);
                if (((MeasuredPage) obj3).getIndex() > ((MeasuredPage) arrayDeque3.last()).getIndex()) {
                    arrayList2.add(obj3);
                }
            }
        }
        List list4 = arrayList2;
        int i66 = i13;
        MeasuredPage measuredPageM6685b = m6685b(orientation == Orientation.Vertical ? iM23537h : iM23538i, list2, i5, i6, i61, snapPosition, i3);
        return new PagerMeasureResult(list2, i10, i7, i6, orientation, i26, i46, z2, i11, measuredPage3, measuredPageM6685b, i61 == 0 ? 0.0f : RangesKt.m151911l((snapPosition.mo4952a(i4, i10, i5, i6, measuredPageM6685b != null ? measuredPageM6685b.getIndex() : 0, i3) - (measuredPageM6685b != null ? measuredPageM6685b.getOffset() : 0)) / i61, -0.5f, 0.5f), i16, i47 < i3 || i66 > i4, snapPosition, (MeasureResult) function3.invoke(Integer.valueOf(iM23538i), Integer.valueOf(iM23537h), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m6692b(Placeable.PlacementScope placementScope) {
                List list5 = listM6686c;
                int size7 = list5.size();
                for (int i67 = 0; i67 < size7; i67++) {
                    ((MeasuredPage) list5.get(i67)).m6646h(placementScope);
                }
                ObservableScopeInvalidator.m6359a(mutableState);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                m6692b((Placeable.PlacementScope) obj4);
                return Unit.f175455a;
            }
        }), z4, list3, list4, coroutineScope);
    }
}
