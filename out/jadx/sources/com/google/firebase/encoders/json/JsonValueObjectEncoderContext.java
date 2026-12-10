package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {

    /* JADX INFO: renamed from: a */
    private JsonValueObjectEncoderContext f90932a = null;

    /* JADX INFO: renamed from: b */
    private boolean f90933b = true;

    /* JADX INFO: renamed from: c */
    private final JsonWriter f90934c;

    /* JADX INFO: renamed from: d */
    private final Map f90935d;

    /* JADX INFO: renamed from: e */
    private final Map f90936e;

    /* JADX INFO: renamed from: f */
    private final ObjectEncoder f90937f;

    /* JADX INFO: renamed from: g */
    private final boolean f90938g;

    JsonValueObjectEncoderContext(Writer writer, Map map, Map map2, ObjectEncoder objectEncoder, boolean z2) {
        this.f90934c = new JsonWriter(writer);
        this.f90935d = map;
        this.f90936e = map2;
        this.f90937f = objectEncoder;
        this.f90938g = z2;
    }

    /* JADX INFO: renamed from: m */
    private boolean m84976m(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* JADX INFO: renamed from: p */
    private JsonValueObjectEncoderContext m84977p(String str, Object obj) throws IOException {
        m84979r();
        this.f90934c.name(str);
        if (obj != null) {
            return m84983d(obj, false);
        }
        this.f90934c.nullValue();
        return this;
    }

    /* JADX INFO: renamed from: q */
    private JsonValueObjectEncoderContext m84978q(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m84979r();
        this.f90934c.name(str);
        return m84983d(obj, false);
    }

    /* JADX INFO: renamed from: r */
    private void m84979r() throws IOException {
        if (!this.f90933b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        JsonValueObjectEncoderContext jsonValueObjectEncoderContext = this.f90932a;
        if (jsonValueObjectEncoderContext != null) {
            jsonValueObjectEncoderContext.m84979r();
            this.f90932a.f90933b = false;
            this.f90932a = null;
            this.f90934c.endObject();
        }
    }

    /* JADX INFO: renamed from: a */
    public JsonValueObjectEncoderContext m84980a(double d3) throws IOException {
        m84979r();
        this.f90934c.value(d3);
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d3) {
        return m84985f(fieldDescriptor.m84956b(), d3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, int i3) {
        return m84986g(fieldDescriptor.m84956b(), i3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, long j3) {
        return m84987h(fieldDescriptor.m84956b(), j3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj) {
        return m84988i(fieldDescriptor.m84956b(), obj);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, boolean z2) {
        return m84989j(fieldDescriptor.m84956b(), z2);
    }

    /* JADX INFO: renamed from: b */
    public JsonValueObjectEncoderContext m84981b(int i3) throws IOException {
        m84979r();
        this.f90934c.value(i3);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public JsonValueObjectEncoderContext m84982c(long j3) throws IOException {
        m84979r();
        this.f90934c.value(j3);
        return this;
    }

    /* JADX INFO: renamed from: d */
    JsonValueObjectEncoderContext m84983d(Object obj, boolean z2) {
        int i3 = 0;
        if (z2 && m84976m(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f90934c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f90934c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f90934c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m84983d(it.next(), false);
                }
                this.f90934c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f90934c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m84988i((String) key, entry.getValue());
                    } catch (ClassCastException e3) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e3);
                    }
                }
                this.f90934c.endObject();
                return this;
            }
            ObjectEncoder objectEncoder = (ObjectEncoder) this.f90935d.get(obj.getClass());
            if (objectEncoder != null) {
                return m84993o(objectEncoder, obj, z2);
            }
            ValueEncoder valueEncoder = (ValueEncoder) this.f90936e.get(obj.getClass());
            if (valueEncoder != null) {
                valueEncoder.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m84993o(this.f90937f, obj, z2);
            }
            if (obj instanceof NumberedEnum) {
                m84981b(((NumberedEnum) obj).getNumber());
            } else {
                add(((Enum) obj).name());
            }
            return this;
        }
        if (obj instanceof byte[]) {
            return m84991l((byte[]) obj);
        }
        this.f90934c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i3 < length) {
                this.f90934c.value(iArr[i3]);
                i3++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i3 < length2) {
                m84982c(jArr[i3]);
                i3++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i3 < length3) {
                this.f90934c.value(dArr[i3]);
                i3++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i3 < length4) {
                this.f90934c.value(zArr[i3]);
                i3++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m84983d(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m84983d(obj2, false);
            }
        }
        this.f90934c.endArray();
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JsonValueObjectEncoderContext add(String str) throws IOException {
        m84979r();
        this.f90934c.value(str);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public JsonValueObjectEncoderContext m84985f(String str, double d3) throws IOException {
        m84979r();
        this.f90934c.name(str);
        return m84980a(d3);
    }

    /* JADX INFO: renamed from: g */
    public JsonValueObjectEncoderContext m84986g(String str, int i3) throws IOException {
        m84979r();
        this.f90934c.name(str);
        return m84981b(i3);
    }

    /* JADX INFO: renamed from: h */
    public JsonValueObjectEncoderContext m84987h(String str, long j3) throws IOException {
        m84979r();
        this.f90934c.name(str);
        return m84982c(j3);
    }

    /* JADX INFO: renamed from: i */
    public JsonValueObjectEncoderContext m84988i(String str, Object obj) {
        return this.f90938g ? m84978q(str, obj) : m84977p(str, obj);
    }

    /* JADX INFO: renamed from: j */
    public JsonValueObjectEncoderContext m84989j(String str, boolean z2) throws IOException {
        m84979r();
        this.f90934c.name(str);
        return add(z2);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public JsonValueObjectEncoderContext add(boolean z2) throws IOException {
        m84979r();
        this.f90934c.value(z2);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public JsonValueObjectEncoderContext m84991l(byte[] bArr) throws IOException {
        m84979r();
        if (bArr == null) {
            this.f90934c.nullValue();
        } else {
            this.f90934c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    void m84992n() {
        m84979r();
        this.f90934c.flush();
    }

    /* JADX INFO: renamed from: o */
    JsonValueObjectEncoderContext m84993o(ObjectEncoder objectEncoder, Object obj, boolean z2) throws IOException {
        if (!z2) {
            this.f90934c.beginObject();
        }
        objectEncoder.encode(obj, this);
        if (!z2) {
            this.f90934c.endObject();
        }
        return this;
    }
}
