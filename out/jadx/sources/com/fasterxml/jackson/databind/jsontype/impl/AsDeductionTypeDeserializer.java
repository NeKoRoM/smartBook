package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AsDeductionTypeDeserializer extends AsPropertyTypeDeserializer {

    /* JADX INFO: renamed from: o */
    private static final BitSet f71052o = new BitSet(0);

    /* JADX INFO: renamed from: m */
    private final Map f71053m;

    /* JADX INFO: renamed from: n */
    private final Map f71054n;

    public AsDeductionTypeDeserializer(JavaType javaType, TypeIdResolver typeIdResolver, JavaType javaType2, DeserializationConfig deserializationConfig, Collection collection) {
        super(javaType, typeIdResolver, null, false, javaType2, null);
        this.f71053m = new HashMap();
        this.f71054n = m64817A(deserializationConfig, collection);
    }

    public AsDeductionTypeDeserializer(AsDeductionTypeDeserializer asDeductionTypeDeserializer, BeanProperty beanProperty) {
        super(asDeductionTypeDeserializer, beanProperty);
        this.f71053m = asDeductionTypeDeserializer.f71053m;
        this.f71054n = asDeductionTypeDeserializer.f71054n;
    }

    /* JADX INFO: renamed from: B */
    private static void m64816B(List list, int i3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((BitSet) it.next()).get(i3)) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    protected Map m64817A(DeserializationConfig deserializationConfig, Collection collection) {
        boolean zM63500F = deserializationConfig.m63500F(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            NamedType namedType = (NamedType) it.next();
            List listMo62954n = deserializationConfig.m63004p0(deserializationConfig.m63496B().m65427K(namedType.m64770a())).mo62954n();
            BitSet bitSet = new BitSet(listMo62954n.size() + i3);
            Iterator it2 = listMo62954n.iterator();
            while (it2.hasNext()) {
                String name = ((BeanPropertyDefinition) it2.next()).getName();
                if (zM63500F) {
                    name = name.toLowerCase();
                }
                Integer numValueOf = (Integer) this.f71053m.get(name);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i3);
                    this.f71053m.put(name, Integer.valueOf(i3));
                    i3++;
                }
                bitSet.set(numValueOf.intValue());
            }
            String str = (String) map.put(bitSet, namedType.m64770a().getName());
            if (str != null) {
                throw new IllegalStateException(String.format("Subtypes %s and %s have the same signature and cannot be uniquely deduced.", str, namedType.m64770a().getName()));
            }
        }
        return map;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer, com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: e */
    public Object mo64784e(JsonParser jsonParser, DeserializationContext deserializationContext) {
        String str;
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == JsonToken.START_OBJECT) {
            jsonTokenMo62014i = jsonParser.mo62019j1();
        } else if (jsonTokenMo62014i != JsonToken.FIELD_NAME) {
            return m64822z(jsonParser, deserializationContext, null, "Unexpected input");
        }
        if (jsonTokenMo62014i == JsonToken.END_OBJECT && (str = (String) this.f71054n.get(f71052o)) != null) {
            return m64821y(jsonParser, deserializationContext, null, str);
        }
        LinkedList linkedList = new LinkedList(this.f71054n.keySet());
        TokenBuffer tokenBufferM63090z = deserializationContext.m63090z(jsonParser);
        boolean zM63083v0 = deserializationContext.m63083v0(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
            String strMo62011h = jsonParser.mo62011h();
            if (zM63083v0) {
                strMo62011h = strMo62011h.toLowerCase();
            }
            tokenBufferM63090z.m65669t2(jsonParser);
            Integer num = (Integer) this.f71053m.get(strMo62011h);
            if (num != null) {
                m64816B(linkedList, num.intValue());
                if (linkedList.size() == 1) {
                    return m64821y(jsonParser, deserializationContext, tokenBufferM63090z, (String) this.f71054n.get(linkedList.get(0)));
                }
            }
            jsonTokenMo62014i = jsonParser.mo62019j1();
        }
        return m64822z(jsonParser, deserializationContext, tokenBufferM63090z, String.format("Cannot deduce unique subtype of %s (%d candidates match)", ClassUtil.m65488G(this.f71076c), Integer.valueOf(linkedList.size())));
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer, com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer, com.fasterxml.jackson.databind.jsontype.TypeDeserializer
    /* JADX INFO: renamed from: g */
    public TypeDeserializer mo64786g(BeanProperty beanProperty) {
        return beanProperty == this.f71077d ? this : new AsDeductionTypeDeserializer(this, beanProperty);
    }
}
