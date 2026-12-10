package androidx.room.paging;

import androidx.annotation.RestrictTo;
import androidx.paging.PositionalDataSource;
import androidx.room.InvalidationTracker;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public abstract class LimitOffsetDataSource<T> extends PositionalDataSource<T> {

    /* JADX INFO: renamed from: androidx.room.paging.LimitOffsetDataSource$1 */
    /* JADX INFO: loaded from: classes.dex */
    class C33901 extends InvalidationTracker.Observer {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ LimitOffsetDataSource f47327b;

        @Override // androidx.room.InvalidationTracker.Observer
        /* JADX INFO: renamed from: c */
        public void mo40400c(Set set) {
            this.f47327b.invalidate();
        }
    }
}
