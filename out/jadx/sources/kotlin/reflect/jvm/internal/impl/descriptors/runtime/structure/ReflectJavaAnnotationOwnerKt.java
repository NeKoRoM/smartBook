package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ReflectJavaAnnotationOwnerKt {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final ReflectJavaAnnotation m153235a(Annotation[] annotationArr, FqName fqName) {
        Intrinsics.m151744j(annotationArr, "<this>");
        Intrinsics.m151744j(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (Intrinsics.m151739e(ReflectClassUtilKt.m153214a(JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(annotation))).m155620b(), fqName)) {
                if (annotation != null) {
                    return new ReflectJavaAnnotation(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new ReflectJavaAnnotation(annotation);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List m153236b(Annotation[] annotationArr) {
        Intrinsics.m151744j(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new ReflectJavaAnnotation(annotation));
        }
        return arrayList;
    }
}
