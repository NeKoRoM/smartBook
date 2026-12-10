package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class BasicBeanDescription extends BeanDescription {

    /* JADX INFO: renamed from: j */
    private static final Class[] f70874j = new Class[0];

    /* JADX INFO: renamed from: b */
    protected final POJOPropertiesCollector f70875b;

    /* JADX INFO: renamed from: c */
    protected final MapperConfig f70876c;

    /* JADX INFO: renamed from: d */
    protected final AnnotationIntrospector f70877d;

    /* JADX INFO: renamed from: e */
    protected final AnnotatedClass f70878e;

    /* JADX INFO: renamed from: f */
    protected Class[] f70879f;

    /* JADX INFO: renamed from: g */
    protected boolean f70880g;

    /* JADX INFO: renamed from: h */
    protected List f70881h;

    /* JADX INFO: renamed from: i */
    protected ObjectIdInfo f70882i;

    protected BasicBeanDescription(MapperConfig mapperConfig, JavaType javaType, AnnotatedClass annotatedClass, List list) {
        super(javaType);
        this.f70875b = null;
        this.f70876c = mapperConfig;
        if (mapperConfig == null) {
            this.f70877d = null;
        } else {
            this.f70877d = mapperConfig.m63508g();
        }
        this.f70878e = annotatedClass;
        this.f70881h = list;
    }

    protected BasicBeanDescription(POJOPropertiesCollector pOJOPropertiesCollector) {
        this(pOJOPropertiesCollector, pOJOPropertiesCollector.m64637K(), pOJOPropertiesCollector.m64628B());
        this.f70882i = pOJOPropertiesCollector.m64634H();
    }

    protected BasicBeanDescription(POJOPropertiesCollector pOJOPropertiesCollector, JavaType javaType, AnnotatedClass annotatedClass) {
        super(javaType);
        this.f70875b = pOJOPropertiesCollector;
        MapperConfig mapperConfigM64629C = pOJOPropertiesCollector.m64629C();
        this.f70876c = mapperConfigM64629C;
        if (mapperConfigM64629C == null) {
            this.f70877d = null;
        } else {
            this.f70877d = mapperConfigM64629C.m63508g();
        }
        this.f70878e = annotatedClass;
    }

    /* JADX INFO: renamed from: I */
    public static BasicBeanDescription m64521I(POJOPropertiesCollector pOJOPropertiesCollector) {
        return new BasicBeanDescription(pOJOPropertiesCollector);
    }

    /* JADX INFO: renamed from: J */
    public static BasicBeanDescription m64522J(MapperConfig mapperConfig, JavaType javaType, AnnotatedClass annotatedClass) {
        return new BasicBeanDescription(mapperConfig, javaType, annotatedClass, Collections.emptyList());
    }

    /* JADX INFO: renamed from: K */
    public static BasicBeanDescription m64523K(POJOPropertiesCollector pOJOPropertiesCollector) {
        return new BasicBeanDescription(pOJOPropertiesCollector);
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: A */
    public boolean mo62938A() {
        return this.f70878e.m64430t();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: B */
    public Object mo62939B(boolean z2) {
        AnnotatedConstructor annotatedConstructorM64428r = this.f70878e.m64428r();
        if (annotatedConstructorM64428r == null) {
            return null;
        }
        if (z2) {
            annotatedConstructorM64428r.m64483i(this.f70876c.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        try {
            return annotatedConstructorM64428r.mo64455r();
        } catch (Exception e3) {
            e = e3;
            while (e.getCause() != null) {
                e = e.getCause();
            }
            ClassUtil.m65523h0(e);
            ClassUtil.m65527j0(e);
            throw new IllegalArgumentException("Failed to instantiate bean of type " + this.f70878e.m64425o().getName() + ": (" + e.getClass().getName() + ") " + ClassUtil.m65536o(e), e);
        }
    }

    /* JADX INFO: renamed from: D */
    protected Converter m64524D(Object obj) {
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
            HandlerInstantiator handlerInstantiatorM63522w = this.f70876c.m63522w();
            Converter converterM63479a = handlerInstantiatorM63522w != null ? handlerInstantiatorM63522w.m63479a(this.f70876c, this.f70878e, cls) : null;
            return converterM63479a == null ? (Converter) ClassUtil.m65530l(cls, this.f70876c.m63504b()) : converterM63479a;
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    /* JADX INFO: renamed from: E */
    protected List m64525E() {
        if (this.f70881h == null) {
            this.f70881h = this.f70875b.m64635I();
        }
        return this.f70881h;
    }

    /* JADX INFO: renamed from: F */
    public boolean m64526F(BeanPropertyDefinition beanPropertyDefinition) {
        if (m64529L(beanPropertyDefinition.mo64556b())) {
            return false;
        }
        m64525E().add(beanPropertyDefinition);
        return true;
    }

    /* JADX INFO: renamed from: G */
    protected AnnotatedAndMetadata m64527G(AnnotatedMethod annotatedMethod) {
        Class clsMo64460y;
        if (!m62957q().isAssignableFrom(annotatedMethod.m64490E())) {
            return null;
        }
        JsonCreator.Mode modeMo62899i = this.f70877d.mo62899i(this.f70876c, annotatedMethod);
        if (modeMo62899i != null) {
            if (modeMo62899i == JsonCreator.Mode.DISABLED) {
                return null;
            }
            return AnnotatedAndMetadata.m64418a(annotatedMethod, modeMo62899i);
        }
        String name = annotatedMethod.getName();
        if ("valueOf".equals(name) && annotatedMethod.mo64458w() == 1) {
            return AnnotatedAndMetadata.m64418a(annotatedMethod, modeMo62899i);
        }
        if ("fromString".equals(name) && annotatedMethod.mo64458w() == 1 && ((clsMo64460y = annotatedMethod.mo64460y(0)) == String.class || CharSequence.class.isAssignableFrom(clsMo64460y))) {
            return AnnotatedAndMetadata.m64418a(annotatedMethod, modeMo62899i);
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public BeanPropertyDefinition m64528H(PropertyName propertyName) {
        for (BeanPropertyDefinition beanPropertyDefinition : m64525E()) {
            if (beanPropertyDefinition.mo64551C(propertyName)) {
                return beanPropertyDefinition;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public boolean m64529L(PropertyName propertyName) {
        return m64528H(propertyName) != null;
    }

    /* JADX INFO: renamed from: M */
    protected boolean m64530M(AnnotatedMethod annotatedMethod) {
        Class clsMo64460y;
        if (!m62957q().isAssignableFrom(annotatedMethod.m64490E())) {
            return false;
        }
        JsonCreator.Mode modeMo62899i = this.f70877d.mo62899i(this.f70876c, annotatedMethod);
        if (modeMo62899i != null && modeMo62899i != JsonCreator.Mode.DISABLED) {
            return true;
        }
        String name = annotatedMethod.getName();
        if ("valueOf".equals(name) && annotatedMethod.mo64458w() == 1) {
            return true;
        }
        return "fromString".equals(name) && annotatedMethod.mo64458w() == 1 && ((clsMo64460y = annotatedMethod.mo64460y(0)) == String.class || CharSequence.class.isAssignableFrom(clsMo64460y));
    }

    /* JADX INFO: renamed from: N */
    public boolean m64531N(String str) {
        Iterator it = m64525E().iterator();
        while (it.hasNext()) {
            if (((BeanPropertyDefinition) it.next()).getName().equals(str)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: a */
    public AnnotatedMember mo62941a() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f70875b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        AnnotatedMember annotatedMemberM64659y = pOJOPropertiesCollector.m64659y();
        if (annotatedMemberM64659y != null) {
            if (Map.class.isAssignableFrom(annotatedMemberM64659y.mo64414d())) {
                return annotatedMemberM64659y;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on method %s(): return type is not instance of java.util.Map", annotatedMemberM64659y.getName()));
        }
        AnnotatedMember annotatedMemberM64658x = this.f70875b.m64658x();
        if (annotatedMemberM64658x == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(annotatedMemberM64658x.mo64414d())) {
            return annotatedMemberM64658x;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-getter' annotation on field '%s': type is not instance of java.util.Map", annotatedMemberM64658x.getName()));
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: b */
    public AnnotatedMember mo62942b() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f70875b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        AnnotatedMethod annotatedMethodM64627A = pOJOPropertiesCollector.m64627A();
        if (annotatedMethodM64627A != null) {
            Class clsMo64460y = annotatedMethodM64627A.mo64460y(0);
            if (clsMo64460y == String.class || clsMo64460y == Object.class) {
                return annotatedMethodM64627A;
            }
            throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on method '%s()': first argument not of type String or Object, but %s", annotatedMethodM64627A.getName(), clsMo64460y.getName()));
        }
        AnnotatedMember annotatedMemberM64660z = this.f70875b.m64660z();
        if (annotatedMemberM64660z == null) {
            return null;
        }
        if (Map.class.isAssignableFrom(annotatedMemberM64660z.mo64414d())) {
            return annotatedMemberM64660z;
        }
        throw new IllegalArgumentException(String.format("Invalid 'any-setter' annotation on field '%s': type is not instance of java.util.Map", annotatedMemberM64660z.getName()));
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: c */
    public List mo62943c() {
        ArrayList arrayList = null;
        HashSet hashSet = null;
        for (BeanPropertyDefinition beanPropertyDefinition : m64525E()) {
            AnnotationIntrospector.ReferenceProperty referencePropertyMo64562k = beanPropertyDefinition.mo64562k();
            if (referencePropertyMo64562k != null && referencePropertyMo64562k.m62936c()) {
                String strM62935b = referencePropertyMo64562k.m62935b();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashSet = new HashSet();
                    hashSet.add(strM62935b);
                } else if (!hashSet.add(strM62935b)) {
                    throw new IllegalArgumentException("Multiple back-reference properties with name " + ClassUtil.m65503V(strM62935b));
                }
                arrayList.add(beanPropertyDefinition);
            }
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: d */
    public AnnotatedConstructor mo62944d() {
        return this.f70878e.m64428r();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: e */
    public Class[] mo62945e() {
        if (!this.f70880g) {
            this.f70880g = true;
            AnnotationIntrospector annotationIntrospector = this.f70877d;
            Class[] clsArrMo62900i0 = annotationIntrospector == null ? null : annotationIntrospector.mo62900i0(this.f70878e);
            if (clsArrMo62900i0 == null && !this.f70876c.m63500F(MapperFeature.DEFAULT_VIEW_INCLUSION)) {
                clsArrMo62900i0 = f70874j;
            }
            this.f70879f = clsArrMo62900i0;
        }
        return this.f70879f;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: f */
    public Converter mo62946f() {
        AnnotationIntrospector annotationIntrospector = this.f70877d;
        if (annotationIntrospector == null) {
            return null;
        }
        return m64524D(annotationIntrospector.mo62908n(this.f70878e));
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: g */
    public JsonFormat.Value mo62947g(JsonFormat.Value value) {
        JsonFormat.Value valueMo62918s;
        AnnotationIntrospector annotationIntrospector = this.f70877d;
        if (annotationIntrospector != null && (valueMo62918s = annotationIntrospector.mo62918s(this.f70878e)) != null) {
            value = value == null ? valueMo62918s : value.m61781t(valueMo62918s);
        }
        JsonFormat.Value valueMo63516q = this.f70876c.mo63516q(this.f70878e.mo64414d());
        if (valueMo63516q != null) {
            return value == null ? valueMo63516q : value.m61781t(valueMo63516q);
        }
        return value;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: h */
    public Map mo62948h() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f70875b;
        return pOJOPropertiesCollector != null ? pOJOPropertiesCollector.m64631E() : Collections.emptyMap();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: i */
    public AnnotatedMember mo62949i() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f70875b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        return pOJOPropertiesCollector.m64632F();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: j */
    public AnnotatedMember mo62950j() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f70875b;
        if (pOJOPropertiesCollector == null) {
            return null;
        }
        return pOJOPropertiesCollector.m64633G();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: k */
    public AnnotatedMethod mo62951k(String str, Class[] clsArr) {
        return this.f70878e.m64424n(str, clsArr);
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: l */
    public Class mo62952l() {
        AnnotationIntrospector annotationIntrospector = this.f70877d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.mo62864F(this.f70878e);
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: m */
    public JsonPOJOBuilder.Value mo62953m() {
        AnnotationIntrospector annotationIntrospector = this.f70877d;
        if (annotationIntrospector == null) {
            return null;
        }
        return annotationIntrospector.mo62865G(this.f70878e);
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: n */
    public List mo62954n() {
        return m64525E();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: o */
    public JsonInclude.Value mo62955o(JsonInclude.Value value) {
        JsonInclude.Value valueMo62873O;
        AnnotationIntrospector annotationIntrospector = this.f70877d;
        if (annotationIntrospector == null || (valueMo62873O = annotationIntrospector.mo62873O(this.f70878e)) == null) {
            return value;
        }
        return value == null ? valueMo62873O : value.m61806o(valueMo62873O);
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: p */
    public Converter mo62956p() {
        AnnotationIntrospector annotationIntrospector = this.f70877d;
        if (annotationIntrospector == null) {
            return null;
        }
        return m64524D(annotationIntrospector.mo62881W(this.f70878e));
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: r */
    public Annotations mo62958r() {
        return this.f70878e.m64426p();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: s */
    public AnnotatedClass mo62959s() {
        return this.f70878e;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: t */
    public List mo62960t() {
        return this.f70878e.m64427q();
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: u */
    public List mo62961u() {
        List<AnnotatedConstructor> listM64427q = this.f70878e.m64427q();
        if (listM64427q.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (AnnotatedConstructor annotatedConstructor : listM64427q) {
            JsonCreator.Mode modeMo62899i = this.f70877d.mo62899i(this.f70876c, annotatedConstructor);
            if (modeMo62899i != JsonCreator.Mode.DISABLED) {
                arrayList.add(AnnotatedAndMetadata.m64418a(annotatedConstructor, modeMo62899i));
            }
        }
        return arrayList;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: v */
    public List mo62962v() {
        List<AnnotatedMethod> listM64429s = this.f70878e.m64429s();
        if (listM64429s.isEmpty()) {
            return listM64429s;
        }
        ArrayList arrayList = null;
        for (AnnotatedMethod annotatedMethod : listM64429s) {
            if (m64530M(annotatedMethod)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(annotatedMethod);
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: w */
    public List mo62963w() {
        List listM64429s = this.f70878e.m64429s();
        if (listM64429s.isEmpty()) {
            return Collections.emptyList();
        }
        Iterator it = listM64429s.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            AnnotatedAndMetadata annotatedAndMetadataM64527G = m64527G((AnnotatedMethod) it.next());
            if (annotatedAndMetadataM64527G != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(annotatedAndMetadataM64527G);
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: x */
    public Set mo62964x() {
        POJOPropertiesCollector pOJOPropertiesCollector = this.f70875b;
        Set setM64630D = pOJOPropertiesCollector == null ? null : pOJOPropertiesCollector.m64630D();
        return setM64630D == null ? Collections.emptySet() : setM64630D;
    }

    @Override // com.fasterxml.jackson.databind.BeanDescription
    /* JADX INFO: renamed from: y */
    public ObjectIdInfo mo62965y() {
        return this.f70882i;
    }
}
