package kotlin;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes8.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u0012\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\"\u0088\u0001\b\u0092\u0001\u00020\u0007\u0082\u0002\u0004\n\u0002\b!¨\u0006,"}, m150671d2 = {"Lkotlin/UByteArray;", "", "Lkotlin/UByte;", "", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)[B", "", C14170v8.a.f103995j, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([B)[B", "index", CampaignEx.JSON_KEY_AD_K, "([BI)B", "value", "", "u", "([BIB)V", "", TtmlNode.TAG_P, "([B)Ljava/util/Iterator;", "element", "", "g", "([BB)Z", "elements", "h", "([BLjava/util/Collection;)Z", "o", "([B)Z", "", "w", "([B)Ljava/lang/String;", C13832nb.f102296q, "([B)I", "", "other", "j", "([BLjava/lang/Object;)Z", "[B", "getStorage$annotations", "()V", "m", "Iterator", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalUnsignedTypes
@JvmInline
@SourceDebugExtension
public final class UByteArray implements Collection<UByte>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final byte[] storage;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0012"}, m150671d2 = {"Lkotlin/UByteArray$Iterator;", "", "Lkotlin/UByte;", "", "array", "<init>", "([B)V", "", "hasNext", "()Z", "a", "()B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[B", "", "c", "I", "index", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Iterator implements java.util.Iterator<UByte>, KMappedMarker {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final byte[] array;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int index;

        public Iterator(byte[] array) {
            Intrinsics.m151744j(array, "array");
            this.array = array;
        }

        /* JADX INFO: renamed from: a */
        public byte m150727a() {
            int i3 = this.index;
            byte[] bArr = this.array;
            if (i3 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            this.index = i3 + 1;
            return UByte.m150706b(bArr[i3]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.array.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ UByte next() {
            return UByte.m150705a(m150727a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ UByteArray(byte[] bArr) {
        this.storage = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ UByteArray m150711a(byte[] bArr) {
        return new UByteArray(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m150712b(int i3) {
        return m150713d(new byte[i3]);
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m150713d(byte[] storage) {
        Intrinsics.m151744j(storage, "storage");
        return storage;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m150714g(byte[] bArr, byte b3) {
        return ArraysKt.m150970d0(bArr, b3);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m150715h(byte[] bArr, Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof UByte) || !ArraysKt.m150970d0(bArr, ((UByte) obj).getData())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m150716j(byte[] bArr, Object obj) {
        return (obj instanceof UByteArray) && Intrinsics.m151739e(bArr, ((UByteArray) obj).getStorage());
    }

    /* JADX INFO: renamed from: k */
    public static final byte m150717k(byte[] bArr, int i3) {
        return UByte.m150706b(bArr[i3]);
    }

    /* JADX INFO: renamed from: m */
    public static int m150718m(byte[] bArr) {
        return bArr.length;
    }

    /* JADX INFO: renamed from: n */
    public static int m150719n(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m150720o(byte[] bArr) {
        return bArr.length == 0;
    }

    /* JADX INFO: renamed from: p */
    public static java.util.Iterator m150721p(byte[] bArr) {
        return new Iterator(bArr);
    }

    /* JADX INFO: renamed from: u */
    public static final void m150722u(byte[] bArr, int i3, byte b3) {
        bArr[i3] = b3;
    }

    /* JADX INFO: renamed from: w */
    public static String m150723w(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(UByte uByte) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UByte> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UByte) {
            return m150724f(((UByte) obj).getData());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        return m150715h(this.storage, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m150716j(this.storage, obj);
    }

    /* JADX INFO: renamed from: f */
    public boolean m150724f(byte b3) {
        return m150714g(this.storage, b3);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m150719n(this.storage);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m150720o(this.storage);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public java.util.Iterator iterator() {
        return m150721p(this.storage);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m150718m(this.storage);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m151725a(this);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.m151744j(array, "array");
        return CollectionToArray.m151726b(this, array);
    }

    public String toString() {
        return m150723w(this.storage);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final /* synthetic */ byte[] getStorage() {
        return this.storage;
    }
}
