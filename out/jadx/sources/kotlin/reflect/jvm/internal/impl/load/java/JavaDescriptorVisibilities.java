package kotlin.reflect.jvm.internal.impl.load.java;

import com.json.C13588if;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DelegatedDescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

/* JADX INFO: loaded from: classes10.dex */
public class JavaDescriptorVisibilities {

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility f177326a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorVisibility f177327b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorVisibility f177328c;

    /* JADX INFO: renamed from: d */
    private static final Map f177329d;

    static {
        DelegatedDescriptorVisibility delegatedDescriptorVisibility = new DelegatedDescriptorVisibility(JavaVisibilities.PackageVisibility.f177166c) { // from class: kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities.1
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m153405g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m153405g(0);
                }
                if (declarationDescriptor == null) {
                    m153405g(1);
                }
                return JavaDescriptorVisibilities.m153401d(declarationDescriptorWithVisibility, declarationDescriptor);
            }
        };
        f177326a = delegatedDescriptorVisibility;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility2 = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedStaticVisibility.f177168c) { // from class: kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities.2
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m153406g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m153406g(0);
                }
                if (declarationDescriptor == null) {
                    m153406g(1);
                }
                return JavaDescriptorVisibilities.m153402e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
            }
        };
        f177327b = delegatedDescriptorVisibility2;
        DelegatedDescriptorVisibility delegatedDescriptorVisibility3 = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedAndPackage.f177167c) { // from class: kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities.3
            /* JADX INFO: renamed from: g */
            private static /* synthetic */ void m153407g(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "what";
                } else {
                    objArr[0] = "from";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
                objArr[2] = C13588if.f100689k;
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
            /* JADX INFO: renamed from: e */
            public boolean mo152721e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z2) {
                if (declarationDescriptorWithVisibility == null) {
                    m153407g(0);
                }
                if (declarationDescriptor == null) {
                    m153407g(1);
                }
                return JavaDescriptorVisibilities.m153402e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
            }
        };
        f177328c = delegatedDescriptorVisibility3;
        f177329d = new HashMap();
        m153403f(delegatedDescriptorVisibility);
        m153403f(delegatedDescriptorVisibility2);
        m153403f(delegatedDescriptorVisibility3);
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m153398a(int i3) {
        String str = (i3 == 5 || i3 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 5 || i3 == 6) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i3 == 5 || i3 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i3 == 2 || i3 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i3 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i3 != 5 && i3 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 5 && i3 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m153401d(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m153398a(2);
        }
        if (declarationDescriptor2 == null) {
            m153398a(3);
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (PackageFragmentDescriptor) DescriptorUtils.m156370r(declarationDescriptor, PackageFragmentDescriptor.class, false);
        PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) DescriptorUtils.m156370r(declarationDescriptor2, PackageFragmentDescriptor.class, false);
        return (packageFragmentDescriptor2 == null || packageFragmentDescriptor == null || !packageFragmentDescriptor.mo152790d().equals(packageFragmentDescriptor2.mo152790d())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static boolean m153402e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptorWithVisibility == null) {
            m153398a(0);
        }
        if (declarationDescriptor == null) {
            m153398a(1);
        }
        if (m153401d(DescriptorUtils.m156352M(declarationDescriptorWithVisibility), declarationDescriptor)) {
            return true;
        }
        return DescriptorVisibilities.f176744c.mo152721e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, false);
    }

    /* JADX INFO: renamed from: f */
    private static void m153403f(DescriptorVisibility descriptorVisibility) {
        f177329d.put(descriptorVisibility.mo152702b(), descriptorVisibility);
    }

    /* JADX INFO: renamed from: g */
    public static DescriptorVisibility m153404g(Visibility visibility) {
        if (visibility == null) {
            m153398a(4);
        }
        DescriptorVisibility descriptorVisibility = (DescriptorVisibility) f177329d.get(visibility);
        if (descriptorVisibility != null) {
            return descriptorVisibility;
        }
        DescriptorVisibility descriptorVisibilityM152718j = DescriptorVisibilities.m152718j(visibility);
        if (descriptorVisibilityM152718j == null) {
            m153398a(5);
        }
        return descriptorVisibilityM152718j;
    }
}
