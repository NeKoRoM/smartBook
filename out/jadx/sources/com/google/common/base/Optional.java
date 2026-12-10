package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Optional<T> implements Serializable {

    /* JADX INFO: renamed from: com.google.common.base.Optional$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C110211 implements Iterable<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Iterable f86032b;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new AbstractIterator<Object>() { // from class: com.google.common.base.Optional.1.1

                /* JADX INFO: renamed from: d */
                private final Iterator f86033d;

                {
                    this.f86033d = (Iterator) Preconditions.m79303q(C110211.this.f86032b.iterator());
                }

                @Override // com.google.common.base.AbstractIterator
                /* JADX INFO: renamed from: a */
                protected Object mo79162a() {
                    while (this.f86033d.hasNext()) {
                        Optional optional = (Optional) this.f86033d.next();
                        if (optional.mo79158c()) {
                            return optional.mo79157b();
                        }
                    }
                    return m79163b();
                }
            };
        }
    }

    Optional() {
    }

    /* JADX INFO: renamed from: a */
    public static Optional m79274a() {
        return Absent.m79156g();
    }

    /* JADX INFO: renamed from: d */
    public static Optional m79275d(Object obj) {
        return new Present(Preconditions.m79303q(obj));
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo79157b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo79158c();

    /* JADX INFO: renamed from: e */
    public abstract Object mo79159e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Object mo79160f();
}
