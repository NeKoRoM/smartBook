package retrofit2;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
final class OkHttpCall<T> implements Call<T> {

    /* JADX INFO: renamed from: b */
    private final RequestFactory f187645b;

    /* JADX INFO: renamed from: c */
    private final Object f187646c;

    /* JADX INFO: renamed from: d */
    private final Object[] f187647d;

    /* JADX INFO: renamed from: f */
    private final okhttp3.Call.Factory f187648f;

    /* JADX INFO: renamed from: g */
    private final Converter f187649g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f187650h;

    /* JADX INFO: renamed from: i */
    private okhttp3.Call f187651i;

    /* JADX INFO: renamed from: j */
    private Throwable f187652j;

    /* JADX INFO: renamed from: k */
    private boolean f187653k;

    /* JADX INFO: loaded from: classes12.dex */
    static final class ExceptionCatchingResponseBody extends ResponseBody {

        /* JADX INFO: renamed from: b */
        private final ResponseBody f187656b;

        /* JADX INFO: renamed from: c */
        private final BufferedSource f187657c;

        /* JADX INFO: renamed from: d */
        IOException f187658d;

        ExceptionCatchingResponseBody(ResponseBody responseBody) {
            this.f187656b = responseBody;
            this.f187657c = Okio.buffer(new ForwardingSource(responseBody.getBodySource()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer buffer, long j3) throws IOException {
                    try {
                        return super.read(buffer, j3);
                    } catch (IOException e3) {
                        ExceptionCatchingResponseBody.this.f187658d = e3;
                        throw e3;
                    }
                }
            });
        }

        /* JADX INFO: renamed from: a */
        void m165475a() throws IOException {
            IOException iOException = this.f187658d;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f187656b.close();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.f187656b.getContentLength();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            return this.f187656b.get$contentType();
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public BufferedSource getBodySource() {
            return this.f187657c;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class NoContentResponseBody extends ResponseBody {

        /* JADX INFO: renamed from: b */
        private final MediaType f187660b;

        /* JADX INFO: renamed from: c */
        private final long f187661c;

        NoContentResponseBody(MediaType mediaType, long j3) {
            this.f187660b = mediaType;
            this.f187661c = j3;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            return this.f187661c;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            return this.f187660b;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public BufferedSource getBodySource() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    OkHttpCall(RequestFactory requestFactory, Object obj, Object[] objArr, okhttp3.Call.Factory factory, Converter converter) {
        this.f187645b = requestFactory;
        this.f187646c = obj;
        this.f187647d = objArr;
        this.f187648f = factory;
        this.f187649g = converter;
    }

    /* JADX INFO: renamed from: b */
    private okhttp3.Call m165470b() {
        okhttp3.Call callNewCall = this.f187648f.newCall(this.f187645b.m165504a(this.f187646c, this.f187647d));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    /* JADX INFO: renamed from: c */
    private okhttp3.Call m165471c() throws IOException {
        okhttp3.Call call = this.f187651i;
        if (call != null) {
            return call;
        }
        Throwable th = this.f187652j;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.Call callM165470b = m165470b();
            this.f187651i = callM165470b;
            return callM165470b;
        } catch (IOException | Error | RuntimeException e3) {
            Utils.m165562t(e3);
            this.f187652j = e3;
            throw e3;
        }
    }

    @Override // retrofit2.Call
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OkHttpCall clone() {
        return new OkHttpCall(this.f187645b, this.f187646c, this.f187647d, this.f187648f, this.f187649g);
    }

    @Override // retrofit2.Call
    public void cancel() {
        okhttp3.Call call;
        this.f187650h = true;
        synchronized (this) {
            call = this.f187651i;
        }
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    Response m165473d(okhttp3.Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        okhttp3.Response responseBuild = response.newBuilder().body(new NoContentResponseBody(responseBodyBody.get$contentType(), responseBodyBody.getContentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return Response.m165515c(Utils.m165543a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return Response.m165517i(null, responseBuild);
        }
        ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(responseBodyBody);
        try {
            return Response.m165517i(this.f187649g.convert(exceptionCatchingResponseBody), responseBuild);
        } catch (RuntimeException e3) {
            exceptionCatchingResponseBody.m165475a();
            throw e3;
        }
    }

    @Override // retrofit2.Call
    public Response execute() {
        okhttp3.Call callM165471c;
        synchronized (this) {
            if (this.f187653k) {
                throw new IllegalStateException("Already executed.");
            }
            this.f187653k = true;
            callM165471c = m165471c();
        }
        if (this.f187650h) {
            callM165471c.cancel();
        }
        return m165473d(FirebasePerfOkHttpClient.execute(callM165471c));
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        boolean z2 = true;
        if (this.f187650h) {
            return true;
        }
        synchronized (this) {
            try {
                okhttp3.Call call = this.f187651i;
                if (call == null || !call.getCanceled()) {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    @Override // retrofit2.Call
    /* JADX INFO: renamed from: k */
    public void mo165438k(final Callback callback) {
        okhttp3.Call call;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            try {
                if (this.f187653k) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f187653k = true;
                call = this.f187651i;
                th = this.f187652j;
                if (call == null && th == null) {
                    try {
                        okhttp3.Call callM165470b = m165470b();
                        this.f187651i = callM165470b;
                        call = callM165470b;
                    } catch (Throwable th2) {
                        th = th2;
                        Utils.m165562t(th);
                        this.f187652j = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            callback.mo165444a(this, th);
            return;
        }
        if (this.f187650h) {
            call.cancel();
        }
        FirebasePerfOkHttpClient.enqueue(call, new okhttp3.Callback() { // from class: retrofit2.OkHttpCall.1
            /* JADX INFO: renamed from: a */
            private void m165474a(Throwable th4) {
                try {
                    callback.mo165444a(OkHttpCall.this, th4);
                } catch (Throwable th5) {
                    Utils.m165562t(th5);
                    th5.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onFailure(okhttp3.Call call2, IOException iOException) {
                m165474a(iOException);
            }

            @Override // okhttp3.Callback
            public void onResponse(okhttp3.Call call2, okhttp3.Response response) {
                try {
                    try {
                        callback.mo165445b(OkHttpCall.this, OkHttpCall.this.m165473d(response));
                    } catch (Throwable th4) {
                        Utils.m165562t(th4);
                        th4.printStackTrace();
                    }
                } catch (Throwable th5) {
                    Utils.m165562t(th5);
                    m165474a(th5);
                }
            }
        });
    }

    @Override // retrofit2.Call
    public synchronized Request request() {
        try {
        } catch (IOException e3) {
            throw new RuntimeException("Unable to create request.", e3);
        }
        return m165471c().request();
    }
}
