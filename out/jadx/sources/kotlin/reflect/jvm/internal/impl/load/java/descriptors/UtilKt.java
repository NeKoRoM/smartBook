package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class UtilKt {
    /* JADX INFO: renamed from: a */
    public static final List m153573a(Collection newValueParameterTypes, Collection oldValueParameters, CallableDescriptor newOwner) {
        Intrinsics.m151744j(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.m151744j(oldValueParameters, "oldValueParameters");
        Intrinsics.m151744j(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List listY1 = CollectionsKt.m151157y1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listY1, 10));
        for (Iterator it = listY1.iterator(); it.hasNext(); it = it) {
            Pair pair = (Pair) it.next();
            KotlinType kotlinType = (KotlinType) pair.getFirst();
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) pair.getSecond();
            int index = valueParameterDescriptor.getIndex();
            Annotations annotations = valueParameterDescriptor.getAnnotations();
            Name name = valueParameterDescriptor.getName();
            Intrinsics.m151743i(name, "oldParameter.name");
            boolean zMo152834P = valueParameterDescriptor.mo152834P();
            boolean zMo152836w0 = valueParameterDescriptor.mo152836w0();
            boolean zMo152835u0 = valueParameterDescriptor.mo152835u0();
            KotlinType kotlinTypeM152445k = valueParameterDescriptor.mo152837z0() != null ? DescriptorUtilsKt.m156627p(newOwner).mo152775o().m152445k(kotlinType) : null;
            SourceElement sourceElementMo152521f = valueParameterDescriptor.mo152521f();
            Intrinsics.m151743i(sourceElementMo152521f, "oldParameter.source");
            arrayList.add(new ValueParameterDescriptorImpl(newOwner, null, index, annotations, name, kotlinType, zMo152834P, zMo152836w0, zMo152835u0, kotlinTypeM152445k, sourceElementMo152521f));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final LazyJavaStaticClassScope m153574b(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        ClassDescriptor classDescriptorM156631t = DescriptorUtilsKt.m156631t(classDescriptor);
        if (classDescriptorM156631t == null) {
            return null;
        }
        MemberScope memberScopeMo152532r0 = classDescriptorM156631t.mo152532r0();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = memberScopeMo152532r0 instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) memberScopeMo152532r0 : null;
        return lazyJavaStaticClassScope == null ? m153574b(classDescriptorM156631t) : lazyJavaStaticClassScope;
    }
}
