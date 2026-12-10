package androidx.compose.foundation.lazy;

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
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0013\u001a£\u0002\u00100\u001a\u00020/2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2/\u0010.\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)¢\u0006\u0002\b,\u0012\u0004\u0012\u00020-0(H\u0000ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001ac\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u00104\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b6\u00107\u001a;\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u00108\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010H\u0002¢\u0006\u0004\b9\u0010:\u001a\u0093\u0001\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001a022\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, m150671d2 = {"", "itemsCount", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "scrollToBeConsumed", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "isVertical", "", "headerIndexes", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "horizontalArrangement", "reverseLayout", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "itemAnimator", "beyondBoundsItemCount", "pinnedItems", "hasLookaheadPassOccurred", "isLookingAhead", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "postLookaheadLayoutInfo", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "e", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "", "visibleItems", "consumedScroll", "lastPostLookaheadLayoutInfo", "c", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IILjava/util/List;FZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;)Ljava/util/List;", "currentFirstItemIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;ILjava/util/List;)Ljava/util/List;", "items", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "a", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;)Ljava/util/List;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListMeasureKt {
    /* JADX INFO: renamed from: a */
    private static final List m5784a(List list, List list2, List list3, int i3, int i4, int i5, int i6, int i7, boolean z2, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z3, Density density) {
        int i8 = z2 ? i4 : i3;
        boolean z4 = i5 < Math.min(i8, i6);
        if (z4 && i7 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset");
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z4) {
            int size = list2.size();
            int mainAxisSizeWithSpacings = i7;
            for (int i9 = 0; i9 < size; i9++) {
                LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) list2.get(i9);
                mainAxisSizeWithSpacings -= lazyListMeasuredItem.getMainAxisSizeWithSpacings();
                lazyListMeasuredItem.m5820r(mainAxisSizeWithSpacings, i3, i4);
                arrayList.add(lazyListMeasuredItem);
            }
            int size2 = list.size();
            int mainAxisSizeWithSpacings2 = i7;
            for (int i10 = 0; i10 < size2; i10++) {
                LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) list.get(i10);
                lazyListMeasuredItem2.m5820r(mainAxisSizeWithSpacings2, i3, i4);
                arrayList.add(lazyListMeasuredItem2);
                mainAxisSizeWithSpacings2 += lazyListMeasuredItem2.getMainAxisSizeWithSpacings();
            }
            int size3 = list3.size();
            for (int i11 = 0; i11 < size3; i11++) {
                LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) list3.get(i11);
                lazyListMeasuredItem3.m5820r(mainAxisSizeWithSpacings2, i3, i4);
                arrayList.add(lazyListMeasuredItem3);
                mainAxisSizeWithSpacings2 += lazyListMeasuredItem3.getMainAxisSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no extra items");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i12 = 0; i12 < size4; i12++) {
                iArr[i12] = ((LazyListMeasuredItem) list.get(m5785b(i12, z3, size4))).getSize();
            }
            int[] iArr2 = new int[size4];
            for (int i13 = 0; i13 < size4; i13++) {
                iArr2[i13] = 0;
            }
            if (z2) {
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                vertical.mo5044c(density, i8, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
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
                    int size5 = iArr2[first];
                    LazyListMeasuredItem lazyListMeasuredItem4 = (LazyListMeasuredItem) list.get(m5785b(first, z3, size4));
                    if (z3) {
                        size5 = (i8 - size5) - lazyListMeasuredItem4.getSize();
                    }
                    lazyListMeasuredItem4.m5820r(size5, i3, i4);
                    arrayList.add(lazyListMeasuredItem4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static final int m5785b(int i3, boolean z2, int i4) {
        return !z2 ? i3 : (i4 - i3) - 1;
    }

    /* JADX INFO: renamed from: c */
    private static final List m5786c(List list, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i3, int i4, List list2, float f3, boolean z2, LazyListLayoutInfo lazyListLayoutInfo) {
        ArrayList arrayList;
        LazyListItemInfo lazyListItemInfo;
        LazyListMeasuredItem lazyListMeasuredItem;
        Object obj;
        int mainAxisSizeWithSpacings;
        Object obj2;
        int index;
        int iMin;
        LazyListMeasuredItem lazyListMeasuredItem2;
        Object obj3;
        int i5 = i3 - 1;
        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.m151093G0(list)).getIndex() + i4, i5);
        int index2 = ((LazyListMeasuredItem) CollectionsKt.m151093G0(list)).getIndex() + 1;
        if (index2 <= iMin2) {
            ArrayList arrayList2 = null;
            while (true) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList = arrayList2;
                arrayList.add(LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, index2, 0L, 2, null));
                if (index2 == iMin2) {
                    break;
                }
                index2++;
                arrayList2 = arrayList;
            }
        } else {
            arrayList = null;
        }
        if (z2 && lazyListLayoutInfo != null && !lazyListLayoutInfo.getVisibleItemsInfo().isEmpty()) {
            List visibleItemsInfo = lazyListLayoutInfo.getVisibleItemsInfo();
            int size = visibleItemsInfo.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    lazyListItemInfo = null;
                    break;
                }
                if (((LazyListItemInfo) visibleItemsInfo.get(size)).getIndex() > iMin2 && (size == 0 || ((LazyListItemInfo) visibleItemsInfo.get(size - 1)).getIndex() <= iMin2)) {
                    lazyListItemInfo = (LazyListItemInfo) visibleItemsInfo.get(size);
                    break;
                }
            }
            LazyListItemInfo lazyListItemInfo2 = (LazyListItemInfo) CollectionsKt.m151093G0(lazyListLayoutInfo.getVisibleItemsInfo());
            if (lazyListItemInfo != null && (index = lazyListItemInfo.getIndex()) <= (iMin = Math.min(lazyListItemInfo2.getIndex(), i5))) {
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                obj3 = null;
                                break;
                            }
                            obj3 = arrayList.get(i6);
                            if (((LazyListMeasuredItem) obj3).getIndex() == index) {
                                break;
                            }
                            i6++;
                        }
                        lazyListMeasuredItem2 = (LazyListMeasuredItem) obj3;
                    } else {
                        lazyListMeasuredItem2 = null;
                    }
                    if (lazyListMeasuredItem2 == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, index, 0L, 2, null));
                    }
                    if (index == iMin) {
                        break;
                    }
                    index++;
                }
            }
            float viewportEndOffset = ((lazyListLayoutInfo.getViewportEndOffset() - lazyListItemInfo2.getOffset()) - lazyListItemInfo2.getSize()) - f3;
            if (viewportEndOffset > 0.0f) {
                int index3 = lazyListItemInfo2.getIndex() + 1;
                int i7 = 0;
                while (index3 < i3 && i7 < viewportEndOffset) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size3) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list.get(i8);
                            if (((LazyListMeasuredItem) obj2).getIndex() == index3) {
                                break;
                            }
                            i8++;
                        }
                        lazyListMeasuredItem = (LazyListMeasuredItem) obj2;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size4) {
                                obj = null;
                                break;
                            }
                            obj = arrayList.get(i9);
                            if (((LazyListMeasuredItem) obj).getIndex() == index3) {
                                break;
                            }
                            i9++;
                        }
                        lazyListMeasuredItem = (LazyListMeasuredItem) obj;
                    } else {
                        lazyListMeasuredItem = null;
                    }
                    if (lazyListMeasuredItem != null) {
                        index3++;
                        mainAxisSizeWithSpacings = lazyListMeasuredItem.getMainAxisSizeWithSpacings();
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, index3, 0L, 2, null));
                        index3++;
                        mainAxisSizeWithSpacings = ((LazyListMeasuredItem) CollectionsKt.m151093G0(arrayList)).getMainAxisSizeWithSpacings();
                    }
                    i7 += mainAxisSizeWithSpacings;
                }
            }
        }
        if (arrayList != null && ((LazyListMeasuredItem) CollectionsKt.m151093G0(arrayList)).getIndex() > iMin2) {
            iMin2 = ((LazyListMeasuredItem) CollectionsKt.m151093G0(arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i10 = 0; i10 < size5; i10++) {
            int iIntValue = ((Number) list2.get(i10)).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, iIntValue, 0L, 2, null));
            }
        }
        return arrayList == null ? CollectionsKt.m151042n() : arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static final List m5787d(int i3, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i4, List list) {
        int iMax = Math.max(0, i3 - i4);
        int i5 = i3 - 1;
        ArrayList arrayList = null;
        if (iMax <= i5) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, i5, 0L, 2, null));
                if (i5 == iMax) {
                    break;
                }
                i5--;
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i6 = size - 1;
                int iIntValue = ((Number) list.get(size)).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, iIntValue, 0L, 2, null));
                }
                if (i6 < 0) {
                    break;
                }
                size = i6;
            }
        }
        return arrayList == null ? CollectionsKt.m151042n() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x037c  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:150:0x03da  */
    /* JADX WARN: Code duplicated, block: B:159:0x040c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0411  */
    /* JADX INFO: renamed from: e */
    public static final LazyListMeasureResult m5788e(int i3, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i4, int i5, int i6, int i7, int i8, int i9, float f3, long j3, boolean z2, List list, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z3, Density density, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i10, List list2, boolean z4, boolean z5, LazyListLayoutInfo lazyListLayoutInfo, CoroutineScope coroutineScope, final MutableState mutableState, GraphicsContext graphicsContext, Function3 function3) {
        int i11;
        int i12;
        int iMax;
        int i13;
        int i14;
        int i15;
        int i16;
        LazyListMeasuredItem lazyListMeasuredItem;
        int i17;
        int iM23537h;
        int i18;
        final boolean z6;
        boolean z7;
        int size;
        int i19;
        List list3;
        LazyListMeasuredItem lazyListMeasuredItem2;
        Orientation orientation;
        int i20;
        int i21;
        if (i5 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding");
        }
        if (i3 <= 0) {
            int iM23520n = Constraints.m23520n(j3);
            int iM23519m = Constraints.m23519m(j3);
            lazyLayoutItemAnimator.m6224m(0, iM23520n, iM23519m, new ArrayList(), lazyListMeasuredItemProvider.m5827g(), lazyListMeasuredItemProvider, z2, z5, 1, z4, 0, 0, coroutineScope, graphicsContext);
            if (!z5) {
                long jM6222i = lazyLayoutItemAnimator.m6222i();
                if (!IntSize.m23635e(jM6222i, IntSize.INSTANCE.m23641a())) {
                    iM23520n = ConstraintsKt.m23538i(j3, IntSize.m23637g(jM6222i));
                    iM23519m = ConstraintsKt.m23537h(j3, IntSize.m23636f(jM6222i));
                }
            }
            return new LazyListMeasureResult(null, 0, false, 0.0f, (MeasureResult) function3.invoke(Integer.valueOf(iM23520n), Integer.valueOf(iM23519m), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
                /* JADX INFO: renamed from: b */
                public final void m5789b(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5789b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }), 0.0f, false, coroutineScope, density, lazyListMeasuredItemProvider.getChildConstraints(), CollectionsKt.m151042n(), -i5, i4 + i6, 0, z3, z2 ? Orientation.Vertical : Orientation.Horizontal, i6, i7, null);
        }
        int i22 = 0;
        int i23 = i8;
        if (i23 >= i3) {
            i23 = i3 - 1;
            i11 = 0;
        } else {
            i11 = i9;
        }
        int iRound = Math.round(f3);
        int i24 = i11 - iRound;
        if (i23 == 0 && i24 < 0) {
            iRound += i24;
            i24 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i25 = -i5;
        int i26 = (i7 < 0 ? i7 : 0) + i25;
        int mainAxisSizeWithSpacings = i24 + i26;
        int iMax2 = 0;
        while (mainAxisSizeWithSpacings < 0 && i23 > 0) {
            i23--;
            LazyListMeasuredItem lazyListMeasuredItemM5822e = LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, i23, 0L, 2, null);
            arrayDeque.add(i22, lazyListMeasuredItemM5822e);
            iMax2 = Math.max(iMax2, lazyListMeasuredItemM5822e.getCrossAxisSize());
            mainAxisSizeWithSpacings += lazyListMeasuredItemM5822e.getMainAxisSizeWithSpacings();
            i22 = 0;
        }
        if (mainAxisSizeWithSpacings < i26) {
            iRound += mainAxisSizeWithSpacings;
            mainAxisSizeWithSpacings = i26;
        }
        int i27 = mainAxisSizeWithSpacings - i26;
        int i28 = i4 + i6;
        int i29 = i23;
        int iD = RangesKt.m151903d(i28, 0);
        int i30 = i29;
        int i31 = iMax2;
        int mainAxisSizeWithSpacings2 = -i27;
        int i32 = 0;
        boolean z8 = false;
        while (i32 < arrayDeque.size()) {
            if (mainAxisSizeWithSpacings2 >= iD) {
                arrayDeque.remove(i32);
                z8 = true;
            } else {
                i30++;
                mainAxisSizeWithSpacings2 += ((LazyListMeasuredItem) arrayDeque.get(i32)).getMainAxisSizeWithSpacings();
                i32++;
            }
        }
        int mainAxisSizeWithSpacings3 = i27;
        int mainAxisSizeWithSpacings4 = mainAxisSizeWithSpacings2;
        boolean z9 = z8;
        int i33 = i30;
        int iMax3 = i31;
        while (i33 < i3 && (mainAxisSizeWithSpacings4 < iD || mainAxisSizeWithSpacings4 <= 0 || arrayDeque.isEmpty())) {
            int i34 = iD;
            LazyListMeasuredItem lazyListMeasuredItemM5822e2 = LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, i33, 0L, 2, null);
            mainAxisSizeWithSpacings4 += lazyListMeasuredItemM5822e2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings4 <= i26) {
                i20 = i26;
                if (i33 != i3 - 1) {
                    i21 = i33 + 1;
                    mainAxisSizeWithSpacings3 -= lazyListMeasuredItemM5822e2.getMainAxisSizeWithSpacings();
                    z9 = true;
                }
                i33++;
                iD = i34;
                i29 = i21;
                i26 = i20;
            } else {
                i20 = i26;
            }
            iMax3 = Math.max(iMax3, lazyListMeasuredItemM5822e2.getCrossAxisSize());
            arrayDeque.add(lazyListMeasuredItemM5822e2);
            i21 = i29;
            i33++;
            iD = i34;
            i29 = i21;
            i26 = i20;
        }
        if (mainAxisSizeWithSpacings4 < i4) {
            int i35 = i4 - mainAxisSizeWithSpacings4;
            mainAxisSizeWithSpacings3 -= i35;
            int i36 = mainAxisSizeWithSpacings4 + i35;
            iMax = iMax3;
            i15 = i29;
            while (mainAxisSizeWithSpacings3 < i5 && i15 > 0) {
                int i37 = i15 - 1;
                LazyListMeasuredItem lazyListMeasuredItemM5822e3 = LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, i37, 0L, 2, null);
                arrayDeque.add(0, lazyListMeasuredItemM5822e3);
                iMax = Math.max(iMax, lazyListMeasuredItemM5822e3.getCrossAxisSize());
                mainAxisSizeWithSpacings3 += lazyListMeasuredItemM5822e3.getMainAxisSizeWithSpacings();
                i15 = i37;
                i28 = i28;
            }
            i12 = i28;
            i13 = i35 + iRound;
            if (mainAxisSizeWithSpacings3 < 0) {
                i13 += mainAxisSizeWithSpacings3;
                i14 = i36 + mainAxisSizeWithSpacings3;
                mainAxisSizeWithSpacings3 = 0;
            } else {
                i14 = i36;
            }
        } else {
            i12 = i28;
            iMax = iMax3;
            i13 = iRound;
            i14 = mainAxisSizeWithSpacings4;
            i15 = i29;
        }
        int i38 = iMax;
        float f4 = (MathKt.m151828a(Math.round(f3)) != MathKt.m151828a(i13) || Math.abs(Math.round(f3)) < Math.abs(i13)) ? f3 : i13;
        float f5 = f3 - f4;
        float f6 = (!z5 || i13 <= iRound || f5 > 0.0f) ? 0.0f : (i13 - iRound) + f5;
        if (mainAxisSizeWithSpacings3 < 0) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
        }
        int i39 = -mainAxisSizeWithSpacings3;
        LazyListMeasuredItem lazyListMeasuredItem3 = (LazyListMeasuredItem) arrayDeque.first();
        if (i5 > 0 || i7 < 0) {
            int size2 = arrayDeque.size();
            LazyListMeasuredItem lazyListMeasuredItem4 = lazyListMeasuredItem3;
            int i40 = mainAxisSizeWithSpacings3;
            int i41 = 0;
            while (true) {
                if (i41 < size2) {
                    int i42 = size2;
                    int mainAxisSizeWithSpacings5 = ((LazyListMeasuredItem) arrayDeque.get(i41)).getMainAxisSizeWithSpacings();
                    if (i40 != 0 && mainAxisSizeWithSpacings5 <= i40) {
                        i16 = i39;
                        if (i41 == CollectionsKt.m151044p(arrayDeque)) {
                            break;
                        }
                        i40 -= mainAxisSizeWithSpacings5;
                        i41++;
                        lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayDeque.get(i41);
                        i39 = i16;
                        size2 = i42;
                    }
                }
                i16 = i39;
                break;
            }
            lazyListMeasuredItem = lazyListMeasuredItem4;
            i17 = i40;
        } else {
            i16 = i39;
            i17 = mainAxisSizeWithSpacings3;
            lazyListMeasuredItem = lazyListMeasuredItem3;
        }
        List listM5787d = m5787d(i15, lazyListMeasuredItemProvider, i10, list2);
        int i43 = i33;
        int i44 = 0;
        int iMax4 = i38;
        for (int size3 = listM5787d.size(); i44 < size3; size3 = size3) {
            iMax4 = Math.max(iMax4, ((LazyListMeasuredItem) listM5787d.get(i44)).getCrossAxisSize());
            i44++;
        }
        float f7 = f4;
        LazyListMeasuredItem lazyListMeasuredItem5 = lazyListMeasuredItem;
        List listM5786c = m5786c(arrayDeque, lazyListMeasuredItemProvider, i3, i10, list2, f7, z5, lazyListLayoutInfo);
        int size4 = listM5786c.size();
        for (int i45 = 0; i45 < size4; i45++) {
            iMax4 = Math.max(iMax4, ((LazyListMeasuredItem) listM5786c.get(i45)).getCrossAxisSize());
        }
        boolean z10 = Intrinsics.m151739e(lazyListMeasuredItem5, arrayDeque.first()) && listM5787d.isEmpty() && listM5786c.isEmpty();
        int iM23538i = ConstraintsKt.m23538i(j3, z2 ? iMax4 : i14);
        if (z2) {
            iMax4 = i14;
        }
        int iM23537h2 = ConstraintsKt.m23537h(j3, iMax4);
        int i46 = i12;
        int i47 = i14;
        final List listM5784a = m5784a(arrayDeque, listM5787d, listM5786c, iM23538i, iM23537h2, i14, i4, i16, z2, vertical, horizontal, z3, density);
        lazyLayoutItemAnimator.m6224m((int) f7, iM23538i, iM23537h2, listM5784a, lazyListMeasuredItemProvider.m5827g(), lazyListMeasuredItemProvider, z2, z5, 1, z4, i17, i47, coroutineScope, graphicsContext);
        if (z5) {
            iM23537h = iM23537h2;
            i18 = iM23538i;
        } else {
            long jM6222i2 = lazyLayoutItemAnimator.m6222i();
            if (IntSize.m23635e(jM6222i2, IntSize.INSTANCE.m23641a())) {
                iM23537h = iM23537h2;
                i18 = iM23538i;
            } else {
                int i48 = z2 ? iM23537h2 : iM23538i;
                int iM23538i2 = ConstraintsKt.m23538i(j3, Math.max(iM23538i, IntSize.m23637g(jM6222i2)));
                iM23537h = ConstraintsKt.m23537h(j3, Math.max(iM23537h2, IntSize.m23636f(jM6222i2)));
                int i49 = z2 ? iM23537h : iM23538i2;
                if (i49 != i48) {
                    int size5 = listM5784a.size();
                    for (int i50 = 0; i50 < size5; i50++) {
                        ((LazyListMeasuredItem) listM5784a.get(i50)).m5821s(i49);
                    }
                }
                i18 = iM23538i2;
            }
        }
        final LazyListMeasuredItem lazyListMeasuredItemM5747a = !list.isEmpty() ? LazyListHeadersKt.m5747a(listM5784a, lazyListMeasuredItemProvider, list, i5, i18, iM23537h) : null;
        if (i43 >= i3) {
            z6 = z5;
            if (i47 <= i4) {
                z7 = false;
            }
            MeasureResult measureResult = (MeasureResult) function3.invoke(Integer.valueOf(i18), Integer.valueOf(iM23537h), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m5790b(Placeable.PlacementScope placementScope) {
                    List list4 = listM5784a;
                    LazyListMeasuredItem lazyListMeasuredItem6 = lazyListMeasuredItemM5747a;
                    boolean z11 = z6;
                    int size6 = list4.size();
                    for (int i51 = 0; i51 < size6; i51++) {
                        LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list4.get(i51);
                        if (lazyListMeasuredItem7 != lazyListMeasuredItem6) {
                            lazyListMeasuredItem7.m5819q(placementScope, z11);
                        }
                    }
                    LazyListMeasuredItem lazyListMeasuredItem8 = lazyListMeasuredItemM5747a;
                    if (lazyListMeasuredItem8 != null) {
                        lazyListMeasuredItem8.m5819q(placementScope, z6);
                    }
                    ObservableScopeInvalidator.m6359a(mutableState);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m5790b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            });
            if (z10) {
                list3 = listM5784a;
            } else {
                ArrayList arrayList = new ArrayList(listM5784a.size());
                size = listM5784a.size();
                for (i19 = 0; i19 < size; i19++) {
                    Object obj = listM5784a.get(i19);
                    lazyListMeasuredItem2 = (LazyListMeasuredItem) obj;
                    if ((lazyListMeasuredItem2.getIndex() < ((LazyListMeasuredItem) arrayDeque.first()).getIndex() && lazyListMeasuredItem2.getIndex() <= ((LazyListMeasuredItem) arrayDeque.last()).getIndex()) || lazyListMeasuredItem2 == lazyListMeasuredItemM5747a) {
                        arrayList.add(obj);
                    }
                }
                list3 = arrayList;
            }
            if (z2) {
                orientation = Orientation.Vertical;
            } else {
                orientation = Orientation.Horizontal;
            }
            return new LazyListMeasureResult(lazyListMeasuredItem5, i17, z7, f7, measureResult, f6, z9, coroutineScope, density, lazyListMeasuredItemProvider.getChildConstraints(), list3, i25, i46, i3, z3, orientation, i6, i7, null);
        }
        z6 = z5;
        z7 = true;
        MeasureResult measureResult2 = (MeasureResult) function3.invoke(Integer.valueOf(i18), Integer.valueOf(iM23537h), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5790b(Placeable.PlacementScope placementScope) {
                List list4 = listM5784a;
                LazyListMeasuredItem lazyListMeasuredItem6 = lazyListMeasuredItemM5747a;
                boolean z11 = z6;
                int size6 = list4.size();
                for (int i51 = 0; i51 < size6; i51++) {
                    LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) list4.get(i51);
                    if (lazyListMeasuredItem7 != lazyListMeasuredItem6) {
                        lazyListMeasuredItem7.m5819q(placementScope, z11);
                    }
                }
                LazyListMeasuredItem lazyListMeasuredItem8 = lazyListMeasuredItemM5747a;
                if (lazyListMeasuredItem8 != null) {
                    lazyListMeasuredItem8.m5819q(placementScope, z6);
                }
                ObservableScopeInvalidator.m6359a(mutableState);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m5790b((Placeable.PlacementScope) obj2);
                return Unit.f175455a;
            }
        });
        if (z10) {
            list3 = listM5784a;
        } else {
            ArrayList arrayList2 = new ArrayList(listM5784a.size());
            size = listM5784a.size();
            while (i19 < size) {
                Object obj2 = listM5784a.get(i19);
                lazyListMeasuredItem2 = (LazyListMeasuredItem) obj2;
                if (lazyListMeasuredItem2.getIndex() < ((LazyListMeasuredItem) arrayDeque.first()).getIndex()) {
                }
            }
            list3 = arrayList2;
        }
        if (z2) {
            orientation = Orientation.Vertical;
        } else {
            orientation = Orientation.Horizontal;
        }
        return new LazyListMeasureResult(lazyListMeasuredItem5, i17, z7, f7, measureResult2, f6, z9, coroutineScope, density, lazyListMeasuredItemProvider.getChildConstraints(), list3, i25, i46, i3, z3, orientation, i6, i7, null);
    }
}
