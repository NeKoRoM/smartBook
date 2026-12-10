package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: classes11.dex */
public interface SourceElement {

    /* JADX INFO: renamed from: a */
    public static final SourceElement f176800a = new SourceElement() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.SourceElement.1
        /* JADX INFO: renamed from: d */
        private static /* synthetic */ void m152820d(int i3) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
        /* JADX INFO: renamed from: b */
        public SourceFile mo152819b() {
            SourceFile sourceFile = SourceFile.f176801a;
            if (sourceFile == null) {
                m152820d(0);
            }
            return sourceFile;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    };

    /* JADX INFO: renamed from: b */
    SourceFile mo152819b();
}
