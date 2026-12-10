package co.touchlab.stately.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010+\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B!\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lco/touchlab/stately/collections/ConcurrentMutableListIterator;", "E", "Lco/touchlab/stately/collections/ConcurrentMutableIterator;", "", "", "Lco/touchlab/stately/concurrency/Synchronizable;", "root", "del", "<init>", "(Ljava/lang/Object;Ljava/util/ListIterator;)V", "", "hasPrevious", "()Z", "", "nextIndex", "()I", "previous", "()Ljava/lang/Object;", "previousIndex", "element", "", "add", "(Ljava/lang/Object;)V", "set", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Object;", "f", "Ljava/util/ListIterator;", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConcurrentMutableListIterator<E> extends ConcurrentMutableIterator<E> implements ListIterator<E>, KMutableListIterator {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Object root;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ListIterator del;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableListIterator(Object root, ListIterator del) {
        super(root, del);
        Intrinsics.m151744j(root, "root");
        Intrinsics.m151744j(del, "del");
        this.root = root;
        this.del = del;
    }

    @Override // java.util.ListIterator
    public void add(final Object element) {
        Object obj = this.root;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableListIterator.add.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168309invoke();
                return Unit.f175455a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168309invoke() {
                ConcurrentMutableListIterator.this.del.add(element);
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        Object objInvoke;
        Object obj = this.root;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableListIterator.hasPrevious.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableListIterator.this.del.hasPrevious());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        Object objInvoke;
        Object obj = this.root;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableListIterator.nextIndex.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableListIterator.this.del.nextIndex());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Number) objInvoke).intValue();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        Object objInvoke;
        Object obj = this.root;
        Function0<E> function0 = new Function0<E>() { // from class: co.touchlab.stately.collections.ConcurrentMutableListIterator.previous.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableListIterator.this.del.previous();
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        Object objInvoke;
        Object obj = this.root;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableListIterator.previousIndex.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableListIterator.this.del.previousIndex());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Number) objInvoke).intValue();
    }

    @Override // java.util.ListIterator
    public void set(final Object element) {
        Object obj = this.root;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableListIterator.set.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168310invoke();
                return Unit.f175455a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168310invoke() {
                ConcurrentMutableListIterator.this.del.set(element);
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }
}
