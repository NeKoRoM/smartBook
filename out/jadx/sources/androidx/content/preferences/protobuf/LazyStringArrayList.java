package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: d */
    private static final LazyStringArrayList f36945d;

    /* JADX INFO: renamed from: f */
    public static final LazyStringList f36946f;

    /* JADX INFO: renamed from: c */
    private final List f36947c;

    /* JADX INFO: loaded from: classes7.dex */
    private static class ByteArrayListView extends AbstractList<byte[]> implements RandomAccess {

        /* JADX INFO: renamed from: b */
        private final LazyStringArrayList f36948b;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(int i3, byte[] bArr) {
            this.f36948b.m29791m(i3, bArr);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public byte[] get(int i3) {
            return this.f36948b.getByteArray(i3);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public byte[] remove(int i3) {
            String strRemove = this.f36948b.remove(i3);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.m29792n(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public byte[] set(int i3, byte[] bArr) {
            Object objM29796z = this.f36948b.m29796z(i3, bArr);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.m29792n(objM29796z);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36948b.size();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class ByteStringListView extends AbstractList<ByteString> implements RandomAccess {

        /* JADX INFO: renamed from: b */
        private final LazyStringArrayList f36949b;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(int i3, ByteString byteString) {
            this.f36949b.m29790k(i3, byteString);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ByteString get(int i3) {
            return this.f36949b.m29800u(i3);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ByteString remove(int i3) {
            String strRemove = this.f36949b.remove(i3);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.m29793o(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ByteString set(int i3, ByteString byteString) {
            Object objM29795y = this.f36949b.m29795y(i3, byteString);
            ((AbstractList) this).modCount++;
            return LazyStringArrayList.m29793o(objM29795y);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f36949b.size();
        }
    }

    static {
        LazyStringArrayList lazyStringArrayList = new LazyStringArrayList();
        f36945d = lazyStringArrayList;
        lazyStringArrayList.makeImmutable();
        f36946f = lazyStringArrayList;
    }

    public LazyStringArrayList() {
        this(10);
    }

    public LazyStringArrayList(int i3) {
        this(new ArrayList(i3));
    }

    private LazyStringArrayList(ArrayList arrayList) {
        this.f36947c = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m29790k(int i3, ByteString byteString) {
        m29132b();
        this.f36947c.add(i3, byteString);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m29791m(int i3, byte[] bArr) {
        m29132b();
        this.f36947c.add(i3, bArr);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static byte[] m29792n(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return obj instanceof String ? Internal.m29756j((String) obj) : ((ByteString) obj).m29351C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static ByteString m29793o(Object obj) {
        if (obj instanceof ByteString) {
            return (ByteString) obj;
        }
        return obj instanceof String ? ByteString.m29347k((String) obj) : ByteString.m29345g((byte[]) obj);
    }

    /* JADX INFO: renamed from: p */
    private static String m29794p(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString ? ((ByteString) obj).m29354G() : Internal.m29757k((byte[]) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public Object m29795y(int i3, ByteString byteString) {
        m29132b();
        return this.f36947c.set(i3, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public Object m29796z(int i3, byte[] bArr) {
        m29132b();
        return this.f36947c.set(i3, bArr);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int i3, Collection collection) {
        m29132b();
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f36947c.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m29132b();
        this.f36947c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] getByteArray(int i3) {
        Object obj = this.f36947c.get(i3);
        byte[] bArrM29792n = m29792n(obj);
        if (bArrM29792n != obj) {
            this.f36947c.set(i3, bArrM29792n);
        }
        return bArrM29792n;
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public Object getRaw(int i3) {
        return this.f36947c.get(i3);
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f36947c);
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return isModifiable() ? new UnmodifiableLazyStringList(this) : this;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void add(int i3, String str) {
        m29132b();
        this.f36947c.add(i3, str);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public String get(int i3) {
        Object obj = this.f36947c.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strM29354G = byteString.m29354G();
            if (byteString.mo29363s()) {
                this.f36947c.set(i3, strM29354G);
            }
            return strM29354G;
        }
        byte[] bArr = (byte[]) obj;
        String strM29757k = Internal.m29757k(bArr);
        if (Internal.m29753g(bArr)) {
            this.f36947c.set(i3, strM29757k);
        }
        return strM29757k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36947c.size();
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    /* JADX INFO: renamed from: t */
    public void mo29799t(ByteString byteString) {
        m29132b();
        this.f36947c.add(byteString);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: u */
    public ByteString m29800u(int i3) {
        Object obj = this.f36947c.get(i3);
        ByteString byteStringM29793o = m29793o(obj);
        if (byteStringM29793o != obj) {
            this.f36947c.set(i3, byteStringM29793o);
        }
        return byteStringM29793o;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public LazyStringArrayList mutableCopyWithCapacity(int i3) {
        if (i3 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i3);
        arrayList.addAll(this.f36947c);
        return new LazyStringArrayList(arrayList);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public String remove(int i3) {
        m29132b();
        Object objRemove = this.f36947c.remove(i3);
        ((AbstractList) this).modCount++;
        return m29794p(objRemove);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public String set(int i3, String str) {
        m29132b();
        return m29794p(this.f36947c.set(i3, str));
    }
}
