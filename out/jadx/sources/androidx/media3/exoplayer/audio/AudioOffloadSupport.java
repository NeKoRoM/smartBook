package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class AudioOffloadSupport {

    /* JADX INFO: renamed from: d */
    public static final AudioOffloadSupport f41205d = new Builder().m34550d();

    /* JADX INFO: renamed from: a */
    public final boolean f41206a;

    /* JADX INFO: renamed from: b */
    public final boolean f41207b;

    /* JADX INFO: renamed from: c */
    public final boolean f41208c;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f41209a;

        /* JADX INFO: renamed from: b */
        private boolean f41210b;

        /* JADX INFO: renamed from: c */
        private boolean f41211c;

        /* JADX INFO: renamed from: d */
        public AudioOffloadSupport m34550d() {
            if (this.f41209a || !(this.f41210b || this.f41211c)) {
                return new AudioOffloadSupport(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        /* JADX INFO: renamed from: e */
        public Builder m34551e(boolean z2) {
            this.f41209a = z2;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m34552f(boolean z2) {
            this.f41210b = z2;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m34553g(boolean z2) {
            this.f41211c = z2;
            return this;
        }
    }

    private AudioOffloadSupport(Builder builder) {
        this.f41206a = builder.f41209a;
        this.f41207b = builder.f41210b;
        this.f41208c = builder.f41211c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioOffloadSupport.class != obj.getClass()) {
            return false;
        }
        AudioOffloadSupport audioOffloadSupport = (AudioOffloadSupport) obj;
        return this.f41206a == audioOffloadSupport.f41206a && this.f41207b == audioOffloadSupport.f41207b && this.f41208c == audioOffloadSupport.f41208c;
    }

    public int hashCode() {
        return ((this.f41206a ? 1 : 0) << 2) + ((this.f41207b ? 1 : 0) << 1) + (this.f41208c ? 1 : 0);
    }
}
