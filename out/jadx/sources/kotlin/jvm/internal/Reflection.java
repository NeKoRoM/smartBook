package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.ReflectionFactoryImpl;

/* JADX INFO: loaded from: classes10.dex */
public class Reflection {

    /* JADX INFO: renamed from: a */
    private static final ReflectionFactory f175971a;

    /* JADX INFO: renamed from: b */
    private static final KClass[] f175972b;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        f175971a = reflectionFactory;
        f175972b = new KClass[0];
    }

    /* JADX INFO: renamed from: a */
    public static KFunction m151766a(FunctionReference functionReference) {
        return f175971a.mo151781a(functionReference);
    }

    /* JADX INFO: renamed from: b */
    public static KClass m151767b(Class cls) {
        return f175971a.mo151782b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static KDeclarationContainer m151768c(Class cls) {
        return f175971a.mo151783c(cls, "");
    }

    /* JADX INFO: renamed from: d */
    public static KDeclarationContainer m151769d(Class cls, String str) {
        return f175971a.mo151783c(cls, str);
    }

    /* JADX INFO: renamed from: e */
    public static KMutableProperty0 m151770e(MutablePropertyReference0 mutablePropertyReference0) {
        return f175971a.mo151784d(mutablePropertyReference0);
    }

    /* JADX INFO: renamed from: f */
    public static KMutableProperty1 m151771f(MutablePropertyReference1 mutablePropertyReference1) {
        return f175971a.mo151785e(mutablePropertyReference1);
    }

    /* JADX INFO: renamed from: g */
    public static KMutableProperty2 m151772g(MutablePropertyReference2 mutablePropertyReference2) {
        return f175971a.mo151786f(mutablePropertyReference2);
    }

    /* JADX INFO: renamed from: h */
    public static KType m151773h(Class cls) {
        return f175971a.mo151792l(m151767b(cls), Collections.emptyList(), true);
    }

    /* JADX INFO: renamed from: i */
    public static KProperty0 m151774i(PropertyReference0 propertyReference0) {
        return f175971a.mo151787g(propertyReference0);
    }

    /* JADX INFO: renamed from: j */
    public static KProperty1 m151775j(PropertyReference1 propertyReference1) {
        return f175971a.mo151788h(propertyReference1);
    }

    /* JADX INFO: renamed from: k */
    public static KProperty2 m151776k(PropertyReference2 propertyReference2) {
        return f175971a.mo151789i(propertyReference2);
    }

    /* JADX INFO: renamed from: l */
    public static String m151777l(FunctionBase functionBase) {
        return f175971a.mo151790j(functionBase);
    }

    /* JADX INFO: renamed from: m */
    public static String m151778m(Lambda lambda) {
        return f175971a.mo151791k(lambda);
    }

    /* JADX INFO: renamed from: n */
    public static KType m151779n(Class cls) {
        return f175971a.mo151792l(m151767b(cls), Collections.emptyList(), false);
    }

    /* JADX INFO: renamed from: o */
    public static KType m151780o(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f175971a.mo151792l(m151767b(cls), Arrays.asList(kTypeProjection, kTypeProjection2), false);
    }
}
