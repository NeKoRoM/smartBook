package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class FrameInfo {

    /* JADX INFO: renamed from: a */
    public final int f80461a;

    /* JADX INFO: renamed from: b */
    public final int f80462b;

    /* JADX INFO: renamed from: c */
    public final float f80463c;

    /* JADX INFO: renamed from: d */
    public final long f80464d;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f80465a;

        /* JADX INFO: renamed from: b */
        private int f80466b;

        /* JADX INFO: renamed from: c */
        private float f80467c = 1.0f;

        /* JADX INFO: renamed from: d */
        private long f80468d;

        public Builder(int i3, int i4) {
            this.f80465a = i3;
            this.f80466b = i4;
        }

        /* JADX INFO: renamed from: a */
        public FrameInfo m73684a() {
            return new FrameInfo(this.f80465a, this.f80466b, this.f80467c, this.f80468d);
        }

        /* JADX INFO: renamed from: b */
        public Builder m73685b(float f3) {
            this.f80467c = f3;
            return this;
        }
    }

    private FrameInfo(int i3, int i4, float f3, long j3) {
        Assertions.m73583b(i3 > 0, "width must be positive, but is: " + i3);
        Assertions.m73583b(i4 > 0, "height must be positive, but is: " + i4);
        this.f80461a = i3;
        this.f80462b = i4;
        this.f80463c = f3;
        this.f80464d = j3;
    }
}
