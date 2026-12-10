package co.touchlab.stately.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B!\u0012\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0005\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lco/touchlab/stately/collections/ConcurrentMutableIterator;", "E", "", "Lco/touchlab/stately/concurrency/Synchronizable;", "", "root", "del", "<init>", "(Ljava/lang/Object;Ljava/util/Iterator;)V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "c", "Ljava/util/Iterator;", "stately-concurrent-collections"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public class ConcurrentMutableIterator<E> implements Iterator<E>, KMutableIterator {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object root;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Iterator del;

    public ConcurrentMutableIterator(Object root, Iterator del) {
        Intrinsics.m151744j(root, "root");
        Intrinsics.m151744j(del, "del");
        this.root = root;
        this.del = del;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Object objInvoke;
        Object obj = this.root;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableIterator.hasNext.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableIterator.this.del.hasNext());
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object objInvoke;
        Object obj = this.root;
        Function0<E> function0 = new Function0<E>() { // from class: co.touchlab.stately.collections.ConcurrentMutableIterator.next.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableIterator.this.del.next();
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Iterator
    public void remove() {
        Object obj = this.root;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableIterator.remove.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168307invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168307invoke() {
                ConcurrentMutableIterator.this.del.remove();
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }
}
