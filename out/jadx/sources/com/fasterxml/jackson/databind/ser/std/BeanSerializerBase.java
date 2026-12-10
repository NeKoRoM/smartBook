package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import com.fasterxml.jackson.databind.jsonschema.SchemaAware;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.AnyGetterWriter;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerBuilder;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.ContextualSerializer;
import com.fasterxml.jackson.databind.ser.PropertyFilter;
import com.fasterxml.jackson.databind.ser.ResolvableSerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter;
import com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.ser.impl.WritableObjectId;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.Converter;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BeanSerializerBase extends StdSerializer<Object> implements ContextualSerializer, ResolvableSerializer, JsonFormatVisitable, SchemaAware {

    /* JADX INFO: renamed from: m */
    protected static final PropertyName f71305m = new PropertyName("#object-ref");

    /* JADX INFO: renamed from: n */
    protected static final BeanPropertyWriter[] f71306n = new BeanPropertyWriter[0];

    /* JADX INFO: renamed from: d */
    protected final JavaType f71307d;

    /* JADX INFO: renamed from: f */
    protected final BeanPropertyWriter[] f71308f;

    /* JADX INFO: renamed from: g */
    protected final BeanPropertyWriter[] f71309g;

    /* JADX INFO: renamed from: h */
    protected final AnyGetterWriter f71310h;

    /* JADX INFO: renamed from: i */
    protected final Object f71311i;

    /* JADX INFO: renamed from: j */
    protected final AnnotatedMember f71312j;

    /* JADX INFO: renamed from: k */
    protected final ObjectIdWriter f71313k;

    /* JADX INFO: renamed from: l */
    protected final JsonFormat.Shape f71314l;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.ser.std.BeanSerializerBase$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C95251 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71315a;

        static {
            int[] iArr = new int[JsonFormat.Shape.values().length];
            f71315a = iArr;
            try {
                iArr[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71315a[JsonFormat.Shape.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71315a[JsonFormat.Shape.NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected BeanSerializerBase(JavaType javaType, BeanSerializerBuilder beanSerializerBuilder, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(javaType);
        this.f71307d = javaType;
        this.f71308f = beanPropertyWriterArr;
        this.f71309g = beanPropertyWriterArr2;
        if (beanSerializerBuilder == null) {
            this.f71312j = null;
            this.f71310h = null;
            this.f71311i = null;
            this.f71313k = null;
            this.f71314l = null;
            return;
        }
        this.f71312j = beanSerializerBuilder.m64998h();
        this.f71310h = beanSerializerBuilder.m64993c();
        this.f71311i = beanSerializerBuilder.m64995e();
        this.f71313k = beanSerializerBuilder.m64996f();
        this.f71314l = beanSerializerBuilder.m64994d().mo62947g(null).m61773j();
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, ObjectIdWriter objectIdWriter) {
        this(beanSerializerBase, objectIdWriter, beanSerializerBase.f71311i);
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, ObjectIdWriter objectIdWriter, Object obj) {
        super(beanSerializerBase.f71405b);
        this.f71307d = beanSerializerBase.f71307d;
        this.f71308f = beanSerializerBase.f71308f;
        this.f71309g = beanSerializerBase.f71309g;
        this.f71312j = beanSerializerBase.f71312j;
        this.f71310h = beanSerializerBase.f71310h;
        this.f71313k = objectIdWriter;
        this.f71311i = obj;
        this.f71314l = beanSerializerBase.f71314l;
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, NameTransformer nameTransformer) {
        this(beanSerializerBase, m65166D(beanSerializerBase.f71308f, nameTransformer), m65166D(beanSerializerBase.f71309g, nameTransformer));
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, Set set, Set set2) {
        super(beanSerializerBase.f71405b);
        this.f71307d = beanSerializerBase.f71307d;
        BeanPropertyWriter[] beanPropertyWriterArr = beanSerializerBase.f71308f;
        BeanPropertyWriter[] beanPropertyWriterArr2 = beanSerializerBase.f71309g;
        int length = beanPropertyWriterArr.length;
        ArrayList arrayList = new ArrayList(length);
        ArrayList arrayList2 = beanPropertyWriterArr2 == null ? null : new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i3];
            if (!IgnorePropertiesUtil.m65595c(beanPropertyWriter.getName(), set, set2)) {
                arrayList.add(beanPropertyWriter);
                if (beanPropertyWriterArr2 != null) {
                    arrayList2.add(beanPropertyWriterArr2[i3]);
                }
            }
        }
        this.f71308f = (BeanPropertyWriter[]) arrayList.toArray(new BeanPropertyWriter[arrayList.size()]);
        this.f71309g = arrayList2 != null ? (BeanPropertyWriter[]) arrayList2.toArray(new BeanPropertyWriter[arrayList2.size()]) : null;
        this.f71312j = beanSerializerBase.f71312j;
        this.f71310h = beanSerializerBase.f71310h;
        this.f71313k = beanSerializerBase.f71313k;
        this.f71311i = beanSerializerBase.f71311i;
        this.f71314l = beanSerializerBase.f71314l;
    }

    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(beanSerializerBase.f71405b);
        this.f71307d = beanSerializerBase.f71307d;
        this.f71308f = beanPropertyWriterArr;
        this.f71309g = beanPropertyWriterArr2;
        this.f71312j = beanSerializerBase.f71312j;
        this.f71310h = beanSerializerBase.f71310h;
        this.f71313k = beanSerializerBase.f71313k;
        this.f71311i = beanSerializerBase.f71311i;
        this.f71314l = beanSerializerBase.f71314l;
    }

    /* JADX INFO: renamed from: D */
    private static final BeanPropertyWriter[] m65166D(BeanPropertyWriter[] beanPropertyWriterArr, NameTransformer nameTransformer) {
        if (beanPropertyWriterArr == null || beanPropertyWriterArr.length == 0 || nameTransformer == null || nameTransformer == NameTransformer.f71550b) {
            return beanPropertyWriterArr;
        }
        int length = beanPropertyWriterArr.length;
        BeanPropertyWriter[] beanPropertyWriterArr2 = new BeanPropertyWriter[length];
        for (int i3 = 0; i3 < length; i3++) {
            BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i3];
            if (beanPropertyWriter != null) {
                beanPropertyWriterArr2[i3] = beanPropertyWriter.mo64982x(nameTransformer);
            }
        }
        return beanPropertyWriterArr2;
    }

    /* JADX INFO: renamed from: A */
    protected final WritableTypeId m65167A(TypeSerializer typeSerializer, Object obj, JsonToken jsonToken) {
        AnnotatedMember annotatedMember = this.f71312j;
        if (annotatedMember == null) {
            return typeSerializer.m64807d(obj, jsonToken);
        }
        Object objMo64452o = annotatedMember.mo64452o(obj);
        if (objMo64452o == null) {
            objMo64452o = "";
        }
        return typeSerializer.m64808e(obj, jsonToken, objMo64452o);
    }

    /* JADX INFO: renamed from: B */
    protected abstract BeanSerializerBase mo64986B();

    /* JADX INFO: renamed from: C */
    protected JsonSerializer m65168C(SerializerProvider serializerProvider, BeanPropertyWriter beanPropertyWriter) {
        AnnotatedMember annotatedMemberMo62967a;
        Object objMo62881W;
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        if (annotationIntrospectorM63383Z == null || (annotatedMemberMo62967a = beanPropertyWriter.mo62967a()) == null || (objMo62881W = annotationIntrospectorM63383Z.mo62881W(annotatedMemberMo62967a)) == null) {
            return null;
        }
        Converter converterM62981k = serializerProvider.m62981k(beanPropertyWriter.mo62967a(), objMo62881W);
        JavaType javaTypeMo63985b = converterM62981k.mo63985b(serializerProvider.mo62983n());
        return new StdDelegatingSerializer(converterM62981k, javaTypeMo63985b, javaTypeMo63985b.m63106K() ? null : serializerProvider.m63379V(javaTypeMo63985b, beanPropertyWriter));
    }

    /* JADX INFO: renamed from: E */
    protected void m65169E(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        BeanPropertyWriter[] beanPropertyWriterArr = (this.f71309g == null || serializerProvider.m63382Y() == null) ? this.f71308f : this.f71309g;
        int i3 = 0;
        try {
            int length = beanPropertyWriterArr.length;
            while (i3 < length) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i3];
                if (beanPropertyWriter != null) {
                    beanPropertyWriter.mo64967g(obj, jsonGenerator, serializerProvider);
                }
                i3++;
            }
            AnyGetterWriter anyGetterWriter = this.f71310h;
            if (anyGetterWriter != null) {
                anyGetterWriter.m64924c(obj, jsonGenerator, serializerProvider);
            }
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, obj, i3 != beanPropertyWriterArr.length ? beanPropertyWriterArr[i3].getName() : "[anySetter]");
        } catch (StackOverflowError e4) {
            JsonMappingException jsonMappingException = new JsonMappingException(jsonGenerator, "Infinite recursion (StackOverflowError)", e4);
            jsonMappingException.mo62990e(obj, i3 != beanPropertyWriterArr.length ? beanPropertyWriterArr[i3].getName() : "[anySetter]");
            throw jsonMappingException;
        }
    }

    /* JADX INFO: renamed from: F */
    protected void m65170F(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        BeanPropertyWriter[] beanPropertyWriterArr = (this.f71309g == null || serializerProvider.m63382Y() == null) ? this.f71308f : this.f71309g;
        PropertyFilter propertyFilterM65316t = m65316t(serializerProvider, this.f71311i, obj);
        if (propertyFilterM65316t == null) {
            m65169E(obj, jsonGenerator, serializerProvider);
            return;
        }
        int i3 = 0;
        try {
            int length = beanPropertyWriterArr.length;
            while (i3 < length) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i3];
                if (beanPropertyWriter != null) {
                    propertyFilterM65316t.mo65059b(obj, jsonGenerator, serializerProvider, beanPropertyWriter);
                }
                i3++;
            }
            AnyGetterWriter anyGetterWriter = this.f71310h;
            if (anyGetterWriter != null) {
                anyGetterWriter.m64923b(obj, jsonGenerator, serializerProvider, propertyFilterM65316t);
            }
        } catch (Exception e3) {
            m65319w(serializerProvider, e3, obj, i3 != beanPropertyWriterArr.length ? beanPropertyWriterArr[i3].getName() : "[anySetter]");
        } catch (StackOverflowError e4) {
            JsonMappingException jsonMappingException = new JsonMappingException(jsonGenerator, "Infinite recursion (StackOverflowError)", e4);
            jsonMappingException.mo62990e(obj, i3 != beanPropertyWriterArr.length ? beanPropertyWriterArr[i3].getName() : "[anySetter]");
            throw jsonMappingException;
        }
    }

    /* JADX INFO: renamed from: G */
    protected abstract BeanSerializerBase mo64987G(Set set, Set set2);

    /* JADX INFO: renamed from: H */
    public abstract BeanSerializerBase mo64988H(Object obj);

    /* JADX INFO: renamed from: I */
    public abstract BeanSerializerBase mo64989I(ObjectIdWriter objectIdWriter);

    /* JADX INFO: renamed from: J */
    protected abstract BeanSerializerBase mo64990J(BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2);

    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    @Override // com.fasterxml.jackson.databind.ser.ResolvableSerializer
    /* JADX INFO: renamed from: a */
    public void mo65060a(SerializerProvider serializerProvider) throws JsonMappingException {
        BeanPropertyWriter beanPropertyWriter;
        TypeSerializer typeSerializer;
        JsonSerializer jsonSerializerM63371N;
        BeanPropertyWriter beanPropertyWriter2;
        BeanPropertyWriter[] beanPropertyWriterArr = this.f71309g;
        int length = beanPropertyWriterArr == null ? 0 : beanPropertyWriterArr.length;
        int length2 = this.f71308f.length;
        for (int i3 = 0; i3 < length2; i3++) {
            BeanPropertyWriter beanPropertyWriter3 = this.f71308f[i3];
            if (!beanPropertyWriter3.m64965C() && !beanPropertyWriter3.m64980v() && (jsonSerializerM63371N = serializerProvider.m63371N(beanPropertyWriter3)) != null) {
                beanPropertyWriter3.mo64972n(jsonSerializerM63371N);
                if (i3 < length && (beanPropertyWriter2 = this.f71309g[i3]) != null) {
                    beanPropertyWriter2.mo64972n(jsonSerializerM63371N);
                }
            }
            if (!beanPropertyWriter3.m64981w()) {
                JsonSerializer jsonSerializerM65168C = m65168C(serializerProvider, beanPropertyWriter3);
                if (jsonSerializerM65168C == null) {
                    JavaType javaTypeM64977s = beanPropertyWriter3.m64977s();
                    if (javaTypeM64977s == null) {
                        javaTypeM64977s = beanPropertyWriter3.getType();
                        if (!javaTypeM64977s.m63104I()) {
                            if (javaTypeM64977s.mo63101F() || javaTypeM64977s.mo63123g() > 0) {
                                beanPropertyWriter3.m64963A(javaTypeM64977s);
                            }
                        }
                    }
                    JsonSerializer jsonSerializerM63379V = serializerProvider.m63379V(javaTypeM64977s, beanPropertyWriter3);
                    jsonSerializerM65168C = (javaTypeM64977s.mo63101F() && (typeSerializer = (TypeSerializer) javaTypeM64977s.mo63127m().m63136v()) != null && (jsonSerializerM63379V instanceof ContainerSerializer)) ? ((ContainerSerializer) jsonSerializerM63379V).m65040z(typeSerializer) : jsonSerializerM63379V;
                    if (i3 < length) {
                        beanPropertyWriter3.mo64973o(jsonSerializerM65168C);
                    } else {
                        beanPropertyWriter3.mo64973o(jsonSerializerM65168C);
                    }
                } else if (i3 < length || (beanPropertyWriter = this.f71309g[i3]) == null) {
                    beanPropertyWriter3.mo64973o(jsonSerializerM65168C);
                } else {
                    beanPropertyWriter.mo64973o(jsonSerializerM65168C);
                }
            }
        }
        AnyGetterWriter anyGetterWriter = this.f71310h;
        if (anyGetterWriter != null) {
            anyGetterWriter.m64925d(serializerProvider);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x017a  */
    @Override // com.fasterxml.jackson.databind.ser.ContextualSerializer
    /* JADX INFO: renamed from: b */
    public JsonSerializer mo64376b(SerializerProvider serializerProvider, BeanProperty beanProperty) throws InvalidDefinitionException {
        JsonFormat.Shape shapeM61773j;
        Object obj;
        Object objMo62916r;
        Set set;
        Set setM61791i;
        int i3;
        BeanSerializerBase beanSerializerBaseMo64988H;
        ObjectIdWriter objectIdWriterM65115c;
        BeanPropertyWriter[] beanPropertyWriterArr;
        BeanPropertyWriter beanPropertyWriter;
        Object obj2;
        ObjectIdInfo objectIdInfoMo62863E;
        int i4 = 2;
        AnnotationIntrospector annotationIntrospectorM63383Z = serializerProvider.m63383Z();
        AnnotatedMember annotatedMemberMo62967a = (beanProperty == null || annotationIntrospectorM63383Z == null) ? null : beanProperty.mo62967a();
        SerializationConfig serializationConfigMo62982m = serializerProvider.mo62982m();
        JsonFormat.Value valueM65314r = m65314r(serializerProvider, beanProperty, this.f71405b);
        if (valueM65314r == null || !valueM65314r.m61778p()) {
            shapeM61773j = null;
        } else {
            shapeM61773j = valueM65314r.m61773j();
            if (shapeM61773j != JsonFormat.Shape.ANY && shapeM61773j != this.f71314l) {
                if (this.f71307d.m63103H()) {
                    int i5 = C95251.f71315a[shapeM61773j.ordinal()];
                    if (i5 == 1 || i5 == 2 || i5 == 3) {
                        return serializerProvider.m63394l0(EnumSerializer.m65195z(this.f71307d.m63133s(), serializerProvider.mo62982m(), serializationConfigMo62982m.m63497C(this.f71307d), valueM65314r), beanProperty);
                    }
                } else if (shapeM61773j == JsonFormat.Shape.NATURAL && ((!this.f71307d.mo63107L() || !Map.class.isAssignableFrom(this.f71405b)) && Map.Entry.class.isAssignableFrom(this.f71405b))) {
                    JavaType javaTypeMo63125j = this.f71307d.mo63125j(Map.Entry.class);
                    return serializerProvider.m63394l0(new MapEntrySerializer(this.f71307d, javaTypeMo63125j.m63124i(0), javaTypeMo63125j.m63124i(1), false, null, beanProperty), beanProperty);
                }
            }
        }
        ObjectIdWriter objectIdWriterM65113a = this.f71313k;
        if (annotatedMemberMo62967a != null) {
            setM61791i = annotationIntrospectorM63383Z.mo62871M(serializationConfigMo62982m, annotatedMemberMo62967a).m61791i();
            Set setM61812e = annotationIntrospectorM63383Z.mo62874P(serializationConfigMo62982m, annotatedMemberMo62967a).m61812e();
            ObjectIdInfo objectIdInfoMo62862D = annotationIntrospectorM63383Z.mo62862D(annotatedMemberMo62967a);
            if (objectIdInfoMo62862D == null) {
                if (objectIdWriterM65113a != null && (objectIdInfoMo62863E = annotationIntrospectorM63383Z.mo62863E(annotatedMemberMo62967a, null)) != null) {
                    objectIdWriterM65113a = this.f71313k.m65114b(objectIdInfoMo62863E.m64617b());
                }
                obj = null;
            } else {
                ObjectIdInfo objectIdInfoMo62863E2 = annotationIntrospectorM63383Z.mo62863E(annotatedMemberMo62967a, objectIdInfoMo62862D);
                Class clsM64618c = objectIdInfoMo62863E2.m64618c();
                JavaType javaType = serializerProvider.mo62983n().m65429N(serializerProvider.m62980j(clsM64618c), ObjectIdGenerator.class)[0];
                if (clsM64618c == ObjectIdGenerators.PropertyGenerator.class) {
                    String strM63331c = objectIdInfoMo62863E2.m64619d().m63331c();
                    int length = this.f71308f.length;
                    i3 = 0;
                    while (true) {
                        if (i3 == length) {
                            JavaType javaType2 = this.f71307d;
                            String strM65505X = ClassUtil.m65505X(mo63176c());
                            String strM65503V = ClassUtil.m65503V(strM63331c);
                            Object[] objArr = new Object[i4];
                            objArr[0] = strM65505X;
                            objArr[1] = strM65503V;
                            serializerProvider.mo62987r(javaType2, String.format("Invalid Object Id definition for %s: cannot find property with name %s", objArr));
                        }
                        beanPropertyWriter = this.f71308f[i3];
                        if (strM63331c.equals(beanPropertyWriter.getName())) {
                            break;
                        }
                        i3++;
                        setM61812e = setM61812e;
                        i4 = 2;
                    }
                    obj = null;
                    objectIdWriterM65113a = ObjectIdWriter.m65113a(beanPropertyWriter.getType(), null, new PropertyBasedObjectIdGenerator(objectIdInfoMo62863E2, beanPropertyWriter), objectIdInfoMo62863E2.m64617b());
                } else {
                    obj = null;
                    objectIdWriterM65113a = ObjectIdWriter.m65113a(javaType, objectIdInfoMo62863E2.m64619d(), serializerProvider.m62985p(annotatedMemberMo62967a, objectIdInfoMo62863E2), objectIdInfoMo62863E2.m64617b());
                }
                objMo62916r = annotationIntrospectorM63383Z.mo62916r(annotatedMemberMo62967a);
                if (objMo62916r != null || ((obj2 = this.f71311i) != null && objMo62916r.equals(obj2))) {
                    objMo62916r = obj;
                }
                set = setM61812e;
            }
            i3 = 0;
            objMo62916r = annotationIntrospectorM63383Z.mo62916r(annotatedMemberMo62967a);
            if (objMo62916r != null) {
                objMo62916r = obj;
            } else {
                objMo62916r = obj;
            }
            set = setM61812e;
        } else {
            obj = null;
            objMo62916r = null;
            set = null;
            setM61791i = null;
            i3 = 0;
        }
        if (i3 > 0) {
            BeanPropertyWriter[] beanPropertyWriterArr2 = this.f71308f;
            BeanPropertyWriter[] beanPropertyWriterArr3 = (BeanPropertyWriter[]) Arrays.copyOf(beanPropertyWriterArr2, beanPropertyWriterArr2.length);
            BeanPropertyWriter beanPropertyWriter2 = beanPropertyWriterArr3[i3];
            System.arraycopy(beanPropertyWriterArr3, 0, beanPropertyWriterArr3, 1, i3);
            beanPropertyWriterArr3[0] = beanPropertyWriter2;
            BeanPropertyWriter[] beanPropertyWriterArr4 = this.f71309g;
            if (beanPropertyWriterArr4 == null) {
                beanPropertyWriterArr = obj;
            } else {
                BeanPropertyWriter[] beanPropertyWriterArr5 = (BeanPropertyWriter[]) Arrays.copyOf(beanPropertyWriterArr4, beanPropertyWriterArr4.length);
                BeanPropertyWriter beanPropertyWriter3 = beanPropertyWriterArr5[i3];
                System.arraycopy(beanPropertyWriterArr5, 0, beanPropertyWriterArr5, 1, i3);
                beanPropertyWriterArr5[0] = beanPropertyWriter3;
                beanPropertyWriterArr = beanPropertyWriterArr5;
            }
            beanSerializerBaseMo64988H = mo64990J(beanPropertyWriterArr3, beanPropertyWriterArr);
        } else {
            beanSerializerBaseMo64988H = this;
        }
        if (objectIdWriterM65113a != null && (objectIdWriterM65115c = objectIdWriterM65113a.m65115c(serializerProvider.m63379V(objectIdWriterM65113a.f71248a, beanProperty))) != this.f71313k) {
            beanSerializerBaseMo64988H = beanSerializerBaseMo64988H.mo64989I(objectIdWriterM65115c);
        }
        if ((setM61791i != null && !setM61791i.isEmpty()) || set != null) {
            beanSerializerBaseMo64988H = beanSerializerBaseMo64988H.mo64987G(setM61791i, set);
        }
        if (objMo62916r != null) {
            beanSerializerBaseMo64988H = beanSerializerBaseMo64988H.mo64988H(objMo62916r);
        }
        if (shapeM61773j == null) {
            shapeM61773j = this.f71314l;
        }
        return shapeM61773j == JsonFormat.Shape.ARRAY ? beanSerializerBaseMo64988H.mo64986B() : beanSerializerBaseMo64988H;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: g */
    public void mo63180g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        if (this.f71313k != null) {
            m65172y(obj, jsonGenerator, serializerProvider, typeSerializer);
            return;
        }
        WritableTypeId writableTypeIdM65167A = m65167A(typeSerializer, obj, JsonToken.START_OBJECT);
        typeSerializer.mo64810g(jsonGenerator, writableTypeIdM65167A);
        jsonGenerator.mo61966v(obj);
        if (this.f71311i != null) {
            m65170F(obj, jsonGenerator, serializerProvider);
        } else {
            m65169E(obj, jsonGenerator, serializerProvider);
        }
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdM65167A);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: j */
    public boolean mo63182j() {
        return this.f71313k != null;
    }

    /* JADX INFO: renamed from: x */
    protected void m65171x(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer, WritableObjectId writableObjectId) throws IOException {
        ObjectIdWriter objectIdWriter = this.f71313k;
        WritableTypeId writableTypeIdM65167A = m65167A(typeSerializer, obj, JsonToken.START_OBJECT);
        typeSerializer.mo64810g(jsonGenerator, writableTypeIdM65167A);
        jsonGenerator.mo61966v(obj);
        writableObjectId.m65153b(jsonGenerator, serializerProvider, objectIdWriter);
        if (this.f71311i != null) {
            m65170F(obj, jsonGenerator, serializerProvider);
        } else {
            m65169E(obj, jsonGenerator, serializerProvider);
        }
        typeSerializer.mo64811h(jsonGenerator, writableTypeIdM65167A);
    }

    /* JADX INFO: renamed from: y */
    protected final void m65172y(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        ObjectIdWriter objectIdWriter = this.f71313k;
        WritableObjectId writableObjectIdMo63372O = serializerProvider.mo63372O(obj, objectIdWriter.f71250c);
        if (writableObjectIdMo63372O.m65154c(jsonGenerator, serializerProvider, objectIdWriter)) {
            return;
        }
        Object objM65152a = writableObjectIdMo63372O.m65152a(obj);
        if (objectIdWriter.f71252e) {
            objectIdWriter.f71251d.mo63179f(objM65152a, jsonGenerator, serializerProvider);
        } else {
            m65171x(obj, jsonGenerator, serializerProvider, typeSerializer, writableObjectIdMo63372O);
        }
    }

    /* JADX INFO: renamed from: z */
    protected final void m65173z(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, boolean z2) throws IOException {
        ObjectIdWriter objectIdWriter = this.f71313k;
        WritableObjectId writableObjectIdMo63372O = serializerProvider.mo63372O(obj, objectIdWriter.f71250c);
        if (writableObjectIdMo63372O.m65154c(jsonGenerator, serializerProvider, objectIdWriter)) {
            return;
        }
        Object objM65152a = writableObjectIdMo63372O.m65152a(obj);
        if (objectIdWriter.f71252e) {
            objectIdWriter.f71251d.mo63179f(objM65152a, jsonGenerator, serializerProvider);
            return;
        }
        if (z2) {
            jsonGenerator.mo61904B1(obj);
        }
        writableObjectIdMo63372O.m65153b(jsonGenerator, serializerProvider, objectIdWriter);
        if (this.f71311i != null) {
            m65170F(obj, jsonGenerator, serializerProvider);
        } else {
            m65169E(obj, jsonGenerator, serializerProvider);
        }
        if (z2) {
            jsonGenerator.mo61968w0();
        }
    }
}
