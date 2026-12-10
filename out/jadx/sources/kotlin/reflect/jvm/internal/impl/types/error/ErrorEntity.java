package kotlin.reflect.jvm.internal.impl.types.error;

/* JADX INFO: loaded from: classes10.dex */
public enum ErrorEntity {
    ERROR_CLASS("<Error class: %s>"),
    ERROR_FUNCTION("<Error function>"),
    ERROR_SCOPE("<Error scope>"),
    ERROR_MODULE("<Error module>"),
    ERROR_PROPERTY("<Error property>"),
    ERROR_TYPE("[Error type: %s]"),
    PARENT_OF_ERROR_SCOPE("<Fake parent for error lexical scope>");


    /* JADX INFO: renamed from: b */
    private final String f179958b;

    ErrorEntity(String str) {
        this.f179958b = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m157558b() {
        return this.f179958b;
    }
}
