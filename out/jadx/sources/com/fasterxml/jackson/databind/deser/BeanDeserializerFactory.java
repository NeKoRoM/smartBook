package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.annotation.ObjectIdResolver;
import com.fasterxml.jackson.databind.AbstractTypeResolver;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig;
import com.fasterxml.jackson.databind.deser.impl.ErrorThrowingDeserializer;
import com.fasterxml.jackson.databind.deser.impl.FieldProperty;
import com.fasterxml.jackson.databind.deser.impl.MethodProperty;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.deser.impl.SetterlessProperty;
import com.fasterxml.jackson.databind.deser.impl.UnsupportedTypeDeserializer;
import com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class BeanDeserializerFactory extends BasicDeserializerFactory implements Serializable {

    /* JADX INFO: renamed from: l */
    private static final Class[] f70432l = {Throwable.class};

    /* JADX INFO: renamed from: m */
    public static final BeanDeserializerFactory f70433m = new BeanDeserializerFactory(new DeserializerFactoryConfig());

    public BeanDeserializerFactory(DeserializerFactoryConfig deserializerFactoryConfig) {
        super(deserializerFactoryConfig);
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m63720p0(Class cls) {
        return Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: A0 */
    protected SettableBeanProperty m63721A0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition, JavaType javaType) throws InvalidDefinitionException {
        AnnotatedMember annotatedMemberM64570t = beanPropertyDefinition.m64570t();
        if (annotatedMemberM64570t == null) {
            deserializationContext.m63020E0(beanDescription, beanPropertyDefinition, "No non-constructor mutator available", new Object[0]);
        }
        JavaType javaTypeM63603m0 = m63603m0(deserializationContext, annotatedMemberM64570t, javaType);
        TypeDeserializer typeDeserializer = (TypeDeserializer) javaTypeM63603m0.m63136v();
        SettableBeanProperty methodProperty = annotatedMemberM64570t instanceof AnnotatedMethod ? new MethodProperty(beanPropertyDefinition, javaTypeM63603m0, typeDeserializer, beanDescription.mo62958r(), (AnnotatedMethod) annotatedMemberM64570t) : new FieldProperty(beanPropertyDefinition, javaTypeM63603m0, typeDeserializer, beanDescription.mo62958r(), (AnnotatedField) annotatedMemberM64570t);
        JsonDeserializer jsonDeserializerM63592f0 = m63592f0(deserializationContext, annotatedMemberM64570t);
        if (jsonDeserializerM63592f0 == null) {
            jsonDeserializerM63592f0 = (JsonDeserializer) javaTypeM63603m0.m63137w();
        }
        if (jsonDeserializerM63592f0 != null) {
            methodProperty = methodProperty.mo63773O(deserializationContext.m63065e0(jsonDeserializerM63592f0, methodProperty, javaTypeM63603m0));
        }
        AnnotationIntrospector.ReferenceProperty referencePropertyMo64562k = beanPropertyDefinition.mo64562k();
        if (referencePropertyMo64562k != null && referencePropertyMo64562k.m62937d()) {
            methodProperty.m63838H(referencePropertyMo64562k.m62935b());
        }
        ObjectIdInfo objectIdInfoMo64560i = beanPropertyDefinition.mo64560i();
        if (objectIdInfoMo64560i != null) {
            methodProperty.m63839I(objectIdInfoMo64560i);
        }
        return methodProperty;
    }

    /* JADX INFO: renamed from: B0 */
    protected SettableBeanProperty m63722B0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanPropertyDefinition beanPropertyDefinition) {
        AnnotatedMethod annotatedMethodMo64568r = beanPropertyDefinition.mo64568r();
        JavaType javaTypeM63603m0 = m63603m0(deserializationContext, annotatedMethodMo64568r, annotatedMethodMo64568r.mo64415e());
        SetterlessProperty setterlessProperty = new SetterlessProperty(beanPropertyDefinition, javaTypeM63603m0, (TypeDeserializer) javaTypeM63603m0.m63136v(), beanDescription.mo62958r(), annotatedMethodMo64568r);
        JsonDeserializer jsonDeserializerM63592f0 = m63592f0(deserializationContext, annotatedMethodMo64568r);
        if (jsonDeserializerM63592f0 == null) {
            jsonDeserializerM63592f0 = (JsonDeserializer) javaTypeM63603m0.m63137w();
        }
        return jsonDeserializerM63592f0 != null ? setterlessProperty.mo63773O(deserializationContext.m63065e0(jsonDeserializerM63592f0, setterlessProperty, javaTypeM63603m0)) : setterlessProperty;
    }

    /* JADX INFO: renamed from: C0 */
    protected List m63723C0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanDeserializerBuilder beanDeserializerBuilder, List list, Set set, Set set2) {
        Class clsMo64573w;
        ArrayList arrayList = new ArrayList(Math.max(4, list.size()));
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BeanPropertyDefinition beanPropertyDefinition = (BeanPropertyDefinition) it.next();
            String name = beanPropertyDefinition.getName();
            if (!IgnorePropertiesUtil.m65595c(name, set, set2)) {
                if (beanPropertyDefinition.mo64549A() || (clsMo64573w = beanPropertyDefinition.mo64573w()) == null || !m63725E0(deserializationContext.mo62982m(), beanPropertyDefinition, clsMo64573w, map)) {
                    arrayList.add(beanPropertyDefinition);
                } else {
                    beanDeserializerBuilder.m63700g(name);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D0 */
    protected JsonDeserializer m63724D0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) {
        JsonDeserializer jsonDeserializerM63590e0 = m63590e0(deserializationContext, javaType, beanDescription);
        if (jsonDeserializerM63590e0 != null && this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                jsonDeserializerM63590e0 = ((BeanDeserializerModifier) it.next()).mo63744d(deserializationContext.mo62982m(), beanDescription, jsonDeserializerM63590e0);
            }
        }
        return jsonDeserializerM63590e0;
    }

    /* JADX INFO: renamed from: E0 */
    protected boolean m63725E0(DeserializationConfig deserializationConfig, BeanPropertyDefinition beanPropertyDefinition, Class cls, Map map) {
        Boolean boolM63443f;
        Boolean bool = (Boolean) map.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        if (cls == String.class || cls.isPrimitive()) {
            boolM63443f = Boolean.FALSE;
        } else {
            boolM63443f = deserializationConfig.mo63511k(cls).m63443f();
            if (boolM63443f == null) {
                boolM63443f = deserializationConfig.m63508g().mo62923u0(deserializationConfig.m63498D(cls).mo62959s());
                if (boolM63443f == null) {
                    boolM63443f = Boolean.FALSE;
                }
            }
        }
        map.put(cls, boolM63443f);
        return boolM63443f.booleanValue();
    }

    /* JADX INFO: renamed from: F0 */
    protected boolean m63726F0(Class cls) {
        String strM65518f = ClassUtil.m65518f(cls);
        if (strM65518f != null) {
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + strM65518f + ") as a Bean");
        }
        if (ClassUtil.m65500S(cls)) {
            throw new IllegalArgumentException("Cannot deserialize Proxy class " + cls.getName() + " as a Bean");
        }
        String strM65497P = ClassUtil.m65497P(cls, true);
        if (strM65497P == null) {
            return true;
        }
        throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + strM65497P + ") as a Bean");
    }

    /* JADX INFO: renamed from: G0 */
    protected JavaType m63727G0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) {
        Iterator it = this.f70376c.m63465a().iterator();
        while (it.hasNext()) {
            JavaType javaTypeMo62857b = ((AbstractTypeResolver) it.next()).mo62857b(deserializationContext.mo62982m(), beanDescription);
            if (javaTypeMo62857b != null) {
                return javaTypeMo62857b;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: b */
    public JsonDeserializer mo63728b(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) throws InvalidDefinitionException {
        JavaType javaTypeM63727G0;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        JsonDeserializer jsonDeserializerM63567I = m63567I(javaType, deserializationConfigMo62982m, beanDescription);
        if (jsonDeserializerM63567I != null) {
            if (this.f70376c.m63469e()) {
                Iterator it = this.f70376c.m63466b().iterator();
                while (it.hasNext()) {
                    jsonDeserializerM63567I = ((BeanDeserializerModifier) it.next()).mo63744d(deserializationContext.mo62982m(), beanDescription, jsonDeserializerM63567I);
                }
            }
            return jsonDeserializerM63567I;
        }
        if (javaType.m63110O()) {
            return m63738x0(deserializationContext, javaType, beanDescription);
        }
        if (javaType.mo63097B() && !javaType.m63108M() && !javaType.m63103H() && (javaTypeM63727G0 = m63727G0(deserializationContext, javaType, beanDescription)) != null) {
            return m63736v0(deserializationContext, javaTypeM63727G0, deserializationConfigMo62982m.m63004p0(javaTypeM63727G0));
        }
        JsonDeserializer jsonDeserializerM63724D0 = m63724D0(deserializationContext, javaType, beanDescription);
        if (jsonDeserializerM63724D0 != null) {
            return jsonDeserializerM63724D0;
        }
        if (!m63726F0(javaType.m63133s())) {
            return null;
        }
        m63731q0(deserializationContext, javaType, beanDescription);
        JsonDeserializer jsonDeserializerM63730o0 = m63730o0(deserializationContext, javaType, beanDescription);
        return jsonDeserializerM63730o0 != null ? jsonDeserializerM63730o0 : m63736v0(deserializationContext, javaType, beanDescription);
    }

    @Override // com.fasterxml.jackson.databind.deser.DeserializerFactory
    /* JADX INFO: renamed from: c */
    public JsonDeserializer mo63729c(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription, Class cls) {
        return m63737w0(deserializationContext, javaType, deserializationContext.mo62982m().m63005q0(deserializationContext.m63083v0(MapperFeature.INFER_BUILDER_TYPE_BINDINGS) ? deserializationContext.mo62983n().m65423G(cls, javaType.mo63126k()) : deserializationContext.m63017D(cls), beanDescription));
    }

    @Override // com.fasterxml.jackson.databind.deser.BasicDeserializerFactory
    /* JADX INFO: renamed from: n0 */
    public DeserializerFactory mo63605n0(DeserializerFactoryConfig deserializerFactoryConfig) {
        if (this.f70376c == deserializerFactoryConfig) {
            return this;
        }
        ClassUtil.m65535n0(BeanDeserializerFactory.class, this, "withConfig");
        return new BeanDeserializerFactory(deserializerFactoryConfig);
    }

    /* JADX INFO: renamed from: o0 */
    protected JsonDeserializer m63730o0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) {
        String strM65477a = BeanUtil.m65477a(javaType);
        if (strM65477a == null || deserializationContext.mo62982m().mo63541a(javaType.m63133s()) != null) {
            return null;
        }
        return new UnsupportedTypeDeserializer(javaType, strM65477a);
    }

    /* JADX INFO: renamed from: q0 */
    protected void m63731q0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) throws InvalidDefinitionException {
        SubTypeValidator.m64843a().m64844b(deserializationContext, javaType, beanDescription);
    }

    /* JADX INFO: renamed from: r0 */
    protected void m63732r0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanDeserializerBuilder beanDeserializerBuilder) throws DatabindException {
        List<BeanPropertyDefinition> listMo62943c = beanDescription.mo62943c();
        if (listMo62943c != null) {
            for (BeanPropertyDefinition beanPropertyDefinition : listMo62943c) {
                beanDeserializerBuilder.m63698e(beanPropertyDefinition.m64561j(), m63721A0(deserializationContext, beanDescription, beanPropertyDefinition, beanPropertyDefinition.mo64572v()));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    /* JADX INFO: renamed from: s0 */
    protected void m63733s0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanDeserializerBuilder beanDeserializerBuilder) throws InvalidDefinitionException {
        Set setEmptySet;
        Set set;
        SettableBeanProperty settableBeanPropertyM63722B0;
        CreatorProperty creatorProperty;
        SettableBeanProperty[] settableBeanPropertyArrMo63869G = !beanDescription.m62966z().mo63097B() ? beanDeserializerBuilder.m63715v().mo63869G(deserializationContext.mo62982m()) : null;
        boolean z2 = settableBeanPropertyArrMo63869G != null;
        JsonIgnoreProperties.Value valueM63532R = deserializationContext.mo62982m().m63532R(beanDescription.m62957q(), beanDescription.mo62959s());
        if (valueM63532R != null) {
            beanDeserializerBuilder.m63718y(valueM63532R.m61792k());
            setEmptySet = valueM63532R.m61790g();
            Iterator it = setEmptySet.iterator();
            while (it.hasNext()) {
                beanDeserializerBuilder.m63700g((String) it.next());
            }
        } else {
            setEmptySet = Collections.emptySet();
        }
        Set set2 = setEmptySet;
        JsonIncludeProperties.Value valueM63534T = deserializationContext.mo62982m().m63534T(beanDescription.m62957q(), beanDescription.mo62959s());
        if (valueM63534T != null) {
            Set setM61812e = valueM63534T.m61812e();
            if (setM61812e != null) {
                Iterator it2 = setM61812e.iterator();
                while (it2.hasNext()) {
                    beanDeserializerBuilder.m63701h((String) it2.next());
                }
            }
            set = setM61812e;
        } else {
            set = null;
        }
        AnnotatedMember annotatedMemberMo62942b = beanDescription.mo62942b();
        if (annotatedMemberMo62942b != null) {
            beanDeserializerBuilder.m63717x(m63739y0(deserializationContext, beanDescription, annotatedMemberMo62942b));
        } else {
            Set setMo62964x = beanDescription.mo62964x();
            if (setMo62964x != null) {
                Iterator it3 = setMo62964x.iterator();
                while (it3.hasNext()) {
                    beanDeserializerBuilder.m63700g((String) it3.next());
                }
            }
        }
        boolean z3 = deserializationContext.m63083v0(MapperFeature.USE_GETTERS_AS_SETTERS) && deserializationContext.m63083v0(MapperFeature.AUTO_DETECT_GETTERS);
        List<BeanPropertyDefinition> listM63723C0 = m63723C0(deserializationContext, beanDescription, beanDeserializerBuilder, beanDescription.mo62954n(), set2, set);
        if (this.f70376c.m63469e()) {
            Iterator it4 = this.f70376c.m63466b().iterator();
            while (it4.hasNext()) {
                listM63723C0 = ((BeanDeserializerModifier) it4.next()).m63751k(deserializationContext.mo62982m(), beanDescription, listM63723C0);
            }
        }
        for (BeanPropertyDefinition beanPropertyDefinition : listM63723C0) {
            if (beanPropertyDefinition.mo64552D()) {
                settableBeanPropertyM63722B0 = m63721A0(deserializationContext, beanDescription, beanPropertyDefinition, beanPropertyDefinition.mo64574x().mo64459x(0));
            } else if (beanPropertyDefinition.mo64550B()) {
                settableBeanPropertyM63722B0 = m63721A0(deserializationContext, beanDescription, beanPropertyDefinition, beanPropertyDefinition.mo64567q().mo64415e());
            } else {
                AnnotatedMethod annotatedMethodMo64568r = beanPropertyDefinition.mo64568r();
                if (annotatedMethodMo64568r == null) {
                    settableBeanPropertyM63722B0 = null;
                } else if (z3 && m63720p0(annotatedMethodMo64568r.mo64414d())) {
                    if (beanDeserializerBuilder.m63716w(beanPropertyDefinition.getName())) {
                        settableBeanPropertyM63722B0 = null;
                    } else {
                        settableBeanPropertyM63722B0 = m63722B0(deserializationContext, beanDescription, beanPropertyDefinition);
                    }
                } else if (beanPropertyDefinition.mo64549A() || beanPropertyDefinition.getMetadata().m63319d() == null) {
                    settableBeanPropertyM63722B0 = null;
                } else {
                    settableBeanPropertyM63722B0 = m63722B0(deserializationContext, beanDescription, beanPropertyDefinition);
                }
            }
            if (z2 && beanPropertyDefinition.mo64549A()) {
                String name = beanPropertyDefinition.getName();
                int length = settableBeanPropertyArrMo63869G.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        creatorProperty = null;
                        break;
                    }
                    SettableBeanProperty settableBeanProperty = settableBeanPropertyArrMo63869G[i3];
                    if (name.equals(settableBeanProperty.getName()) && (settableBeanProperty instanceof CreatorProperty)) {
                        creatorProperty = (CreatorProperty) settableBeanProperty;
                        break;
                    }
                    i3++;
                }
                if (creatorProperty == null) {
                    ArrayList arrayList = new ArrayList();
                    for (SettableBeanProperty settableBeanProperty2 : settableBeanPropertyArrMo63869G) {
                        arrayList.add(settableBeanProperty2.getName());
                    }
                    deserializationContext.m63020E0(beanDescription, beanPropertyDefinition, "Could not find creator property with name %s (known Creator properties: %s)", ClassUtil.m65503V(name), arrayList);
                } else {
                    if (settableBeanPropertyM63722B0 != null) {
                        creatorProperty.m63774S(settableBeanPropertyM63722B0);
                    }
                    Class[] clsArrMo64563l = beanPropertyDefinition.mo64563l();
                    if (clsArrMo64563l == null) {
                        clsArrMo64563l = beanDescription.mo62945e();
                    }
                    creatorProperty.m63840J(clsArrMo64563l);
                    beanDeserializerBuilder.m63699f(creatorProperty);
                }
            } else if (settableBeanPropertyM63722B0 != null) {
                Class[] clsArrMo64563l2 = beanPropertyDefinition.mo64563l();
                if (clsArrMo64563l2 == null) {
                    clsArrMo64563l2 = beanDescription.mo62945e();
                }
                settableBeanPropertyM63722B0.m63840J(clsArrMo64563l2);
                beanDeserializerBuilder.m63704k(settableBeanPropertyM63722B0);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    protected void m63734t0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanDeserializerBuilder beanDeserializerBuilder) throws DatabindException {
        Map mapMo62948h = beanDescription.mo62948h();
        if (mapMo62948h != null) {
            for (Map.Entry entry : mapMo62948h.entrySet()) {
                AnnotatedMember annotatedMember = (AnnotatedMember) entry.getValue();
                beanDeserializerBuilder.m63702i(PropertyName.m63329a(annotatedMember.getName()), annotatedMember.mo64415e(), beanDescription.mo62958r(), annotatedMember, entry.getKey());
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    protected void m63735u0(DeserializationContext deserializationContext, BeanDescription beanDescription, BeanDeserializerBuilder beanDeserializerBuilder) {
        ObjectIdGenerator objectIdGeneratorM62985p;
        JavaType type;
        SettableBeanProperty settableBeanProperty;
        ObjectIdInfo objectIdInfoMo62965y = beanDescription.mo62965y();
        if (objectIdInfoMo62965y == null) {
            return;
        }
        Class clsM64618c = objectIdInfoMo62965y.m64618c();
        ObjectIdResolver objectIdResolverM62986q = deserializationContext.m62986q(beanDescription.mo62959s(), objectIdInfoMo62965y);
        if (clsM64618c == ObjectIdGenerators.PropertyGenerator.class) {
            PropertyName propertyNameM64619d = objectIdInfoMo62965y.m64619d();
            SettableBeanProperty settableBeanPropertyM63709p = beanDeserializerBuilder.m63709p(propertyNameM64619d);
            if (settableBeanPropertyM63709p == null) {
                throw new IllegalArgumentException(String.format("Invalid Object Id definition for %s: cannot find property with name %s", ClassUtil.m65488G(beanDescription.m62966z()), ClassUtil.m65502U(propertyNameM64619d)));
            }
            type = settableBeanPropertyM63709p.getType();
            objectIdGeneratorM62985p = new PropertyBasedObjectIdGenerator(objectIdInfoMo62965y.m64621f());
            settableBeanProperty = settableBeanPropertyM63709p;
        } else {
            JavaType javaType = deserializationContext.mo62983n().m65429N(deserializationContext.m63017D(clsM64618c), ObjectIdGenerator.class)[0];
            objectIdGeneratorM62985p = deserializationContext.m62985p(beanDescription.mo62959s(), objectIdInfoMo62965y);
            type = javaType;
            settableBeanProperty = null;
        }
        beanDeserializerBuilder.m63719z(ObjectIdReader.m63994a(type, objectIdInfoMo62965y.m64619d(), objectIdGeneratorM62985p, deserializationContext.m63039O(type), settableBeanProperty, objectIdResolverM62986q));
    }

    /* JADX INFO: renamed from: v0 */
    public JsonDeserializer m63736v0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) throws DatabindException {
        try {
            ValueInstantiator valueInstantiatorM63601l0 = m63601l0(deserializationContext, beanDescription);
            BeanDeserializerBuilder beanDeserializerBuilderM63740z0 = m63740z0(deserializationContext, beanDescription);
            beanDeserializerBuilderM63740z0.m63693B(valueInstantiatorM63601l0);
            m63733s0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            m63735u0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            m63732r0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            m63734t0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
            if (this.f70376c.m63469e()) {
                Iterator it = this.f70376c.m63466b().iterator();
                while (it.hasNext()) {
                    beanDeserializerBuilderM63740z0 = ((BeanDeserializerModifier) it.next()).m63750j(deserializationConfigMo62982m, beanDescription, beanDeserializerBuilderM63740z0);
                }
            }
            JsonDeserializer jsonDeserializerM63705l = (!javaType.mo63097B() || valueInstantiatorM63601l0.mo63882n()) ? beanDeserializerBuilderM63740z0.m63705l() : beanDeserializerBuilderM63740z0.m63706m();
            if (this.f70376c.m63469e()) {
                Iterator it2 = this.f70376c.m63466b().iterator();
                while (it2.hasNext()) {
                    jsonDeserializerM63705l = ((BeanDeserializerModifier) it2.next()).mo63744d(deserializationConfigMo62982m, beanDescription, jsonDeserializerM63705l);
                }
            }
            return jsonDeserializerM63705l;
        } catch (IllegalArgumentException e3) {
            throw InvalidDefinitionException.m64363x(deserializationContext.m63059Y(), ClassUtil.m65536o(e3), beanDescription, null).m63154r(e3);
        } catch (NoClassDefFoundError e4) {
            return new ErrorThrowingDeserializer(e4);
        }
    }

    /* JADX INFO: renamed from: w0 */
    protected JsonDeserializer m63737w0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) throws DatabindException {
        try {
            ValueInstantiator valueInstantiatorM63601l0 = m63601l0(deserializationContext, beanDescription);
            DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
            BeanDeserializerBuilder beanDeserializerBuilderM63740z0 = m63740z0(deserializationContext, beanDescription);
            beanDeserializerBuilderM63740z0.m63693B(valueInstantiatorM63601l0);
            m63733s0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            m63735u0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            m63732r0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            m63734t0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
            JsonPOJOBuilder.Value valueMo62953m = beanDescription.mo62953m();
            String str = valueMo62953m == null ? "build" : valueMo62953m.f70247a;
            AnnotatedMethod annotatedMethodMo62951k = beanDescription.mo62951k(str, null);
            if (annotatedMethodMo62951k != null && deserializationConfigMo62982m.m63504b()) {
                ClassUtil.m65520g(annotatedMethodMo62951k.mo64451n(), deserializationConfigMo62982m.m63500F(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            beanDeserializerBuilderM63740z0.m63692A(annotatedMethodMo62951k, valueMo62953m);
            if (this.f70376c.m63469e()) {
                Iterator it = this.f70376c.m63466b().iterator();
                while (it.hasNext()) {
                    beanDeserializerBuilderM63740z0 = ((BeanDeserializerModifier) it.next()).m63750j(deserializationConfigMo62982m, beanDescription, beanDeserializerBuilderM63740z0);
                }
            }
            JsonDeserializer jsonDeserializerM63707n = beanDeserializerBuilderM63740z0.m63707n(javaType, str);
            if (this.f70376c.m63469e()) {
                Iterator it2 = this.f70376c.m63466b().iterator();
                while (it2.hasNext()) {
                    jsonDeserializerM63707n = ((BeanDeserializerModifier) it2.next()).mo63744d(deserializationConfigMo62982m, beanDescription, jsonDeserializerM63707n);
                }
            }
            return jsonDeserializerM63707n;
        } catch (IllegalArgumentException e3) {
            throw InvalidDefinitionException.m64363x(deserializationContext.m63059Y(), ClassUtil.m65536o(e3), beanDescription, null);
        } catch (NoClassDefFoundError e4) {
            return new ErrorThrowingDeserializer(e4);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public JsonDeserializer m63738x0(DeserializationContext deserializationContext, JavaType javaType, BeanDescription beanDescription) throws DatabindException {
        SettableBeanProperty settableBeanPropertyM63721A0;
        DeserializationConfig deserializationConfigMo62982m = deserializationContext.mo62982m();
        BeanDeserializerBuilder beanDeserializerBuilderM63740z0 = m63740z0(deserializationContext, beanDescription);
        beanDeserializerBuilderM63740z0.m63693B(m63601l0(deserializationContext, beanDescription));
        m63733s0(deserializationContext, beanDescription, beanDeserializerBuilderM63740z0);
        Iterator itM63714u = beanDeserializerBuilderM63740z0.m63714u();
        while (itM63714u.hasNext()) {
            if ("setCause".equals(((SettableBeanProperty) itM63714u.next()).mo62967a().getName())) {
                itM63714u.remove();
                break;
            }
        }
        AnnotatedMethod annotatedMethodMo62951k = beanDescription.mo62951k("initCause", f70432l);
        if (annotatedMethodMo62951k != null && (settableBeanPropertyM63721A0 = m63721A0(deserializationContext, beanDescription, SimpleBeanPropertyDefinition.m65629H(deserializationContext.mo62982m(), annotatedMethodMo62951k, new PropertyName("cause")), annotatedMethodMo62951k.mo64459x(0))) != null) {
            beanDeserializerBuilderM63740z0.m63703j(settableBeanPropertyM63721A0, true);
        }
        beanDeserializerBuilderM63740z0.m63700g("localizedMessage");
        beanDeserializerBuilderM63740z0.m63700g("suppressed");
        if (this.f70376c.m63469e()) {
            Iterator it = this.f70376c.m63466b().iterator();
            while (it.hasNext()) {
                beanDeserializerBuilderM63740z0 = ((BeanDeserializerModifier) it.next()).m63750j(deserializationConfigMo62982m, beanDescription, beanDeserializerBuilderM63740z0);
            }
        }
        JsonDeserializer jsonDeserializerM63705l = beanDeserializerBuilderM63740z0.m63705l();
        if (jsonDeserializerM63705l instanceof BeanDeserializer) {
            jsonDeserializerM63705l = new ThrowableDeserializer((BeanDeserializer) jsonDeserializerM63705l);
        }
        if (this.f70376c.m63469e()) {
            Iterator it2 = this.f70376c.m63466b().iterator();
            while (it2.hasNext()) {
                jsonDeserializerM63705l = ((BeanDeserializerModifier) it2.next()).mo63744d(deserializationConfigMo62982m, beanDescription, jsonDeserializerM63705l);
            }
        }
        return jsonDeserializerM63705l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.fasterxml.jackson.databind.KeyDeserializer] */
    /* JADX INFO: renamed from: y0 */
    protected SettableAnyProperty m63739y0(DeserializationContext deserializationContext, BeanDescription beanDescription, AnnotatedMember annotatedMember) throws InvalidDefinitionException {
        JavaType javaTypeMo63132r;
        BeanProperty.Std std;
        JavaType javaTypeM63603m0;
        if (annotatedMember instanceof AnnotatedMethod) {
            AnnotatedMethod annotatedMethod = (AnnotatedMethod) annotatedMember;
            javaTypeMo63132r = annotatedMethod.mo64459x(0);
            javaTypeM63603m0 = m63603m0(deserializationContext, annotatedMember, annotatedMethod.mo64459x(1));
            std = new BeanProperty.Std(PropertyName.m63329a(annotatedMember.getName()), javaTypeM63603m0, null, annotatedMember, PropertyMetadata.f70160k);
        } else {
            if (!(annotatedMember instanceof AnnotatedField)) {
                return (SettableAnyProperty) deserializationContext.mo62987r(beanDescription.m62966z(), String.format("Unrecognized mutator type for any setter: %s", annotatedMember.getClass()));
            }
            JavaType javaTypeM63603m1 = m63603m0(deserializationContext, annotatedMember, ((AnnotatedField) annotatedMember).mo64415e());
            javaTypeMo63132r = javaTypeM63603m1.mo63132r();
            JavaType javaTypeMo63127m = javaTypeM63603m1.mo63127m();
            std = new BeanProperty.Std(PropertyName.m63329a(annotatedMember.getName()), javaTypeM63603m1, null, annotatedMember, PropertyMetadata.f70160k);
            javaTypeM63603m0 = javaTypeMo63127m;
        }
        Object objM63594g0 = m63594g0(deserializationContext, annotatedMember);
        if (objM63594g0 == null) {
            objM63594g0 = (KeyDeserializer) javaTypeMo63132r.m63137w();
        }
        if (objM63594g0 == null) {
            objM63594g0 = deserializationContext.m63033L(javaTypeMo63132r, std);
        } else if (objM63594g0 instanceof ContextualKeyDeserializer) {
            objM63594g0 = ((ContextualKeyDeserializer) objM63594g0).m63762a(deserializationContext, std);
        }
        ?? r4 = objM63594g0;
        JsonDeserializer jsonDeserializerM63588d0 = m63588d0(deserializationContext, annotatedMember);
        if (jsonDeserializerM63588d0 == null) {
            jsonDeserializerM63588d0 = (JsonDeserializer) javaTypeM63603m0.m63137w();
        }
        return new SettableAnyProperty(std, annotatedMember, javaTypeM63603m0, r4, jsonDeserializerM63588d0 != null ? deserializationContext.m63065e0(jsonDeserializerM63588d0, std, javaTypeM63603m0) : jsonDeserializerM63588d0, (TypeDeserializer) javaTypeM63603m0.m63136v());
    }

    /* JADX INFO: renamed from: z0 */
    protected BeanDeserializerBuilder m63740z0(DeserializationContext deserializationContext, BeanDescription beanDescription) {
        return new BeanDeserializerBuilder(beanDescription, deserializationContext);
    }
}
