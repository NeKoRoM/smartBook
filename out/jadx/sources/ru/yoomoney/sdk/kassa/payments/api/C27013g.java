package ru.yoomoney.sdk.kassa.payments.api;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Request;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import ru.yoomoney.sdk.kassa.payments.api.failures.InterfaceC27011a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.g */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C27013g extends CallAdapter.Factory {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27011a f191767a;

    /* JADX INFO: renamed from: b */
    public Boolean f191768b;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.g$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a implements ParameterizedType {

        /* JADX INFO: renamed from: b */
        public final Type f191769b;

        public a(Type dataType) {
            Intrinsics.m151744j(dataType, "dataType");
            this.f191769b = dataType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return new Type[]{this.f191769b};
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return Call.class;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.g$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class b implements Call<Result<?>> {

        /* JADX INFO: renamed from: b */
        public final Call f191770b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC27011a f191771c;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.g$b$a */
        /* JADX INFO: loaded from: classes10.dex */
        public static final class a implements Callback<Object> {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Callback f191772b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ b f191773c;

            public a(Callback callback, b bVar) {
                this.f191772b = callback;
                this.f191773c = bVar;
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: a */
            public final void mo165444a(Call call, Throwable t2) {
                Intrinsics.m151744j(call, "call");
                Intrinsics.m151744j(t2, "t");
                Callback callback = this.f191772b;
                b bVar = this.f191773c;
                Result.Companion companion = Result.INSTANCE;
                callback.mo165445b(bVar, Response.m165516h(Result.m150684a(Result.m150685b(ResultKt.m150694a(t2)))));
            }

            @Override // retrofit2.Callback
            /* JADX INFO: renamed from: b */
            public final void mo165445b(Call call, Response response) {
                Intrinsics.m151744j(call, "call");
                Intrinsics.m151744j(response, "response");
                if (response.m165521e()) {
                    this.f191772b.mo165445b(this.f191773c, Response.m165516h(Result.m150684a(Result.m150685b(response.m165518a()))));
                    return;
                }
                Exception excMo166915a = this.f191773c.f191771c.mo166915a(response);
                Callback callback = this.f191772b;
                b bVar = this.f191773c;
                Result.Companion companion = Result.INSTANCE;
                callback.mo165445b(bVar, Response.m165516h(Result.m150684a(Result.m150685b(ResultKt.m150694a(excMo166915a)))));
            }
        }

        public b(Call delegate, InterfaceC27011a apiErrorMapper) {
            Intrinsics.m151744j(delegate, "delegate");
            Intrinsics.m151744j(apiErrorMapper, "apiErrorMapper");
            this.f191770b = delegate;
            this.f191771c = apiErrorMapper;
        }

        @Override // retrofit2.Call
        public final void cancel() {
            this.f191770b.cancel();
        }

        @Override // retrofit2.Call
        public final Call clone() {
            return new b(this.f191770b, this.f191771c);
        }

        @Override // retrofit2.Call
        public final Response execute() {
            throw new UnsupportedOperationException("Suspend function should not be blocking.");
        }

        @Override // retrofit2.Call
        public final boolean isCanceled() {
            return this.f191770b.isCanceled();
        }

        @Override // retrofit2.Call
        /* JADX INFO: renamed from: k */
        public final void mo165438k(Callback callback) {
            Intrinsics.m151744j(callback, "callback");
            this.f191770b.mo165438k(new a(callback, this));
        }

        @Override // retrofit2.Call
        public final Request request() {
            Request request = this.f191770b.request();
            Intrinsics.m151743i(request, "delegate.request()");
            return request;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.api.g$c */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class c implements CallAdapter<Object, Call<Result<?>>> {

        /* JADX INFO: renamed from: a */
        public final CallAdapter f191774a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC27011a f191775b;

        public c(CallAdapter delegate, InterfaceC27011a apiErrorMapper) {
            Intrinsics.m151744j(delegate, "delegate");
            Intrinsics.m151744j(apiErrorMapper, "apiErrorMapper");
            this.f191774a = delegate;
            this.f191775b = apiErrorMapper;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: a */
        public final Type mo165439a() {
            Type typeMo165439a = this.f191774a.mo165439a();
            Intrinsics.m151743i(typeMo165439a, "delegate.responseType()");
            return typeMo165439a;
        }

        @Override // retrofit2.CallAdapter
        /* JADX INFO: renamed from: b */
        public final Object mo165440b(Call call) {
            Intrinsics.m151744j(call, "call");
            return new b(call, this.f191775b);
        }
    }

    public C27013g(InterfaceC27011a apiErrorMapper) {
        Intrinsics.m151744j(apiErrorMapper, "apiErrorMapper");
        this.f191767a = apiErrorMapper;
    }

    @Override // retrofit2.CallAdapter.Factory
    /* JADX INFO: renamed from: a */
    public final CallAdapter mo165443a(Type returnType, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.m151744j(returnType, "returnType");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(retrofit, "retrofit");
        if (!Intrinsics.m151739e(CallAdapter.Factory.m165442c(returnType), Call.class) || !(returnType instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType aVar = (ParameterizedType) returnType;
        Type typeM165441b = CallAdapter.Factory.m165441b(0, aVar);
        Intrinsics.m151743i(typeM165441b, "getParameterUpperBound(0, returnType)");
        if (!Intrinsics.m151739e(CallAdapter.Factory.m165442c(typeM165441b), Result.class) || !(typeM165441b instanceof ParameterizedType)) {
            return null;
        }
        Type dataType = CallAdapter.Factory.m165441b(0, (ParameterizedType) typeM165441b);
        if (!m166924d(retrofit, typeM165441b)) {
            Intrinsics.m151743i(dataType, "dataType");
            aVar = new a(dataType);
        }
        CallAdapter callAdapterM165528d = retrofit.m165528d(this, aVar, annotations);
        Intrinsics.m151743i(callAdapterM165528d, "retrofit\n            .ne…elegateType, annotations)");
        return new c(callAdapterM165528d, this.f191767a);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m166924d(Retrofit retrofit, Type type) {
        Object objM150685b;
        if (Intrinsics.m151739e(this.f191768b, Boolean.TRUE)) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(retrofit.m165530f(null, type, new Annotation[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        boolean zM150691i = Result.m150691i(objM150685b);
        this.f191768b = Boolean.valueOf(zM150691i);
        return zM150691i;
    }
}
