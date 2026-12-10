package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;

/* JADX INFO: loaded from: classes12.dex */
public final class DescriptorResolverUtils {
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m153515a(int i3) {
        String str = i3 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 18 ? 3 : 2];
        switch (i3) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i3 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i3) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ValueParameterDescriptor m153516b(Name name, ClassDescriptor classDescriptor) {
        if (name == null) {
            m153515a(19);
        }
        if (classDescriptor == null) {
            m153515a(20);
        }
        Collection collectionMo152523g = classDescriptor.mo152523g();
        if (collectionMo152523g.size() != 1) {
            return null;
        }
        for (ValueParameterDescriptor valueParameterDescriptor : ((ClassConstructorDescriptor) collectionMo152523g.iterator().next()).mo152669h()) {
            if (valueParameterDescriptor.getName().equals(name)) {
                return valueParameterDescriptor;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static Collection m153517c(Name name, Collection collection, Collection collection2, ClassDescriptor classDescriptor, final ErrorReporter errorReporter, OverridingUtil overridingUtil, final boolean z2) {
        if (name == null) {
            m153515a(12);
        }
        if (collection == null) {
            m153515a(13);
        }
        if (collection2 == null) {
            m153515a(14);
        }
        if (classDescriptor == null) {
            m153515a(15);
        }
        if (errorReporter == null) {
            m153515a(16);
        }
        if (overridingUtil == null) {
            m153515a(17);
        }
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.m156431v(name, collection, collection2, classDescriptor, new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils.1
            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m153520f(int i3) {
                Object[] objArr = new Object[3];
                if (i3 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i3 == 2) {
                    objArr[0] = "fromCurrent";
                } else if (i3 == 3) {
                    objArr[0] = "member";
                } else if (i3 != 4) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "overridden";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
                if (i3 == 1 || i3 == 2) {
                    objArr[2] = "conflict";
                } else if (i3 == 3 || i3 == 4) {
                    objArr[2] = "setOverriddenDescriptors";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
            /* JADX INFO: renamed from: a */
            public void mo152952a(CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m153520f(0);
                }
                OverridingUtil.m156401K(callableMemberDescriptor, new Function1<CallableMemberDescriptor, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils.1.1
                    /* JADX INFO: renamed from: b */
                    private static /* synthetic */ void m153522b(int i3) {
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public Unit invoke(CallableMemberDescriptor callableMemberDescriptor2) {
                        if (callableMemberDescriptor2 == null) {
                            m153522b(0);
                        }
                        errorReporter.mo153182a(callableMemberDescriptor2);
                        return Unit.f175455a;
                    }
                });
                linkedHashSet.add(callableMemberDescriptor);
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
            /* JADX INFO: renamed from: d */
            public void mo153521d(CallableMemberDescriptor callableMemberDescriptor, Collection collection3) {
                if (callableMemberDescriptor == null) {
                    m153520f(3);
                }
                if (collection3 == null) {
                    m153520f(4);
                }
                if (!z2 || callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    super.mo153521d(callableMemberDescriptor, collection3);
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
            /* JADX INFO: renamed from: e */
            public void mo152953e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2) {
                if (callableMemberDescriptor == null) {
                    m153520f(1);
                }
                if (callableMemberDescriptor2 == null) {
                    m153520f(2);
                }
            }
        });
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: d */
    public static Collection m153518d(Name name, Collection collection, Collection collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil) {
        if (name == null) {
            m153515a(0);
        }
        if (collection == null) {
            m153515a(1);
        }
        if (collection2 == null) {
            m153515a(2);
        }
        if (classDescriptor == null) {
            m153515a(3);
        }
        if (errorReporter == null) {
            m153515a(4);
        }
        if (overridingUtil == null) {
            m153515a(5);
        }
        return m153517c(name, collection, collection2, classDescriptor, errorReporter, overridingUtil, false);
    }

    /* JADX INFO: renamed from: e */
    public static Collection m153519e(Name name, Collection collection, Collection collection2, ClassDescriptor classDescriptor, ErrorReporter errorReporter, OverridingUtil overridingUtil) {
        if (name == null) {
            m153515a(6);
        }
        if (collection == null) {
            m153515a(7);
        }
        if (collection2 == null) {
            m153515a(8);
        }
        if (classDescriptor == null) {
            m153515a(9);
        }
        if (errorReporter == null) {
            m153515a(10);
        }
        if (overridingUtil == null) {
            m153515a(11);
        }
        return m153517c(name, collection, collection2, classDescriptor, errorReporter, overridingUtil, true);
    }
}
