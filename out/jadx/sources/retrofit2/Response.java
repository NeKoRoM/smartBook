package retrofit2;

import java.util.Objects;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes13.dex */
public final class Response<T> {

    /* JADX INFO: renamed from: a */
    private final okhttp3.Response f187766a;

    /* JADX INFO: renamed from: b */
    private final Object f187767b;

    /* JADX INFO: renamed from: c */
    private final ResponseBody f187768c;

    private Response(okhttp3.Response response, Object obj, ResponseBody responseBody) {
        this.f187766a = response;
        this.f187767b = obj;
        this.f187768c = responseBody;
    }

    /* JADX INFO: renamed from: c */
    public static Response m165515c(ResponseBody responseBody, okhttp3.Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new Response(response, null, responseBody);
    }

    /* JADX INFO: renamed from: h */
    public static Response m165516h(Object obj) {
        return m165517i(obj, new okhttp3.Response.Builder().code(200).message("OK").protocol(Protocol.HTTP_1_1).request(new Request.Builder().url("http://localhost/").build()).build());
    }

    /* JADX INFO: renamed from: i */
    public static Response m165517i(Object obj, okhttp3.Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new Response(response, obj, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* JADX INFO: renamed from: a */
    public Object m165518a() {
        return this.f187767b;
    }

    /* JADX INFO: renamed from: b */
    public int m165519b() {
        return this.f187766a.code();
    }

    /* JADX INFO: renamed from: d */
    public ResponseBody m165520d() {
        return this.f187768c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m165521e() {
        return this.f187766a.isSuccessful();
    }

    /* JADX INFO: renamed from: f */
    public String m165522f() {
        return this.f187766a.message();
    }

    /* JADX INFO: renamed from: g */
    public okhttp3.Response m165523g() {
        return this.f187766a;
    }

    public String toString() {
        return this.f187766a.toString();
    }
}
