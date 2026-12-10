package androidx.content.preferences.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Internal {

    /* JADX INFO: renamed from: a */
    static final Charset f36896a = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: b */
    static final Charset f36897b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c */
    public static final byte[] f36898c;

    /* JADX INFO: renamed from: d */
    public static final ByteBuffer f36899d;

    /* JADX INFO: renamed from: e */
    public static final CodedInputStream f36900e;

    /* JADX INFO: loaded from: classes9.dex */
    public interface BooleanList extends ProtobufList<Boolean> {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface DoubleList extends ProtobufList<Double> {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface EnumLite {
        int getNumber();
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface EnumLiteMap<T extends EnumLite> {
        EnumLite findValueByNumber(int i3);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface EnumVerifier {
        boolean isInRange(int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface FloatList extends ProtobufList<Float> {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface IntList extends ProtobufList<Integer> {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class ListAdapter<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: b */
        private final List f36901b;

        /* JADX INFO: renamed from: c */
        private final Converter f36902c;

        public interface Converter<F, T> {
            Object convert(Object obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i3) {
            return this.f36902c.convert(this.f36901b.get(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36901b.size();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface LongList extends ProtobufList<Long> {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class MapAdapter<K, V, RealValue> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final Map f36903b;

        /* JADX INFO: renamed from: c */
        private final Converter f36904c;

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Internal$MapAdapter$1 */
        /* JADX INFO: loaded from: classes.dex */
        final class C22141 implements Converter<Integer, EnumLite> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ EnumLiteMap f36905a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ EnumLite f36906b;

            @Override // androidx.datastore.preferences.protobuf.Internal.MapAdapter.Converter
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer doBackward(EnumLite enumLite) {
                return Integer.valueOf(enumLite.getNumber());
            }

            @Override // androidx.datastore.preferences.protobuf.Internal.MapAdapter.Converter
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public EnumLite doForward(Integer num) {
                EnumLite enumLiteFindValueByNumber = this.f36905a.findValueByNumber(num.intValue());
                return enumLiteFindValueByNumber == null ? this.f36906b : enumLiteFindValueByNumber;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        public interface Converter<A, B> {
            Object doBackward(Object obj);

            Object doForward(Object obj);
        }

        /* JADX INFO: loaded from: classes10.dex */
        private class EntryAdapter implements Map.Entry<K, V> {

            /* JADX INFO: renamed from: b */
            private final Map.Entry f36907b;

            public EntryAdapter(Map.Entry entry) {
                this.f36907b = entry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                return (obj instanceof Map.Entry) && getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
            }

            @Override // java.util.Map.Entry
            public Object getKey() {
                return this.f36907b.getKey();
            }

            @Override // java.util.Map.Entry
            public Object getValue() {
                return MapAdapter.this.f36904c.doForward(this.f36907b.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.f36907b.hashCode();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Map.Entry
            public Object setValue(Object obj) {
                Object value = this.f36907b.setValue(MapAdapter.this.f36904c.doBackward(obj));
                if (value == null) {
                    return null;
                }
                return MapAdapter.this.f36904c.doForward(value);
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        private class IteratorAdapter implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: b */
            private final Iterator f36909b;

            public IteratorAdapter(Iterator it) {
                this.f36909b = it;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return new EntryAdapter((Map.Entry) this.f36909b.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f36909b.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f36909b.remove();
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        private class SetAdapter extends AbstractSet<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: b */
            private final Set f36911b;

            public SetAdapter(Set set) {
                this.f36911b = set;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new IteratorAdapter(this.f36911b.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f36911b.size();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new SetAdapter(this.f36903b.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f36903b.get(obj);
            if (obj2 == null) {
                return null;
            }
            return this.f36904c.doForward(obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Object objPut = this.f36903b.put(obj, this.f36904c.doBackward(obj2));
            if (objPut == null) {
                return null;
            }
            return this.f36904c.doForward(objPut);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface ProtobufList<E> extends List<E>, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        ProtobufList mutableCopyWithCapacity(int i3);
    }

    static {
        byte[] bArr = new byte[0];
        f36898c = bArr;
        f36899d = ByteBuffer.wrap(bArr);
        f36900e = CodedInputStream.m29383i(bArr);
    }

    /* JADX INFO: renamed from: a */
    static Object m29747a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: b */
    static Object m29748b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m29749c(boolean z2) {
        return z2 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m29750d(byte[] bArr) {
        return m29751e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    static int m29751e(byte[] bArr, int i3, int i4) {
        int iM29755i = m29755i(i4, bArr, i3, i4);
        if (iM29755i == 0) {
            return 1;
        }
        return iM29755i;
    }

    /* JADX INFO: renamed from: f */
    public static int m29752f(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m29753g(byte[] bArr) {
        return Utf8.m30213t(bArr);
    }

    /* JADX INFO: renamed from: h */
    static Object m29754h(Object obj, Object obj2) {
        return ((MessageLite) obj).toBuilder().mo29126g((MessageLite) obj2).buildPartial();
    }

    /* JADX INFO: renamed from: i */
    static int m29755i(int i3, byte[] bArr, int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            i3 = (i3 * 31) + bArr[i6];
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m29756j(String str) {
        return str.getBytes(f36896a);
    }

    /* JADX INFO: renamed from: k */
    public static String m29757k(byte[] bArr) {
        return new String(bArr, f36896a);
    }
}
