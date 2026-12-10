package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0013\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001FB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0017J\u0015\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0001\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001e\u0010\"J\u001a\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b1\u00100J\u001d\u00102\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b2\u00100J\u001d\u00103\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b3\u00100R\"\u0010;\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b5\u0010\u001f\"\u0004\b>\u0010?R\"\u0010C\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010@\u001a\u0004\bA\u0010&\"\u0004\bB\u0010\u0007R\u0014\u0010E\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010&¨\u0006G"}, m150671d2 = {"Landroidx/collection/ArraySet;", "E", "", "", "", "capacity", "<init>", "(I)V", "", "clear", "()V", "minimumCapacity", "a", "element", "", "contains", "(Ljava/lang/Object;)Z", "", C14170v8.h.f104159W, "indexOf", "(Ljava/lang/Object;)I", "index", "m", "(I)Ljava/lang/Object;", "isEmpty", "()Z", "add", "remove", "h", "", "toArray", "()[Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "iterator", "()Ljava/util/Iterator;", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "addAll", "removeAll", "retainAll", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()[I", CampaignEx.JSON_KEY_AD_K, "([I)V", "hashes", "c", "[Ljava/lang/Object;", "j", "([Ljava/lang/Object;)V", "I", "g", "l", "_size", "f", "size", "ElementIterator", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ArraySet<E> implements Collection<E>, Set<E>, KMutableCollection, KMutableSet {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] hashes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object[] array;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int _size;

    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Landroidx/collection/ArraySet$ElementIterator;", "Landroidx/collection/IndexBasedArrayIterator;", "<init>", "(Landroidx/collection/ArraySet;)V", "", "index", "a", "(I)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private final class ElementIterator extends IndexBasedArrayIterator<E> {
        public ElementIterator() {
            super(ArraySet.this.m2190g());
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        /* JADX INFO: renamed from: a */
        protected Object mo2183a(int index) {
            return ArraySet.this.m2195m(index);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        /* JADX INFO: renamed from: b */
        protected void mo2184b(int index) {
            ArraySet.this.m2191h(index);
        }
    }

    public ArraySet() {
        this(0, 1, null);
    }

    public ArraySet(int i3) {
        this.hashes = ContainerHelpersKt.f4211a;
        this.array = ContainerHelpersKt.f4213c;
        if (i3 > 0) {
            ArraySetKt.m2197a(this, i3);
        }
    }

    public /* synthetic */ ArraySet(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m2186a(int minimumCapacity) {
        int iM2190g = m2190g();
        if (getHashes().length < minimumCapacity) {
            int[] hashes = getHashes();
            Object[] array = getArray();
            ArraySetKt.m2197a(this, minimumCapacity);
            if (m2190g() > 0) {
                ArraysKt.m150881r(hashes, getHashes(), 0, 0, m2190g(), 6, null);
                ArraysKt.m150882s(array, getArray(), 0, 0, m2190g(), 6, null);
            }
        }
        if (m2190g() != iM2190g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object element) {
        int i3;
        int iM2199c;
        int iM2190g = m2190g();
        if (element == null) {
            iM2199c = ArraySetKt.m2200d(this);
            i3 = 0;
        } else {
            int iHashCode = element.hashCode();
            i3 = iHashCode;
            iM2199c = ArraySetKt.m2199c(this, element, iHashCode);
        }
        if (iM2199c >= 0) {
            return false;
        }
        int i4 = ~iM2199c;
        if (iM2190g >= getHashes().length) {
            int i5 = 8;
            if (iM2190g >= 8) {
                i5 = (iM2190g >> 1) + iM2190g;
            } else if (iM2190g < 4) {
                i5 = 4;
            }
            int[] hashes = getHashes();
            Object[] array = getArray();
            ArraySetKt.m2197a(this, i5);
            if (iM2190g != m2190g()) {
                throw new ConcurrentModificationException();
            }
            if (!(getHashes().length == 0)) {
                ArraysKt.m150881r(hashes, getHashes(), 0, 0, hashes.length, 6, null);
                ArraysKt.m150882s(array, getArray(), 0, 0, array.length, 6, null);
            }
        }
        if (i4 < iM2190g) {
            int i6 = i4 + 1;
            ArraysKt.m150876m(getHashes(), getHashes(), i6, i4, iM2190g);
            ArraysKt.m150878o(getArray(), getArray(), i6, i4, iM2190g);
        }
        if (iM2190g != m2190g() || i4 >= getHashes().length) {
            throw new ConcurrentModificationException();
        }
        getHashes()[i4] = i3;
        getArray()[i4] = element;
        m2194l(m2190g() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        m2186a(m2190g() + elements.size());
        Iterator<E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object[] getArray() {
        return this.array;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (m2190g() != 0) {
            m2193k(ContainerHelpersKt.f4211a);
            m2192j(ContainerHelpersKt.f4213c);
            m2194l(0);
        }
        if (m2190g() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object element) {
        return indexOf(element) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        Iterator<E> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if ((other instanceof Set) && size() == ((Set) other).size()) {
            try {
                int iM2190g = m2190g();
                for (int i3 = 0; i3 < iM2190g; i3++) {
                    if (((Set) other).contains(m2195m(i3))) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public int get_size() {
        return this._size;
    }

    /* JADX INFO: renamed from: g */
    public final int m2190g() {
        return this._size;
    }

    /* JADX INFO: renamed from: h */
    public final Object m2191h(int index) {
        int iM2190g = m2190g();
        Object obj = getArray()[index];
        if (iM2190g <= 1) {
            clear();
        } else {
            int i3 = iM2190g - 1;
            if (getHashes().length <= 8 || m2190g() >= getHashes().length / 3) {
                if (index < i3) {
                    int i4 = index + 1;
                    ArraysKt.m150876m(getHashes(), getHashes(), index, i4, iM2190g);
                    ArraysKt.m150878o(getArray(), getArray(), index, i4, iM2190g);
                }
                getArray()[i3] = null;
            } else {
                int iM2190g2 = m2190g() > 8 ? m2190g() + (m2190g() >> 1) : 8;
                int[] hashes = getHashes();
                Object[] array = getArray();
                ArraySetKt.m2197a(this, iM2190g2);
                if (index > 0) {
                    ArraysKt.m150881r(hashes, getHashes(), 0, 0, index, 6, null);
                    ArraysKt.m150882s(array, getArray(), 0, 0, index, 6, null);
                }
                if (index < i3) {
                    int i5 = index + 1;
                    ArraysKt.m150876m(hashes, getHashes(), index, i5, iM2190g);
                    ArraysKt.m150878o(array, getArray(), index, i5, iM2190g);
                }
            }
            if (iM2190g != m2190g()) {
                throw new ConcurrentModificationException();
            }
            m2194l(i3);
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] hashes = getHashes();
        int iM2190g = m2190g();
        int i3 = 0;
        for (int i4 = 0; i4 < iM2190g; i4++) {
            i3 += hashes[i4];
        }
        return i3;
    }

    public final int indexOf(Object key) {
        return key == null ? ArraySetKt.m2200d(this) : ArraySetKt.m2199c(this, key, key.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return m2190g() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new ElementIterator();
    }

    /* JADX INFO: renamed from: j */
    public final void m2192j(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<set-?>");
        this.array = objArr;
    }

    /* JADX INFO: renamed from: k */
    public final void m2193k(int[] iArr) {
        Intrinsics.m151744j(iArr, "<set-?>");
        this.hashes = iArr;
    }

    /* JADX INFO: renamed from: l */
    public final void m2194l(int i3) {
        this._size = i3;
    }

    /* JADX INFO: renamed from: m */
    public final Object m2195m(int index) {
        return getArray()[index];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf < 0) {
            return false;
        }
        m2191h(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        Iterator<E> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        boolean z2 = false;
        for (int iM2190g = m2190g() - 1; -1 < iM2190g; iM2190g--) {
            if (!CollectionsKt.m151126j0(elements, getArray()[iM2190g])) {
                m2191h(iM2190g);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return get_size();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ArraysKt.m150884u(this.array, 0, this._size);
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        Intrinsics.m151744j(array, "array");
        Object[] result = ArraySetJvmUtil.m2196a(array, this._size);
        ArraysKt.m150878o(this.array, result, 0, 0, this._size);
        Intrinsics.m151743i(result, "result");
        return result;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(m2190g() * 14);
        sb.append('{');
        int iM2190g = m2190g();
        for (int i3 = 0; i3 < iM2190g; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object objM2195m = m2195m(i3);
            if (objM2195m != this) {
                sb.append(objM2195m);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
