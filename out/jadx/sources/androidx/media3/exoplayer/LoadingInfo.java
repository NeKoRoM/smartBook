package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Objects;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class LoadingInfo {

    /* JADX INFO: renamed from: a */
    public final long f40670a;

    /* JADX INFO: renamed from: b */
    public final float f40671b;

    /* JADX INFO: renamed from: c */
    public final long f40672c;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private long f40673a;

        /* JADX INFO: renamed from: b */
        private float f40674b;

        /* JADX INFO: renamed from: c */
        private long f40675c;

        public Builder() {
            this.f40673a = C16907C.TIME_UNSET;
            this.f40674b = -3.4028235E38f;
            this.f40675c = C16907C.TIME_UNSET;
        }

        private Builder(LoadingInfo loadingInfo) {
            this.f40673a = loadingInfo.f40670a;
            this.f40674b = loadingInfo.f40671b;
            this.f40675c = loadingInfo.f40672c;
        }

        /* JADX INFO: renamed from: d */
        public LoadingInfo m33837d() {
            return new LoadingInfo(this);
        }

        /* JADX INFO: renamed from: e */
        public Builder m33838e(long j3) {
            Assertions.m32640a(j3 >= 0 || j3 == C16907C.TIME_UNSET);
            this.f40675c = j3;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m33839f(long j3) {
            this.f40673a = j3;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m33840g(float f3) {
            Assertions.m32640a(f3 > 0.0f || f3 == -3.4028235E38f);
            this.f40674b = f3;
            return this;
        }
    }

    private LoadingInfo(Builder builder) {
        this.f40670a = builder.f40673a;
        this.f40671b = builder.f40674b;
        this.f40672c = builder.f40675c;
    }

    /* JADX INFO: renamed from: a */
    public Builder m33832a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public boolean m33833b(long j3) {
        long j4 = this.f40672c;
        return (j4 == C16907C.TIME_UNSET || j3 == C16907C.TIME_UNSET || j4 < j3) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadingInfo)) {
            return false;
        }
        LoadingInfo loadingInfo = (LoadingInfo) obj;
        return this.f40670a == loadingInfo.f40670a && this.f40671b == loadingInfo.f40671b && this.f40672c == loadingInfo.f40672c;
    }

    public int hashCode() {
        return Objects.m79273b(Long.valueOf(this.f40670a), Float.valueOf(this.f40671b), Long.valueOf(this.f40672c));
    }
}
