package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\tJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0003J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0016\u0010&\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "", "<init>", "()V", "", "capacity", "newOffset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)V", "itemIndex", "lane", "l", "h", "(I)I", "targetLane", "", "a", "(II)Z", "m", "()I", "i", "j", "f", "(II)I", "e", "requestedIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "", "gaps", CampaignEx.JSON_KEY_AD_K, "(I[I)V", "g", "(I)[I", "I", "anchor", "[I", "lanes", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$SpannedItem;", "c", "Lkotlin/collections/ArrayDeque;", "spannedItems", "Companion", "SpannedItem", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyStaggeredGridLaneInfo {

    /* JADX INFO: renamed from: e */
    public static final int f8941e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int anchor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] lanes = new int[16];

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayDeque spannedItems = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$SpannedItem;", "", "", "index", "", "gaps", "<init>", "(I[I)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "[I", "()[I", "c", "([I)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class SpannedItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int index;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int[] gaps;

        public SpannedItem(int i3, int[] iArr) {
            this.index = i3;
            this.gaps = iArr;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int[] getGaps() {
            return this.gaps;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: c */
        public final void m6469c(int[] iArr) {
            this.gaps = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m6454b(int capacity, int newOffset) {
        if (capacity > 131072) {
            throw new IllegalArgumentException(("Requested item capacity " + capacity + " is larger than max supported: 131072!").toString());
        }
        int[] iArr = this.lanes;
        if (iArr.length < capacity) {
            int length = iArr.length;
            while (length < capacity) {
                length *= 2;
            }
            this.lanes = ArraysKt.m150881r(this.lanes, new int[length], newOffset, 0, 0, 12, null);
        }
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m6455c(LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        lazyStaggeredGridLaneInfo.m6454b(i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6456a(int itemIndex, int targetLane) {
        int iM6461h = m6461h(itemIndex);
        return iM6461h == targetLane || iM6461h == -1 || iM6461h == -2;
    }

    /* JADX INFO: renamed from: d */
    public final void m6457d(int requestedIndex) {
        int i3 = this.anchor;
        int i4 = requestedIndex - i3;
        if (i4 < 0 || i4 >= 131072) {
            int iMax = Math.max(requestedIndex - (this.lanes.length / 2), 0);
            this.anchor = iMax;
            int i5 = iMax - i3;
            if (i5 >= 0) {
                int[] iArr = this.lanes;
                if (i5 < iArr.length) {
                    ArraysKt.m150876m(iArr, iArr, 0, i5, iArr.length);
                }
                int[] iArr2 = this.lanes;
                ArraysKt.m150886w(iArr2, 0, Math.max(0, iArr2.length - i5), this.lanes.length);
            } else {
                int i6 = -i5;
                int[] iArr3 = this.lanes;
                if (iArr3.length + i6 < 131072) {
                    m6454b(iArr3.length + i6 + 1, i6);
                } else {
                    if (i6 < iArr3.length) {
                        ArraysKt.m150876m(iArr3, iArr3, i6, 0, iArr3.length - i6);
                    }
                    int[] iArr4 = this.lanes;
                    ArraysKt.m150886w(iArr4, 0, 0, Math.min(iArr4.length, i6));
                }
            }
        } else {
            m6455c(this, i4 + 1, 0, 2, null);
        }
        while (!this.spannedItems.isEmpty() && ((SpannedItem) this.spannedItems.first()).getIndex() < getAnchor()) {
            this.spannedItems.removeFirst();
        }
        while (!this.spannedItems.isEmpty() && ((SpannedItem) this.spannedItems.last()).getIndex() > m6466m()) {
            this.spannedItems.removeLast();
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m6458e(int itemIndex, int targetLane) {
        int iM6466m = m6466m();
        for (int i3 = itemIndex + 1; i3 < iM6466m; i3++) {
            if (m6456a(i3, targetLane)) {
                return i3;
            }
        }
        return m6466m();
    }

    /* JADX INFO: renamed from: f */
    public final int m6459f(int itemIndex, int targetLane) {
        do {
            itemIndex--;
            if (-1 >= itemIndex) {
                return -1;
            }
        } while (!m6456a(itemIndex, targetLane));
        return itemIndex;
    }

    /* JADX INFO: renamed from: g */
    public final int[] m6460g(int itemIndex) {
        ArrayDeque arrayDeque = this.spannedItems;
        final Integer numValueOf = Integer.valueOf(itemIndex);
        SpannedItem spannedItem = (SpannedItem) CollectionsKt.m151154x0(this.spannedItems, CollectionsKt.m151038j(arrayDeque, 0, arrayDeque.size(), new Function1<SpannedItem, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(Object obj) {
                return Integer.valueOf(ComparisonsKt.m151394d(Integer.valueOf(((LazyStaggeredGridLaneInfo.SpannedItem) obj).getIndex()), numValueOf));
            }
        }));
        if (spannedItem != null) {
            return spannedItem.getGaps();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final int m6461h(int itemIndex) {
        if (itemIndex < getAnchor() || itemIndex >= m6466m()) {
            return -1;
        }
        return this.lanes[itemIndex - this.anchor] - 1;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getAnchor() {
        return this.anchor;
    }

    /* JADX INFO: renamed from: j */
    public final void m6463j() {
        ArraysKt.m150846A(this.lanes, 0, 0, 0, 6, null);
        this.spannedItems.clear();
    }

    /* JADX INFO: renamed from: k */
    public final void m6464k(int itemIndex, int[] gaps) {
        ArrayDeque arrayDeque = this.spannedItems;
        final Integer numValueOf = Integer.valueOf(itemIndex);
        int iJ = CollectionsKt.m151038j(arrayDeque, 0, arrayDeque.size(), new Function1<SpannedItem, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$setGaps$$inlined$binarySearchBy$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(Object obj) {
                return Integer.valueOf(ComparisonsKt.m151394d(Integer.valueOf(((LazyStaggeredGridLaneInfo.SpannedItem) obj).getIndex()), numValueOf));
            }
        });
        if (iJ < 0) {
            if (gaps == null) {
                return;
            }
            this.spannedItems.add(-(iJ + 1), new SpannedItem(itemIndex, gaps));
            return;
        }
        if (gaps == null) {
            this.spannedItems.remove(iJ);
        } else {
            ((SpannedItem) this.spannedItems.get(iJ)).m6469c(gaps);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6465l(int itemIndex, int lane) {
        if (itemIndex < 0) {
            throw new IllegalArgumentException("Negative lanes are not supported");
        }
        m6457d(itemIndex);
        this.lanes[itemIndex - this.anchor] = lane + 1;
    }

    /* JADX INFO: renamed from: m */
    public final int m6466m() {
        return this.anchor + this.lanes.length;
    }
}
