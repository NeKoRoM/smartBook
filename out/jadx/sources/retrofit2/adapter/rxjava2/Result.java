package retrofit2.adapter.rxjava2;

import retrofit2.Response;

/* JADX INFO: loaded from: classes13.dex */
public final class Result<T> {

    /* JADX INFO: renamed from: a */
    private final Response f187807a;

    /* JADX INFO: renamed from: b */
    private final Throwable f187808b;

    private Result(Response response, Throwable th) {
        this.f187807a = response;
        this.f187808b = th;
    }

    /* JADX INFO: renamed from: a */
    public static Result m165566a(Throwable th) {
        if (th != null) {
            return new Result(null, th);
        }
        throw new NullPointerException("error == null");
    }

    /* JADX INFO: renamed from: b */
    public static Result m165567b(Response response) {
        if (response != null) {
            return new Result(response, null);
        }
        throw new NullPointerException("response == null");
    }
}
