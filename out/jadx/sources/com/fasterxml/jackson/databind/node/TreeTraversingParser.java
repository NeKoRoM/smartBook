package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes14.dex */
public class TreeTraversingParser extends ParserMinimalBase {

    /* JADX INFO: renamed from: r */
    protected ObjectCodec f71173r;

    /* JADX INFO: renamed from: s */
    protected NodeCursor f71174s;

    /* JADX INFO: renamed from: t */
    protected boolean f71175t;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.node.TreeTraversingParser$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C95181 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f71176a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f71176a = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71176a[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71176a[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71176a[JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71176a[JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71176a[JsonToken.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f71176a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f71176a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f71176a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public TreeTraversingParser(JsonNode jsonNode, ObjectCodec objectCodec) {
        super(0);
        this.f71173r = objectCodec;
        this.f71174s = new NodeCursor.RootCursor(jsonNode, null);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B1 */
    public JsonParser mo61985B1() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.START_OBJECT) {
            this.f71174s = this.f71174s.mo62060e();
            this.f69576f = JsonToken.END_OBJECT;
        } else if (jsonToken == JsonToken.START_ARRAY) {
            this.f71174s = this.f71174s.mo62060e();
            this.f69576f = JsonToken.END_ARRAY;
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: J */
    public int mo61990J() throws InputCoercionException {
        NumericNode numericNode = (NumericNode) m64920z2();
        if (!numericNode.mo64873D()) {
            m62161r2();
        }
        return numericNode.mo64875F();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K */
    public long mo61991K() throws InputCoercionException {
        NumericNode numericNode = (NumericNode) m64920z2();
        if (!numericNode.mo64874E()) {
            m62164u2();
        }
        return numericNode.mo64876H();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K0 */
    public boolean mo61992K0() {
        return false;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase
    /* JADX INFO: renamed from: O1 */
    protected void mo62120O1() {
        m62157n2();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Q */
    public JsonParser.NumberType mo61995Q() throws JsonParseException {
        JsonNode jsonNodeM64920z2 = m64920z2();
        if (jsonNodeM64920z2 == null) {
            return null;
        }
        return jsonNodeM64920z2.mo62096b();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W */
    public Number mo61998W() {
        return m64920z2().mo63157B();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Z0 */
    public boolean mo62003Z0() {
        if (this.f71175t) {
            return false;
        }
        JsonNode jsonNodeM64919y2 = m64919y2();
        if (jsonNodeM64919y2 instanceof NumericNode) {
            return ((NumericNode) jsonNodeM64919y2).mo64883G();
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: b0 */
    public JsonStreamContext mo62006b0() {
        return this.f71174s;
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f71175t) {
            return;
        }
        this.f71175t = true;
        this.f71174s = null;
        this.f69576f = null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h0 */
    public JacksonFeatureSet mo62012h0() {
        return JsonParser.f69428d;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public String mo62018j0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return null;
        }
        switch (C95181.f71176a[jsonToken.ordinal()]) {
            case 5:
                return this.f71174s.mo62057b();
            case 6:
                return m64919y2().mo63158C();
            case 7:
            case 8:
                return String.valueOf(m64919y2().mo63157B());
            case 9:
                JsonNode jsonNodeM64919y2 = m64919y2();
                if (jsonNodeM64919y2 != null && jsonNodeM64919y2.m63169w()) {
                    return jsonNodeM64919y2.mo63159g();
                }
                break;
        }
        return this.f69576f.m62067b();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() {
        JsonToken jsonTokenMo64906m = this.f71174s.mo64906m();
        this.f69576f = jsonTokenMo64906m;
        if (jsonTokenMo64906m == null) {
            this.f71175t = true;
            return null;
        }
        int i3 = C95181.f71176a[jsonTokenMo64906m.ordinal()];
        if (i3 == 1) {
            this.f71174s = this.f71174s.mo64908o();
        } else if (i3 == 2) {
            this.f71174s = this.f71174s.mo64907n();
        } else if (i3 == 3 || i3 == 4) {
            this.f71174s = this.f71174s.mo62060e();
        }
        return this.f69576f;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k */
    public BigInteger mo62020k() {
        return m64920z2().mo63160j();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k0 */
    public char[] mo62021k0() {
        return mo62018j0().toCharArray();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public int mo62024l0() {
        return mo62018j0().length();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) {
        JsonNode jsonNodeM64919y2 = m64919y2();
        if (jsonNodeM64919y2 != null) {
            return jsonNodeM64919y2 instanceof TextNode ? ((TextNode) jsonNodeM64919y2).m64918D(base64Variant) : jsonNodeM64919y2.mo63161k();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: p */
    public ObjectCodec mo62029p() {
        return this.f71173r;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        return JsonLocation.f69421i;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r */
    public String mo62031r() {
        NodeCursor nodeCursorMo62060e = this.f71174s;
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.START_OBJECT || jsonToken == JsonToken.START_ARRAY) {
            nodeCursorMo62060e = nodeCursorMo62060e.mo62060e();
        }
        if (nodeCursorMo62060e == null) {
            return null;
        }
        return nodeCursorMo62060e.mo62057b();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    public int mo62032r0() {
        return 0;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        byte[] bArrMo62025m = mo62025m(base64Variant);
        if (bArrMo62025m == null) {
            return 0;
        }
        outputStream.write(bArrMo62025m, 0, bArrMo62025m.length);
        return bArrMo62025m.length;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        return JsonLocation.f69421i;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: u */
    public BigDecimal mo62038u() {
        return m64920z2().mo63162m();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: v */
    public double mo62039v() {
        return m64920z2().mo63163n();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: w */
    public Object mo62040w() {
        JsonNode jsonNodeM64919y2;
        if (this.f71175t || (jsonNodeM64919y2 = m64919y2()) == null) {
            return null;
        }
        if (jsonNodeM64919y2.m63172z()) {
            return ((POJONode) jsonNodeM64919y2).m64916E();
        }
        if (jsonNodeM64919y2.m63169w()) {
            return ((BinaryNode) jsonNodeM64919y2).mo63161k();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: x */
    public float mo62043x() {
        return (float) m64920z2().mo63163n();
    }

    /* JADX INFO: renamed from: y2 */
    protected JsonNode m64919y2() {
        NodeCursor nodeCursor;
        if (this.f71175t || (nodeCursor = this.f71174s) == null) {
            return null;
        }
        return nodeCursor.mo64904k();
    }

    /* JADX INFO: renamed from: z2 */
    protected JsonNode m64920z2() throws JsonParseException {
        JsonNode jsonNodeM64919y2 = m64919y2();
        if (jsonNodeM64919y2 != null && jsonNodeM64919y2.m63170x()) {
            return jsonNodeM64919y2;
        }
        throw m62005b("Current token (" + (jsonNodeM64919y2 == null ? null : jsonNodeM64919y2.mo62097d()) + ") not numeric, cannot use numeric value accessors");
    }
}
