package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes12.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {

    /* JADX INFO: renamed from: b */
    final ListUpdateCallback f46468b;

    /* JADX INFO: renamed from: c */
    int f46469c = 0;

    /* JADX INFO: renamed from: d */
    int f46470d = -1;

    /* JADX INFO: renamed from: f */
    int f46471f = -1;

    /* JADX INFO: renamed from: g */
    Object f46472g = null;

    public BatchingListUpdateCallback(ListUpdateCallback listUpdateCallback) {
        this.f46468b = listUpdateCallback;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: a */
    public void mo39580a(int i3, int i4, Object obj) {
        int i5;
        if (this.f46469c == 3) {
            int i6 = this.f46470d;
            int i7 = this.f46471f;
            if (i3 <= i6 + i7 && (i5 = i3 + i4) >= i6 && this.f46472g == obj) {
                this.f46470d = Math.min(i3, i6);
                this.f46471f = Math.max(i7 + i6, i5) - this.f46470d;
                return;
            }
        }
        m39625e();
        this.f46470d = i3;
        this.f46471f = i4;
        this.f46472g = obj;
        this.f46469c = 3;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: b */
    public void mo39581b(int i3, int i4) {
        int i5;
        if (this.f46469c == 1 && i3 >= (i5 = this.f46470d)) {
            int i6 = this.f46471f;
            if (i3 <= i5 + i6) {
                this.f46471f = i6 + i4;
                this.f46470d = Math.min(i3, i5);
                return;
            }
        }
        m39625e();
        this.f46470d = i3;
        this.f46471f = i4;
        this.f46469c = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: c */
    public void mo39582c(int i3, int i4) {
        int i5;
        if (this.f46469c == 2 && (i5 = this.f46470d) >= i3 && i5 <= i3 + i4) {
            this.f46471f += i4;
            this.f46470d = i3;
        } else {
            m39625e();
            this.f46470d = i3;
            this.f46471f = i4;
            this.f46469c = 2;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    /* JADX INFO: renamed from: d */
    public void mo39583d(int i3, int i4) {
        m39625e();
        this.f46468b.mo39583d(i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public void m39625e() {
        int i3 = this.f46469c;
        if (i3 == 0) {
            return;
        }
        if (i3 == 1) {
            this.f46468b.mo39581b(this.f46470d, this.f46471f);
        } else if (i3 == 2) {
            this.f46468b.mo39582c(this.f46470d, this.f46471f);
        } else if (i3 == 3) {
            this.f46468b.mo39580a(this.f46470d, this.f46471f, this.f46472g);
        }
        this.f46472g = null;
        this.f46469c = 0;
    }
}
