package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.IgnorePropertiesUtil;
import com.fasterxml.jackson.databind.util.NameTransformer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public class BeanDeserializer extends BeanDeserializerBase implements Serializable {

    /* JADX INFO: renamed from: B */
    protected transient Exception f70390B;

    /* JADX INFO: renamed from: C */
    private volatile transient NameTransformer f70391C;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.deser.BeanDeserializer$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C94881 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70392a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f70393b;

        static {
            int[] iArr = new int[CoercionAction.values().length];
            f70393b = iArr;
            try {
                iArr[CoercionAction.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70393b[CoercionAction.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70393b[CoercionAction.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[JsonToken.values().length];
            f70392a = iArr2;
            try {
                iArr2[JsonToken.VALUE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70392a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70392a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70392a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f70392a[JsonToken.VALUE_TRUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f70392a[JsonToken.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f70392a[JsonToken.VALUE_NULL.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f70392a[JsonToken.START_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f70392a[JsonToken.FIELD_NAME.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f70392a[JsonToken.END_OBJECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class BeanReferring extends ReadableObjectId.Referring {

        /* JADX INFO: renamed from: c */
        private final DeserializationContext f70394c;

        /* JADX INFO: renamed from: d */
        private final SettableBeanProperty f70395d;

        /* JADX INFO: renamed from: e */
        private Object f70396e;

        BeanReferring(DeserializationContext deserializationContext, UnresolvedForwardReference unresolvedForwardReference, JavaType javaType, PropertyValueBuffer propertyValueBuffer, SettableBeanProperty settableBeanProperty) {
            super(unresolvedForwardReference, javaType);
            this.f70394c = deserializationContext;
            this.f70395d = settableBeanProperty;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.Referring
        /* JADX INFO: renamed from: c */
        public void mo63655c(Object obj, Object obj2) throws MismatchedInputException {
            if (this.f70396e == null) {
                DeserializationContext deserializationContext = this.f70394c;
                SettableBeanProperty settableBeanProperty = this.f70395d;
                deserializationContext.m63024G0(settableBeanProperty, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", settableBeanProperty.getName(), this.f70395d.mo63849s().getName());
            }
            this.f70395d.mo63769F(this.f70396e, obj2);
        }

        /* JADX INFO: renamed from: e */
        public void m63656e(Object obj) {
            this.f70396e = obj;
        }
    }

    protected BeanDeserializer(BeanDeserializerBase beanDeserializerBase) {
        super(beanDeserializerBase, beanDeserializerBase.f70411t);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, BeanPropertyMap beanPropertyMap) {
        super(beanDeserializerBase, beanPropertyMap);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, ObjectIdReader objectIdReader) {
        super(beanDeserializerBase, objectIdReader);
    }

    protected BeanDeserializer(BeanDeserializerBase beanDeserializerBase, NameTransformer nameTransformer) {
        super(beanDeserializerBase, nameTransformer);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, Set set, Set set2) {
        super(beanDeserializerBase, set, set2);
    }

    protected BeanDeserializer(BeanDeserializerBase beanDeserializerBase, boolean z2) {
        super(beanDeserializerBase, z2);
    }

    public BeanDeserializer(BeanDeserializerBuilder beanDeserializerBuilder, BeanDescription beanDescription, BeanPropertyMap beanPropertyMap, Map map, HashSet hashSet, boolean z2, Set set, boolean z3) {
        super(beanDeserializerBuilder, beanDescription, beanPropertyMap, map, hashSet, z2, set, z3);
    }

    /* JADX INFO: renamed from: w1 */
    private BeanReferring m63631w1(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, PropertyValueBuffer propertyValueBuffer, UnresolvedForwardReference unresolvedForwardReference) {
        BeanReferring beanReferring = new BeanReferring(deserializationContext, unresolvedForwardReference, settableBeanProperty.getType(), propertyValueBuffer, settableBeanProperty);
        unresolvedForwardReference.m63860x().m64020a(beanReferring);
        return beanReferring;
    }

    /* JADX INFO: renamed from: x1 */
    private final Object m63632x1(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) throws JsonMappingException {
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        jsonParser.mo62044x1(objMo63894z);
        if (jsonParser.mo61994M0(5)) {
            String strMo62011h = jsonParser.mo62011h();
            do {
                jsonParser.mo62019j1();
                SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                if (settableBeanPropertyM63917o != null) {
                    try {
                        settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, objMo63894z);
                    } catch (Exception e3) {
                        m63685i1(e3, objMo63894z, strMo62011h, deserializationContext);
                    }
                } else {
                    m63683b1(jsonParser, deserializationContext, objMo63894z, strMo62011h);
                }
                strMo62011h = jsonParser.mo62013h1();
            } while (strMo62011h != null);
        }
        return objMo63894z;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: A0 */
    protected Object mo63633A0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object objM64002a;
        Object objM63686j1;
        PropertyBasedCreator propertyBasedCreator = this.f70403l;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, this.f70417z);
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        ArrayList arrayList = null;
        TokenBuffer tokenBufferM63090z = null;
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
            if (!propertyValueBufferM64004e.m64019k(strMo62011h) || settableBeanPropertyM64003d != null) {
                if (settableBeanPropertyM64003d == null) {
                    SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                    if (settableBeanPropertyM63917o != null) {
                        try {
                            propertyValueBufferM64004e.m64013e(settableBeanPropertyM63917o, m63642m1(jsonParser, deserializationContext, settableBeanPropertyM63917o));
                        } catch (UnresolvedForwardReference e3) {
                            BeanReferring beanReferringM63631w1 = m63631w1(deserializationContext, settableBeanPropertyM63917o, propertyValueBufferM64004e, e3);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(beanReferringM63631w1);
                        }
                    } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                        m63679Y0(jsonParser, deserializationContext, handledType(), strMo62011h);
                    } else {
                        SettableAnyProperty settableAnyProperty = this.f70408q;
                        if (settableAnyProperty != null) {
                            try {
                                propertyValueBufferM64004e.m64011c(settableAnyProperty, strMo62011h, settableAnyProperty.m63828b(jsonParser, deserializationContext));
                            } catch (Exception e4) {
                                m63685i1(e4, this.f70398g.m63133s(), strMo62011h, deserializationContext);
                            }
                        } else if (this.f70411t) {
                            jsonParser.mo61985B1();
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
                } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, m63642m1(jsonParser, deserializationContext, settableBeanPropertyM64003d))) {
                    jsonParser.mo62019j1();
                    try {
                        objM63686j1 = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                    } catch (Exception e5) {
                        objM63686j1 = m63686j1(e5, deserializationContext);
                    }
                    if (objM63686j1 == null) {
                        return deserializationContext.m63062b0(handledType(), null, m63640k1());
                    }
                    jsonParser.mo62044x1(objM63686j1);
                    if (objM63686j1.getClass() != this.f70398g.m63133s()) {
                        return m63680Z0(jsonParser, deserializationContext, objM63686j1, tokenBufferM63090z);
                    }
                    if (tokenBufferM63090z != null) {
                        objM63686j1 = m63681a1(deserializationContext, objM63686j1, tokenBufferM63090z);
                    }
                    return deserialize(jsonParser, deserializationContext, objM63686j1);
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        try {
            objM64002a = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
        } catch (Exception e6) {
            m63686j1(e6, deserializationContext);
            objM64002a = null;
        }
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objM64002a);
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((BeanReferring) it.next()).m63656e(objM64002a);
            }
        }
        if (tokenBufferM63090z != null) {
            return objM64002a.getClass() != this.f70398g.m63133s() ? m63680Z0(null, deserializationContext, objM64002a, tokenBufferM63090z) : m63681a1(deserializationContext, objM64002a, tokenBufferM63090z);
        }
        return objM64002a;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: L0 */
    protected BeanDeserializerBase mo63634L0() {
        return new BeanAsArrayDeserializer(this, this.f70406o.m63918s());
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: Q0 */
    public Object mo63635Q0(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        Class clsM63041P;
        Object objMo62002Z;
        ObjectIdReader objectIdReader = this.f70417z;
        if (objectIdReader != null && objectIdReader.m63998e() && jsonParser.mo61994M0(5) && this.f70417z.m63997d(jsonParser.mo62011h(), jsonParser)) {
            return m63672R0(jsonParser, deserializationContext);
        }
        if (this.f70404m) {
            if (this.f70415x != null) {
                return m63650t1(jsonParser, deserializationContext);
            }
            return this.f70416y != null ? m63648r1(jsonParser, deserializationContext) : m63673S0(jsonParser, deserializationContext);
        }
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        jsonParser.mo62044x1(objMo63894z);
        if (jsonParser.mo62008d() && (objMo62002Z = jsonParser.mo62002Z()) != null) {
            m63662F0(jsonParser, deserializationContext, objMo63894z, objMo62002Z);
        }
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63894z);
        }
        if (this.f70412u && (clsM63041P = deserializationContext.m63041P()) != null) {
            return m63652v1(jsonParser, deserializationContext, objMo63894z, clsM63041P);
        }
        if (jsonParser.mo61994M0(5)) {
            String strMo62011h = jsonParser.mo62011h();
            do {
                jsonParser.mo62019j1();
                SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                if (settableBeanPropertyM63917o != null) {
                    try {
                        settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, objMo63894z);
                    } catch (Exception e3) {
                        m63685i1(e3, objMo63894z, strMo62011h, deserializationContext);
                    }
                } else {
                    m63683b1(jsonParser, deserializationContext, objMo63894z, strMo62011h);
                }
                strMo62011h = jsonParser.mo62013h1();
            } while (strMo62011h != null);
        }
        return objMo63894z;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (!jsonParser.mo62000X0()) {
            return m63641l1(jsonParser, deserializationContext, jsonParser.mo62014i());
        }
        if (this.f70405n) {
            return m63632x1(jsonParser, deserializationContext, jsonParser.mo62019j1());
        }
        jsonParser.mo62019j1();
        return this.f70417z != null ? m63675U0(jsonParser, deserializationContext) : mo63635Q0(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        String strMo62011h;
        Class clsM63041P;
        jsonParser.mo62044x1(obj);
        if (this.f70407p != null) {
            m63684c1(deserializationContext, obj);
        }
        if (this.f70415x != null) {
            return m63651u1(jsonParser, deserializationContext, obj);
        }
        if (this.f70416y != null) {
            return m63649s1(jsonParser, deserializationContext, obj);
        }
        if (!jsonParser.mo62000X0()) {
            if (jsonParser.mo61994M0(5)) {
                strMo62011h = jsonParser.mo62011h();
            }
            return obj;
        }
        strMo62011h = jsonParser.mo62013h1();
        if (strMo62011h == null) {
            return obj;
        }
        if (this.f70412u && (clsM63041P = deserializationContext.m63041P()) != null) {
            return m63652v1(jsonParser, deserializationContext, obj, clsM63041P);
        }
        do {
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                try {
                    settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, obj);
                } catch (Exception e3) {
                    m63685i1(e3, obj, strMo62011h, deserializationContext);
                }
            } else {
                m63683b1(jsonParser, deserializationContext, obj, strMo62011h);
            }
            strMo62011h = jsonParser.mo62013h1();
        } while (strMo62011h != null);
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: e1 */
    public BeanDeserializerBase mo63636e1(BeanPropertyMap beanPropertyMap) {
        return new BeanDeserializer(this, beanPropertyMap);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: g1 */
    public BeanDeserializerBase mo63638g1(boolean z2) {
        return new BeanDeserializer(this, z2);
    }

    /* JADX INFO: renamed from: k1 */
    protected Exception m63640k1() {
        if (this.f70390B == null) {
            this.f70390B = new NullPointerException("JSON Creator returned null");
        }
        return this.f70390B;
    }

    /* JADX INFO: renamed from: l1 */
    protected final Object m63641l1(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) {
        if (jsonToken != null) {
            switch (C94881.f70392a[jsonToken.ordinal()]) {
                case 1:
                    return m63674T0(jsonParser, deserializationContext);
                case 2:
                    return m63671P0(jsonParser, deserializationContext);
                case 3:
                    return m63669N0(jsonParser, deserializationContext);
                case 4:
                    return m63670O0(jsonParser, deserializationContext);
                case 5:
                case 6:
                    return m63668M0(jsonParser, deserializationContext);
                case 7:
                    return m63644o1(jsonParser, deserializationContext);
                case 8:
                    return mo63645p(jsonParser, deserializationContext);
                case 9:
                case 10:
                    if (this.f70405n) {
                        return m63632x1(jsonParser, deserializationContext, jsonToken);
                    }
                    return this.f70417z != null ? m63675U0(jsonParser, deserializationContext) : mo63635Q0(jsonParser, deserializationContext);
            }
        }
        return deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
    }

    /* JADX INFO: renamed from: m1 */
    protected final Object m63642m1(JsonParser jsonParser, DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        try {
            return settableBeanProperty.m63847m(jsonParser, deserializationContext);
        } catch (Exception e3) {
            m63685i1(e3, this.f70398g.m63133s(), settableBeanProperty.getName(), deserializationContext);
            return null;
        }
    }

    /* JADX INFO: renamed from: n1 */
    protected Object m63643n1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, ExternalTypeHandler externalTypeHandler) throws JsonMappingException {
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                if (jsonTokenMo62019j1.m62070e()) {
                    externalTypeHandler.m63961h(jsonParser, deserializationContext, strMo62011h, obj);
                }
                if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                    try {
                        settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, obj);
                    } catch (Exception e3) {
                        m63685i1(e3, obj, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
            } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                m63679Y0(jsonParser, deserializationContext, obj, strMo62011h);
            } else if (!externalTypeHandler.m63960g(jsonParser, deserializationContext, strMo62011h, obj)) {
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
        return externalTypeHandler.m63959f(jsonParser, deserializationContext, obj);
    }

    /* JADX INFO: renamed from: o1 */
    protected Object m63644o1(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (!jsonParser.mo62042w1()) {
            return deserializationContext.m63067g0(m64278s0(deserializationContext), jsonParser);
        }
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61968w0();
        JsonParser jsonParserM65666q2 = tokenBufferM63090z.m65666q2(jsonParser);
        jsonParserM65666q2.mo62019j1();
        Object objM63632x1 = this.f70405n ? m63632x1(jsonParserM65666q2, deserializationContext, JsonToken.END_OBJECT) : mo63635Q0(jsonParserM65666q2, deserializationContext);
        jsonParserM65666q2.close();
        return objM63632x1;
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
            return objMo63893y;
        }
        CoercionAction coercionActionM64281u = m64281u(deserializationContext);
        boolean zM63081u0 = deserializationContext.m63081u0(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM63081u0 || coercionActionM64281u != CoercionAction.Fail) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonToken jsonToken = JsonToken.END_ARRAY;
            if (jsonTokenMo62019j1 == jsonToken) {
                int i3 = C94881.f70393b[coercionActionM64281u.ordinal()];
                if (i3 != 1) {
                    return (i3 == 2 || i3 == 3) ? getNullValue(deserializationContext) : deserializationContext.m63068i0(m64278s0(deserializationContext), JsonToken.START_ARRAY, jsonParser, null, new Object[0]);
                }
                return getEmptyValue(deserializationContext);
            }
            if (zM63081u0) {
                JsonToken jsonTokenMo62019j2 = jsonParser.mo62019j1();
                JsonToken jsonToken2 = JsonToken.START_ARRAY;
                if (jsonTokenMo62019j2 == jsonToken2) {
                    JavaType javaTypeM64278s0 = m64278s0(deserializationContext);
                    return deserializationContext.m63068i0(javaTypeM64278s0, jsonToken2, jsonParser, "Cannot deserialize value of type %s from deeply-nested JSON Array: only single wrapper allowed with `%s`", ClassUtil.m65488G(javaTypeM64278s0), "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS");
                }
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
    protected Object m63646p1(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonMappingException {
        ExternalTypeHandler externalTypeHandlerM63962i = this.f70416y.m63962i();
        PropertyBasedCreator propertyBasedCreator = this.f70403l;
        PropertyValueBuffer propertyValueBufferM64004e = propertyBasedCreator.m64004e(jsonParser, deserializationContext, this.f70417z);
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM64003d = propertyBasedCreator.m64003d(strMo62011h);
            if (!propertyValueBufferM64004e.m64019k(strMo62011h) || settableBeanPropertyM64003d != null) {
                if (settableBeanPropertyM64003d == null) {
                    SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                    if (settableBeanPropertyM63917o != null) {
                        if (jsonTokenMo62019j1.m62070e()) {
                            externalTypeHandlerM63962i.m63961h(jsonParser, deserializationContext, strMo62011h, null);
                        }
                        if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                            propertyValueBufferM64004e.m64013e(settableBeanPropertyM63917o, settableBeanPropertyM63917o.m63847m(jsonParser, deserializationContext));
                        } else {
                            jsonParser.mo61985B1();
                        }
                    } else if (!externalTypeHandlerM63962i.m63960g(jsonParser, deserializationContext, strMo62011h, null)) {
                        if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                            m63679Y0(jsonParser, deserializationContext, handledType(), strMo62011h);
                        } else {
                            SettableAnyProperty settableAnyProperty = this.f70408q;
                            if (settableAnyProperty != null) {
                                propertyValueBufferM64004e.m64011c(settableAnyProperty, strMo62011h, settableAnyProperty.m63828b(jsonParser, deserializationContext));
                            } else {
                                mo63689v0(jsonParser, deserializationContext, this.f70716b, strMo62011h);
                            }
                        }
                    }
                } else if (!externalTypeHandlerM63962i.m63960g(jsonParser, deserializationContext, strMo62011h, null) && propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, m63642m1(jsonParser, deserializationContext, settableBeanPropertyM64003d))) {
                    jsonParser.mo62019j1();
                    try {
                        Object objM64002a = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                        if (objM64002a.getClass() == this.f70398g.m63133s()) {
                            return m63643n1(jsonParser, deserializationContext, objM64002a, externalTypeHandlerM63962i);
                        }
                        JavaType javaType = this.f70398g;
                        return deserializationContext.mo62987r(javaType, String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", javaType, objM64002a.getClass()));
                    } catch (Exception e3) {
                        m63685i1(e3, this.f70398g.m63133s(), strMo62011h, deserializationContext);
                    }
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        try {
            return externalTypeHandlerM63962i.m63958e(jsonParser, deserializationContext, propertyValueBufferM64004e, propertyBasedCreator);
        } catch (Exception e4) {
            return m63686j1(e4, deserializationContext);
        }
    }

    /* JADX INFO: renamed from: q1 */
    protected Object m63647q1(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object objM63686j1;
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
                        propertyValueBufferM64004e.m64013e(settableBeanPropertyM63917o, m63642m1(jsonParser, deserializationContext, settableBeanPropertyM63917o));
                    } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                        m63679Y0(jsonParser, deserializationContext, handledType(), strMo62011h);
                    } else if (this.f70408q == null) {
                        tokenBufferM63090z.mo61903B0(strMo62011h);
                        tokenBufferM63090z.m65669t2(jsonParser);
                    } else {
                        TokenBuffer tokenBufferM63086x = deserializationContext.m63086x(jsonParser);
                        tokenBufferM63090z.mo61903B0(strMo62011h);
                        tokenBufferM63090z.m65664o2(tokenBufferM63086x);
                        try {
                            SettableAnyProperty settableAnyProperty = this.f70408q;
                            propertyValueBufferM64004e.m64011c(settableAnyProperty, strMo62011h, settableAnyProperty.m63828b(tokenBufferM63086x.m65668s2(), deserializationContext));
                        } catch (Exception e3) {
                            m63685i1(e3, this.f70398g.m63133s(), strMo62011h, deserializationContext);
                        }
                    }
                } else if (propertyValueBufferM64004e.m64010b(settableBeanPropertyM64003d, m63642m1(jsonParser, deserializationContext, settableBeanPropertyM64003d))) {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    try {
                        objM63686j1 = propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e);
                    } catch (Exception e4) {
                        objM63686j1 = m63686j1(e4, deserializationContext);
                    }
                    jsonParser.mo62044x1(objM63686j1);
                    while (jsonTokenMo62019j1 == JsonToken.FIELD_NAME) {
                        tokenBufferM63090z.m65669t2(jsonParser);
                        jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    }
                    JsonToken jsonToken = JsonToken.END_OBJECT;
                    if (jsonTokenMo62019j1 != jsonToken) {
                        deserializationContext.m63042P0(this, jsonToken, "Attempted to unwrap '%s' value", handledType().getName());
                    }
                    tokenBufferM63090z.mo61968w0();
                    if (objM63686j1.getClass() == this.f70398g.m63133s()) {
                        return this.f70415x.m64032b(jsonParser, deserializationContext, objM63686j1, tokenBufferM63090z);
                    }
                    deserializationContext.m63024G0(settableBeanPropertyM64003d, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                    return null;
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        try {
            return this.f70415x.m64032b(jsonParser, deserializationContext, propertyBasedCreator.m64002a(deserializationContext, propertyValueBufferM64004e), tokenBufferM63090z);
        } catch (Exception e5) {
            m63686j1(e5, deserializationContext);
            return null;
        }
    }

    /* JADX INFO: renamed from: r1 */
    protected Object m63648r1(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (this.f70403l != null) {
            return m63646p1(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializer = this.f70401j;
        return jsonDeserializer != null ? this.f70400i.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext)) : m63649s1(jsonParser, deserializationContext, this.f70400i.mo63894z(deserializationContext));
    }

    /* JADX INFO: renamed from: s1 */
    protected Object m63649s1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        return m63643n1(jsonParser, deserializationContext, obj, this.f70416y.m63962i());
    }

    /* JADX INFO: renamed from: t1 */
    protected Object m63650t1(JsonParser jsonParser, DeserializationContext deserializationContext) throws JsonGenerationException, JsonMappingException {
        JsonDeserializer jsonDeserializer = this.f70401j;
        if (jsonDeserializer != null) {
            return this.f70400i.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        }
        if (this.f70403l != null) {
            return m63647q1(jsonParser, deserializationContext);
        }
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61902A1();
        Object objMo63894z = this.f70400i.mo63894z(deserializationContext);
        jsonParser.mo62044x1(objMo63894z);
        if (this.f70407p != null) {
            m63684c1(deserializationContext, objMo63894z);
        }
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        String strMo62011h = jsonParser.mo61994M0(5) ? jsonParser.mo62011h() : null;
        while (strMo62011h != null) {
            jsonParser.mo62019j1();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            if (settableBeanPropertyM63917o != null) {
                if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                    try {
                        settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, objMo63894z);
                    } catch (Exception e3) {
                        m63685i1(e3, objMo63894z, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
            } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                m63679Y0(jsonParser, deserializationContext, objMo63894z, strMo62011h);
            } else if (this.f70408q == null) {
                tokenBufferM63090z.mo61903B0(strMo62011h);
                tokenBufferM63090z.m65669t2(jsonParser);
            } else {
                TokenBuffer tokenBufferM63086x = deserializationContext.m63086x(jsonParser);
                tokenBufferM63090z.mo61903B0(strMo62011h);
                tokenBufferM63090z.m65664o2(tokenBufferM63086x);
                try {
                    this.f70408q.m63829c(tokenBufferM63086x.m65668s2(), deserializationContext, objMo63894z, strMo62011h);
                } catch (Exception e4) {
                    m63685i1(e4, objMo63894z, strMo62011h, deserializationContext);
                }
            }
            strMo62011h = jsonParser.mo62013h1();
        }
        tokenBufferM63090z.mo61968w0();
        this.f70415x.m64032b(jsonParser, deserializationContext, objMo63894z, tokenBufferM63090z);
        return objMo63894z;
    }

    /* JADX INFO: renamed from: u1 */
    protected Object m63651u1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws JsonGenerationException, JsonMappingException {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61902A1();
        Class clsM63041P = this.f70412u ? deserializationContext.m63041P() : null;
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            jsonParser.mo62019j1();
            if (settableBeanPropertyM63917o != null) {
                if (clsM63041P == null || settableBeanPropertyM63917o.mo63841K(clsM63041P)) {
                    try {
                        settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, obj);
                    } catch (Exception e3) {
                        m63685i1(e3, obj, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
            } else if (IgnorePropertiesUtil.m65595c(strMo62011h, this.f70409r, this.f70410s)) {
                m63679Y0(jsonParser, deserializationContext, obj, strMo62011h);
            } else if (this.f70408q == null) {
                tokenBufferM63090z.mo61903B0(strMo62011h);
                tokenBufferM63090z.m65669t2(jsonParser);
            } else {
                TokenBuffer tokenBufferM63086x = deserializationContext.m63086x(jsonParser);
                tokenBufferM63090z.mo61903B0(strMo62011h);
                tokenBufferM63090z.m65664o2(tokenBufferM63086x);
                try {
                    this.f70408q.m63829c(tokenBufferM63086x.m65668s2(), deserializationContext, obj, strMo62011h);
                } catch (Exception e4) {
                    m63685i1(e4, obj, strMo62011h, deserializationContext);
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        tokenBufferM63090z.mo61968w0();
        this.f70415x.m64032b(jsonParser, deserializationContext, obj, tokenBufferM63090z);
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer) {
        if (getClass() != BeanDeserializer.class || this.f70391C == nameTransformer) {
            return this;
        }
        this.f70391C = nameTransformer;
        try {
            return new BeanDeserializer(this, nameTransformer);
        } finally {
            this.f70391C = null;
        }
    }

    /* JADX INFO: renamed from: v1 */
    protected final Object m63652v1(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Class cls) throws JsonMappingException {
        if (jsonParser.mo61994M0(5)) {
            String strMo62011h = jsonParser.mo62011h();
            do {
                jsonParser.mo62019j1();
                SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
                if (settableBeanPropertyM63917o == null) {
                    m63683b1(jsonParser, deserializationContext, obj, strMo62011h);
                } else if (settableBeanPropertyM63917o.mo63841K(cls)) {
                    try {
                        settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, obj);
                    } catch (Exception e3) {
                        m63685i1(e3, obj, strMo62011h, deserializationContext);
                    }
                } else {
                    jsonParser.mo61985B1();
                }
                strMo62011h = jsonParser.mo62013h1();
            } while (strMo62011h != null);
        }
        return obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public BeanDeserializer mo63637f1(Set set, Set set2) {
        return new BeanDeserializer(this, set, set2);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public BeanDeserializer mo63639h1(ObjectIdReader objectIdReader) {
        return new BeanDeserializer(this, objectIdReader);
    }
}
