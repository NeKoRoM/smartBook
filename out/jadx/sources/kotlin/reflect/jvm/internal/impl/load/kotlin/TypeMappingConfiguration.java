package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes5.dex */
public interface TypeMappingConfiguration<T> {
    /* JADX INFO: renamed from: a */
    Object mo154218a(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: b */
    String mo154219b(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: c */
    KotlinType mo154220c(KotlinType kotlinType);

    /* JADX INFO: renamed from: d */
    String mo154221d(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: e */
    void mo154222e(KotlinType kotlinType, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: f */
    KotlinType mo154223f(Collection collection);
}
