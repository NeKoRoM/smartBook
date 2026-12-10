package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {

    /* JADX INFO: renamed from: a */
    private final RequestFactory f187622a;

    /* JADX INFO: renamed from: b */
    private final okhttp3.Call.Factory f187623b;

    /* JADX INFO: renamed from: c */
    private final Converter f187624c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d */
        private final CallAdapter f187625d;

        CallAdapted(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter converter, CallAdapter callAdapter) {
            super(requestFactory, factory, converter);
            this.f187625d = callAdapter;
        }

        @Override // retrofit2.HttpServiceMethod
        /* JADX INFO: renamed from: c */
        protected Object mo165462c(Call call, Object[] objArr) {
            return this.f187625d.mo165440b(call);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        private final CallAdapter f187626d;

        /* JADX INFO: renamed from: e */
        private final boolean f187627e;

        /* JADX INFO: renamed from: f */
        private final boolean f187628f;

        SuspendForBody(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter converter, CallAdapter callAdapter, boolean z2, boolean z3) {
            super(requestFactory, factory, converter);
            this.f187626d = callAdapter;
            this.f187627e = z2;
            this.f187628f = z3;
        }

        @Override // retrofit2.HttpServiceMethod
        /* JADX INFO: renamed from: c */
        protected Object mo165462c(Call call, Object[] objArr) {
            Call call2 = (Call) this.f187626d.mo165440b(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                if (this.f187628f) {
                    return KotlinExtensions.m165468d(call2, continuation);
                }
                return this.f187627e ? KotlinExtensions.m165466b(call2, continuation) : KotlinExtensions.m165465a(call2, continuation);
            } catch (LinkageError e3) {
                throw e3;
            } catch (ThreadDeath e4) {
                throw e4;
            } catch (VirtualMachineError e5) {
                throw e5;
            } catch (Throwable th) {
                return KotlinExtensions.m165469e(th, continuation);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {

        /* JADX INFO: renamed from: d */
        private final CallAdapter f187629d;

        SuspendForResponse(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter converter, CallAdapter callAdapter) {
            super(requestFactory, factory, converter);
            this.f187629d = callAdapter;
        }

        @Override // retrofit2.HttpServiceMethod
        /* JADX INFO: renamed from: c */
        protected Object mo165462c(Call call, Object[] objArr) {
            Call call2 = (Call) this.f187629d.mo165440b(call);
            Continuation continuation = (Continuation) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.m165467c(call2, continuation);
            } catch (Exception e3) {
                return KotlinExtensions.m165469e(e3, continuation);
            }
        }
    }

    HttpServiceMethod(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter converter) {
        this.f187622a = requestFactory;
        this.f187623b = factory;
        this.f187624c = converter;
    }

    /* JADX INFO: renamed from: d */
    private static CallAdapter m165458d(Retrofit retrofit, Method method, Type type, Annotation[] annotationArr) {
        try {
            return retrofit.m165525a(type, annotationArr);
        } catch (RuntimeException e3) {
            throw Utils.m165557o(method, e3, "Unable to create call adapter for %s", type);
        }
    }

    /* JADX INFO: renamed from: e */
    private static Converter m165459e(Retrofit retrofit, Method method, Type type) {
        try {
            return retrofit.m165532h(type, method.getAnnotations());
        } catch (RuntimeException e3) {
            throw Utils.m165557o(method, e3, "Unable to create converter for %s", type);
        }
    }

    /* JADX INFO: renamed from: f */
    static HttpServiceMethod m165460f(Retrofit retrofit, Method method, RequestFactory requestFactory) {
        Type genericReturnType;
        boolean z2;
        boolean z3;
        boolean zM165555m;
        boolean z4 = requestFactory.f187739l;
        Annotation[] annotations = method.getAnnotations();
        if (z4) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeM165548f = Utils.m165548f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.m165550h(typeM165548f) == Response.class && (typeM165548f instanceof ParameterizedType)) {
                typeM165548f = Utils.m165549g(0, (ParameterizedType) typeM165548f);
                zM165555m = false;
                z2 = true;
            } else {
                if (Utils.m165550h(typeM165548f) == Call.class) {
                    throw Utils.m165556n(method, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", Utils.m165549g(0, (ParameterizedType) typeM165548f));
                }
                zM165555m = Utils.m165555m(typeM165548f);
                z2 = false;
            }
            genericReturnType = new Utils.ParameterizedTypeImpl(null, Call.class, typeM165548f);
            annotations = SkipCallbackExecutorImpl.m165542a(annotations);
            z3 = zM165555m;
        } else {
            genericReturnType = method.getGenericReturnType();
            z2 = false;
            z3 = false;
        }
        CallAdapter callAdapterM165458d = m165458d(retrofit, method, genericReturnType, annotations);
        Type typeMo165439a = callAdapterM165458d.mo165439a();
        if (typeMo165439a == okhttp3.Response.class) {
            throw Utils.m165556n(method, "'" + Utils.m165550h(typeMo165439a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeMo165439a == Response.class) {
            throw Utils.m165556n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (requestFactory.f187731d.equals("HEAD") && !Void.class.equals(typeMo165439a) && !Utils.m165555m(typeMo165439a)) {
            throw Utils.m165556n(method, "HEAD method must use Void or Unit as response type.", new Object[0]);
        }
        Converter converterM165459e = m165459e(retrofit, method, typeMo165439a);
        okhttp3.Call.Factory factory = retrofit.f187770b;
        if (z4) {
            return z2 ? new SuspendForResponse(requestFactory, factory, converterM165459e, callAdapterM165458d) : new SuspendForBody(requestFactory, factory, converterM165459e, callAdapterM165458d, false, z3);
        }
        return new CallAdapted(requestFactory, factory, converterM165459e, callAdapterM165458d);
    }

    @Override // retrofit2.ServiceMethod
    /* JADX INFO: renamed from: a */
    final Object mo165461a(Object obj, Object[] objArr) {
        return mo165462c(new OkHttpCall(this.f187622a, obj, objArr, this.f187623b, this.f187624c), objArr);
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo165462c(Call call, Object[] objArr);
}
