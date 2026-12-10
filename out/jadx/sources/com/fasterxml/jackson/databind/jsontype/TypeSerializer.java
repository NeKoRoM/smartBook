package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.BeanProperty;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TypeSerializer {

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.jsontype.TypeSerializer$1 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C95161 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71051a;

        static {
            int[] iArr = new int[JsonTypeInfo.EnumC9477As.values().length];
            f71051a = iArr;
            try {
                iArr[JsonTypeInfo.EnumC9477As.EXISTING_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71051a[JsonTypeInfo.EnumC9477As.EXTERNAL_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71051a[JsonTypeInfo.EnumC9477As.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71051a[JsonTypeInfo.EnumC9477As.WRAPPER_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71051a[JsonTypeInfo.EnumC9477As.WRAPPER_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract TypeSerializer mo64804a(BeanProperty beanProperty);

    /* JADX INFO: renamed from: b */
    public abstract String mo64805b();

    /* JADX INFO: renamed from: c */
    public abstract JsonTypeInfo.EnumC9477As mo64806c();

    /* JADX INFO: renamed from: d */
    public WritableTypeId m64807d(Object obj, JsonToken jsonToken) {
        WritableTypeId writableTypeId = new WritableTypeId(obj, jsonToken);
        int i3 = C95161.f71051a[mo64806c().ordinal()];
        if (i3 == 1) {
            writableTypeId.f69906e = WritableTypeId.Inclusion.PAYLOAD_PROPERTY;
            writableTypeId.f69905d = mo64805b();
        } else if (i3 == 2) {
            writableTypeId.f69906e = WritableTypeId.Inclusion.PARENT_PROPERTY;
            writableTypeId.f69905d = mo64805b();
        } else if (i3 == 3) {
            writableTypeId.f69906e = WritableTypeId.Inclusion.METADATA_PROPERTY;
            writableTypeId.f69905d = mo64805b();
        } else if (i3 == 4) {
            writableTypeId.f69906e = WritableTypeId.Inclusion.WRAPPER_ARRAY;
        } else if (i3 != 5) {
            VersionUtil.m62855c();
        } else {
            writableTypeId.f69906e = WritableTypeId.Inclusion.WRAPPER_OBJECT;
        }
        return writableTypeId;
    }

    /* JADX INFO: renamed from: e */
    public WritableTypeId m64808e(Object obj, JsonToken jsonToken, Object obj2) {
        WritableTypeId writableTypeIdM64807d = m64807d(obj, jsonToken);
        writableTypeIdM64807d.f69904c = obj2;
        return writableTypeIdM64807d;
    }

    /* JADX INFO: renamed from: f */
    public WritableTypeId m64809f(Object obj, Class cls, JsonToken jsonToken) {
        WritableTypeId writableTypeIdM64807d = m64807d(obj, jsonToken);
        writableTypeIdM64807d.f69903b = cls;
        return writableTypeIdM64807d;
    }

    /* JADX INFO: renamed from: g */
    public abstract WritableTypeId mo64810g(JsonGenerator jsonGenerator, WritableTypeId writableTypeId);

    /* JADX INFO: renamed from: h */
    public abstract WritableTypeId mo64811h(JsonGenerator jsonGenerator, WritableTypeId writableTypeId);
}
