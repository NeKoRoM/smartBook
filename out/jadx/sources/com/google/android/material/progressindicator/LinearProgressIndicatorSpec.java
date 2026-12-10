package com.google.android.material.progressindicator;

/* JADX INFO: loaded from: classes2.dex */
public final class LinearProgressIndicatorSpec extends BaseProgressIndicatorSpec {

    /* JADX INFO: renamed from: h */
    public int f84077h;

    /* JADX INFO: renamed from: i */
    public int f84078i;

    /* JADX INFO: renamed from: j */
    boolean f84079j;

    /* JADX INFO: renamed from: k */
    public int f84080k;

    @Override // com.google.android.material.progressindicator.BaseProgressIndicatorSpec
    /* JADX INFO: renamed from: c */
    void mo77231c() {
        super.mo77231c();
        if (this.f84080k < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f84077h == 0) {
            if (this.f83987b > 0 && this.f83992g == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.f83988c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
