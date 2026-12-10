package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public abstract class PropertySerializerMap {

    /* JADX INFO: renamed from: a */
    protected final boolean f71254a;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class Double extends PropertySerializerMap {

        /* JADX INFO: renamed from: b */
        private final Class f71255b;

        /* JADX INFO: renamed from: c */
        private final Class f71256c;

        /* JADX INFO: renamed from: d */
        private final JsonSerializer f71257d;

        /* JADX INFO: renamed from: e */
        private final JsonSerializer f71258e;

        public Double(PropertySerializerMap propertySerializerMap, Class cls, JsonSerializer jsonSerializer, Class cls2, JsonSerializer jsonSerializer2) {
            super(propertySerializerMap);
            this.f71255b = cls;
            this.f71257d = jsonSerializer;
            this.f71256c = cls2;
            this.f71258e = jsonSerializer2;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: i */
        public PropertySerializerMap mo65124i(Class cls, JsonSerializer jsonSerializer) {
            return new Multi(this, new TypeAndSerializer[]{new TypeAndSerializer(this.f71255b, this.f71257d), new TypeAndSerializer(this.f71256c, this.f71258e), new TypeAndSerializer(cls, jsonSerializer)});
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: j */
        public JsonSerializer mo65125j(Class cls) {
            if (cls == this.f71255b) {
                return this.f71257d;
            }
            if (cls == this.f71256c) {
                return this.f71258e;
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Empty extends PropertySerializerMap {

        /* JADX INFO: renamed from: b */
        public static final Empty f71259b = new Empty(false);

        /* JADX INFO: renamed from: c */
        public static final Empty f71260c = new Empty(true);

        protected Empty(boolean z2) {
            super(z2);
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: i */
        public PropertySerializerMap mo65124i(Class cls, JsonSerializer jsonSerializer) {
            return new Single(this, cls, jsonSerializer);
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: j */
        public JsonSerializer mo65125j(Class cls) {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class Multi extends PropertySerializerMap {

        /* JADX INFO: renamed from: b */
        private final TypeAndSerializer[] f71261b;

        public Multi(PropertySerializerMap propertySerializerMap, TypeAndSerializer[] typeAndSerializerArr) {
            super(propertySerializerMap);
            this.f71261b = typeAndSerializerArr;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: i */
        public PropertySerializerMap mo65124i(Class cls, JsonSerializer jsonSerializer) {
            TypeAndSerializer[] typeAndSerializerArr = this.f71261b;
            int length = typeAndSerializerArr.length;
            if (length == 8) {
                return this.f71254a ? new Single(this, cls, jsonSerializer) : this;
            }
            TypeAndSerializer[] typeAndSerializerArr2 = (TypeAndSerializer[]) Arrays.copyOf(typeAndSerializerArr, length + 1);
            typeAndSerializerArr2[length] = new TypeAndSerializer(cls, jsonSerializer);
            return new Multi(this, typeAndSerializerArr2);
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: j */
        public JsonSerializer mo65125j(Class cls) {
            TypeAndSerializer[] typeAndSerializerArr = this.f71261b;
            TypeAndSerializer typeAndSerializer = typeAndSerializerArr[0];
            if (typeAndSerializer.f71266a == cls) {
                return typeAndSerializer.f71267b;
            }
            TypeAndSerializer typeAndSerializer2 = typeAndSerializerArr[1];
            if (typeAndSerializer2.f71266a == cls) {
                return typeAndSerializer2.f71267b;
            }
            TypeAndSerializer typeAndSerializer3 = typeAndSerializerArr[2];
            if (typeAndSerializer3.f71266a == cls) {
                return typeAndSerializer3.f71267b;
            }
            switch (typeAndSerializerArr.length) {
                case 8:
                    TypeAndSerializer typeAndSerializer4 = typeAndSerializerArr[7];
                    if (typeAndSerializer4.f71266a == cls) {
                        return typeAndSerializer4.f71267b;
                    }
                case 7:
                    TypeAndSerializer typeAndSerializer5 = typeAndSerializerArr[6];
                    if (typeAndSerializer5.f71266a == cls) {
                        return typeAndSerializer5.f71267b;
                    }
                case 6:
                    TypeAndSerializer typeAndSerializer6 = typeAndSerializerArr[5];
                    if (typeAndSerializer6.f71266a == cls) {
                        return typeAndSerializer6.f71267b;
                    }
                case 5:
                    TypeAndSerializer typeAndSerializer7 = typeAndSerializerArr[4];
                    if (typeAndSerializer7.f71266a == cls) {
                        return typeAndSerializer7.f71267b;
                    }
                case 4:
                    TypeAndSerializer typeAndSerializer8 = typeAndSerializerArr[3];
                    if (typeAndSerializer8.f71266a == cls) {
                        return typeAndSerializer8.f71267b;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class SerializerAndMapResult {

        /* JADX INFO: renamed from: a */
        public final JsonSerializer f71262a;

        /* JADX INFO: renamed from: b */
        public final PropertySerializerMap f71263b;

        public SerializerAndMapResult(JsonSerializer jsonSerializer, PropertySerializerMap propertySerializerMap) {
            this.f71262a = jsonSerializer;
            this.f71263b = propertySerializerMap;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class Single extends PropertySerializerMap {

        /* JADX INFO: renamed from: b */
        private final Class f71264b;

        /* JADX INFO: renamed from: c */
        private final JsonSerializer f71265c;

        public Single(PropertySerializerMap propertySerializerMap, Class cls, JsonSerializer jsonSerializer) {
            super(propertySerializerMap);
            this.f71264b = cls;
            this.f71265c = jsonSerializer;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: i */
        public PropertySerializerMap mo65124i(Class cls, JsonSerializer jsonSerializer) {
            return new Double(this, this.f71264b, this.f71265c, cls, jsonSerializer);
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap
        /* JADX INFO: renamed from: j */
        public JsonSerializer mo65125j(Class cls) {
            if (cls == this.f71264b) {
                return this.f71265c;
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class TypeAndSerializer {

        /* JADX INFO: renamed from: a */
        public final Class f71266a;

        /* JADX INFO: renamed from: b */
        public final JsonSerializer f71267b;

        public TypeAndSerializer(Class cls, JsonSerializer jsonSerializer) {
            this.f71266a = cls;
            this.f71267b = jsonSerializer;
        }
    }

    protected PropertySerializerMap(PropertySerializerMap propertySerializerMap) {
        this.f71254a = propertySerializerMap.f71254a;
    }

    protected PropertySerializerMap(boolean z2) {
        this.f71254a = z2;
    }

    /* JADX INFO: renamed from: c */
    public static PropertySerializerMap m65116c() {
        return Empty.f71259b;
    }

    /* JADX INFO: renamed from: a */
    public final SerializerAndMapResult m65117a(JavaType javaType, JsonSerializer jsonSerializer) {
        return new SerializerAndMapResult(jsonSerializer, mo65124i(javaType.m63133s(), jsonSerializer));
    }

    /* JADX INFO: renamed from: b */
    public final SerializerAndMapResult m65118b(Class cls, JsonSerializer jsonSerializer) {
        return new SerializerAndMapResult(jsonSerializer, mo65124i(cls, jsonSerializer));
    }

    /* JADX INFO: renamed from: d */
    public final SerializerAndMapResult m65119d(Class cls, SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM63369L = serializerProvider.m63369L(cls, beanProperty);
        return new SerializerAndMapResult(jsonSerializerM63369L, mo65124i(cls, jsonSerializerM63369L));
    }

    /* JADX INFO: renamed from: e */
    public final SerializerAndMapResult m65120e(JavaType javaType, SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM63373P = serializerProvider.m63373P(javaType, beanProperty);
        return new SerializerAndMapResult(jsonSerializerM63373P, mo65124i(javaType.m63133s(), jsonSerializerM63373P));
    }

    /* JADX INFO: renamed from: f */
    public final SerializerAndMapResult m65121f(Class cls, SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM63374Q = serializerProvider.m63374Q(cls, beanProperty);
        return new SerializerAndMapResult(jsonSerializerM63374Q, mo65124i(cls, jsonSerializerM63374Q));
    }

    /* JADX INFO: renamed from: g */
    public final SerializerAndMapResult m65122g(JavaType javaType, SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM63366I = serializerProvider.m63366I(javaType, beanProperty);
        return new SerializerAndMapResult(jsonSerializerM63366I, mo65124i(javaType.m63133s(), jsonSerializerM63366I));
    }

    /* JADX INFO: renamed from: h */
    public final SerializerAndMapResult m65123h(Class cls, SerializerProvider serializerProvider, BeanProperty beanProperty) {
        JsonSerializer jsonSerializerM63367J = serializerProvider.m63367J(cls, beanProperty);
        return new SerializerAndMapResult(jsonSerializerM63367J, mo65124i(cls, jsonSerializerM63367J));
    }

    /* JADX INFO: renamed from: i */
    public abstract PropertySerializerMap mo65124i(Class cls, JsonSerializer jsonSerializer);

    /* JADX INFO: renamed from: j */
    public abstract JsonSerializer mo65125j(Class cls);
}
