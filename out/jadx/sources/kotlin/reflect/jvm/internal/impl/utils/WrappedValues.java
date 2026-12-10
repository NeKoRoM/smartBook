package kotlin.reflect.jvm.internal.impl.utils;

/* JADX INFO: loaded from: classes9.dex */
public class WrappedValues {

    /* JADX INFO: renamed from: a */
    private static final Object f180240a = new Object() { // from class: kotlin.reflect.jvm.internal.impl.utils.WrappedValues.1
        public String toString() {
            return "NULL_VALUE";
        }
    };

    /* JADX INFO: renamed from: b */
    public static volatile boolean f180241b = false;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class ThrowableWrapper {

        /* JADX INFO: renamed from: a */
        private final Throwable f180242a;

        private ThrowableWrapper(Throwable th) {
            if (th == null) {
                m157743a(0);
            }
            this.f180242a = th;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m157743a(int i3) {
            String str = i3 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i3 != 1 ? 3 : 2];
            if (i3 != 1) {
                objArr[0] = "throwable";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            }
            if (i3 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            } else {
                objArr[1] = "getThrowable";
            }
            if (i3 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX INFO: renamed from: b */
        public Throwable m157744b() {
            Throwable th = this.f180242a;
            if (th == null) {
                m157743a(1);
            }
            return th;
        }

        public String toString() {
            return this.f180242a.toString();
        }
    }

    public static class WrappedProcessCanceledException extends RuntimeException {
        public WrappedProcessCanceledException(Throwable th) {
            super("Rethrow stored exception", th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m157737a(int i3) {
        String str = (i3 == 1 || i3 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2) ? 2 : 3];
        if (i3 == 1 || i3 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        } else if (i3 != 3) {
            objArr[0] = "value";
        } else {
            objArr[0] = "throwable";
        }
        if (i3 == 1 || i3 == 2) {
            objArr[1] = "escapeNull";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        }
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                objArr[2] = "escapeThrowable";
            } else if (i3 != 4) {
                objArr[2] = "unescapeNull";
            } else {
                objArr[2] = "unescapeExceptionOrNull";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static Object m157738b(Object obj) {
        if (obj == null && (obj = f180240a) == null) {
            m157737a(1);
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public static Object m157739c(Throwable th) {
        if (th == null) {
            m157737a(3);
        }
        return new ThrowableWrapper(th);
    }

    /* JADX INFO: renamed from: d */
    public static Object m157740d(Object obj) {
        if (obj == null) {
            m157737a(4);
        }
        return m157741e(m157742f(obj));
    }

    /* JADX INFO: renamed from: e */
    public static Object m157741e(Object obj) {
        if (obj == null) {
            m157737a(0);
        }
        if (obj == f180240a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Object m157742f(Object obj) {
        if (!(obj instanceof ThrowableWrapper)) {
            return obj;
        }
        Throwable thM157744b = ((ThrowableWrapper) obj).m157744b();
        if (f180241b && ExceptionUtilsKt.m157713a(thM157744b)) {
            throw new WrappedProcessCanceledException(thM157744b);
        }
        throw ExceptionUtilsKt.m157714b(thM157744b);
    }
}
