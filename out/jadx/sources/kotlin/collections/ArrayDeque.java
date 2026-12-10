package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001UB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0007J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00028\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00028\u0000¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b(\u0010%J\u0015\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\t2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00028\u0000¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b.\u0010%J\r\u0010/\u001a\u00028\u0000¢\u0006\u0004\b/\u0010%J\u000f\u00100\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b0\u0010%J\u0017\u00101\u001a\u00020!2\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00101\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u00103J\u001d\u00104\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b4\u00105J%\u00104\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b4\u00106J\u0018\u00107\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b7\u00108J \u00109\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b9\u0010:J\u0018\u0010;\u001a\u00020!2\u0006\u0010)\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b;\u00102J\u0017\u0010<\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010?\u001a\u00020!2\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u00102J\u0017\u0010@\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b@\u00108J\u001d\u0010A\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bA\u00105J\u001d\u0010B\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bB\u00105J\u000f\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010\u0007J)\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00010E\"\u0004\b\u0001\u0010D2\f\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0EH\u0016¢\u0006\u0004\bG\u0010JJ\u001f\u0010K\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0014¢\u0006\u0004\bK\u0010\u001bR\u0016\u0010N\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR$\u0010T\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b@\u0010M\u001a\u0004\bL\u0010S¨\u0006V"}, m150671d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "", "initialCapacity", "<init>", "(I)V", "()V", "minCapacity", "", CampaignEx.JSON_KEY_AD_K, "newCapacity", "g", "index", "w", "(I)I", TtmlNode.TAG_P, C13832nb.f102296q, "j", "internalIndex", "", "elements", "f", "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "A", "(II)V", "B", "internalFromIndex", "internalToIndex", "u", "x", "", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "m", "last", "o", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "y", "removeLast", "z", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "removeAll", "retainAll", "clear", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", TtmlNode.TAG_HEAD, "c", "[Ljava/lang/Object;", "elementData", "<set-?>", "()I", "size", "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: g */
    private static final Object[] f175502g = new Object[0];

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int head;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object[] elementData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int size;

    public ArrayDeque() {
        this.elementData = f175502g;
    }

    public ArrayDeque(int i3) {
        Object[] objArr;
        if (i3 == 0) {
            objArr = f175502g;
        } else {
            if (i3 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i3);
            }
            objArr = new Object[i3];
        }
        this.elementData = objArr;
    }

    /* JADX INFO: renamed from: A */
    private final void m150826A(int fromIndex, int toIndex) {
        int iM150835w = m150835w(this.head + (fromIndex - 1));
        int iM150835w2 = m150835w(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i3 = iM150835w + 1;
            int iMin = Math.min(fromIndex, Math.min(i3, iM150835w2 + 1));
            Object[] objArr = this.elementData;
            int i4 = iM150835w2 - iMin;
            int i5 = iM150835w - iMin;
            ArraysKt.m150878o(objArr, objArr, i4 + 1, i5 + 1, i3);
            iM150835w = m150833p(i5);
            iM150835w2 = m150833p(i4);
            fromIndex -= iMin;
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m150827B(int fromIndex, int toIndex) {
        int iM150835w = m150835w(this.head + toIndex);
        int iM150835w2 = m150835w(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - iM150835w, objArr.length - iM150835w2));
            Object[] objArr2 = this.elementData;
            int i3 = iM150835w + toIndex;
            ArraysKt.m150878o(objArr2, objArr2, iM150835w2, iM150835w, i3);
            iM150835w = m150835w(i3);
            iM150835w2 = m150835w(iM150835w2 + toIndex);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m150828f(int internalIndex, Collection elements) {
        Iterator<E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i3 = this.head;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.elementData[i4] = it.next();
        }
        this.size = size() + elements.size();
    }

    /* JADX INFO: renamed from: g */
    private final void m150829g(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        ArraysKt.m150878o(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i3 = this.head;
        ArraysKt.m150878o(objArr3, objArr, length - i3, 0, i3);
        this.head = 0;
        this.elementData = objArr;
    }

    /* JADX INFO: renamed from: j */
    private final int m150830j(int index) {
        return index == 0 ? ArraysKt.m151008w0(this.elementData) : index - 1;
    }

    /* JADX INFO: renamed from: k */
    private final void m150831k(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f175502g) {
            this.elementData = new Object[RangesKt.m151903d(minCapacity, 10)];
        } else {
            m150829g(AbstractList.INSTANCE.m150812e(objArr.length, minCapacity));
        }
    }

    /* JADX INFO: renamed from: n */
    private final int m150832n(int index) {
        if (index == ArraysKt.m151008w0(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    /* JADX INFO: renamed from: p */
    private final int m150833p(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    /* JADX INFO: renamed from: u */
    private final void m150834u(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            ArraysKt.m150888y(this.elementData, null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        ArraysKt.m150888y(objArr, null, internalFromIndex, objArr.length);
        ArraysKt.m150888y(this.elementData, null, 0, internalToIndex);
    }

    /* JADX INFO: renamed from: w */
    private final int m150835w(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    /* JADX INFO: renamed from: x */
    private final void m150836x() {
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, Object element) {
        AbstractList.INSTANCE.m150810c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        m150836x();
        m150831k(size() + 1);
        int iM150835w = m150835w(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iM150830j = m150830j(iM150835w);
            int iM150830j2 = m150830j(this.head);
            int i3 = this.head;
            if (iM150830j >= i3) {
                Object[] objArr = this.elementData;
                objArr[iM150830j2] = objArr[i3];
                ArraysKt.m150878o(objArr, objArr, i3, i3 + 1, iM150830j + 1);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt.m150878o(objArr2, objArr2, i3 - 1, i3, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                ArraysKt.m150878o(objArr3, objArr3, 0, 1, iM150830j + 1);
            }
            this.elementData[iM150830j] = element;
            this.head = iM150830j2;
        } else {
            int iM150835w2 = m150835w(this.head + size());
            if (iM150835w < iM150835w2) {
                Object[] objArr4 = this.elementData;
                ArraysKt.m150878o(objArr4, objArr4, iM150835w + 1, iM150835w, iM150835w2);
            } else {
                Object[] objArr5 = this.elementData;
                ArraysKt.m150878o(objArr5, objArr5, 1, 0, iM150835w2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt.m150878o(objArr6, objArr6, iM150835w + 1, iM150835w, objArr6.length - 1);
            }
            this.elementData[iM150835w] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        AbstractList.INSTANCE.m150810c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        m150836x();
        m150831k(size() + elements.size());
        int iM150835w = m150835w(this.head + size());
        int iM150835w2 = m150835w(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i3 = this.head;
            int length = i3 - size;
            if (iM150835w2 < i3) {
                Object[] objArr = this.elementData;
                ArraysKt.m150878o(objArr, objArr, length, i3, objArr.length);
                if (size >= iM150835w2) {
                    Object[] objArr2 = this.elementData;
                    ArraysKt.m150878o(objArr2, objArr2, objArr2.length - size, 0, iM150835w2);
                } else {
                    Object[] objArr3 = this.elementData;
                    ArraysKt.m150878o(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    ArraysKt.m150878o(objArr4, objArr4, 0, size, iM150835w2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                ArraysKt.m150878o(objArr5, objArr5, length, i3, iM150835w2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i4 = iM150835w2 - i3;
                int length2 = objArr6.length - length;
                if (length2 >= i4) {
                    ArraysKt.m150878o(objArr6, objArr6, length, i3, iM150835w2);
                } else {
                    ArraysKt.m150878o(objArr6, objArr6, length, i3, i3 + length2);
                    Object[] objArr7 = this.elementData;
                    ArraysKt.m150878o(objArr7, objArr7, 0, this.head + length2, iM150835w2);
                }
            }
            this.head = length;
            m150828f(m150833p(iM150835w2 - size), elements);
        } else {
            int i5 = iM150835w2 + size;
            if (iM150835w2 < iM150835w) {
                int i6 = size + iM150835w;
                Object[] objArr8 = this.elementData;
                if (i6 <= objArr8.length) {
                    ArraysKt.m150878o(objArr8, objArr8, i5, iM150835w2, iM150835w);
                } else if (i5 >= objArr8.length) {
                    ArraysKt.m150878o(objArr8, objArr8, i5 - objArr8.length, iM150835w2, iM150835w);
                } else {
                    int length3 = iM150835w - (i6 - objArr8.length);
                    ArraysKt.m150878o(objArr8, objArr8, 0, length3, iM150835w);
                    Object[] objArr9 = this.elementData;
                    ArraysKt.m150878o(objArr9, objArr9, i5, iM150835w2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                ArraysKt.m150878o(objArr10, objArr10, size, 0, iM150835w);
                Object[] objArr11 = this.elementData;
                if (i5 >= objArr11.length) {
                    ArraysKt.m150878o(objArr11, objArr11, i5 - objArr11.length, iM150835w2, objArr11.length);
                } else {
                    ArraysKt.m150878o(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    ArraysKt.m150878o(objArr12, objArr12, i5, iM150835w2, objArr12.length - size);
                }
            }
            m150828f(iM150835w2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m150836x();
        m150831k(size() + elements.size());
        m150828f(m150835w(this.head + size()), elements);
        return true;
    }

    public final void addFirst(Object element) {
        m150836x();
        m150831k(size() + 1);
        int iM150830j = m150830j(this.head);
        this.head = iM150830j;
        this.elementData[iM150830j] = element;
        this.size = size() + 1;
    }

    public final void addLast(Object element) {
        m150836x();
        m150831k(size() + 1);
        this.elementData[m150835w(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            m150836x();
            m150834u(this.head, m150835w(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: d */
    public Object mo16185d(int index) {
        AbstractList.INSTANCE.m150809b(index, size());
        if (index == CollectionsKt.m151044p(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        m150836x();
        int iM150835w = m150835w(this.head + index);
        Object obj = this.elementData[iM150835w];
        if (index < (size() >> 1)) {
            int i3 = this.head;
            if (iM150835w >= i3) {
                Object[] objArr = this.elementData;
                ArraysKt.m150878o(objArr, objArr, i3 + 1, i3, iM150835w);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt.m150878o(objArr2, objArr2, 1, 0, iM150835w);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i4 = this.head;
                ArraysKt.m150878o(objArr3, objArr3, i4 + 1, i4, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i5 = this.head;
            objArr4[i5] = null;
            this.head = m150832n(i5);
        } else {
            int iM150835w2 = m150835w(this.head + CollectionsKt.m151044p(this));
            if (iM150835w <= iM150835w2) {
                Object[] objArr5 = this.elementData;
                ArraysKt.m150878o(objArr5, objArr5, iM150835w, iM150835w + 1, iM150835w2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                ArraysKt.m150878o(objArr6, objArr6, iM150835w, iM150835w + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                ArraysKt.m150878o(objArr7, objArr7, 0, 1, iM150835w2 + 1);
            }
            this.elementData[iM150835w2] = null;
        }
        this.size = size() - 1;
        return obj;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        AbstractList.INSTANCE.m150809b(index, size());
        return this.elementData[m150835w(this.head + index)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i3;
        int iM150835w = m150835w(this.head + size());
        int length = this.head;
        if (length < iM150835w) {
            while (length < iM150835w) {
                if (Intrinsics.m151739e(element, this.elementData[length])) {
                    i3 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM150835w) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (Intrinsics.m151739e(element, this.elementData[length])) {
                i3 = this.head;
            } else {
                length++;
            }
        }
        for (int i4 = 0; i4 < iM150835w; i4++) {
            if (Intrinsics.m151739e(element, this.elementData[i4])) {
                length = i4 + this.elementData.length;
                i3 = this.head;
            }
        }
        return -1;
        return length - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.elementData[m150835w(this.head + CollectionsKt.m151044p(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iW0;
        int i3;
        int iM150835w = m150835w(this.head + size());
        int i4 = this.head;
        if (i4 < iM150835w) {
            iW0 = iM150835w - 1;
            if (i4 <= iW0) {
                while (!Intrinsics.m151739e(element, this.elementData[iW0])) {
                    if (iW0 != i4) {
                        iW0--;
                    }
                }
                i3 = this.head;
                return iW0 - i3;
            }
            return -1;
        }
        if (i4 > iM150835w) {
            for (int i5 = iM150835w - 1; -1 < i5; i5--) {
                if (Intrinsics.m151739e(element, this.elementData[i5])) {
                    iW0 = i5 + this.elementData.length;
                    i3 = this.head;
                    return iW0 - i3;
                }
            }
            iW0 = ArraysKt.m151008w0(this.elementData);
            int i6 = this.head;
            if (i6 <= iW0) {
                while (!Intrinsics.m151739e(element, this.elementData[iW0])) {
                    if (iW0 != i6) {
                        iW0--;
                    }
                }
                i3 = this.head;
                return iW0 - i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final Object m150837m() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[this.head];
    }

    /* JADX INFO: renamed from: o */
    public final Object m150838o() {
        if (isEmpty()) {
            return null;
        }
        return this.elementData[m150835w(this.head + CollectionsKt.m151044p(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iM150835w;
        Intrinsics.m151744j(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM150835w2 = m150835w(this.head + size());
            int i3 = this.head;
            if (i3 < iM150835w2) {
                iM150835w = i3;
                while (i3 < iM150835w2) {
                    Object obj = this.elementData[i3];
                    if (elements.contains(obj)) {
                        z2 = true;
                    } else {
                        this.elementData[iM150835w] = obj;
                        iM150835w++;
                    }
                    i3++;
                }
                ArraysKt.m150888y(this.elementData, null, iM150835w, iM150835w2);
            } else {
                int length = this.elementData.length;
                int i4 = i3;
                boolean z3 = false;
                while (i3 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i3];
                    objArr[i3] = null;
                    if (elements.contains(obj2)) {
                        z3 = true;
                    } else {
                        this.elementData[i4] = obj2;
                        i4++;
                    }
                    i3++;
                }
                iM150835w = m150835w(i4);
                for (int i5 = 0; i5 < iM150835w2; i5++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i5];
                    objArr2[i5] = null;
                    if (elements.contains(obj3)) {
                        z3 = true;
                    } else {
                        this.elementData[iM150835w] = obj3;
                        iM150835w = m150832n(iM150835w);
                    }
                }
                z2 = z3;
            }
            if (z2) {
                m150836x();
                this.size = m150833p(iM150835w - this.head);
            }
        }
        return z2;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m150836x();
        Object[] objArr = this.elementData;
        int i3 = this.head;
        Object obj = objArr[i3];
        objArr[i3] = null;
        this.head = m150832n(i3);
        this.size = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m150836x();
        int iM150835w = m150835w(this.head + CollectionsKt.m151044p(this));
        Object[] objArr = this.elementData;
        Object obj = objArr[iM150835w];
        objArr[iM150835w] = null;
        this.size = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        AbstractList.INSTANCE.m150811d(fromIndex, toIndex, size());
        int i3 = toIndex - fromIndex;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            remove(fromIndex);
            return;
        }
        m150836x();
        if (fromIndex < size() - toIndex) {
            m150826A(fromIndex, toIndex);
            int iM150835w = m150835w(this.head + i3);
            m150834u(this.head, iM150835w);
            this.head = iM150835w;
        } else {
            m150827B(fromIndex, toIndex);
            int iM150835w2 = m150835w(this.head + size());
            m150834u(m150833p(iM150835w2 - i3), iM150835w2);
        }
        this.size = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iM150835w;
        Intrinsics.m151744j(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM150835w2 = m150835w(this.head + size());
            int i3 = this.head;
            if (i3 < iM150835w2) {
                iM150835w = i3;
                while (i3 < iM150835w2) {
                    Object obj = this.elementData[i3];
                    if (elements.contains(obj)) {
                        this.elementData[iM150835w] = obj;
                        iM150835w++;
                    } else {
                        z2 = true;
                    }
                    i3++;
                }
                ArraysKt.m150888y(this.elementData, null, iM150835w, iM150835w2);
            } else {
                int length = this.elementData.length;
                int i4 = i3;
                boolean z3 = false;
                while (i3 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i3];
                    objArr[i3] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i4] = obj2;
                        i4++;
                    } else {
                        z3 = true;
                    }
                    i3++;
                }
                iM150835w = m150835w(i4);
                for (int i5 = 0; i5 < iM150835w2; i5++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i5];
                    objArr2[i5] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iM150835w] = obj3;
                        iM150835w = m150832n(iM150835w);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                m150836x();
                this.size = m150833p(iM150835w - this.head);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int index, Object element) {
        AbstractList.INSTANCE.m150809b(index, size());
        int iM150835w = m150835w(this.head + index);
        Object[] objArr = this.elementData;
        Object obj = objArr[iM150835w];
        objArr[iM150835w] = element;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Intrinsics.m151744j(array, "array");
        if (array.length < size()) {
            array = ArraysKt__ArraysJVMKt.m150841a(array, size());
        }
        int iM150835w = m150835w(this.head + size());
        int i3 = this.head;
        if (i3 < iM150835w) {
            ArraysKt.m150882s(this.elementData, array, 0, i3, iM150835w, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            ArraysKt.m150878o(objArr, array, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            ArraysKt.m150878o(objArr2, array, objArr2.length - this.head, 0, iM150835w);
        }
        return CollectionsKt.m151035g(size(), array);
    }

    /* JADX INFO: renamed from: y */
    public final Object m150839y() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    /* JADX INFO: renamed from: z */
    public final Object m150840z() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }
}
