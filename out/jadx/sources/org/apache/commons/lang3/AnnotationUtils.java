package org.apache.commons.lang3;

import com.json.C14170v8;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/* JADX INFO: loaded from: classes13.dex */
public class AnnotationUtils {

    /* JADX INFO: renamed from: a */
    private static final ToStringStyle f185270a = new ToStringStyle() { // from class: org.apache.commons.lang3.AnnotationUtils.1
        {
            m163274p0(true);
            m163265j0(true);
            m163286y0(true);
            m163230B0(true);
            m163229A0(false);
            m163273o0("(");
            m163272n0(")");
            m163278r0(", ");
            m163270m0(C14170v8.i.f104246d);
            m163267k0(C14170v8.i.f104248e);
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: b0 */
        protected String mo162994b0(Class cls) {
            for (Class cls2 : ClassUtils.m163059a(cls)) {
                if (Annotation.class.isAssignableFrom(cls2)) {
                    return "@" + cls2.getName();
                }
            }
            return "";
        }

        @Override // org.apache.commons.lang3.builder.ToStringStyle
        /* JADX INFO: renamed from: o */
        protected void mo162995o(StringBuffer stringBuffer, String str, Object obj) {
            if (obj instanceof Annotation) {
                obj = AnnotationUtils.m162993a((Annotation) obj);
            }
            super.mo162995o(stringBuffer, str, obj);
        }
    };

    /* JADX INFO: renamed from: a */
    public static String m162993a(Annotation annotation) {
        ToStringBuilder toStringBuilder = new ToStringBuilder(annotation, f185270a);
        for (Method method : annotation.annotationType().getDeclaredMethods()) {
            if (method.getParameterTypes().length <= 0) {
                try {
                    toStringBuilder.m163219a(method.getName(), method.invoke(annotation, null));
                } catch (RuntimeException e3) {
                    throw e3;
                } catch (Exception e4) {
                    throw new RuntimeException(e4);
                }
            }
        }
        return toStringBuilder.m163221c();
    }
}
