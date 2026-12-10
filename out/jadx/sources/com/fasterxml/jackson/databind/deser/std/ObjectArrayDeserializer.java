package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import java.lang.reflect.Array;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
@JacksonStdImpl
public class ObjectArrayDeserializer extends ContainerDeserializerBase<Object[]> implements ContextualDeserializer {

    /* JADX INFO: renamed from: k */
    protected final boolean f70697k;

    /* JADX INFO: renamed from: l */
    protected final Class f70698l;

    /* JADX INFO: renamed from: m */
    protected JsonDeserializer f70699m;

    /* JADX INFO: renamed from: n */
    protected final TypeDeserializer f70700n;

    /* JADX INFO: renamed from: o */
    protected final Object[] f70701o;

    public ObjectArrayDeserializer(JavaType javaType, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer) {
        super(javaType, (NullValueProvider) null, (Boolean) null);
        ArrayType arrayType = (ArrayType) javaType;
        Class clsM63133s = arrayType.mo63127m().m63133s();
        this.f70698l = clsM63133s;
        this.f70697k = clsM63133s == Object.class;
        this.f70699m = jsonDeserializer;
        this.f70700n = typeDeserializer;
        this.f70701o = arrayType.m65333f0();
    }

    protected ObjectArrayDeserializer(ObjectArrayDeserializer objectArrayDeserializer, JsonDeserializer jsonDeserializer, TypeDeserializer typeDeserializer, NullValueProvider nullValueProvider, Boolean bool) {
        super(objectArrayDeserializer, nullValueProvider, bool);
        this.f70698l = objectArrayDeserializer.f70698l;
        this.f70697k = objectArrayDeserializer.f70697k;
        this.f70701o = objectArrayDeserializer.f70701o;
        this.f70699m = jsonDeserializer;
        this.f70700n = typeDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public Object[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        Object objDeserialize;
        int i3;
        if (!jsonParser.mo61999W0()) {
            return m64178E0(jsonParser, deserializationContext);
        }
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        Object[] objArrM65614i = objectBufferM63087x0.m65614i();
        TypeDeserializer typeDeserializer = this.f70700n;
        int i4 = 0;
        while (true) {
            try {
                JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                    break;
                }
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        objDeserialize = typeDeserializer == null ? this.f70699m.deserialize(jsonParser, deserializationContext) : this.f70699m.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                    } else if (!this.f70611i) {
                        objDeserialize = this.f70610h.getNullValue(deserializationContext);
                    }
                    objArrM65614i[i4] = objDeserialize;
                    i4 = i3;
                } catch (Exception e3) {
                    e = e3;
                    i4 = i3;
                    throw JsonMappingException.m63148t(e, objArrM65614i, objectBufferM63087x0.m65609d() + i4);
                }
                if (i4 >= objArrM65614i.length) {
                    objArrM65614i = objectBufferM63087x0.m65608c(objArrM65614i);
                    i4 = 0;
                }
                i3 = i4 + 1;
            } catch (Exception e4) {
                e = e4;
            }
        }
        Object[] objArrM65611f = this.f70697k ? objectBufferM63087x0.m65611f(objArrM65614i, i4) : objectBufferM63087x0.m65612g(objArrM65614i, i4, this.f70698l);
        deserializationContext.m63046R0(objectBufferM63087x0);
        return objArrM65611f;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public Object[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object[] objArr) throws JsonMappingException {
        Object objDeserialize;
        int i3;
        if (!jsonParser.mo61999W0()) {
            Object[] objArrM64178E0 = m64178E0(jsonParser, deserializationContext);
            if (objArrM64178E0 == null) {
                return objArr;
            }
            int length = objArr.length;
            Object[] objArr2 = new Object[objArrM64178E0.length + length];
            System.arraycopy(objArr, 0, objArr2, 0, length);
            System.arraycopy(objArrM64178E0, 0, objArr2, length, objArrM64178E0.length);
            return objArr2;
        }
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        int length2 = objArr.length;
        Object[] objArrM65615j = objectBufferM63087x0.m65615j(objArr, length2);
        TypeDeserializer typeDeserializer = this.f70700n;
        while (true) {
            try {
                JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                if (jsonTokenMo62019j1 == JsonToken.END_ARRAY) {
                    break;
                }
                try {
                    if (jsonTokenMo62019j1 != JsonToken.VALUE_NULL) {
                        objDeserialize = typeDeserializer == null ? this.f70699m.deserialize(jsonParser, deserializationContext) : this.f70699m.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
                    } else if (!this.f70611i) {
                        objDeserialize = this.f70610h.getNullValue(deserializationContext);
                    }
                    objArrM65615j[length2] = objDeserialize;
                    length2 = i3;
                } catch (Exception e3) {
                    e = e3;
                    length2 = i3;
                    throw JsonMappingException.m63148t(e, objArrM65615j, objectBufferM63087x0.m65609d() + length2);
                }
                if (length2 >= objArrM65615j.length) {
                    objArrM65615j = objectBufferM63087x0.m65608c(objArrM65615j);
                    length2 = 0;
                }
                i3 = length2 + 1;
            } catch (Exception e4) {
                e = e4;
            }
        }
        Object[] objArrM65611f = this.f70697k ? objectBufferM63087x0.m65611f(objArrM65615j, length2) : objectBufferM63087x0.m65612g(objArrM65615j, length2, this.f70698l);
        deserializationContext.m63046R0(objectBufferM63087x0);
        return objArrM65611f;
    }

    /* JADX INFO: renamed from: C0 */
    protected Byte[] m64176C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        byte[] bArrMo62025m = jsonParser.mo62025m(deserializationContext.m63047S());
        Byte[] bArr = new Byte[bArrMo62025m.length];
        int length = bArrMo62025m.length;
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = Byte.valueOf(bArrMo62025m[i3]);
        }
        return bArr;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public Object[] deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return (Object[]) typeDeserializer.mo64783d(jsonParser, deserializationContext);
    }

    /* JADX INFO: renamed from: E0 */
    protected Object[] m64178E0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        Object objDeserialize;
        Boolean bool = this.f70612j;
        if (bool != Boolean.TRUE && (bool != null || !deserializationContext.m63081u0(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            if (jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
                return this.f70698l == Byte.class ? m64176C0(jsonParser, deserializationContext) : (Object[]) m64276r(jsonParser, deserializationContext);
            }
            return (Object[]) deserializationContext.m63067g0(this.f70609g, jsonParser);
        }
        if (!jsonParser.mo61993L0(JsonToken.VALUE_NULL)) {
            TypeDeserializer typeDeserializer = this.f70700n;
            objDeserialize = typeDeserializer == null ? this.f70699m.deserialize(jsonParser, deserializationContext) : this.f70699m.deserializeWithType(jsonParser, deserializationContext, typeDeserializer);
        } else {
            if (this.f70611i) {
                return this.f70701o;
            }
            objDeserialize = this.f70610h.getNullValue(deserializationContext);
        }
        Object[] objArr = this.f70697k ? new Object[1] : (Object[]) Array.newInstance((Class<?>) this.f70698l, 1);
        objArr[0] = objDeserialize;
        return objArr;
    }

    /* JADX INFO: renamed from: F0 */
    public ObjectArrayDeserializer m64179F0(TypeDeserializer typeDeserializer, JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider, Boolean bool) {
        return (Objects.equals(bool, this.f70612j) && nullValueProvider == this.f70610h && jsonDeserializer == this.f70699m && typeDeserializer == this.f70700n) ? this : new ObjectArrayDeserializer(this, jsonDeserializer, typeDeserializer, nullValueProvider, bool);
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JsonDeserializer jsonDeserializer = this.f70699m;
        Boolean boolM64271n0 = m64271n0(deserializationContext, beanProperty, this.f70609g.m63133s(), JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        JsonDeserializer jsonDeserializerM64267l0 = m64267l0(deserializationContext, beanProperty, jsonDeserializer);
        JavaType javaTypeMo63127m = this.f70609g.mo63127m();
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializerM64267l0 == null ? deserializationContext.m63029J(javaTypeMo63127m, beanProperty) : deserializationContext.m63066f0(jsonDeserializerM64267l0, beanProperty, javaTypeMo63127m);
        TypeDeserializer typeDeserializerMo64786g = this.f70700n;
        if (typeDeserializerMo64786g != null) {
            typeDeserializerMo64786g = typeDeserializerMo64786g.mo64786g(beanProperty);
        }
        return m64179F0(typeDeserializerMo64786g, jsonDeserializerM63029J, m64264j0(deserializationContext, beanProperty, jsonDeserializerM63029J), boolM64271n0);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return this.f70701o;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return this.f70699m == null && this.f70700n == null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Array;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    /* JADX INFO: renamed from: y0 */
    public JsonDeserializer mo64072y0() {
        return this.f70699m;
    }
}
