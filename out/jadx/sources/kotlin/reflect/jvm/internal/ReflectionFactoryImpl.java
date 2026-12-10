package kotlin.reflect.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.jvm.internal.ReflectionFactory;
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
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.ReflectLambdaKt;

/* JADX INFO: loaded from: classes7.dex */
public class ReflectionFactoryImpl extends ReflectionFactory {
    /* JADX INFO: renamed from: m */
    private static KDeclarationContainerImpl m152257m(CallableReference callableReference) {
        KDeclarationContainer owner = callableReference.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : EmptyContainerForLocal.f176144f;
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: a */
    public KFunction mo151781a(FunctionReference functionReference) {
        return new KFunctionImpl(m152257m(functionReference), functionReference.getName(), functionReference.getSignature(), functionReference.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: b */
    public KClass mo151782b(Class cls) {
        return CachesKt.m152006c(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: c */
    public KDeclarationContainer mo151783c(Class cls, String str) {
        return CachesKt.m152007d(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: d */
    public KMutableProperty0 mo151784d(MutablePropertyReference0 mutablePropertyReference0) {
        return new KMutableProperty0Impl(m152257m(mutablePropertyReference0), mutablePropertyReference0.getName(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: e */
    public KMutableProperty1 mo151785e(MutablePropertyReference1 mutablePropertyReference1) {
        return new KMutableProperty1Impl(m152257m(mutablePropertyReference1), mutablePropertyReference1.getName(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: f */
    public KMutableProperty2 mo151786f(MutablePropertyReference2 mutablePropertyReference2) {
        return new KMutableProperty2Impl(m152257m(mutablePropertyReference2), mutablePropertyReference2.getName(), mutablePropertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: g */
    public KProperty0 mo151787g(PropertyReference0 propertyReference0) {
        return new KProperty0Impl(m152257m(propertyReference0), propertyReference0.getName(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: h */
    public KProperty1 mo151788h(PropertyReference1 propertyReference1) {
        return new KProperty1Impl(m152257m(propertyReference1), propertyReference1.getName(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: i */
    public KProperty2 mo151789i(PropertyReference2 propertyReference2) {
        return new KProperty2Impl(m152257m(propertyReference2), propertyReference2.getName(), propertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: j */
    public String mo151790j(FunctionBase functionBase) {
        KFunctionImpl kFunctionImplM152281c;
        KFunction kFunctionM152000a = ReflectLambdaKt.m152000a(functionBase);
        return (kFunctionM152000a == null || (kFunctionImplM152281c = UtilKt.m152281c(kFunctionM152000a)) == null) ? super.mo151790j(functionBase) : ReflectionObjectRenderer.f176352a.m152262e(kFunctionImplM152281c.mo152077Y());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: k */
    public String mo151791k(Lambda lambda) {
        return mo151790j(lambda);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* JADX INFO: renamed from: l */
    public KType mo151792l(KClassifier kClassifier, List list, boolean z2) {
        return kClassifier instanceof ClassBasedDeclarationContainer ? CachesKt.m152004a(((ClassBasedDeclarationContainer) kClassifier).getJClass(), list, z2) : KClassifiers.m151984b(kClassifier, list, z2, Collections.emptyList());
    }
}
