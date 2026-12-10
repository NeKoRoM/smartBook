package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes11.dex */
abstract class ServiceMethod<T> {
    ServiceMethod() {
    }

    /* JADX INFO: renamed from: b */
    static ServiceMethod m165541b(Retrofit retrofit, Class cls, Method method) {
        RequestFactory requestFactoryM165503b = RequestFactory.m165503b(retrofit, cls, method);
        Type genericReturnType = method.getGenericReturnType();
        if (Utils.m165552j(genericReturnType)) {
            throw Utils.m165556n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return HttpServiceMethod.m165460f(retrofit, method, requestFactoryM165503b);
        }
        throw Utils.m165556n(method, "Service methods cannot return void.", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    abstract Object mo165461a(Object obj, Object[] objArr);
}
