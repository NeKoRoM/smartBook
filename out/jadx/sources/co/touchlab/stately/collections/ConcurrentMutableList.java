package co.touchlab.stately.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B'\b\u0000\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ\u0017\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\rJ \u0010\u001f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Lco/touchlab/stately/collections/ConcurrentMutableList;", "E", "Lco/touchlab/stately/collections/ConcurrentMutableCollection;", "", "", "Lco/touchlab/stately/concurrency/Synchronizable;", "rootArg", "del", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "", "index", "get", "(I)Ljava/lang/Object;", "element", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "add", "(ILjava/lang/Object;)V", "", "elements", "", "addAll", "(ILjava/util/Collection;)Z", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "g", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConcurrentMutableList<E> extends ConcurrentMutableCollection<E> implements List<E>, KMutableList {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List del;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList(Object obj, List del) {
        super(obj, del);
        Intrinsics.m151744j(del, "del");
        this.del = del;
    }

    @Override // java.util.List
    public void add(final int index, final Object element) {
        Object syncTarget = getSyncTarget();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.add.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168308invoke();
                return Unit.f175455a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168308invoke() {
                ConcurrentMutableList.this.del.add(index, element);
            }
        };
        synchronized (syncTarget) {
            function0.invoke();
        }
    }

    @Override // java.util.List
    public boolean addAll(final int index, final Collection elements) {
        Object objInvoke;
        Intrinsics.m151744j(elements, "elements");
        Object syncTarget = getSyncTarget();
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.addAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableList.this.del.addAll(index, elements));
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public Object m42757g(final int index) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<E> function0 = new Function0<E>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList$removeAt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49784g.del.remove(index);
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.List
    public Object get(final int index) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<E> function0 = new Function0<E>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.get.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableList.this.del.get(index);
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.List
    public int indexOf(final Object element) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.indexOf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableList.this.del.indexOf(element));
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return ((Number) objInvoke).intValue();
    }

    @Override // java.util.List
    public int lastIndexOf(final Object element) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.lastIndexOf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableList.this.del.lastIndexOf(element));
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return ((Number) objInvoke).intValue();
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<ConcurrentMutableListIterator<E>> function0 = new Function0<ConcurrentMutableListIterator<E>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.listIterator.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableListIterator invoke() {
                ConcurrentMutableList concurrentMutableList = ConcurrentMutableList.this;
                return new ConcurrentMutableListIterator(concurrentMutableList, concurrentMutableList.del.listIterator());
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return (ListIterator) objInvoke;
    }

    @Override // java.util.List
    public ListIterator listIterator(final int index) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<ConcurrentMutableListIterator<E>> function0 = new Function0<ConcurrentMutableListIterator<E>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.listIterator.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableListIterator invoke() {
                ConcurrentMutableList concurrentMutableList = ConcurrentMutableList.this;
                return new ConcurrentMutableListIterator(concurrentMutableList, concurrentMutableList.del.listIterator(index));
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return (ListIterator) objInvoke;
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i3) {
        return m42757g(i3);
    }

    @Override // java.util.List
    public Object set(final int index, final Object element) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<E> function0 = new Function0<E>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.set.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableList.this.del.set(index, element);
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.List
    public List subList(final int fromIndex, final int toIndex) {
        Object objInvoke;
        Object syncTarget = getSyncTarget();
        Function0<ConcurrentMutableList<E>> function0 = new Function0<ConcurrentMutableList<E>>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.subList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConcurrentMutableList invoke() {
                ConcurrentMutableList concurrentMutableList = ConcurrentMutableList.this;
                return new ConcurrentMutableList(concurrentMutableList, concurrentMutableList.del.subList(fromIndex, toIndex));
            }
        };
        synchronized (syncTarget) {
            objInvoke = function0.invoke();
        }
        return (List) objInvoke;
    }
}
