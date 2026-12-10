package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public class BuilderBasedDeserializer extends BeanDeserializerBase {

    /* JADX INFO: renamed from: B */
    protected final AnnotatedMethod f70434B;

    /* JADX INFO: renamed from: C */
    protected final JavaType f70435C;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C94891 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70436a;

        static {
            int[] iArr = new int[CoercionAction.values().length];
            f70436a = iArr;
            try {
                iArr[CoercionAction.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70436a[CoercionAction.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70436a[CoercionAction.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public BuilderBasedDeserializer(BeanDeserializerBuilder beanDeserializerBuilder, BeanDescription beanDescription, JavaType javaType, BeanPropertyMap beanPropertyMap, Map map, Set set, boolean z2, Set set2, boolean z3) {
        super(beanDeserializerBuilder, beanDescription, beanPropertyMap, map, set, z2, set2, z3);
        this.f70435C = javaType;
        this.f70434B = beanDeserializerBuilder.m63711r();
        if (this.f70417z == null) {
            return;
        }
        throw new IllegalArgumentException("Cannot use Object Id with Builder-based deserialization (type " + beanDescription.m62966z() + ")");
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, BeanPropertyMap beanPropertyMap) {
        super(builderBasedDeserializer, beanPropertyMap);
        this.f70434B = builderBasedDeserializer.f70434B;
        this.f70435C = builderBasedDeserializer.f70435C;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, ObjectIdReader objectIdReader) {
        super(builderBasedDeserializer, objectIdReader);
        this.f70434B = builderBasedDeserializer.f70434B;
        this.f70435C = builderBasedDeserializer.f70435C;
    }

    protected BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, NameTransformer nameTransformer) {
        super(builderBasedDeserializer, nameTransformer);
        this.f70434B = builderBasedDeserializer.f70434B;
        this.f70435C = builderBasedDeserializer.f70435C;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, Set set, Set set2) {
        super(builderBasedDeserializer, set, set2);
        this.f70434B = builderBasedDeserializer.f70434B;
        this.f70435C = builderBasedDeserializer.f70435C;
    }

    protected BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, boolean z2) {
        super(builderBasedDeserializer, z2);
        this.f70434B = builderBasedDeserializer.f70434B;
        this.f70435C = builderBasedDeserializer.f70435C;
    }

    /* JADX INFO: renamed from: t1 */
    private final Object m63752t1(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) throws JsonMappingException {
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        while (jsonParser.mo62014i() == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                try {
                    objMo63894z = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, objMo63894z);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63894z, strMo62011h, deserializationContext);
                }
            } else {
                m63683b1(jsonParser, deserializationContext, objMo63894z, strMo62011h);
            }
            jsonParser.mo62019j1();
        }
        return objMo63894z;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: A0 */
    protected Object mo63633A0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object objM63686j1;
        PropertyBasedCreator propertyBasedCreator = this.f70403l;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, this.f70417z);
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        TokenBuffer tokenBufferM63090z = null;
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
            if (!propertyValueBufferM64004e.m64019k(strMo62011h) || settableBeanPropertyM64003d != null) {
                if (settableBeanPropertyM64003d == null) {
                    SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                    if (settableBeanPropertyM63917o != null) {
                        propertyValueBufferM64004e.m64013e(settableBeanPropertyM63917o, settableBeanPropertyM63917o.m63847m(jsonParser, deserializationContext));
                    } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                        m63679Y0(jsonParser, deserializationContext, handledType(), strMo62011h);
                    } else {
                        SettableAnyProperty settableAnyProperty = this.f70408q;
                        if (settableAnyProperty != null) {
                            propertyValueBufferM64004e.m64011c(settableAnyProperty, strMo62011h, settableAnyProperty.m63828b(jsonParser, deserializationContext));
                        } else {
                            if (tokenBufferM63090z == null) {
                                tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
                            }
                            tokenBufferM63090z.mo61903B0(strMo62011h);
                            tokenBufferM63090z.m65669t2(jsonParser);
                        }
                    }
                } else if (clsM63041P != null && !settableBeanPropertyM64003d.mo63841K(clsM63041P)) {
                    jsonParser.mo61985B1();
                } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, settableBeanPropertyM64003d.m63847m(jsonParser, deserializationContext))) {
                    jsonParser.mo62019j1();
                    try {
                        Object objM64002a = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                        if (objM64002a.getClass() != this.f70398g.m63133s()) {
                            return m63680Z0(jsonParser, deserializationContext, objM64002a, tokenBufferM63090z);
                        }
                        if (tokenBufferM63090z != null) {
                            objM64002a = m63681a1(deserializationContext, objM64002a, tokenBufferM63090z);
                        }
                        return m63753k1(jsonParser, deserializationContext, objM64002a);
                    } catch (Exception e3) {
                        m63685i1(e3, this.f70398g.m63133s(), strMo62011h, deserializationContext);
                    }
                } else {
                    continue;
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        try {
            objM63686j1 = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
        } catch (Exception e4) {
            objM63686j1 = m63686j1(e4, deserializationContext);
        }
        if (tokenBufferM63090z != null) {
            return objM63686j1.getClass() != this.f70398g.m63133s() ? m63680Z0(null, deserializationContext, objM63686j1, tokenBufferM63090z) : m63681a1(deserializationContext, objM63686j1, tokenBufferM63090z);
        }
        return objM63686j1;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: L0 */
    protected BeanDeserializerBase mo63634L0() {
        return new BeanAsArrayBuilderDeserializer(this, this.f70435C, this.f70406o.m63918s(), this.f70434B);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: Q0 */
    public Object mo63635Q0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        Class clsM63041P;
        if (this.f70404m) {
            if (this.f70415x != null) {
                return m63758p1(jsonParser, deserializationContext);
            }
            return this.f70416y != null ? m63756n1(jsonParser, deserializationContext) : m63673S0(jsonParser, deserializationContext);
        }
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63894z);
        }
        if (this.f70412u && (clsM63041P = deserializationContext.m63041P()) != null) {
            return m63760r1(jsonParser, deserializationContext, objMo63894z, clsM63041P);
        }
        while (jsonParser.mo62014i() == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                try {
                    objMo63894z = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, objMo63894z);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63894z, strMo62011h, deserializationContext);
                }
            } else {
                m63683b1(jsonParser, deserializationContext, objMo63894z, strMo62011h);
            }
            jsonParser.mo62019j1();
        }
        return objMo63894z;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo62000X0()) {
            return this.f70405n ? m63761s1(deserializationContext, m63752t1(jsonParser, deserializationContext, jsonParser.mo62019j1())) : m63761s1(deserializationContext, mo63635Q0(jsonParser, deserializationContext));
        }
        switch (jsonParser.mo62017j()) {
            case 2:
            case 5:
                return m63761s1(deserializationContext, mo63635Q0(jsonParser, deserializationContext));
            case 3:
                return mo63645p(jsonParser, deserializationContext);
            case 4:
            case 11:
            default:
                return deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
            case 6:
                return m63761s1(deserializationContext, m63674T0(jsonParser, deserializationContext));
            case 7:
                return m63761s1(deserializationContext, m63671P0(jsonParser, deserializationContext));
            case 8:
                return m63761s1(deserializationContext, m63669N0(jsonParser, deserializationContext));
            case 9:
            case 10:
                return m63761s1(deserializationContext, m63668M0(jsonParser, deserializationContext));
            case 12:
                return jsonParser.mo62040w();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        JavaType javaType = this.f70435C;
        Class clsHandledType = handledType();
        Class<?> cls = obj.getClass();
        return clsHandledType.isAssignableFrom(cls) ? deserializationContext.mo62987r(javaType, String.format("Deserialization of %s by passing existing Builder (%s) instance not supported", javaType, clsHandledType.getName())) : deserializationContext.mo62987r(javaType, String.format("Deserialization of %s by passing existing instance (of %s) not supported", javaType, cls.getName()));
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: e1 */
    public BeanDeserializerBase mo63636e1(BeanPropertyMap beanPropertyMap) {
        return new BuilderBasedDeserializer(this, beanPropertyMap);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: f1 */
    public BeanDeserializerBase mo63637f1(Set set, Set set2) {
        return new BuilderBasedDeserializer(this, set, set2);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: g1 */
    public BeanDeserializerBase mo63638g1(boolean z2) {
        return new BuilderBasedDeserializer(this, z2);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: h1 */
    public BeanDeserializerBase mo63639h1(ObjectIdReader objectIdReader) {
        return new BuilderBasedDeserializer(this, objectIdReader);
    }

    /* JADX INFO: renamed from: k1 */
    protected final Object m63753k1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        Class clsM63041P;
        if (this.f70407p != null) {
            m63684c1(deserializationContext, obj);
        }
        if (this.f70415x != null) {
            if (jsonParser.mo61993L0(JsonToken.START_OBJECT)) {
                jsonParser.mo62019j1();
            }
            TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
            tokenBufferM63090z.mo61902A1();
            return m63759q1(jsonParser, deserializationContext, obj, tokenBufferM63090z);
        }
        if (this.f70416y != null) {
            return m63757o1(jsonParser, deserializationContext, obj);
        }
        if (this.f70412u && (clsM63041P = deserializationContext.m63041P()) != null) {
            return m63760r1(jsonParser, deserializationContext, obj, clsM63041P);
        }
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                try {
                    obj = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, obj);
                } catch (Exception e3) {
                    m63685i1(e3, obj, strMo62011h, deserializationContext);
                }
            } else {
                m63683b1(jsonParser, deserializationContext, obj, strMo62011h);
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        return obj;
    }

    /* JADX INFO: renamed from: l1 */
    protected Object m63754l1(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JavaType javaType = this.f70435C;
        return deserializationContext.mo62987r(javaType, String.format("Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", javaType));
    }

    /* JADX INFO: renamed from: m1 */
    protected Object m63755m1(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonGenerationException, JsonMappingException {
        PropertyBasedCreator propertyBasedCreator = this.f70403l;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, this.f70417z);
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61902A1();
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
            if (!propertyValueBufferM64004e.m64019k(strMo62011h) || settableBeanPropertyM64003d != null) {
                if (settableBeanPropertyM64003d == null) {
                    SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                    if (settableBeanPropertyM63917o != null) {
                        propertyValueBufferM64004e.m64013e(settableBeanPropertyM63917o, settableBeanPropertyM63917o.m63847m(jsonParser, deserializationContext));
                    } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                        m63679Y0(jsonParser, deserializationContext, handledType(), strMo62011h);
                    } else {
                        tokenBufferM63090z.mo61903B0(strMo62011h);
                        tokenBufferM63090z.m65669t2(jsonParser);
                        SettableAnyProperty settableAnyProperty = this.f70408q;
                        if (settableAnyProperty != null) {
                            propertyValueBufferM64004e.m64011c(settableAnyProperty, strMo62011h, settableAnyProperty.m63828b(jsonParser, deserializationContext));
                        }
                    }
                } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, settableBeanPropertyM64003d.m63847m(jsonParser, deserializationContext))) {
                    jsonParser.mo62019j1();
                    try {
                        Object objM64002a = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                        return objM64002a.getClass() != this.f70398g.m63133s() ? m63680Z0(jsonParser, deserializationContext, objM64002a, tokenBufferM63090z) : m63759q1(jsonParser, deserializationContext, objM64002a, tokenBufferM63090z);
                    } catch (Exception e3) {
                        m63685i1(e3, this.f70398g.m63133s(), strMo62011h, deserializationContext);
                    }
                } else {
                    continue;
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        tokenBufferM63090z.mo61968w0();
        try {
            return this.f70415x.m64032b(jsonParser, deserializationContext, propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e), tokenBufferM63090z);
        } catch (Exception e4) {
            return m63686j1(e4, deserializationContext);
        }
    }

    /* JADX INFO: renamed from: n1 */
    protected Object m63756n1(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return this.f70403l != null ? m63754l1(jsonParser, deserializationContext) : m63757o1(jsonParser, deserializationContext, this.f70400i.mo63894z(deserializationContext));
    }

    /* JADX INFO: renamed from: o1 */
    protected Object m63757o1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        ExternalTypeHandler externalTypeHandlerM63962i = this.f70416y.m63962i();
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                if (jsonTokenMo62019j1.m62070e()) {
                    externalTypeHandlerM63962i.m63961h(jsonParser, deserializationContext, strMo62011h, obj);
                }
                if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                    try {
                        obj = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, obj);
                    } catch (Exception e3) {
                        m63685i1(e3, obj, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
            } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                m63679Y0(jsonParser, deserializationContext, obj, strMo62011h);
            } else if (!externalTypeHandlerM63962i.m63960g(jsonParser, deserializationContext, strMo62011h, obj)) {
                SettableAnyProperty settableAnyProperty = this.f70408q;
                if (settableAnyProperty != null) {
                    try {
                        settableAnyProperty.m63829c(jsonParser, deserializationContext, obj, strMo62011h);
                    } catch (Exception e4) {
                        m63685i1(e4, obj, strMo62011h, deserializationContext);
                    }
                } else {
                    mo63689v0(jsonParser, deserializationContext, obj, strMo62011h);
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        return externalTypeHandlerM63962i.m63959f(jsonParser, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer
    /* JADX INFO: renamed from: p */
    protected Object mo63645p(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        JsonDeserializer jsonDeserializer = this.f70402k;
        if (jsonDeserializer != null || (jsonDeserializer = this.f70401j) != null) {
            Object objMo63893y = this.f70400i.mo63893y(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
            if (this.f70407p != null) {
                m63684c1(deserializationContext, objMo63893y);
            }
            return m63761s1(deserializationContext, objMo63893y);
        }
        CoercionAction coercionActionM64281u = m64281u(deserializationContext);
        boolean zM63081u0 = deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM63081u0 || coercionActionM64281u != CoercionAction.Fail) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 == jsonToken) {
                int i3 = C94891.f70436a[coercionActionM64281u.ordinal()];
                if (i3 != 1) {
                    return (i3 == 2 || i3 == 3) ? getNullValue(deserializationContext) : deserializationContext.m63068i0(m64278s0(deserializationContext), JsonToken.START_ARRAY, jsonParser, null, new Object[0]);
                }
                return getEmptyValue(deserializationContext);
            }
            if (zM63081u0) {
                Object objDeserialize = deserialize(jsonParser, deserializationContext);
                if (jsonParser.mo62019j1() != jsonToken) {
                    m64280t0(jsonParser, deserializationContext);
                }
                return objDeserialize;
            }
        }
        return deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
    }

    /* JADX INFO: renamed from: p1 */
    protected Object m63758p1(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonGenerationException, JsonMappingException {
        JsonDeserializer jsonDeserializer = this.f70401j;
        if (jsonDeserializer != null) {
            return this.f70400i.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        }
        if (this.f70403l != null) {
            return m63755m1(jsonParser, deserializationContext);
        }
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61902A1();
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63894z);
        }
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        while (jsonParser.mo62014i() == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                    try {
                        objMo63894z = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, objMo63894z);
                    } catch (Exception e3) {
                        m63685i1(e3, objMo63894z, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
            } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                m63679Y0(jsonParser, deserializationContext, objMo63894z, strMo62011h);
            } else {
                tokenBufferM63090z.mo61903B0(strMo62011h);
                tokenBufferM63090z.m65669t2(jsonParser);
                SettableAnyProperty settableAnyProperty = this.f70408q;
                if (settableAnyProperty != null) {
                    try {
                        settableAnyProperty.m63829c(jsonParser, deserializationContext, objMo63894z, strMo62011h);
                    } catch (Exception e4) {
                        m63685i1(e4, objMo63894z, strMo62011h, deserializationContext);
                    }
                }
            }
            jsonParser.mo62019j1();
        }
        tokenBufferM63090z.mo61968w0();
        return this.f70415x.m64032b(jsonParser, deserializationContext, objMo63894z, tokenBufferM63090z);
    }

    /* JADX INFO: renamed from: q1 */
    protected Object m63759q1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            jsonParser.mo62019j1();
            if (settableBeanPropertyM63917o != null) {
                if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                    try {
                        obj = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, obj);
                    } catch (Exception e3) {
                        m63685i1(e3, obj, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
            } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                m63679Y0(jsonParser, deserializationContext, obj, strMo62011h);
            } else {
                tokenBuffer.mo61903B0(strMo62011h);
                tokenBuffer.m65669t2(jsonParser);
                SettableAnyProperty settableAnyProperty = this.f70408q;
                if (settableAnyProperty != null) {
                    settableAnyProperty.m63829c(jsonParser, deserializationContext, obj, strMo62011h);
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        tokenBuffer.mo61968w0();
        return this.f70415x.m64032b(jsonParser, deserializationContext, obj, tokenBuffer);
    }

    /* JADX INFO: renamed from: r1 */
    protected final Object m63760r1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Class cls) throws JsonMappingException {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o == null) {
                m63683b1(jsonParser, deserializationContext, obj, strMo62011h);
            } else if (settableBeanPropertyM63917o.mo63841K(cls)) {
                try {
                    obj = settableBeanPropertyM63917o.mo63776o(jsonParser, deserializationContext, obj);
                } catch (Exception e3) {
                    m63685i1(e3, obj, strMo62011h, deserializationContext);
                }
            } else {
                jsonParser.mo61985B1();
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        return obj;
    }

    /* JADX INFO: renamed from: s1 */
    protected Object m63761s1(DeserializationContext deserializationContext, Object obj) {
        AnnotatedMethod annotatedMethod = this.f70434B;
        if (annotatedMethod == null) {
            return obj;
        }
        try {
            return annotatedMethod.mo64451n().invoke(obj, null);
        } catch (Exception e3) {
            return m63686j1(e3, deserializationContext);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer) {
        return new BuilderBasedDeserializer(this, nameTransformer);
    }
}
