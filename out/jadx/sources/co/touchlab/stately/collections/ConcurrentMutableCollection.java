package co.touchlab.stately.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableCollection;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B)\b\u0000\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u001d\u0010\u0014\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\fJ\u001d\u0010\u001c\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001d\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010&¨\u0006("}, m150671d2 = {"Lco/touchlab/stately/collections/ConcurrentMutableCollection;", "E", "", "Lco/touchlab/stately/concurrency/Synchronizable;", "", "rootArg", "del", "<init>", "(Ljava/lang/Object;Ljava/util/Collection;)V", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "isEmpty", "()Z", "add", "addAll", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "remove", "removeAll", "retainAll", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Collection;", "c", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "syncTarget", "", "()I", "size", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public class ConcurrentMutableCollection<E> implements Collection<E>, KMutableCollection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Collection del;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object syncTarget;

    public ConcurrentMutableCollection(Object obj, Collection del) {
        Intrinsics.m151744j(del, "del");
        this.del = del;
        this.syncTarget = obj == null ? this : obj;
    }

    @Override // java.util.Collection
    public boolean add(final Object element) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.add.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.add(element));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Collection
    public boolean addAll(final Collection elements) {
        Object objInvoke;
        Intrinsics.m151744j(elements, "elements");
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.addAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.addAll(elements));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public int m42751b() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.size.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableCollection.this.del.size());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Number) objInvoke).intValue();
    }

    @Override // java.util.Collection
    public void clear() {
        Object obj = this.syncTarget;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.clear.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168306invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168306invoke() {
                ConcurrentMutableCollection.this.del.clear();
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.Collection
    public boolean contains(final Object element) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.contains.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.contains(element));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Collection
    public boolean containsAll(final Collection elements) {
        Object objInvoke;
        Intrinsics.m151744j(elements, "elements");
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.containsAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.containsAll(elements));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getSyncTarget() {
        return this.syncTarget;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.isEmpty.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.isEmpty());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<ConcurrentMutableIterator<E>> function0 = new Function0<ConcurrentMutableIterator<E>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.iterator.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableIterator invoke() {
                return new ConcurrentMutableIterator(ConcurrentMutableCollection.this.getSyncTarget(), ConcurrentMutableCollection.this.del.iterator());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return (Iterator) objInvoke;
    }

    @Override // java.util.Collection
    public boolean remove(final Object element) {
        Object objInvoke;
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.remove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.remove(element));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Collection
    public boolean removeAll(final Collection elements) {
        Object objInvoke;
        Intrinsics.m151744j(elements, "elements");
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.removeAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.removeAll(elements));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Collection
    public boolean retainAll(final Collection elements) {
        Object objInvoke;
        Intrinsics.m151744j(elements, "elements");
        Object obj = this.syncTarget;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.retainAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.del.retainAll(elements));
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m42751b();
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
}
