package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
public class LazyStringArrayList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* JADX INFO: renamed from: c */
    public static final LazyStringList f178952c = new LazyStringArrayList().getUnmodifiableView();

    /* JADX INFO: renamed from: b */
    private final List f178953b;

    public LazyStringArrayList() {
        this.f178953b = new ArrayList();
    }

    public LazyStringArrayList(LazyStringList lazyStringList) {
        this.f178953b = new ArrayList(lazyStringList.size());
        addAll(lazyStringList);
    }

    /* JADX INFO: renamed from: b */
    private static ByteString m155965b(Object obj) {
        if (obj instanceof ByteString) {
            return (ByteString) obj;
        }
        return obj instanceof String ? ByteString.m155738g((String) obj) : ByteString.m155736e((byte[]) obj);
    }

    /* JADX INFO: renamed from: d */
    private static String m155966d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString ? ((ByteString) obj).m155752y() : Internal.m155947b((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i3, String str) {
        this.f178953b.add(i3, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i3, Collection collection) {
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f178953b.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f178953b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get(int i3) {
        Object obj = this.f178953b.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strM155752y = byteString.m155752y();
            if (byteString.mo155745m()) {
                this.f178953b.set(i3, strM155752y);
            }
            return strM155752y;
        }
        byte[] bArr = (byte[]) obj;
        String strM155947b = Internal.m155947b(bArr);
        if (Internal.m155946a(bArr)) {
            this.f178953b.set(i3, strM155947b);
        }
        return strM155947b;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public String remove(int i3) {
        Object objRemove = this.f178953b.remove(i3);
        ((AbstractList) this).modCount++;
        return m155966d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String set(int i3, String str) {
        return m155966d(this.f178953b.set(i3, str));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public ByteString getByteString(int i3) {
        Object obj = this.f178953b.get(i3);
        ByteString byteStringM155965b = m155965b(obj);
        if (byteStringM155965b != obj) {
            this.f178953b.set(i3, byteStringM155965b);
        }
        return byteStringM155965b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return Collections.unmodifiableList(this.f178953b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return new UnmodifiableLazyStringList(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* JADX INFO: renamed from: r1 */
    public void mo155971r1(ByteString byteString) {
        this.f178953b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f178953b.size();
    }
}
