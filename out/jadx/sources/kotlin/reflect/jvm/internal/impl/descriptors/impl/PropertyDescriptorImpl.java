package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes13.dex */
public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor {

    /* JADX INFO: renamed from: A */
    private PropertySetterDescriptor f177100A;

    /* JADX INFO: renamed from: B */
    private boolean f177101B;

    /* JADX INFO: renamed from: C */
    private FieldDescriptor f177102C;

    /* JADX INFO: renamed from: D */
    private FieldDescriptor f177103D;

    /* JADX INFO: renamed from: k */
    private final Modality f177104k;

    /* JADX INFO: renamed from: l */
    private DescriptorVisibility f177105l;

    /* JADX INFO: renamed from: m */
    private Collection f177106m;

    /* JADX INFO: renamed from: n */
    private final PropertyDescriptor f177107n;

    /* JADX INFO: renamed from: o */
    private final CallableMemberDescriptor.Kind f177108o;

    /* JADX INFO: renamed from: p */
    private final boolean f177109p;

    /* JADX INFO: renamed from: q */
    private final boolean f177110q;

    /* JADX INFO: renamed from: r */
    private final boolean f177111r;

    /* JADX INFO: renamed from: s */
    private final boolean f177112s;

    /* JADX INFO: renamed from: t */
    private final boolean f177113t;

    /* JADX INFO: renamed from: u */
    private final boolean f177114u;

    /* JADX INFO: renamed from: v */
    private List f177115v;

    /* JADX INFO: renamed from: w */
    private ReceiverParameterDescriptor f177116w;

    /* JADX INFO: renamed from: x */
    private ReceiverParameterDescriptor f177117x;

    /* JADX INFO: renamed from: y */
    private List f177118y;

    /* JADX INFO: renamed from: z */
    private PropertyGetterDescriptorImpl f177119z;

    public class CopyConfiguration {

        /* JADX INFO: renamed from: a */
        private DeclarationDescriptor f177120a;

        /* JADX INFO: renamed from: b */
        private Modality f177121b;

        /* JADX INFO: renamed from: c */
        private DescriptorVisibility f177122c;

        /* JADX INFO: renamed from: f */
        private CallableMemberDescriptor.Kind f177125f;

        /* JADX INFO: renamed from: i */
        private ReceiverParameterDescriptor f177128i;

        /* JADX INFO: renamed from: k */
        private Name f177130k;

        /* JADX INFO: renamed from: l */
        private KotlinType f177131l;

        /* JADX INFO: renamed from: d */
        private PropertyDescriptor f177123d = null;

        /* JADX INFO: renamed from: e */
        private boolean f177124e = false;

        /* JADX INFO: renamed from: g */
        private TypeSubstitution f177126g = TypeSubstitution.f179882b;

        /* JADX INFO: renamed from: h */
        private boolean f177127h = true;

        /* JADX INFO: renamed from: j */
        private List f177129j = null;

        public CopyConfiguration() {
            this.f177120a = PropertyDescriptorImpl.this.mo152520b();
            this.f177121b = PropertyDescriptorImpl.this.mo152525i();
            this.f177122c = PropertyDescriptorImpl.this.getVisibility();
            this.f177125f = PropertyDescriptorImpl.this.getKind();
            this.f177128i = PropertyDescriptorImpl.this.f177116w;
            this.f177130k = PropertyDescriptorImpl.this.getName();
            this.f177131l = PropertyDescriptorImpl.this.getType();
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m153083a(int i3) {
            String str = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 5 || i3 == 7 || i3 == 9 || i3 == 11 || i3 == 19 || i3 == 13 || i3 == 14 || i3 == 16 || i3 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i3 == 1 || i3 == 2 || i3 == 3 || i3 == 5 || i3 == 7 || i3 == 9 || i3 == 11 || i3 == 19 || i3 == 13 || i3 == 14 || i3 == 16 || i3 == 17) ? 2 : 3];
            switch (i3) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i3 == 1) {
                objArr[1] = "setOwner";
            } else if (i3 == 2) {
                objArr[1] = "setOriginal";
            } else if (i3 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i3 == 5) {
                objArr[1] = "setReturnType";
            } else if (i3 == 7) {
                objArr[1] = "setModality";
            } else if (i3 == 9) {
                objArr[1] = "setVisibility";
            } else if (i3 == 11) {
                objArr[1] = "setKind";
            } else if (i3 == 19) {
                objArr[1] = "setName";
            } else if (i3 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i3 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i3 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i3 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i3) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 5 && i3 != 7 && i3 != 9 && i3 != 11 && i3 != 19 && i3 != 13 && i3 != 14 && i3 != 16 && i3 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: n */
        public PropertyDescriptor m153096n() {
            return PropertyDescriptorImpl.this.m153073N0(this);
        }

        /* JADX INFO: renamed from: o */
        PropertyGetterDescriptor m153097o() {
            PropertyDescriptor propertyDescriptor = this.f177123d;
            if (propertyDescriptor == null) {
                return null;
            }
            return propertyDescriptor.getGetter();
        }

        /* JADX INFO: renamed from: p */
        PropertySetterDescriptor m153098p() {
            PropertyDescriptor propertyDescriptor = this.f177123d;
            if (propertyDescriptor == null) {
                return null;
            }
            return propertyDescriptor.getSetter();
        }

        /* JADX INFO: renamed from: q */
        public CopyConfiguration m153099q(boolean z2) {
            this.f177127h = z2;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public CopyConfiguration m153100r(CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                m153083a(10);
            }
            this.f177125f = kind;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public CopyConfiguration m153101s(Modality modality) {
            if (modality == null) {
                m153083a(6);
            }
            this.f177121b = modality;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public CopyConfiguration m153102t(CallableMemberDescriptor callableMemberDescriptor) {
            this.f177123d = (PropertyDescriptor) callableMemberDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public CopyConfiguration m153103u(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m153083a(0);
            }
            this.f177120a = declarationDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public CopyConfiguration m153104v(TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                m153083a(15);
            }
            this.f177126g = typeSubstitution;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public CopyConfiguration m153105w(DescriptorVisibility descriptorVisibility) {
            if (descriptorVisibility == null) {
                m153083a(8);
            }
            this.f177122c = descriptorVisibility;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected PropertyDescriptorImpl(DeclarationDescriptor declarationDescriptor, PropertyDescriptor propertyDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z2, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        super(declarationDescriptor, annotations, name, null, z2, sourceElement);
        if (declarationDescriptor == null) {
            m153066S(0);
        }
        if (annotations == null) {
            m153066S(1);
        }
        if (modality == null) {
            m153066S(2);
        }
        if (descriptorVisibility == null) {
            m153066S(3);
        }
        if (name == null) {
            m153066S(4);
        }
        if (kind == null) {
            m153066S(5);
        }
        if (sourceElement == null) {
            m153066S(6);
        }
        this.f177106m = null;
        this.f177115v = Collections.emptyList();
        this.f177104k = modality;
        this.f177105l = descriptorVisibility;
        this.f177107n = propertyDescriptor == null ? this : propertyDescriptor;
        this.f177108o = kind;
        this.f177109p = z3;
        this.f177110q = z4;
        this.f177111r = z5;
        this.f177112s = z6;
        this.f177113t = z7;
        this.f177114u = z8;
    }

    /* JADX INFO: renamed from: L0 */
    public static PropertyDescriptorImpl m153063L0(DeclarationDescriptor declarationDescriptor, Annotations annotations, Modality modality, DescriptorVisibility descriptorVisibility, boolean z2, Name name, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        if (declarationDescriptor == null) {
            m153066S(7);
        }
        if (annotations == null) {
            m153066S(8);
        }
        if (modality == null) {
            m153066S(9);
        }
        if (descriptorVisibility == null) {
            m153066S(10);
        }
        if (name == null) {
            m153066S(11);
        }
        if (kind == null) {
            m153066S(12);
        }
        if (sourceElement == null) {
            m153066S(13);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, null, annotations, modality, descriptorVisibility, z2, name, kind, sourceElement, z3, z4, z5, z6, z7, z8);
    }

    /* JADX INFO: renamed from: P0 */
    private SourceElement m153064P0(boolean z2, PropertyDescriptor propertyDescriptor) {
        SourceElement sourceElementMo152521f;
        if (z2) {
            if (propertyDescriptor == null) {
                propertyDescriptor = mo152665a();
            }
            sourceElementMo152521f = propertyDescriptor.mo152521f();
        } else {
            sourceElementMo152521f = SourceElement.f176800a;
        }
        if (sourceElementMo152521f == null) {
            m153066S(28);
        }
        return sourceElementMo152521f;
    }

    /* JADX INFO: renamed from: Q0 */
    private static FunctionDescriptor m153065Q0(TypeSubstitutor typeSubstitutor, PropertyAccessorDescriptor propertyAccessorDescriptor) {
        if (typeSubstitutor == null) {
            m153066S(30);
        }
        if (propertyAccessorDescriptor == null) {
            m153066S(31);
        }
        if (propertyAccessorDescriptor.mo152742x0() != null) {
            return propertyAccessorDescriptor.mo152742x0().mo152680c(typeSubstitutor);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153066S(int i3) {
        String str;
        int i4;
        if (i3 != 28 && i3 != 38 && i3 != 39 && i3 != 41 && i3 != 42) {
            switch (i3) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 28 && i3 != 38 && i3 != 39 && i3 != 41 && i3 != 42) {
            switch (i3) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i4 = 2;
                    break;
                default:
                    i4 = 3;
                    break;
            }
        } else {
            i4 = 2;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case C24020c9.f164483J /* 35 */:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i3 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i3 == 38) {
            objArr[1] = "getOriginal";
        } else if (i3 == 39) {
            objArr[1] = "getKind";
        } else if (i3 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i3 != 42) {
            switch (i3) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 28 && i3 != 38 && i3 != 39 && i3 != 41 && i3 != 42) {
            switch (i3) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: V0 */
    private static DescriptorVisibility m153067V0(DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind) {
        return (kind == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && DescriptorVisibilities.m152715g(descriptorVisibility.mo152704f())) ? DescriptorVisibilities.f176749h : descriptorVisibility;
    }

    /* JADX INFO: renamed from: a1 */
    private static ReceiverParameterDescriptor m153068a1(TypeSubstitutor typeSubstitutor, PropertyDescriptor propertyDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType kotlinTypeM157380p = typeSubstitutor.m157380p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinTypeM157380p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor, new ContextReceiver(propertyDescriptor, kotlinTypeM157380p, ((ImplicitContextReceiver) receiverParameterDescriptor.getValue()).mo156731a(), receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    /* JADX INFO: renamed from: b1 */
    private static ReceiverParameterDescriptor m153069b1(TypeSubstitutor typeSubstitutor, PropertyDescriptor propertyDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType kotlinTypeM157380p = typeSubstitutor.m157380p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinTypeM157380p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor, new ExtensionReceiver(propertyDescriptor, kotlinTypeM157380p, receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: A0 */
    public List mo152663A0() {
        List list = this.f177115v;
        if (list == null) {
            m153066S(22);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* JADX INFO: renamed from: B0 */
    public boolean mo152839B0() {
        return this.f177109p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* JADX INFO: renamed from: C */
    public FieldDescriptor mo152809C() {
        return this.f177103D;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor mo152672d0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z2) {
        PropertyDescriptor propertyDescriptorM153096n = m153078U0().m153103u(declarationDescriptor).m153102t(null).m153101s(modality).m153105w(descriptorVisibility).m153100r(kind).m153099q(z2).m153096n();
        if (propertyDescriptorM153096n == null) {
            m153066S(42);
        }
        return propertyDescriptorM153096n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: M */
    public Object mo152664M(CallableDescriptor.UserDataKey userDataKey) {
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    protected PropertyDescriptorImpl mo153072M0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, PropertyDescriptor propertyDescriptor, CallableMemberDescriptor.Kind kind, Name name, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m153066S(32);
        }
        if (modality == null) {
            m153066S(33);
        }
        if (descriptorVisibility == null) {
            m153066S(34);
        }
        if (kind == null) {
            m153066S(35);
        }
        if (name == null) {
            m153066S(36);
        }
        if (sourceElement == null) {
            m153066S(37);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, propertyDescriptor, getAnnotations(), modality, descriptorVisibility, mo152838B(), name, kind, sourceElement, mo152839B0(), isConst(), mo152531q0(), mo152524h0(), isExternal(), mo152841W());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* JADX INFO: renamed from: N */
    public FieldDescriptor mo152810N() {
        return this.f177102C;
    }

    /* JADX INFO: renamed from: N0 */
    protected PropertyDescriptor m153073N0(CopyConfiguration copyConfiguration) {
        ReceiverParameterDescriptor receiverParameterDescriptor;
        Function0 function0;
        if (copyConfiguration == null) {
            m153066S(29);
        }
        PropertyDescriptorImpl propertyDescriptorImplMo153072M0 = mo153072M0(copyConfiguration.f177120a, copyConfiguration.f177121b, copyConfiguration.f177122c, copyConfiguration.f177123d, copyConfiguration.f177125f, copyConfiguration.f177130k, m153064P0(copyConfiguration.f177124e, copyConfiguration.f177123d));
        List typeParameters = copyConfiguration.f177129j == null ? getTypeParameters() : copyConfiguration.f177129j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM157183b = DescriptorSubstitutor.m157183b(typeParameters, copyConfiguration.f177126g, propertyDescriptorImplMo153072M0, arrayList);
        KotlinType kotlinType = copyConfiguration.f177131l;
        KotlinType kotlinTypeM157380p = typeSubstitutorM157183b.m157380p(kotlinType, Variance.OUT_VARIANCE);
        if (kotlinTypeM157380p == null) {
            return null;
        }
        KotlinType kotlinTypeM157380p2 = typeSubstitutorM157183b.m157380p(kotlinType, Variance.IN_VARIANCE);
        if (kotlinTypeM157380p2 != null) {
            propertyDescriptorImplMo153072M0.mo153079W0(kotlinTypeM157380p2);
        }
        ReceiverParameterDescriptor receiverParameterDescriptor2 = copyConfiguration.f177128i;
        if (receiverParameterDescriptor2 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo152680c = receiverParameterDescriptor2.mo152680c(typeSubstitutorM157183b);
            if (receiverParameterDescriptorMo152680c == null) {
                return null;
            }
            receiverParameterDescriptor = receiverParameterDescriptorMo152680c;
        } else {
            receiverParameterDescriptor = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = this.f177117x;
        ReceiverParameterDescriptor receiverParameterDescriptorM153069b1 = receiverParameterDescriptor3 != null ? m153069b1(typeSubstitutorM157183b, propertyDescriptorImplMo153072M0, receiverParameterDescriptor3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f177115v.iterator();
        while (it.hasNext()) {
            ReceiverParameterDescriptor receiverParameterDescriptorM153068a1 = m153068a1(typeSubstitutorM157183b, propertyDescriptorImplMo153072M0, (ReceiverParameterDescriptor) it.next());
            if (receiverParameterDescriptorM153068a1 != null) {
                arrayList2.add(receiverParameterDescriptorM153068a1);
            }
        }
        propertyDescriptorImplMo153072M0.m153081Y0(kotlinTypeM157380p, arrayList, receiverParameterDescriptor, receiverParameterDescriptorM153069b1, arrayList2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f177119z == null ? null : new PropertyGetterDescriptorImpl(propertyDescriptorImplMo153072M0, this.f177119z.getAnnotations(), copyConfiguration.f177121b, m153067V0(this.f177119z.getVisibility(), copyConfiguration.f177125f), this.f177119z.mo152807X(), this.f177119z.isExternal(), this.f177119z.isInline(), copyConfiguration.f177125f, copyConfiguration.m153097o(), SourceElement.f176800a);
        if (propertyGetterDescriptorImpl != null) {
            KotlinType returnType = this.f177119z.getReturnType();
            propertyGetterDescriptorImpl.m153060J0(m153065Q0(typeSubstitutorM157183b, this.f177119z));
            propertyGetterDescriptorImpl.m153108M0(returnType != null ? typeSubstitutorM157183b.m157380p(returnType, Variance.OUT_VARIANCE) : null);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = this.f177100A == null ? null : new PropertySetterDescriptorImpl(propertyDescriptorImplMo153072M0, this.f177100A.getAnnotations(), copyConfiguration.f177121b, m153067V0(this.f177100A.getVisibility(), copyConfiguration.f177125f), this.f177100A.mo152807X(), this.f177100A.isExternal(), this.f177100A.isInline(), copyConfiguration.f177125f, copyConfiguration.m153098p(), SourceElement.f176800a);
        if (propertySetterDescriptorImpl != null) {
            List listM152957L0 = FunctionDescriptorImpl.m152957L0(propertySetterDescriptorImpl, this.f177100A.mo152669h(), typeSubstitutorM157183b, false, false, null);
            if (listM152957L0 == null) {
                propertyDescriptorImplMo153072M0.m153080X0(true);
                listM152957L0 = Collections.singletonList(PropertySetterDescriptorImpl.m153109L0(propertySetterDescriptorImpl, DescriptorUtilsKt.m156621j(copyConfiguration.f177120a).m152425H(), ((ValueParameterDescriptor) this.f177100A.mo152669h().get(0)).getAnnotations()));
            }
            if (listM152957L0.size() != 1) {
                throw new IllegalStateException();
            }
            propertySetterDescriptorImpl.m153060J0(m153065Q0(typeSubstitutorM157183b, this.f177100A));
            propertySetterDescriptorImpl.m153112N0((ValueParameterDescriptor) listM152957L0.get(0));
        }
        FieldDescriptor fieldDescriptor = this.f177102C;
        FieldDescriptorImpl fieldDescriptorImpl = fieldDescriptor == null ? null : new FieldDescriptorImpl(fieldDescriptor.getAnnotations(), propertyDescriptorImplMo153072M0);
        FieldDescriptor fieldDescriptor2 = this.f177103D;
        propertyDescriptorImplMo153072M0.m153076S0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, fieldDescriptorImpl, fieldDescriptor2 != null ? new FieldDescriptorImpl(fieldDescriptor2.getAnnotations(), propertyDescriptorImplMo153072M0) : null);
        if (copyConfiguration.f177127h) {
            SmartSet smartSetM157730b = SmartSet.m157730b();
            Iterator it2 = mo152667e().iterator();
            while (it2.hasNext()) {
                smartSetM157730b.add(((PropertyDescriptor) it2.next()).mo152680c(typeSubstitutorM157183b));
            }
            propertyDescriptorImplMo153072M0.mo152671Q(smartSetM157730b);
        }
        if (isConst() && (function0 = this.f177164j) != null) {
            propertyDescriptorImplMo153072M0.m153152H0(this.f177163i, function0);
        }
        return propertyDescriptorImplMo153072M0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public PropertyGetterDescriptorImpl getGetter() {
        return this.f177119z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* JADX INFO: renamed from: Q */
    public void mo152671Q(Collection collection) {
        if (collection == null) {
            m153066S(40);
        }
        this.f177106m = collection;
    }

    /* JADX INFO: renamed from: R0 */
    public void m153075R0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor) {
        m153076S0(propertyGetterDescriptorImpl, propertySetterDescriptor, null, null);
    }

    /* JADX INFO: renamed from: S0 */
    public void m153076S0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor, FieldDescriptor fieldDescriptor, FieldDescriptor fieldDescriptor2) {
        this.f177119z = propertyGetterDescriptorImpl;
        this.f177100A = propertySetterDescriptor;
        this.f177102C = fieldDescriptor;
        this.f177103D = fieldDescriptor2;
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m153077T0() {
        return this.f177101B;
    }

    /* JADX INFO: renamed from: U0 */
    public CopyConfiguration m153078U0() {
        return new CopyConfiguration();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: V */
    public Object mo152675V(DeclarationDescriptorVisitor declarationDescriptorVisitor, Object obj) {
        return declarationDescriptorVisitor.mo152014c(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptorWithAccessors
    /* JADX INFO: renamed from: W */
    public boolean mo152841W() {
        return this.f177114u;
    }

    /* JADX INFO: renamed from: W0 */
    public void mo153079W0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m153066S(14);
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m153080X0(boolean z2) {
        this.f177101B = z2;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m153081Y0(KotlinType kotlinType, List list, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List list2) {
        if (kotlinType == null) {
            m153066S(17);
        }
        if (list == null) {
            m153066S(18);
        }
        if (list2 == null) {
            m153066S(19);
        }
        m153150G0(kotlinType);
        this.f177118y = new ArrayList(list);
        this.f177117x = receiverParameterDescriptor2;
        this.f177116w = receiverParameterDescriptor;
        this.f177115v = list2;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m153082Z0(DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m153066S(20);
        }
        this.f177105l = descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public PropertyDescriptor mo152665a() {
        PropertyDescriptor propertyDescriptor = this.f177107n;
        PropertyDescriptor propertyDescriptorMo152665a = propertyDescriptor == this ? this : propertyDescriptor.mo152665a();
        if (propertyDescriptorMo152665a == null) {
            m153066S(38);
        }
        return propertyDescriptorMo152665a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo152666b0() {
        return this.f177116w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: c */
    public PropertyDescriptor mo152680c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m153066S(27);
        }
        return typeSubstitutor.m157377k() ? this : m153078U0().m153104v(typeSubstitutor.m157376j()).m153102t(mo152665a()).m153096n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection mo152667e() {
        Collection collectionEmptyList = this.f177106m;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m153066S(41);
        }
        return collectionEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo152668e0() {
        return this.f177117x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.f177108o;
        if (kind == null) {
            m153066S(39);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        KotlinType type = getType();
        if (type == null) {
            m153066S(23);
        }
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    public PropertySetterDescriptor getSetter() {
        return this.f177100A;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public List getTypeParameters() {
        List list = this.f177118y;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = this.f177105l;
        if (descriptorVisibility == null) {
            m153066S(25);
        }
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: h0 */
    public boolean mo152524h0() {
        return this.f177112s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: i */
    public Modality mo152525i() {
        Modality modality = this.f177104k;
        if (modality == null) {
            m153066S(24);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    public boolean isConst() {
        return this.f177110q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f177113t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        return this.f177111r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* JADX INFO: renamed from: u */
    public List mo152811u() {
        ArrayList arrayList = new ArrayList(2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f177119z;
        if (propertyGetterDescriptorImpl != null) {
            arrayList.add(propertyGetterDescriptorImpl);
        }
        PropertySetterDescriptor propertySetterDescriptor = this.f177100A;
        if (propertySetterDescriptor != null) {
            arrayList.add(propertySetterDescriptor);
        }
        return arrayList;
    }
}
