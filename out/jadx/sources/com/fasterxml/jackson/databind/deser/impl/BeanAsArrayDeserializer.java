package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class BeanAsArrayDeserializer extends BeanDeserializerBase {

    /* JADX INFO: renamed from: B */
    protected final BeanDeserializerBase f70486B;

    /* JADX INFO: renamed from: C */
    protected final SettableBeanProperty[] f70487C;

    public BeanAsArrayDeserializer(BeanDeserializerBase beanDeserializerBase, SettableBeanProperty[] settableBeanPropertyArr) {
        super(beanDeserializerBase);
        this.f70486B = beanDeserializerBase;
        this.f70487C = settableBeanPropertyArr;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: A0 */
    protected final Object mo63633A0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        PropertyBasedCreator propertyBasedCreator = this.f70403l;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, this.f70417z);
        SettableBeanProperty[] settableBeanPropertyArr = this.f70487C;
        int length = settableBeanPropertyArr.length;
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        Object objM64002a = null;
        int i3 = 0;
        while (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
            SettableBeanProperty settableBeanProperty = i3 < length ? settableBeanPropertyArr[i3] : null;
            if (settableBeanProperty == null) {
                jsonParser.mo61985B1();
            } else if (clsM63041P != null && !settableBeanProperty.mo63841K(clsM63041P)) {
                jsonParser.mo61985B1();
            } else if (objM64002a != null) {
                try {
                    settableBeanProperty.mo63775n(jsonParser, deserializationContext, objM64002a);
                } catch (Exception e3) {
                    m63685i1(e3, objM64002a, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                String name = settableBeanProperty.getName();
                SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(name);
                if (!propertyValueBufferM64004e.m64019k(name) || settableBeanPropertyM64003d != null) {
                    if (settableBeanPropertyM64003d == null) {
                        propertyValueBufferM64004e.m64013e(settableBeanProperty, settableBeanProperty.m63847m(jsonParser, deserializationContext));
                    } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, settableBeanPropertyM64003d.m63847m(jsonParser, deserializationContext))) {
                        try {
                            objM64002a = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                            jsonParser.mo62044x1(objM64002a);
                            if (objM64002a.getClass() != this.f70398g.m63133s()) {
                                JavaType javaType = this.f70398g;
                                deserializationContext.mo62987r(javaType, String.format("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", ClassUtil.m65488G(javaType), ClassUtil.m65547y(objM64002a)));
                            }
                        } catch (Exception e4) {
                            m63685i1(e4, this.f70398g.m63133s(), name, deserializationContext);
                        }
                    }
                }
            }
            i3++;
        }
        if (objM64002a != null) {
            return objM64002a;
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
        return m63901k1(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (!jsonParser.mo61999W0()) {
            return m63901k1(jsonParser, deserializationContext);
        }
        if (!this.f70405n) {
            return m63902l1(jsonParser, deserializationContext);
        }
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        jsonParser.mo62044x1(objMo63894z);
        SettableBeanProperty[] settableBeanPropertyArr = this.f70487C;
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
                    deserializationContext.m63042P0(this, jsonToken, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    jsonParser.mo61985B1();
                } while (jsonParser.mo62019j1() != JsonToken.END_ARRAY);
                return objMo63894z;
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i3];
            if (settableBeanProperty != null) {
                try {
                    settableBeanProperty.mo63775n(jsonParser, deserializationContext, objMo63894z);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63894z, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                jsonParser.mo61985B1();
            }
            i3++;
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        jsonParser.mo62044x1(obj);
        if (!jsonParser.mo61999W0()) {
            return m63901k1(jsonParser, deserializationContext);
        }
        if (this.f70407p != null) {
            m63684c1(deserializationContext, obj);
        }
        SettableBeanProperty[] settableBeanPropertyArr = this.f70487C;
        int length = settableBeanPropertyArr.length;
        int i3 = 0;
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 == jsonToken) {
                return obj;
            }
            if (i3 == length) {
                if (!this.f70411t && deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    deserializationContext.m63042P0(this, jsonToken, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    jsonParser.mo61985B1();
                } while (jsonParser.mo62019j1() != JsonToken.END_ARRAY);
                return obj;
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i3];
            if (settableBeanProperty != null) {
                try {
                    settableBeanProperty.mo63775n(jsonParser, deserializationContext, obj);
                } catch (Exception e3) {
                    m63685i1(e3, obj, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                jsonParser.mo61985B1();
            }
            i3++;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: e1 */
    public BeanDeserializerBase mo63636e1(BeanPropertyMap beanPropertyMap) {
        return new BeanAsArrayDeserializer(this.f70486B.mo63636e1(beanPropertyMap), this.f70487C);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: f1 */
    public BeanDeserializerBase mo63637f1(Set set, Set set2) {
        return new BeanAsArrayDeserializer(this.f70486B.mo63637f1(set, set2), this.f70487C);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: g1 */
    public BeanDeserializerBase mo63638g1(boolean z2) {
        return new BeanAsArrayDeserializer(this.f70486B.mo63638g1(z2), this.f70487C);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: h1 */
    public BeanDeserializerBase mo63639h1(ObjectIdReader objectIdReader) {
        return new BeanAsArrayDeserializer(this.f70486B.mo63639h1(objectIdReader), this.f70487C);
    }

    /* JADX INFO: renamed from: k1 */
    protected Object m63901k1(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return deserializationContext.m63068i0(m64278s0(deserializationContext), jsonParser.mo62014i(), jsonParser, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", ClassUtil.m65488G(this.f70398g), jsonParser.mo62014i());
    }

    /* JADX INFO: renamed from: l1 */
    protected Object m63902l1(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        if (this.f70404m) {
            return m63673S0(jsonParser, deserializationContext);
        }
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        jsonParser.mo62044x1(objMo63894z);
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63894z);
        }
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        SettableBeanProperty[] settableBeanPropertyArr = this.f70487C;
        int length = settableBeanPropertyArr.length;
        int i3 = 0;
        while (true) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 == jsonToken) {
                return objMo63894z;
            }
            if (i3 == length) {
                if (!this.f70411t) {
                    deserializationContext.m63042P0(this, jsonToken, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    jsonParser.mo61985B1();
                } while (jsonParser.mo62019j1() != JsonToken.END_ARRAY);
                return objMo63894z;
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i3];
            i3++;
            if (settableBeanProperty == null || !(clsM63041P == null || settableBeanProperty.mo63841K(clsM63041P))) {
                jsonParser.mo61985B1();
            } else {
                try {
                    settableBeanProperty.mo63775n(jsonParser, deserializationContext, objMo63894z);
                } catch (Exception e3) {
                    m63685i1(e3, objMo63894z, settableBeanProperty.getName(), deserializationContext);
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer) {
        return this.f70486B.unwrappingDeserializer(nameTransformer);
    }
}
