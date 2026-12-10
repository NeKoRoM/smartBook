package com.google.gson.internal.reflect;

import com.google.gson.JsonIOException;
import com.google.gson.internal.TroubleshootingGuide;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public class ReflectionHelper {

    /* JADX INFO: renamed from: a */
    private static final RecordHelper f92927a;

    /* JADX INFO: loaded from: classes13.dex */
    private static abstract class RecordHelper {
        private RecordHelper() {
        }

        /* JADX INFO: renamed from: a */
        public abstract Method mo87414a(Class cls, Field field);

        /* JADX INFO: renamed from: b */
        abstract Constructor mo87415b(Class cls);

        /* JADX INFO: renamed from: c */
        abstract String[] mo87416c(Class cls);

        /* JADX INFO: renamed from: d */
        abstract boolean mo87417d(Class cls);
    }

    private static class RecordNotSupportedHelper extends RecordHelper {
        private RecordNotSupportedHelper() {
            super();
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: a */
        public Method mo87414a(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: b */
        Constructor mo87415b(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: c */
        String[] mo87416c(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: d */
        boolean mo87417d(Class cls) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class RecordSupportedHelper extends RecordHelper {

        /* JADX INFO: renamed from: a */
        private final Method f92928a;

        /* JADX INFO: renamed from: b */
        private final Method f92929b;

        /* JADX INFO: renamed from: c */
        private final Method f92930c;

        /* JADX INFO: renamed from: d */
        private final Method f92931d;

        private RecordSupportedHelper() throws ClassNotFoundException {
            super();
            this.f92928a = Class.class.getMethod("isRecord", null);
            this.f92929b = Class.class.getMethod("getRecordComponents", null);
            Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
            this.f92930c = cls.getMethod("getName", null);
            this.f92931d = cls.getMethod("getType", null);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: a */
        public Method mo87414a(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e3) {
                throw ReflectionHelper.m87401d(e3);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: b */
        public Constructor mo87415b(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f92929b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i3 = 0; i3 < objArr.length; i3++) {
                    clsArr[i3] = (Class) this.f92931d.invoke(objArr[i3], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e3) {
                throw ReflectionHelper.m87401d(e3);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: c */
        String[] mo87416c(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f92929b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i3 = 0; i3 < objArr.length; i3++) {
                    strArr[i3] = (String) this.f92930c.invoke(objArr[i3], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e3) {
                throw ReflectionHelper.m87401d(e3);
            }
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        /* JADX INFO: renamed from: d */
        boolean mo87417d(Class cls) {
            try {
                return ((Boolean) this.f92928a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e3) {
                throw ReflectionHelper.m87401d(e3);
            }
        }
    }

    static {
        RecordHelper recordNotSupportedHelper;
        try {
            recordNotSupportedHelper = new RecordSupportedHelper();
        } catch (ReflectiveOperationException unused) {
            recordNotSupportedHelper = new RecordNotSupportedHelper();
        }
        f92927a = recordNotSupportedHelper;
    }

    /* JADX INFO: renamed from: b */
    private static void m87399b(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i3 = 0; i3 < parameterTypes.length; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i3].getSimpleName());
        }
        sb.append(')');
    }

    /* JADX INFO: renamed from: c */
    public static String m87400c(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        m87399b(constructor, sb);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static RuntimeException m87401d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* JADX INFO: renamed from: e */
    public static RuntimeException m87402e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* JADX INFO: renamed from: f */
    public static String m87403f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* JADX INFO: renamed from: g */
    public static String m87404g(AccessibleObject accessibleObject, boolean z2) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m87403f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            m87399b(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m87400c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z2 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* JADX INFO: renamed from: h */
    public static Method m87405h(Class cls, Field field) {
        return f92927a.mo87414a(cls, field);
    }

    /* JADX INFO: renamed from: i */
    public static Constructor m87406i(Class cls) {
        return f92927a.mo87415b(cls);
    }

    /* JADX INFO: renamed from: j */
    private static String m87407j(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee " + TroubleshootingGuide.m87236a((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson");
    }

    /* JADX INFO: renamed from: k */
    public static String[] m87408k(Class cls) {
        return f92927a.mo87416c(cls);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m87409l(Class cls) {
        return !m87411n(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* JADX INFO: renamed from: m */
    public static boolean m87410m(Class cls) {
        return f92927a.mo87417d(cls);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m87411n(Class cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    /* JADX INFO: renamed from: o */
    public static void m87412o(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e3) {
            throw new JsonIOException("Failed making " + m87404g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type." + m87407j(e3), e3);
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m87413p(Constructor constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e3) {
            return "Failed making constructor '" + m87400c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e3.getMessage() + m87407j(e3);
        }
    }
}
