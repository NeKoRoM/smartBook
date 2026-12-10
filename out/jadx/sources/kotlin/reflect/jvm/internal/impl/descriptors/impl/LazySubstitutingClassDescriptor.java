package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes6.dex */
public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: c */
    private final ModuleAwareClassDescriptor f177052c;

    /* JADX INFO: renamed from: d */
    private final TypeSubstitutor f177053d;

    /* JADX INFO: renamed from: f */
    private TypeSubstitutor f177054f;

    /* JADX INFO: renamed from: g */
    private List f177055g;

    /* JADX INFO: renamed from: h */
    private List f177056h;

    /* JADX INFO: renamed from: i */
    private TypeConstructor f177057i;

    public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor moduleAwareClassDescriptor, TypeSubstitutor typeSubstitutor) {
        this.f177052c = moduleAwareClassDescriptor;
        this.f177053d = typeSubstitutor;
    }

    /* JADX INFO: renamed from: G0 */
    private TypeSubstitutor m153015G0() {
        if (this.f177054f == null) {
            if (this.f177053d.m157377k()) {
                this.f177054f = this.f177053d;
            } else {
                List parameters = this.f177052c.mo152527m().getParameters();
                this.f177055g = new ArrayList(parameters.size());
                this.f177054f = DescriptorSubstitutor.m157183b(parameters, this.f177053d.m157376j(), this, this.f177055g);
                this.f177056h = CollectionsKt.m151140q0(this.f177055g, new Function1<TypeParameterDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazySubstitutingClassDescriptor.1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Boolean invoke(TypeParameterDescriptor typeParameterDescriptor) {
                        return Boolean.valueOf(!typeParameterDescriptor.mo152674D());
                    }
                });
            }
        }
        return this.f177054f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public SimpleType m153016I0(SimpleType simpleType) {
        return (simpleType == null || this.f177053d.m157377k()) ? simpleType : (SimpleType) m153015G0().m157380p(simpleType, Variance.INVARIANT);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX INFO: renamed from: p0 */
    private static /* synthetic */ void m153017p0(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 8 || i3 == 10 || i3 == 13 || i3 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 8 || i3 == 10 || i3 == 13 || i3 == 23) ? 3 : 2];
        if (i3 == 2) {
            objArr[0] = "typeArguments";
        } else if (i3 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i3 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 == 8) {
            objArr[0] = "typeArguments";
        } else if (i3 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i3 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i3) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6 || i3 == 8 || i3 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i3 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i3 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 5 && i3 != 6 && i3 != 8 && i3 != 10 && i3 != 13 && i3 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F */
    public MemberScope mo152681F() {
        MemberScope memberScopeMo152681F = this.f177052c.mo152681F();
        if (memberScopeMo152681F == null) {
            m153017p0(28);
        }
        return memberScopeMo152681F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public boolean mo152510F0() {
        return this.f177052c.mo152510F0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public MemberScope mo152682G() {
        MemberScope memberScopeMo152530o0 = mo152530o0(DescriptorUtilsKt.m156626o(DescriptorUtils.m156359g(this.f177052c)));
        if (memberScopeMo152530o0 == null) {
            m153017p0(12);
        }
        return memberScopeMo152530o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo152680c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m153017p0(23);
        }
        return typeSubstitutor.m157377k() ? this : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.m157369h(typeSubstitutor.m157376j(), m153015G0().m157376j()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: S */
    public MemberScope mo152878S(TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            m153017p0(5);
        }
        if (kotlinTypeRefiner == null) {
            m153017p0(6);
        }
        MemberScope memberScopeMo152878S = this.f177052c.mo152878S(typeSubstitution, kotlinTypeRefiner);
        if (!this.f177053d.m157377k()) {
            return new SubstitutingScope(memberScopeMo152878S, m153015G0());
        }
        if (memberScopeMo152878S == null) {
            m153017p0(7);
        }
        return memberScopeMo152878S;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: U */
    public ReceiverParameterDescriptor mo152683U() {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.mo152692a(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo152665a() {
        ClassDescriptor classDescriptorMo152665a = this.f177052c.mo152665a();
        if (classDescriptorMo152665a == null) {
            m153017p0(21);
        }
        return classDescriptorMo152665a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo152520b() {
        DeclarationDescriptor declarationDescriptorMo152520b = this.f177052c.mo152520b();
        if (declarationDescriptorMo152520b == null) {
            m153017p0(22);
        }
        return declarationDescriptorMo152520b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    /* JADX INFO: renamed from: f */
    public SourceElement mo152521f() {
        SourceElement sourceElement = SourceElement.f176800a;
        if (sourceElement == null) {
            m153017p0(29);
        }
        return sourceElement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: f0 */
    public ValueClassRepresentation mo152522f0() {
        ValueClassRepresentation valueClassRepresentationMo152522f0 = this.f177052c.mo152522f0();
        if (valueClassRepresentationMo152522f0 == null) {
            return null;
        }
        return valueClassRepresentationMo152522f0.m152832b(new Function1<SimpleType, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.LazySubstitutingClassDescriptor.2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SimpleType invoke(SimpleType simpleType) {
                return LazySubstitutingClassDescriptor.this.m153016I0(simpleType);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection mo152523g() {
        Collection<ClassConstructorDescriptor> collectionMo152523g = this.f177052c.mo152523g();
        ArrayList arrayList = new ArrayList(collectionMo152523g.size());
        for (ClassConstructorDescriptor classConstructorDescriptor : collectionMo152523g) {
            arrayList.add(((ClassConstructorDescriptor) classConstructorDescriptor.mo152741l().mo152751i(classConstructorDescriptor.mo152665a()).mo152759q(classConstructorDescriptor.mo152525i()).mo152758p(classConstructorDescriptor.getVisibility()).mo152761s(classConstructorDescriptor.getKind()).mo152752j(false).build()).mo152680c(m153015G0()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        Annotations annotations = this.f177052c.getAnnotations();
        if (annotations == null) {
            m153017p0(19);
        }
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        ClassKind kind = this.f177052c.getKind();
        if (kind == null) {
            m153017p0(25);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        Name name = this.f177052c.getName();
        if (name == null) {
            m153017p0(20);
        }
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility visibility = this.f177052c.getVisibility();
        if (visibility == null) {
            m153017p0(27);
        }
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: h0 */
    public boolean mo152524h0() {
        return this.f177052c.mo152524h0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: i */
    public Modality mo152525i() {
        Modality modalityMo152525i = this.f177052c.mo152525i();
        if (modalityMo152525i == null) {
            m153017p0(26);
        }
        return modalityMo152525i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: i0 */
    public List mo152684i0() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m153017p0(17);
        }
        return listEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f177052c.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return this.f177052c.isInline();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: k0 */
    public boolean mo152526k0() {
        return this.f177052c.mo152526k0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    public TypeConstructor mo152527m() {
        TypeConstructor typeConstructorMo152527m = this.f177052c.mo152527m();
        if (this.f177053d.m157377k()) {
            if (typeConstructorMo152527m == null) {
                m153017p0(0);
            }
            return typeConstructorMo152527m;
        }
        if (this.f177057i == null) {
            TypeSubstitutor typeSubstitutorM153015G0 = m153015G0();
            Collection collectionMo152897i = typeConstructorMo152527m.mo152897i();
            ArrayList arrayList = new ArrayList(collectionMo152897i.size());
            Iterator it = collectionMo152897i.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorM153015G0.m157380p((KotlinType) it.next(), Variance.INVARIANT));
            }
            this.f177057i = new ClassTypeConstructorImpl(this, this.f177055g, arrayList, LockBasedStorageManager.f179697e);
        }
        TypeConstructor typeConstructor = this.f177057i;
        if (typeConstructor == null) {
            m153017p0(1);
        }
        return typeConstructor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: m0 */
    public boolean mo152528m0() {
        return this.f177052c.mo152528m0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: n */
    public Collection mo152529n() {
        Collection collectionMo152529n = this.f177052c.mo152529n();
        if (collectionMo152529n == null) {
            m153017p0(31);
        }
        return collectionMo152529n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: o0 */
    public MemberScope mo152530o0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m153017p0(13);
        }
        MemberScope memberScopeMo152530o0 = this.f177052c.mo152530o0(kotlinTypeRefiner);
        if (!this.f177053d.m157377k()) {
            return new SubstitutingScope(memberScopeMo152530o0, m153015G0());
        }
        if (memberScopeMo152530o0 == null) {
            m153017p0(14);
        }
        return memberScopeMo152530o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        return this.f177052c.mo152531q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public SimpleType mo152678r() {
        SimpleType simpleTypeM157230k = KotlinTypeFactory.m157230k(DefaultTypeAttributeTranslator.f179769a.mo157172a(getAnnotations(), null, null), mo152527m(), TypeUtils.m157392g(mo152527m().getParameters()), false, mo152682G());
        if (simpleTypeM157230k == null) {
            m153017p0(16);
        }
        return simpleTypeM157230k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: r0 */
    public MemberScope mo152532r0() {
        MemberScope memberScopeMo152532r0 = this.f177052c.mo152532r0();
        if (memberScopeMo152532r0 == null) {
            m153017p0(15);
        }
        return memberScopeMo152532r0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: s */
    public List mo152533s() {
        m153015G0();
        List list = this.f177056h;
        if (list == null) {
            m153017p0(30);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public ClassDescriptor mo152534s0() {
        return this.f177052c.mo152534s0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: t */
    public boolean mo152535t() {
        return this.f177052c.mo152535t();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: v0 */
    public MemberScope mo152685v0(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m153017p0(10);
        }
        MemberScope memberScopeMo152878S = mo152878S(typeSubstitution, DescriptorUtilsKt.m156626o(DescriptorUtils.m156359g(this)));
        if (memberScopeMo152878S == null) {
            m153017p0(11);
        }
        return memberScopeMo152878S;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: w */
    public boolean mo152536w() {
        return this.f177052c.mo152536w();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: y */
    public ClassConstructorDescriptor mo152537y() {
        return this.f177052c.mo152537y();
    }
}
