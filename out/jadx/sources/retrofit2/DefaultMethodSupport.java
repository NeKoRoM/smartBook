package retrofit2;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes9.dex */
final class DefaultMethodSupport {

    /* JADX INFO: renamed from: a */
    private static Constructor f187618a;

    /* JADX INFO: renamed from: a */
    static Object m165453a(Method method, Class cls, Object obj, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = f187618a;
        if (declaredConstructor == null) {
            declaredConstructor = AbstractC26063d.m165587a().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            f187618a = declaredConstructor;
        }
        return AbstractC26064e.m165588a(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
