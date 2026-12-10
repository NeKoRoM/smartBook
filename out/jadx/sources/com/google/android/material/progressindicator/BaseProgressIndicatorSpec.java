package com.google.android.material.progressindicator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseProgressIndicatorSpec {

    /* JADX INFO: renamed from: a */
    public int f83986a;

    /* JADX INFO: renamed from: b */
    public int f83987b;

    /* JADX INFO: renamed from: c */
    public int[] f83988c;

    /* JADX INFO: renamed from: d */
    public int f83989d;

    /* JADX INFO: renamed from: e */
    public int f83990e;

    /* JADX INFO: renamed from: f */
    public int f83991f;

    /* JADX INFO: renamed from: g */
    public int f83992g;

    /* JADX INFO: renamed from: a */
    public boolean m77229a() {
        return this.f83991f != 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m77230b() {
        return this.f83990e != 0;
    }

    /* JADX INFO: renamed from: c */
    void mo77231c() {
        if (this.f83992g < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
