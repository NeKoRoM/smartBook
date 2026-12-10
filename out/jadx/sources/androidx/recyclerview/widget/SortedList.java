package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class SortedList<T> {

    /* JADX INFO: loaded from: classes3.dex */
    public static class BatchedCallback<T2> extends Callback<T2> {

        /* JADX INFO: renamed from: b */
        final Callback f46866b;

        /* JADX INFO: renamed from: c */
        private final BatchingListUpdateCallback f46867c;

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: a */
        public void mo39580a(int i3, int i4, Object obj) {
            this.f46867c.mo39580a(i3, i4, obj);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: b */
        public void mo39581b(int i3, int i4) {
            this.f46867c.mo39581b(i3, i4);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: c */
        public void mo39582c(int i3, int i4) {
            this.f46867c.mo39582c(i3, i4);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return this.f46866b.compare(obj, obj2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        /* JADX INFO: renamed from: d */
        public void mo39583d(int i3, int i4) {
            this.f46867c.mo39583d(i3, i4);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        /* JADX INFO: renamed from: e */
        public void mo40153e(int i3, int i4) {
            this.f46867c.mo39580a(i3, i4, null);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        /* JADX INFO: renamed from: a */
        public void mo39580a(int i3, int i4, Object obj) {
            mo40153e(i3, i4);
        }

        @Override // java.util.Comparator
        public abstract int compare(Object obj, Object obj2);

        /* JADX INFO: renamed from: e */
        public abstract void mo40153e(int i3, int i4);
    }
}
