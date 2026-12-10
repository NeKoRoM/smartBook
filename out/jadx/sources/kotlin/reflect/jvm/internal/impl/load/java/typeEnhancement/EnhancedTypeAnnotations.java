package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes12.dex */
final class EnhancedTypeAnnotations implements Annotations {

    /* JADX INFO: renamed from: b */
    private final FqName f177745b;

    public EnhancedTypeAnnotations(FqName fqNameToMatch) {
        Intrinsics.m151744j(fqNameToMatch, "fqNameToMatch");
        this.f177745b = fqNameToMatch;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: X1 */
    public boolean mo152859X1(FqName fqName) {
        return Annotations.DefaultImpls.m152865b(this, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnhancedTypeAnnotationDescriptor mo152860c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        if (Intrinsics.m151739e(fqName, this.f177745b)) {
            return EnhancedTypeAnnotationDescriptor.f177744a;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return CollectionsKt.m151042n().iterator();
    }
}
