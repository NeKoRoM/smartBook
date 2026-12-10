package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0010\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\nJ \u0010\u001c\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0006¨\u0006'"}, m150671d2 = {"Lco/touchlab/stately/collections/MutableListWrapper;", "E", "Lco/touchlab/stately/collections/MutableCollectionWrapper;", "", "list", "<init>", "(Ljava/util/List;)V", "", "index", "get", "(I)Ljava/lang/Object;", "element", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "add", "(ILjava/lang/Object;)V", "", "elements", "", "addAll", "(ILjava/util/Collection;)Z", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "g", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "c", "Ljava/util/List;", "getList$stately_concurrent_collections", "()Ljava/util/List;", "h", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class MutableListWrapper<E> extends MutableCollectionWrapper<E> implements List<E>, KMutableList {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List list;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableListWrapper(List list) {
        super(list);
        Intrinsics.m151744j(list, "list");
        this.list = list;
    }

    @Override // java.util.List
    public void add(int index, Object element) {
        this.list.add(index, element);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection elements) {
        Intrinsics.m151744j(elements, "elements");
        return this.list.addAll(index, elements);
    }

    /* JADX INFO: renamed from: g */
    public Object m42779g(int index) {
        return this.list.remove(index);
    }

    @Override // java.util.List
    public Object get(int index) {
        return this.list.get(index);
    }

    /* JADX INFO: renamed from: h */
    public final void m42780h(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.list = list;
    }

    @Override // java.util.List
    public int indexOf(Object element) {
        return this.list.indexOf(element);
    }

    @Override // java.util.List
    public int lastIndexOf(Object element) {
        return this.list.lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.list.listIterator();
    }

    @Override // java.util.List
    public ListIterator listIterator(int index) {
        return this.list.listIterator(index);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i3) {
        return m42779g(i3);
    }

    @Override // java.util.List
    public Object set(int index, Object element) {
        return this.list.set(index, element);
    }

    @Override // java.util.List
    public List subList(int fromIndex, int toIndex) {
        return this.list.subList(fromIndex, toIndex);
    }
}
