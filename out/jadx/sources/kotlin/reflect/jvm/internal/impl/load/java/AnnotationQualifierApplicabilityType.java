package kotlin.reflect.jvm.internal.impl.load.java;

/* JADX INFO: loaded from: classes.dex */
public enum AnnotationQualifierApplicabilityType {
    METHOD_RETURN_TYPE("METHOD"),
    VALUE_PARAMETER("PARAMETER"),
    FIELD("FIELD"),
    TYPE_USE("TYPE_USE"),
    TYPE_PARAMETER_BOUNDS("TYPE_USE"),
    TYPE_PARAMETER("TYPE_PARAMETER");


    /* JADX INFO: renamed from: b */
    private final String f177292b;

    AnnotationQualifierApplicabilityType(String str) {
        this.f177292b = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m153342b() {
        return this.f177292b;
    }
}
