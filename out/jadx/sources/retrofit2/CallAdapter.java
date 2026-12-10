package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public interface CallAdapter<R, T> {

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Factory {
        /* JADX INFO: renamed from: b */
        protected static Type m165441b(int i3, ParameterizedType parameterizedType) {
            return Utils.m165549g(i3, parameterizedType);
        }

        /* JADX INFO: renamed from: c */
        protected static Class m165442c(Type type) {
            return Utils.m165550h(type);
        }

        /* JADX INFO: renamed from: a */
        public abstract CallAdapter mo165443a(Type type, Annotation[] annotationArr, Retrofit retrofit);
    }

    /* JADX INFO: renamed from: a */
    Type mo165439a();

    /* JADX INFO: renamed from: b */
    Object mo165440b(Call call);
}
