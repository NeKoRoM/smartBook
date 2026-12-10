package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class FilteredAnnotations implements Annotations {

    /* JADX INFO: renamed from: b */
    private final Annotations f176853b;

    /* JADX INFO: renamed from: c */
    private final boolean f176854c;

    /* JADX INFO: renamed from: d */
    private final Function1 f176855d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilteredAnnotations(Annotations delegate, Function1 fqNameFilter) {
        this(delegate, false, fqNameFilter);
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(fqNameFilter, "fqNameFilter");
    }

    public FilteredAnnotations(Annotations delegate, boolean z2, Function1 fqNameFilter) {
        Intrinsics.m151744j(delegate, "delegate");
        Intrinsics.m151744j(fqNameFilter, "fqNameFilter");
        this.f176853b = delegate;
        this.f176854c = z2;
        this.f176855d = fqNameFilter;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m152871a(AnnotationDescriptor annotationDescriptor) {
        FqName fqNameMo152850d = annotationDescriptor.mo152850d();
        return fqNameMo152850d != null && ((Boolean) this.f176855d.invoke(fqNameMo152850d)).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: X1 */
    public boolean mo152859X1(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        if (((Boolean) this.f176855d.invoke(fqName)).booleanValue()) {
            return this.f176853b.mo152859X1(fqName);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* JADX INFO: renamed from: c */
    public AnnotationDescriptor mo152860c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        if (((Boolean) this.f176855d.invoke(fqName)).booleanValue()) {
            return this.f176853b.mo152860c(fqName);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        boolean z2;
        Annotations annotations = this.f176853b;
        if (!(annotations instanceof Collection) || !((Collection) annotations).isEmpty()) {
            Iterator<AnnotationDescriptor> it = annotations.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                if (m152871a(it.next())) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (this.f176854c) {
            return !z2;
        }
        return z2;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        Annotations annotations = this.f176853b;
        ArrayList arrayList = new ArrayList();
        for (AnnotationDescriptor annotationDescriptor : annotations) {
            if (m152871a(annotationDescriptor)) {
                arrayList.add(annotationDescriptor);
            }
        }
        return arrayList.iterator();
    }
}
