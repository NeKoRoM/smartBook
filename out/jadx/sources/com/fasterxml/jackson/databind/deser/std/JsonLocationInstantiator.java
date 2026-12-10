package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.p195io.ContentReference;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.CreatorProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;

/* JADX INFO: loaded from: classes11.dex */
public class JsonLocationInstantiator extends ValueInstantiator.Base {
    public JsonLocationInstantiator() {
        super(JsonLocation.class);
    }

    /* JADX INFO: renamed from: I */
    private static final int m64125I(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Number) obj).intValue();
    }

    /* JADX INFO: renamed from: J */
    private static final long m64126J(Object obj) {
        if (obj == null) {
            return 0L;
        }
        return ((Number) obj).longValue();
    }

    /* JADX INFO: renamed from: K */
    private static CreatorProperty m64127K(String str, JavaType javaType, int i3) {
        return CreatorProperty.m63765R(PropertyName.m63329a(str), javaType, null, null, null, null, i3, null, PropertyMetadata.f70159j);
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: G */
    public SettableBeanProperty[] mo63869G(DeserializationConfig deserializationConfig) {
        JavaType javaTypeM63506e = deserializationConfig.m63506e(Integer.TYPE);
        JavaType javaTypeM63506e2 = deserializationConfig.m63506e(Long.TYPE);
        return new SettableBeanProperty[]{m64127K("sourceRef", deserializationConfig.m63506e(Object.class), 0), m64127K("byteOffset", javaTypeM63506e2, 1), m64127K("charOffset", javaTypeM63506e2, 2), m64127K("lineNr", javaTypeM63506e, 3), m64127K("columnNr", javaTypeM63506e, 4)};
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: g */
    public boolean mo63877g() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: w */
    public Object mo63891w(DeserializationContext deserializationContext, Object[] objArr) {
        return new JsonLocation(ContentReference.m62237q(objArr[0]), m64126J(objArr[1]), m64126J(objArr[2]), m64125I(objArr[3]), m64125I(objArr[4]));
    }
}
