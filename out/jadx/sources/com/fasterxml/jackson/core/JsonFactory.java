package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.core.json.ReaderBasedJsonParser;
import com.fasterxml.jackson.core.json.UTF8JsonGenerator;
import com.fasterxml.jackson.core.json.WriterBasedJsonGenerator;
import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import com.fasterxml.jackson.core.p195io.ContentReference;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.p195io.InputDecorator;
import com.fasterxml.jackson.core.p195io.OutputDecorator;
import com.fasterxml.jackson.core.p195io.UTF8Writer;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.BufferRecyclers;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.JacksonFeature;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;

/* JADX INFO: loaded from: classes13.dex */
public class JsonFactory extends TokenStreamFactory implements Versioned, Serializable {

    /* JADX INFO: renamed from: o */
    protected static final int f69381o = Feature.m61897c();

    /* JADX INFO: renamed from: p */
    protected static final int f69382p = JsonParser.Feature.m62048a();

    /* JADX INFO: renamed from: q */
    protected static final int f69383q = JsonGenerator.Feature.m61975a();

    /* JADX INFO: renamed from: r */
    public static final SerializableString f69384r = DefaultPrettyPrinter.f69932j;

    /* JADX INFO: renamed from: b */
    protected final transient CharsToNameCanonicalizer f69385b;

    /* JADX INFO: renamed from: c */
    protected final transient ByteQuadsCanonicalizer f69386c;

    /* JADX INFO: renamed from: d */
    protected int f69387d;

    /* JADX INFO: renamed from: f */
    protected int f69388f;

    /* JADX INFO: renamed from: g */
    protected int f69389g;

    /* JADX INFO: renamed from: h */
    protected ObjectCodec f69390h;

    /* JADX INFO: renamed from: i */
    protected CharacterEscapes f69391i;

    /* JADX INFO: renamed from: j */
    protected InputDecorator f69392j;

    /* JADX INFO: renamed from: k */
    protected OutputDecorator f69393k;

    /* JADX INFO: renamed from: l */
    protected SerializableString f69394l;

    /* JADX INFO: renamed from: m */
    protected int f69395m;

    /* JADX INFO: renamed from: n */
    protected final char f69396n;

    /* JADX INFO: loaded from: classes9.dex */
    public enum Feature implements JacksonFeature {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);


        /* JADX INFO: renamed from: b */
        private final boolean f69402b;

        Feature(boolean z2) {
            this.f69402b = z2;
        }

        /* JADX INFO: renamed from: c */
        public static int m61897c() {
            int iMo61898a = 0;
            for (Feature feature : values()) {
                if (feature.mo61899b()) {
                    iMo61898a |= feature.mo61898a();
                }
            }
            return iMo61898a;
        }

        @Override // com.fasterxml.jackson.core.util.JacksonFeature
        /* JADX INFO: renamed from: a */
        public int mo61898a() {
            return 1 << ordinal();
        }

        @Override // com.fasterxml.jackson.core.util.JacksonFeature
        /* JADX INFO: renamed from: b */
        public boolean mo61899b() {
            return this.f69402b;
        }

        /* JADX INFO: renamed from: d */
        public boolean m61900d(int i3) {
            return (i3 & mo61898a()) != 0;
        }
    }

    public JsonFactory() {
        this(null);
    }

    public JsonFactory(ObjectCodec objectCodec) {
        this.f69385b = CharsToNameCanonicalizer.m62756j();
        this.f69386c = ByteQuadsCanonicalizer.m62730u();
        this.f69387d = f69381o;
        this.f69388f = f69382p;
        this.f69389g = f69383q;
        this.f69394l = f69384r;
        this.f69390h = objectCodec;
        this.f69396n = '\"';
    }

    /* JADX INFO: renamed from: a */
    protected ContentReference m61873a(Object obj) {
        return ContentReference.m62236j(!m61886p(), obj);
    }

    /* JADX INFO: renamed from: b */
    protected IOContext m61874b(ContentReference contentReference, boolean z2) {
        if (contentReference == null) {
            contentReference = ContentReference.m62239s();
        }
        return new IOContext(m61885o(), contentReference, z2);
    }

    /* JADX INFO: renamed from: c */
    protected JsonGenerator m61875c(Writer writer, IOContext iOContext) {
        WriterBasedJsonGenerator writerBasedJsonGenerator = new WriterBasedJsonGenerator(iOContext, this.f69389g, this.f69390h, writer, this.f69396n);
        int i3 = this.f69395m;
        if (i3 > 0) {
            writerBasedJsonGenerator.mo61970x(i3);
        }
        CharacterEscapes characterEscapes = this.f69391i;
        if (characterEscapes != null) {
            writerBasedJsonGenerator.mo61965u(characterEscapes);
        }
        SerializableString serializableString = this.f69394l;
        if (serializableString != f69384r) {
            writerBasedJsonGenerator.mo61912K(serializableString);
        }
        return writerBasedJsonGenerator;
    }

    /* JADX INFO: renamed from: d */
    protected JsonParser m61876d(InputStream inputStream, IOContext iOContext) {
        return new ByteSourceJsonBootstrapper(iOContext, inputStream).m62342c(this.f69388f, this.f69390h, this.f69386c, this.f69385b, this.f69387d);
    }

    /* JADX INFO: renamed from: e */
    protected JsonParser m61877e(Reader reader, IOContext iOContext) {
        return new ReaderBasedJsonParser(iOContext, this.f69388f, reader, this.f69390h, this.f69385b.m62766n(this.f69387d));
    }

    /* JADX INFO: renamed from: f */
    protected JsonParser m61878f(char[] cArr, int i3, int i4, IOContext iOContext, boolean z2) {
        return new ReaderBasedJsonParser(iOContext, this.f69388f, null, this.f69390h, this.f69385b.m62766n(this.f69387d), cArr, i3, i3 + i4, z2);
    }

    /* JADX INFO: renamed from: g */
    protected JsonGenerator m61879g(OutputStream outputStream, IOContext iOContext) {
        UTF8JsonGenerator uTF8JsonGenerator = new UTF8JsonGenerator(iOContext, this.f69389g, this.f69390h, outputStream, this.f69396n);
        int i3 = this.f69395m;
        if (i3 > 0) {
            uTF8JsonGenerator.mo61970x(i3);
        }
        CharacterEscapes characterEscapes = this.f69391i;
        if (characterEscapes != null) {
            uTF8JsonGenerator.mo61965u(characterEscapes);
        }
        SerializableString serializableString = this.f69394l;
        if (serializableString != f69384r) {
            uTF8JsonGenerator.mo61912K(serializableString);
        }
        return uTF8JsonGenerator;
    }

    /* JADX INFO: renamed from: i */
    protected Writer m61880i(OutputStream outputStream, JsonEncoding jsonEncoding, IOContext iOContext) {
        return jsonEncoding == JsonEncoding.UTF8 ? new UTF8Writer(iOContext, outputStream) : new OutputStreamWriter(outputStream, jsonEncoding.m61871b());
    }

    /* JADX INFO: renamed from: j */
    protected final InputStream m61881j(InputStream inputStream, IOContext iOContext) {
        InputStream inputStreamM62275a;
        InputDecorator inputDecorator = this.f69392j;
        return (inputDecorator == null || (inputStreamM62275a = inputDecorator.m62275a(iOContext, inputStream)) == null) ? inputStream : inputStreamM62275a;
    }

    /* JADX INFO: renamed from: k */
    protected final OutputStream m61882k(OutputStream outputStream, IOContext iOContext) {
        OutputStream outputStreamM62326a;
        OutputDecorator outputDecorator = this.f69393k;
        return (outputDecorator == null || (outputStreamM62326a = outputDecorator.m62326a(iOContext, outputStream)) == null) ? outputStream : outputStreamM62326a;
    }

    /* JADX INFO: renamed from: m */
    protected final Reader m61883m(Reader reader, IOContext iOContext) {
        Reader readerM62276b;
        InputDecorator inputDecorator = this.f69392j;
        return (inputDecorator == null || (readerM62276b = inputDecorator.m62276b(iOContext, reader)) == null) ? reader : readerM62276b;
    }

    /* JADX INFO: renamed from: n */
    protected final Writer m61884n(Writer writer, IOContext iOContext) {
        Writer writerM62327b;
        OutputDecorator outputDecorator = this.f69393k;
        return (outputDecorator == null || (writerM62327b = outputDecorator.m62327b(iOContext, writer)) == null) ? writer : writerM62327b;
    }

    /* JADX INFO: renamed from: o */
    public BufferRecycler m61885o() {
        return Feature.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.m61900d(this.f69387d) ? BufferRecyclers.m62787a() : new BufferRecycler();
    }

    /* JADX INFO: renamed from: p */
    public boolean m61886p() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean m61887q() {
        return true;
    }

    /* JADX INFO: renamed from: r */
    public JsonGenerator m61888r(OutputStream outputStream, JsonEncoding jsonEncoding) {
        IOContext iOContextM61874b = m61874b(m61873a(outputStream), false);
        iOContextM61874b.m62274u(jsonEncoding);
        return jsonEncoding == JsonEncoding.UTF8 ? m61879g(m61882k(outputStream, iOContextM61874b), iOContextM61874b) : m61875c(m61884n(m61880i(outputStream, jsonEncoding, iOContextM61874b), iOContextM61874b), iOContextM61874b);
    }

    /* JADX INFO: renamed from: s */
    public JsonGenerator m61889s(Writer writer) {
        IOContext iOContextM61874b = m61874b(m61873a(writer), false);
        return m61875c(m61884n(writer, iOContextM61874b), iOContextM61874b);
    }

    /* JADX INFO: renamed from: t */
    public JsonParser m61890t(InputStream inputStream) {
        IOContext iOContextM61874b = m61874b(m61873a(inputStream), false);
        return m61876d(m61881j(inputStream, iOContextM61874b), iOContextM61874b);
    }

    /* JADX INFO: renamed from: u */
    public JsonParser m61891u(Reader reader) {
        IOContext iOContextM61874b = m61874b(m61873a(reader), false);
        return m61877e(m61883m(reader, iOContextM61874b), iOContextM61874b);
    }

    /* JADX INFO: renamed from: v */
    public JsonParser m61892v(String str) {
        int length = str.length();
        if (this.f69392j != null || length > 32768 || !m61887q()) {
            return m61891u(new StringReader(str));
        }
        IOContext iOContextM61874b = m61874b(m61873a(str), true);
        char[] cArrM62262i = iOContextM61874b.m62262i(length);
        str.getChars(0, length, cArrM62262i, 0);
        return m61878f(cArrM62262i, 0, length, iOContextM61874b, true);
    }

    /* JADX INFO: renamed from: w */
    public ObjectCodec mo61893w() {
        return this.f69390h;
    }

    /* JADX INFO: renamed from: x */
    public String mo61894x() {
        if (getClass() == JsonFactory.class) {
            return "JSON";
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m61895y() {
        return false;
    }

    /* JADX INFO: renamed from: z */
    public JsonFactory m61896z(ObjectCodec objectCodec) {
        this.f69390h = objectCodec;
        return this;
    }
}
