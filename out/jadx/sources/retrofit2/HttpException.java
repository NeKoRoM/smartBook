package retrofit2;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class HttpException extends RuntimeException {

    /* JADX INFO: renamed from: b */
    private final int f187619b;

    /* JADX INFO: renamed from: c */
    private final String f187620c;

    /* JADX INFO: renamed from: d */
    private final transient Response f187621d;

    public HttpException(Response response) {
        super(m165454b(response));
        this.f187619b = response.m165519b();
        this.f187620c = response.m165522f();
        this.f187621d = response;
    }

    /* JADX INFO: renamed from: b */
    private static String m165454b(Response response) {
        Objects.requireNonNull(response, "response == null");
        return "HTTP " + response.m165519b() + " " + response.m165522f();
    }

    /* JADX INFO: renamed from: a */
    public int m165455a() {
        return this.f187619b;
    }

    /* JADX INFO: renamed from: c */
    public String m165456c() {
        return this.f187620c;
    }

    /* JADX INFO: renamed from: d */
    public Response m165457d() {
        return this.f187621d;
    }
}
