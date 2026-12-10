package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\u001aM\u0010\u000b\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "composedVisibleItems", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "itemProvider", "", "", "headerIndexes", "beforeContentPadding", "layoutWidth", "layoutHeight", "a", "(Ljava/util/List;Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;Ljava/util/List;III)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListHeadersKt {
    /* JADX INFO: renamed from: a */
    public static final LazyListMeasuredItem m5747a(List list, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, List list2, int i3, int i4, int i5) {
        int index = ((LazyListMeasuredItem) CollectionsKt.m151148u0(list)).getIndex();
        int size = list2.size();
        int i6 = 0;
        int iIntValue = -1;
        int iIntValue2 = -1;
        while (i6 < size && ((Number) list2.get(i6)).intValue() <= index) {
            iIntValue2 = ((Number) list2.get(i6)).intValue();
            i6++;
            iIntValue = ((Number) ((i6 < 0 || i6 > CollectionsKt.m151044p(list2)) ? -1 : list2.get(i6))).intValue();
        }
        int size2 = list.size();
        int offset = Integer.MIN_VALUE;
        int offset2 = Integer.MIN_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < size2; i8++) {
            LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) list.get(i8);
            if (lazyListMeasuredItem.getIndex() == iIntValue2) {
                offset = lazyListMeasuredItem.getOffset();
                i7 = i8;
            } else if (lazyListMeasuredItem.getIndex() == iIntValue) {
                offset2 = lazyListMeasuredItem.getOffset();
            }
        }
        if (iIntValue2 == -1) {
            return null;
        }
        LazyListMeasuredItem lazyListMeasuredItemM5822e = LazyListMeasuredItemProvider.m5822e(lazyListMeasuredItemProvider, iIntValue2, 0L, 2, null);
        lazyListMeasuredItemM5822e.mo5809e(true);
        int iMax = offset != Integer.MIN_VALUE ? Math.max(-i3, offset) : -i3;
        if (offset2 != Integer.MIN_VALUE) {
            iMax = Math.min(iMax, offset2 - lazyListMeasuredItemM5822e.getSize());
        }
        lazyListMeasuredItemM5822e.m5820r(iMax, i4, i5);
        if (i7 != -1) {
            list.set(i7, lazyListMeasuredItemM5822e);
        } else {
            list.add(0, lazyListMeasuredItemM5822e);
        }
        return lazyListMeasuredItemM5822e;
    }
}
