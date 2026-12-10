package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.json.DupDetector;
import com.fasterxml.jackson.core.json.JsonWriteContext;
import java.io.InputStream;
import java.math.BigDecimal;
import okio.Utf8;
import org.threeten.p424bp.chrono.HijrahDate;

/* JADX INFO: loaded from: classes7.dex */
public abstract class GeneratorBase extends JsonGenerator {

    /* JADX INFO: renamed from: l */
    protected static final int f69532l = (JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.m61978d() | JsonGenerator.Feature.ESCAPE_NON_ASCII.m61978d()) | JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.m61978d();

    /* JADX INFO: renamed from: g */
    protected ObjectCodec f69533g;

    /* JADX INFO: renamed from: h */
    protected int f69534h;

    /* JADX INFO: renamed from: i */
    protected boolean f69535i;

    /* JADX INFO: renamed from: j */
    protected JsonWriteContext f69536j;

    /* JADX INFO: renamed from: k */
    protected boolean f69537k;

    protected GeneratorBase(int i3, ObjectCodec objectCodec) {
        this.f69534h = i3;
        this.f69533g = objectCodec;
        this.f69536j = JsonWriteContext.m62368q(JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.m61977c(i3) ? DupDetector.m62346e(this) : null);
        this.f69535i = JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.m61977c(i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B1 */
    public void mo61904B1(Object obj) {
        mo61902A1();
        if (obj != null) {
            mo61966v(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H1 */
    public void mo61910H1(SerializableString serializableString) {
        mo61914K1(serializableString.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: W0 */
    public void mo61924W0(Object obj) {
        if (obj == null) {
            mo61906D0();
            return;
        }
        ObjectCodec objectCodec = this.f69533g;
        if (objectCodec != null) {
            objectCodec.mo62078c(this, obj);
        } else {
            m61936e(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b0 */
    public int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3) {
        mo61932b();
        return 0;
    }

    /* JADX INFO: renamed from: b2 */
    protected String m62101b2(BigDecimal bigDecimal) throws JsonGenerationException {
        if (!JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN.m61977c(this.f69534h)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale < -9999 || iScale > 9999) {
            m61930a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), Integer.valueOf(HijrahDate.MAX_VALUE_OF_ERA), Integer.valueOf(HijrahDate.MAX_VALUE_OF_ERA)));
        }
        return bigDecimal.toPlainString();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f69537k = true;
    }

    /* JADX INFO: renamed from: f2 */
    protected void mo62102f2(int i3, int i4) {
        if ((f69532l & i4) == 0) {
            return;
        }
        this.f69535i = JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.m61977c(i3);
        JsonGenerator.Feature feature = JsonGenerator.Feature.ESCAPE_NON_ASCII;
        if (feature.m61977c(i4)) {
            if (feature.m61977c(i3)) {
                mo61970x(127);
            } else {
                mo61970x(0);
            }
        }
        JsonGenerator.Feature feature2 = JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION;
        if (feature2.m61977c(i4)) {
            if (!feature2.m61977c(i3)) {
                this.f69536j = this.f69536j.m62378v(null);
            } else if (this.f69536j.m62374r() == null) {
                this.f69536j = this.f69536j.m62378v(DupDetector.m62346e(this));
            }
        }
    }

    /* JADX INFO: renamed from: h2 */
    protected final int m62103h2(int i3, int i4) {
        if (i4 < 56320 || i4 > 57343) {
            m61930a(String.format("Incomplete surrogate pair: first char 0x%04X, second 0x%04X", Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        return ((i3 - 55296) << 10) + 65536 + (i4 - Utf8.LOG_SURROGATE_HEADER);
    }

    /* JADX INFO: renamed from: i2 */
    protected abstract void mo62104i2(String str);

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k */
    public JsonGenerator mo61947k(JsonGenerator.Feature feature) {
        int iM61978d = feature.m61978d();
        this.f69534h &= ~iM61978d;
        if ((iM61978d & f69532l) != 0) {
            if (feature == JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS) {
                this.f69535i = false;
            } else if (feature == JsonGenerator.Feature.ESCAPE_NON_ASCII) {
                mo61970x(0);
            } else if (feature == JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION) {
                this.f69536j = this.f69536j.m62378v(null);
            }
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m */
    public ObjectCodec mo61952m() {
        return this.f69533g;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: n */
    public int mo61954n() {
        return this.f69534h;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: o1 */
    public void mo61955o1(SerializableString serializableString) {
        mo62104i2("write raw value");
        mo61946j1(serializableString);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: p */
    public JsonStreamContext mo61956p() {
        return this.f69536j;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r */
    public final boolean mo61958r(JsonGenerator.Feature feature) {
        return (feature.m61978d() & this.f69534h) != 0;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r1 */
    public void mo61960r1(String str) {
        mo62104i2("write raw value");
        mo61949k1(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: t */
    public JsonGenerator mo61964t(int i3, int i4) {
        int i5 = this.f69534h;
        int i6 = (i3 & i4) | ((~i4) & i5);
        int i7 = i5 ^ i6;
        if (i7 != 0) {
            this.f69534h = i6;
            mo62102f2(i6, i7);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: v */
    public void mo61966v(Object obj) {
        JsonWriteContext jsonWriteContext = this.f69536j;
        if (jsonWriteContext != null) {
            jsonWriteContext.mo62064i(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w */
    public JsonGenerator mo61967w(int i3) {
        int i4 = this.f69534h ^ i3;
        this.f69534h = i3;
        if (i4 != 0) {
            mo62102f2(i3, i4);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: z0 */
    public void mo61974z0(SerializableString serializableString) {
        mo61903B0(serializableString.getValue());
    }
}
