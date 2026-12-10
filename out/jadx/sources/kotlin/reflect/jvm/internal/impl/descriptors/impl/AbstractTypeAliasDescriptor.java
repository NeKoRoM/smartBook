package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {

    /* JADX INFO: renamed from: g */
    private final DescriptorVisibility f176936g;

    /* JADX INFO: renamed from: h */
    private List f176937h;

    /* JADX INFO: renamed from: i */
    private final AbstractTypeAliasDescriptor$typeConstructor$1 f176938i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$typeConstructor$1] */
    public AbstractTypeAliasDescriptor(DeclarationDescriptor containingDeclaration, Annotations annotations, Name name, SourceElement sourceElement, DescriptorVisibility visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        Intrinsics.m151744j(annotations, "annotations");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(sourceElement, "sourceElement");
        Intrinsics.m151744j(visibilityImpl, "visibilityImpl");
        this.f176936g = visibilityImpl;
        this.f176938i = new TypeConstructor() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$typeConstructor$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* JADX INFO: renamed from: a */
            public TypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner) {
                Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* JADX INFO: renamed from: e */
            public boolean mo152539e() {
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public TypeAliasDescriptor mo152538d() {
                return this.f176941a;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            public List getParameters() {
                return this.f176941a.mo152889I0();
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* JADX INFO: renamed from: i */
            public Collection mo152897i() {
                Collection collectionMo152897i = mo152538d().mo152824y0().mo156539J0().mo152897i();
                Intrinsics.m151743i(collectionMo152897i, "declarationDescriptor.un…pe.constructor.supertypes");
                return collectionMo152897i;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
            /* JADX INFO: renamed from: o */
            public KotlinBuiltIns mo152898o() {
                return DescriptorUtilsKt.m156621j(mo152538d());
            }

            public String toString() {
                return "[typealias " + mo152538d().getName().m155666b() + ']';
            }
        };
    }

    /* JADX INFO: renamed from: E0 */
    protected final SimpleType m152886E0() {
        MemberScope memberScopeMo152682G;
        ClassDescriptor classDescriptorMo152823k = mo152823k();
        if (classDescriptorMo152823k == null || (memberScopeMo152682G = classDescriptorMo152823k.mo152682G()) == null) {
            memberScopeMo152682G = MemberScope.Empty.f179350b;
        }
        SimpleType simpleTypeM157406u = TypeUtils.m157406u(this, memberScopeMo152682G, new Function1<KotlinTypeRefiner, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$computeDefaultType$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                ClassifierDescriptor classifierDescriptorMo157501f = kotlinTypeRefiner.mo157501f(this.f176939g);
                if (classifierDescriptorMo157501f != null) {
                    return classifierDescriptorMo157501f.mo152678r();
                }
                return null;
            }
        });
        Intrinsics.m151743i(simpleTypeM157406u, "@OptIn(TypeRefinement::c…s)?.defaultType\n        }");
        return simpleTypeM157406u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo152665a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSourceMo152665a = super.mo152665a();
        Intrinsics.m151742h(declarationDescriptorWithSourceMo152665a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (TypeAliasDescriptor) declarationDescriptorWithSourceMo152665a;
    }

    /* JADX INFO: renamed from: H0 */
    public final Collection m152888H0() {
        ClassDescriptor classDescriptorMo152823k = mo152823k();
        if (classDescriptorMo152823k == null) {
            return CollectionsKt.m151042n();
        }
        Collection<ClassConstructorDescriptor> collectionMo152523g = classDescriptorMo152823k.mo152523g();
        Intrinsics.m151743i(collectionMo152523g, "classDescriptor.constructors");
        ArrayList arrayList = new ArrayList();
        for (ClassConstructorDescriptor it : collectionMo152523g) {
            TypeAliasConstructorDescriptorImpl.Companion companion = TypeAliasConstructorDescriptorImpl.f177141K;
            StorageManager storageManagerMo152891c0 = mo152891c0();
            Intrinsics.m151743i(it, "it");
            TypeAliasConstructorDescriptor typeAliasConstructorDescriptorM153131b = companion.m153131b(storageManagerMo152891c0, this, it);
            if (typeAliasConstructorDescriptorM153131b != null) {
                arrayList.add(typeAliasConstructorDescriptorM153131b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I0 */
    protected abstract List mo152889I0();

    /* JADX INFO: renamed from: J0 */
    public final void m152890J0(List declaredTypeParameters) {
        Intrinsics.m151744j(declaredTypeParameters, "declaredTypeParameters");
        this.f176937h = declaredTypeParameters;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor visitor, Object obj) {
        Intrinsics.m151744j(visitor, "visitor");
        return visitor.mo152698i(this, obj);
    }

    /* JADX INFO: renamed from: c0 */
    protected abstract StorageManager mo152891c0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        return this.f176936g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: h0 */
    public boolean mo152524h0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    public TypeConstructor mo152527m() {
        return this.f176938i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: s */
    public List mo152533s() {
        List list = this.f176937h;
        if (list != null) {
            return list;
        }
        Intrinsics.m151734B("declaredTypeParametersImpl");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    public String toString() {
        return "typealias " + getName().m155666b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: w */
    public boolean mo152536w() {
        return TypeUtils.m157388c(mo152824y0(), new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor$isInner$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0027  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(UnwrappedType type) {
                boolean z2;
                Intrinsics.m151743i(type, "type");
                if (KotlinTypeKt.m157237a(type)) {
                    z2 = false;
                } else {
                    AbstractTypeAliasDescriptor abstractTypeAliasDescriptor = this.f176940g;
                    ClassifierDescriptor classifierDescriptorMo152538d = type.mo156539J0().mo152538d();
                    if (!(classifierDescriptorMo152538d instanceof TypeParameterDescriptor) || Intrinsics.m151739e(((TypeParameterDescriptor) classifierDescriptorMo152538d).mo152520b(), abstractTypeAliasDescriptor)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            }
        });
    }
}
