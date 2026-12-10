package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes13.dex */
public class DeserializedAnnotations implements Annotations {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty[] f179553c = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(DeserializedAnnotations.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b */
    private final NotNullLazyValue f179554b;

    public DeserializedAnnotations(StorageManager storageManager, Function0 compute) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(compute, "compute");
        this.f179554b = storageManager.mo157058e(compute);
    }

    /* JADX INFO: renamed from: b */
    private final List m156904b() {
        return (List) StorageKt.m157096a(this.f179554b, this, f179553c[0]);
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
        return m156904b().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return m156904b().iterator();
    }
}
