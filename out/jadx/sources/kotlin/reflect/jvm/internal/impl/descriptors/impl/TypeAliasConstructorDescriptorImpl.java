package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {

    /* JADX INFO: renamed from: G */
    private final StorageManager f177143G;

    /* JADX INFO: renamed from: H */
    private final TypeAliasDescriptor f177144H;

    /* JADX INFO: renamed from: I */
    private final NullableLazyValue f177145I;

    /* JADX INFO: renamed from: J */
    private ClassConstructorDescriptor f177146J;

    /* JADX INFO: renamed from: L */
    static final /* synthetic */ KProperty[] f177142L = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};

    /* JADX INFO: renamed from: K */
    public static final Companion f177141K = new Companion(null);

    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final TypeSubstitutor m153130c(TypeAliasDescriptor typeAliasDescriptor) {
            if (typeAliasDescriptor.mo152823k() == null) {
                return null;
            }
            return TypeSubstitutor.m157367f(typeAliasDescriptor.mo152822Y());
        }

        /* JADX INFO: renamed from: b */
        public final TypeAliasConstructorDescriptor m153131b(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor constructor) {
            ClassConstructorDescriptor classConstructorDescriptorMo152680c;
            List listN;
            Intrinsics.m151744j(storageManager, "storageManager");
            Intrinsics.m151744j(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.m151744j(constructor, "constructor");
            TypeSubstitutor typeSubstitutorM153130c = m153130c(typeAliasDescriptor);
            if (typeSubstitutorM153130c == null || (classConstructorDescriptorMo152680c = constructor.mo152680c(typeSubstitutorM153130c)) == null) {
                return null;
            }
            Annotations annotations = constructor.getAnnotations();
            CallableMemberDescriptor.Kind kind = constructor.getKind();
            Intrinsics.m151743i(kind, "constructor.kind");
            SourceElement sourceElementMo152521f = typeAliasDescriptor.mo152521f();
            Intrinsics.m151743i(sourceElementMo152521f, "typeAliasDescriptor.source");
            TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = new TypeAliasConstructorDescriptorImpl(storageManager, typeAliasDescriptor, classConstructorDescriptorMo152680c, null, annotations, kind, sourceElementMo152521f, null);
            List listM152956K0 = FunctionDescriptorImpl.m152956K0(typeAliasConstructorDescriptorImpl, constructor.mo152669h(), typeSubstitutorM153130c);
            if (listM152956K0 == null) {
                return null;
            }
            SimpleType simpleTypeM157204c = FlexibleTypesKt.m157204c(classConstructorDescriptorMo152680c.getReturnType().mo157219M0());
            SimpleType simpleTypeMo152678r = typeAliasDescriptor.mo152678r();
            Intrinsics.m151743i(simpleTypeMo152678r, "typeAliasDescriptor.defaultType");
            SimpleType simpleTypeM157260j = SpecialTypesKt.m157260j(simpleTypeM157204c, simpleTypeMo152678r);
            ReceiverParameterDescriptor receiverParameterDescriptorMo152666b0 = constructor.mo152666b0();
            ReceiverParameterDescriptor receiverParameterDescriptorM156330i = receiverParameterDescriptorMo152666b0 != null ? DescriptorFactory.m156330i(typeAliasConstructorDescriptorImpl, typeSubstitutorM153130c.m157379n(receiverParameterDescriptorMo152666b0.getType(), Variance.INVARIANT), Annotations.f176841A8.m152862b()) : null;
            ClassDescriptor classDescriptorMo152823k = typeAliasDescriptor.mo152823k();
            if (classDescriptorMo152823k != null) {
                List listMo152663A0 = constructor.mo152663A0();
                Intrinsics.m151743i(listMo152663A0, "constructor.contextReceiverParameters");
                List list = listMo152663A0;
                listN = new ArrayList(CollectionsKt.m151055y(list, 10));
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.m151052x();
                    }
                    ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) obj;
                    KotlinType kotlinTypeM157379n = typeSubstitutorM153130c.m157379n(receiverParameterDescriptor.getType(), Variance.INVARIANT);
                    ReceiverValue value = receiverParameterDescriptor.getValue();
                    Intrinsics.m151742h(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listN.add(DescriptorFactory.m156324c(classDescriptorMo152823k, kotlinTypeM157379n, ((ImplicitContextReceiver) value).mo156731a(), Annotations.f176841A8.m152862b(), i3));
                    i3 = i4;
                }
            } else {
                listN = CollectionsKt.m151042n();
            }
            typeAliasConstructorDescriptorImpl.mo152964N0(receiverParameterDescriptorM156330i, null, listN, typeAliasDescriptor.mo152533s(), listM152956K0, simpleTypeM157260j, Modality.FINAL, typeAliasDescriptor.getVisibility());
            return typeAliasConstructorDescriptorImpl;
        }
    }

    private TypeAliasConstructorDescriptorImpl(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, final ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations annotations, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(typeAliasDescriptor, typeAliasConstructorDescriptor, annotations, SpecialNames.f178779j, kind, sourceElement);
        this.f177143G = storageManager;
        this.f177144H = typeAliasDescriptor;
        m152967R0(m153127k1().mo152524h0());
        this.f177145I = storageManager.mo157060g(new Function0<TypeAliasConstructorDescriptorImpl>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TypeAliasConstructorDescriptorImpl invoke() {
                StorageManager storageManagerM153122c0 = this.f177147g.m153122c0();
                TypeAliasDescriptor typeAliasDescriptorM153127k1 = this.f177147g.m153127k1();
                ClassConstructorDescriptor classConstructorDescriptor2 = classConstructorDescriptor;
                TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = this.f177147g;
                Annotations annotations2 = classConstructorDescriptor2.getAnnotations();
                CallableMemberDescriptor.Kind kind2 = classConstructorDescriptor.getKind();
                Intrinsics.m151743i(kind2, "underlyingConstructorDescriptor.kind");
                SourceElement sourceElementMo152521f = this.f177147g.m153127k1().mo152521f();
                Intrinsics.m151743i(sourceElementMo152521f, "typeAliasDescriptor.source");
                TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl2 = new TypeAliasConstructorDescriptorImpl(storageManagerM153122c0, typeAliasDescriptorM153127k1, classConstructorDescriptor2, typeAliasConstructorDescriptorImpl, annotations2, kind2, sourceElementMo152521f, null);
                TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl3 = this.f177147g;
                ClassConstructorDescriptor classConstructorDescriptor3 = classConstructorDescriptor;
                TypeSubstitutor typeSubstitutorM153130c = TypeAliasConstructorDescriptorImpl.f177141K.m153130c(typeAliasConstructorDescriptorImpl3.m153127k1());
                if (typeSubstitutorM153130c == null) {
                    return null;
                }
                ReceiverParameterDescriptor receiverParameterDescriptorMo152666b0 = classConstructorDescriptor3.mo152666b0();
                ReceiverParameterDescriptor receiverParameterDescriptorMo152680c = receiverParameterDescriptorMo152666b0 != null ? receiverParameterDescriptorMo152666b0.mo152680c(typeSubstitutorM153130c) : null;
                List listMo152663A0 = classConstructorDescriptor3.mo152663A0();
                Intrinsics.m151743i(listMo152663A0, "underlyingConstructorDes…contextReceiverParameters");
                List list = listMo152663A0;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ReceiverParameterDescriptor) it.next()).mo152680c(typeSubstitutorM153130c));
                }
                typeAliasConstructorDescriptorImpl2.mo152964N0(null, receiverParameterDescriptorMo152680c, arrayList, typeAliasConstructorDescriptorImpl3.m153127k1().mo152533s(), typeAliasConstructorDescriptorImpl3.mo152669h(), typeAliasConstructorDescriptorImpl3.getReturnType(), Modality.FINAL, typeAliasConstructorDescriptorImpl3.m153127k1().getVisibility());
                return typeAliasConstructorDescriptorImpl2;
            }
        });
        this.f177146J = classConstructorDescriptor;
    }

    public /* synthetic */ TypeAliasConstructorDescriptorImpl(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations annotations, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, typeAliasDescriptor, classConstructorDescriptor, typeAliasConstructorDescriptor, annotations, kind, sourceElement);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor
    /* JADX INFO: renamed from: E */
    public ClassConstructorDescriptor mo153121E() {
        return this.f177146J;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    /* JADX INFO: renamed from: I */
    public ClassDescriptor mo152690I() {
        ClassDescriptor classDescriptorMo152690I = mo153121E().mo152690I();
        Intrinsics.m151743i(classDescriptorMo152690I, "underlyingConstructorDescriptor.constructedClass");
        return classDescriptorMo152690I;
    }

    /* JADX INFO: renamed from: c0 */
    public final StorageManager m153122c0() {
        return this.f177143G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo152672d0(DeclarationDescriptor newOwner, Modality modality, DescriptorVisibility visibility, CallableMemberDescriptor.Kind kind, boolean z2) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(modality, "modality");
        Intrinsics.m151744j(visibility, "visibility");
        Intrinsics.m151744j(kind, "kind");
        FunctionDescriptor functionDescriptorBuild = mo152741l().mo152760r(newOwner).mo152759q(modality).mo152758p(visibility).mo152761s(kind).mo152752j(z2).build();
        Intrinsics.m151742h(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorBuild;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        KotlinType returnType = super.getReturnType();
        Intrinsics.m151741g(returnType);
        return returnType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptorImpl mo152557H0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.Kind kind, Name name, Annotations annotations, SourceElement source) {
        Intrinsics.m151744j(newOwner, "newOwner");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(source, "source");
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind != kind2) {
            CallableMemberDescriptor.Kind kind3 = CallableMemberDescriptor.Kind.SYNTHESIZED;
        }
        return new TypeAliasConstructorDescriptorImpl(this.f177143G, m153127k1(), mo153121E(), this, annotations, kind2, source);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo152520b() {
        return m153127k1();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo152665a() {
        FunctionDescriptor functionDescriptorMo152665a = super.mo152665a();
        Intrinsics.m151742h(functionDescriptorMo152665a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorMo152665a;
    }

    /* JADX INFO: renamed from: k1 */
    public TypeAliasDescriptor m153127k1() {
        return this.f177144H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    /* JADX INFO: renamed from: l0 */
    public boolean mo152691l0() {
        return mo153121E().mo152691l0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo152680c(TypeSubstitutor substitutor) {
        Intrinsics.m151744j(substitutor, "substitutor");
        FunctionDescriptor functionDescriptorMo152680c = super.mo152680c(substitutor);
        Intrinsics.m151742h(functionDescriptorMo152680c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = (TypeAliasConstructorDescriptorImpl) functionDescriptorMo152680c;
        TypeSubstitutor typeSubstitutorM157367f = TypeSubstitutor.m157367f(typeAliasConstructorDescriptorImpl.getReturnType());
        Intrinsics.m151743i(typeSubstitutorM157367f, "create(substitutedTypeAliasConstructor.returnType)");
        ClassConstructorDescriptor classConstructorDescriptorMo152680c = mo153121E().mo152665a().mo152680c(typeSubstitutorM157367f);
        if (classConstructorDescriptorMo152680c == null) {
            return null;
        }
        typeAliasConstructorDescriptorImpl.f177146J = classConstructorDescriptorMo152680c;
        return typeAliasConstructorDescriptorImpl;
    }
}
