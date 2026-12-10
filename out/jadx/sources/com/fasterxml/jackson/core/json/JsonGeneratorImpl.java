package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.fasterxml.jackson.core.p195io.CharTypes;
import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JsonGeneratorImpl extends GeneratorBase {

    /* JADX INFO: renamed from: s */
    protected static final int[] f69702s = CharTypes.m62226e();

    /* JADX INFO: renamed from: t */
    protected static final JacksonFeatureSet f69703t = JsonGenerator.f69404d;

    /* JADX INFO: renamed from: m */
    protected final IOContext f69704m;

    /* JADX INFO: renamed from: n */
    protected int[] f69705n;

    /* JADX INFO: renamed from: o */
    protected int f69706o;

    /* JADX INFO: renamed from: p */
    protected CharacterEscapes f69707p;

    /* JADX INFO: renamed from: q */
    protected SerializableString f69708q;

    /* JADX INFO: renamed from: r */
    protected boolean f69709r;

    public JsonGeneratorImpl(IOContext iOContext, int i3, ObjectCodec objectCodec) {
        super(i3, objectCodec);
        this.f69705n = f69702s;
        this.f69708q = DefaultPrettyPrinter.f69932j;
        this.f69704m = iOContext;
        if (JsonGenerator.Feature.ESCAPE_NON_ASCII.m61977c(i3)) {
            this.f69706o = 127;
        }
        this.f69709r = !JsonGenerator.Feature.QUOTE_FIELD_NAMES.m61977c(i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K */
    public JsonGenerator mo61912K(SerializableString serializableString) {
        this.f69708q = serializableString;
        return this;
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    /* JADX INFO: renamed from: f2 */
    protected void mo62102f2(int i3, int i4) {
        super.mo62102f2(i3, i4);
        this.f69709r = !JsonGenerator.Feature.QUOTE_FIELD_NAMES.m61977c(i3);
    }

    /* JADX INFO: renamed from: j2 */
    protected void m62352j2(String str) throws JsonGenerationException {
        m61930a(String.format("Can not %s, expecting field name (context: %s)", str, this.f69536j.m62065j()));
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k */
    public JsonGenerator mo61947k(JsonGenerator.Feature feature) {
        super.mo61947k(feature);
        if (feature == JsonGenerator.Feature.QUOTE_FIELD_NAMES) {
            this.f69709r = true;
        }
        return this;
    }

    /* JADX INFO: renamed from: k2 */
    protected void m62353k2(String str, int i3) throws JsonGenerationException {
        if (i3 == 0) {
            if (this.f69536j.m62061f()) {
                this.f69406b.mo62086i(this);
                return;
            } else {
                if (this.f69536j.m62062g()) {
                    this.f69406b.mo62081c(this);
                    return;
                }
                return;
            }
        }
        if (i3 == 1) {
            this.f69406b.mo62080b(this);
            return;
        }
        if (i3 == 2) {
            this.f69406b.mo62083e(this);
            return;
        }
        if (i3 == 3) {
            this.f69406b.mo62079a(this);
        } else if (i3 != 5) {
            m61934c();
        } else {
            m62352j2(str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l */
    public CharacterEscapes mo61950l() {
        return this.f69707p;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: u */
    public JsonGenerator mo61965u(CharacterEscapes characterEscapes) {
        this.f69707p = characterEscapes;
        if (characterEscapes == null) {
            this.f69705n = f69702s;
        } else {
            this.f69705n = characterEscapes.mo62074a();
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: x */
    public JsonGenerator mo61970x(int i3) {
        if (i3 < 0) {
            i3 = 0;
        }
        this.f69706o = i3;
        return this;
    }
}
