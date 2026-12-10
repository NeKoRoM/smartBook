package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class JavaTypeQualifiersByElementType {

    /* JADX INFO: renamed from: a */
    private final EnumMap f177350a;

    public JavaTypeQualifiersByElementType(EnumMap defaultQualifiers) {
        Intrinsics.m151744j(defaultQualifiers, "defaultQualifiers");
        this.f177350a = defaultQualifiers;
    }

    /* JADX INFO: renamed from: a */
    public final JavaDefaultQualifiers m153432a(AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return (JavaDefaultQualifiers) this.f177350a.get(annotationQualifierApplicabilityType);
    }

    /* JADX INFO: renamed from: b */
    public final EnumMap m153433b() {
        return this.f177350a;
    }
}
