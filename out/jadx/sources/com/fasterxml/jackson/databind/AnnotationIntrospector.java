package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.core.Versioned;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AnnotationIntrospector implements Versioned, Serializable {

    /* JADX INFO: loaded from: classes7.dex */
    public static class ReferenceProperty {

        /* JADX INFO: renamed from: a */
        private final Type f69977a;

        /* JADX INFO: renamed from: b */
        private final String f69978b;

        /* JADX INFO: loaded from: classes9.dex */
        public enum Type {
            MANAGED_REFERENCE,
            BACK_REFERENCE
        }

        public ReferenceProperty(Type type, String str) {
            this.f69977a = type;
            this.f69978b = str;
        }

        /* JADX INFO: renamed from: a */
        public static ReferenceProperty m62933a(String str) {
            return new ReferenceProperty(Type.BACK_REFERENCE, str);
        }

        /* JADX INFO: renamed from: e */
        public static ReferenceProperty m62934e(String str) {
            return new ReferenceProperty(Type.MANAGED_REFERENCE, str);
        }

        /* JADX INFO: renamed from: b */
        public String m62935b() {
            return this.f69978b;
        }

        /* JADX INFO: renamed from: c */
        public boolean m62936c() {
            return this.f69977a == Type.BACK_REFERENCE;
        }

        /* JADX INFO: renamed from: d */
        public boolean m62937d() {
            return this.f69977a == Type.MANAGED_REFERENCE;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface XmlExtensions {
    }

    /* JADX INFO: renamed from: w0 */
    public static AnnotationIntrospector m62858w0() {
        return NopAnnotationIntrospector.f70921b;
    }

    /* JADX INFO: renamed from: A */
    public PropertyName mo62859A(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: B */
    public Object mo62860B(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: C */
    public Object mo62861C(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: D */
    public ObjectIdInfo mo62862D(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: E */
    public ObjectIdInfo mo62863E(Annotated annotated, ObjectIdInfo objectIdInfo) {
        return objectIdInfo;
    }

    /* JADX INFO: renamed from: F */
    public Class mo62864F(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: G */
    public JsonPOJOBuilder.Value mo62865G(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: H */
    public JsonProperty.Access mo62866H(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: I */
    public List mo62867I(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: J */
    public TypeResolverBuilder mo62868J(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        return null;
    }

    /* JADX INFO: renamed from: K */
    public String mo62869K(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: L */
    public String mo62870L(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: M */
    public JsonIgnoreProperties.Value mo62871M(MapperConfig mapperConfig, Annotated annotated) {
        return mo62872N(annotated);
    }

    /* JADX INFO: renamed from: N */
    public JsonIgnoreProperties.Value mo62872N(Annotated annotated) {
        return JsonIgnoreProperties.Value.m61787f();
    }

    /* JADX INFO: renamed from: O */
    public JsonInclude.Value mo62873O(Annotated annotated) {
        return JsonInclude.Value.m61796c();
    }

    /* JADX INFO: renamed from: P */
    public JsonIncludeProperties.Value mo62874P(MapperConfig mapperConfig, Annotated annotated) {
        return JsonIncludeProperties.Value.m61810c();
    }

    /* JADX INFO: renamed from: Q */
    public Integer mo62875Q(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: R */
    public TypeResolverBuilder mo62876R(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        return null;
    }

    /* JADX INFO: renamed from: S */
    public ReferenceProperty mo62877S(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: T */
    public PropertyName mo62878T(MapperConfig mapperConfig, AnnotatedField annotatedField, PropertyName propertyName) {
        return null;
    }

    /* JADX INFO: renamed from: U */
    public PropertyName mo62879U(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: V */
    public Object mo62880V(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: W */
    public Object mo62881W(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: X */
    public String[] mo62882X(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public Boolean mo62883Y(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public JsonSerialize.Typing mo62884Z(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    protected Annotation m62885a(Annotated annotated, Class cls) {
        return annotated.mo64413c(cls);
    }

    /* JADX INFO: renamed from: a0 */
    public Object mo62886a0(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m62887b(Annotated annotated, Class cls) {
        return annotated.mo64416f(cls);
    }

    /* JADX INFO: renamed from: b0 */
    public JsonSetter.Value mo62888b0(Annotated annotated) {
        return JsonSetter.Value.m61816c();
    }

    /* JADX INFO: renamed from: c */
    protected boolean m62889c(Annotated annotated, Class[] clsArr) {
        return annotated.mo64417g(clsArr);
    }

    /* JADX INFO: renamed from: c0 */
    public List mo62890c0(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void mo62891d(MapperConfig mapperConfig, AnnotatedClass annotatedClass, List list) {
    }

    /* JADX INFO: renamed from: d0 */
    public String mo62892d0(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public VisibilityChecker mo62893e(AnnotatedClass annotatedClass, VisibilityChecker visibilityChecker) {
        return visibilityChecker;
    }

    /* JADX INFO: renamed from: e0 */
    public TypeResolverBuilder mo62894e0(MapperConfig mapperConfig, AnnotatedClass annotatedClass, JavaType javaType) {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public Object mo62895f(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public NameTransformer mo62896f0(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public Object mo62897g(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public Object mo62898g0(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public JsonCreator.Mode mo62899i(MapperConfig mapperConfig, Annotated annotated) {
        if (!mo62915q0(annotated)) {
            return null;
        }
        JsonCreator.Mode modeMo62901j = mo62901j(annotated);
        return modeMo62901j == null ? JsonCreator.Mode.DEFAULT : modeMo62901j;
    }

    /* JADX INFO: renamed from: i0 */
    public Class[] mo62900i0(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public JsonCreator.Mode mo62901j(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public PropertyName mo62902j0(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public Enum mo62903k(Class cls) {
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public Boolean mo62904k0(Annotated annotated) {
        if ((annotated instanceof AnnotatedMethod) && mo62905l0((AnnotatedMethod) annotated)) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean mo62905l0(AnnotatedMethod annotatedMethod) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public Object mo62906m(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public Boolean mo62907m0(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: n */
    public Object mo62908n(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public Boolean mo62909n0(MapperConfig mapperConfig, Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: o */
    public Object mo62910o(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public Boolean mo62911o0(Annotated annotated) {
        if ((annotated instanceof AnnotatedMethod) && mo62913p0((AnnotatedMethod) annotated)) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public void mo62912p(Class cls, Enum[] enumArr, String[][] strArr) {
    }

    /* JADX INFO: renamed from: p0 */
    public boolean mo62913p0(AnnotatedMethod annotatedMethod) {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public String[] mo62914q(Class cls, Enum[] enumArr, String[] strArr) {
        return strArr;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean mo62915q0(Annotated annotated) {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public Object mo62916r(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean mo62917r0(AnnotatedMember annotatedMember) {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public JsonFormat.Value mo62918s(Annotated annotated) {
        return JsonFormat.Value.m61765b();
    }

    /* JADX INFO: renamed from: s0 */
    public Boolean mo62919s0(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: t */
    public String mo62920t(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean mo62921t0(Annotation annotation) {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public JacksonInject.Value mo62922u(AnnotatedMember annotatedMember) {
        Object objMo62924v = mo62924v(annotatedMember);
        if (objMo62924v != null) {
            return JacksonInject.Value.m61743c(objMo62924v);
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public Boolean mo62923u0(AnnotatedClass annotatedClass) {
        return null;
    }

    /* JADX INFO: renamed from: v */
    public Object mo62924v(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public Boolean mo62925v0(AnnotatedMember annotatedMember) {
        return null;
    }

    /* JADX INFO: renamed from: w */
    public Object mo62926w(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: x */
    public Object mo62927x(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public JavaType mo62928x0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) {
        return javaType;
    }

    /* JADX INFO: renamed from: y */
    public Boolean mo62929y(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public JavaType mo62930y0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) {
        return javaType;
    }

    /* JADX INFO: renamed from: z */
    public PropertyName mo62931z(Annotated annotated) {
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public AnnotatedMethod mo62932z0(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, AnnotatedMethod annotatedMethod2) {
        return null;
    }
}
