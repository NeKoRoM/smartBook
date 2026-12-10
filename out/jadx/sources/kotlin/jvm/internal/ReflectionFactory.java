package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes14.dex */
public class ReflectionFactory {
    /* JADX INFO: renamed from: a */
    public KFunction mo151781a(FunctionReference functionReference) {
        return functionReference;
    }

    /* JADX INFO: renamed from: b */
    public KClass mo151782b(Class cls) {
        return new ClassReference(cls);
    }

    /* JADX INFO: renamed from: c */
    public KDeclarationContainer mo151783c(Class cls, String str) {
        return new PackageReference(cls, str);
    }

    /* JADX INFO: renamed from: d */
    public KMutableProperty0 mo151784d(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    /* JADX INFO: renamed from: e */
    public KMutableProperty1 mo151785e(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    /* JADX INFO: renamed from: f */
    public KMutableProperty2 mo151786f(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    /* JADX INFO: renamed from: g */
    public KProperty0 mo151787g(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    /* JADX INFO: renamed from: h */
    public KProperty1 mo151788h(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    /* JADX INFO: renamed from: i */
    public KProperty2 mo151789i(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }

    /* JADX INFO: renamed from: j */
    public String mo151790j(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: k */
    public String mo151791k(Lambda lambda) {
        return mo151790j(lambda);
    }

    /* JADX INFO: renamed from: l */
    public KType mo151792l(KClassifier kClassifier, List list, boolean z2) {
        return new TypeReference(kClassifier, list, z2);
    }
}
