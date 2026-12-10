package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\u0003234B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010 R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010 R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R*\u0010/\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010 \u001a\u0004\b#\u0010-\"\u0004\b*\u0010.R\u0014\u00100\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010-R\u0011\u00101\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b%\u0010-¨\u00065"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "gridContent", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;)V", "", "currentSlotsPerLine", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/util/List;", "", "g", "()V", "lineIndex", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "c", "(I)Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "itemIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "maxSpan", "i", "(II)I", "a", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "buckets", "I", "lastLineIndex", "lastLineStartItemIndex", "e", "lastLineStartKnownSpan", "f", "cachedBucketIndex", "", "Ljava/util/List;", "cachedBucket", "h", "previousDefaultSpans", "value", "()I", "(I)V", "slotsPerLine", "bucketSize", "totalSize", "Bucket", "LazyGridItemSpanScopeImpl", "LineConfiguration", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridSpanLayoutProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LazyGridIntervalContent gridContent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayList buckets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int lastLineIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int lastLineStartItemIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int lastLineStartKnownSpan;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int cachedBucketIndex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List cachedBucket;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private List previousDefaultSpans;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int slotsPerLine;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "", "", "firstItemIndex", "firstItemKnownSpan", "<init>", "(II)V", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class Bucket {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int firstItemIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int firstItemKnownSpan;

        public Bucket(int i3, int i4) {
            this.firstItemIndex = i3;
            this.firstItemKnownSpan = i4;
        }

        public /* synthetic */ Bucket(int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(i3, (i5 & 2) != 0 ? 0 : i4);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFirstItemKnownSpan() {
            return this.firstItemKnownSpan;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u0005\u0010\n¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getMaxCurrentLineSpan", "()I", "a", "(I)V", "maxCurrentLineSpan", "c", "getMaxLineSpan", "maxLineSpan", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class LazyGridItemSpanScopeImpl implements LazyGridItemSpanScope {

        /* JADX INFO: renamed from: a */
        public static final LazyGridItemSpanScopeImpl f8456a = new LazyGridItemSpanScopeImpl();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static int maxCurrentLineSpan;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static int maxLineSpan;

        private LazyGridItemSpanScopeImpl() {
        }

        /* JADX INFO: renamed from: a */
        public void m6055a(int i3) {
            maxCurrentLineSpan = i3;
        }

        /* JADX INFO: renamed from: b */
        public void m6056b(int i3) {
            maxLineSpan = i3;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "", "", "firstItemIndex", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "spans", "<init>", "(ILjava/util/List;)V", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class LineConfiguration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int firstItemIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List spans;

        public LineConfiguration(int i3, List list) {
            this.firstItemIndex = i3;
            this.spans = list;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getSpans() {
            return this.spans;
        }
    }

    public LazyGridSpanLayoutProvider(LazyGridIntervalContent lazyGridIntervalContent) {
        this.gridContent = lazyGridIntervalContent;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        arrayList.add(new Bucket(i3, i3, 2, null));
        this.buckets = arrayList;
        this.cachedBucketIndex = -1;
        this.cachedBucket = new ArrayList();
        this.previousDefaultSpans = CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: a */
    private final int m6044a() {
        return ((int) Math.sqrt((((double) m6050f()) * 1.0d) / ((double) this.slotsPerLine))) + 1;
    }

    /* JADX INFO: renamed from: b */
    private final List m6045b(int currentSlotsPerLine) {
        if (currentSlotsPerLine == this.previousDefaultSpans.size()) {
            return this.previousDefaultSpans;
        }
        ArrayList arrayList = new ArrayList(currentSlotsPerLine);
        for (int i3 = 0; i3 < currentSlotsPerLine; i3++) {
            arrayList.add(GridItemSpan.m5911a(LazyGridSpanKt.m6043a(1)));
        }
        this.previousDefaultSpans = arrayList;
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private final void m6046g() {
        this.buckets.clear();
        int i3 = 0;
        this.buckets.add(new Bucket(i3, i3, 2, null));
        this.lastLineIndex = 0;
        this.lastLineStartItemIndex = 0;
        this.lastLineStartKnownSpan = 0;
        this.cachedBucketIndex = -1;
        this.cachedBucket.clear();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
    /* JADX INFO: renamed from: c */
    public final LineConfiguration m6047c(int lineIndex) {
        int i3;
        boolean z2;
        int i4;
        int i5;
        if (!this.gridContent.getHasCustomSpans()) {
            int i6 = lineIndex * this.slotsPerLine;
            return new LineConfiguration(i6, m6045b(RangesKt.m151903d(RangesKt.m151907h(this.slotsPerLine, m6050f() - i6), 0)));
        }
        int iMin = Math.min(lineIndex / m6044a(), this.buckets.size() - 1);
        int iM6044a = m6044a() * iMin;
        int firstItemIndex = ((Bucket) this.buckets.get(iMin)).getFirstItemIndex();
        int firstItemKnownSpan = ((Bucket) this.buckets.get(iMin)).getFirstItemKnownSpan();
        int i7 = this.lastLineIndex;
        if (iM6044a <= i7 && i7 <= lineIndex) {
            firstItemIndex = this.lastLineStartItemIndex;
            firstItemKnownSpan = this.lastLineStartKnownSpan;
            iM6044a = i7;
        } else if (iMin == this.cachedBucketIndex && (i3 = lineIndex - iM6044a) < this.cachedBucket.size()) {
            firstItemIndex = ((Number) this.cachedBucket.get(i3)).intValue();
            iM6044a = lineIndex;
            firstItemKnownSpan = 0;
        }
        if (iM6044a % m6044a() == 0) {
            int i8 = lineIndex - iM6044a;
            z2 = 2 <= i8 && i8 < m6044a();
        }
        if (z2) {
            this.cachedBucketIndex = iMin;
            this.cachedBucket.clear();
        }
        if (iM6044a > lineIndex) {
            throw new IllegalStateException("currentLine > lineIndex");
        }
        while (iM6044a < lineIndex && firstItemIndex < m6050f()) {
            if (z2) {
                this.cachedBucket.add(Integer.valueOf(firstItemIndex));
            }
            int i9 = 0;
            while (i9 < this.slotsPerLine && firstItemIndex < m6050f()) {
                if (firstItemKnownSpan == 0) {
                    i5 = firstItemKnownSpan;
                    firstItemKnownSpan = m6052i(firstItemIndex, this.slotsPerLine - i9);
                } else {
                    i5 = 0;
                }
                i9 += firstItemKnownSpan;
                if (i9 > this.slotsPerLine) {
                    break;
                }
                firstItemIndex++;
                firstItemKnownSpan = i5;
            }
            iM6044a++;
            if (iM6044a % m6044a() == 0 && firstItemIndex < m6050f()) {
                if (this.buckets.size() != iM6044a / m6044a()) {
                    throw new IllegalStateException("invalid starting point");
                }
                this.buckets.add(new Bucket(firstItemIndex, firstItemKnownSpan));
            }
        }
        this.lastLineIndex = lineIndex;
        this.lastLineStartItemIndex = firstItemIndex;
        this.lastLineStartKnownSpan = firstItemKnownSpan;
        ArrayList arrayList = new ArrayList();
        int i10 = firstItemIndex;
        int i11 = 0;
        while (i11 < this.slotsPerLine && i10 < m6050f()) {
            if (firstItemKnownSpan == 0) {
                int i12 = firstItemKnownSpan;
                firstItemKnownSpan = m6052i(i10, this.slotsPerLine - i11);
                i4 = i12;
            } else {
                i4 = 0;
            }
            i11 += firstItemKnownSpan;
            if (i11 > this.slotsPerLine) {
                break;
            }
            i10++;
            arrayList.add(GridItemSpan.m5911a(LazyGridSpanKt.m6043a(firstItemKnownSpan)));
            firstItemKnownSpan = i4;
        }
        return new LineConfiguration(firstItemIndex, arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final int m6048d(final int itemIndex) {
        int i3 = 0;
        if (m6050f() <= 0) {
            return 0;
        }
        if (itemIndex >= m6050f()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if (!this.gridContent.getHasCustomSpans()) {
            return itemIndex / this.slotsPerLine;
        }
        int iL = CollectionsKt.m151040l(this.buckets, 0, 0, new Function1<Bucket, Integer>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(LazyGridSpanLayoutProvider.Bucket bucket) {
                return Integer.valueOf(bucket.getFirstItemIndex() - itemIndex);
            }
        }, 3, null);
        int i4 = 2;
        if (iL < 0) {
            iL = (-iL) - 2;
        }
        int iM6044a = m6044a() * iL;
        int firstItemIndex = ((Bucket) this.buckets.get(iL)).getFirstItemIndex();
        if (firstItemIndex > itemIndex) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int i5 = 0;
        while (firstItemIndex < itemIndex) {
            int i6 = firstItemIndex + 1;
            int iM6052i = m6052i(firstItemIndex, this.slotsPerLine - i5);
            i5 += iM6052i;
            int i7 = this.slotsPerLine;
            if (i5 >= i7) {
                if (i5 == i7) {
                    iM6044a++;
                    i5 = 0;
                } else {
                    iM6044a++;
                    i5 = iM6052i;
                }
            }
            if (iM6044a % m6044a() == 0 && iM6044a / m6044a() >= this.buckets.size()) {
                this.buckets.add(new Bucket(i6 - (i5 > 0 ? 1 : 0), i3, i4, null));
            }
            firstItemIndex = i6;
        }
        return i5 + m6052i(itemIndex, this.slotsPerLine - i5) > this.slotsPerLine ? iM6044a + 1 : iM6044a;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSlotsPerLine() {
        return this.slotsPerLine;
    }

    /* JADX INFO: renamed from: f */
    public final int m6050f() {
        return this.gridContent.mo5751e().getSize();
    }

    /* JADX INFO: renamed from: h */
    public final void m6051h(int i3) {
        if (i3 != this.slotsPerLine) {
            this.slotsPerLine = i3;
            m6046g();
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m6052i(int itemIndex, int maxSpan) {
        LazyGridItemSpanScopeImpl lazyGridItemSpanScopeImpl = LazyGridItemSpanScopeImpl.f8456a;
        lazyGridItemSpanScopeImpl.m6055a(maxSpan);
        lazyGridItemSpanScopeImpl.m6056b(this.slotsPerLine);
        IntervalList.Interval interval = this.gridContent.mo5751e().get(itemIndex);
        return GridItemSpan.m5914d(((GridItemSpan) ((LazyGridInterval) interval.getValue()).getSpan().invoke(lazyGridItemSpanScopeImpl, Integer.valueOf(itemIndex - interval.getStartIndex()))).getPackedValue());
    }
}
