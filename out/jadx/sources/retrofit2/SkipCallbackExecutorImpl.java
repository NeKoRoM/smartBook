package retrofit2;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes6.dex */
final class SkipCallbackExecutorImpl implements SkipCallbackExecutor {

    /* JADX INFO: renamed from: y */
    private static final SkipCallbackExecutor f187787y = new SkipCallbackExecutorImpl();

    SkipCallbackExecutorImpl() {
    }

    /* JADX INFO: renamed from: a */
    static Annotation[] m165542a(Annotation[] annotationArr) {
        if (Utils.m165554l(annotationArr, SkipCallbackExecutor.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f187787y;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return SkipCallbackExecutor.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof SkipCallbackExecutor;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + SkipCallbackExecutor.class.getName() + "()";
    }
}
