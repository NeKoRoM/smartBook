package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@JacksonStdImpl
public class UntypedObjectDeserializer extends StdDeserializer<Object> implements ResolvableDeserializer, ContextualDeserializer {

    /* JADX INFO: renamed from: n */
    protected static final Object[] f70762n = new Object[0];

    /* JADX INFO: renamed from: g */
    protected JsonDeserializer f70763g;

    /* JADX INFO: renamed from: h */
    protected JsonDeserializer f70764h;

    /* JADX INFO: renamed from: i */
    protected JsonDeserializer f70765i;

    /* JADX INFO: renamed from: j */
    protected JsonDeserializer f70766j;

    /* JADX INFO: renamed from: k */
    protected JavaType f70767k;

    /* JADX INFO: renamed from: l */
    protected JavaType f70768l;

    /* JADX INFO: renamed from: m */
    protected final boolean f70769m;

    /* JADX INFO: loaded from: classes10.dex */
    @JacksonStdImpl
    public static class Vanilla extends StdDeserializer<Object> {

        /* JADX INFO: renamed from: h */
        public static final Vanilla f70770h = new Vanilla();

        /* JADX INFO: renamed from: g */
        protected final boolean f70771g;

        public Vanilla() {
            this(false);
        }

        protected Vanilla(boolean z2) {
            super(Object.class);
            this.f70771g = z2;
        }

        /* JADX INFO: renamed from: A0 */
        private Object m64352A0(JsonParser jsonParser, DeserializationContext deserializationContext, int i3) throws JsonParseException {
            switch (jsonParser.mo62017j()) {
                case 1:
                    if (jsonParser.mo62019j1() == JsonToken.END_OBJECT) {
                        return new LinkedHashMap(2);
                    }
                    break;
                case 2:
                    return new LinkedHashMap(2);
                case 3:
                    if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
                        return deserializationContext.m63081u0(DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY) ? UntypedObjectDeserializer.f70762n : new ArrayList(2);
                    }
                    if (i3 <= 1000) {
                        return deserializationContext.m63081u0(DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY) ? m64356D0(jsonParser, deserializationContext, i3) : m64355C0(jsonParser, deserializationContext, i3);
                    }
                    throw new JsonParseException(jsonParser, "JSON is too deeply nested.");
                case 4:
                default:
                    return deserializationContext.m63069j0(Object.class, jsonParser);
                case 5:
                    break;
                case 6:
                    return jsonParser.mo62018j0();
                case 7:
                    return deserializationContext.m63077r0(StdDeserializer.f70714d) ? m64270n(jsonParser, deserializationContext) : jsonParser.mo61998W();
                case 8:
                    return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) ? jsonParser.mo62038u() : jsonParser.mo61998W();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return jsonParser.mo62040w();
            }
            if (i3 <= 1000) {
                return m64357E0(jsonParser, deserializationContext, i3);
            }
            throw new JsonParseException(jsonParser, "JSON is too deeply nested.");
        }

        /* JADX INFO: renamed from: B0 */
        public static Vanilla m64353B0(boolean z2) {
            return z2 ? new Vanilla(true) : f70770h;
        }

        /* JADX INFO: renamed from: z0 */
        private void m64354z0(Map map, String str, Object obj, Object obj2) {
            if (obj instanceof List) {
                ((List) obj).add(obj2);
                map.put(str, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj);
                arrayList.add(obj2);
                map.put(str, arrayList);
            }
        }

        /* JADX INFO: renamed from: C0 */
        protected Object m64355C0(JsonParser jsonParser, DeserializationContext deserializationContext, int i3) throws JsonParseException {
            int i4 = i3 + 1;
            Object objM64352A0 = m64352A0(jsonParser, deserializationContext, i4);
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            int i5 = 2;
            if (jsonTokenMo62019j1 == jsonToken) {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(objM64352A0);
                return arrayList;
            }
            Object objM64352A1 = m64352A0(jsonParser, deserializationContext, i4);
            if (jsonParser.mo62019j1() == jsonToken) {
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(objM64352A0);
                arrayList2.add(objM64352A1);
                return arrayList2;
            }
            ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
            Object[] objArrM65614i = objectBufferM63087x0.m65614i();
            objArrM65614i[0] = objM64352A0;
            objArrM65614i[1] = objM64352A1;
            int i6 = 2;
            while (true) {
                Object objM64352A2 = m64352A0(jsonParser, deserializationContext, i4);
                i5++;
                if (i6 >= objArrM65614i.length) {
                    objArrM65614i = objectBufferM63087x0.m65608c(objArrM65614i);
                    i6 = 0;
                }
                int i7 = i6 + 1;
                objArrM65614i[i6] = objM64352A2;
                if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
                    ArrayList arrayList3 = new ArrayList(i5);
                    objectBufferM63087x0.m65610e(objArrM65614i, i7, arrayList3);
                    return arrayList3;
                }
                i6 = i7;
            }
        }

        /* JADX INFO: renamed from: D0 */
        protected Object[] m64356D0(JsonParser jsonParser, DeserializationContext deserializationContext, int i3) throws JsonParseException {
            int i4 = i3 + 1;
            ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
            Object[] objArrM65614i = objectBufferM63087x0.m65614i();
            int i5 = 0;
            while (true) {
                Object objM64352A0 = m64352A0(jsonParser, deserializationContext, i4);
                if (i5 >= objArrM65614i.length) {
                    objArrM65614i = objectBufferM63087x0.m65608c(objArrM65614i);
                    i5 = 0;
                }
                int i6 = i5 + 1;
                objArrM65614i[i5] = objM64352A0;
                if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
                    return objectBufferM63087x0.m65611f(objArrM65614i, i6);
                }
                i5 = i6;
            }
        }

        /* JADX INFO: renamed from: E0 */
        protected Object m64357E0(JsonParser jsonParser, DeserializationContext deserializationContext, int i3) throws JsonParseException {
            int i4 = i3 + 1;
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            Object objM64352A0 = m64352A0(jsonParser, deserializationContext, i4);
            String strMo62013h1 = jsonParser.mo62013h1();
            if (strMo62013h1 == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(2);
                linkedHashMap.put(strMo62011h, objM64352A0);
                return linkedHashMap;
            }
            jsonParser.mo62019j1();
            Object objM64352A1 = m64352A0(jsonParser, deserializationContext, i4);
            String strMo62013h2 = jsonParser.mo62013h1();
            if (strMo62013h2 == null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
                linkedHashMap2.put(strMo62011h, objM64352A0);
                return linkedHashMap2.put(strMo62013h1, objM64352A1) != null ? m64358y0(jsonParser, deserializationContext, linkedHashMap2, strMo62011h, objM64352A0, objM64352A1, strMo62013h2) : linkedHashMap2;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(strMo62011h, objM64352A0);
            if (linkedHashMap3.put(strMo62013h1, objM64352A1) != null) {
                return m64358y0(jsonParser, deserializationContext, linkedHashMap3, strMo62011h, objM64352A0, objM64352A1, strMo62013h2);
            }
            String strMo62013h3 = strMo62013h2;
            do {
                jsonParser.mo62019j1();
                Object objM64352A2 = m64352A0(jsonParser, deserializationContext, i4);
                Object objPut = linkedHashMap3.put(strMo62013h3, objM64352A2);
                if (objPut != null) {
                    return m64358y0(jsonParser, deserializationContext, linkedHashMap3, strMo62013h3, objPut, objM64352A2, jsonParser.mo62013h1());
                }
                strMo62013h3 = jsonParser.mo62013h1();
            } while (strMo62013h3 != null);
            return linkedHashMap3;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
            return m64352A0(jsonParser, deserializationContext, 0);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
            if (this.f70771g) {
                return deserialize(jsonParser, deserializationContext);
            }
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j != 1) {
                if (iMo62017j != 2) {
                    if (iMo62017j == 3) {
                        if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
                            return obj;
                        }
                        if (obj instanceof Collection) {
                            Collection collection = (Collection) obj;
                            do {
                                collection.add(deserialize(jsonParser, deserializationContext));
                            } while (jsonParser.mo62019j1() != JsonToken.END_ARRAY);
                        }
                        return deserialize(jsonParser, deserializationContext);
                    }
                    if (iMo62017j != 4) {
                        if (iMo62017j == 5) {
                        }
                        return deserialize(jsonParser, deserializationContext);
                    }
                }
                return obj;
            }
            if (jsonParser.mo62019j1() == JsonToken.END_OBJECT) {
                return obj;
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                String strMo62011h = jsonParser.mo62011h();
                do {
                    jsonParser.mo62019j1();
                    Object obj2 = map.get(strMo62011h);
                    Object objDeserialize = obj2 != null ? deserialize(jsonParser, deserializationContext, obj2) : deserialize(jsonParser, deserializationContext);
                    if (objDeserialize != obj2) {
                        map.put(strMo62011h, objDeserialize);
                    }
                    strMo62011h = jsonParser.mo62013h1();
                } while (strMo62011h != null);
                return obj;
            }
            return deserialize(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
            int iMo62017j = jsonParser.mo62017j();
            if (iMo62017j != 1 && iMo62017j != 3) {
                switch (iMo62017j) {
                    case 5:
                        break;
                    case 6:
                        return jsonParser.mo62018j0();
                    case 7:
                        return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS) ? jsonParser.mo62020k() : jsonParser.mo61998W();
                    case 8:
                        return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) ? jsonParser.mo62038u() : jsonParser.mo61998W();
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    case 12:
                        return jsonParser.mo62040w();
                    default:
                        return deserializationContext.m63069j0(Object.class, jsonParser);
                }
            }
            return typeDeserializer.mo64782c(jsonParser, deserializationContext);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public LogicalType logicalType() {
            return LogicalType.Untyped;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
            if (this.f70771g) {
                return Boolean.FALSE;
            }
            return null;
        }

        /* JADX INFO: renamed from: y0 */
        protected Object m64358y0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map, String str, Object obj, Object obj2, String str2) {
            boolean zM63079t0 = deserializationContext.m63079t0(StreamReadCapability.DUPLICATE_PROPERTIES);
            if (zM63079t0) {
                m64354z0(map, str, obj, obj2);
            }
            while (str2 != null) {
                jsonParser.mo62019j1();
                Object objDeserialize = deserialize(jsonParser, deserializationContext);
                Object objPut = map.put(str2, objDeserialize);
                if (objPut != null && zM63079t0) {
                    m64354z0(map, str2, objPut, objDeserialize);
                }
                str2 = jsonParser.mo62013h1();
            }
            return map;
        }
    }

    public UntypedObjectDeserializer(JavaType javaType, JavaType javaType2) {
        super(Object.class);
        this.f70767k = javaType;
        this.f70768l = javaType2;
        this.f70769m = false;
    }

    protected UntypedObjectDeserializer(UntypedObjectDeserializer untypedObjectDeserializer, boolean z2) {
        super(Object.class);
        this.f70763g = untypedObjectDeserializer.f70763g;
        this.f70764h = untypedObjectDeserializer.f70764h;
        this.f70765i = untypedObjectDeserializer.f70765i;
        this.f70766j = untypedObjectDeserializer.f70766j;
        this.f70767k = untypedObjectDeserializer.f70767k;
        this.f70768l = untypedObjectDeserializer.f70768l;
        this.f70769m = z2;
    }

    /* JADX INFO: renamed from: B0 */
    private void m64343B0(Map map, String str, Object obj, Object obj2) {
        if (obj instanceof List) {
            ((List) obj).add(obj2);
            map.put(str, obj);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(obj2);
            map.put(str, arrayList);
        }
    }

    /* JADX INFO: renamed from: A0 */
    protected Object m64344A0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map, String str, Object obj, Object obj2, String str2) {
        boolean zM63079t0 = deserializationContext.m63079t0(StreamReadCapability.DUPLICATE_PROPERTIES);
        if (zM63079t0) {
            m64343B0(map, str, obj, obj2);
        }
        while (str2 != null) {
            jsonParser.mo62019j1();
            Object objDeserialize = deserialize(jsonParser, deserializationContext);
            Object objPut = map.put(str2, objDeserialize);
            if (objPut != null && zM63079t0) {
                m64343B0(map, str, objPut, objDeserialize);
            }
            str2 = jsonParser.mo62013h1();
        }
        return map;
    }

    /* JADX INFO: renamed from: C0 */
    protected Object m64345C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
        JsonToken jsonToken = JsonToken.END_ARRAY;
        int i3 = 2;
        if (jsonTokenMo62019j1 == jsonToken) {
            return new ArrayList(2);
        }
        Object objDeserialize = deserialize(jsonParser, deserializationContext);
        if (jsonParser.mo62019j1() == jsonToken) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(objDeserialize);
            return arrayList;
        }
        Object objDeserialize2 = deserialize(jsonParser, deserializationContext);
        if (jsonParser.mo62019j1() == jsonToken) {
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(objDeserialize);
            arrayList2.add(objDeserialize2);
            return arrayList2;
        }
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        Object[] objArrM65614i = objectBufferM63087x0.m65614i();
        objArrM65614i[0] = objDeserialize;
        objArrM65614i[1] = objDeserialize2;
        int i4 = 2;
        while (true) {
            Object objDeserialize3 = deserialize(jsonParser, deserializationContext);
            i3++;
            if (i4 >= objArrM65614i.length) {
                objArrM65614i = objectBufferM63087x0.m65608c(objArrM65614i);
                i4 = 0;
            }
            int i5 = i4 + 1;
            objArrM65614i[i4] = objDeserialize3;
            if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
                ArrayList arrayList3 = new ArrayList(i3);
                objectBufferM63087x0.m65610e(objArrM65614i, i5, arrayList3);
                return arrayList3;
            }
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: D0 */
    protected Object m64346D0(JsonParser jsonParser, DeserializationContext deserializationContext, Collection collection) {
        while (jsonParser.mo62019j1() != JsonToken.END_ARRAY) {
            collection.add(deserialize(jsonParser, deserializationContext));
        }
        return collection;
    }

    /* JADX INFO: renamed from: E0 */
    protected Object[] m64347E0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
            return f70762n;
        }
        ObjectBuffer objectBufferM63087x0 = deserializationContext.m63087x0();
        Object[] objArrM65614i = objectBufferM63087x0.m65614i();
        int i3 = 0;
        while (true) {
            Object objDeserialize = deserialize(jsonParser, deserializationContext);
            if (i3 >= objArrM65614i.length) {
                objArrM65614i = objectBufferM63087x0.m65608c(objArrM65614i);
                i3 = 0;
            }
            int i4 = i3 + 1;
            objArrM65614i[i3] = objDeserialize;
            if (jsonParser.mo62019j1() == JsonToken.END_ARRAY) {
                return objectBufferM63087x0.m65611f(objArrM65614i, i4);
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: F0 */
    protected Object m64348F0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        String strMo62011h;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            strMo62011h = jsonParser.mo62013h1();
        } else if (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            strMo62011h = jsonParser.mo62011h();
        } else {
            if (jsonTokenMo62014i != JsonToken.END_OBJECT) {
                return deserializationContext.m63069j0(handledType(), jsonParser);
            }
            strMo62011h = null;
        }
        String str = strMo62011h;
        if (str == null) {
            return new LinkedHashMap(2);
        }
        jsonParser.mo62019j1();
        Object objDeserialize = deserialize(jsonParser, deserializationContext);
        String strMo62013h1 = jsonParser.mo62013h1();
        if (strMo62013h1 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(2);
            linkedHashMap.put(str, objDeserialize);
            return linkedHashMap;
        }
        jsonParser.mo62019j1();
        Object objDeserialize2 = deserialize(jsonParser, deserializationContext);
        String strMo62013h2 = jsonParser.mo62013h1();
        if (strMo62013h2 == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
            linkedHashMap2.put(str, objDeserialize);
            return linkedHashMap2.put(strMo62013h1, objDeserialize2) != null ? m64344A0(jsonParser, deserializationContext, linkedHashMap2, str, objDeserialize, objDeserialize2, strMo62013h2) : linkedHashMap2;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(str, objDeserialize);
        if (linkedHashMap3.put(strMo62013h1, objDeserialize2) != null) {
            return m64344A0(jsonParser, deserializationContext, linkedHashMap3, str, objDeserialize, objDeserialize2, strMo62013h2);
        }
        do {
            jsonParser.mo62019j1();
            Object objDeserialize3 = deserialize(jsonParser, deserializationContext);
            Object objPut = linkedHashMap3.put(strMo62013h2, objDeserialize3);
            if (objPut != null) {
                return m64344A0(jsonParser, deserializationContext, linkedHashMap3, strMo62013h2, objPut, objDeserialize3, jsonParser.mo62013h1());
            }
            strMo62013h2 = jsonParser.mo62013h1();
        } while (strMo62013h2 != null);
        return linkedHashMap3;
    }

    /* JADX INFO: renamed from: G0 */
    protected Object m64349G0(JsonParser jsonParser, DeserializationContext deserializationContext, Map map) {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        if (jsonTokenMo62014i == JsonToken.END_OBJECT) {
            return map;
        }
        String strMo62011h = jsonParser.mo62011h();
        do {
            jsonParser.mo62019j1();
            Object obj = map.get(strMo62011h);
            Object objDeserialize = obj != null ? deserialize(jsonParser, deserializationContext, obj) : deserialize(jsonParser, deserializationContext);
            if (objDeserialize != obj) {
                map.put(strMo62011h, objDeserialize);
            }
            strMo62011h = jsonParser.mo62013h1();
        } while (strMo62011h != null);
        return map;
    }

    @Override // com.fasterxml.jackson.databind.deser.ContextualDeserializer
    /* JADX INFO: renamed from: a */
    public JsonDeserializer mo63554a(DeserializationContext deserializationContext, BeanProperty beanProperty) {
        boolean z2 = beanProperty == null && Boolean.FALSE.equals(deserializationContext.mo62982m().m63530P(Object.class));
        if (this.f70765i == null && this.f70766j == null && this.f70763g == null && this.f70764h == null && getClass() == UntypedObjectDeserializer.class) {
            return Vanilla.m64353B0(z2);
        }
        return z2 != this.f70769m ? new UntypedObjectDeserializer(this, z2) : this;
    }

    @Override // com.fasterxml.jackson.databind.deser.ResolvableDeserializer
    /* JADX INFO: renamed from: b */
    public void mo63682b(DeserializationContext deserializationContext) {
        JavaType javaTypeM63017D = deserializationContext.m63017D(Object.class);
        JavaType javaTypeM63017D2 = deserializationContext.m63017D(String.class);
        TypeFactory typeFactoryMo62983n = deserializationContext.mo62983n();
        JavaType javaType = this.f70767k;
        if (javaType == null) {
            this.f70764h = m64350y0(m64351z0(deserializationContext, typeFactoryMo62983n.m65417A(List.class, javaTypeM63017D)));
        } else {
            this.f70764h = m64351z0(deserializationContext, javaType);
        }
        JavaType javaType2 = this.f70768l;
        if (javaType2 == null) {
            this.f70763g = m64350y0(m64351z0(deserializationContext, typeFactoryMo62983n.m65421E(Map.class, javaTypeM63017D2, javaTypeM63017D)));
        } else {
            this.f70763g = m64351z0(deserializationContext, javaType2);
        }
        this.f70765i = m64350y0(m64351z0(deserializationContext, javaTypeM63017D2));
        this.f70766j = m64350y0(m64351z0(deserializationContext, typeFactoryMo62983n.m65427K(Number.class)));
        JavaType javaTypeM65410R = TypeFactory.m65410R();
        this.f70763g = deserializationContext.m63066f0(this.f70763g, null, javaTypeM65410R);
        this.f70764h = deserializationContext.m63066f0(this.f70764h, null, javaTypeM65410R);
        this.f70765i = deserializationContext.m63066f0(this.f70765i, null, javaTypeM65410R);
        this.f70766j = deserializationContext.m63066f0(this.f70766j, null, javaTypeM65410R);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        switch (jsonParser.mo62017j()) {
            case 1:
            case 2:
            case 5:
                JsonDeserializer jsonDeserializer = this.f70763g;
                return jsonDeserializer != null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : m64348F0(jsonParser, deserializationContext);
            case 3:
                if (deserializationContext.m63081u0(DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    return m64347E0(jsonParser, deserializationContext);
                }
                JsonDeserializer jsonDeserializer2 = this.f70764h;
                return jsonDeserializer2 != null ? jsonDeserializer2.deserialize(jsonParser, deserializationContext) : m64345C0(jsonParser, deserializationContext);
            case 4:
            default:
                return deserializationContext.m63069j0(Object.class, jsonParser);
            case 6:
                JsonDeserializer jsonDeserializer3 = this.f70765i;
                return jsonDeserializer3 != null ? jsonDeserializer3.deserialize(jsonParser, deserializationContext) : jsonParser.mo62018j0();
            case 7:
                JsonDeserializer jsonDeserializer4 = this.f70766j;
                if (jsonDeserializer4 != null) {
                    return jsonDeserializer4.deserialize(jsonParser, deserializationContext);
                }
                return deserializationContext.m63077r0(StdDeserializer.f70714d) ? m64270n(jsonParser, deserializationContext) : jsonParser.mo61998W();
            case 8:
                JsonDeserializer jsonDeserializer5 = this.f70766j;
                if (jsonDeserializer5 != null) {
                    return jsonDeserializer5.deserialize(jsonParser, deserializationContext);
                }
                return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) ? jsonParser.mo62038u() : jsonParser.mo61998W();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return jsonParser.mo62040w();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        if (this.f70769m) {
            return deserialize(jsonParser, deserializationContext);
        }
        switch (jsonParser.mo62017j()) {
            case 1:
            case 2:
            case 5:
                JsonDeserializer jsonDeserializer = this.f70763g;
                if (jsonDeserializer != null) {
                    return jsonDeserializer.deserialize(jsonParser, deserializationContext, obj);
                }
                return obj instanceof Map ? m64349G0(jsonParser, deserializationContext, (Map) obj) : m64348F0(jsonParser, deserializationContext);
            case 3:
                JsonDeserializer jsonDeserializer2 = this.f70764h;
                if (jsonDeserializer2 != null) {
                    return jsonDeserializer2.deserialize(jsonParser, deserializationContext, obj);
                }
                if (obj instanceof Collection) {
                    return m64346D0(jsonParser, deserializationContext, (Collection) obj);
                }
                return deserializationContext.m63081u0(DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY) ? m64347E0(jsonParser, deserializationContext) : m64345C0(jsonParser, deserializationContext);
            case 4:
            default:
                return deserialize(jsonParser, deserializationContext);
            case 6:
                JsonDeserializer jsonDeserializer3 = this.f70765i;
                return jsonDeserializer3 != null ? jsonDeserializer3.deserialize(jsonParser, deserializationContext, obj) : jsonParser.mo62018j0();
            case 7:
                JsonDeserializer jsonDeserializer4 = this.f70766j;
                if (jsonDeserializer4 != null) {
                    return jsonDeserializer4.deserialize(jsonParser, deserializationContext, obj);
                }
                return deserializationContext.m63077r0(StdDeserializer.f70714d) ? m64270n(jsonParser, deserializationContext) : jsonParser.mo61998W();
            case 8:
                JsonDeserializer jsonDeserializer5 = this.f70766j;
                if (jsonDeserializer5 != null) {
                    return jsonDeserializer5.deserialize(jsonParser, deserializationContext, obj);
                }
                return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) ? jsonParser.mo62038u() : jsonParser.mo61998W();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return jsonParser.mo62040w();
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j != 1 && iMo62017j != 3) {
            switch (iMo62017j) {
                case 5:
                    break;
                case 6:
                    JsonDeserializer jsonDeserializer = this.f70765i;
                    return jsonDeserializer != null ? jsonDeserializer.deserialize(jsonParser, deserializationContext) : jsonParser.mo62018j0();
                case 7:
                    JsonDeserializer jsonDeserializer2 = this.f70766j;
                    if (jsonDeserializer2 != null) {
                        return jsonDeserializer2.deserialize(jsonParser, deserializationContext);
                    }
                    return deserializationContext.m63077r0(StdDeserializer.f70714d) ? m64270n(jsonParser, deserializationContext) : jsonParser.mo61998W();
                case 8:
                    JsonDeserializer jsonDeserializer3 = this.f70766j;
                    if (jsonDeserializer3 != null) {
                        return jsonDeserializer3.deserialize(jsonParser, deserializationContext);
                    }
                    return deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) ? jsonParser.mo62038u() : jsonParser.mo61998W();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return jsonParser.mo62040w();
                default:
                    return deserializationContext.m63069j0(Object.class, jsonParser);
            }
        }
        return typeDeserializer.mo64782c(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Untyped;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    protected JsonDeserializer m64350y0(JsonDeserializer jsonDeserializer) {
        if (ClassUtil.m65496O(jsonDeserializer)) {
            return null;
        }
        return jsonDeserializer;
    }

    /* JADX INFO: renamed from: z0 */
    protected JsonDeserializer m64351z0(DeserializationContext deserializationContext, JavaType javaType) {
        return deserializationContext.m63035M(javaType);
    }
}
