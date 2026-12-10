package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ClassicBuiltinSpecialProperties {

    /* JADX INFO: renamed from: a */
    public static final ClassicBuiltinSpecialProperties f177311a = new ClassicBuiltinSpecialProperties();

    private ClassicBuiltinSpecialProperties() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m153374c(CallableMemberDescriptor callableMemberDescriptor) {
        if (CollectionsKt.m151126j0(BuiltinSpecialProperties.f177306a.m153368c(), DescriptorUtilsKt.m156619h(callableMemberDescriptor)) && callableMemberDescriptor.mo152669h().isEmpty()) {
            return true;
        }
        if (!KotlinBuiltIns.m152396g0(callableMemberDescriptor)) {
            return false;
        }
        Collection overriddenDescriptors = callableMemberDescriptor.mo152667e();
        Intrinsics.m151743i(overriddenDescriptors, "overriddenDescriptors");
        Collection<CallableMemberDescriptor> collection = overriddenDescriptors;
        if (!collection.isEmpty()) {
            for (CallableMemberDescriptor it : collection) {
                ClassicBuiltinSpecialProperties classicBuiltinSpecialProperties = f177311a;
                Intrinsics.m151743i(it, "it");
                if (classicBuiltinSpecialProperties.m153376b(it)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final String m153375a(CallableMemberDescriptor callableMemberDescriptor) {
        Name name;
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        KotlinBuiltIns.m152396g0(callableMemberDescriptor);
        CallableMemberDescriptor callableMemberDescriptorM156617f = DescriptorUtilsKt.m156617f(DescriptorUtilsKt.m156630s(callableMemberDescriptor), false, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties$getBuiltinSpecialPropertyGetterName$descriptor$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(CallableMemberDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(ClassicBuiltinSpecialProperties.f177311a.m153376b(it));
            }
        }, 1, null);
        if (callableMemberDescriptorM156617f == null || (name = (Name) BuiltinSpecialProperties.f177306a.m153366a().get(DescriptorUtilsKt.m156623l(callableMemberDescriptorM156617f))) == null) {
            return null;
        }
        return name.m155666b();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m153376b(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "callableMemberDescriptor");
        if (BuiltinSpecialProperties.f177306a.m153369d().contains(callableMemberDescriptor.getName())) {
            return m153374c(callableMemberDescriptor);
        }
        return false;
    }
}
