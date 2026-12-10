package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.Versioned;
import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import com.fasterxml.jackson.core.p195io.SegmentedStringWriter;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.Instantiatable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.SerializerFactory;
import com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: loaded from: classes13.dex */
public class ObjectWriter implements Versioned, Serializable {

    /* JADX INFO: renamed from: i */
    protected static final PrettyPrinter f70143i = new MinimalPrettyPrinter();

    /* JADX INFO: renamed from: b */
    protected final SerializationConfig f70144b;

    /* JADX INFO: renamed from: c */
    protected final DefaultSerializerProvider f70145c;

    /* JADX INFO: renamed from: d */
    protected final SerializerFactory f70146d;

    /* JADX INFO: renamed from: f */
    protected final JsonFactory f70147f;

    /* JADX INFO: renamed from: g */
    protected final GeneratorSettings f70148g;

    /* JADX INFO: renamed from: h */
    protected final Prefetch f70149h;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class GeneratorSettings implements Serializable {

        /* JADX INFO: renamed from: g */
        public static final GeneratorSettings f70150g = new GeneratorSettings(null, null, null, null);

        /* JADX INFO: renamed from: b */
        public final PrettyPrinter f70151b;

        /* JADX INFO: renamed from: c */
        public final FormatSchema f70152c;

        /* JADX INFO: renamed from: d */
        public final CharacterEscapes f70153d;

        /* JADX INFO: renamed from: f */
        public final SerializableString f70154f;

        public GeneratorSettings(PrettyPrinter prettyPrinter, FormatSchema formatSchema, CharacterEscapes characterEscapes, SerializableString serializableString) {
            this.f70151b = prettyPrinter;
            this.f70152c = formatSchema;
            this.f70153d = characterEscapes;
            this.f70154f = serializableString;
        }

        /* JADX INFO: renamed from: a */
        public void m63312a(JsonGenerator jsonGenerator) {
            PrettyPrinter prettyPrinter = this.f70151b;
            if (prettyPrinter != null) {
                if (prettyPrinter == ObjectWriter.f70143i) {
                    jsonGenerator.mo61911J(null);
                } else {
                    if (prettyPrinter instanceof Instantiatable) {
                        prettyPrinter = (PrettyPrinter) ((Instantiatable) prettyPrinter).mo62802k();
                    }
                    jsonGenerator.mo61911J(prettyPrinter);
                }
            }
            CharacterEscapes characterEscapes = this.f70153d;
            if (characterEscapes != null) {
                jsonGenerator.mo61965u(characterEscapes);
            }
            FormatSchema formatSchema = this.f70152c;
            if (formatSchema != null) {
                jsonGenerator.mo61918Q(formatSchema);
            }
            SerializableString serializableString = this.f70154f;
            if (serializableString != null) {
                jsonGenerator.mo61912K(serializableString);
            }
        }

        /* JADX INFO: renamed from: b */
        public GeneratorSettings m63313b(PrettyPrinter prettyPrinter) {
            if (prettyPrinter == null) {
                prettyPrinter = ObjectWriter.f70143i;
            }
            return prettyPrinter == this.f70151b ? this : new GeneratorSettings(prettyPrinter, this.f70152c, this.f70153d, this.f70154f);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Prefetch implements Serializable {

        /* JADX INFO: renamed from: f */
        public static final Prefetch f70155f = new Prefetch(null, null, null);

        /* JADX INFO: renamed from: b */
        private final JavaType f70156b;

        /* JADX INFO: renamed from: c */
        private final JsonSerializer f70157c;

        /* JADX INFO: renamed from: d */
        private final TypeSerializer f70158d;

        private Prefetch(JavaType javaType, JsonSerializer jsonSerializer, TypeSerializer typeSerializer) {
            this.f70156b = javaType;
            this.f70157c = jsonSerializer;
            this.f70158d = typeSerializer;
        }

        /* JADX INFO: renamed from: a */
        public Prefetch m63314a(ObjectWriter objectWriter, JavaType javaType) {
            if (javaType == null) {
                return (this.f70156b == null || this.f70157c == null) ? this : new Prefetch(null, null, null);
            }
            if (javaType.equals(this.f70156b)) {
                return this;
            }
            if (javaType.m63106K()) {
                try {
                    return new Prefetch(null, null, objectWriter.m63303d().m63375R(javaType));
                } catch (JsonMappingException e3) {
                    throw new RuntimeJsonMappingException(e3);
                }
            }
            if (objectWriter.m63307j(SerializationFeature.EAGER_SERIALIZER_FETCH)) {
                try {
                    JsonSerializer jsonSerializerM63376S = objectWriter.m63303d().m63376S(javaType, true, null);
                    return jsonSerializerM63376S instanceof TypeWrappedSerializer ? new Prefetch(javaType, null, ((TypeWrappedSerializer) jsonSerializerM63376S).m65148k()) : new Prefetch(javaType, jsonSerializerM63376S, null);
                } catch (DatabindException unused) {
                }
            }
            return new Prefetch(javaType, null, this.f70158d);
        }

        /* JADX INFO: renamed from: b */
        public void m63315b(JsonGenerator jsonGenerator, Object obj, DefaultSerializerProvider defaultSerializerProvider) throws IOException {
            TypeSerializer typeSerializer = this.f70158d;
            if (typeSerializer != null) {
                defaultSerializerProvider.m65046F0(jsonGenerator, obj, this.f70156b, this.f70157c, typeSerializer);
                return;
            }
            JsonSerializer jsonSerializer = this.f70157c;
            if (jsonSerializer != null) {
                defaultSerializerProvider.m65049I0(jsonGenerator, obj, this.f70156b, jsonSerializer);
                return;
            }
            JavaType javaType = this.f70156b;
            if (javaType != null) {
                defaultSerializerProvider.m65048H0(jsonGenerator, obj, javaType);
            } else {
                defaultSerializerProvider.m65047G0(jsonGenerator, obj);
            }
        }
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig) {
        this.f70144b = serializationConfig;
        this.f70145c = objectMapper.f70112k;
        this.f70146d = objectMapper.f70113l;
        this.f70147f = objectMapper.f70104b;
        this.f70148g = GeneratorSettings.f70150g;
        this.f70149h = Prefetch.f70155f;
    }

    protected ObjectWriter(ObjectMapper objectMapper, SerializationConfig serializationConfig, JavaType javaType, PrettyPrinter prettyPrinter) {
        this.f70144b = serializationConfig;
        this.f70145c = objectMapper.f70112k;
        this.f70146d = objectMapper.f70113l;
        this.f70147f = objectMapper.f70104b;
        this.f70148g = prettyPrinter == null ? GeneratorSettings.f70150g : new GeneratorSettings(prettyPrinter, null, null, null);
        if (javaType == null) {
            this.f70149h = Prefetch.f70155f;
        } else if (javaType.m63096A(Object.class)) {
            this.f70149h = Prefetch.f70155f.m63314a(this, javaType);
        } else {
            this.f70149h = Prefetch.f70155f.m63314a(this, javaType.mo63119X());
        }
    }

    protected ObjectWriter(ObjectWriter objectWriter, SerializationConfig serializationConfig, GeneratorSettings generatorSettings, Prefetch prefetch) {
        this.f70144b = serializationConfig;
        this.f70145c = objectWriter.f70145c;
        this.f70146d = objectWriter.f70146d;
        this.f70147f = objectWriter.f70147f;
        this.f70148g = generatorSettings;
        this.f70149h = prefetch;
    }

    /* JADX INFO: renamed from: e */
    private final void m63299e(JsonGenerator jsonGenerator, Object obj) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            this.f70149h.m63315b(jsonGenerator, obj, m63303d());
            try {
                closeable.close();
                jsonGenerator.close();
            } catch (Exception e3) {
                e = e3;
                closeable = null;
                ClassUtil.m65526j(jsonGenerator, closeable, e);
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: a */
    protected final void m63300a(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    /* JADX INFO: renamed from: b */
    protected final JsonGenerator m63301b(JsonGenerator jsonGenerator) {
        this.f70144b.m63352j0(jsonGenerator);
        this.f70148g.m63312a(jsonGenerator);
        return jsonGenerator;
    }

    /* JADX INFO: renamed from: c */
    protected ObjectWriter m63302c(GeneratorSettings generatorSettings, Prefetch prefetch) {
        return (this.f70148g == generatorSettings && this.f70149h == prefetch) ? this : new ObjectWriter(this, this.f70144b, generatorSettings, prefetch);
    }

    /* JADX INFO: renamed from: d */
    protected DefaultSerializerProvider m63303d() {
        return this.f70145c.mo65045E0(this.f70144b, this.f70146d);
    }

    /* JADX INFO: renamed from: f */
    protected final void m63304f(JsonGenerator jsonGenerator, Object obj) throws IOException {
        if (this.f70144b.m63354l0(SerializationFeature.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            m63299e(jsonGenerator, obj);
            return;
        }
        try {
            this.f70149h.m63315b(jsonGenerator, obj, m63303d());
            jsonGenerator.close();
        } catch (Exception e3) {
            ClassUtil.m65528k(jsonGenerator, e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public JsonGenerator m63305g(OutputStream outputStream, JsonEncoding jsonEncoding) {
        m63300a("out", outputStream);
        return m63301b(this.f70147f.m61888r(outputStream, jsonEncoding));
    }

    /* JADX INFO: renamed from: i */
    public JsonGenerator m63306i(Writer writer) {
        m63300a("w", writer);
        return m63301b(this.f70147f.m61889s(writer));
    }

    /* JADX INFO: renamed from: j */
    public boolean m63307j(SerializationFeature serializationFeature) {
        return this.f70144b.m63354l0(serializationFeature);
    }

    /* JADX INFO: renamed from: k */
    public ObjectWriter m63308k(PrettyPrinter prettyPrinter) {
        return m63302c(this.f70148g.m63313b(prettyPrinter), this.f70149h);
    }

    /* JADX INFO: renamed from: m */
    public ObjectWriter m63309m() {
        return m63308k(this.f70144b.m63350g0());
    }

    /* JADX INFO: renamed from: n */
    public byte[] m63310n(Object obj) throws JsonProcessingException {
        try {
            ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder(this.f70147f.m61885o());
            try {
                m63304f(m63305g(byteArrayBuilder, JsonEncoding.UTF8), obj);
                byte[] bArrM62800n = byteArrayBuilder.m62800n();
                byteArrayBuilder.release();
                byteArrayBuilder.close();
                return bArrM62800n;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        byteArrayBuilder.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw JsonMappingException.m63146o(e4);
        }
    }

    /* JADX INFO: renamed from: o */
    public String m63311o(Object obj) throws JsonProcessingException {
        SegmentedStringWriter segmentedStringWriter = new SegmentedStringWriter(this.f70147f.m61885o());
        try {
            m63304f(m63306i(segmentedStringWriter), obj);
            return segmentedStringWriter.m62328a();
        } catch (JsonProcessingException e3) {
            throw e3;
        } catch (IOException e4) {
            throw JsonMappingException.m63146o(e4);
        }
    }
}
