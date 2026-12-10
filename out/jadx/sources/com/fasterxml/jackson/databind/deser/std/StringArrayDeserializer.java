package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
@JacksonStdImpl
public final class StringArrayDeserializer extends StdDeserializer<String[]> implements ContextualDeserializer {

    /* JADX INFO: renamed from: k */
    private static final String[] f70751k = new String[0];

    /* JADX INFO: renamed from: l */
    public static final StringArrayDeserializer f70752l = new StringArrayDeserializer();

    /* JADX INFO: renamed from: g */
    protected JsonDeserializer f70753g;

    /* JADX INFO: renamed from: h */
    protected final NullValueProvider f70754h;

    /* JADX INFO: renamed from: i */
    protected final Boolean f70755i;

    /* JADX INFO: renamed from: j */
    protected final boolean f70756j;

    public StringArrayDeserializer() {
        this(null, null, null);
    }

    protected StringArrayDeserializer(JsonDeserializer jsonDeserializer, NullValueProvider nullValueProvider, Boolean bool) {
        super(String[].class);
        this.f70753g = jsonDeserializer;
        this.f70754h = nullValueProvider;
        this.f70755i = bool;
        this.f70756j = NullsConstantProvider.m63988b(nullValueProvider);
    }

    /* JADX INFO: renamed from: B0 */
    private final String[] m64321B0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        Boolean bool = this.f70755i;
        if (bool == Boolean.TRUE || (bool == null && deserializationContext.m63081u0(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return new String[]{jsonParser.mo61993L0(JsonToken.VALUE_NULL) ? (String) this.f70754h.getNullValue(deserializationContext) : m64252c0(jsonParser, deserializationContext)};
        }
        return jsonParser.mo61993L0(JsonToken.VALUE_STRING) ? (String[]) m64276r(jsonParser, deserializationContext) : (String[]) deserializationContext.m63069j0(this.f70716b, jsonParser);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public String[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, String[] strArr) throws JsonMappingException {
        if (!jsonParser.mo61999W0()) {
            String[] strArrM64321B0 = m64321B0(jsonParser, deserializationContext);
            if (strArrM64321B0 == null) {
                return strArr;
            }
            int length = strArr.length;
            String[] strArr2 = new String[strArrM64321B0.length + length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(strArrM64321B0, 0, strArr2, length, strArrM64321B0.length);
            return strArr2;
        }
        if (this.f70753g != null) {
            return m64323y0(jsonParser, deserializationContext, strArr);
        }
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        int length2 = strArr.length;
        Object[] objArrM65615j = objectBufferM63087x0.m65615j(strArr, length2);
        while (true) {
            try {
                String strMo62016i1 = jsonParser.mo62016i1();
                if (strMo62016i1 == null) {
                    JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
                    if (jsonTokenMo62014i == JsonToken.END_ARRAY) {
                        String[] strArr3 = (String[]) objectBufferM63087x0.m65612g(objArrM65615j, length2, String.class);
                        deserializationContext.m63046R0(objectBufferM63087x0);
                        return strArr3;
                    }
                    if (jsonTokenMo62014i != JsonToken.VALUE_NULL) {
                        strMo62016i1 = m64252c0(jsonParser, deserializationContext);
                    } else {
                        if (this.f70756j) {
                            return f70751k;
                        }
                        strMo62016i1 = (String) this.f70754h.getNullValue(deserializationContext);
                    }
                    throw JsonMappingException.m63148t(e, objArrM65615j, objectBufferM63087x0.m65609d() + length2);
                }
                if (length2 >= objArrM65615j.length) {
                    objArrM65615j = objectBufferM63087x0.m65608c(objArrM65615j);
                    length2 = 0;
                }
                int i3 = length2 + 1;
                try {
                    objArrM65615j[length2] = strMo62016i1;
                    length2 = i3;
                } catch (Exception e3) {
                    e = e3;
                    length2 = i3;
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        JsonDeserializer jsonDeserializerM64267l0 = m64267l0(deserializationContext, beanProperty, this.f70753g);
        JavaType javaTypeM63017D = deserializationContext.m63017D(String.class);
        JsonDeserializer jsonDeserializerM63029J = jsonDeserializerM64267l0 == null ? deserializationContext.m63029J(javaTypeM63017D, beanProperty) : deserializationContext.m63066f0(jsonDeserializerM64267l0, beanProperty, javaTypeM63017D);
        Boolean boolM64271n0 = m64271n0(deserializationContext, beanProperty, String[].class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        NullValueProvider nullValueProviderM64264j0 = m64264j0(deserializationContext, beanProperty, jsonDeserializerM63029J);
        if (jsonDeserializerM63029J != null && m64285w0(jsonDeserializerM63029J)) {
            jsonDeserializerM63029J = null;
        }
        return (this.f70753g == jsonDeserializerM63029J && Objects.equals(this.f70755i, boolM64271n0) && this.f70754h == nullValueProviderM64264j0) ? this : new StringArrayDeserializer(jsonDeserializerM63029J, nullValueProviderM64264j0, boolM64271n0);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64783d(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return f70751k;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Array;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: y0 */
    protected final String[] m64323y0(JsonParser jsonParser, DeserializationContext deserializationContext, String[] strArr) throws JsonMappingException {
        int length;
        Object[] objArrM65615j;
        String str;
        int i3;
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        if (strArr == null) {
            objArrM65615j = objectBufferM63087x0.m65614i();
            length = 0;
        } else {
            length = strArr.length;
            objArrM65615j = objectBufferM63087x0.m65615j(strArr, length);
        }
        JsonDeserializer jsonDeserializer = this.f70753g;
        while (true) {
            try {
                try {
                    if (jsonParser.mo62016i1() == null) {
                        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
                        if (jsonTokenMo62014i == JsonToken.END_ARRAY) {
                            String[] strArr2 = (String[]) objectBufferM63087x0.m65612g(objArrM65615j, length, String.class);
                            deserializationContext.m63046R0(objectBufferM63087x0);
                            return strArr2;
                        }
                        if (jsonTokenMo62014i != JsonToken.VALUE_NULL) {
                            str = (String) jsonDeserializer.deserialize(jsonParser, deserializationContext);
                        } else if (!this.f70756j) {
                            str = (String) this.f70754h.getNullValue(deserializationContext);
                        }
                    } else {
                        str = (String) jsonDeserializer.deserialize(jsonParser, deserializationContext);
                    }
                    objArrM65615j[length] = str;
                    length = i3;
                } catch (Exception e3) {
                    e = e3;
                    length = i3;
                    throw JsonMappingException.m63148t(e, String.class, length);
                }
                if (length >= objArrM65615j.length) {
                    objArrM65615j = objectBufferM63087x0.m65608c(objArrM65615j);
                    length = 0;
                }
                i3 = length + 1;
            } catch (Exception e4) {
                e = e4;
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public String[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        int i3;
        if (!jsonParser.mo61999W0()) {
            return m64321B0(jsonParser, deserializationContext);
        }
        if (this.f70753g != null) {
            return m64323y0(jsonParser, deserializationContext, null);
        }
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        Object[] objArrM65614i = objectBufferM63087x0.m65614i();
        int i4 = 0;
        while (true) {
            try {
                String strMo62016i1 = jsonParser.mo62016i1();
                try {
                    if (strMo62016i1 == null) {
                        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
                        if (jsonTokenMo62014i == JsonToken.END_ARRAY) {
                            String[] strArr = (String[]) objectBufferM63087x0.m65612g(objArrM65614i, i4, String.class);
                            deserializationContext.m63046R0(objectBufferM63087x0);
                            return strArr;
                        }
                        if (jsonTokenMo62014i != JsonToken.VALUE_NULL) {
                            strMo62016i1 = m64252c0(jsonParser, deserializationContext);
                        } else if (!this.f70756j) {
                            strMo62016i1 = (String) this.f70754h.getNullValue(deserializationContext);
                        }
                    }
                    objArrM65614i[i4] = strMo62016i1;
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
    }
}
