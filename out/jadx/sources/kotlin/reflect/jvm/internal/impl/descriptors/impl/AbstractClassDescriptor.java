package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: c */
    private final Name f176928c;

    /* JADX INFO: renamed from: d */
    protected final NotNullLazyValue f176929d;

    /* JADX INFO: renamed from: f */
    private final NotNullLazyValue f176930f;

    /* JADX INFO: renamed from: g */
    private final NotNullLazyValue f176931g;

    public AbstractClassDescriptor(StorageManager storageManager, Name name) {
        if (storageManager == null) {
            m152876p0(0);
        }
        if (name == null) {
            m152876p0(1);
        }
        this.f176928c = name;
        this.f176929d = storageManager.mo157058e(new Function0<SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SimpleType invoke() {
                AbstractClassDescriptor abstractClassDescriptor = AbstractClassDescriptor.this;
                return TypeUtils.m157406u(abstractClassDescriptor, abstractClassDescriptor.mo152682G(), new Function1<KotlinTypeRefiner, SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor.1.1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public SimpleType invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                        ClassifierDescriptor classifierDescriptorMo157501f = kotlinTypeRefiner.mo157501f(AbstractClassDescriptor.this);
                        if (classifierDescriptorMo157501f == null) {
                            return (SimpleType) AbstractClassDescriptor.this.f176929d.invoke();
                        }
                        if (classifierDescriptorMo157501f instanceof TypeAliasDescriptor) {
                            return KotlinTypeFactory.m157221b((TypeAliasDescriptor) classifierDescriptorMo157501f, TypeUtils.m157392g(classifierDescriptorMo157501f.mo152527m().getParameters()));
                        }
                        return classifierDescriptorMo157501f instanceof ModuleAwareClassDescriptor ? TypeUtils.m157407v(classifierDescriptorMo157501f.mo152527m().mo152895a(kotlinTypeRefiner), ((ModuleAwareClassDescriptor) classifierDescriptorMo157501f).mo152530o0(kotlinTypeRefiner), this) : classifierDescriptorMo157501f.mo152678r();
                    }
                });
            }
        });
        this.f176930f = storageManager.mo157058e(new Function0<MemberScope>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor.2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public MemberScope invoke() {
                return new InnerClassesScopeWrapper(AbstractClassDescriptor.this.mo152682G());
            }
        });
        this.f176931g = storageManager.mo157058e(new Function0<ReceiverParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor.3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ReceiverParameterDescriptor invoke() {
                return new LazyClassReceiverParameterDescriptor(AbstractClassDescriptor.this);
            }
        });
    }

    /* JADX INFO: renamed from: p0 */
    private static /* synthetic */ void m152876p0(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6 || i3 == 9 || i3 == 12 || i3 == 14 || i3 == 16 || i3 == 17 || i3 == 19 || i3 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6 || i3 == 9 || i3 == 12 || i3 == 14 || i3 == 16 || i3 == 17 || i3 == 19 || i3 == 20) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i3 == 2) {
            objArr[1] = "getName";
        } else if (i3 == 3) {
            objArr[1] = "getOriginal";
        } else if (i3 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i3 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i3 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i3 == 9 || i3 == 12 || i3 == 14 || i3 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i3 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i3 == 19) {
            objArr[1] = "substitute";
        } else if (i3 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i3) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 4 && i3 != 5 && i3 != 6 && i3 != 9 && i3 != 12 && i3 != 14 && i3 != 16 && i3 != 17 && i3 != 19 && i3 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: E0 */
    public ClassDescriptor mo152680c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m152876p0(18);
        }
        return typeSubstitutor.m157377k() ? this : new LazySubstitutingClassDescriptor(this, typeSubstitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F */
    public MemberScope mo152681F() {
        MemberScope memberScope = (MemberScope) this.f176930f.invoke();
        if (memberScope == null) {
            m152876p0(4);
        }
        return memberScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public MemberScope mo152682G() {
        MemberScope memberScopeMo152530o0 = mo152530o0(DescriptorUtilsKt.m156626o(DescriptorUtils.m156359g(this)));
        if (memberScopeMo152530o0 == null) {
            m152876p0(17);
        }
        return memberScopeMo152530o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: S */
    public MemberScope mo152878S(TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            m152876p0(10);
        }
        if (kotlinTypeRefiner == null) {
            m152876p0(11);
        }
        if (!typeSubstitution.mo153874f()) {
            return new SubstitutingScope(mo152530o0(kotlinTypeRefiner), TypeSubstitutor.m157368g(typeSubstitution));
        }
        MemberScope memberScopeMo152530o0 = mo152530o0(kotlinTypeRefiner);
        if (memberScopeMo152530o0 == null) {
            m152876p0(12);
        }
        return memberScopeMo152530o0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: U */
    public ReceiverParameterDescriptor mo152683U() {
        ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) this.f176931g.invoke();
        if (receiverParameterDescriptor == null) {
            m152876p0(5);
        }
        return receiverParameterDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.mo152692a(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo152665a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        Name name = this.f176928c;
        if (name == null) {
            m152876p0(2);
        }
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: i0 */
    public List mo152684i0() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m152876p0(6);
        }
        return listEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public SimpleType mo152678r() {
        SimpleType simpleType = (SimpleType) this.f176929d.invoke();
        if (simpleType == null) {
            m152876p0(20);
        }
        return simpleType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: v0 */
    public MemberScope mo152685v0(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m152876p0(15);
        }
        MemberScope memberScopeMo152878S = mo152878S(typeSubstitution, DescriptorUtilsKt.m156626o(DescriptorUtils.m156359g(this)));
        if (memberScopeMo152878S == null) {
            m152876p0(16);
        }
        return memberScopeMo152878S;
    }
}
