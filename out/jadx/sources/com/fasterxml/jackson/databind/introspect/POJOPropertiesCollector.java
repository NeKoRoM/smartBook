package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.cfg.HandlerInstantiator;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes12.dex */
public class POJOPropertiesCollector {

    /* JADX INFO: renamed from: a */
    protected final MapperConfig f70928a;

    /* JADX INFO: renamed from: b */
    protected final AccessorNamingStrategy f70929b;

    /* JADX INFO: renamed from: c */
    protected final boolean f70930c;

    /* JADX INFO: renamed from: d */
    protected final JavaType f70931d;

    /* JADX INFO: renamed from: e */
    protected final AnnotatedClass f70932e;

    /* JADX INFO: renamed from: f */
    protected final VisibilityChecker f70933f;

    /* JADX INFO: renamed from: g */
    protected final AnnotationIntrospector f70934g;

    /* JADX INFO: renamed from: h */
    protected final boolean f70935h;

    /* JADX INFO: renamed from: i */
    protected boolean f70936i;

    /* JADX INFO: renamed from: j */
    protected LinkedHashMap f70937j;

    /* JADX INFO: renamed from: k */
    protected LinkedList f70938k;

    /* JADX INFO: renamed from: l */
    protected Map f70939l;

    /* JADX INFO: renamed from: m */
    protected LinkedList f70940m;

    /* JADX INFO: renamed from: n */
    protected LinkedList f70941n;

    /* JADX INFO: renamed from: o */
    protected LinkedList f70942o;

    /* JADX INFO: renamed from: p */
    protected LinkedList f70943p;

    /* JADX INFO: renamed from: q */
    protected LinkedList f70944q;

    /* JADX INFO: renamed from: r */
    protected LinkedList f70945r;

    /* JADX INFO: renamed from: s */
    protected HashSet f70946s;

    /* JADX INFO: renamed from: t */
    protected LinkedHashMap f70947t;

    /* JADX INFO: renamed from: u */
    protected final boolean f70948u;

    /* JADX INFO: renamed from: v */
    protected String f70949v = "set";

    protected POJOPropertiesCollector(MapperConfig mapperConfig, boolean z2, JavaType javaType, AnnotatedClass annotatedClass, AccessorNamingStrategy accessorNamingStrategy) {
        this.f70928a = mapperConfig;
        this.f70930c = z2;
        this.f70931d = javaType;
        this.f70932e = annotatedClass;
        if (mapperConfig.m63499E()) {
            this.f70935h = true;
            this.f70934g = mapperConfig.m63508g();
        } else {
            this.f70935h = false;
            this.f70934g = AnnotationIntrospector.m62858w0();
        }
        this.f70933f = mapperConfig.mo63521v(javaType.m63133s(), annotatedClass);
        this.f70929b = accessorNamingStrategy;
        this.f70948u = mapperConfig.m63500F(MapperFeature.USE_STD_BEAN_NAMING);
    }

    /* JADX INFO: renamed from: h */
    private boolean m64623h(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((POJOPropertyBuilder) it.next()).getMetadata().m63321f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private String m64624i(String str) {
        PropertyName propertyName;
        Map map = this.f70939l;
        return (map == null || (propertyName = (PropertyName) map.get(m64626m(str))) == null) ? str : propertyName.m63331c();
    }

    /* JADX INFO: renamed from: l */
    private PropertyNamingStrategy m64625l() {
        PropertyNamingStrategy propertyNamingStrategyM63483e;
        Object objMo62860B = this.f70934g.mo62860B(this.f70932e);
        if (objMo62860B == null) {
            return this.f70928a.m63525z();
        }
        if (objMo62860B instanceof PropertyNamingStrategy) {
            return (PropertyNamingStrategy) objMo62860B;
        }
        if (!(objMo62860B instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned PropertyNamingStrategy definition of type " + objMo62860B.getClass().getName() + "; expected type PropertyNamingStrategy or Class<PropertyNamingStrategy> instead");
        }
        Class cls = (Class) objMo62860B;
        if (cls == PropertyNamingStrategy.class) {
            return null;
        }
        if (PropertyNamingStrategy.class.isAssignableFrom(cls)) {
            HandlerInstantiator handlerInstantiatorM63522w = this.f70928a.m63522w();
            return (handlerInstantiatorM63522w == null || (propertyNamingStrategyM63483e = handlerInstantiatorM63522w.m63483e(this.f70928a, this.f70932e, cls)) == null) ? (PropertyNamingStrategy) ClassUtil.m65530l(cls, this.f70928a.m63504b()) : propertyNamingStrategyM63483e;
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<PropertyNamingStrategy>");
    }

    /* JADX INFO: renamed from: m */
    private PropertyName m64626m(String str) {
        return PropertyName.m63330b(str, null);
    }

    /* JADX INFO: renamed from: A */
    public AnnotatedMethod m64627A() {
        if (!this.f70936i) {
            m64657w();
        }
        LinkedList linkedList = this.f70942o;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m64638L("Multiple 'any-setter' methods defined (%s vs %s)", this.f70942o.get(0), this.f70942o.get(1));
        }
        return (AnnotatedMethod) this.f70942o.getFirst();
    }

    /* JADX INFO: renamed from: B */
    public AnnotatedClass m64628B() {
        return this.f70932e;
    }

    /* JADX INFO: renamed from: C */
    public MapperConfig m64629C() {
        return this.f70928a;
    }

    /* JADX INFO: renamed from: D */
    public Set m64630D() {
        return this.f70946s;
    }

    /* JADX INFO: renamed from: E */
    public Map m64631E() {
        if (!this.f70936i) {
            m64657w();
        }
        return this.f70947t;
    }

    /* JADX INFO: renamed from: F */
    public AnnotatedMember m64632F() {
        if (!this.f70936i) {
            m64657w();
        }
        LinkedList linkedList = this.f70944q;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m64638L("Multiple 'as-key' properties defined (%s vs %s)", this.f70944q.get(0), this.f70944q.get(1));
        }
        return (AnnotatedMember) this.f70944q.get(0);
    }

    /* JADX INFO: renamed from: G */
    public AnnotatedMember m64633G() {
        if (!this.f70936i) {
            m64657w();
        }
        LinkedList linkedList = this.f70945r;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m64638L("Multiple 'as-value' properties defined (%s vs %s)", this.f70945r.get(0), this.f70945r.get(1));
        }
        return (AnnotatedMember) this.f70945r.get(0);
    }

    /* JADX INFO: renamed from: H */
    public ObjectIdInfo m64634H() {
        ObjectIdInfo objectIdInfoMo62862D = this.f70934g.mo62862D(this.f70932e);
        return objectIdInfoMo62862D != null ? this.f70934g.mo62863E(this.f70932e, objectIdInfoMo62862D) : objectIdInfoMo62862D;
    }

    /* JADX INFO: renamed from: I */
    public List m64635I() {
        return new ArrayList(m64636J().values());
    }

    /* JADX INFO: renamed from: J */
    protected Map m64636J() {
        if (!this.f70936i) {
            m64657w();
        }
        return this.f70937j;
    }

    /* JADX INFO: renamed from: K */
    public JavaType m64637K() {
        return this.f70931d;
    }

    /* JADX INFO: renamed from: L */
    protected void m64638L(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f70932e + ": " + str);
    }

    /* JADX INFO: renamed from: a */
    protected void m64639a(Map map, AnnotatedParameter annotatedParameter) {
        JsonCreator.Mode modeMo62899i;
        String strMo62920t = this.f70934g.mo62920t(annotatedParameter);
        if (strMo62920t == null) {
            strMo62920t = "";
        }
        PropertyName propertyNameMo62931z = this.f70934g.mo62931z(annotatedParameter);
        boolean z2 = (propertyNameMo62931z == null || propertyNameMo62931z.m63336i()) ? false : true;
        if (!z2) {
            if (strMo62920t.isEmpty() || (modeMo62899i = this.f70934g.mo62899i(this.f70928a, annotatedParameter.m64500s())) == null || modeMo62899i == JsonCreator.Mode.DISABLED) {
                return;
            } else {
                propertyNameMo62931z = PropertyName.m63329a(strMo62920t);
            }
        }
        PropertyName propertyName = propertyNameMo62931z;
        String strM64624i = m64624i(strMo62920t);
        POJOPropertyBuilder pOJOPropertyBuilderM64648n = (z2 && strM64624i.isEmpty()) ? m64648n(map, propertyName) : m64649o(map, strM64624i);
        pOJOPropertyBuilderM64648n.m64689g0(annotatedParameter, propertyName, z2, true, false);
        this.f70938k.add(pOJOPropertyBuilderM64648n);
    }

    /* JADX INFO: renamed from: b */
    protected void m64640b(Map map) {
        if (this.f70935h) {
            Iterator it = this.f70932e.m64427q().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AnnotatedConstructor annotatedConstructor = (AnnotatedConstructor) it.next();
                if (this.f70938k == null) {
                    this.f70938k = new LinkedList();
                }
                int iMo64458w = annotatedConstructor.mo64458w();
                for (int i3 = 0; i3 < iMo64458w; i3++) {
                    m64639a(map, annotatedConstructor.m64502u(i3));
                }
            }
            for (AnnotatedMethod annotatedMethod : this.f70932e.m64429s()) {
                if (this.f70938k == null) {
                    this.f70938k = new LinkedList();
                }
                int iMo64458w2 = annotatedMethod.mo64458w();
                for (int i4 = 0; i4 < iMo64458w2; i4++) {
                    m64639a(map, annotatedMethod.m64502u(i4));
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m64641c(Map map) {
        PropertyName propertyNameM64626m;
        boolean z2;
        boolean z3;
        boolean z4;
        AnnotationIntrospector annotationIntrospector = this.f70934g;
        boolean z5 = (this.f70930c || this.f70928a.m63500F(MapperFeature.ALLOW_FINAL_FIELDS_AS_MUTATORS)) ? false : true;
        boolean zM63500F = this.f70928a.m63500F(MapperFeature.PROPAGATE_TRANSIENT_MARKER);
        for (AnnotatedField annotatedField : this.f70932e.m64423m()) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(annotationIntrospector.mo62909n0(this.f70928a, annotatedField))) {
                if (this.f70944q == null) {
                    this.f70944q = new LinkedList();
                }
                this.f70944q.add(annotatedField);
            }
            if (bool.equals(annotationIntrospector.mo62911o0(annotatedField))) {
                if (this.f70945r == null) {
                    this.f70945r = new LinkedList();
                }
                this.f70945r.add(annotatedField);
            } else {
                boolean zEquals = bool.equals(annotationIntrospector.mo62904k0(annotatedField));
                boolean zEquals2 = bool.equals(annotationIntrospector.mo62907m0(annotatedField));
                if (zEquals || zEquals2) {
                    if (zEquals) {
                        if (this.f70941n == null) {
                            this.f70941n = new LinkedList();
                        }
                        this.f70941n.add(annotatedField);
                    }
                    if (zEquals2) {
                        if (this.f70943p == null) {
                            this.f70943p = new LinkedList();
                        }
                        this.f70943p.add(annotatedField);
                    }
                } else {
                    String strMo62920t = annotationIntrospector.mo62920t(annotatedField);
                    if (strMo62920t == null) {
                        strMo62920t = annotatedField.getName();
                    }
                    String strMo64408d = this.f70929b.mo64408d(annotatedField, strMo62920t);
                    if (strMo64408d != null) {
                        PropertyName propertyNameM64626m2 = m64626m(strMo64408d);
                        PropertyName propertyNameMo62878T = annotationIntrospector.mo62878T(this.f70928a, annotatedField, propertyNameM64626m2);
                        if (propertyNameMo62878T != null && !propertyNameMo62878T.equals(propertyNameM64626m2)) {
                            if (this.f70939l == null) {
                                this.f70939l = new HashMap();
                            }
                            this.f70939l.put(propertyNameMo62878T, propertyNameM64626m2);
                        }
                        PropertyName propertyNameMo62859A = this.f70930c ? annotationIntrospector.mo62859A(annotatedField) : annotationIntrospector.mo62931z(annotatedField);
                        boolean z6 = propertyNameMo62859A != null;
                        if (z6 && propertyNameMo62859A.m63336i()) {
                            propertyNameM64626m = m64626m(strMo64408d);
                            z2 = false;
                        } else {
                            propertyNameM64626m = propertyNameMo62859A;
                            z2 = z6;
                        }
                        boolean zMo64733m = propertyNameM64626m != null;
                        if (!zMo64733m) {
                            zMo64733m = this.f70933f.mo64733m(annotatedField);
                        }
                        boolean zMo62917r0 = annotationIntrospector.mo62917r0(annotatedField);
                        if (!annotatedField.m64475t() || z6) {
                            z3 = zMo62917r0;
                            z4 = zMo64733m;
                        } else if (zM63500F) {
                            z4 = false;
                            z3 = true;
                        } else {
                            z3 = zMo62917r0;
                            z4 = false;
                        }
                        if (!z5 || propertyNameM64626m != null || z3 || !Modifier.isFinal(annotatedField.m64474s())) {
                            m64649o(map, strMo64408d).m64690h0(annotatedField, propertyNameM64626m, z2, z4, z3);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m64642d(Map map, AnnotatedMethod annotatedMethod, AnnotationIntrospector annotationIntrospector) {
        PropertyName propertyName;
        boolean z2;
        String strMo62920t;
        boolean z3;
        boolean zMo64731j;
        Class clsM64490E = annotatedMethod.m64490E();
        if (clsM64490E != Void.TYPE) {
            if (clsM64490E != Void.class || this.f70928a.m63500F(MapperFeature.ALLOW_VOID_VALUED_PROPERTIES)) {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(annotationIntrospector.mo62904k0(annotatedMethod))) {
                    if (this.f70940m == null) {
                        this.f70940m = new LinkedList();
                    }
                    this.f70940m.add(annotatedMethod);
                    return;
                }
                if (bool.equals(annotationIntrospector.mo62909n0(this.f70928a, annotatedMethod))) {
                    if (this.f70944q == null) {
                        this.f70944q = new LinkedList();
                    }
                    this.f70944q.add(annotatedMethod);
                    return;
                }
                if (bool.equals(annotationIntrospector.mo62911o0(annotatedMethod))) {
                    if (this.f70945r == null) {
                        this.f70945r = new LinkedList();
                    }
                    this.f70945r.add(annotatedMethod);
                    return;
                }
                PropertyName propertyNameMo62859A = annotationIntrospector.mo62859A(annotatedMethod);
                boolean z4 = false;
                boolean z5 = propertyNameMo62859A != null;
                if (z5) {
                    String strMo62920t2 = annotationIntrospector.mo62920t(annotatedMethod);
                    if (strMo62920t2 == null && (strMo62920t2 = this.f70929b.mo64407c(annotatedMethod, annotatedMethod.getName())) == null) {
                        strMo62920t2 = this.f70929b.mo64405a(annotatedMethod, annotatedMethod.getName());
                    }
                    if (strMo62920t2 == null) {
                        strMo62920t2 = annotatedMethod.getName();
                    }
                    if (propertyNameMo62859A.m63336i()) {
                        propertyNameMo62859A = m64626m(strMo62920t2);
                    } else {
                        z4 = z5;
                    }
                    propertyName = propertyNameMo62859A;
                    z2 = z4;
                    strMo62920t = strMo62920t2;
                    z3 = true;
                } else {
                    strMo62920t = annotationIntrospector.mo62920t(annotatedMethod);
                    if (strMo62920t == null) {
                        strMo62920t = this.f70929b.mo64407c(annotatedMethod, annotatedMethod.getName());
                    }
                    if (strMo62920t == null) {
                        strMo62920t = this.f70929b.mo64405a(annotatedMethod, annotatedMethod.getName());
                        if (strMo62920t == null) {
                            return;
                        } else {
                            zMo64731j = this.f70933f.mo64725c(annotatedMethod);
                        }
                    } else {
                        zMo64731j = this.f70933f.mo64731j(annotatedMethod);
                    }
                    propertyName = propertyNameMo62859A;
                    z3 = zMo64731j;
                    z2 = z5;
                }
                m64649o(map, m64624i(strMo62920t)).m64691i0(annotatedMethod, propertyName, z2, z3, annotationIntrospector.mo62917r0(annotatedMethod));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    protected void m64643e(Map map) {
        for (AnnotatedMember annotatedMember : this.f70932e.m64423m()) {
            m64647k(this.f70934g.mo62922u(annotatedMember), annotatedMember);
        }
        for (AnnotatedMethod annotatedMethod : this.f70932e.m64432v()) {
            if (annotatedMethod.mo64458w() == 1) {
                m64647k(this.f70934g.mo62922u(annotatedMethod), annotatedMethod);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    protected void m64644f(Map map) {
        for (AnnotatedMethod annotatedMethod : this.f70932e.m64432v()) {
            int iMo64458w = annotatedMethod.mo64458w();
            if (iMo64458w == 0) {
                m64642d(map, annotatedMethod, this.f70934g);
            } else if (iMo64458w == 1) {
                m64645g(map, annotatedMethod, this.f70934g);
            } else if (iMo64458w == 2 && Boolean.TRUE.equals(this.f70934g.mo62907m0(annotatedMethod))) {
                if (this.f70942o == null) {
                    this.f70942o = new LinkedList();
                }
                this.f70942o.add(annotatedMethod);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    protected void m64645g(Map map, AnnotatedMethod annotatedMethod, AnnotationIntrospector annotationIntrospector) {
        PropertyName propertyName;
        boolean z2;
        String strMo62920t;
        boolean zMo64734n;
        PropertyName propertyNameMo62931z = annotationIntrospector.mo62931z(annotatedMethod);
        boolean z3 = false;
        boolean z4 = propertyNameMo62931z != null;
        if (z4) {
            String strMo62920t2 = annotationIntrospector.mo62920t(annotatedMethod);
            if (strMo62920t2 == null) {
                strMo62920t2 = this.f70929b.mo64406b(annotatedMethod, annotatedMethod.getName());
            }
            if (strMo62920t2 == null) {
                strMo62920t2 = annotatedMethod.getName();
            }
            if (propertyNameMo62931z.m63336i()) {
                propertyNameMo62931z = m64626m(strMo62920t2);
            } else {
                z3 = z4;
            }
            propertyName = propertyNameMo62931z;
            z2 = z3;
            strMo62920t = strMo62920t2;
            zMo64734n = true;
        } else {
            strMo62920t = annotationIntrospector.mo62920t(annotatedMethod);
            if (strMo62920t == null) {
                strMo62920t = this.f70929b.mo64406b(annotatedMethod, annotatedMethod.getName());
            }
            if (strMo62920t == null) {
                return;
            }
            propertyName = propertyNameMo62931z;
            zMo64734n = this.f70933f.mo64734n(annotatedMethod);
            z2 = z4;
        }
        m64649o(map, m64624i(strMo62920t)).m64692l0(annotatedMethod, propertyName, z2, zMo64734n, annotationIntrospector.mo62917r0(annotatedMethod));
    }

    /* JADX INFO: renamed from: j */
    protected void m64646j(String str) {
        if (this.f70930c || str == null) {
            return;
        }
        if (this.f70946s == null) {
            this.f70946s = new HashSet();
        }
        this.f70946s.add(str);
    }

    /* JADX INFO: renamed from: k */
    protected void m64647k(JacksonInject.Value value, AnnotatedMember annotatedMember) {
        if (value == null) {
            return;
        }
        Object objM61745e = value.m61745e();
        if (this.f70947t == null) {
            this.f70947t = new LinkedHashMap();
        }
        AnnotatedMember annotatedMember2 = (AnnotatedMember) this.f70947t.put(objM61745e, annotatedMember);
        if (annotatedMember2 == null || annotatedMember2.getClass() != annotatedMember.getClass()) {
            return;
        }
        throw new IllegalArgumentException("Duplicate injectable value with id '" + objM61745e + "' (of type " + objM61745e.getClass().getName() + ")");
    }

    /* JADX INFO: renamed from: n */
    protected POJOPropertyBuilder m64648n(Map map, PropertyName propertyName) {
        String strM63331c = propertyName.m63331c();
        POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) map.get(strM63331c);
        if (pOJOPropertyBuilder != null) {
            return pOJOPropertyBuilder;
        }
        POJOPropertyBuilder pOJOPropertyBuilder2 = new POJOPropertyBuilder(this.f70928a, this.f70934g, this.f70930c, propertyName);
        map.put(strM63331c, pOJOPropertyBuilder2);
        return pOJOPropertyBuilder2;
    }

    /* JADX INFO: renamed from: o */
    protected POJOPropertyBuilder m64649o(Map map, String str) {
        POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) map.get(str);
        if (pOJOPropertyBuilder != null) {
            return pOJOPropertyBuilder;
        }
        POJOPropertyBuilder pOJOPropertyBuilder2 = new POJOPropertyBuilder(this.f70928a, this.f70934g, this.f70930c, PropertyName.m63329a(str));
        map.put(str, pOJOPropertyBuilder2);
        return pOJOPropertyBuilder2;
    }

    /* JADX INFO: renamed from: p */
    protected void m64650p(Map map) {
        boolean zM63500F = this.f70928a.m63500F(MapperFeature.INFER_PROPERTY_MUTATORS);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((POJOPropertyBuilder) it.next()).m64678G0(zM63500F, this.f70930c ? null : this);
        }
    }

    /* JADX INFO: renamed from: q */
    protected void m64651q(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) it.next();
            if (!pOJOPropertyBuilder.m64694n0()) {
                it.remove();
            } else if (pOJOPropertyBuilder.m64693m0()) {
                if (pOJOPropertyBuilder.mo64553E()) {
                    pOJOPropertyBuilder.m64677E0();
                    if (!pOJOPropertyBuilder.mo64557e()) {
                        m64646j(pOJOPropertyBuilder.getName());
                    }
                } else {
                    it.remove();
                    m64646j(pOJOPropertyBuilder.getName());
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    protected void m64652r(Map map) {
        HashSet hashSet;
        Iterator it = map.entrySet().iterator();
        LinkedList<POJOPropertyBuilder> linkedList = null;
        while (it.hasNext()) {
            POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) ((Map.Entry) it.next()).getValue();
            Set setM64698r0 = pOJOPropertyBuilder.m64698r0();
            if (!setM64698r0.isEmpty()) {
                it.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (setM64698r0.size() == 1) {
                    linkedList.add(pOJOPropertyBuilder.m64680I0((PropertyName) setM64698r0.iterator().next()));
                } else {
                    linkedList.addAll(pOJOPropertyBuilder.m64696p0(setM64698r0));
                }
            }
        }
        if (linkedList != null) {
            for (POJOPropertyBuilder pOJOPropertyBuilder2 : linkedList) {
                String name = pOJOPropertyBuilder2.getName();
                POJOPropertyBuilder pOJOPropertyBuilder3 = (POJOPropertyBuilder) map.get(name);
                if (pOJOPropertyBuilder3 == null) {
                    map.put(name, pOJOPropertyBuilder2);
                } else {
                    pOJOPropertyBuilder3.m64688f0(pOJOPropertyBuilder2);
                }
                if (m64655u(pOJOPropertyBuilder2, this.f70938k) && (hashSet = this.f70946s) != null) {
                    hashSet.remove(name);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    /* JADX INFO: renamed from: s */
    protected void m64653s(Map map, PropertyNamingStrategy propertyNamingStrategy) {
        String strMo63342c;
        POJOPropertyBuilder[] pOJOPropertyBuilderArr = (POJOPropertyBuilder[]) map.values().toArray(new POJOPropertyBuilder[map.size()]);
        map.clear();
        for (POJOPropertyBuilder pOJOPropertyBuilderM64681J0 : pOJOPropertyBuilderArr) {
            PropertyName propertyNameMo64556b = pOJOPropertyBuilderM64681J0.mo64556b();
            if (pOJOPropertyBuilderM64681J0.mo64554F() && !this.f70928a.m63500F(MapperFeature.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                strMo63342c = null;
            } else if (this.f70930c) {
                if (pOJOPropertyBuilderM64681J0.m64674A0()) {
                    strMo63342c = propertyNamingStrategy.mo63342c(this.f70928a, pOJOPropertyBuilderM64681J0.mo64568r(), propertyNameMo64556b.m63331c());
                } else if (pOJOPropertyBuilderM64681J0.mo64550B()) {
                    strMo63342c = propertyNamingStrategy.mo63341b(this.f70928a, pOJOPropertyBuilderM64681J0.mo64567q(), propertyNameMo64556b.m63331c());
                } else {
                    strMo63342c = null;
                }
            } else if (pOJOPropertyBuilderM64681J0.mo64552D()) {
                strMo63342c = propertyNamingStrategy.mo63343d(this.f70928a, pOJOPropertyBuilderM64681J0.m64705z0(), propertyNameMo64556b.m63331c());
            } else if (pOJOPropertyBuilderM64681J0.mo64549A()) {
                strMo63342c = propertyNamingStrategy.mo63340a(this.f70928a, pOJOPropertyBuilderM64681J0.mo64565n(), propertyNameMo64556b.m63331c());
            } else if (pOJOPropertyBuilderM64681J0.mo64550B()) {
                strMo63342c = propertyNamingStrategy.mo63341b(this.f70928a, pOJOPropertyBuilderM64681J0.m64701v0(), propertyNameMo64556b.m63331c());
            } else if (pOJOPropertyBuilderM64681J0.m64674A0()) {
                strMo63342c = propertyNamingStrategy.mo63342c(this.f70928a, pOJOPropertyBuilderM64681J0.m64702w0(), propertyNameMo64556b.m63331c());
            } else {
                strMo63342c = null;
            }
            if (strMo63342c == null || propertyNameMo64556b.m63334f(strMo63342c)) {
                strMo63342c = propertyNameMo64556b.m63331c();
            } else {
                pOJOPropertyBuilderM64681J0 = pOJOPropertyBuilderM64681J0.m64681J0(strMo63342c);
            }
            POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) map.get(strMo63342c);
            if (pOJOPropertyBuilder == null) {
                map.put(strMo63342c, pOJOPropertyBuilderM64681J0);
            } else {
                pOJOPropertyBuilder.m64688f0(pOJOPropertyBuilderM64681J0);
            }
            m64655u(pOJOPropertyBuilderM64681J0, this.f70938k);
        }
    }

    /* JADX INFO: renamed from: t */
    protected void m64654t(Map map) {
        PropertyName propertyNameMo62902j0;
        Iterator it = map.entrySet().iterator();
        LinkedList<POJOPropertyBuilder> linkedList = null;
        while (it.hasNext()) {
            POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) ((Map.Entry) it.next()).getValue();
            AnnotatedMember annotatedMemberMo64571u = pOJOPropertyBuilder.mo64571u();
            if (annotatedMemberMo64571u != null && (propertyNameMo62902j0 = this.f70934g.mo62902j0(annotatedMemberMo64571u)) != null && propertyNameMo62902j0.m63333e() && !propertyNameMo62902j0.equals(pOJOPropertyBuilder.mo64556b())) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(pOJOPropertyBuilder.m64680I0(propertyNameMo62902j0));
                it.remove();
            }
        }
        if (linkedList != null) {
            for (POJOPropertyBuilder pOJOPropertyBuilder2 : linkedList) {
                String name = pOJOPropertyBuilder2.getName();
                POJOPropertyBuilder pOJOPropertyBuilder3 = (POJOPropertyBuilder) map.get(name);
                if (pOJOPropertyBuilder3 == null) {
                    map.put(name, pOJOPropertyBuilder2);
                } else {
                    pOJOPropertyBuilder3.m64688f0(pOJOPropertyBuilder2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    protected boolean m64655u(POJOPropertyBuilder pOJOPropertyBuilder, List list) {
        if (list != null) {
            String strM64703x0 = pOJOPropertyBuilder.m64703x0();
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((POJOPropertyBuilder) list.get(i3)).m64703x0().equals(strM64703x0)) {
                    list.set(i3, pOJOPropertyBuilder);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    protected void m64656v(Map map) {
        Collection<POJOPropertyBuilder> collectionValues;
        AnnotationIntrospector annotationIntrospector = this.f70934g;
        Boolean boolMo62883Y = annotationIntrospector.mo62883Y(this.f70932e);
        boolean zM63501G = boolMo62883Y == null ? this.f70928a.m63501G() : boolMo62883Y.booleanValue();
        boolean zM64623h = m64623h(map.values());
        String[] strArrMo62882X = annotationIntrospector.mo62882X(this.f70932e);
        if (zM63501G || zM64623h || this.f70938k != null || strArrMo62882X != null) {
            int size = map.size();
            Map treeMap = zM63501G ? new TreeMap() : new LinkedHashMap(size + size);
            for (POJOPropertyBuilder pOJOPropertyBuilder : map.values()) {
                treeMap.put(pOJOPropertyBuilder.getName(), pOJOPropertyBuilder);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(size + size);
            if (strArrMo62882X != null) {
                for (String name : strArrMo62882X) {
                    POJOPropertyBuilder pOJOPropertyBuilder2 = (POJOPropertyBuilder) treeMap.remove(name);
                    if (pOJOPropertyBuilder2 == null) {
                        for (POJOPropertyBuilder pOJOPropertyBuilder3 : map.values()) {
                            if (name.equals(pOJOPropertyBuilder3.m64703x0())) {
                                name = pOJOPropertyBuilder3.getName();
                                pOJOPropertyBuilder2 = pOJOPropertyBuilder3;
                                break;
                            }
                        }
                    }
                    if (pOJOPropertyBuilder2 != null) {
                        linkedHashMap.put(name, pOJOPropertyBuilder2);
                    }
                }
            }
            if (zM64623h) {
                TreeMap treeMap2 = new TreeMap();
                Iterator it = treeMap.entrySet().iterator();
                while (it.hasNext()) {
                    POJOPropertyBuilder pOJOPropertyBuilder4 = (POJOPropertyBuilder) ((Map.Entry) it.next()).getValue();
                    Integer numM63318c = pOJOPropertyBuilder4.getMetadata().m63318c();
                    if (numM63318c != null) {
                        treeMap2.put(numM63318c, pOJOPropertyBuilder4);
                        it.remove();
                    }
                }
                for (POJOPropertyBuilder pOJOPropertyBuilder5 : treeMap2.values()) {
                    linkedHashMap.put(pOJOPropertyBuilder5.getName(), pOJOPropertyBuilder5);
                }
            }
            if (this.f70938k != null && (!zM63501G || this.f70928a.m63500F(MapperFeature.SORT_CREATOR_PROPERTIES_FIRST))) {
                if (zM63501G) {
                    TreeMap treeMap3 = new TreeMap();
                    for (POJOPropertyBuilder pOJOPropertyBuilder6 : this.f70938k) {
                        treeMap3.put(pOJOPropertyBuilder6.getName(), pOJOPropertyBuilder6);
                    }
                    collectionValues = treeMap3.values();
                } else {
                    collectionValues = this.f70938k;
                }
                for (POJOPropertyBuilder pOJOPropertyBuilder7 : collectionValues) {
                    String name2 = pOJOPropertyBuilder7.getName();
                    if (treeMap.containsKey(name2)) {
                        linkedHashMap.put(name2, pOJOPropertyBuilder7);
                    }
                }
            }
            linkedHashMap.putAll(treeMap);
            map.clear();
            map.putAll(linkedHashMap);
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m64657w() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m64641c(linkedHashMap);
        m64644f(linkedHashMap);
        if (!this.f70932e.m64431u()) {
            m64640b(linkedHashMap);
        }
        m64651q(linkedHashMap);
        m64650p(linkedHashMap);
        m64652r(linkedHashMap);
        m64643e(linkedHashMap);
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((POJOPropertyBuilder) it.next()).m64675C0(this.f70930c);
        }
        PropertyNamingStrategy propertyNamingStrategyM64625l = m64625l();
        if (propertyNamingStrategyM64625l != null) {
            m64653s(linkedHashMap, propertyNamingStrategyM64625l);
        }
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            ((POJOPropertyBuilder) it2.next()).m64679H0();
        }
        if (this.f70928a.m63500F(MapperFeature.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            m64654t(linkedHashMap);
        }
        m64656v(linkedHashMap);
        this.f70937j = linkedHashMap;
        this.f70936i = true;
    }

    /* JADX INFO: renamed from: x */
    public AnnotatedMember m64658x() {
        if (!this.f70936i) {
            m64657w();
        }
        LinkedList linkedList = this.f70941n;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m64638L("Multiple 'any-getter' fields defined (%s vs %s)", this.f70941n.get(0), this.f70941n.get(1));
        }
        return (AnnotatedMember) this.f70941n.getFirst();
    }

    /* JADX INFO: renamed from: y */
    public AnnotatedMember m64659y() {
        if (!this.f70936i) {
            m64657w();
        }
        LinkedList linkedList = this.f70940m;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m64638L("Multiple 'any-getter' methods defined (%s vs %s)", this.f70940m.get(0), this.f70940m.get(1));
        }
        return (AnnotatedMember) this.f70940m.getFirst();
    }

    /* JADX INFO: renamed from: z */
    public AnnotatedMember m64660z() {
        if (!this.f70936i) {
            m64657w();
        }
        LinkedList linkedList = this.f70943p;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            m64638L("Multiple 'any-setter' fields defined (%s vs %s)", this.f70943p.get(0), this.f70943p.get(1));
        }
        return (AnnotatedMember) this.f70943p.getFirst();
    }
}
