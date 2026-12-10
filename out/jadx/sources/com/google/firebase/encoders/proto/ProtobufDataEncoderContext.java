package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
final class ProtobufDataEncoderContext implements ObjectEncoderContext {

    /* JADX INFO: renamed from: f */
    private static final Charset f90948f = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: g */
    private static final FieldDescriptor f90949g = FieldDescriptor.m84954a(C14170v8.h.f104159W).m84959b(AtProtobuf.m84994b().m84996c(1).m84995a()).m84958a();

    /* JADX INFO: renamed from: h */
    private static final FieldDescriptor f90950h = FieldDescriptor.m84954a("value").m84959b(AtProtobuf.m84994b().m84996c(2).m84995a()).m84958a();

    /* JADX INFO: renamed from: i */
    private static final ObjectEncoder f90951i = new ObjectEncoder() { // from class: com.google.firebase.encoders.proto.a
        @Override // com.google.firebase.encoders.ObjectEncoder
        public final void encode(Object obj, Object obj2) {
            ProtobufDataEncoderContext.m85005r((Map.Entry) obj, (ObjectEncoderContext) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private OutputStream f90952a;

    /* JADX INFO: renamed from: b */
    private final Map f90953b;

    /* JADX INFO: renamed from: c */
    private final Map f90954c;

    /* JADX INFO: renamed from: d */
    private final ObjectEncoder f90955d;

    /* JADX INFO: renamed from: e */
    private final ProtobufValueEncoderContext f90956e = new ProtobufValueEncoderContext(this);

    /* JADX INFO: renamed from: com.google.firebase.encoders.proto.ProtobufDataEncoderContext$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C120511 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90957a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            f90957a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90957a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90957a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    ProtobufDataEncoderContext(OutputStream outputStream, Map map, Map map2, ObjectEncoder objectEncoder) {
        this.f90952a = outputStream;
        this.f90953b = map;
        this.f90954c = map2;
        this.f90955d = objectEncoder;
    }

    /* JADX INFO: renamed from: k */
    private static ByteBuffer m84999k(int i3) {
        return ByteBuffer.allocate(i3).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: l */
    private long m85000l(ObjectEncoder objectEncoder, Object obj) throws IOException {
        LengthCountingOutputStream lengthCountingOutputStream = new LengthCountingOutputStream();
        try {
            OutputStream outputStream = this.f90952a;
            this.f90952a = lengthCountingOutputStream;
            try {
                objectEncoder.encode(obj, this);
                this.f90952a = outputStream;
                long jM84997a = lengthCountingOutputStream.m84997a();
                lengthCountingOutputStream.close();
                return jM84997a;
            } catch (Throwable th) {
                this.f90952a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                lengthCountingOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    private ProtobufDataEncoderContext m85001m(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) throws IOException {
        long jM85000l = m85000l(objectEncoder, obj);
        if (z2 && jM85000l == 0) {
            return this;
        }
        m85006s((m85004q(fieldDescriptor) << 3) | 2);
        m85007t(jM85000l);
        objectEncoder.encode(obj, this);
        return this;
    }

    /* JADX INFO: renamed from: n */
    private ProtobufDataEncoderContext m85002n(ValueEncoder valueEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z2) {
        this.f90956e.m85027b(fieldDescriptor, z2);
        valueEncoder.encode(obj, this.f90956e);
        return this;
    }

    /* JADX INFO: renamed from: p */
    private static Protobuf m85003p(FieldDescriptor fieldDescriptor) {
        Protobuf protobuf = (Protobuf) fieldDescriptor.m84957c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: q */
    private static int m85004q(FieldDescriptor fieldDescriptor) {
        Protobuf protobuf = (Protobuf) fieldDescriptor.m84957c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m85005r(Map.Entry entry, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f90949g, entry.getKey());
        objectEncoderContext.add(f90950h, entry.getValue());
    }

    /* JADX INFO: renamed from: s */
    private void m85006s(int i3) throws IOException {
        while ((i3 & (-128)) != 0) {
            this.f90952a.write((i3 & 127) | 128);
            i3 >>>= 7;
        }
        this.f90952a.write(i3 & 127);
    }

    /* JADX INFO: renamed from: t */
    private void m85007t(long j3) throws IOException {
        while (((-128) & j3) != 0) {
            this.f90952a.write((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        this.f90952a.write(((int) j3) & 127);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d3) {
        return m85008b(fieldDescriptor, d3, true);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj) {
        return m85010d(fieldDescriptor, obj, true);
    }

    /* JADX INFO: renamed from: b */
    ObjectEncoderContext m85008b(FieldDescriptor fieldDescriptor, double d3, boolean z2) throws IOException {
        if (z2 && d3 == 0.0d) {
            return this;
        }
        m85006s((m85004q(fieldDescriptor) << 3) | 1);
        this.f90952a.write(m84999k(8).putDouble(d3).array());
        return this;
    }

    /* JADX INFO: renamed from: c */
    ObjectEncoderContext m85009c(FieldDescriptor fieldDescriptor, float f3, boolean z2) throws IOException {
        if (z2 && f3 == 0.0f) {
            return this;
        }
        m85006s((m85004q(fieldDescriptor) << 3) | 5);
        this.f90952a.write(m84999k(4).putFloat(f3).array());
        return this;
    }

    /* JADX INFO: renamed from: d */
    ObjectEncoderContext m85010d(FieldDescriptor fieldDescriptor, Object obj, boolean z2) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z2 && charSequence.length() == 0) {
                return this;
            }
            m85006s((m85004q(fieldDescriptor) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f90948f);
            m85006s(bytes.length);
            this.f90952a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m85010d(fieldDescriptor, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m85001m(f90951i, fieldDescriptor, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            return m85008b(fieldDescriptor, ((Double) obj).doubleValue(), z2);
        }
        if (obj instanceof Float) {
            return m85009c(fieldDescriptor, ((Float) obj).floatValue(), z2);
        }
        if (obj instanceof Number) {
            return m85014h(fieldDescriptor, ((Number) obj).longValue(), z2);
        }
        if (obj instanceof Boolean) {
            return m85016j(fieldDescriptor, ((Boolean) obj).booleanValue(), z2);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return this;
            }
            m85006s((m85004q(fieldDescriptor) << 3) | 2);
            m85006s(bArr.length);
            this.f90952a.write(bArr);
            return this;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.f90953b.get(obj.getClass());
        if (objectEncoder != null) {
            return m85001m(objectEncoder, fieldDescriptor, obj, z2);
        }
        ValueEncoder valueEncoder = (ValueEncoder) this.f90954c.get(obj.getClass());
        if (valueEncoder != null) {
            return m85002n(valueEncoder, fieldDescriptor, obj, z2);
        }
        if (obj instanceof ProtoEnum) {
            return add(fieldDescriptor, ((ProtoEnum) obj).getNumber());
        }
        return obj instanceof Enum ? add(fieldDescriptor, ((Enum) obj).ordinal()) : m85001m(this.f90955d, fieldDescriptor, obj, z2);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ProtobufDataEncoderContext add(FieldDescriptor fieldDescriptor, int i3) {
        return m85012f(fieldDescriptor, i3, true);
    }

    /* JADX INFO: renamed from: f */
    ProtobufDataEncoderContext m85012f(FieldDescriptor fieldDescriptor, int i3, boolean z2) throws IOException {
        if (z2 && i3 == 0) {
            return this;
        }
        Protobuf protobufM85003p = m85003p(fieldDescriptor);
        int i4 = C120511.f90957a[protobufM85003p.intEncoding().ordinal()];
        if (i4 == 1) {
            m85006s(protobufM85003p.tag() << 3);
            m85006s(i3);
        } else if (i4 == 2) {
            m85006s(protobufM85003p.tag() << 3);
            m85006s((i3 << 1) ^ (i3 >> 31));
        } else if (i4 == 3) {
            m85006s((protobufM85003p.tag() << 3) | 5);
            this.f90952a.write(m84999k(4).putInt(i3).array());
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ProtobufDataEncoderContext add(FieldDescriptor fieldDescriptor, long j3) {
        return m85014h(fieldDescriptor, j3, true);
    }

    /* JADX INFO: renamed from: h */
    ProtobufDataEncoderContext m85014h(FieldDescriptor fieldDescriptor, long j3, boolean z2) throws IOException {
        if (z2 && j3 == 0) {
            return this;
        }
        Protobuf protobufM85003p = m85003p(fieldDescriptor);
        int i3 = C120511.f90957a[protobufM85003p.intEncoding().ordinal()];
        if (i3 == 1) {
            m85006s(protobufM85003p.tag() << 3);
            m85007t(j3);
        } else if (i3 == 2) {
            m85006s(protobufM85003p.tag() << 3);
            m85007t((j3 >> 63) ^ (j3 << 1));
        } else if (i3 == 3) {
            m85006s((protobufM85003p.tag() << 3) | 1);
            this.f90952a.write(m84999k(8).putLong(j3).array());
        }
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ProtobufDataEncoderContext add(FieldDescriptor fieldDescriptor, boolean z2) {
        return m85016j(fieldDescriptor, z2, true);
    }

    /* JADX INFO: renamed from: j */
    ProtobufDataEncoderContext m85016j(FieldDescriptor fieldDescriptor, boolean z2, boolean z3) {
        return m85012f(fieldDescriptor, z2 ? 1 : 0, z3);
    }

    /* JADX INFO: renamed from: o */
    ProtobufDataEncoderContext m85017o(Object obj) {
        if (obj == null) {
            return this;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.f90953b.get(obj.getClass());
        if (objectEncoder != null) {
            objectEncoder.encode(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }
}
