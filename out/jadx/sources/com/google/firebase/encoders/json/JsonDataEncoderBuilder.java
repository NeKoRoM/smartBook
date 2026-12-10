package com.google.firebase.encoders.json;

import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonDataEncoderBuilder implements EncoderConfig<JsonDataEncoderBuilder> {

    /* JADX INFO: renamed from: e */
    private static final ObjectEncoder f90922e = new ObjectEncoder() { // from class: com.google.firebase.encoders.json.a
        @Override // com.google.firebase.encoders.ObjectEncoder
        public final void encode(Object obj, Object obj2) {
            JsonDataEncoderBuilder.m84967k(obj, (ObjectEncoderContext) obj2);
        }
    };

    /* JADX INFO: renamed from: f */
    private static final ValueEncoder f90923f = new ValueEncoder() { // from class: com.google.firebase.encoders.json.b
        @Override // com.google.firebase.encoders.ValueEncoder
        public final void encode(Object obj, Object obj2) {
            ((ValueEncoderContext) obj2).add((String) obj);
        }
    };

    /* JADX INFO: renamed from: g */
    private static final ValueEncoder f90924g = new ValueEncoder() { // from class: com.google.firebase.encoders.json.c
        @Override // com.google.firebase.encoders.ValueEncoder
        public final void encode(Object obj, Object obj2) {
            JsonDataEncoderBuilder.m84969m((Boolean) obj, (ValueEncoderContext) obj2);
        }
    };

    /* JADX INFO: renamed from: h */
    private static final TimestampEncoder f90925h = new TimestampEncoder();

    /* JADX INFO: renamed from: a */
    private final Map f90926a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f90927b = new HashMap();

    /* JADX INFO: renamed from: c */
    private ObjectEncoder f90928c = f90922e;

    /* JADX INFO: renamed from: d */
    private boolean f90929d = false;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class TimestampEncoder implements ValueEncoder<Date> {

        /* JADX INFO: renamed from: a */
        private static final DateFormat f90931a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f90931a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private TimestampEncoder() {
        }

        @Override // com.google.firebase.encoders.ValueEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(Date date, ValueEncoderContext valueEncoderContext) {
            valueEncoderContext.add(f90931a.format(date));
        }
    }

    public JsonDataEncoderBuilder() {
        m84974o(String.class, f90923f);
        m84974o(Boolean.class, f90924g);
        m84974o(Date.class, f90925h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m84967k(Object obj, ObjectEncoderContext objectEncoderContext) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m84969m(Boolean bool, ValueEncoderContext valueEncoderContext) {
        valueEncoderContext.add(bool.booleanValue());
    }

    /* JADX INFO: renamed from: h */
    public DataEncoder m84970h() {
        return new DataEncoder() { // from class: com.google.firebase.encoders.json.JsonDataEncoderBuilder.1
            @Override // com.google.firebase.encoders.DataEncoder
            /* JADX INFO: renamed from: a */
            public String mo84952a(Object obj) {
                StringWriter stringWriter = new StringWriter();
                try {
                    mo84953b(obj, stringWriter);
                } catch (IOException unused) {
                }
                return stringWriter.toString();
            }

            @Override // com.google.firebase.encoders.DataEncoder
            /* JADX INFO: renamed from: b */
            public void mo84953b(Object obj, Writer writer) {
                JsonValueObjectEncoderContext jsonValueObjectEncoderContext = new JsonValueObjectEncoderContext(writer, JsonDataEncoderBuilder.this.f90926a, JsonDataEncoderBuilder.this.f90927b, JsonDataEncoderBuilder.this.f90928c, JsonDataEncoderBuilder.this.f90929d);
                jsonValueObjectEncoderContext.m84983d(obj, false);
                jsonValueObjectEncoderContext.m84992n();
            }
        };
    }

    /* JADX INFO: renamed from: i */
    public JsonDataEncoderBuilder m84971i(Configurator configurator) {
        configurator.configure(this);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public JsonDataEncoderBuilder m84972j(boolean z2) {
        this.f90929d = z2;
        return this;
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public JsonDataEncoderBuilder registerEncoder(Class cls, ObjectEncoder objectEncoder) {
        this.f90926a.put(cls, objectEncoder);
        this.f90927b.remove(cls);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public JsonDataEncoderBuilder m84974o(Class cls, ValueEncoder valueEncoder) {
        this.f90927b.put(cls, valueEncoder);
        this.f90926a.remove(cls);
        return this;
    }
}
