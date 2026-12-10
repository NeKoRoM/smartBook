package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes13.dex */
class RtlSpacingHelper {

    /* JADX INFO: renamed from: a */
    private int f3344a = 0;

    /* JADX INFO: renamed from: b */
    private int f3345b = 0;

    /* JADX INFO: renamed from: c */
    private int f3346c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    private int f3347d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e */
    private int f3348e = 0;

    /* JADX INFO: renamed from: f */
    private int f3349f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f3350g = false;

    /* JADX INFO: renamed from: h */
    private boolean f3351h = false;

    RtlSpacingHelper() {
    }

    /* JADX INFO: renamed from: a */
    public int m1704a() {
        return this.f3350g ? this.f3344a : this.f3345b;
    }

    /* JADX INFO: renamed from: b */
    public int m1705b() {
        return this.f3344a;
    }

    /* JADX INFO: renamed from: c */
    public int m1706c() {
        return this.f3345b;
    }

    /* JADX INFO: renamed from: d */
    public int m1707d() {
        return this.f3350g ? this.f3345b : this.f3344a;
    }

    /* JADX INFO: renamed from: e */
    public void m1708e(int i3, int i4) {
        this.f3351h = false;
        if (i3 != Integer.MIN_VALUE) {
            this.f3348e = i3;
            this.f3344a = i3;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f3349f = i4;
            this.f3345b = i4;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m1709f(boolean z2) {
        if (z2 == this.f3350g) {
            return;
        }
        this.f3350g = z2;
        if (!this.f3351h) {
            this.f3344a = this.f3348e;
            this.f3345b = this.f3349f;
            return;
        }
        if (z2) {
            int i3 = this.f3347d;
            if (i3 == Integer.MIN_VALUE) {
                i3 = this.f3348e;
            }
            this.f3344a = i3;
            int i4 = this.f3346c;
            if (i4 == Integer.MIN_VALUE) {
                i4 = this.f3349f;
            }
            this.f3345b = i4;
            return;
        }
        int i5 = this.f3346c;
        if (i5 == Integer.MIN_VALUE) {
            i5 = this.f3348e;
        }
        this.f3344a = i5;
        int i6 = this.f3347d;
        if (i6 == Integer.MIN_VALUE) {
            i6 = this.f3349f;
        }
        this.f3345b = i6;
    }

    /* JADX INFO: renamed from: g */
    public void m1710g(int i3, int i4) {
        this.f3346c = i3;
        this.f3347d = i4;
        this.f3351h = true;
        if (this.f3350g) {
            if (i4 != Integer.MIN_VALUE) {
                this.f3344a = i4;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f3345b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f3344a = i3;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f3345b = i4;
        }
    }
}
