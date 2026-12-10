package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;

/* JADX INFO: loaded from: classes13.dex */
final class DefaultCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: a */
    private final Executor f187610a;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ExecutorCallbackCall<T> implements Call<T> {

        /* JADX INFO: renamed from: b */
        final Executor f187614b;

        /* JADX INFO: renamed from: c */
        final Call f187615c;

        /* JADX INFO: renamed from: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1 */
        /* JADX INFO: loaded from: classes2.dex */
        class C260541 implements Callback<T> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Callback f187616b;

            C260541(Callback callback) {
                this.f187616b = callback;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: e */
            public /* synthetic */ void m165451e(Callback callback, Throwable th) {
                callback.mo165444a(ExecutorCallbackCall.this, th);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: f */
            public /* synthetic */ void m165452f(Callback callback, Response response) {
                if (ExecutorCallbackCall.this.f187615c.isCanceled()) {
                    callback.mo165444a(ExecutorCallbackCall.this, new IOException("Canceled"));
                } else {
                    callback.mo165445b(ExecutorCallbackCall.this, response);
                }
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public void mo165444a(Call call, final Throwable th) {
                Executor executor = ExecutorCallbackCall.this.f187614b;
                final Callback callback = this.f187616b;
                executor.execute(new Runnable() { // from class: retrofit2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f187825b.m165451e(callback, th);
                    }
                });
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public void mo165445b(Call call, final Response response) {
                Executor executor = ExecutorCallbackCall.this.f187614b;
                final Callback callback = this.f187616b;
                executor.execute(new Runnable() { // from class: retrofit2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f187822b.m165452f(callback, response);
                    }
                });
            }
        }

        ExecutorCallbackCall(Executor executor, Call call) {
            this.f187614b = executor;
            this.f187615c = call;
        }

        @Override // retrofit2.Call
        public void cancel() {
            this.f187615c.cancel();
        }

        @Override // retrofit2.Call
        public Call clone() {
            return new ExecutorCallbackCall(this.f187614b, this.f187615c.clone());
        }

        @Override // retrofit2.Call
        public Response execute() {
            return this.f187615c.execute();
        }

        @Override // retrofit2.Call
        public boolean isCanceled() {
            return this.f187615c.isCanceled();
        }

        @Override // retrofit2.Call
        /* JADX INFO: renamed from: k */
        public void mo165438k(Callback callback) {
            Objects.requireNonNull(callback, "callback == null");
            this.f187615c.mo165438k(new C260541(callback));
        }

        @Override // retrofit2.Call
        public Request request() {
            return this.f187615c.request();
        }
    }

    DefaultCallAdapterFactory(Executor executor) {
        this.f187610a = executor;
    }

    @Override // retrofit2.CallAdapter.Factory
    /* JADX INFO: renamed from: a */
    public CallAdapter mo165443a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (CallAdapter.Factory.m165442c(type) != Call.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        final Type typeM165549g = Utils.m165549g(0, (ParameterizedType) type);
        final Executor executor = Utils.m165554l(annotationArr, SkipCallbackExecutor.class) ? null : this.f187610a;
        return new CallAdapter<Object, Call<?>>() { // from class: retrofit2.DefaultCallAdapterFactory.1
            @Override // retrofit2.CallAdapter
            /* JADX INFO: renamed from: a */
            public Type mo165439a() {
                return typeM165549g;
            }

            @Override // retrofit2.CallAdapter
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Call mo165440b(Call call) {
                Executor executor2 = executor;
                return executor2 == null ? call : new ExecutorCallbackCall(executor2, call);
            }
        };
    }
}
