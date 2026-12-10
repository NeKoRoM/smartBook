package androidx.p504lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {

    /* JADX INFO: renamed from: l */
    private SafeIterableMap f38255l = new SafeIterableMap();

    /* JADX INFO: loaded from: classes3.dex */
    private static class Source<V> implements Observer<V> {

        /* JADX INFO: renamed from: a */
        final LiveData f38256a;

        /* JADX INFO: renamed from: b */
        final Observer f38257b;

        /* JADX INFO: renamed from: c */
        int f38258c = -1;

        Source(LiveData liveData, Observer observer) {
            this.f38256a = liveData;
            this.f38257b = observer;
        }

        @Override // androidx.p504lifecycle.Observer
        /* JADX INFO: renamed from: a */
        public void mo30816a(Object obj) {
            if (this.f38258c != this.f38256a.m31378g()) {
                this.f38258c = this.f38256a.m31378g();
                this.f38257b.mo30816a(obj);
            }
        }

        /* JADX INFO: renamed from: b */
        void m31392b() {
            this.f38256a.m31381j(this);
        }

        /* JADX INFO: renamed from: c */
        void m31393c() {
            this.f38256a.mo31383n(this);
        }
    }

    @Override // androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: k */
    protected void mo31300k() {
        Iterator it = this.f38255l.iterator();
        while (it.hasNext()) {
            ((Source) ((Map.Entry) it.next()).getValue()).m31392b();
        }
    }

    @Override // androidx.p504lifecycle.LiveData
    /* JADX INFO: renamed from: l */
    protected void mo31302l() {
        Iterator it = this.f38255l.iterator();
        while (it.hasNext()) {
            ((Source) ((Map.Entry) it.next()).getValue()).m31393c();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m31390p(LiveData liveData, Observer observer) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        Source source = new Source(liveData, observer);
        Source source2 = (Source) this.f38255l.mo1963h(liveData, source);
        if (source2 != null && source2.f38257b != observer) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (source2 == null && m31379h()) {
            source.m31392b();
        }
    }

    /* JADX INFO: renamed from: q */
    public void m31391q(LiveData liveData) {
        Source source = (Source) this.f38255l.mo1964j(liveData);
        if (source != null) {
            source.m31393c();
        }
    }
}
