package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p195io.SerializedString;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultPrettyPrinter implements PrettyPrinter, Instantiatable<DefaultPrettyPrinter>, Serializable {

    /* JADX INFO: renamed from: j */
    public static final SerializedString f69932j = new SerializedString(" ");

    /* JADX INFO: renamed from: b */
    protected Indenter f69933b;

    /* JADX INFO: renamed from: c */
    protected Indenter f69934c;

    /* JADX INFO: renamed from: d */
    protected final SerializableString f69935d;

    /* JADX INFO: renamed from: f */
    protected boolean f69936f;

    /* JADX INFO: renamed from: g */
    protected transient int f69937g;

    /* JADX INFO: renamed from: h */
    protected Separators f69938h;

    /* JADX INFO: renamed from: i */
    protected String f69939i;

    /* JADX INFO: loaded from: classes8.dex */
    public static class FixedSpaceIndenter extends NopIndenter {

        /* JADX INFO: renamed from: c */
        public static final FixedSpaceIndenter f69940c = new FixedSpaceIndenter();

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.NopIndenter, com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        /* JADX INFO: renamed from: a */
        public void mo62801a(JsonGenerator jsonGenerator, int i3) {
            jsonGenerator.mo61943i1(' ');
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.NopIndenter, com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public boolean isInline() {
            return true;
        }
    }

    public interface Indenter {
        /* JADX INFO: renamed from: a */
        void mo62801a(JsonGenerator jsonGenerator, int i3);

        boolean isInline();
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class NopIndenter implements Indenter, Serializable {

        /* JADX INFO: renamed from: b */
        public static final NopIndenter f69941b = new NopIndenter();

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        /* JADX INFO: renamed from: a */
        public void mo62801a(JsonGenerator jsonGenerator, int i3) {
        }

        @Override // com.fasterxml.jackson.core.util.DefaultPrettyPrinter.Indenter
        public boolean isInline() {
            return true;
        }
    }

    public DefaultPrettyPrinter() {
        this(f69932j);
    }

    public DefaultPrettyPrinter(SerializableString serializableString) {
        this.f69933b = FixedSpaceIndenter.f69940c;
        this.f69934c = DefaultIndenter.f69928h;
        this.f69936f = true;
        this.f69935d = serializableString;
        m62804o(PrettyPrinter.f69491m8);
    }

    public DefaultPrettyPrinter(DefaultPrettyPrinter defaultPrettyPrinter) {
        this(defaultPrettyPrinter, defaultPrettyPrinter.f69935d);
    }

    public DefaultPrettyPrinter(DefaultPrettyPrinter defaultPrettyPrinter, SerializableString serializableString) {
        this.f69933b = FixedSpaceIndenter.f69940c;
        this.f69934c = DefaultIndenter.f69928h;
        this.f69936f = true;
        this.f69933b = defaultPrettyPrinter.f69933b;
        this.f69934c = defaultPrettyPrinter.f69934c;
        this.f69936f = defaultPrettyPrinter.f69936f;
        this.f69937g = defaultPrettyPrinter.f69937g;
        this.f69938h = defaultPrettyPrinter.f69938h;
        this.f69939i = defaultPrettyPrinter.f69939i;
        this.f69935d = serializableString;
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: a */
    public void mo62079a(JsonGenerator jsonGenerator) {
        SerializableString serializableString = this.f69935d;
        if (serializableString != null) {
            jsonGenerator.mo61946j1(serializableString);
        }
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: b */
    public void mo62080b(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1(this.f69938h.m62814b());
        this.f69933b.mo62801a(jsonGenerator, this.f69937g);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: c */
    public void mo62081c(JsonGenerator jsonGenerator) {
        this.f69934c.mo62801a(jsonGenerator, this.f69937g);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: d */
    public void mo62082d(JsonGenerator jsonGenerator, int i3) {
        if (!this.f69933b.isInline()) {
            this.f69937g--;
        }
        if (i3 > 0) {
            this.f69933b.mo62801a(jsonGenerator, this.f69937g);
        } else {
            jsonGenerator.mo61943i1(' ');
        }
        jsonGenerator.mo61943i1(']');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: e */
    public void mo62083e(JsonGenerator jsonGenerator) {
        if (this.f69936f) {
            jsonGenerator.mo61949k1(this.f69939i);
        } else {
            jsonGenerator.mo61943i1(this.f69938h.m62816d());
        }
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: f */
    public void mo62084f(JsonGenerator jsonGenerator) {
        if (!this.f69933b.isInline()) {
            this.f69937g++;
        }
        jsonGenerator.mo61943i1('[');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: g */
    public void mo62085g(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1('{');
        if (this.f69934c.isInline()) {
            return;
        }
        this.f69937g++;
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: i */
    public void mo62086i(JsonGenerator jsonGenerator) {
        this.f69933b.mo62801a(jsonGenerator, this.f69937g);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: j */
    public void mo62087j(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1(this.f69938h.m62815c());
        this.f69934c.mo62801a(jsonGenerator, this.f69937g);
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: m */
    public void mo62088m(JsonGenerator jsonGenerator, int i3) {
        if (!this.f69934c.isInline()) {
            this.f69937g--;
        }
        if (i3 > 0) {
            this.f69934c.mo62801a(jsonGenerator, this.f69937g);
        } else {
            jsonGenerator.mo61943i1(' ');
        }
        jsonGenerator.mo61943i1('}');
    }

    @Override // com.fasterxml.jackson.core.util.Instantiatable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public DefaultPrettyPrinter mo62802k() {
        if (getClass() == DefaultPrettyPrinter.class) {
            return new DefaultPrettyPrinter(this);
        }
        throw new IllegalStateException("Failed `createInstance()`: " + getClass().getName() + " does not override method; it has to");
    }

    /* JADX INFO: renamed from: o */
    public DefaultPrettyPrinter m62804o(Separators separators) {
        this.f69938h = separators;
        this.f69939i = " " + separators.m62816d() + " ";
        return this;
    }
}
