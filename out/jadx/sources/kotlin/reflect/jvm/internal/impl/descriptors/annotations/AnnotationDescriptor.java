package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes14.dex */
public interface AnnotationDescriptor {

    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static FqName m152852a(AnnotationDescriptor annotationDescriptor) {
            ClassDescriptor classDescriptorM156620i = DescriptorUtilsKt.m156620i(annotationDescriptor);
            if (classDescriptorM156620i == null) {
                return null;
            }
            if (ErrorUtils.m157578m(classDescriptorM156620i)) {
                classDescriptorM156620i = null;
            }
            if (classDescriptorM156620i != null) {
                return DescriptorUtilsKt.m156619h(classDescriptorM156620i);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    Map mo152849a();

    /* JADX INFO: renamed from: d */
    FqName mo152850d();

    /* JADX INFO: renamed from: f */
    SourceElement mo152851f();

    KotlinType getType();
}
