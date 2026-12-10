package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes3.dex */
final class Pools {

    /* JADX INFO: loaded from: classes9.dex */
    interface Pool<T> {
        /* JADX INFO: renamed from: a */
        Object mo24438a();

        /* JADX INFO: renamed from: b */
        boolean mo24439b(Object obj);

        /* JADX INFO: renamed from: c */
        void mo24440c(Object[] objArr, int i3);
    }

    /* JADX INFO: loaded from: classes.dex */
    static class SimplePool<T> implements Pool<T> {

        /* JADX INFO: renamed from: a */
        private final Object[] f31872a;

        /* JADX INFO: renamed from: b */
        private int f31873b;

        SimplePool(int i3) {
            if (i3 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f31872a = new Object[i3];
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        /* JADX INFO: renamed from: a */
        public Object mo24438a() {
            int i3 = this.f31873b;
            if (i3 <= 0) {
                return null;
            }
            int i4 = i3 - 1;
            Object[] objArr = this.f31872a;
            Object obj = objArr[i4];
            objArr[i4] = null;
            this.f31873b = i3 - 1;
            return obj;
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        /* JADX INFO: renamed from: b */
        public boolean mo24439b(Object obj) {
            int i3 = this.f31873b;
            Object[] objArr = this.f31872a;
            if (i3 >= objArr.length) {
                return false;
            }
            objArr[i3] = obj;
            this.f31873b = i3 + 1;
            return true;
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        /* JADX INFO: renamed from: c */
        public void mo24440c(Object[] objArr, int i3) {
            if (i3 > objArr.length) {
                i3 = objArr.length;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                Object obj = objArr[i4];
                int i5 = this.f31873b;
                Object[] objArr2 = this.f31872a;
                if (i5 < objArr2.length) {
                    objArr2[i5] = obj;
                    this.f31873b = i5 + 1;
                }
            }
        }
    }
}
