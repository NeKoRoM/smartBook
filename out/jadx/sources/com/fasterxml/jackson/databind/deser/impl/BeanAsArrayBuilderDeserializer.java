package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public class BeanAsArrayBuilderDeserializer extends BeanDeserializerBase {

    /* JADX INFO: renamed from: B */
    protected final BeanDeserializerBase f70482B;

    /* JADX INFO: renamed from: C */
    protected final SettableBeanProperty[] f70483C;

    /* JADX INFO: renamed from: D */
    protected final AnnotatedMethod f70484D;

    /* JADX INFO: renamed from: E */
    protected final JavaType f70485E;

    public BeanAsArrayBuilderDeserializer(BeanDeserializerBase beanDeserializerBase, JavaType javaType, SettableBeanProperty[] settableBeanPropertyArr, AnnotatedMethod annotatedMethod) {
        super(beanDeserializerBase);
        this.f70482B = beanDeserializerBase;
        this.f70485E = javaType;
        this.f70483C = settableBeanPropertyArr;
        this.f70484D = annotatedMethod;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: A0 */
    protected final Object mo63633A0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        PropertyBasedCreator propertyBasedCreator = this.f70403l;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, this.f70417z);
        SettableBeanProperty[] settableBeanPropertyArr = this.f70483C;
        int length = settableBeanPropertyArr.length;
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        Object objMo63776o = null;
        int i3 = 0;
        while (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
            SettableBeanProperty settableBeanProperty = i3 < length ? settableBeanPropertyArr[i3] : null;
            if (settableBeanProperty == null) {
                jsonParser.mo61985B1();
            } else if (clsM63041P != null && !settableBeanProperty.mo63841K(clsM63041P)) {
                jsonParser.mo61985B1();
            } else if (objMo63776o != null) {
                try {
                    objMo63776o = settableBeanProperty.mo63776o(jsonParser, deserializationContext, objMo63776o);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63776o, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                String name = settableBeanProperty.getName();
                SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(name);
                if (!propertyValueBufferM64004e.m64019k(name) || settableBeanPropertyM64003d != null) {
                    if (settableBeanPropertyM64003d == null) {
                        propertyValueBufferM64004e.m64013e(settableBeanProperty, settableBeanProperty.m63847m(jsonParser, deserializationContext));
                    } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, settableBeanPropertyM64003d.m63847m(jsonParser, deserializationContext))) {
                        try {
                            objMo63776o = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                            if (objMo63776o.getClass() != this.f70398g.m63133s()) {
                                JavaType javaType = this.f70398g;
                                return deserializationContext.mo62987r(javaType, String.format("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", ClassUtil.m65488G(javaType), objMo63776o.getClass().getName()));
                            }
                        } catch (Exception e4) {
                            m63685i1(e4, this.f70398g.m63133s(), name, deserializationContext);
                        }
                    } else {
                        continue;
                    }
                }
            }
            i3++;
        }
        if (objMo63776o != null) {
            return objMo63776o;
        }
        try {
            return propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
        } catch (Exception e5) {
            return m63686j1(e5, deserializationContext);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: L0 */
    protected BeanDeserializerBase mo63634L0() {
        return this;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: Q0 */
    public Object mo63635Q0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return m63898k1(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (!jsonParser.mo61999W0()) {
            return m63900m1(deserializationContext, m63898k1(jsonParser, deserializationContext));
        }
        if (!this.f70405n) {
            return m63900m1(deserializationContext, m63899l1(jsonParser, deserializationContext));
        }
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        SettableBeanProperty[] settableBeanPropertyArr = this.f70483C;
        int length = settableBeanPropertyArr.length;
        int i3 = 0;
        while (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
            if (i3 == length) {
                if (!this.f70411t && deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    deserializationContext.m63030J0(handledType(), "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                while (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
                    jsonParser.mo61985B1();
                }
                return m63900m1(deserializationContext, objMo63894z);
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i3];
            if (settableBeanProperty != null) {
                try {
                    objMo63894z = settableBeanProperty.mo63776o(jsonParser, deserializationContext, objMo63894z);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63894z, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                jsonParser.mo61985B1();
            }
            i3++;
        }
        return m63900m1(deserializationContext, objMo63894z);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        return this.f70482B.deserialize(jsonParser, deserializationContext, obj);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: e1 */
    public BeanDeserializerBase mo63636e1(BeanPropertyMap beanPropertyMap) {
        return new BeanAsArrayBuilderDeserializer(this.f70482B.mo63636e1(beanPropertyMap), this.f70485E, this.f70483C, this.f70484D);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: f1 */
    public BeanDeserializerBase mo63637f1(Set set, Set set2) {
        return new BeanAsArrayBuilderDeserializer(this.f70482B.mo63637f1(set, set2), this.f70485E, this.f70483C, this.f70484D);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: g1 */
    public BeanDeserializerBase mo63638g1(boolean z2) {
        return new BeanAsArrayBuilderDeserializer(this.f70482B.mo63638g1(z2), this.f70485E, this.f70483C, this.f70484D);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: h1 */
    public BeanDeserializerBase mo63639h1(ObjectIdReader objectIdReader) {
        return new BeanAsArrayBuilderDeserializer(this.f70482B.mo63639h1(objectIdReader), this.f70485E, this.f70483C, this.f70484D);
    }

    /* JADX INFO: renamed from: k1 */
    protected Object m63898k1(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return deserializationContext.m63068i0(m64278s0(deserializationContext), jsonParser.mo62014i(), jsonParser, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", this.f70398g.m63133s().getName(), jsonParser.mo62014i());
    }

    /* JADX INFO: renamed from: l1 */
    protected Object m63899l1(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (this.f70404m) {
            return m63673S0(jsonParser, deserializationContext);
        }
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63894z);
        }
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        SettableBeanProperty[] settableBeanPropertyArr = this.f70483C;
        int length = settableBeanPropertyArr.length;
        int i3 = 0;
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 == jsonToken) {
                return objMo63894z;
            }
            if (i3 == length) {
                if (!this.f70411t && deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    deserializationContext.m63042P0(this, jsonToken, "Unexpected JSON value(s); expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                while (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
                    jsonParser.mo61985B1();
                }
                return objMo63894z;
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i3];
            i3++;
            if (settableBeanProperty == null || !(clsM63041P == null || settableBeanProperty.mo63841K(clsM63041P))) {
                jsonParser.mo61985B1();
            } else {
                try {
                    settableBeanProperty.mo63776o(jsonParser, deserializationContext, objMo63894z);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63894z, settableBeanProperty.getName(), deserializationContext);
                }
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    protected final Object m63900m1(DeserializationContext deserializationContext, Object obj) {
        try {
            return this.f70484D.mo64451n().invoke(obj, null);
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
        return this.f70482B.unwrappingDeserializer(nameTransformer);
    }
}
