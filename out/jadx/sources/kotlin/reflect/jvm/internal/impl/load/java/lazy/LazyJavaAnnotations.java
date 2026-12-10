package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationMapper;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes14.dex */
public final class LazyJavaAnnotations implements Annotations {

    /* JADX INFO: renamed from: b */
    private final LazyJavaResolverContext f177533b;

    /* JADX INFO: renamed from: c */
    private final JavaAnnotationOwner f177534c;

    /* JADX INFO: renamed from: d */
    private final boolean f177535d;

    /* JADX INFO: renamed from: f */
    private final MemoizedFunctionToNullable f177536f;

    public LazyJavaAnnotations(LazyJavaResolverContext c3, JavaAnnotationOwner annotationOwner, boolean z2) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(annotationOwner, "annotationOwner");
        this.f177533b = c3;
        this.f177534c = annotationOwner;
        this.f177535d = z2;
        this.f177536f = c3.m153622a().m153606u().mo157056c(new Function1<JavaAnnotation, AnnotationDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations$annotationDescriptors$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AnnotationDescriptor invoke(JavaAnnotation annotation) {
                Intrinsics.m151744j(annotation, "annotation");
                return JavaAnnotationMapper.f177457a.m153533e(annotation, this.f177537g.f177533b, this.f177537g.f177535d);
            }
        });
    }

    public /* synthetic */ LazyJavaAnnotations(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotationOwner javaAnnotationOwner, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, javaAnnotationOwner, (i3 & 4) != 0 ? false : z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: X1 */
    public boolean mo152859X1(FqName fqName) {
        return Annotations.DefaultImpls.m152865b(this, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: c */
    public AnnotationDescriptor mo152860c(FqName fqName) {
        AnnotationDescriptor annotationDescriptor;
        Intrinsics.m151744j(fqName, "fqName");
        JavaAnnotation javaAnnotationMo153234c = this.f177534c.mo153234c(fqName);
        return (javaAnnotationMo153234c == null || (annotationDescriptor = (AnnotationDescriptor) this.f177536f.invoke(javaAnnotationMo153234c)) == null) ? JavaAnnotationMapper.f177457a.m153529a(fqName, this.f177534c, this.f177533b) : annotationDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        return this.f177534c.getAnnotations().isEmpty() && !this.f177534c.mo153241w();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt.m157817t(SequencesKt.m157801I(SequencesKt.m157796D(CollectionsKt.m151120g0(this.f177534c.getAnnotations()), this.f177536f), JavaAnnotationMapper.f177457a.m153529a(StandardNames.FqNames.f176583y, this.f177534c, this.f177533b))).getF180295a();
    }
}
