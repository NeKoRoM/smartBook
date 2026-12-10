package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class TypeAttributesKt {
    /* JADX INFO: renamed from: a */
    public static final TypeAttributes m157307a(TypeAttributes typeAttributes, Annotations newAnnotations) {
        TypeAttributes typeAttributesM157302m;
        Intrinsics.m151744j(typeAttributes, "<this>");
        Intrinsics.m151744j(newAnnotations, "newAnnotations");
        if (AnnotationsTypeAttributeKt.m157167a(typeAttributes) == newAnnotations) {
            return typeAttributes;
        }
        AnnotationsTypeAttribute annotationsTypeAttributeM157168b = AnnotationsTypeAttributeKt.m157168b(typeAttributes);
        if (annotationsTypeAttributeM157168b != null && (typeAttributesM157302m = typeAttributes.m157302m(annotationsTypeAttributeM157168b)) != null) {
            typeAttributes = typeAttributesM157302m;
        }
        return (newAnnotations.iterator().hasNext() || !newAnnotations.isEmpty()) ? typeAttributes.m157301l(new AnnotationsTypeAttribute(newAnnotations)) : typeAttributes;
    }

    /* JADX INFO: renamed from: b */
    public static final TypeAttributes m157308b(Annotations annotations) {
        Intrinsics.m151744j(annotations, "<this>");
        return TypeAttributeTranslator.DefaultImpls.m157295a(DefaultTypeAttributeTranslator.f179769a, annotations, null, null, 6, null);
    }
}
