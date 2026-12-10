package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DatabindContext {
    /* JADX INFO: renamed from: d */
    private JavaType m62972d(JavaType javaType, String str, PolymorphicTypeValidator polymorphicTypeValidator, int i3) {
        MapperConfig mapperConfigMo62982m = mo62982m();
        PolymorphicTypeValidator.Validity validityMo64763b = polymorphicTypeValidator.mo64763b(mapperConfigMo62982m, javaType, str.substring(0, i3));
        if (validityMo64763b == PolymorphicTypeValidator.Validity.DENIED) {
            return (JavaType) m62978g(javaType, str, polymorphicTypeValidator);
        }
        JavaType javaTypeM65419C = mo62983n().m65419C(str);
        if (!javaTypeM65419C.m63111P(javaType.m63133s())) {
            return (JavaType) m62976e(javaType, str);
        }
        PolymorphicTypeValidator.Validity validity = PolymorphicTypeValidator.Validity.ALLOWED;
        return (validityMo64763b == validity || polymorphicTypeValidator.mo64764c(mapperConfigMo62982m, javaType, javaTypeM65419C) == validity) ? javaTypeM65419C : (JavaType) m62977f(javaType, str, polymorphicTypeValidator);
    }

    /* JADX INFO: renamed from: a */
    protected String m62973a(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + ": " + str2;
    }

    /* JADX INFO: renamed from: b */
    protected final String m62974b(String str, Object... objArr) {
        return objArr.length > 0 ? String.format(str, objArr) : str;
    }

    /* JADX INFO: renamed from: c */
    protected String m62975c(String str) {
        return str == null ? "[N/A]" : String.format("\"%s\"", m62979i(str));
    }

    /* JADX INFO: renamed from: e */
    protected Object m62976e(JavaType javaType, String str) throws JsonMappingException {
        throw mo62984o(javaType, str, "Not a subtype");
    }

    /* JADX INFO: renamed from: f */
    protected Object m62977f(JavaType javaType, String str, PolymorphicTypeValidator polymorphicTypeValidator) throws JsonMappingException {
        throw mo62984o(javaType, str, "Configured `PolymorphicTypeValidator` (of type " + ClassUtil.m65522h(polymorphicTypeValidator) + ") denied resolution");
    }

    /* JADX INFO: renamed from: g */
    protected Object m62978g(JavaType javaType, String str, PolymorphicTypeValidator polymorphicTypeValidator) throws JsonMappingException {
        throw mo62984o(javaType, str, "Configured `PolymorphicTypeValidator` (of type " + ClassUtil.m65522h(polymorphicTypeValidator) + ") denied resolution");
    }

    /* JADX INFO: renamed from: i */
    protected final String m62979i(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 500) {
            return str;
        }
        return str.substring(0, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE) + "]...[" + str.substring(str.length() - UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
    }

    /* JADX INFO: renamed from: j */
    public JavaType m62980j(Type type) {
        if (type == null) {
            return null;
        }
        return mo62983n().m65427K(type);
    }

    /* JADX INFO: renamed from: k */
    public Converter m62981k(Annotated annotated, Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Converter) {
            return (Converter) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == Converter.None.class || ClassUtil.m65491J(cls)) {
            return null;
        }
        if (Converter.class.isAssignableFrom(cls)) {
            MapperConfig mapperConfigMo62982m = mo62982m();
            HandlerInstantiator handlerInstantiatorM63522w = mapperConfigMo62982m.m63522w();
            Converter converterM63479a = handlerInstantiatorM63522w != null ? handlerInstantiatorM63522w.m63479a(mapperConfigMo62982m, annotated, cls) : null;
            return converterM63479a == null ? (Converter) ClassUtil.m65530l(cls, mapperConfigMo62982m.m63504b()) : converterM63479a;
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    /* JADX INFO: renamed from: m */
    public abstract MapperConfig mo62982m();

    /* JADX INFO: renamed from: n */
    public abstract TypeFactory mo62983n();

    /* JADX INFO: renamed from: o */
    protected abstract JsonMappingException mo62984o(JavaType javaType, String str, String str2);

    /* JADX INFO: renamed from: p */
    public ObjectIdGenerator m62985p(Annotated annotated, ObjectIdInfo objectIdInfo) {
        Class clsM64618c = objectIdInfo.m64618c();
        MapperConfig mapperConfigMo62982m = mo62982m();
        HandlerInstantiator handlerInstantiatorM63522w = mapperConfigMo62982m.m63522w();
        ObjectIdGenerator objectIdGeneratorM63484f = handlerInstantiatorM63522w == null ? null : handlerInstantiatorM63522w.m63484f(mapperConfigMo62982m, annotated, clsM64618c);
        if (objectIdGeneratorM63484f == null) {
            objectIdGeneratorM63484f = (ObjectIdGenerator) ClassUtil.m65530l(clsM64618c, mapperConfigMo62982m.m63504b());
        }
        return objectIdGeneratorM63484f.mo61824b(objectIdInfo.m64621f());
    }

    /* JADX INFO: renamed from: q */
    public ObjectIdResolver m62986q(Annotated annotated, ObjectIdInfo objectIdInfo) {
        Class clsM64620e = objectIdInfo.m64620e();
        MapperConfig mapperConfigMo62982m = mo62982m();
        HandlerInstantiator handlerInstantiatorM63522w = mapperConfigMo62982m.m63522w();
        ObjectIdResolver objectIdResolverM63485g = handlerInstantiatorM63522w == null ? null : handlerInstantiatorM63522w.m63485g(mapperConfigMo62982m, annotated, clsM64620e);
        return objectIdResolverM63485g == null ? (ObjectIdResolver) ClassUtil.m65530l(clsM64620e, mapperConfigMo62982m.m63504b()) : objectIdResolverM63485g;
    }

    /* JADX INFO: renamed from: r */
    public abstract Object mo62987r(JavaType javaType, String str);

    /* JADX INFO: renamed from: s */
    public Object m62988s(Class cls, String str) {
        return mo62987r(m62980j(cls), str);
    }

    /* JADX INFO: renamed from: t */
    public JavaType m62989t(JavaType javaType, String str, PolymorphicTypeValidator polymorphicTypeValidator) throws JsonMappingException {
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            return m62972d(javaType, str, polymorphicTypeValidator, iIndexOf);
        }
        MapperConfig mapperConfigMo62982m = mo62982m();
        PolymorphicTypeValidator.Validity validityMo64763b = polymorphicTypeValidator.mo64763b(mapperConfigMo62982m, javaType, str);
        if (validityMo64763b == PolymorphicTypeValidator.Validity.DENIED) {
            return (JavaType) m62978g(javaType, str, polymorphicTypeValidator);
        }
        try {
            Class clsM65428M = mo62983n().m65428M(str);
            if (!javaType.m63112Q(clsM65428M)) {
                return (JavaType) m62976e(javaType, str);
            }
            JavaType javaTypeM65424H = mapperConfigMo62982m.m63496B().m65424H(javaType, clsM65428M);
            return (validityMo64763b != PolymorphicTypeValidator.Validity.INDETERMINATE || polymorphicTypeValidator.mo64764c(mapperConfigMo62982m, javaType, javaTypeM65424H) == PolymorphicTypeValidator.Validity.ALLOWED) ? javaTypeM65424H : (JavaType) m62977f(javaType, str, polymorphicTypeValidator);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e3) {
            throw mo62984o(javaType, str, String.format("problem: (%s) %s", e3.getClass().getName(), ClassUtil.m65536o(e3)));
        }
    }
}
