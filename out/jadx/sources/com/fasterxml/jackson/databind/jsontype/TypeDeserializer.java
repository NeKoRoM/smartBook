package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeDeserializer {

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.TypeDeserializer$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C95151 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71050a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f71050a = iArr;
            try {
                iArr[JsonToken.VALUE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71050a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71050a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71050a[JsonToken.VALUE_TRUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71050a[JsonToken.VALUE_FALSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m64780a(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) {
        return m64781b(jsonParser, deserializationContext, javaType.m63133s());
    }

    /* JADX INFO: renamed from: b */
    public static Object m64781b(JsonParser jsonParser, DeserializationContext deserializationContext, Class cls) {
        JsonToken jsonTokenMo62014i = jsonParser.mo62014i();
        if (jsonTokenMo62014i == null) {
            return null;
        }
        int i3 = C95151.f71050a[jsonTokenMo62014i.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 == 5 && cls.isAssignableFrom(Boolean.class)) {
                            return Boolean.FALSE;
                        }
                    } else if (cls.isAssignableFrom(Boolean.class)) {
                        return Boolean.TRUE;
                    }
                } else if (cls.isAssignableFrom(Double.class)) {
                    return Double.valueOf(jsonParser.mo62039v());
                }
            } else if (cls.isAssignableFrom(Integer.class)) {
                return Integer.valueOf(jsonParser.mo61990J());
            }
        } else if (cls.isAssignableFrom(String.class)) {
            return jsonParser.mo62018j0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo64782c(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: d */
    public abstract Object mo64783d(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: e */
    public abstract Object mo64784e(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: f */
    public abstract Object mo64785f(JsonParser jsonParser, DeserializationContext deserializationContext);

    /* JADX INFO: renamed from: g */
    public abstract TypeDeserializer mo64786g(BeanProperty beanProperty);

    /* JADX INFO: renamed from: i */
    public abstract Class mo64787i();

    /* JADX INFO: renamed from: j */
    public abstract String mo64788j();

    /* JADX INFO: renamed from: k */
    public abstract TypeIdResolver mo64789k();

    /* JADX INFO: renamed from: m */
    public abstract JsonTypeInfo.EnumC9477As mo64790m();

    /* JADX INFO: renamed from: n */
    public boolean mo64791n() {
        return mo64787i() != null;
    }
}
