package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public class ReflectProperties {

    public static class LazySoftVal<T> extends Val<T> implements Function0<T> {

        /* JADX INFO: renamed from: c */
        private final Function0 f176347c;

        /* JADX INFO: renamed from: d */
        private volatile SoftReference f176348d;

        public LazySoftVal(Object obj, Function0 function0) {
            if (function0 == null) {
                m152252g(0);
            }
            this.f176348d = null;
            this.f176347c = function0;
            if (obj != null) {
                this.f176348d = new SoftReference(m152254b(obj));
            }
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m152252g(int i3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object obj;
            SoftReference softReference = this.f176348d;
            if (softReference != null && (obj = softReference.get()) != null) {
                return m152256f(obj);
            }
            Object objInvoke = this.f176347c.invoke();
            this.f176348d = new SoftReference(m152254b(objInvoke));
            return objInvoke;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class LazyVal<T> extends Val<T> {

        /* JADX INFO: renamed from: c */
        private final Function0 f176349c;

        /* JADX INFO: renamed from: d */
        private volatile Object f176350d;

        public LazyVal(Function0 function0) {
            if (function0 == null) {
                m152253g(0);
            }
            this.f176350d = null;
            this.f176349c = function0;
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m152253g(int i3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object obj = this.f176350d;
            if (obj != null) {
                return m152256f(obj);
            }
            Object objInvoke = this.f176349c.invoke();
            this.f176350d = m152254b(objInvoke);
            return objInvoke;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Val<T> {

        /* JADX INFO: renamed from: b */
        private static final Object f176351b = new Object() { // from class: kotlin.reflect.jvm.internal.ReflectProperties.Val.1
        };

        /* JADX INFO: renamed from: b */
        protected Object m152254b(Object obj) {
            return obj == null ? f176351b : obj;
        }

        /* JADX INFO: renamed from: c */
        public final Object m152255c(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX INFO: renamed from: f */
        protected Object m152256f(Object obj) {
            if (obj == f176351b) {
                return null;
            }
            return obj;
        }

        public abstract Object invoke();
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m152248a(int i3) {
        Object[] objArr = new Object[3];
        objArr[0] = "initializer";
        objArr[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (i3 == 1 || i3 == 2) {
            objArr[2] = "lazySoft";
        } else {
            objArr[2] = "lazy";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static LazyVal m152249b(Function0 function0) {
        if (function0 == null) {
            m152248a(0);
        }
        return new LazyVal(function0);
    }

    /* JADX INFO: renamed from: c */
    public static LazySoftVal m152250c(Object obj, Function0 function0) {
        if (function0 == null) {
            m152248a(1);
        }
        return new LazySoftVal(obj, function0);
    }

    /* JADX INFO: renamed from: d */
    public static LazySoftVal m152251d(Function0 function0) {
        if (function0 == null) {
            m152248a(2);
        }
        return m152250c(null, function0);
    }
}
