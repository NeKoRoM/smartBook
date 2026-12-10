package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TypeBase extends JavaType implements JsonSerializable {

    /* JADX INFO: renamed from: l */
    private static final TypeBindings f71439l = TypeBindings.m65397j();

    /* JADX INFO: renamed from: m */
    private static final JavaType[] f71440m = new JavaType[0];

    /* JADX INFO: renamed from: h */
    protected final JavaType f71441h;

    /* JADX INFO: renamed from: i */
    protected final JavaType[] f71442i;

    /* JADX INFO: renamed from: j */
    protected final TypeBindings f71443j;

    /* JADX INFO: renamed from: k */
    volatile transient String f71444k;

    protected TypeBase(Class cls, TypeBindings typeBindings, JavaType javaType, JavaType[] javaTypeArr, int i3, Object obj, Object obj2, boolean z2) {
        super(cls, i3, obj, obj2, z2);
        this.f71443j = typeBindings == null ? f71439l : typeBindings;
        this.f71441h = javaType;
        this.f71442i = javaTypeArr;
    }

    /* JADX INFO: renamed from: a0 */
    protected static StringBuilder m65388a0(Class cls, StringBuilder sb, boolean z2) {
        if (!cls.isPrimitive()) {
            sb.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = name.charAt(i3);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb.append(cCharAt);
            }
            if (z2) {
                sb.append(';');
            }
        } else if (cls == Boolean.TYPE) {
            sb.append('Z');
        } else if (cls == Byte.TYPE) {
            sb.append('B');
        } else if (cls == Short.TYPE) {
            sb.append('S');
        } else if (cls == Character.TYPE) {
            sb.append('C');
        } else if (cls == Integer.TYPE) {
            sb.append('I');
        } else if (cls == Long.TYPE) {
            sb.append('J');
        } else if (cls == Float.TYPE) {
            sb.append('F');
        } else if (cls == Double.TYPE) {
            sb.append('D');
        } else {
            if (cls != Void.TYPE) {
                throw new IllegalStateException("Unrecognized primitive type: " + cls.getName());
            }
            sb.append('V');
        }
        return sb;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        WritableTypeId writableTypeId = new WritableTypeId(this, JsonToken.VALUE_STRING);
        typeSerializer.mo64810g(jsonGenerator, writableTypeId);
        mo63174e(jsonGenerator, serializerProvider);
        typeSerializer.mo64811h(jsonGenerator, writableTypeId);
    }

    /* JADX INFO: renamed from: b0 */
    protected boolean m65389b0(int i3) {
        return this.f70046b.getTypeParameters().length == i3;
    }

    /* JADX INFO: renamed from: c0 */
    protected String mo65345c0() {
        return this.f70046b.getName();
    }

    @Override // com.fasterxml.jackson.core.type.ResolvedType
    /* JADX INFO: renamed from: d */
    public String mo62773d() {
        String str = this.f71444k;
        return str == null ? mo65345c0() : str;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        jsonGenerator.mo61914K1(mo62773d());
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: f */
    public JavaType mo63122f(int i3) {
        return this.f71443j.m65400m(i3);
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: g */
    public int mo63123g() {
        return this.f71443j.m65404q();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: j */
    public final JavaType mo63125j(Class cls) {
        JavaType javaTypeMo63125j;
        JavaType[] javaTypeArr;
        if (cls == this.f70046b) {
            return this;
        }
        if (cls.isInterface() && (javaTypeArr = this.f71442i) != null) {
            int length = javaTypeArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                JavaType javaTypeMo63125j2 = this.f71442i[i3].mo63125j(cls);
                if (javaTypeMo63125j2 != null) {
                    return javaTypeMo63125j2;
                }
            }
        }
        JavaType javaType = this.f71441h;
        if (javaType == null || (javaTypeMo63125j = javaType.mo63125j(cls)) == null) {
            return null;
        }
        return javaTypeMo63125j;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: k */
    public TypeBindings mo63126k() {
        return this.f71443j;
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: q */
    public List mo63131q() {
        int length;
        JavaType[] javaTypeArr = this.f71442i;
        if (javaTypeArr != null && (length = javaTypeArr.length) != 0) {
            return length != 1 ? Arrays.asList(javaTypeArr) : Collections.singletonList(javaTypeArr[0]);
        }
        return Collections.emptyList();
    }

    @Override // com.fasterxml.jackson.databind.JavaType
    /* JADX INFO: renamed from: u */
    public JavaType mo63135u() {
        return this.f71441h;
    }
}
