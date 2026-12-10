package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableState;
import com.google.android.gms.ads.RequestConfiguration;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000¦\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a¸\u0002\u00102\u001a\u0002012\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#23\u0010*\u001a/\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0)0\u001d0%2/\u00100\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0%¢\u0006\u0002\b.\u0012\u0004\u0012\u00020/0+H\u0000ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u0093\u0001\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001a0=2\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u001d2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b>\u0010?\u001a-\u0010C\u001a\u00020-\"\u0004\b\u0000\u0010@*\b\u0012\u0004\u0012\u00028\u00000=2\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000AH\u0002¢\u0006\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, m150671d2 = {"", "itemsCount", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "", "scrollToBeConsumed", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "isVertical", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "reverseLayout", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "itemAnimator", "slotsPerLine", "", "pinnedItems", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "Lkotlin/Pair;", "prefetchInfoRetriever", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "lines", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;)Ljava/util/List;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "arr", "a", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridMeasureKt {
    /* JADX INFO: renamed from: a */
    private static final void m5991a(List list, Object[] objArr) {
        for (Object obj : objArr) {
            list.add(obj);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final List m5992b(List list, List list2, List list3, int i3, int i4, int i5, int i6, int i7, boolean z2, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z3, Density density) {
        int i8 = z2 ? i4 : i3;
        boolean z4 = i5 < Math.min(i8, i6);
        if (z4 && i7 != 0) {
            throw new IllegalStateException("non-zero firstLineScrollOffset");
        }
        int size = list.size();
        int length = 0;
        for (int i9 = 0; i9 < size; i9++) {
            length += ((LazyGridMeasuredLine) list.get(i9)).getItems().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (!z4) {
            int size2 = list2.size() - 1;
            if (size2 >= 0) {
                int mainAxisSizeWithSpacings = i7;
                while (true) {
                    int i10 = size2 - 1;
                    LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) list2.get(size2);
                    mainAxisSizeWithSpacings -= lazyGridMeasuredItem.getMainAxisSizeWithSpacings();
                    lazyGridMeasuredItem.mo5812h(mainAxisSizeWithSpacings, 0, i3, i4);
                    arrayList.add(lazyGridMeasuredItem);
                    if (i10 < 0) {
                        break;
                    }
                    size2 = i10;
                }
            }
            int size3 = list.size();
            int mainAxisSizeWithSpacings2 = i7;
            for (int i11 = 0; i11 < size3; i11++) {
                LazyGridMeasuredLine lazyGridMeasuredLine = (LazyGridMeasuredLine) list.get(i11);
                m5991a(arrayList, lazyGridMeasuredLine.m6022f(mainAxisSizeWithSpacings2, i3, i4));
                mainAxisSizeWithSpacings2 += lazyGridMeasuredLine.getMainAxisSizeWithSpacings();
            }
            int size4 = list3.size();
            for (int i12 = 0; i12 < size4; i12++) {
                LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) list3.get(i12);
                lazyGridMeasuredItem2.mo5812h(mainAxisSizeWithSpacings2, 0, i3, i4);
                arrayList.add(lazyGridMeasuredItem2);
                mainAxisSizeWithSpacings2 += lazyGridMeasuredItem2.getMainAxisSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no items");
            }
            int size5 = list.size();
            int[] iArr = new int[size5];
            for (int i13 = 0; i13 < size5; i13++) {
                iArr[i13] = ((LazyGridMeasuredLine) list.get(m5993c(i13, z3, size5))).getMainAxisSize();
            }
            int[] iArr2 = new int[size5];
            for (int i14 = 0; i14 < size5; i14++) {
                iArr2[i14] = 0;
            }
            if (z2) {
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalArrangement");
                }
                vertical.mo5044c(density, i8, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalArrangement");
                }
                horizontal.mo5040b(density, i8, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntProgression intProgressionR0 = ArraysKt.m150998r0(iArr2);
            if (z3) {
                intProgressionR0 = RangesKt.m151918s(intProgressionR0);
            }
            int first = intProgressionR0.getFirst();
            int last = intProgressionR0.getLast();
            int step = intProgressionR0.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int mainAxisSize = iArr2[first];
                    LazyGridMeasuredLine lazyGridMeasuredLine2 = (LazyGridMeasuredLine) list.get(m5993c(first, z3, size5));
                    if (z3) {
                        mainAxisSize = (i8 - mainAxisSize) - lazyGridMeasuredLine2.getMainAxisSize();
                    }
                    m5991a(arrayList, lazyGridMeasuredLine2.m6022f(mainAxisSize, i3, i4));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static final int m5993c(int i3, boolean z2, int i4) {
        return !z2 ? i3 : (i4 - i3) - 1;
    }

    /* JADX INFO: renamed from: d */
    public static final LazyGridMeasureResult m5994d(int i3, LazyGridMeasuredLineProvider lazyGridMeasuredLineProvider, LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, int i4, int i5, int i6, int i7, int i8, int i9, float f3, long j3, boolean z2, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z3, Density density, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i10, List list, CoroutineScope coroutineScope, final MutableState mutableState, GraphicsContext graphicsContext, Function1 function1, Function3 function3) {
        boolean z4;
        int i11;
        int mainAxisSizeWithSpacings;
        LazyGridMeasuredLine lazyGridMeasuredLine;
        int i12;
        int iM23538i;
        int iM23537h;
        List list2;
        LazyGridMeasuredItem[] items;
        LazyGridMeasuredItem lazyGridMeasuredItem;
        int i13;
        if (i5 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        if (i3 <= 0) {
            int iM23520n = Constraints.m23520n(j3);
            int iM23519m = Constraints.m23519m(j3);
            lazyLayoutItemAnimator.m6224m(0, iM23520n, iM23519m, new ArrayList(), lazyGridMeasuredItemProvider.m6016e(), lazyGridMeasuredItemProvider, z2, false, i10, false, 0, 0, coroutineScope, graphicsContext);
            long jM6222i = lazyLayoutItemAnimator.m6222i();
            if (!IntSize.m23635e(jM6222i, IntSize.INSTANCE.m23641a())) {
                iM23520n = ConstraintsKt.m23538i(j3, IntSize.m23637g(jM6222i));
                iM23519m = ConstraintsKt.m23537h(j3, IntSize.m23636f(jM6222i));
            }
            return new LazyGridMeasureResult(null, 0, false, 0.0f, (MeasureResult) function3.invoke(Integer.valueOf(iM23520n), Integer.valueOf(iM23519m), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
                /* JADX INFO: renamed from: b */
                public final void m5995b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5995b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }), false, coroutineScope, density, i10, function1, CollectionsKt.m151042n(), -i5, i4 + i6, 0, z3, z2 ? Orientation.Vertical : Orientation.Horizontal, i6, i7);
        }
        int iRound = Math.round(f3);
        int i14 = i9 - iRound;
        if (i8 == 0 && i14 < 0) {
            iRound += i14;
            i14 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i15 = -i5;
        int i16 = (i7 < 0 ? i7 : 0) + i15;
        int mainAxisSizeWithSpacings2 = i14 + i16;
        int i17 = i8;
        while (mainAxisSizeWithSpacings2 < 0 && i17 > 0) {
            i17--;
            LazyGridMeasuredLine lazyGridMeasuredLineM6024c = lazyGridMeasuredLineProvider.m6024c(i17);
            arrayDeque.add(0, lazyGridMeasuredLineM6024c);
            mainAxisSizeWithSpacings2 += lazyGridMeasuredLineM6024c.getMainAxisSizeWithSpacings();
        }
        if (mainAxisSizeWithSpacings2 < i16) {
            iRound += mainAxisSizeWithSpacings2;
            mainAxisSizeWithSpacings2 = i16;
        }
        int i18 = mainAxisSizeWithSpacings2 - i16;
        int i19 = i4 + i6;
        int i20 = i17;
        int iD = RangesKt.m151903d(i19, 0);
        int i21 = i20;
        int mainAxisSizeWithSpacings3 = i18;
        int mainAxisSizeWithSpacings4 = -i18;
        int i22 = 0;
        boolean z5 = false;
        while (true) {
            z4 = true;
            if (i22 >= arrayDeque.size()) {
                break;
            }
            if (mainAxisSizeWithSpacings4 >= iD) {
                arrayDeque.remove(i22);
                z5 = true;
            } else {
                i21++;
                mainAxisSizeWithSpacings4 += ((LazyGridMeasuredLine) arrayDeque.get(i22)).getMainAxisSizeWithSpacings();
                i22++;
            }
        }
        int mainAxisSizeWithSpacings5 = mainAxisSizeWithSpacings4;
        boolean z6 = z5;
        int i23 = i21;
        int i24 = i20;
        while (i23 < i3 && (mainAxisSizeWithSpacings5 < iD || mainAxisSizeWithSpacings5 <= 0 || arrayDeque.isEmpty())) {
            int i25 = iD;
            LazyGridMeasuredLine lazyGridMeasuredLineM6024c2 = lazyGridMeasuredLineProvider.m6024c(i23);
            if (lazyGridMeasuredLineM6024c2.m6021e()) {
                break;
            }
            mainAxisSizeWithSpacings5 += lazyGridMeasuredLineM6024c2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings5 <= i16) {
                i13 = i16;
                if (((LazyGridMeasuredItem) ArraysKt.m150949O0(lazyGridMeasuredLineM6024c2.getItems())).getIndex() != i3 - 1) {
                    mainAxisSizeWithSpacings3 -= lazyGridMeasuredLineM6024c2.getMainAxisSizeWithSpacings();
                    i24 = i23 + 1;
                    z6 = true;
                }
                i23++;
                iD = i25;
                i16 = i13;
            } else {
                i13 = i16;
            }
            arrayDeque.add(lazyGridMeasuredLineM6024c2);
            i24 = i24;
            i23++;
            iD = i25;
            i16 = i13;
        }
        int i26 = i24;
        if (mainAxisSizeWithSpacings5 < i4) {
            int i27 = i4 - mainAxisSizeWithSpacings5;
            int i28 = mainAxisSizeWithSpacings5 + i27;
            int i29 = i26;
            mainAxisSizeWithSpacings = mainAxisSizeWithSpacings3 - i27;
            while (mainAxisSizeWithSpacings < i5 && i29 > 0) {
                int i30 = i29 - 1;
                LazyGridMeasuredLine lazyGridMeasuredLineM6024c3 = lazyGridMeasuredLineProvider.m6024c(i30);
                arrayDeque.add(0, lazyGridMeasuredLineM6024c3);
                mainAxisSizeWithSpacings += lazyGridMeasuredLineM6024c3.getMainAxisSizeWithSpacings();
                i29 = i30;
            }
            iRound += i27;
            if (mainAxisSizeWithSpacings < 0) {
                iRound += mainAxisSizeWithSpacings;
                i11 = i28 + mainAxisSizeWithSpacings;
                mainAxisSizeWithSpacings = 0;
            } else {
                i11 = i28;
            }
        } else {
            i11 = mainAxisSizeWithSpacings5;
            mainAxisSizeWithSpacings = mainAxisSizeWithSpacings3;
        }
        float f4 = (MathKt.m151828a(Math.round(f3)) != MathKt.m151828a(iRound) || Math.abs(Math.round(f3)) < Math.abs(iRound)) ? f3 : iRound;
        if (mainAxisSizeWithSpacings < 0) {
            throw new IllegalArgumentException("negative initial offset");
        }
        int i31 = -mainAxisSizeWithSpacings;
        LazyGridMeasuredLine lazyGridMeasuredLine2 = (LazyGridMeasuredLine) arrayDeque.first();
        LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ArraysKt.m150996q0(lazyGridMeasuredLine2.getItems());
        int index = lazyGridMeasuredItem2 != null ? lazyGridMeasuredItem2.getIndex() : 0;
        LazyGridMeasuredLine lazyGridMeasuredLine3 = (LazyGridMeasuredLine) arrayDeque.m150838o();
        int index2 = (lazyGridMeasuredLine3 == null || (items = lazyGridMeasuredLine3.getItems()) == null || (lazyGridMeasuredItem = (LazyGridMeasuredItem) ArraysKt.m150957W0(items)) == null) ? 0 : lazyGridMeasuredItem.getIndex();
        int size = list.size();
        List listN = null;
        int i32 = mainAxisSizeWithSpacings;
        List listN2 = null;
        int i33 = 0;
        while (i33 < size) {
            int i34 = size;
            int iIntValue = ((Number) list.get(i33)).intValue();
            if (iIntValue >= 0 && iIntValue < index) {
                int iM6025d = lazyGridMeasuredLineProvider.m6025d(iIntValue);
                LazyGridMeasuredItem lazyGridMeasuredItemMo5823a = lazyGridMeasuredItemProvider.mo5823a(iIntValue, 0, iM6025d, lazyGridMeasuredLineProvider.m6023a(0, iM6025d));
                if (listN2 == null) {
                    listN2 = new ArrayList();
                }
                List list3 = listN2;
                list3.add(lazyGridMeasuredItemMo5823a);
                listN2 = list3;
            }
            i33++;
            size = i34;
            index = index;
            f4 = f4;
        }
        int i35 = index;
        float f5 = f4;
        if (listN2 == null) {
            listN2 = CollectionsKt.m151042n();
        }
        List list4 = listN2;
        int size2 = list.size();
        int i36 = 0;
        while (i36 < size2) {
            int iIntValue2 = ((Number) list.get(i36)).intValue();
            if (index2 + 1 <= iIntValue2 && iIntValue2 < i3) {
                int iM6025d2 = lazyGridMeasuredLineProvider.m6025d(iIntValue2);
                LazyGridMeasuredItem lazyGridMeasuredItemMo5823a2 = lazyGridMeasuredItemProvider.mo5823a(iIntValue2, 0, iM6025d2, lazyGridMeasuredLineProvider.m6023a(0, iM6025d2));
                if (listN == null) {
                    listN = new ArrayList();
                }
                List list5 = listN;
                list5.add(lazyGridMeasuredItemMo5823a2);
                listN = list5;
            }
            i36++;
            index2 = index2;
        }
        int i37 = index2;
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list6 = listN;
        if (i5 > 0 || i7 < 0) {
            int size3 = arrayDeque.size();
            LazyGridMeasuredLine lazyGridMeasuredLine4 = lazyGridMeasuredLine2;
            int i38 = i32;
            int i39 = 0;
            while (i39 < size3) {
                int mainAxisSizeWithSpacings6 = ((LazyGridMeasuredLine) arrayDeque.get(i39)).getMainAxisSizeWithSpacings();
                if (i38 == 0 || mainAxisSizeWithSpacings6 > i38 || i39 == CollectionsKt.m151044p(arrayDeque)) {
                    break;
                }
                i38 -= mainAxisSizeWithSpacings6;
                i39++;
                lazyGridMeasuredLine4 = (LazyGridMeasuredLine) arrayDeque.get(i39);
            }
            lazyGridMeasuredLine = lazyGridMeasuredLine4;
            i12 = i38;
        } else {
            lazyGridMeasuredLine = lazyGridMeasuredLine2;
            i12 = i32;
        }
        int iM23518l = z2 ? Constraints.m23518l(j3) : ConstraintsKt.m23538i(j3, i11);
        int iM23537h2 = z2 ? ConstraintsKt.m23537h(j3, i11) : Constraints.m23517k(j3);
        int i40 = i35;
        final List listM5992b = m5992b(arrayDeque, list4, list6, iM23518l, iM23537h2, i11, i4, i31, z2, vertical, horizontal, z3, density);
        int i41 = i11;
        lazyLayoutItemAnimator.m6224m((int) f5, iM23518l, iM23537h2, listM5992b, lazyGridMeasuredItemProvider.m6016e(), lazyGridMeasuredItemProvider, z2, false, i10, false, i12, i41, coroutineScope, graphicsContext);
        long jM6222i2 = lazyLayoutItemAnimator.m6222i();
        if (IntSize.m23635e(jM6222i2, IntSize.INSTANCE.m23641a())) {
            iM23538i = iM23518l;
            iM23537h = iM23537h2;
        } else {
            int i42 = z2 ? iM23537h2 : iM23518l;
            iM23538i = ConstraintsKt.m23538i(j3, Math.max(iM23518l, IntSize.m23637g(jM6222i2)));
            iM23537h = ConstraintsKt.m23537h(j3, Math.max(iM23537h2, IntSize.m23636f(jM6222i2)));
            int i43 = z2 ? iM23537h : iM23538i;
            if (i43 != i42) {
                int size4 = listM5992b.size();
                for (int i44 = 0; i44 < size4; i44++) {
                    ((LazyGridMeasuredItem) listM5992b.get(i44)).m6013v(i43);
                }
            }
        }
        if (i37 == i3 - 1 && i41 <= i4) {
            z4 = false;
        }
        MeasureResult measureResult = (MeasureResult) function3.invoke(Integer.valueOf(iM23538i), Integer.valueOf(iM23537h), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5996b(Placeable.PlacementScope placementScope) {
                List list7 = listM5992b;
                int size5 = list7.size();
                for (int i45 = 0; i45 < size5; i45++) {
                    ((LazyGridMeasuredItem) list7.get(i45)).m6011t(placementScope);
                }
                ObservableScopeInvalidator.m6359a(mutableState);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5996b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        });
        if (list4.isEmpty() && list6.isEmpty()) {
            list2 = listM5992b;
        } else {
            ArrayList arrayList = new ArrayList(listM5992b.size());
            int size5 = listM5992b.size();
            int i45 = 0;
            while (i45 < size5) {
                Object obj = listM5992b.get(i45);
                int index3 = ((LazyGridMeasuredItem) obj).getIndex();
                int i46 = i40;
                if (i46 <= index3 && index3 <= i37) {
                    arrayList.add(obj);
                }
                i45++;
                i40 = i46;
            }
            list2 = arrayList;
        }
        return new LazyGridMeasureResult(lazyGridMeasuredLine, i12, z4, f5, measureResult, z6, coroutineScope, density, i10, function1, list2, i15, i19, i3, z3, z2 ? Orientation.Vertical : Orientation.Horizontal, i6, i7);
    }
}
