package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class AnnotationIntrospectorPair extends AnnotationIntrospector implements Serializable {

    /* JADX INFO: renamed from: b */
    protected final AnnotationIntrospector f70871b;

    /* JADX INFO: renamed from: c */
    protected final AnnotationIntrospector f70872c;

    public AnnotationIntrospectorPair(AnnotationIntrospector annotationIntrospector, AnnotationIntrospector annotationIntrospector2) {
        this.f70871b = annotationIntrospector;
        this.f70872c = annotationIntrospector2;
    }

    /* JADX INFO: renamed from: C0 */
    public static AnnotationIntrospector m64514C0(AnnotationIntrospector annotationIntrospector, AnnotationIntrospector annotationIntrospector2) {
        if (annotationIntrospector == null) {
            return annotationIntrospector2;
        }
        return annotationIntrospector2 == null ? annotationIntrospector : new AnnotationIntrospectorPair(annotationIntrospector, annotationIntrospector2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: A */
    public PropertyName mo62859A(Annotated annotated) {
        PropertyName propertyNameMo62859A;
        PropertyName propertyNameMo62859A2 = this.f70871b.mo62859A(annotated);
        if (propertyNameMo62859A2 == null) {
            return this.f70872c.mo62859A(annotated);
        }
        return (propertyNameMo62859A2 != PropertyName.f70171f || (propertyNameMo62859A = this.f70872c.mo62859A(annotated)) == null) ? propertyNameMo62859A2 : propertyNameMo62859A;
    }

    /* JADX INFO: renamed from: A0 */
    protected Object m64515A0(Object obj, Class cls) {
        if (obj == null || obj == cls) {
            return null;
        }
        if ((obj instanceof Class) && ClassUtil.m65491J((Class) obj)) {
            return null;
        }
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: B */
    public Object mo62860B(AnnotatedClass annotatedClass) {
        Object objMo62860B = this.f70871b.mo62860B(annotatedClass);
        return objMo62860B == null ? this.f70872c.mo62860B(annotatedClass) : objMo62860B;
    }

    /* JADX INFO: renamed from: B0 */
    protected boolean m64516B0(Object obj, Class cls) {
        if (obj == null || obj == cls) {
            return false;
        }
        if (obj instanceof Class) {
            return !ClassUtil.m65491J((Class) obj);
        }
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: C */
    public Object mo62861C(Annotated annotated) {
        Object objMo62861C = this.f70871b.mo62861C(annotated);
        return m64516B0(objMo62861C, JsonSerializer.None.class) ? objMo62861C : m64515A0(this.f70872c.mo62861C(annotated), JsonSerializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: D */
    public ObjectIdInfo mo62862D(Annotated annotated) {
        ObjectIdInfo objectIdInfoMo62862D = this.f70871b.mo62862D(annotated);
        return objectIdInfoMo62862D == null ? this.f70872c.mo62862D(annotated) : objectIdInfoMo62862D;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: E */
    public ObjectIdInfo mo62863E(Annotated annotated, ObjectIdInfo objectIdInfo) {
        return this.f70871b.mo62863E(annotated, this.f70872c.mo62863E(annotated, objectIdInfo));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: F */
    public Class mo62864F(AnnotatedClass annotatedClass) {
        Class clsMo62864F = this.f70871b.mo62864F(annotatedClass);
        return clsMo62864F == null ? this.f70872c.mo62864F(annotatedClass) : clsMo62864F;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: G */
    public JsonPOJOBuilder.Value mo62865G(AnnotatedClass annotatedClass) {
        JsonPOJOBuilder.Value valueMo62865G = this.f70871b.mo62865G(annotatedClass);
        return valueMo62865G == null ? this.f70872c.mo62865G(annotatedClass) : valueMo62865G;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: H */
    public JsonProperty.Access mo62866H(Annotated annotated) {
        JsonProperty.Access accessMo62866H = this.f70871b.mo62866H(annotated);
        if (accessMo62866H != null && accessMo62866H != JsonProperty.Access.AUTO) {
            return accessMo62866H;
        }
        JsonProperty.Access accessMo62866H2 = this.f70872c.mo62866H(annotated);
        return accessMo62866H2 != null ? accessMo62866H2 : JsonProperty.Access.AUTO;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: I */
    public List mo62867I(Annotated annotated) {
        List listMo62867I = this.f70871b.mo62867I(annotated);
        return listMo62867I == null ? this.f70872c.mo62867I(annotated) : listMo62867I;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: J */
    public TypeResolverBuilder mo62868J(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        TypeResolverBuilder typeResolverBuilderMo62868J = this.f70871b.mo62868J(mapperConfig, annotatedMember, javaType);
        return typeResolverBuilderMo62868J == null ? this.f70872c.mo62868J(mapperConfig, annotatedMember, javaType) : typeResolverBuilderMo62868J;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: K */
    public String mo62869K(Annotated annotated) {
        String strMo62869K = this.f70871b.mo62869K(annotated);
        return (strMo62869K == null || strMo62869K.isEmpty()) ? this.f70872c.mo62869K(annotated) : strMo62869K;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: L */
    public String mo62870L(Annotated annotated) {
        String strMo62870L = this.f70871b.mo62870L(annotated);
        return strMo62870L == null ? this.f70872c.mo62870L(annotated) : strMo62870L;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: M */
    public JsonIgnoreProperties.Value mo62871M(MapperConfig mapperConfig, Annotated annotated) {
        JsonIgnoreProperties.Value valueMo62871M = this.f70872c.mo62871M(mapperConfig, annotated);
        JsonIgnoreProperties.Value valueMo62871M2 = this.f70871b.mo62871M(mapperConfig, annotated);
        return valueMo62871M == null ? valueMo62871M2 : valueMo62871M.m61793n(valueMo62871M2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: N */
    public JsonIgnoreProperties.Value mo62872N(Annotated annotated) {
        JsonIgnoreProperties.Value valueMo62872N = this.f70872c.mo62872N(annotated);
        JsonIgnoreProperties.Value valueMo62872N2 = this.f70871b.mo62872N(annotated);
        return valueMo62872N == null ? valueMo62872N2 : valueMo62872N.m61793n(valueMo62872N2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: O */
    public JsonInclude.Value mo62873O(Annotated annotated) {
        JsonInclude.Value valueMo62873O = this.f70872c.mo62873O(annotated);
        JsonInclude.Value valueMo62873O2 = this.f70871b.mo62873O(annotated);
        return valueMo62873O == null ? valueMo62873O2 : valueMo62873O.m61806o(valueMo62873O2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: P */
    public JsonIncludeProperties.Value mo62874P(MapperConfig mapperConfig, Annotated annotated) {
        JsonIncludeProperties.Value valueMo62874P = this.f70872c.mo62874P(mapperConfig, annotated);
        JsonIncludeProperties.Value valueMo62874P2 = this.f70871b.mo62874P(mapperConfig, annotated);
        return valueMo62874P == null ? valueMo62874P2 : valueMo62874P.m61813f(valueMo62874P2);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: Q */
    public Integer mo62875Q(Annotated annotated) {
        Integer numMo62875Q = this.f70871b.mo62875Q(annotated);
        return numMo62875Q == null ? this.f70872c.mo62875Q(annotated) : numMo62875Q;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: R */
    public TypeResolverBuilder mo62876R(MapperConfig mapperConfig, AnnotatedMember annotatedMember, JavaType javaType) {
        TypeResolverBuilder typeResolverBuilderMo62876R = this.f70871b.mo62876R(mapperConfig, annotatedMember, javaType);
        return typeResolverBuilderMo62876R == null ? this.f70872c.mo62876R(mapperConfig, annotatedMember, javaType) : typeResolverBuilderMo62876R;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: S */
    public AnnotationIntrospector.ReferenceProperty mo62877S(AnnotatedMember annotatedMember) {
        AnnotationIntrospector.ReferenceProperty referencePropertyMo62877S = this.f70871b.mo62877S(annotatedMember);
        return referencePropertyMo62877S == null ? this.f70872c.mo62877S(annotatedMember) : referencePropertyMo62877S;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: T */
    public PropertyName mo62878T(MapperConfig mapperConfig, AnnotatedField annotatedField, PropertyName propertyName) {
        PropertyName propertyNameMo62878T = this.f70872c.mo62878T(mapperConfig, annotatedField, propertyName);
        return propertyNameMo62878T == null ? this.f70871b.mo62878T(mapperConfig, annotatedField, propertyName) : propertyNameMo62878T;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: U */
    public PropertyName mo62879U(AnnotatedClass annotatedClass) {
        PropertyName propertyNameMo62879U;
        PropertyName propertyNameMo62879U2 = this.f70871b.mo62879U(annotatedClass);
        if (propertyNameMo62879U2 == null) {
            return this.f70872c.mo62879U(annotatedClass);
        }
        return (propertyNameMo62879U2.m63333e() || (propertyNameMo62879U = this.f70872c.mo62879U(annotatedClass)) == null) ? propertyNameMo62879U2 : propertyNameMo62879U;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: V */
    public Object mo62880V(AnnotatedMember annotatedMember) {
        Object objMo62880V = this.f70871b.mo62880V(annotatedMember);
        return objMo62880V == null ? this.f70872c.mo62880V(annotatedMember) : objMo62880V;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: W */
    public Object mo62881W(Annotated annotated) {
        Object objMo62881W = this.f70871b.mo62881W(annotated);
        return objMo62881W == null ? this.f70872c.mo62881W(annotated) : objMo62881W;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: X */
    public String[] mo62882X(AnnotatedClass annotatedClass) {
        String[] strArrMo62882X = this.f70871b.mo62882X(annotatedClass);
        return strArrMo62882X == null ? this.f70872c.mo62882X(annotatedClass) : strArrMo62882X;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: Y */
    public Boolean mo62883Y(Annotated annotated) {
        Boolean boolMo62883Y = this.f70871b.mo62883Y(annotated);
        return boolMo62883Y == null ? this.f70872c.mo62883Y(annotated) : boolMo62883Y;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: Z */
    public JsonSerialize.Typing mo62884Z(Annotated annotated) {
        JsonSerialize.Typing typingMo62884Z = this.f70871b.mo62884Z(annotated);
        return typingMo62884Z == null ? this.f70872c.mo62884Z(annotated) : typingMo62884Z;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: a0 */
    public Object mo62886a0(Annotated annotated) {
        Object objMo62886a0 = this.f70871b.mo62886a0(annotated);
        return m64516B0(objMo62886a0, JsonSerializer.None.class) ? objMo62886a0 : m64515A0(this.f70872c.mo62886a0(annotated), JsonSerializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: b0 */
    public JsonSetter.Value mo62888b0(Annotated annotated) {
        JsonSetter.Value valueMo62888b0 = this.f70872c.mo62888b0(annotated);
        JsonSetter.Value valueMo62888b1 = this.f70871b.mo62888b0(annotated);
        return valueMo62888b0 == null ? valueMo62888b1 : valueMo62888b0.m61821i(valueMo62888b1);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: c0 */
    public List mo62890c0(Annotated annotated) {
        List listMo62890c0 = this.f70871b.mo62890c0(annotated);
        List listMo62890c1 = this.f70872c.mo62890c0(annotated);
        if (listMo62890c0 == null || listMo62890c0.isEmpty()) {
            return listMo62890c1;
        }
        if (listMo62890c1 == null || listMo62890c1.isEmpty()) {
            return listMo62890c0;
        }
        ArrayList arrayList = new ArrayList(listMo62890c0.size() + listMo62890c1.size());
        arrayList.addAll(listMo62890c0);
        arrayList.addAll(listMo62890c1);
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: d */
    public void mo62891d(MapperConfig mapperConfig, AnnotatedClass annotatedClass, List list) {
        this.f70871b.mo62891d(mapperConfig, annotatedClass, list);
        this.f70872c.mo62891d(mapperConfig, annotatedClass, list);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: d0 */
    public String mo62892d0(AnnotatedClass annotatedClass) {
        String strMo62892d0 = this.f70871b.mo62892d0(annotatedClass);
        return (strMo62892d0 == null || strMo62892d0.isEmpty()) ? this.f70872c.mo62892d0(annotatedClass) : strMo62892d0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: e */
    public VisibilityChecker mo62893e(AnnotatedClass annotatedClass, VisibilityChecker visibilityChecker) {
        return this.f70871b.mo62893e(annotatedClass, this.f70872c.mo62893e(annotatedClass, visibilityChecker));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: e0 */
    public TypeResolverBuilder mo62894e0(MapperConfig mapperConfig, AnnotatedClass annotatedClass, JavaType javaType) {
        TypeResolverBuilder typeResolverBuilderMo62894e0 = this.f70871b.mo62894e0(mapperConfig, annotatedClass, javaType);
        return typeResolverBuilderMo62894e0 == null ? this.f70872c.mo62894e0(mapperConfig, annotatedClass, javaType) : typeResolverBuilderMo62894e0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: f */
    public Object mo62895f(Annotated annotated) {
        Object objMo62895f = this.f70871b.mo62895f(annotated);
        return m64516B0(objMo62895f, JsonDeserializer.None.class) ? objMo62895f : m64515A0(this.f70872c.mo62895f(annotated), JsonDeserializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: f0 */
    public NameTransformer mo62896f0(AnnotatedMember annotatedMember) {
        NameTransformer nameTransformerMo62896f0 = this.f70871b.mo62896f0(annotatedMember);
        return nameTransformerMo62896f0 == null ? this.f70872c.mo62896f0(annotatedMember) : nameTransformerMo62896f0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: g */
    public Object mo62897g(Annotated annotated) {
        Object objMo62897g = this.f70871b.mo62897g(annotated);
        return m64516B0(objMo62897g, JsonSerializer.None.class) ? objMo62897g : m64515A0(this.f70872c.mo62897g(annotated), JsonSerializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: g0 */
    public Object mo62898g0(AnnotatedClass annotatedClass) {
        Object objMo62898g0 = this.f70871b.mo62898g0(annotatedClass);
        return objMo62898g0 == null ? this.f70872c.mo62898g0(annotatedClass) : objMo62898g0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: i */
    public JsonCreator.Mode mo62899i(MapperConfig mapperConfig, Annotated annotated) {
        JsonCreator.Mode modeMo62899i = this.f70871b.mo62899i(mapperConfig, annotated);
        return modeMo62899i == null ? this.f70872c.mo62899i(mapperConfig, annotated) : modeMo62899i;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: i0 */
    public Class[] mo62900i0(Annotated annotated) {
        Class[] clsArrMo62900i0 = this.f70871b.mo62900i0(annotated);
        return clsArrMo62900i0 == null ? this.f70872c.mo62900i0(annotated) : clsArrMo62900i0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: j */
    public JsonCreator.Mode mo62901j(Annotated annotated) {
        JsonCreator.Mode modeMo62901j = this.f70871b.mo62901j(annotated);
        return modeMo62901j != null ? modeMo62901j : this.f70872c.mo62901j(annotated);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: j0 */
    public PropertyName mo62902j0(Annotated annotated) {
        PropertyName propertyNameMo62902j0;
        PropertyName propertyNameMo62902j1 = this.f70871b.mo62902j0(annotated);
        if (propertyNameMo62902j1 == null) {
            return this.f70872c.mo62902j0(annotated);
        }
        return (propertyNameMo62902j1 != PropertyName.f70171f || (propertyNameMo62902j0 = this.f70872c.mo62902j0(annotated)) == null) ? propertyNameMo62902j1 : propertyNameMo62902j0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: k */
    public Enum mo62903k(Class cls) {
        Enum enumMo62903k = this.f70871b.mo62903k(cls);
        return enumMo62903k == null ? this.f70872c.mo62903k(cls) : enumMo62903k;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: k0 */
    public Boolean mo62904k0(Annotated annotated) {
        Boolean boolMo62904k0 = this.f70871b.mo62904k0(annotated);
        return boolMo62904k0 == null ? this.f70872c.mo62904k0(annotated) : boolMo62904k0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: l0 */
    public boolean mo62905l0(AnnotatedMethod annotatedMethod) {
        return this.f70871b.mo62905l0(annotatedMethod) || this.f70872c.mo62905l0(annotatedMethod);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: m */
    public Object mo62906m(AnnotatedMember annotatedMember) {
        Object objMo62906m = this.f70871b.mo62906m(annotatedMember);
        return objMo62906m == null ? this.f70872c.mo62906m(annotatedMember) : objMo62906m;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: m0 */
    public Boolean mo62907m0(Annotated annotated) {
        Boolean boolMo62907m0 = this.f70871b.mo62907m0(annotated);
        return boolMo62907m0 == null ? this.f70872c.mo62907m0(annotated) : boolMo62907m0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: n */
    public Object mo62908n(Annotated annotated) {
        Object objMo62908n = this.f70871b.mo62908n(annotated);
        return objMo62908n == null ? this.f70872c.mo62908n(annotated) : objMo62908n;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: n0 */
    public Boolean mo62909n0(MapperConfig mapperConfig, Annotated annotated) {
        Boolean boolMo62909n0 = this.f70871b.mo62909n0(mapperConfig, annotated);
        return boolMo62909n0 == null ? this.f70872c.mo62909n0(mapperConfig, annotated) : boolMo62909n0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: o */
    public Object mo62910o(Annotated annotated) {
        Object objMo62910o = this.f70871b.mo62910o(annotated);
        return m64516B0(objMo62910o, JsonDeserializer.None.class) ? objMo62910o : m64515A0(this.f70872c.mo62910o(annotated), JsonDeserializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: o0 */
    public Boolean mo62911o0(Annotated annotated) {
        Boolean boolMo62911o0 = this.f70871b.mo62911o0(annotated);
        return boolMo62911o0 == null ? this.f70872c.mo62911o0(annotated) : boolMo62911o0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: p */
    public void mo62912p(Class cls, Enum[] enumArr, String[][] strArr) {
        this.f70872c.mo62912p(cls, enumArr, strArr);
        this.f70871b.mo62912p(cls, enumArr, strArr);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: p0 */
    public boolean mo62913p0(AnnotatedMethod annotatedMethod) {
        return this.f70871b.mo62913p0(annotatedMethod) || this.f70872c.mo62913p0(annotatedMethod);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: q */
    public String[] mo62914q(Class cls, Enum[] enumArr, String[] strArr) {
        return this.f70871b.mo62914q(cls, enumArr, this.f70872c.mo62914q(cls, enumArr, strArr));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: q0 */
    public boolean mo62915q0(Annotated annotated) {
        return this.f70871b.mo62915q0(annotated) || this.f70872c.mo62915q0(annotated);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: r */
    public Object mo62916r(Annotated annotated) {
        Object objMo62916r = this.f70871b.mo62916r(annotated);
        return objMo62916r == null ? this.f70872c.mo62916r(annotated) : objMo62916r;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: r0 */
    public boolean mo62917r0(AnnotatedMember annotatedMember) {
        return this.f70871b.mo62917r0(annotatedMember) || this.f70872c.mo62917r0(annotatedMember);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: s */
    public JsonFormat.Value mo62918s(Annotated annotated) {
        JsonFormat.Value valueMo62918s = this.f70871b.mo62918s(annotated);
        JsonFormat.Value valueMo62918s2 = this.f70872c.mo62918s(annotated);
        return valueMo62918s2 == null ? valueMo62918s : valueMo62918s2.m61781t(valueMo62918s);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: s0 */
    public Boolean mo62919s0(AnnotatedMember annotatedMember) {
        Boolean boolMo62919s0 = this.f70871b.mo62919s0(annotatedMember);
        return boolMo62919s0 == null ? this.f70872c.mo62919s0(annotatedMember) : boolMo62919s0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: t */
    public String mo62920t(AnnotatedMember annotatedMember) {
        String strMo62920t = this.f70871b.mo62920t(annotatedMember);
        return strMo62920t == null ? this.f70872c.mo62920t(annotatedMember) : strMo62920t;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: t0 */
    public boolean mo62921t0(Annotation annotation) {
        return this.f70871b.mo62921t0(annotation) || this.f70872c.mo62921t0(annotation);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: u */
    public JacksonInject.Value mo62922u(AnnotatedMember annotatedMember) {
        JacksonInject.Value valueMo62922u;
        JacksonInject.Value valueMo62922u2 = this.f70871b.mo62922u(annotatedMember);
        if ((valueMo62922u2 != null && valueMo62922u2.m61746f() != null) || (valueMo62922u = this.f70872c.mo62922u(annotatedMember)) == null) {
            return valueMo62922u2;
        }
        if (valueMo62922u2 != null) {
            valueMo62922u = valueMo62922u2.m61750k(valueMo62922u.m61746f());
        }
        return valueMo62922u;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: u0 */
    public Boolean mo62923u0(AnnotatedClass annotatedClass) {
        Boolean boolMo62923u0 = this.f70871b.mo62923u0(annotatedClass);
        return boolMo62923u0 == null ? this.f70872c.mo62923u0(annotatedClass) : boolMo62923u0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: v */
    public Object mo62924v(AnnotatedMember annotatedMember) {
        Object objMo62924v = this.f70871b.mo62924v(annotatedMember);
        return objMo62924v == null ? this.f70872c.mo62924v(annotatedMember) : objMo62924v;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: v0 */
    public Boolean mo62925v0(AnnotatedMember annotatedMember) {
        Boolean boolMo62925v0 = this.f70871b.mo62925v0(annotatedMember);
        return boolMo62925v0 == null ? this.f70872c.mo62925v0(annotatedMember) : boolMo62925v0;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: w */
    public Object mo62926w(Annotated annotated) {
        Object objMo62926w = this.f70871b.mo62926w(annotated);
        return m64516B0(objMo62926w, KeyDeserializer.None.class) ? objMo62926w : m64515A0(this.f70872c.mo62926w(annotated), KeyDeserializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: x */
    public Object mo62927x(Annotated annotated) {
        Object objMo62927x = this.f70871b.mo62927x(annotated);
        return m64516B0(objMo62927x, JsonSerializer.None.class) ? objMo62927x : m64515A0(this.f70872c.mo62927x(annotated), JsonSerializer.None.class);
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: x0 */
    public JavaType mo62928x0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) {
        return this.f70871b.mo62928x0(mapperConfig, annotated, this.f70872c.mo62928x0(mapperConfig, annotated, javaType));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: y */
    public Boolean mo62929y(Annotated annotated) {
        Boolean boolMo62929y = this.f70871b.mo62929y(annotated);
        return boolMo62929y == null ? this.f70872c.mo62929y(annotated) : boolMo62929y;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: y0 */
    public JavaType mo62930y0(MapperConfig mapperConfig, Annotated annotated, JavaType javaType) {
        return this.f70871b.mo62930y0(mapperConfig, annotated, this.f70872c.mo62930y0(mapperConfig, annotated, javaType));
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: z */
    public PropertyName mo62931z(Annotated annotated) {
        PropertyName propertyNameMo62931z;
        PropertyName propertyNameMo62931z2 = this.f70871b.mo62931z(annotated);
        if (propertyNameMo62931z2 == null) {
            return this.f70872c.mo62931z(annotated);
        }
        return (propertyNameMo62931z2 != PropertyName.f70171f || (propertyNameMo62931z = this.f70872c.mo62931z(annotated)) == null) ? propertyNameMo62931z2 : propertyNameMo62931z;
    }

    @Override // com.fasterxml.jackson.databind.AnnotationIntrospector
    /* JADX INFO: renamed from: z0 */
    public AnnotatedMethod mo62932z0(MapperConfig mapperConfig, AnnotatedMethod annotatedMethod, AnnotatedMethod annotatedMethod2) {
        AnnotatedMethod annotatedMethodMo62932z0 = this.f70871b.mo62932z0(mapperConfig, annotatedMethod, annotatedMethod2);
        return annotatedMethodMo62932z0 == null ? this.f70872c.mo62932z0(mapperConfig, annotatedMethod, annotatedMethod2) : annotatedMethodMo62932z0;
    }
}
