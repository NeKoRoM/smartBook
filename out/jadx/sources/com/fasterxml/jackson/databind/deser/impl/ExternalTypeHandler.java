package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ExternalTypeHandler {

    /* JADX INFO: renamed from: a */
    private final JavaType f70515a;

    /* JADX INFO: renamed from: b */
    private final ExtTypedProperty[] f70516b;

    /* JADX INFO: renamed from: c */
    private final Map f70517c;

    /* JADX INFO: renamed from: d */
    private final String[] f70518d;

    /* JADX INFO: renamed from: e */
    private final TokenBuffer[] f70519e;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final JavaType f70520a;

        /* JADX INFO: renamed from: b */
        private final List f70521b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final Map f70522c = new HashMap();

        protected Builder(JavaType javaType) {
            this.f70520a = javaType;
        }

        /* JADX INFO: renamed from: a */
        private void m63963a(String str, Integer num) {
            Object obj = this.f70522c.get(str);
            if (obj == null) {
                this.f70522c.put(str, num);
                return;
            }
            if (obj instanceof List) {
                ((List) obj).add(num);
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(obj);
            linkedList.add(num);
            this.f70522c.put(str, linkedList);
        }

        /* JADX INFO: renamed from: b */
        public void m63964b(SettableBeanProperty settableBeanProperty, TypeDeserializer typeDeserializer) {
            Integer numValueOf = Integer.valueOf(this.f70521b.size());
            this.f70521b.add(new ExtTypedProperty(settableBeanProperty, typeDeserializer));
            m63963a(settableBeanProperty.getName(), numValueOf);
            m63963a(typeDeserializer.mo64788j(), numValueOf);
        }

        /* JADX INFO: renamed from: c */
        public ExternalTypeHandler m63965c(BeanPropertyMap beanPropertyMap) {
            int size = this.f70521b.size();
            ExtTypedProperty[] extTypedPropertyArr = new ExtTypedProperty[size];
            for (int i3 = 0; i3 < size; i3++) {
                ExtTypedProperty extTypedProperty = (ExtTypedProperty) this.f70521b.get(i3);
                SettableBeanProperty settableBeanPropertyM63917o = beanPropertyMap.m63917o(extTypedProperty.m63969d());
                if (settableBeanPropertyM63917o != null) {
                    extTypedProperty.m63972g(settableBeanPropertyM63917o);
                }
                extTypedPropertyArr[i3] = extTypedProperty;
            }
            return new ExternalTypeHandler(this.f70520a, extTypedPropertyArr, this.f70522c, null, null);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ExtTypedProperty {

        /* JADX INFO: renamed from: a */
        private final SettableBeanProperty f70523a;

        /* JADX INFO: renamed from: b */
        private final TypeDeserializer f70524b;

        /* JADX INFO: renamed from: c */
        private final String f70525c;

        /* JADX INFO: renamed from: d */
        private SettableBeanProperty f70526d;

        public ExtTypedProperty(SettableBeanProperty settableBeanProperty, TypeDeserializer typeDeserializer) {
            this.f70523a = settableBeanProperty;
            this.f70524b = typeDeserializer;
            this.f70525c = typeDeserializer.mo64788j();
        }

        /* JADX INFO: renamed from: a */
        public String m63966a() {
            Class clsMo64787i = this.f70524b.mo64787i();
            if (clsMo64787i == null) {
                return null;
            }
            return this.f70524b.mo64789k().mo64796e(null, clsMo64787i);
        }

        /* JADX INFO: renamed from: b */
        public SettableBeanProperty m63967b() {
            return this.f70523a;
        }

        /* JADX INFO: renamed from: c */
        public SettableBeanProperty m63968c() {
            return this.f70526d;
        }

        /* JADX INFO: renamed from: d */
        public String m63969d() {
            return this.f70525c;
        }

        /* JADX INFO: renamed from: e */
        public boolean m63970e() {
            return this.f70524b.mo64791n();
        }

        /* JADX INFO: renamed from: f */
        public boolean m63971f(String str) {
            return str.equals(this.f70525c);
        }

        /* JADX INFO: renamed from: g */
        public void m63972g(SettableBeanProperty settableBeanProperty) {
            this.f70526d = settableBeanProperty;
        }
    }

    protected ExternalTypeHandler(JavaType javaType, ExtTypedProperty[] extTypedPropertyArr, Map map, String[] strArr, TokenBuffer[] tokenBufferArr) {
        this.f70515a = javaType;
        this.f70516b = extTypedPropertyArr;
        this.f70517c = map;
        this.f70518d = strArr;
        this.f70519e = tokenBufferArr;
    }

    protected ExternalTypeHandler(ExternalTypeHandler externalTypeHandler) {
        this.f70515a = externalTypeHandler.f70515a;
        ExtTypedProperty[] extTypedPropertyArr = externalTypeHandler.f70516b;
        this.f70516b = extTypedPropertyArr;
        this.f70517c = externalTypeHandler.f70517c;
        int length = extTypedPropertyArr.length;
        this.f70518d = new String[length];
        this.f70519e = new TokenBuffer[length];
    }

    /* JADX INFO: renamed from: c */
    private final boolean m63954c(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj, String str2, int i3) throws MismatchedInputException {
        if (!this.f70516b[i3].m63971f(str)) {
            return false;
        }
        if (obj == null || this.f70519e[i3] == null) {
            this.f70518d[i3] = str2;
            return true;
        }
        m63957b(jsonParser, deserializationContext, obj, i3, str2);
        this.f70519e[i3] = null;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static Builder m63955d(JavaType javaType) {
        return new Builder(javaType);
    }

    /* JADX INFO: renamed from: a */
    protected final Object m63956a(JsonParser jsonParser, DeserializationContext deserializationContext, int i3, String str) {
        JsonParser jsonParserM65666q2 = this.f70519e[i3].m65666q2(jsonParser);
        if (jsonParserM65666q2.mo62019j1() == JsonToken.VALUE_NULL) {
            return null;
        }
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61963s1();
        tokenBufferM63090z.mo61914K1(str);
        tokenBufferM63090z.m65669t2(jsonParserM65666q2);
        tokenBufferM63090z.mo61962s0();
        JsonParser jsonParserM65666q3 = tokenBufferM63090z.m65666q2(jsonParser);
        jsonParserM65666q3.mo62019j1();
        return this.f70516b[i3].m63967b().m63847m(jsonParserM65666q3, deserializationContext);
    }

    /* JADX INFO: renamed from: b */
    protected final void m63957b(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, int i3, String str) throws MismatchedInputException {
        if (str == null) {
            deserializationContext.m63026H0(this.f70515a, "Internal error in external Type Id handling: `null` type id passed", new Object[0]);
        }
        JsonParser jsonParserM65666q2 = this.f70519e[i3].m65666q2(jsonParser);
        if (jsonParserM65666q2.mo62019j1() == JsonToken.VALUE_NULL) {
            this.f70516b[i3].m63967b().mo63769F(obj, null);
            return;
        }
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        tokenBufferM63090z.mo61963s1();
        tokenBufferM63090z.mo61914K1(str);
        tokenBufferM63090z.m65669t2(jsonParserM65666q2);
        tokenBufferM63090z.mo61962s0();
        JsonParser jsonParserM65666q3 = tokenBufferM63090z.m65666q2(jsonParser);
        jsonParserM65666q3.mo62019j1();
        this.f70516b[i3].m63967b().mo63775n(jsonParserM65666q3, deserializationContext, obj);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX INFO: renamed from: e */
    public Object m63958e(JsonParser jsonParser, DeserializationContext deserializationContext, PropertyValueBuffer propertyValueBuffer, PropertyBasedCreator propertyBasedCreator) {
        String strM63966a;
        int length = this.f70516b.length;
        Object[] objArr = new Object[length];
        for (int i3 = 0; i3 < length; i3++) {
            String str = this.f70518d[i3];
            ExtTypedProperty extTypedProperty = this.f70516b[i3];
            if (str == null) {
                TokenBuffer tokenBuffer = this.f70519e[i3];
                if (tokenBuffer != null && tokenBuffer.m65671v2() != JsonToken.VALUE_NULL) {
                    if (extTypedProperty.m63970e()) {
                        strM63966a = extTypedProperty.m63966a();
                    } else {
                        deserializationContext.m63032K0(this.f70515a, extTypedProperty.m63967b().getName(), "Missing external type id property '%s'", extTypedProperty.m63969d());
                        strM63966a = str;
                    }
                }
            } else {
                strM63966a = str;
                if (this.f70519e[i3] == null) {
                    SettableBeanProperty settableBeanPropertyM63967b = extTypedProperty.m63967b();
                    if (settableBeanPropertyM63967b.m64585f()) {
                        deserializationContext.m63032K0(this.f70515a, settableBeanPropertyM63967b.getName(), "Missing property '%s' for external type id '%s'", settableBeanPropertyM63967b.getName(), this.f70516b[i3].m63969d());
                        strM63966a = str;
                    } else {
                        strM63966a = str;
                        if (deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                            deserializationContext.m63032K0(this.f70515a, settableBeanPropertyM63967b.getName(), "Missing property '%s' for external type id '%s'", settableBeanPropertyM63967b.getName(), this.f70516b[i3].m63969d());
                            strM63966a = str;
                        }
                    }
                }
            }
            if (this.f70519e[i3] != null) {
                objArr[i3] = m63956a(jsonParser, deserializationContext, i3, strM63966a);
            }
            SettableBeanProperty settableBeanPropertyM63967b2 = extTypedProperty.m63967b();
            if (settableBeanPropertyM63967b2.mo63778r() >= 0) {
                propertyValueBuffer.m64010b(settableBeanPropertyM63967b2, objArr[i3]);
                SettableBeanProperty settableBeanPropertyM63968c = extTypedProperty.m63968c();
                if (settableBeanPropertyM63968c != null && settableBeanPropertyM63968c.mo63778r() >= 0) {
                    Object obj = strM63966a;
                    if (!settableBeanPropertyM63968c.getType().m63096A(String.class)) {
                        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
                        tokenBufferM63090z.mo61914K1(strM63966a);
                        Object objDeserialize = settableBeanPropertyM63968c.mo63853x().deserialize(tokenBufferM63090z.m65668s2(), deserializationContext);
                        tokenBufferM63090z.close();
                        obj = objDeserialize;
                    }
                    propertyValueBuffer.m64010b(settableBeanPropertyM63968c, obj);
                }
            }
        }
        Object objM64002a = propertyBasedCreator.m64002a(deserializationContext, propertyValueBuffer);
        for (int i4 = 0; i4 < length; i4++) {
            SettableBeanProperty settableBeanPropertyM63967b3 = this.f70516b[i4].m63967b();
            if (settableBeanPropertyM63967b3.mo63778r() < 0) {
                settableBeanPropertyM63967b3.mo63769F(objM64002a, objArr[i4]);
            }
        }
        return objM64002a;
    }

    /* JADX INFO: renamed from: f */
    public Object m63959f(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws MismatchedInputException {
        int length = this.f70516b.length;
        for (int i3 = 0; i3 < length; i3++) {
            String strM63966a = this.f70518d[i3];
            ExtTypedProperty extTypedProperty = this.f70516b[i3];
            if (strM63966a == null) {
                TokenBuffer tokenBuffer = this.f70519e[i3];
                if (tokenBuffer != null) {
                    if (tokenBuffer.m65671v2().m62070e()) {
                        JsonParser jsonParserM65666q2 = tokenBuffer.m65666q2(jsonParser);
                        jsonParserM65666q2.mo62019j1();
                        SettableBeanProperty settableBeanPropertyM63967b = extTypedProperty.m63967b();
                        Object objM64780a = TypeDeserializer.m64780a(jsonParserM65666q2, deserializationContext, settableBeanPropertyM63967b.getType());
                        if (objM64780a != null) {
                            settableBeanPropertyM63967b.mo63769F(obj, objM64780a);
                        }
                    }
                    if (extTypedProperty.m63970e()) {
                        strM63966a = extTypedProperty.m63966a();
                        if (strM63966a == null) {
                            deserializationContext.m63032K0(this.f70515a, extTypedProperty.m63967b().getName(), "Invalid default type id for property '%s': `null` returned by TypeIdResolver", extTypedProperty.m63969d());
                        }
                    } else {
                        deserializationContext.m63032K0(this.f70515a, extTypedProperty.m63967b().getName(), "Missing external type id property '%s' (and no 'defaultImpl' specified)", extTypedProperty.m63969d());
                    }
                }
            } else if (this.f70519e[i3] == null) {
                SettableBeanProperty settableBeanPropertyM63967b2 = extTypedProperty.m63967b();
                if (settableBeanPropertyM63967b2.m64585f() || deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                    deserializationContext.m63034L0(obj.getClass(), settableBeanPropertyM63967b2.getName(), "Missing property '%s' for external type id '%s'", settableBeanPropertyM63967b2.getName(), extTypedProperty.m63969d());
                }
                return obj;
            }
            m63957b(jsonParser, deserializationContext, obj, i3, strM63966a);
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX INFO: renamed from: g */
    public boolean m63960g(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj) throws MismatchedInputException {
        Object obj2 = this.f70517c.get(str);
        if (obj2 == null) {
            return false;
        }
        if (obj2 instanceof List) {
            Iterator it = ((List) obj2).iterator();
            Integer num = (Integer) it.next();
            if (this.f70516b[num.intValue()].m63971f(str)) {
                String strMo62018j0 = jsonParser.mo62018j0();
                jsonParser.mo61985B1();
                this.f70518d[num.intValue()] = strMo62018j0;
                while (it.hasNext()) {
                    this.f70518d[((Integer) it.next()).intValue()] = strMo62018j0;
                }
            } else {
                TokenBuffer tokenBufferM63086x = deserializationContext.m63086x(jsonParser);
                this.f70519e[num.intValue()] = tokenBufferM63086x;
                while (it.hasNext()) {
                    this.f70519e[((Integer) it.next()).intValue()] = tokenBufferM63086x;
                }
            }
            return true;
        }
        int iIntValue = ((Integer) obj2).intValue();
        if (this.f70516b[iIntValue].m63971f(str)) {
            this.f70518d[iIntValue] = jsonParser.mo61987F0();
            jsonParser.mo61985B1();
            if (obj != null && this.f70519e[iIntValue] != null) {
                String[] strArr = this.f70518d;
                String str2 = strArr[iIntValue];
                strArr[iIntValue] = null;
                m63957b(jsonParser, deserializationContext, obj, iIntValue, str2);
                this.f70519e[iIntValue] = null;
            }
        } else {
            this.f70519e[iIntValue] = deserializationContext.m63086x(jsonParser);
            if (obj != null && this.f70518d[iIntValue] != null) {
                String[] strArr2 = this.f70518d;
                String str3 = strArr2[iIntValue];
                strArr2[iIntValue] = null;
                m63957b(jsonParser, deserializationContext, obj, iIntValue, str3);
                this.f70519e[iIntValue] = null;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m63961h(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj) {
        Object obj2 = this.f70517c.get(str);
        boolean z2 = false;
        if (obj2 == null) {
            return false;
        }
        String strMo62018j0 = jsonParser.mo62018j0();
        if (!(obj2 instanceof List)) {
            return m63954c(jsonParser, deserializationContext, str, obj, strMo62018j0, ((Integer) obj2).intValue());
        }
        Iterator it = ((List) obj2).iterator();
        while (it.hasNext()) {
            if (m63954c(jsonParser, deserializationContext, str, obj, strMo62018j0, ((Integer) it.next()).intValue())) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: i */
    public ExternalTypeHandler m63962i() {
        return new ExternalTypeHandler(this);
    }
}
