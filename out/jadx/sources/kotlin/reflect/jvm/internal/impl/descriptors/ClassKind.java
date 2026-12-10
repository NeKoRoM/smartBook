package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: classes7.dex */
public enum ClassKind {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");


    /* JADX INFO: renamed from: b */
    private final String f176739b;

    ClassKind(String str) {
        this.f176739b = str;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m152687b() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
