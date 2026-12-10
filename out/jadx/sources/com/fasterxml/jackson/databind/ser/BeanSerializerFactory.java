package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TokenStreamFactory;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DatabindContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.ser.impl.UnsupportedTypeSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.ToEmptyObjectSerializer;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.BeanUtil;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class BeanSerializerFactory extends BasicSerializerFactory implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final BeanSerializerFactory f71213f = new BeanSerializerFactory(null);

    protected BeanSerializerFactory(SerializerFactoryConfig serializerFactoryConfig) {
        super(serializerFactoryConfig);
    }

    @Override // com.fasterxml.jackson.databind.ser.BasicSerializerFactory
    /* JADX INFO: renamed from: M */
    public SerializerFactory mo64938M(SerializerFactoryConfig serializerFactoryConfig) {
        if (this.f71183b == serializerFactoryConfig) {
            return this;
        }
        if (getClass() == BeanSerializerFactory.class) {
            return new BeanSerializerFactory(serializerFactoryConfig);
        }
        throw new IllegalStateException("Subtype of BeanSerializerFactory (" + getClass().getName() + ") has not properly overridden method 'withAdditionalSerializers': cannot instantiate subtype with additional serializer definitions");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    protected BeanPropertyWriter m65006N(SerializerProvider serializerProvider, BeanPropertyDefinition beanPropertyDefinition, PropertyBuilder propertyBuilder, boolean z2, AnnotatedMember annotatedMember) {
        PropertyName propertyNameMo64556b = beanPropertyDefinition.mo64556b();
        JavaType javaTypeMo64415e = annotatedMember.mo64415e();
        BeanProperty std = new BeanProperty.Std(propertyNameMo64556b, javaTypeMo64415e, beanPropertyDefinition.mo64575y(), annotatedMember, beanPropertyDefinition.getMetadata());
        JsonSerializer jsonSerializerM64935J = m64935J(serializerProvider, annotatedMember);
        if (jsonSerializerM64935J instanceof ResolvableSerializer) {
            ((ResolvableSerializer) jsonSerializerM64935J).mo65060a(serializerProvider);
        }
        return propertyBuilder.m65056c(serializerProvider, beanPropertyDefinition, javaTypeMo64415e, serializerProvider.m63394l0(jsonSerializerM64935J, std), m65020b0(javaTypeMo64415e, serializerProvider.mo62982m(), annotatedMember), (javaTypeMo64415e.mo63101F() || javaTypeMo64415e.mo62772c()) ? m65019a0(javaTypeMo64415e, serializerProvider.mo62982m(), annotatedMember) : null, annotatedMember, z2);
    }

    /* JADX INFO: renamed from: O */
    protected JsonSerializer m65007O(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        JsonSerializer jsonSerializerM64932G;
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        JsonSerializer jsonSerializerMo64374b = null;
        if (javaType.mo63101F()) {
            if (!z2) {
                z2 = m64937L(serializationConfigMo62982m, beanDescription, null);
            }
            jsonSerializerM64932G = m64953r(serializerProvider, javaType, beanDescription, z2);
            if (jsonSerializerM64932G != null) {
                return jsonSerializerM64932G;
            }
        } else {
            if (javaType.mo62772c()) {
                jsonSerializerM64932G = m64930E(serializerProvider, (ReferenceType) javaType, beanDescription, z2);
            } else {
                Iterator it = mo64961z().iterator();
                while (it.hasNext() && (jsonSerializerMo64374b = ((Serializers) it.next()).mo64374b(serializationConfigMo62982m, javaType, beanDescription)) == null) {
                }
                jsonSerializerM64932G = jsonSerializerMo64374b;
            }
            if (jsonSerializerM64932G == null) {
                jsonSerializerM64932G = m64932G(serializerProvider, javaType, beanDescription);
            }
        }
        if (jsonSerializerM64932G == null && (jsonSerializerM64932G = m64933H(javaType, serializationConfigMo62982m, beanDescription, z2)) == null && (jsonSerializerM64932G = m64934I(serializerProvider, javaType, beanDescription, z2)) == null && (jsonSerializerM64932G = m65017Y(serializerProvider, javaType, beanDescription, z2)) == null) {
            jsonSerializerM64932G = serializerProvider.m63393k0(beanDescription.m62957q());
        }
        if (jsonSerializerM64932G != null && this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                jsonSerializerM64932G = ((BeanSerializerModifier) it2.next()).m65035i(serializationConfigMo62982m, beanDescription, jsonSerializerM64932G);
            }
        }
        return jsonSerializerM64932G;
    }

    /* JADX INFO: renamed from: P */
    protected JsonSerializer m65008P(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription) {
        String strM65477a = BeanUtil.m65477a(javaType);
        if (strM65477a == null || serializerProvider.mo62982m().mo63541a(javaType.m63133s()) != null) {
            return null;
        }
        return new UnsupportedTypeSerializer(javaType, strM65477a);
    }

    /* JADX INFO: renamed from: Q */
    protected boolean m65009Q(SerializerProvider serializerProvider, JavaType javaType) {
        Class clsM63133s = javaType.m63133s();
        return ObjectMapper.class.isAssignableFrom(clsM63133s) || ObjectReader.class.isAssignableFrom(clsM63133s) || ObjectWriter.class.isAssignableFrom(clsM63133s) || DatabindContext.class.isAssignableFrom(clsM63133s) || TokenStreamFactory.class.isAssignableFrom(clsM63133s) || JsonParser.class.isAssignableFrom(clsM63133s) || JsonGenerator.class.isAssignableFrom(clsM63133s);
    }

    /* JADX INFO: renamed from: R */
    protected JsonSerializer m65010R(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        if (beanDescription.m62957q() == Object.class) {
            return serializerProvider.m63393k0(Object.class);
        }
        JsonSerializer jsonSerializerM65008P = m65008P(serializerProvider, javaType, beanDescription);
        if (jsonSerializerM65008P != null) {
            return jsonSerializerM65008P;
        }
        if (m65009Q(serializerProvider, javaType)) {
            return new ToEmptyObjectSerializer(javaType);
        }
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        BeanSerializerBuilder beanSerializerBuilderM65011S = m65011S(beanDescription);
        beanSerializerBuilderM65011S.m65000j(serializationConfigMo62982m);
        List listM65018Z = m65018Z(serializerProvider, beanDescription, beanSerializerBuilderM65011S);
        List arrayList = listM65018Z == null ? new ArrayList() : m65025f0(serializerProvider, beanDescription, beanSerializerBuilderM65011S, listM65018Z);
        serializerProvider.m63383Z().mo62891d(serializationConfigMo62982m, beanDescription.mo62959s(), arrayList);
        if (this.f71183b.m63546b()) {
            Iterator it = this.f71183b.m63548d().iterator();
            while (it.hasNext()) {
                arrayList = ((BeanSerializerModifier) it.next()).m65027a(serializationConfigMo62982m, beanDescription, arrayList);
            }
        }
        List listM65015W = m65015W(serializationConfigMo62982m, beanDescription, m65016X(serializationConfigMo62982m, beanDescription, arrayList));
        if (this.f71183b.m63546b()) {
            Iterator it2 = this.f71183b.m63548d().iterator();
            while (it2.hasNext()) {
                listM65015W = ((BeanSerializerModifier) it2.next()).m65036j(serializationConfigMo62982m, beanDescription, listM65015W);
            }
        }
        beanSerializerBuilderM65011S.m65003m(m65013U(serializerProvider, beanDescription, listM65015W));
        beanSerializerBuilderM65011S.m65004n(listM65015W);
        beanSerializerBuilderM65011S.m65001k(m64928C(serializationConfigMo62982m, beanDescription));
        AnnotatedMember annotatedMemberMo62941a = beanDescription.mo62941a();
        if (annotatedMemberMo62941a != null) {
            JavaType javaTypeMo64415e = annotatedMemberMo62941a.mo64415e();
            JavaType javaTypeMo63127m = javaTypeMo64415e.mo63127m();
            TypeSerializer typeSerializerMo64941d = mo64941d(serializationConfigMo62982m, javaTypeMo63127m);
            JsonSerializer jsonSerializerM64935J = m64935J(serializerProvider, annotatedMemberMo62941a);
            if (jsonSerializerM64935J == null) {
                jsonSerializerM64935J = MapSerializer.m65220I(null, javaTypeMo64415e, serializationConfigMo62982m.m63500F(MapperFeature.USE_STATIC_TYPING), typeSerializerMo64941d, null, null, null);
            }
            beanSerializerBuilderM65011S.m64999i(new AnyGetterWriter(new BeanProperty.Std(PropertyName.m63329a(annotatedMemberMo62941a.getName()), javaTypeMo63127m, null, annotatedMemberMo62941a, PropertyMetadata.f70160k), annotatedMemberMo62941a, jsonSerializerM64935J));
        }
        m65023d0(serializationConfigMo62982m, beanSerializerBuilderM65011S);
        if (this.f71183b.m63546b()) {
            Iterator it3 = this.f71183b.m63548d().iterator();
            while (it3.hasNext()) {
                beanSerializerBuilderM65011S = ((BeanSerializerModifier) it3.next()).m65037k(serializationConfigMo62982m, beanDescription, beanSerializerBuilderM65011S);
            }
        }
        try {
            JsonSerializer jsonSerializerM64991a = beanSerializerBuilderM65011S.m64991a();
            if (jsonSerializerM64991a == null) {
                if (javaType.m63109N()) {
                    return beanSerializerBuilderM65011S.m64992b();
                }
                jsonSerializerM64991a = m64931F(serializationConfigMo62982m, javaType, beanDescription, z2);
                if (jsonSerializerM64991a == null && beanDescription.mo62938A()) {
                    return beanSerializerBuilderM65011S.m64992b();
                }
            }
            return jsonSerializerM64991a;
        } catch (RuntimeException e3) {
            return (JsonSerializer) serializerProvider.m63404u0(beanDescription, "Failed to construct BeanSerializer for %s: (%s) %s", beanDescription.m62966z(), e3.getClass().getName(), e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: S */
    protected BeanSerializerBuilder m65011S(BeanDescription beanDescription) {
        return new BeanSerializerBuilder(beanDescription);
    }

    /* JADX INFO: renamed from: T */
    protected BeanPropertyWriter m65012T(BeanPropertyWriter beanPropertyWriter, Class[] clsArr) {
        return FilteredBeanPropertyWriter.m65080a(beanPropertyWriter, clsArr);
    }

    /* JADX INFO: renamed from: U */
    protected ObjectIdWriter m65013U(SerializerProvider serializerProvider, BeanDescription beanDescription, List list) {
        ObjectIdInfo objectIdInfoMo62965y = beanDescription.mo62965y();
        if (objectIdInfoMo62965y == null) {
            return null;
        }
        Class clsM64618c = objectIdInfoMo62965y.m64618c();
        if (clsM64618c != ObjectIdGenerators.PropertyGenerator.class) {
            return ObjectIdWriter.m65113a(serializerProvider.mo62983n().m65429N(serializerProvider.m62980j(clsM64618c), ObjectIdGenerator.class)[0], objectIdInfoMo62965y.m64619d(), serializerProvider.m62985p(beanDescription.mo62959s(), objectIdInfoMo62965y), objectIdInfoMo62965y.m64617b());
        }
        String strM63331c = objectIdInfoMo62965y.m64619d().m63331c();
        int size = list.size();
        for (int i3 = 0; i3 != size; i3++) {
            BeanPropertyWriter beanPropertyWriter = (BeanPropertyWriter) list.get(i3);
            if (strM63331c.equals(beanPropertyWriter.getName())) {
                if (i3 > 0) {
                    list.remove(i3);
                    list.add(0, beanPropertyWriter);
                }
                return ObjectIdWriter.m65113a(beanPropertyWriter.getType(), null, new PropertyBasedObjectIdGenerator(objectIdInfoMo62965y, beanPropertyWriter), objectIdInfoMo62965y.m64617b());
            }
        }
        throw new IllegalArgumentException(String.format("Invalid Object Id definition for %s: cannot find property with name %s", ClassUtil.m65488G(beanDescription.m62966z()), ClassUtil.m65503V(strM63331c)));
    }

    /* JADX INFO: renamed from: V */
    protected PropertyBuilder m65014V(SerializationConfig serializationConfig, BeanDescription beanDescription) {
        return new PropertyBuilder(serializationConfig, beanDescription);
    }

    /* JADX INFO: renamed from: W */
    protected List m65015W(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        JsonIgnoreProperties.Value valueM63532R = serializationConfig.m63532R(beanDescription.m62957q(), beanDescription.mo62959s());
        Set setM61791i = valueM63532R != null ? valueM63532R.m61791i() : null;
        JsonIncludeProperties.Value valueM63534T = serializationConfig.m63534T(beanDescription.m62957q(), beanDescription.mo62959s());
        Set setM61812e = valueM63534T != null ? valueM63534T.m61812e() : null;
        if (setM61812e != null || (setM61791i != null && !setM61791i.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (IgnorePropertiesUtil.m65595c(((BeanPropertyWriter) it.next()).getName(), setM61791i, setM61812e)) {
                    it.remove();
                }
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: X */
    protected List m65016X(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        if (beanDescription.m62966z().m63111P(CharSequence.class) && list.size() == 1) {
            AnnotatedMember annotatedMemberMo62967a = ((BeanPropertyWriter) list.get(0)).mo62967a();
            if ((annotatedMemberMo62967a instanceof AnnotatedMethod) && "isEmpty".equals(annotatedMemberMo62967a.getName()) && annotatedMemberMo62967a.mo64450k() == CharSequence.class) {
                list.remove(0);
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: Y */
    public JsonSerializer m65017Y(SerializerProvider serializerProvider, JavaType javaType, BeanDescription beanDescription, boolean z2) {
        if (m65022c0(javaType.m63133s()) || ClassUtil.m65493L(javaType.m63133s())) {
            return m65010R(serializerProvider, javaType, beanDescription, z2);
        }
        return null;
    }

    /* JADX INFO: renamed from: Z */
    protected List m65018Z(SerializerProvider serializerProvider, BeanDescription beanDescription, BeanSerializerBuilder beanSerializerBuilder) {
        List<BeanPropertyDefinition> listMo62954n = beanDescription.mo62954n();
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        m65024e0(serializationConfigMo62982m, beanDescription, listMo62954n);
        if (serializationConfigMo62982m.m63500F(MapperFeature.REQUIRE_SETTERS_FOR_GETTERS)) {
            m65026g0(serializationConfigMo62982m, beanDescription, listMo62954n);
        }
        if (listMo62954n.isEmpty()) {
            return null;
        }
        boolean zM64937L = m64937L(serializationConfigMo62982m, beanDescription, null);
        PropertyBuilder propertyBuilderM65014V = m65014V(serializationConfigMo62982m, beanDescription);
        ArrayList arrayList = new ArrayList(listMo62954n.size());
        for (BeanPropertyDefinition beanPropertyDefinition : listMo62954n) {
            AnnotatedMember annotatedMemberM64564m = beanPropertyDefinition.m64564m();
            if (!beanPropertyDefinition.mo64555G()) {
                AnnotationIntrospector.ReferenceProperty referencePropertyMo64562k = beanPropertyDefinition.mo64562k();
                if (referencePropertyMo64562k == null || !referencePropertyMo64562k.m62936c()) {
                    if (annotatedMemberM64564m instanceof AnnotatedMethod) {
                        arrayList.add(m65006N(serializerProvider, beanPropertyDefinition, propertyBuilderM65014V, zM64937L, (AnnotatedMethod) annotatedMemberM64564m));
                    } else {
                        arrayList.add(m65006N(serializerProvider, beanPropertyDefinition, propertyBuilderM65014V, zM64937L, (AnnotatedField) annotatedMemberM64564m));
                    }
                }
            } else if (annotatedMemberM64564m != null) {
                beanSerializerBuilder.m65005o(annotatedMemberM64564m);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a0 */
    public TypeSerializer m65019a0(JavaType javaType, SerializationConfig serializationConfig, AnnotatedMember annotatedMember) {
        JavaType javaTypeMo63127m = javaType.mo63127m();
        TypeResolverBuilder typeResolverBuilderMo62868J = serializationConfig.m63508g().mo62868J(serializationConfig, annotatedMember, javaType);
        return typeResolverBuilderMo62868J == null ? mo64941d(serializationConfig, javaTypeMo63127m) : typeResolverBuilderMo62868J.mo63268f(serializationConfig, javaTypeMo63127m, serializationConfig.m63537W().mo64776d(serializationConfig, annotatedMember, javaTypeMo63127m));
    }

    /* JADX INFO: renamed from: b0 */
    public TypeSerializer m65020b0(JavaType javaType, SerializationConfig serializationConfig, AnnotatedMember annotatedMember) {
        TypeResolverBuilder typeResolverBuilderMo62876R = serializationConfig.m63508g().mo62876R(serializationConfig, annotatedMember, javaType);
        return typeResolverBuilderMo62876R == null ? mo64941d(serializationConfig, javaType) : typeResolverBuilderMo62876R.mo63268f(serializationConfig, javaType, serializationConfig.m63537W().mo64776d(serializationConfig, annotatedMember, javaType));
    }

    @Override // com.fasterxml.jackson.databind.ser.SerializerFactory
    /* JADX INFO: renamed from: c */
    public JsonSerializer mo65021c(SerializerProvider serializerProvider, JavaType javaType) {
        JavaType javaTypeMo62930y0;
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        BeanDescription beanDescriptionM63353k0 = serializationConfigMo62982m.m63353k0(javaType);
        JsonSerializer jsonSerializerM64935J = m64935J(serializerProvider, beanDescriptionM63353k0.mo62959s());
        if (jsonSerializerM64935J != null) {
            return jsonSerializerM64935J;
        }
        AnnotationIntrospector annotationIntrospectorM63508g = serializationConfigMo62982m.m63508g();
        boolean z2 = false;
        if (annotationIntrospectorM63508g == null) {
            javaTypeMo62930y0 = javaType;
        } else {
            try {
                javaTypeMo62930y0 = annotationIntrospectorM63508g.mo62930y0(serializationConfigMo62982m, beanDescriptionM63353k0.mo62959s(), javaType);
            } catch (JsonMappingException e3) {
                return (JsonSerializer) serializerProvider.m63404u0(beanDescriptionM63353k0, e3.getMessage(), new Object[0]);
            }
        }
        if (javaTypeMo62930y0 != javaType) {
            if (!javaTypeMo62930y0.m63096A(javaType.m63133s())) {
                beanDescriptionM63353k0 = serializationConfigMo62982m.m63353k0(javaTypeMo62930y0);
            }
            z2 = true;
        }
        Converter converterMo62956p = beanDescriptionM63353k0.mo62956p();
        if (converterMo62956p == null) {
            return m65007O(serializerProvider, javaTypeMo62930y0, beanDescriptionM63353k0, z2);
        }
        JavaType javaTypeMo63985b = converterMo62956p.mo63985b(serializerProvider.mo62983n());
        if (!javaTypeMo63985b.m63096A(javaTypeMo62930y0.m63133s())) {
            beanDescriptionM63353k0 = serializationConfigMo62982m.m63353k0(javaTypeMo63985b);
            jsonSerializerM64935J = m64935J(serializerProvider, beanDescriptionM63353k0.mo62959s());
        }
        if (jsonSerializerM64935J == null && !javaTypeMo63985b.m63106K()) {
            jsonSerializerM64935J = m65007O(serializerProvider, javaTypeMo63985b, beanDescriptionM63353k0, true);
        }
        return new StdDelegatingSerializer(converterMo62956p, javaTypeMo63985b, jsonSerializerM64935J);
    }

    /* JADX INFO: renamed from: c0 */
    protected boolean m65022c0(Class cls) {
        return ClassUtil.m65518f(cls) == null && !ClassUtil.m65500S(cls);
    }

    /* JADX INFO: renamed from: d0 */
    protected void m65023d0(SerializationConfig serializationConfig, BeanSerializerBuilder beanSerializerBuilder) {
        List listM64997g = beanSerializerBuilder.m64997g();
        boolean zM63500F = serializationConfig.m63500F(MapperFeature.DEFAULT_VIEW_INCLUSION);
        int size = listM64997g.size();
        BeanPropertyWriter[] beanPropertyWriterArr = new BeanPropertyWriter[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            BeanPropertyWriter beanPropertyWriter = (BeanPropertyWriter) listM64997g.get(i4);
            Class[] clsArrM64979u = beanPropertyWriter.m64979u();
            if (clsArrM64979u != null && clsArrM64979u.length != 0) {
                i3++;
                beanPropertyWriterArr[i4] = m65012T(beanPropertyWriter, clsArrM64979u);
            } else if (zM63500F) {
                beanPropertyWriterArr[i4] = beanPropertyWriter;
            }
        }
        if (zM63500F && i3 == 0) {
            return;
        }
        beanSerializerBuilder.m65002l(beanPropertyWriterArr);
    }

    /* JADX INFO: renamed from: e0 */
    protected void m65024e0(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        AnnotationIntrospector annotationIntrospectorM63508g = serializationConfig.m63508g();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BeanPropertyDefinition beanPropertyDefinition = (BeanPropertyDefinition) it.next();
            if (beanPropertyDefinition.m64564m() == null) {
                it.remove();
            } else {
                Class clsMo64573w = beanPropertyDefinition.mo64573w();
                Boolean boolM63443f = (Boolean) map.get(clsMo64573w);
                if (boolM63443f == null) {
                    boolM63443f = serializationConfig.mo63511k(clsMo64573w).m63443f();
                    if (boolM63443f == null && (boolM63443f = annotationIntrospectorM63508g.mo62923u0(serializationConfig.m63498D(clsMo64573w).mo62959s())) == null) {
                        boolM63443f = Boolean.FALSE;
                    }
                    map.put(clsMo64573w, boolM63443f);
                }
                if (boolM63443f.booleanValue()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    protected List m65025f0(SerializerProvider serializerProvider, BeanDescription beanDescription, BeanSerializerBuilder beanSerializerBuilder, List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            BeanPropertyWriter beanPropertyWriter = (BeanPropertyWriter) list.get(i3);
            TypeSerializer typeSerializerM64978t = beanPropertyWriter.m64978t();
            if (typeSerializerM64978t != null && typeSerializerM64978t.mo64806c() == JsonTypeInfo.EnumC9477As.EXTERNAL_PROPERTY) {
                PropertyName propertyNameM63329a = PropertyName.m63329a(typeSerializerM64978t.mo64805b());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BeanPropertyWriter beanPropertyWriter2 = (BeanPropertyWriter) it.next();
                    if (beanPropertyWriter2 != beanPropertyWriter && beanPropertyWriter2.m64966D(propertyNameM63329a)) {
                        beanPropertyWriter.m64974p(null);
                        break;
                    }
                }
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: g0 */
    protected void m65026g0(SerializationConfig serializationConfig, BeanDescription beanDescription, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BeanPropertyDefinition beanPropertyDefinition = (BeanPropertyDefinition) it.next();
            if (!beanPropertyDefinition.mo64557e() && !beanPropertyDefinition.mo64553E()) {
                it.remove();
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.BasicSerializerFactory
    /* JADX INFO: renamed from: z */
    protected Iterable mo64961z() {
        return this.f71183b.m63549e();
    }
}
