package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.CallerKt;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB7\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0011B+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J5\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u0010\t\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010:\u001a\u0006\u0012\u0002\b\u0003058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R!\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u0001058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010(R\u0014\u0010E\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010&R\u0014\u0010F\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010AR\u0014\u0010G\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010AR\u0014\u0010H\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010AR\u0014\u0010I\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010AR\u0014\u0010J\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010A¨\u0006K"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "Lkotlin/reflect/KFunction;", "Lkotlin/jvm/internal/FunctionBase;", "Lkotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "", "name", InAppPurchaseMetaData.KEY_SIGNATURE, "descriptorInitialValue", "rawBoundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "member", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "j0", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "i0", "h0", "Ljava/lang/reflect/Constructor;", "", "isDefault", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "g0", "(Ljava/lang/reflect/Constructor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "h", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "W", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "i", "Ljava/lang/String;", "j", "Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "l", "Lkotlin/Lazy;", "V", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "m", "X", "defaultCaller", "k0", "()Ljava/lang/Object;", "a0", "()Z", "isBound", "getName", "getArity", "arity", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ KProperty[] f176246n = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final KDeclarationContainerImpl container;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final String signature;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Object rawBoundReceiver;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal descriptor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy caller;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy defaultCaller;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KFunctionImpl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(signature, "signature");
    }

    private KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, final String str, String str2, FunctionDescriptor functionDescriptor, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = ReflectProperties.m152250c(functionDescriptor, new Function0<FunctionDescriptor>() { // from class: kotlin.reflect.jvm.internal.KFunctionImpl$descriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FunctionDescriptor invoke() {
                return this.f176255g.getContainer().m152143s(str, this.f176255g.signature);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.caller = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Caller<? extends Executable>>() { // from class: kotlin.reflect.jvm.internal.KFunctionImpl$caller$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Caller invoke() {
                Object constructor;
                Caller callerM152163i0;
                JvmFunctionSignature jvmFunctionSignatureM152274g = RuntimeTypeMapper.f176357a.m152274g(this.f176253g.mo152077Y());
                if (jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.KotlinConstructor) {
                    if (this.f176253g.m152078Z()) {
                        Class jClass = this.f176253g.getContainer().getJClass();
                        List parameters = this.f176253g.getParameters();
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(parameters, 10));
                        Iterator it = parameters.iterator();
                        while (it.hasNext()) {
                            String name = ((KParameter) it.next()).getName();
                            Intrinsics.m151741g(name);
                            arrayList.add(name);
                        }
                        return new AnnotationConstructorCaller(jClass, arrayList, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
                    }
                    constructor = this.f176253g.getContainer().m152140l(((JvmFunctionSignature.KotlinConstructor) jvmFunctionSignatureM152274g).m152052b());
                } else if (jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.KotlinFunction) {
                    JvmFunctionSignature.KotlinFunction kotlinFunction = (JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureM152274g;
                    constructor = this.f176253g.getContainer().m152144v(kotlinFunction.m152054c(), kotlinFunction.m152053b());
                } else if (jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.JavaMethod) {
                    constructor = ((JvmFunctionSignature.JavaMethod) jvmFunctionSignatureM152274g).getMethod();
                } else {
                    if (!(jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.JavaConstructor)) {
                        if (!(jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        List methods = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureM152274g).getMethods();
                        Class jClass2 = this.f176253g.getContainer().getJClass();
                        List list = methods;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new AnnotationConstructorCaller(jClass2, arrayList2, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, methods);
                    }
                    constructor = ((JvmFunctionSignature.JavaConstructor) jvmFunctionSignatureM152274g).getConstructor();
                }
                if (constructor instanceof Constructor) {
                    KFunctionImpl kFunctionImpl = this.f176253g;
                    callerM152163i0 = kFunctionImpl.m152161g0((Constructor) constructor, kFunctionImpl.mo152077Y(), false);
                } else {
                    if (!(constructor instanceof Method)) {
                        throw new KotlinReflectionInternalError("Could not compute caller for function: " + this.f176253g.mo152077Y() + " (member = " + constructor + ')');
                    }
                    Method method = (Method) constructor;
                    if (Modifier.isStatic(method.getModifiers())) {
                        callerM152163i0 = this.f176253g.mo152077Y().getAnnotations().mo152860c(UtilKt.m152288j()) != null ? this.f176253g.m152163i0(method) : this.f176253g.m152164j0(method);
                    } else {
                        callerM152163i0 = this.f176253g.m152162h0(method);
                    }
                }
                return InlineClassAwareCallerKt.m152332c(callerM152163i0, this.f176253g.mo152077Y(), false, 2, null);
            }
        });
        this.defaultCaller = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Caller<? extends Executable>>() { // from class: kotlin.reflect.jvm.internal.KFunctionImpl$defaultCaller$2
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:35:0x012f  */
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Caller invoke() {
                GenericDeclaration genericDeclarationM152141q;
                Caller callerM152164j0;
                JvmFunctionSignature jvmFunctionSignatureM152274g = RuntimeTypeMapper.f176357a.m152274g(this.f176254g.mo152077Y());
                if (jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.KotlinFunction) {
                    KDeclarationContainerImpl container = this.f176254g.getContainer();
                    JvmFunctionSignature.KotlinFunction kotlinFunction = (JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureM152274g;
                    String strM152054c = kotlinFunction.m152054c();
                    String strM152053b = kotlinFunction.m152053b();
                    Member member = this.f176254g.mo152074V().getMember();
                    Intrinsics.m151741g(member);
                    genericDeclarationM152141q = container.m152142r(strM152054c, strM152053b, !Modifier.isStatic(member.getModifiers()));
                } else if (jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.KotlinConstructor) {
                    if (this.f176254g.m152078Z()) {
                        Class jClass = this.f176254g.getContainer().getJClass();
                        List parameters = this.f176254g.getParameters();
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(parameters, 10));
                        Iterator it = parameters.iterator();
                        while (it.hasNext()) {
                            String name = ((KParameter) it.next()).getName();
                            Intrinsics.m151741g(name);
                            arrayList.add(name);
                        }
                        return new AnnotationConstructorCaller(jClass, arrayList, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
                    }
                    genericDeclarationM152141q = this.f176254g.getContainer().m152141q(((JvmFunctionSignature.KotlinConstructor) jvmFunctionSignatureM152274g).m152052b());
                } else {
                    if (jvmFunctionSignatureM152274g instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                        List methods = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureM152274g).getMethods();
                        Class jClass2 = this.f176254g.getContainer().getJClass();
                        List list = methods;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new AnnotationConstructorCaller(jClass2, arrayList2, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, methods);
                    }
                    genericDeclarationM152141q = null;
                }
                if (genericDeclarationM152141q instanceof Constructor) {
                    KFunctionImpl kFunctionImpl = this.f176254g;
                    callerM152164j0 = kFunctionImpl.m152161g0((Constructor) genericDeclarationM152141q, kFunctionImpl.mo152077Y(), true);
                } else if (!(genericDeclarationM152141q instanceof Method)) {
                    callerM152164j0 = null;
                } else if (this.f176254g.mo152077Y().getAnnotations().mo152860c(UtilKt.m152288j()) != null) {
                    DeclarationDescriptor declarationDescriptorMo152520b = this.f176254g.mo152077Y().mo152520b();
                    Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    if (((ClassDescriptor) declarationDescriptorMo152520b).mo152526k0()) {
                        callerM152164j0 = this.f176254g.m152164j0((Method) genericDeclarationM152141q);
                    } else {
                        callerM152164j0 = this.f176254g.m152163i0((Method) genericDeclarationM152141q);
                    }
                } else {
                    callerM152164j0 = this.f176254g.m152164j0((Method) genericDeclarationM152141q);
                }
                if (callerM152164j0 != null) {
                    return InlineClassAwareCallerKt.m152331b(callerM152164j0, this.f176254g.mo152077Y(), true);
                }
                return null;
            }
        });
    }

    /* synthetic */ KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, functionDescriptor, (i3 & 16) != 0 ? CallableReference.NO_RECEIVER : obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KFunctionImpl(KDeclarationContainerImpl container, FunctionDescriptor descriptor) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(descriptor, "descriptor");
        String strM155666b = descriptor.getName().m155666b();
        Intrinsics.m151743i(strM155666b, "descriptor.name.asString()");
        this(container, strM155666b, RuntimeTypeMapper.f176357a.m152274g(descriptor).get_signature(), descriptor, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final CallerImpl m152161g0(Constructor member, FunctionDescriptor descriptor, boolean isDefault) {
        if (isDefault || !InlineClassManglingRulesKt.m156652f(descriptor)) {
            return mo152079a0() ? new CallerImpl.BoundConstructor(member, m152165k0()) : new CallerImpl.Constructor(member);
        }
        return mo152079a0() ? new CallerImpl.AccessorForHiddenBoundConstructor(member, m152165k0()) : new CallerImpl.AccessorForHiddenConstructor(member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final CallerImpl.Method m152162h0(Method member) {
        return mo152079a0() ? new CallerImpl.Method.BoundInstance(member, m152165k0()) : new CallerImpl.Method.Instance(member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final CallerImpl.Method m152163i0(Method member) {
        return mo152079a0() ? new CallerImpl.Method.BoundJvmStaticInObject(member) : new CallerImpl.Method.JvmStaticInObject(member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final CallerImpl.Method m152164j0(Method member) {
        return mo152079a0() ? new CallerImpl.Method.BoundStatic(member, m152165k0()) : new CallerImpl.Method.Static(member);
    }

    /* JADX INFO: renamed from: k0 */
    private final Object m152165k0() {
        return InlineClassAwareCallerKt.m152330a(this.rawBoundReceiver, mo152077Y());
    }

    @Override // kotlin.jvm.functions.Function8
    /* JADX INFO: renamed from: B */
    public Object mo16461B(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return FunctionWithAllInvokes.DefaultImpls.m152031i(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    @Override // kotlin.jvm.functions.Function22
    /* JADX INFO: renamed from: D */
    public Object mo151695D(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21, Object obj22) {
        return FunctionWithAllInvokes.DefaultImpls.m152045w(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, obj22);
    }

    @Override // kotlin.jvm.functions.Function14
    /* JADX INFO: renamed from: E */
    public Object mo16463E(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        return FunctionWithAllInvokes.DefaultImpls.m152037o(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14);
    }

    @Override // kotlin.jvm.functions.Function17
    /* JADX INFO: renamed from: F */
    public Object mo16464F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17) {
        return FunctionWithAllInvokes.DefaultImpls.m152040r(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17);
    }

    @Override // kotlin.jvm.functions.Function7
    /* JADX INFO: renamed from: H */
    public Object mo16466H(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return FunctionWithAllInvokes.DefaultImpls.m152030h(this, obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    @Override // kotlin.jvm.functions.Function15
    /* JADX INFO: renamed from: J */
    public Object mo16468J(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15) {
        return FunctionWithAllInvokes.DefaultImpls.m152038p(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15);
    }

    @Override // kotlin.jvm.functions.Function18
    /* JADX INFO: renamed from: K */
    public Object mo16469K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18) {
        return FunctionWithAllInvokes.DefaultImpls.m152041s(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18);
    }

    @Override // kotlin.jvm.functions.Function9
    /* JADX INFO: renamed from: N */
    public Object mo16470N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return FunctionWithAllInvokes.DefaultImpls.m152032j(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    @Override // kotlin.jvm.functions.Function10
    /* JADX INFO: renamed from: Q */
    public Object mo16471Q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return FunctionWithAllInvokes.DefaultImpls.m152033k(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: V */
    public Caller mo152074V() {
        return (Caller) this.caller.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: W, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: X */
    public Caller mo152076X() {
        return (Caller) this.defaultCaller.getValue();
    }

    @Override // kotlin.jvm.functions.Function11
    /* JADX INFO: renamed from: a */
    public Object mo16473a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return FunctionWithAllInvokes.DefaultImpls.m152034l(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: a0 */
    public boolean mo152079a0() {
        return !Intrinsics.m151739e(this.rawBoundReceiver, CallableReference.NO_RECEIVER);
    }

    @Override // kotlin.jvm.functions.Function20
    /* JADX INFO: renamed from: d */
    public Object mo16476d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        return FunctionWithAllInvokes.DefaultImpls.m152043u(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20);
    }

    @Override // kotlin.jvm.functions.Function13
    /* JADX INFO: renamed from: e */
    public Object mo16477e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        return FunctionWithAllInvokes.DefaultImpls.m152036n(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
    }

    public boolean equals(Object other) {
        KFunctionImpl kFunctionImplM152281c = UtilKt.m152281c(other);
        return kFunctionImplM152281c != null && Intrinsics.m151739e(getContainer(), kFunctionImplM152281c.getContainer()) && Intrinsics.m151739e(getName(), kFunctionImplM152281c.getName()) && Intrinsics.m151739e(this.signature, kFunctionImplM152281c.signature) && Intrinsics.m151739e(this.rawBoundReceiver, kFunctionImplM152281c.rawBoundReceiver);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return CallerKt.m152326a(mo152074V());
    }

    @Override // kotlin.reflect.KCallable
    public String getName() {
        String strM155666b = mo152077Y().getName().m155666b();
        Intrinsics.m151743i(strM155666b, "descriptor.name.asString()");
        return strM155666b;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return FunctionWithAllInvokes.DefaultImpls.m152023a(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return FunctionWithAllInvokes.DefaultImpls.m152024b(this, obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return FunctionWithAllInvokes.DefaultImpls.m152025c(this, obj, obj2);
    }

    @Override // kotlin.jvm.functions.Function3
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return FunctionWithAllInvokes.DefaultImpls.m152026d(this, obj, obj2, obj3);
    }

    @Override // kotlin.jvm.functions.Function6
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return FunctionWithAllInvokes.DefaultImpls.m152029g(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    @Override // kotlin.reflect.KFunction
    public boolean isExternal() {
        return mo152077Y().isExternal();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInfix() {
        return mo152077Y().isInfix();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInline() {
        return mo152077Y().isInline();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isOperator() {
        return mo152077Y().isOperator();
    }

    @Override // kotlin.reflect.KCallable
    public boolean isSuspend() {
        return mo152077Y().isSuspend();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public FunctionDescriptor mo152221b0() {
        Object objM152255c = this.descriptor.m152255c(this, f176246n[0]);
        Intrinsics.m151743i(objM152255c, "<get-descriptor>(...)");
        return (FunctionDescriptor) objM152255c;
    }

    @Override // kotlin.jvm.functions.Function12
    /* JADX INFO: renamed from: q */
    public Object mo151694q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        return FunctionWithAllInvokes.DefaultImpls.m152035m(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
    }

    @Override // kotlin.jvm.functions.Function19
    /* JADX INFO: renamed from: r */
    public Object mo16488r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19) {
        return FunctionWithAllInvokes.DefaultImpls.m152042t(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19);
    }

    @Override // kotlin.jvm.functions.Function16
    /* JADX INFO: renamed from: s */
    public Object mo16489s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
        return FunctionWithAllInvokes.DefaultImpls.m152039q(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16);
    }

    public String toString() {
        return ReflectionObjectRenderer.f176352a.m152261d(mo152077Y());
    }

    @Override // kotlin.jvm.functions.Function5
    /* JADX INFO: renamed from: w */
    public Object mo15299w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return FunctionWithAllInvokes.DefaultImpls.m152028f(this, obj, obj2, obj3, obj4, obj5);
    }

    @Override // kotlin.jvm.functions.Function21
    /* JADX INFO: renamed from: y */
    public Object mo16493y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21) {
        return FunctionWithAllInvokes.DefaultImpls.m152044v(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21);
    }

    @Override // kotlin.jvm.functions.Function4
    /* JADX INFO: renamed from: z */
    public Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
        return FunctionWithAllInvokes.DefaultImpls.m152027e(this, obj, obj2, obj3, obj4);
    }
}
