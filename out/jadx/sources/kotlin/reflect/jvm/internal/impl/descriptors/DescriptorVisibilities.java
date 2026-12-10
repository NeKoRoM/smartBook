package kotlin.reflect.jvm.internal.impl.descriptors;

import com.json.C13588if;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes10.dex */
public class DescriptorVisibilities {

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility f176742a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorVisibility f176743b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorVisibility f176744c;

    /* JADX INFO: renamed from: d */
    public static final DescriptorVisibility f176745d;

    /* JADX INFO: renamed from: e */
    public static final DescriptorVisibility f176746e;

    /* JADX INFO: renamed from: f */
    public static final DescriptorVisibility f176747f;

    /* JADX INFO: renamed from: g */
    public static final DescriptorVisibility f176748g;

    /* JADX INFO: renamed from: h */
    public static final DescriptorVisibility f176749h;

    /* JADX INFO: renamed from: i */
    public static final DescriptorVisibility f176750i;

    /* JADX INFO: renamed from: j */
    public static final Set f176751j;

    /* JADX INFO: renamed from: k */
    private static final Map f176752k;

    /* JADX INFO: renamed from: l */
    public static final DescriptorVisibility f176753l;

    /* JADX INFO: renamed from: m */
    private static final ReceiverValue f176754m;

    /* JADX INFO: renamed from: n */
    public static final ReceiverValue f176755n;

    /* JADX INFO: renamed from: o */
    public static final ReceiverValue f176756o;

    /* JADX INFO: renamed from: p */
    private static final ModuleVisibilityHelper f176757p;

    /* JADX INFO: renamed from: q */
    private static final Map f176758q;

    static {
        DelegatedDescriptorVisibility delegatedDescriptorVisibility = new DelegatedDescriptorVisibility(Visibilities.Private.f176813c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.1
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152719g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 == 1) {
                    objArr[0] = "what";
                } else if (i3 != 2) {
                    objArr[0] = "descriptor";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
                if (i3 == 1 || i3 == 2) {
                    objArr[2] = C13588if.f100689k;
                } else {
                    objArr[2] = "hasContainingSourceFile";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            /* JADX INFO: renamed from: h */
            private boolean m152720h(DeclarationDescriptor declarationDescriptor) {
                if (declarationDescriptor == null) {
                    m152719g(0);
                }
                return DescriptorUtils.m156362j(declarationDescriptor) != SourceFile.f176801a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == 0) {
                    m152719g(1);
                }
                if (declarationDescriptor == null) {
                    m152719g(2);
                }
                if (DescriptorUtils.m156349J(declarationDescriptorWithVisibility) && m152720h(declarationDescriptor)) {
                    return DescriptorVisibilities.m152714f(declarationDescriptorWithVisibility, declarationDescriptor);
                }
                if (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) {
                    ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo152520b = ((ConstructorDescriptor) declarationDescriptorWithVisibility).mo152520b();
                    if (z2 && DescriptorUtils.m156346G(classifierDescriptorWithTypeParametersMo152520b) && DescriptorUtils.m156349J(classifierDescriptorWithTypeParametersMo152520b) && (declarationDescriptor instanceof ConstructorDescriptor) && DescriptorUtils.m156349J(declarationDescriptor.mo152520b()) && DescriptorVisibilities.m152714f(declarationDescriptorWithVisibility, declarationDescriptor)) {
                        return true;
                    }
                }
                while (declarationDescriptorWithVisibility != 0) {
                    declarationDescriptorWithVisibility = declarationDescriptorWithVisibility.mo152520b();
                    if (((declarationDescriptorWithVisibility instanceof ClassDescriptor) && !DescriptorUtils.m156376x(declarationDescriptorWithVisibility)) || (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor)) {
                        break;
                    }
                }
                if (declarationDescriptorWithVisibility == 0) {
                    return false;
                }
                while (declarationDescriptor != null) {
                    if (declarationDescriptorWithVisibility == declarationDescriptor) {
                        return true;
                    }
                    if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                        return (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor) && ((PackageFragmentDescriptor) declarationDescriptorWithVisibility).mo152790d().equals(((PackageFragmentDescriptor) declarationDescriptor).mo152790d()) && DescriptorUtils.m156354b(declarationDescriptor, declarationDescriptorWithVisibility);
                    }
                    declarationDescriptor = declarationDescriptor.mo152520b();
                }
                return false;
            }
        };
        f176742a = delegatedDescriptorVisibility;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility2 = new DelegatedDescriptorVisibility(Visibilities.PrivateToThis.f176814c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.2
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152722g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                DeclarationDescriptor declarationDescriptorM156369q;
                if (declarationDescriptorWithVisibility == null) {
                    m152722g(0);
                }
                if (declarationDescriptor == null) {
                    m152722g(1);
                }
                if (DescriptorVisibilities.f176742a.mo152721e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, z2)) {
                    if (receiverValue == DescriptorVisibilities.f176755n) {
                        return true;
                    }
                    if (receiverValue != DescriptorVisibilities.f176754m && (declarationDescriptorM156369q = DescriptorUtils.m156369q(declarationDescriptorWithVisibility, ClassDescriptor.class)) != null && (receiverValue instanceof ThisClassReceiver)) {
                        return ((ThisClassReceiver) receiverValue).mo156735k().mo152665a().equals(declarationDescriptorM156369q.mo152665a());
                    }
                }
                return false;
            }
        };
        f176743b = delegatedDescriptorVisibility2;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility3 = new DelegatedDescriptorVisibility(Visibilities.Protected.f176815c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.3
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152723g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 == 1) {
                    objArr[0] = "from";
                } else if (i3 == 2) {
                    objArr[0] = "whatDeclaration";
                } else if (i3 != 3) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "fromClass";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
                if (i3 == 2 || i3 == 3) {
                    objArr[2] = "doesReceiverFitForProtectedVisibility";
                } else {
                    objArr[2] = C13588if.f100689k;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            /* JADX INFO: renamed from: h */
            private boolean m152724h(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, ClassDescriptor classDescriptor) {
                if (declarationDescriptorWithVisibility == null) {
                    m152723g(2);
                }
                if (classDescriptor == null) {
                    m152723g(3);
                }
                if (receiverValue == DescriptorVisibilities.f176756o) {
                    return false;
                }
                if (!(declarationDescriptorWithVisibility instanceof CallableMemberDescriptor) || (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) || receiverValue == DescriptorVisibilities.f176755n) {
                    return true;
                }
                if (receiverValue == DescriptorVisibilities.f176754m || receiverValue == null) {
                    return false;
                }
                KotlinType kotlinTypeM156736b = receiverValue instanceof SuperCallReceiverValue ? ((SuperCallReceiverValue) receiverValue).m156736b() : receiverValue.getType();
                return DescriptorUtils.m156348I(kotlinTypeM156736b, classDescriptor) || DynamicTypesKt.m157190a(kotlinTypeM156736b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                ClassDescriptor classDescriptor;
                if (declarationDescriptorWithVisibility == null) {
                    m152723g(0);
                }
                if (declarationDescriptor == null) {
                    m152723g(1);
                }
                ClassDescriptor classDescriptor2 = (ClassDescriptor) DescriptorUtils.m156369q(declarationDescriptorWithVisibility, ClassDescriptor.class);
                ClassDescriptor classDescriptor3 = (ClassDescriptor) DescriptorUtils.m156370r(declarationDescriptor, ClassDescriptor.class, false);
                if (classDescriptor3 == null) {
                    return false;
                }
                if (classDescriptor2 != null && DescriptorUtils.m156376x(classDescriptor2) && (classDescriptor = (ClassDescriptor) DescriptorUtils.m156369q(classDescriptor2, ClassDescriptor.class)) != null && DescriptorUtils.m156347H(classDescriptor3, classDescriptor)) {
                    return true;
                }
                DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM156352M = DescriptorUtils.m156352M(declarationDescriptorWithVisibility);
                ClassDescriptor classDescriptor4 = (ClassDescriptor) DescriptorUtils.m156369q(declarationDescriptorWithVisibilityM156352M, ClassDescriptor.class);
                if (classDescriptor4 == null) {
                    return false;
                }
                if (DescriptorUtils.m156347H(classDescriptor3, classDescriptor4) && m152724h(receiverValue, declarationDescriptorWithVisibilityM156352M, classDescriptor3)) {
                    return true;
                }
                return mo152721e(receiverValue, declarationDescriptorWithVisibility, classDescriptor3.mo152520b(), z2);
            }
        };
        f176744c = delegatedDescriptorVisibility3;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility4 = new DelegatedDescriptorVisibility(Visibilities.Internal.f176810c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.4
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152725g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m152725g(0);
                }
                if (declarationDescriptor == null) {
                    m152725g(1);
                }
                if (DescriptorUtils.m156359g(declarationDescriptor).mo152771A(DescriptorUtils.m156359g(declarationDescriptorWithVisibility))) {
                    return DescriptorVisibilities.f176757p.mo157670a(declarationDescriptorWithVisibility, declarationDescriptor);
                }
                return false;
            }
        };
        f176745d = delegatedDescriptorVisibility4;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility5 = new DelegatedDescriptorVisibility(Visibilities.Public.f176816c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.5
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152726g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m152726g(0);
                }
                if (declarationDescriptor == null) {
                    m152726g(1);
                }
                return true;
            }
        };
        f176746e = delegatedDescriptorVisibility5;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility6 = new DelegatedDescriptorVisibility(Visibilities.Local.f176812c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.6
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152727g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m152727g(0);
                }
                if (declarationDescriptor == null) {
                    m152727g(1);
                }
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            }
        };
        f176747f = delegatedDescriptorVisibility6;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility7 = new DelegatedDescriptorVisibility(Visibilities.Inherited.f176809c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.7
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152728g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m152728g(0);
                }
                if (declarationDescriptor == null) {
                    m152728g(1);
                }
                throw new IllegalStateException("Visibility is unknown yet");
            }
        };
        f176748g = delegatedDescriptorVisibility7;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility8 = new DelegatedDescriptorVisibility(Visibilities.InvisibleFake.f176811c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.8
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152729g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m152729g(0);
                }
                if (declarationDescriptor == null) {
                    m152729g(1);
                }
                return false;
            }
        };
        f176749h = delegatedDescriptorVisibility8;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility9 = new DelegatedDescriptorVisibility(Visibilities.Unknown.f176817c) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.9
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m152730g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m152730g(0);
                }
                if (declarationDescriptor == null) {
                    m152730g(1);
                }
                return false;
            }
        };
        f176750i = delegatedDescriptorVisibility9;
        f176751j = Collections.unmodifiableSet(SetsKt.m151246i(delegatedDescriptorVisibility, delegatedDescriptorVisibility2, delegatedDescriptorVisibility4, delegatedDescriptorVisibility6));
        HashMap mapM157699e = CollectionsKt.m157699e(4);
        mapM157699e.put(delegatedDescriptorVisibility2, 0);
        mapM157699e.put(delegatedDescriptorVisibility, 0);
        mapM157699e.put(delegatedDescriptorVisibility4, 1);
        mapM157699e.put(delegatedDescriptorVisibility3, 1);
        mapM157699e.put(delegatedDescriptorVisibility5, 2);
        f176752k = Collections.unmodifiableMap(mapM157699e);
        f176753l = delegatedDescriptorVisibility5;
        f176754m = new ReceiverValue() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.10
            @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        f176755n = new ReceiverValue() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.11
            @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        f176756o = new ReceiverValue() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.12
            @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        Iterator it = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        f176757p = it.hasNext() ? (ModuleVisibilityHelper) it.next() : ModuleVisibilityHelper.EMPTY.f180134a;
        f176758q = new HashMap();
        m152717i(delegatedDescriptorVisibility);
        m152717i(delegatedDescriptorVisibility2);
        m152717i(delegatedDescriptorVisibility3);
        m152717i(delegatedDescriptorVisibility4);
        m152717i(delegatedDescriptorVisibility5);
        m152717i(delegatedDescriptorVisibility6);
        m152717i(delegatedDescriptorVisibility7);
        m152717i(delegatedDescriptorVisibility8);
        m152717i(delegatedDescriptorVisibility9);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m152709a(int i3) {
        String str = i3 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 16 ? 3 : 2];
        if (i3 != 1 && i3 != 3 && i3 != 5 && i3 != 7) {
            switch (i3) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i3 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i3) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = C13588if.f100689k;
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Integer m152712d(DescriptorVisibility descriptorVisibility, DescriptorVisibility descriptorVisibility2) {
        if (descriptorVisibility == null) {
            m152709a(12);
        }
        if (descriptorVisibility2 == null) {
            m152709a(13);
        }
        Integer numM152731a = descriptorVisibility.m152731a(descriptorVisibility2);
        if (numM152731a != null) {
            return numM152731a;
        }
        Integer numM152731a2 = descriptorVisibility2.m152731a(descriptorVisibility);
        if (numM152731a2 != null) {
            return Integer.valueOf(-numM152731a2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static DeclarationDescriptorWithVisibility m152713e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
        DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM152713e;
        if (declarationDescriptorWithVisibility == null) {
            m152709a(8);
        }
        if (declarationDescriptor == null) {
            m152709a(9);
        }
        for (DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) declarationDescriptorWithVisibility.mo152665a(); declarationDescriptorWithVisibility2 != null && declarationDescriptorWithVisibility2.getVisibility() != f176747f; declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) DescriptorUtils.m156369q(declarationDescriptorWithVisibility2, DeclarationDescriptorWithVisibility.class)) {
            if (!declarationDescriptorWithVisibility2.getVisibility().mo152721e(receiverValue, declarationDescriptorWithVisibility2, declarationDescriptor, z2)) {
                return declarationDescriptorWithVisibility2;
            }
        }
        if (!(declarationDescriptorWithVisibility instanceof TypeAliasConstructorDescriptor) || (declarationDescriptorWithVisibilityM152713e = m152713e(receiverValue, ((TypeAliasConstructorDescriptor) declarationDescriptorWithVisibility).mo153121E(), declarationDescriptor, z2)) == null) {
            return null;
        }
        return declarationDescriptorWithVisibilityM152713e;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m152714f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m152709a(6);
        }
        if (declarationDescriptor2 == null) {
            m152709a(7);
        }
        SourceFile sourceFileM156362j = DescriptorUtils.m156362j(declarationDescriptor2);
        if (sourceFileM156362j != SourceFile.f176801a) {
            return sourceFileM156362j.equals(DescriptorUtils.m156362j(declarationDescriptor));
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m152715g(DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m152709a(14);
        }
        return descriptorVisibility == f176742a || descriptorVisibility == f176743b;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m152716h(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
        if (declarationDescriptorWithVisibility == null) {
            m152709a(2);
        }
        if (declarationDescriptor == null) {
            m152709a(3);
        }
        return m152713e(f176755n, declarationDescriptorWithVisibility, declarationDescriptor, z2) == null;
    }

    /* JADX INFO: renamed from: i */
    private static void m152717i(DescriptorVisibility descriptorVisibility) {
        f176758q.put(descriptorVisibility.mo152702b(), descriptorVisibility);
    }

    /* JADX INFO: renamed from: j */
    public static DescriptorVisibility m152718j(Visibility visibility) {
        if (visibility == null) {
            m152709a(15);
        }
        DescriptorVisibility descriptorVisibility = (DescriptorVisibility) f176758q.get(visibility);
        if (descriptorVisibility != null) {
            return descriptorVisibility;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + visibility);
    }
}
