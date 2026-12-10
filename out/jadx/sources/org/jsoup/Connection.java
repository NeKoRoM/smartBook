package org.jsoup;

/* JADX INFO: loaded from: classes13.dex */
public interface Connection {

    /* JADX INFO: loaded from: classes10.dex */
    public interface Base<T extends Base<T>> {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface KeyVal {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Method {
        GET(false),
        POST(true),
        PUT(true),
        DELETE(true),
        PATCH(true),
        HEAD(false),
        OPTIONS(false),
        TRACE(false);


        /* JADX INFO: renamed from: b */
        private final boolean f186493b;

        Method(boolean z2) {
            this.f186493b = z2;
        }
    }

    public interface Request extends Base<Request> {
    }

    public interface Response extends Base<Response> {
    }
}
