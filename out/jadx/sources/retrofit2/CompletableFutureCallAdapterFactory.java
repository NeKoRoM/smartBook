package retrofit2;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
@IgnoreJRERequirement
final class CompletableFutureCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: loaded from: classes7.dex */
    @IgnoreJRERequirement
    private static final class BodyCallAdapter<R> implements CallAdapter<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a */
        private final Type f187603a;

        /* JADX INFO: loaded from: classes13.dex */
        @IgnoreJRERequirement
        private class BodyCallback implements Callback<R> {

            /* JADX INFO: renamed from: b */
            private final CompletableFuture f187604b;

            public BodyCallback(CompletableFuture completableFuture) {
                this.f187604b = completableFuture;
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public void mo165444a(Call call, Throwable th) {
                this.f187604b.completeExceptionally(th);
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public void mo165445b(Call call, Response response) {
                if (response.m165521e()) {
                    this.f187604b.complete(response.m165518a());
                } else {
                    this.f187604b.completeExceptionally(new HttpException(response));
                }
            }
        }

        BodyCallAdapter(Type type) {
            this.f187603a = type;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: a */
        public Type mo165439a() {
            return this.f187603a;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture mo165440b(Call call) {
            CallCancelCompletableFuture callCancelCompletableFuture = new CallCancelCompletableFuture(call);
            call.mo165438k(new BodyCallback(callCancelCompletableFuture));
            return callCancelCompletableFuture;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @IgnoreJRERequirement
    private static final class CallCancelCompletableFuture<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: b */
        private final Call f187606b;

        CallCancelCompletableFuture(Call call) {
            this.f187606b = call;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z2) {
            if (z2) {
                this.f187606b.cancel();
            }
            return super.cancel(z2);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @IgnoreJRERequirement
    private static final class ResponseCallAdapter<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {

        /* JADX INFO: renamed from: a */
        private final Type f187607a;

        /* JADX INFO: loaded from: classes6.dex */
        @IgnoreJRERequirement
        private class ResponseCallback implements Callback<R> {

            /* JADX INFO: renamed from: b */
            private final CompletableFuture f187608b;

            public ResponseCallback(CompletableFuture completableFuture) {
                this.f187608b = completableFuture;
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public void mo165444a(Call call, Throwable th) {
                this.f187608b.completeExceptionally(th);
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public void mo165445b(Call call, Response response) {
                this.f187608b.complete(response);
            }
        }

        ResponseCallAdapter(Type type) {
            this.f187607a = type;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: a */
        public Type mo165439a() {
            return this.f187607a;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture mo165440b(Call call) {
            CallCancelCompletableFuture callCancelCompletableFuture = new CallCancelCompletableFuture(call);
            call.mo165438k(new ResponseCallback(callCancelCompletableFuture));
            return callCancelCompletableFuture;
        }
    }

    CompletableFutureCallAdapterFactory() {
    }

    @Override // retrofit2.CallAdapter.Factory
    /* JADX INFO: renamed from: a */
    public CallAdapter mo165443a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (CallAdapter.Factory.m165442c(type) != AbstractC26060a.m165564a()) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeM165441b = CallAdapter.Factory.m165441b(0, (ParameterizedType) type);
        if (CallAdapter.Factory.m165442c(typeM165441b) != Response.class) {
            return new BodyCallAdapter(typeM165441b);
        }
        if (typeM165441b instanceof ParameterizedType) {
            return new ResponseCallAdapter(CallAdapter.Factory.m165441b(0, (ParameterizedType) typeM165441b));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
