package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
interface ViewTypeStorage {

    /* JADX INFO: loaded from: classes12.dex */
    public static class IsolatedViewTypeStorage implements ViewTypeStorage {

        /* JADX INFO: renamed from: a */
        SparseArray f46947a;

        /* JADX INFO: renamed from: b */
        int f46948b;

        /* JADX INFO: loaded from: classes8.dex */
        class WrapperViewTypeLookup implements ViewTypeLookup {

            /* JADX INFO: renamed from: a */
            private SparseIntArray f46949a;

            /* JADX INFO: renamed from: b */
            private SparseIntArray f46950b;

            /* JADX INFO: renamed from: c */
            final NestedAdapterWrapper f46951c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ IsolatedViewTypeStorage f46952d;

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            /* JADX INFO: renamed from: a */
            public int mo40300a(int i3) {
                int iIndexOfKey = this.f46949a.indexOfKey(i3);
                if (iIndexOfKey > -1) {
                    return this.f46949a.valueAt(iIndexOfKey);
                }
                int iM40299b = this.f46952d.m40299b(this.f46951c);
                this.f46949a.put(i3, iM40299b);
                this.f46950b.put(iM40299b, i3);
                return iM40299b;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            /* JADX INFO: renamed from: b */
            public int mo40301b(int i3) {
                int iIndexOfKey = this.f46950b.indexOfKey(i3);
                if (iIndexOfKey >= 0) {
                    return this.f46950b.valueAt(iIndexOfKey);
                }
                throw new IllegalStateException("requested global type " + i3 + " does not belong to the adapter:" + this.f46951c.f46767c);
            }
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        /* JADX INFO: renamed from: a */
        public NestedAdapterWrapper mo40298a(int i3) {
            NestedAdapterWrapper nestedAdapterWrapper = (NestedAdapterWrapper) this.f46947a.get(i3);
            if (nestedAdapterWrapper != null) {
                return nestedAdapterWrapper;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i3);
        }

        /* JADX INFO: renamed from: b */
        int m40299b(NestedAdapterWrapper nestedAdapterWrapper) {
            int i3 = this.f46948b;
            this.f46948b = i3 + 1;
            this.f46947a.put(i3, nestedAdapterWrapper);
            return i3;
        }
    }

    public static class SharedIdRangeViewTypeStorage implements ViewTypeStorage {

        /* JADX INFO: renamed from: a */
        SparseArray f46953a;

        /* JADX INFO: loaded from: classes2.dex */
        class WrapperViewTypeLookup implements ViewTypeLookup {

            /* JADX INFO: renamed from: a */
            final NestedAdapterWrapper f46954a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ SharedIdRangeViewTypeStorage f46955b;

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            /* JADX INFO: renamed from: a */
            public int mo40300a(int i3) {
                List arrayList = (List) this.f46955b.f46953a.get(i3);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f46955b.f46953a.put(i3, arrayList);
                }
                if (!arrayList.contains(this.f46954a)) {
                    arrayList.add(this.f46954a);
                }
                return i3;
            }

            @Override // androidx.recyclerview.widget.ViewTypeStorage.ViewTypeLookup
            /* JADX INFO: renamed from: b */
            public int mo40301b(int i3) {
                return i3;
            }
        }

        @Override // androidx.recyclerview.widget.ViewTypeStorage
        /* JADX INFO: renamed from: a */
        public NestedAdapterWrapper mo40298a(int i3) {
            List list = (List) this.f46953a.get(i3);
            if (list != null && !list.isEmpty()) {
                return (NestedAdapterWrapper) list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i3);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface ViewTypeLookup {
        /* JADX INFO: renamed from: a */
        int mo40300a(int i3);

        /* JADX INFO: renamed from: b */
        int mo40301b(int i3);
    }

    /* JADX INFO: renamed from: a */
    NestedAdapterWrapper mo40298a(int i3);
}
