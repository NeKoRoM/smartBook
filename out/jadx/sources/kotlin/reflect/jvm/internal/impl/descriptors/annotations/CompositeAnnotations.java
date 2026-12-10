package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CompositeAnnotations implements Annotations {

    /* JADX INFO: renamed from: b */
    private final List f176850b;

    public CompositeAnnotations(List delegates) {
        Intrinsics.m151744j(delegates, "delegates");
        this.f176850b = delegates;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(Annotations... delegates) {
        this(ArraysKt.m151013y1(delegates));
        Intrinsics.m151744j(delegates, "delegates");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: X1 */
    public boolean mo152859X1(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        Iterator f182958a = CollectionsKt.m151120g0(this.f176850b).getF182958a();
        while (f182958a.hasNext()) {
            if (((Annotations) f182958a.next()).mo152859X1(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: c */
    public AnnotationDescriptor mo152860c(final FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return (AnnotationDescriptor) SequencesKt.m157819v(SequencesKt.m157798F(CollectionsKt.m151120g0(this.f176850b), new Function1<Annotations, AnnotationDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$findAnnotation$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AnnotationDescriptor invoke(Annotations it) {
                Intrinsics.m151744j(it, "it");
                return it.mo152860c(fqName);
            }
        }));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        List list = this.f176850b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((Annotations) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return SequencesKt.m157820w(CollectionsKt.m151120g0(this.f176850b), new Function1<Annotations, Sequence<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Sequence invoke(Annotations it) {
                Intrinsics.m151744j(it, "it");
                return CollectionsKt.m151120g0(it);
            }
        }).getF182958a();
    }
}
