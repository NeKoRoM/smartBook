package androidx.media3.common;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public class FrameInfo {

    /* JADX INFO: renamed from: a */
    public final int f38996a;

    /* JADX INFO: renamed from: b */
    public final int f38997b;

    /* JADX INFO: renamed from: c */
    public final float f38998c;

    /* JADX INFO: renamed from: d */
    public final long f38999d;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f39000a;

        /* JADX INFO: renamed from: b */
        private int f39001b;

        /* JADX INFO: renamed from: c */
        private float f39002c = 1.0f;

        /* JADX INFO: renamed from: d */
        private long f39003d;

        public Builder(int i3, int i4) {
            this.f39000a = i3;
            this.f39001b = i4;
        }

        /* JADX INFO: renamed from: a */
        public FrameInfo m31920a() {
            return new FrameInfo(this.f39000a, this.f39001b, this.f39002c, this.f39003d);
        }

        /* JADX INFO: renamed from: b */
        public Builder m31921b(float f3) {
            this.f39002c = f3;
            return this;
        }
    }

    private FrameInfo(int i3, int i4, float f3, long j3) {
        Assertions.m32641b(i3 > 0, "width must be positive, but is: " + i3);
        Assertions.m32641b(i4 > 0, "height must be positive, but is: " + i4);
        this.f38996a = i3;
        this.f38997b = i4;
        this.f38998c = f3;
        this.f38999d = j3;
    }
}
