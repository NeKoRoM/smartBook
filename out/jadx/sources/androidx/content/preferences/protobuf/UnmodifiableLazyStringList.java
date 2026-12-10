package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class UnmodifiableLazyStringList extends AbstractList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: b */
    private final LazyStringList f37096b;

    public UnmodifiableLazyStringList(LazyStringList lazyStringList) {
        this.f37096b = lazyStringList;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i3) {
        return this.f37096b.get(i3);
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public Object getRaw(int i3) {
        return this.f37096b.getRaw(i3);
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public List getUnderlyingElements() {
        return this.f37096b.getUnderlyingElements();
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public LazyStringList getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new Iterator<String>() { // from class: androidx.datastore.preferences.protobuf.UnmodifiableLazyStringList.2

            /* JADX INFO: renamed from: b */
            Iterator f37100b;

            {
                this.f37100b = UnmodifiableLazyStringList.this.f37096b.iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String next() {
                return (String) this.f37100b.next();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f37100b.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i3) {
        return new ListIterator<String>(i3) { // from class: androidx.datastore.preferences.protobuf.UnmodifiableLazyStringList.1

            /* JADX INFO: renamed from: b */
            ListIterator f37097b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f37098c;

            {
                this.f37098c = i3;
                this.f37097b = UnmodifiableLazyStringList.this.f37096b.listIterator(i3);
            }

            @Override // java.util.ListIterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void add(String str) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String next() {
                return (String) this.f37097b.next();
            }

            @Override // java.util.ListIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public String previous() {
                return (String) this.f37097b.previous();
            }

            @Override // java.util.ListIterator
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void set(String str) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f37097b.hasNext();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f37097b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f37097b.nextIndex();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f37097b.previousIndex();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f37096b.size();
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    /* JADX INFO: renamed from: t */
    public void mo29799t(ByteString byteString) {
        throw new UnsupportedOperationException();
    }
}
