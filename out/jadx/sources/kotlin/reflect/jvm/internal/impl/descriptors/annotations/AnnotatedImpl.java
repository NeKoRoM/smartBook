package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

/* JADX INFO: loaded from: classes14.dex */
public class AnnotatedImpl implements Annotated {

    /* JADX INFO: renamed from: b */
    private final Annotations f176820b;

    public AnnotatedImpl(Annotations annotations) {
        if (annotations == null) {
            m152848S(0);
        }
        this.f176820b = annotations;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m152848S(int i3) {
        String str = i3 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 1 ? 3 : 2];
        if (i3 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i3 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i3 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        Annotations annotations = this.f176820b;
        if (annotations == null) {
            m152848S(1);
        }
        return annotations;
    }
}
