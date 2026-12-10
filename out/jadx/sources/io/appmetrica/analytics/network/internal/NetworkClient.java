package io.appmetrica.analytics.network.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.network.impl.C24679c;
import io.appmetrica.analytics.network.impl.C24680d;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkClient {

    /* JADX INFO: renamed from: a */
    private final Integer f166205a;

    /* JADX INFO: renamed from: b */
    private final Integer f166206b;

    /* JADX INFO: renamed from: c */
    private final SSLSocketFactory f166207c;

    /* JADX INFO: renamed from: d */
    private final Boolean f166208d;

    /* JADX INFO: renamed from: e */
    private final Boolean f166209e;

    /* JADX INFO: renamed from: f */
    private final int f166210f;

    /* JADX INFO: loaded from: classes6.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private Integer f166211a;

        /* JADX INFO: renamed from: b */
        private Integer f166212b;

        /* JADX INFO: renamed from: c */
        private SSLSocketFactory f166213c;

        /* JADX INFO: renamed from: d */
        private Boolean f166214d;

        /* JADX INFO: renamed from: e */
        private Boolean f166215e;

        /* JADX INFO: renamed from: f */
        private Integer f166216f;

        @NonNull
        public NetworkClient build() {
            return new NetworkClient(this.f166211a, this.f166212b, this.f166213c, this.f166214d, this.f166215e, this.f166216f, 0);
        }

        @NonNull
        public Builder withConnectTimeout(int i3) {
            this.f166211a = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withInstanceFollowRedirects(boolean z2) {
            this.f166215e = Boolean.valueOf(z2);
            return this;
        }

        @NonNull
        public Builder withMaxResponseSize(int i3) {
            this.f166216f = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withReadTimeout(int i3) {
            this.f166212b = Integer.valueOf(i3);
            return this;
        }

        @NonNull
        public Builder withSslSocketFactory(@Nullable SSLSocketFactory sSLSocketFactory) {
            this.f166213c = sSLSocketFactory;
            return this;
        }

        @NonNull
        public Builder withUseCaches(boolean z2) {
            this.f166214d = Boolean.valueOf(z2);
            return this;
        }
    }

    private NetworkClient(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, Integer num3) {
        this.f166205a = num;
        this.f166206b = num2;
        this.f166207c = sSLSocketFactory;
        this.f166208d = bool;
        this.f166209e = bool2;
        this.f166210f = num3 == null ? Integer.MAX_VALUE : num3.intValue();
    }

    /* synthetic */ NetworkClient(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, Integer num3, int i3) {
        this(num, num2, sSLSocketFactory, bool, bool2, num3);
    }

    @Nullable
    public Integer getConnectTimeout() {
        return this.f166205a;
    }

    @Nullable
    public Boolean getInstanceFollowRedirects() {
        return this.f166209e;
    }

    public int getMaxResponseSize() {
        return this.f166210f;
    }

    @Nullable
    public Integer getReadTimeout() {
        return this.f166206b;
    }

    @Nullable
    public SSLSocketFactory getSslSocketFactory() {
        return this.f166207c;
    }

    @Nullable
    public Boolean getUseCaches() {
        return this.f166208d;
    }

    @NonNull
    public Call newCall(@NonNull Request request) {
        return new C24679c(this, request, new C24680d());
    }

    public String toString() {
        return "NetworkClient{connectTimeout=" + this.f166205a + ", readTimeout=" + this.f166206b + ", sslSocketFactory=" + this.f166207c + ", useCaches=" + this.f166208d + ", instanceFollowRedirects=" + this.f166209e + ", maxResponseSize=" + this.f166210f + '}';
    }
}
