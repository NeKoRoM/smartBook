package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty;
import com.fasterxml.jackson.databind.deser.impl.ValueInjector;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class BeanDeserializerBuilder {

    /* JADX INFO: renamed from: a */
    protected final DeserializationConfig f70418a;

    /* JADX INFO: renamed from: b */
    protected final DeserializationContext f70419b;

    /* JADX INFO: renamed from: c */
    protected final BeanDescription f70420c;

    /* JADX INFO: renamed from: d */
    protected final Map f70421d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    protected List f70422e;

    /* JADX INFO: renamed from: f */
    protected HashMap f70423f;

    /* JADX INFO: renamed from: g */
    protected HashSet f70424g;

    /* JADX INFO: renamed from: h */
    protected HashSet f70425h;

    /* JADX INFO: renamed from: i */
    protected ValueInstantiator f70426i;

    /* JADX INFO: renamed from: j */
    protected ObjectIdReader f70427j;

    /* JADX INFO: renamed from: k */
    protected SettableAnyProperty f70428k;

    /* JADX INFO: renamed from: l */
    protected boolean f70429l;

    /* JADX INFO: renamed from: m */
    protected AnnotatedMethod f70430m;

    /* JADX INFO: renamed from: n */
    protected JsonPOJOBuilder.Value f70431n;

    public BeanDeserializerBuilder(BeanDescription beanDescription, DeserializationContext deserializationContext) {
        this.f70420c = beanDescription;
        this.f70419b = deserializationContext;
        this.f70418a = deserializationContext.mo62982m();
    }

    /* JADX INFO: renamed from: A */
    public void m63692A(AnnotatedMethod annotatedMethod, JsonPOJOBuilder.Value value) {
        this.f70430m = annotatedMethod;
        this.f70431n = value;
    }

    /* JADX INFO: renamed from: B */
    public void m63693B(ValueInstantiator valueInstantiator) {
        this.f70426i = valueInstantiator;
    }

    /* JADX INFO: renamed from: a */
    protected Map m63694a(Collection collection) {
        AnnotationIntrospector annotationIntrospectorM63508g = this.f70418a.m63508g();
        HashMap map = null;
        if (annotationIntrospectorM63508g != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                SettableBeanProperty settableBeanProperty = (SettableBeanProperty) it.next();
                List listMo62867I = annotationIntrospectorM63508g.mo62867I(settableBeanProperty.mo62967a());
                if (listMo62867I != null && !listMo62867I.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(settableBeanProperty.getName(), listMo62867I);
                }
            }
        }
        return map == null ? Collections.emptyMap() : map;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m63695b() {
        Boolean boolM61769e = this.f70420c.mo62947g(null).m61769e(JsonFormat.Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        return boolM61769e == null ? this.f70418a.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES) : boolM61769e.booleanValue();
    }

    /* JADX INFO: renamed from: c */
    protected void m63696c(Collection collection) throws DatabindException {
        if (this.f70418a.m63504b()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                try {
                    ((SettableBeanProperty) it.next()).mo63777q(this.f70418a);
                } catch (IllegalArgumentException e3) {
                    m63697d(e3);
                }
            }
        }
        SettableAnyProperty settableAnyProperty = this.f70428k;
        if (settableAnyProperty != null) {
            try {
                settableAnyProperty.m63830d(this.f70418a);
            } catch (IllegalArgumentException e4) {
                m63697d(e4);
            }
        }
        AnnotatedMethod annotatedMethod = this.f70430m;
        if (annotatedMethod != null) {
            try {
                annotatedMethod.m64483i(this.f70418a.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e5) {
                m63697d(e5);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m63697d(IllegalArgumentException illegalArgumentException) throws DatabindException {
        try {
            this.f70419b.m63022F0(this.f70420c, illegalArgumentException.getMessage(), new Object[0]);
        } catch (DatabindException e3) {
            if (e3.getCause() == null) {
                e3.initCause(illegalArgumentException);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m63698e(String str, SettableBeanProperty settableBeanProperty) throws DatabindException {
        if (this.f70423f == null) {
            this.f70423f = new HashMap(4);
        }
        if (this.f70418a.m63504b()) {
            try {
                settableBeanProperty.mo63777q(this.f70418a);
            } catch (IllegalArgumentException e3) {
                m63697d(e3);
            }
        }
        this.f70423f.put(str, settableBeanProperty);
    }

    /* JADX INFO: renamed from: f */
    public void m63699f(SettableBeanProperty settableBeanProperty) {
        m63704k(settableBeanProperty);
    }

    /* JADX INFO: renamed from: g */
    public void m63700g(String str) {
        if (this.f70424g == null) {
            this.f70424g = new HashSet();
        }
        this.f70424g.add(str);
    }

    /* JADX INFO: renamed from: h */
    public void m63701h(String str) {
        if (this.f70425h == null) {
            this.f70425h = new HashSet();
        }
        this.f70425h.add(str);
    }

    /* JADX INFO: renamed from: i */
    public void m63702i(PropertyName propertyName, JavaType javaType, Annotations annotations, AnnotatedMember annotatedMember, Object obj) throws DatabindException {
        if (this.f70422e == null) {
            this.f70422e = new ArrayList();
        }
        if (this.f70418a.m63504b()) {
            try {
                annotatedMember.m64483i(this.f70418a.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e3) {
                m63697d(e3);
            }
        }
        this.f70422e.add(new ValueInjector(propertyName, javaType, annotatedMember, obj));
    }

    /* JADX INFO: renamed from: j */
    public void m63703j(SettableBeanProperty settableBeanProperty, boolean z2) {
        this.f70421d.put(settableBeanProperty.getName(), settableBeanProperty);
    }

    /* JADX INFO: renamed from: k */
    public void m63704k(SettableBeanProperty settableBeanProperty) {
        SettableBeanProperty settableBeanProperty2 = (SettableBeanProperty) this.f70421d.put(settableBeanProperty.getName(), settableBeanProperty);
        if (settableBeanProperty2 == null || settableBeanProperty2 == settableBeanProperty) {
            return;
        }
        throw new IllegalArgumentException("Duplicate property '" + settableBeanProperty.getName() + "' for " + this.f70420c.m62966z());
    }

    /* JADX INFO: renamed from: l */
    public JsonDeserializer m63705l() throws DatabindException {
        boolean z2;
        Collection collectionValues = this.f70421d.values();
        m63696c(collectionValues);
        BeanPropertyMap beanPropertyMapM63910n = BeanPropertyMap.m63910n(this.f70418a, collectionValues, m63694a(collectionValues), m63695b());
        beanPropertyMapM63910n.m63916m();
        boolean zM63500F = this.f70418a.m63500F(MapperFeature.DEFAULT_VIEW_INCLUSION);
        boolean z3 = !zM63500F;
        if (!zM63500F) {
            z2 = z3;
            break;
        }
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = z3;
                break;
            }
            if (((SettableBeanProperty) it.next()).mo63837B()) {
                z2 = true;
                break;
            }
        }
        if (this.f70427j != null) {
            beanPropertyMapM63910n = beanPropertyMapM63910n.m63913B(new ObjectIdValueProperty(this.f70427j, PropertyMetadata.f70159j));
        }
        return new BeanDeserializer(this, this.f70420c, beanPropertyMapM63910n, this.f70423f, this.f70424g, this.f70429l, this.f70425h, z2);
    }

    /* JADX INFO: renamed from: m */
    public AbstractDeserializer m63706m() {
        return new AbstractDeserializer(this, this.f70420c, this.f70423f, this.f70421d);
    }

    /* JADX INFO: renamed from: n */
    public JsonDeserializer m63707n(JavaType javaType, String str) throws DatabindException {
        boolean z2 = true;
        AnnotatedMethod annotatedMethod = this.f70430m;
        if (annotatedMethod != null) {
            Class<?> clsM64490E = annotatedMethod.m64490E();
            Class clsM63133s = javaType.m63133s();
            if (clsM64490E != clsM63133s && !clsM64490E.isAssignableFrom(clsM63133s) && !clsM63133s.isAssignableFrom(clsM64490E)) {
                this.f70419b.mo62987r(this.f70420c.m62966z(), String.format("Build method `%s` has wrong return type (%s), not compatible with POJO type (%s)", this.f70430m.mo64485m(), ClassUtil.m65547y(clsM64490E), ClassUtil.m65488G(javaType)));
            }
        } else if (!str.isEmpty()) {
            this.f70419b.mo62987r(this.f70420c.m62966z(), String.format("Builder class %s does not have build method (name: '%s')", ClassUtil.m65488G(this.f70420c.m62966z()), str));
        }
        Collection collectionValues = this.f70421d.values();
        m63696c(collectionValues);
        BeanPropertyMap beanPropertyMapM63910n = BeanPropertyMap.m63910n(this.f70418a, collectionValues, m63694a(collectionValues), m63695b());
        beanPropertyMapM63910n.m63916m();
        boolean zM63500F = this.f70418a.m63500F(MapperFeature.DEFAULT_VIEW_INCLUSION);
        boolean z3 = !zM63500F;
        if (!zM63500F) {
            z2 = z3;
            break;
        }
        Iterator it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                z2 = z3;
                break;
            }
        } while (!((SettableBeanProperty) it.next()).mo63837B());
        if (this.f70427j != null) {
            beanPropertyMapM63910n = beanPropertyMapM63910n.m63913B(new ObjectIdValueProperty(this.f70427j, PropertyMetadata.f70159j));
        }
        return m63708o(javaType, beanPropertyMapM63910n, z2);
    }

    /* JADX INFO: renamed from: o */
    protected JsonDeserializer m63708o(JavaType javaType, BeanPropertyMap beanPropertyMap, boolean z2) {
        return new BuilderBasedDeserializer(this, this.f70420c, javaType, beanPropertyMap, this.f70423f, this.f70424g, this.f70429l, this.f70425h, z2);
    }

    /* JADX INFO: renamed from: p */
    public SettableBeanProperty m63709p(PropertyName propertyName) {
        return (SettableBeanProperty) this.f70421d.get(propertyName.m63331c());
    }

    /* JADX INFO: renamed from: q */
    public SettableAnyProperty m63710q() {
        return this.f70428k;
    }

    /* JADX INFO: renamed from: r */
    public AnnotatedMethod m63711r() {
        return this.f70430m;
    }

    /* JADX INFO: renamed from: s */
    public List m63712s() {
        return this.f70422e;
    }

    /* JADX INFO: renamed from: t */
    public ObjectIdReader m63713t() {
        return this.f70427j;
    }

    /* JADX INFO: renamed from: u */
    public Iterator m63714u() {
        return this.f70421d.values().iterator();
    }

    /* JADX INFO: renamed from: v */
    public ValueInstantiator m63715v() {
        return this.f70426i;
    }

    /* JADX INFO: renamed from: w */
    public boolean m63716w(String str) {
        return IgnorePropertiesUtil.m65595c(str, this.f70424g, this.f70425h);
    }

    /* JADX INFO: renamed from: x */
    public void m63717x(SettableAnyProperty settableAnyProperty) {
        if (this.f70428k != null && settableAnyProperty != null) {
            throw new IllegalStateException("_anySetter already set to non-null");
        }
        this.f70428k = settableAnyProperty;
    }

    /* JADX INFO: renamed from: y */
    public void m63718y(boolean z2) {
        this.f70429l = z2;
    }

    /* JADX INFO: renamed from: z */
    public void m63719z(ObjectIdReader objectIdReader) {
        this.f70427j = objectIdReader;
    }
}
