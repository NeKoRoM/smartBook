package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rJ\u0018\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0001\u0010\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u001aJ\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010\rR\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R$\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b+\u0010,¨\u0006."}, m150671d2 = {"Lkotlin/collections/RingBuffer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/collections/AbstractList;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "", "buffer", "", "filledSize", "<init>", "([Ljava/lang/Object;I)V", "capacity", "(I)V", "index", "get", "(I)Ljava/lang/Object;", "", "j", "()Z", "", "iterator", "()Ljava/util/Iterator;", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "maxCapacity", "g", "(I)Lkotlin/collections/RingBuffer;", "element", "", "f", "(Ljava/lang/Object;)V", C13832nb.f102296q, CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Ljava/lang/Object;", "c", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "startIndex", "<set-?>", "getSize", "()I", "size", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class RingBuffer<T> extends AbstractList<T> implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object[] buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int startIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int size;

    public RingBuffer(int i3) {
        this(new Object[i3], 0);
    }

    public RingBuffer(Object[] buffer, int i3) {
        Intrinsics.m151744j(buffer, "buffer");
        this.buffer = buffer;
        if (i3 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i3).toString());
        }
        if (i3 <= buffer.length) {
            this.capacity = buffer.length;
            this.size = i3;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i3 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    /* JADX INFO: renamed from: f */
    public final void m151234f(Object element) {
        if (m151236j()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.buffer[(this.startIndex + size()) % this.capacity] = element;
        this.size = size() + 1;
    }

    /* JADX INFO: renamed from: g */
    public final RingBuffer m151235g(int maxCapacity) {
        Object[] array;
        int i3 = this.capacity;
        int iH = RangesKt.m151907h(i3 + (i3 >> 1) + 1, maxCapacity);
        if (this.startIndex == 0) {
            array = Arrays.copyOf(this.buffer, iH);
            Intrinsics.m151743i(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iH]);
        }
        return new RingBuffer(array, size());
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int index) {
        AbstractList.INSTANCE.m150809b(index, size());
        return this.buffer[(this.startIndex + index) % this.capacity];
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new AbstractIterator<T>() { // from class: kotlin.collections.RingBuffer.iterator.1

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private int count;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            private int index;

            {
                this.count = RingBuffer.this.size();
                this.index = RingBuffer.this.startIndex;
            }

            @Override // kotlin.collections.AbstractIterator
            /* JADX INFO: renamed from: a */
            protected void mo120763a() {
                if (this.count == 0) {
                    m150806b();
                    return;
                }
                m150807d(RingBuffer.this.buffer[this.index]);
                this.index = (this.index + 1) % RingBuffer.this.capacity;
                this.count--;
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public final boolean m151236j() {
        return size() == this.capacity;
    }

    /* JADX INFO: renamed from: k */
    public final void m151237k(int n2) {
        if (n2 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + n2).toString());
        }
        if (n2 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + n2 + ", size = " + size()).toString());
        }
        if (n2 > 0) {
            int i3 = this.startIndex;
            int i4 = (i3 + n2) % this.capacity;
            if (i3 > i4) {
                ArraysKt.m150888y(this.buffer, null, i3, this.capacity);
                ArraysKt.m150888y(this.buffer, null, 0, i4);
            } else {
                ArraysKt.m150888y(this.buffer, null, i3, i4);
            }
            this.startIndex = i4;
            this.size = size() - n2;
        }
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.m151744j(array, "array");
        if (array.length < size()) {
            array = Arrays.copyOf(array, size());
            Intrinsics.m151743i(array, "copyOf(...)");
        }
        int size = size();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = this.startIndex; i4 < size && i5 < this.capacity; i5++) {
            array[i4] = this.buffer[i5];
            i4++;
        }
        while (i4 < size) {
            array[i4] = this.buffer[i3];
            i4++;
            i3++;
        }
        return CollectionsKt.m151035g(size, array);
    }
}
