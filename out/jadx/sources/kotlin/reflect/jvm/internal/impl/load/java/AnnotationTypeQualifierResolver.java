package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class AnnotationTypeQualifierResolver extends AbstractAnnotationTypeQualifierResolver<AnnotationDescriptor> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotationTypeQualifierResolver(JavaTypeEnhancementState javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        Intrinsics.m151744j(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    /* JADX INFO: renamed from: y */
    private final List m153350y(ConstantValue constantValue) {
        if (!(constantValue instanceof ArrayValue)) {
            return constantValue instanceof EnumValue ? CollectionsKt.m151033e(((EnumValue) constantValue).m156573c().m155668d()) : CollectionsKt.m151042n();
        }
        Iterable iterable = (Iterable) ((ArrayValue) constantValue).mo156566b();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, m153350y((ConstantValue) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Iterable mo153331b(AnnotationDescriptor annotationDescriptor, boolean z2) {
        Intrinsics.m151744j(annotationDescriptor, "<this>");
        Map mapMo152849a = annotationDescriptor.mo152849a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapMo152849a.entrySet()) {
            CollectionsKt.m151060E(arrayList, (!z2 || Intrinsics.m151739e((Name) entry.getKey(), JvmAnnotationNames.f177364c)) ? m153350y((ConstantValue) entry.getValue()) : CollectionsKt.m151042n());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public FqName mo153335i(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.m151744j(annotationDescriptor, "<this>");
        return annotationDescriptor.mo152850d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Object mo153336j(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.m151744j(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM156620i = DescriptorUtilsKt.m156620i(annotationDescriptor);
        Intrinsics.m151741g(classDescriptorM156620i);
        return classDescriptorM156620i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable mo153337k(AnnotationDescriptor annotationDescriptor) {
        Annotations annotations;
        Intrinsics.m151744j(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM156620i = DescriptorUtilsKt.m156620i(annotationDescriptor);
        return (classDescriptorM156620i == null || (annotations = classDescriptorM156620i.getAnnotations()) == null) ? CollectionsKt.m151042n() : annotations;
    }
}
