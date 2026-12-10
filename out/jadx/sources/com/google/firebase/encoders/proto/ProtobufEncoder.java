package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ProtobufEncoder {

    /* JADX INFO: renamed from: a */
    private final Map f90958a;

    /* JADX INFO: renamed from: b */
    private final Map f90959b;

    /* JADX INFO: renamed from: c */
    private final ObjectEncoder f90960c;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Builder implements EncoderConfig<Builder> {

        /* JADX INFO: renamed from: d */
        private static final ObjectEncoder f90961d = new ObjectEncoder() { // from class: com.google.firebase.encoders.proto.b
            @Override // com.google.firebase.encoders.ObjectEncoder
            public final void encode(Object obj, Object obj2) {
                ProtobufEncoder.Builder.m85022d(obj, (ObjectEncoderContext) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        private final Map f90962a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final Map f90963b = new HashMap();

        /* JADX INFO: renamed from: c */
        private ObjectEncoder f90964c = f90961d;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m85022d(Object obj, ObjectEncoderContext objectEncoderContext) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        /* JADX INFO: renamed from: b */
        public ProtobufEncoder m85023b() {
            return new ProtobufEncoder(new HashMap(this.f90962a), new HashMap(this.f90963b), this.f90964c);
        }

        /* JADX INFO: renamed from: c */
        public Builder m85024c(Configurator configurator) {
            configurator.configure(this);
            return this;
        }

        @Override // com.google.firebase.encoders.config.EncoderConfig
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder registerEncoder(Class cls, ObjectEncoder objectEncoder) {
            this.f90962a.put(cls, objectEncoder);
            this.f90963b.remove(cls);
            return this;
        }
    }

    ProtobufEncoder(Map map, Map map2, ObjectEncoder objectEncoder) {
        this.f90958a = map;
        this.f90959b = map2;
        this.f90960c = objectEncoder;
    }

    /* JADX INFO: renamed from: a */
    public static Builder m85018a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public void m85019b(Object obj, OutputStream outputStream) {
        new ProtobufDataEncoderContext(outputStream, this.f90958a, this.f90959b, this.f90960c).m85017o(obj);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m85020c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m85019b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
