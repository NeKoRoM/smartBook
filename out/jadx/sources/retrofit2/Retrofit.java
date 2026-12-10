package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes12.dex */
public final class Retrofit {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f187769a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    final okhttp3.Call.Factory f187770b;

    /* JADX INFO: renamed from: c */
    final HttpUrl f187771c;

    /* JADX INFO: renamed from: d */
    final List f187772d;

    /* JADX INFO: renamed from: e */
    final int f187773e;

    /* JADX INFO: renamed from: f */
    final List f187774f;

    /* JADX INFO: renamed from: g */
    final int f187775g;

    /* JADX INFO: renamed from: h */
    final Executor f187776h;

    /* JADX INFO: renamed from: i */
    final boolean f187777i;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private okhttp3.Call.Factory f187781a;

        /* JADX INFO: renamed from: b */
        private HttpUrl f187782b;

        /* JADX INFO: renamed from: c */
        private final List f187783c = new ArrayList();

        /* JADX INFO: renamed from: d */
        private final List f187784d = new ArrayList();

        /* JADX INFO: renamed from: e */
        private Executor f187785e;

        /* JADX INFO: renamed from: f */
        private boolean f187786f;

        /* JADX INFO: renamed from: a */
        public Builder m165534a(CallAdapter.Factory factory) {
            List list = this.f187784d;
            Objects.requireNonNull(factory, "factory == null");
            list.add(factory);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Builder m165535b(Converter.Factory factory) {
            List list = this.f187783c;
            Objects.requireNonNull(factory, "factory == null");
            list.add(factory);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m165536c(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return m165537d(HttpUrl.get(str));
        }

        /* JADX INFO: renamed from: d */
        public Builder m165537d(HttpUrl httpUrl) {
            Objects.requireNonNull(httpUrl, "baseUrl == null");
            List<String> listPathSegments = httpUrl.pathSegments();
            if ("".equals(listPathSegments.get(listPathSegments.size() - 1))) {
                this.f187782b = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        /* JADX INFO: renamed from: e */
        public Retrofit m165538e() {
            if (this.f187782b == null) {
                throw new IllegalStateException("Base URL required.");
            }
            okhttp3.Call.Factory okHttpClient = this.f187781a;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            okhttp3.Call.Factory factory = okHttpClient;
            Executor executor = this.f187785e;
            if (executor == null) {
                executor = Platform.f187710a;
            }
            Executor executor2 = executor;
            BuiltInFactories builtInFactories = Platform.f187712c;
            ArrayList arrayList = new ArrayList(this.f187784d);
            List listMo165436a = builtInFactories.mo165436a(executor2);
            arrayList.addAll(listMo165436a);
            List listMo165437b = builtInFactories.mo165437b();
            int size = listMo165437b.size();
            ArrayList arrayList2 = new ArrayList(this.f187783c.size() + 1 + size);
            arrayList2.add(new BuiltInConverters());
            arrayList2.addAll(this.f187783c);
            arrayList2.addAll(listMo165437b);
            return new Retrofit(factory, this.f187782b, Collections.unmodifiableList(arrayList2), size, Collections.unmodifiableList(arrayList), listMo165436a.size(), executor2, this.f187786f);
        }

        /* JADX INFO: renamed from: f */
        public Builder m165539f(okhttp3.Call.Factory factory) {
            Objects.requireNonNull(factory, "factory == null");
            this.f187781a = factory;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m165540g(OkHttpClient okHttpClient) {
            Objects.requireNonNull(okHttpClient, "client == null");
            return m165539f(okHttpClient);
        }
    }

    Retrofit(okhttp3.Call.Factory factory, HttpUrl httpUrl, List list, int i3, List list2, int i4, Executor executor, boolean z2) {
        this.f187770b = factory;
        this.f187771c = httpUrl;
        this.f187772d = list;
        this.f187773e = i3;
        this.f187774f = list2;
        this.f187775g = i4;
        this.f187776h = executor;
        this.f187777i = z2;
    }

    /* JADX INFO: renamed from: j */
    private void m165524j(Class cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f187777i) {
            Reflection reflection = Platform.f187711b;
            for (Method method : cls.getDeclaredMethods()) {
                if (!reflection.mo165489c(method) && !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                    m165527c(cls, method);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public CallAdapter m165525a(Type type, Annotation[] annotationArr) {
        return m165528d(null, type, annotationArr);
    }

    /* JADX INFO: renamed from: b */
    public Object m165526b(final Class cls) {
        m165524j(cls);
        return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.Retrofit.1

            /* JADX INFO: renamed from: a */
            private final Object[] f187778a = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (objArr == null) {
                    objArr = this.f187778a;
                }
                Reflection reflection = Platform.f187711b;
                return reflection.mo165489c(method) ? reflection.mo165488b(method, cls, obj, objArr) : Retrofit.this.m165527c(cls, method).mo165461a(obj, objArr);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    ServiceMethod m165527c(Class cls, Method method) {
        while (true) {
            Object objPutIfAbsent = this.f187769a.get(method);
            if (objPutIfAbsent instanceof ServiceMethod) {
                return (ServiceMethod) objPutIfAbsent;
            }
            if (objPutIfAbsent == null) {
                Object obj = new Object();
                synchronized (obj) {
                    try {
                        objPutIfAbsent = this.f187769a.putIfAbsent(method, obj);
                        if (objPutIfAbsent == null) {
                            try {
                                ServiceMethod serviceMethodM165541b = ServiceMethod.m165541b(this, cls, method);
                                this.f187769a.put(method, serviceMethodM165541b);
                                return serviceMethodM165541b;
                            } catch (Throwable th) {
                                this.f187769a.remove(method);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    Object obj2 = this.f187769a.get(method);
                    if (obj2 != null) {
                        return (ServiceMethod) obj2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public CallAdapter m165528d(CallAdapter.Factory factory, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f187774f.indexOf(factory) + 1;
        int size = this.f187774f.size();
        for (int i3 = iIndexOf; i3 < size; i3++) {
            CallAdapter callAdapterMo165443a = ((CallAdapter.Factory) this.f187774f.get(i3)).mo165443a(type, annotationArr, this);
            if (callAdapterMo165443a != null) {
                return callAdapterMo165443a;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i4 = 0; i4 < iIndexOf; i4++) {
                sb.append("\n   * ");
                sb.append(((CallAdapter.Factory) this.f187774f.get(i4)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f187774f.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((CallAdapter.Factory) this.f187774f.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: e */
    public Converter m165529e(Converter.Factory factory, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f187772d.indexOf(factory) + 1;
        int size = this.f187772d.size();
        for (int i3 = iIndexOf; i3 < size; i3++) {
            Converter<?, RequestBody> converterRequestBodyConverter = ((Converter.Factory) this.f187772d.get(i3)).requestBodyConverter(type, annotationArr, annotationArr2, this);
            if (converterRequestBodyConverter != null) {
                return converterRequestBodyConverter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i4 = 0; i4 < iIndexOf; i4++) {
                sb.append("\n   * ");
                sb.append(((Converter.Factory) this.f187772d.get(i4)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f187772d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((Converter.Factory) this.f187772d.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: f */
    public Converter m165530f(Converter.Factory factory, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f187772d.indexOf(factory) + 1;
        int size = this.f187772d.size();
        for (int i3 = iIndexOf; i3 < size; i3++) {
            Converter<ResponseBody, ?> converterResponseBodyConverter = ((Converter.Factory) this.f187772d.get(i3)).responseBodyConverter(type, annotationArr, this);
            if (converterResponseBodyConverter != null) {
                return converterResponseBodyConverter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i4 = 0; i4 < iIndexOf; i4++) {
                sb.append("\n   * ");
                sb.append(((Converter.Factory) this.f187772d.get(i4)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f187772d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((Converter.Factory) this.f187772d.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: g */
    public Converter m165531g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return m165529e(null, type, annotationArr, annotationArr2);
    }

    /* JADX INFO: renamed from: h */
    public Converter m165532h(Type type, Annotation[] annotationArr) {
        return m165530f(null, type, annotationArr);
    }

    /* JADX INFO: renamed from: i */
    public Converter m165533i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f187772d.size();
        for (int i3 = 0; i3 < size; i3++) {
            Converter<?, String> converterStringConverter = ((Converter.Factory) this.f187772d.get(i3)).stringConverter(type, annotationArr, this);
            if (converterStringConverter != null) {
                return converterStringConverter;
            }
        }
        return BuiltInConverters.ToStringConverter.f187600a;
    }
}
