package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes14.dex */
public final class AnnotationsImpl implements Annotations {

    /* JADX INFO: renamed from: b */
    private final List f176844b;

    public AnnotationsImpl(List annotations) {
        Intrinsics.m151744j(annotations, "annotations");
        this.f176844b = annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: X1 */
    public boolean mo152859X1(FqName fqName) {
        return Annotations.DefaultImpls.m152865b(this, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: c */
    public AnnotationDescriptor mo152860c(FqName fqName) {
        return Annotations.DefaultImpls.m152864a(this, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return this.f176844b.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return this.f176844b.iterator();
    }

    public String toString() {
        return this.f176844b.toString();
    }
}
