package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.p195io.CharTypes;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.JacksonFeatureSet;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes12.dex */
public class ReaderBasedJsonParser extends ParserBase {

    /* JADX INFO: renamed from: d0 */
    private static final int f69747d0 = JsonParser.Feature.ALLOW_TRAILING_COMMA.m62051d();

    /* JADX INFO: renamed from: e0 */
    private static final int f69748e0 = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.m62051d();

    /* JADX INFO: renamed from: f0 */
    private static final int f69749f0 = JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS.m62051d();

    /* JADX INFO: renamed from: g0 */
    private static final int f69750g0 = JsonParser.Feature.ALLOW_MISSING_VALUES.m62051d();

    /* JADX INFO: renamed from: h0 */
    private static final int f69751h0 = JsonParser.Feature.ALLOW_SINGLE_QUOTES.m62051d();

    /* JADX INFO: renamed from: i0 */
    private static final int f69752i0 = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.m62051d();

    /* JADX INFO: renamed from: j0 */
    private static final int f69753j0 = JsonParser.Feature.ALLOW_COMMENTS.m62051d();

    /* JADX INFO: renamed from: k0 */
    private static final int f69754k0 = JsonParser.Feature.ALLOW_YAML_COMMENTS.m62051d();

    /* JADX INFO: renamed from: l0 */
    protected static final int[] f69755l0 = CharTypes.m62229h();

    /* JADX INFO: renamed from: T */
    protected Reader f69756T;

    /* JADX INFO: renamed from: U */
    protected char[] f69757U;

    /* JADX INFO: renamed from: V */
    protected boolean f69758V;

    /* JADX INFO: renamed from: W */
    protected ObjectCodec f69759W;

    /* JADX INFO: renamed from: X */
    protected final CharsToNameCanonicalizer f69760X;

    /* JADX INFO: renamed from: Y */
    protected final int f69761Y;

    /* JADX INFO: renamed from: Z */
    protected boolean f69762Z;

    /* JADX INFO: renamed from: a0 */
    protected long f69763a0;

    /* JADX INFO: renamed from: b0 */
    protected int f69764b0;

    /* JADX INFO: renamed from: c0 */
    protected int f69765c0;

    public ReaderBasedJsonParser(IOContext iOContext, int i3, Reader reader, ObjectCodec objectCodec, CharsToNameCanonicalizer charsToNameCanonicalizer) {
        super(iOContext, i3);
        this.f69756T = reader;
        this.f69757U = iOContext.m62261h();
        this.f69559t = 0;
        this.f69560u = 0;
        this.f69759W = objectCodec;
        this.f69760X = charsToNameCanonicalizer;
        this.f69761Y = charsToNameCanonicalizer.m62765m();
        this.f69758V = true;
    }

    public ReaderBasedJsonParser(IOContext iOContext, int i3, Reader reader, ObjectCodec objectCodec, CharsToNameCanonicalizer charsToNameCanonicalizer, char[] cArr, int i4, int i5, boolean z2) {
        super(iOContext, i3);
        this.f69756T = reader;
        this.f69759W = objectCodec;
        this.f69757U = cArr;
        this.f69559t = i4;
        this.f69560u = i5;
        this.f69563x = i4;
        this.f69561v = -i4;
        this.f69760X = charsToNameCanonicalizer;
        this.f69761Y = charsToNameCanonicalizer.m62765m();
        this.f69758V = z2;
    }

    /* JADX INFO: renamed from: A3 */
    private final JsonToken m62381A3() {
        this.f69544F = false;
        JsonToken jsonToken = this.f69541C;
        this.f69541C = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
        }
        this.f69576f = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: renamed from: B3 */
    private final JsonToken m62382B3(int i3) {
        if (i3 == 34) {
            this.f69762Z = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f69576f = jsonToken;
            return jsonToken;
        }
        if (i3 == 91) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this.f69576f = jsonToken2;
            return jsonToken2;
        }
        if (i3 == 102) {
            m62430x3("false", 1);
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this.f69576f = jsonToken3;
            return jsonToken3;
        }
        if (i3 == 110) {
            m62430x3("null", 1);
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this.f69576f = jsonToken4;
            return jsonToken4;
        }
        if (i3 == 116) {
            m62430x3(C13781a.f101796g, 1);
            JsonToken jsonToken5 = JsonToken.VALUE_TRUE;
            this.f69576f = jsonToken5;
            return jsonToken5;
        }
        if (i3 == 123) {
            this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
            JsonToken jsonToken6 = JsonToken.START_OBJECT;
            this.f69576f = jsonToken6;
            return jsonToken6;
        }
        switch (i3) {
            case 44:
                if (!this.f69540B.m62063h() && (this.f69429b & f69750g0) != 0) {
                    this.f69559t--;
                    JsonToken jsonToken7 = JsonToken.VALUE_NULL;
                    this.f69576f = jsonToken7;
                    return jsonToken7;
                }
                break;
            case 45:
                JsonToken jsonTokenM62411H3 = m62411H3();
                this.f69576f = jsonTokenM62411H3;
                return jsonTokenM62411H3;
            case 46:
                JsonToken jsonTokenM62409E3 = m62409E3();
                this.f69576f = jsonTokenM62409E3;
                return jsonTokenM62409E3;
            default:
                switch (i3) {
                    case 48:
                    case 49:
                    case 50:
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        JsonToken jsonTokenM62412J3 = m62412J3(i3);
                        this.f69576f = jsonTokenM62412J3;
                        return jsonTokenM62412J3;
                }
        }
        JsonToken jsonTokenM62427s3 = m62427s3(i3);
        this.f69576f = jsonTokenM62427s3;
        return jsonTokenM62427s3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v18 ??, r10v12 ??, r10v6 ??, r10v5 ??, r10v3 ??, r10v10 ??, r10v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* JADX INFO: renamed from: D3 */
    private final com.fasterxml.jackson.core.JsonToken m62383D3(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v18 ??, r10v12 ??, r10v6 ??, r10v5 ??, r10v3 ??, r10v10 ??, r10v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    /* JADX INFO: renamed from: G3 */
    private String m62384G3(int i3, int i4, int i5) {
        this.f69542D.m62824A(this.f69757U, i3, this.f69559t - i3);
        char[] cArrM62842s = this.f69542D.m62842s();
        int iM62843t = this.f69542D.m62843t();
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                m62153j2(" in field name", JsonToken.FIELD_NAME);
            }
            char[] cArr = this.f69757U;
            int i6 = this.f69559t;
            this.f69559t = i6 + 1;
            char cMo62111D2 = cArr[i6];
            if (cMo62111D2 <= '\\') {
                if (cMo62111D2 == '\\') {
                    cMo62111D2 = mo62111D2();
                } else if (cMo62111D2 <= i5) {
                    if (cMo62111D2 == i5) {
                        this.f69542D.m62827E(iM62843t);
                        TextBuffer textBuffer = this.f69542D;
                        return this.f69760X.m62764l(textBuffer.m62844u(), textBuffer.m62845v(), textBuffer.m62828F(), i4);
                    }
                    if (cMo62111D2 < ' ') {
                        m62122P2(cMo62111D2, "name");
                    }
                }
            }
            i4 = (i4 * 33) + cMo62111D2;
            int i7 = iM62843t + 1;
            cArrM62842s[iM62843t] = cMo62111D2;
            if (i7 >= cArrM62842s.length) {
                cArrM62842s = this.f69542D.m62840p();
                iM62843t = 0;
            } else {
                iM62843t = i7;
            }
        }
    }

    /* JADX INFO: renamed from: I3 */
    private final JsonToken m62385I3(boolean z2, int i3) {
        int i4;
        char cM62419f4;
        boolean z3;
        int i5;
        char cM62418e4;
        if (z2) {
            i3++;
        }
        this.f69559t = i3;
        char[] cArrM62838m = this.f69542D.m62838m();
        int i6 = 0;
        if (z2) {
            cArrM62838m[0] = '-';
            i4 = 1;
        } else {
            i4 = 0;
        }
        int i7 = this.f69559t;
        if (i7 < this.f69560u) {
            char[] cArr = this.f69757U;
            this.f69559t = i7 + 1;
            cM62419f4 = cArr[i7];
        } else {
            cM62419f4 = m62419f4("No digit following minus sign", JsonToken.VALUE_NUMBER_INT);
        }
        if (cM62419f4 == '0') {
            cM62419f4 = m62399c4();
        }
        int i8 = 0;
        while (true) {
            if (cM62419f4 >= '0' && cM62419f4 <= '9') {
                i8++;
                if (i4 >= cArrM62838m.length) {
                    cArrM62838m = this.f69542D.m62840p();
                    i4 = 0;
                }
                int i9 = i4 + 1;
                cArrM62838m[i4] = cM62419f4;
                if (this.f69559t >= this.f69560u && !m62428t3()) {
                    i4 = i9;
                    cM62419f4 = 0;
                    z3 = true;
                    break;
                }
                char[] cArr2 = this.f69757U;
                int i10 = this.f69559t;
                this.f69559t = i10 + 1;
                cM62419f4 = cArr2[i10];
                i4 = i9;
            } else {
                z3 = false;
                break;
            }
        }
        if (i8 == 0) {
            return m62425p3(cM62419f4, z2);
        }
        if (cM62419f4 == '.') {
            if (i4 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62840p();
                i4 = 0;
            }
            cArrM62838m[i4] = cM62419f4;
            i4++;
            i5 = 0;
            while (true) {
                if (this.f69559t >= this.f69560u && !m62428t3()) {
                    z3 = true;
                    break;
                }
                char[] cArr3 = this.f69757U;
                int i11 = this.f69559t;
                this.f69559t = i11 + 1;
                cM62419f4 = cArr3[i11];
                if (cM62419f4 < '0' || cM62419f4 > '9') {
                    break;
                }
                i5++;
                if (i4 >= cArrM62838m.length) {
                    cArrM62838m = this.f69542D.m62840p();
                    i4 = 0;
                }
                cArrM62838m[i4] = cM62419f4;
                i4++;
            }
            if (i5 == 0) {
                m62167x2(cM62419f4, "Decimal point not followed by a digit");
            }
        } else {
            i5 = 0;
        }
        if (cM62419f4 == 'e' || cM62419f4 == 'E') {
            if (i4 >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62840p();
                i4 = 0;
            }
            int i12 = i4 + 1;
            cArrM62838m[i4] = cM62419f4;
            int i13 = this.f69559t;
            if (i13 < this.f69560u) {
                char[] cArr4 = this.f69757U;
                this.f69559t = i13 + 1;
                cM62418e4 = cArr4[i13];
            } else {
                cM62418e4 = m62418e4("expected a digit for number exponent");
            }
            if (cM62418e4 == '-' || cM62418e4 == '+') {
                if (i12 >= cArrM62838m.length) {
                    cArrM62838m = this.f69542D.m62840p();
                    i12 = 0;
                }
                int i14 = i12 + 1;
                cArrM62838m[i12] = cM62418e4;
                int i15 = this.f69559t;
                if (i15 < this.f69560u) {
                    char[] cArr5 = this.f69757U;
                    this.f69559t = i15 + 1;
                    cM62418e4 = cArr5[i15];
                } else {
                    cM62418e4 = m62418e4("expected a digit for number exponent");
                }
                i12 = i14;
            }
            cM62419f4 = cM62418e4;
            int i16 = 0;
            while (true) {
                if (cM62419f4 <= '9' && cM62419f4 >= '0') {
                    i16++;
                    if (i12 >= cArrM62838m.length) {
                        cArrM62838m = this.f69542D.m62840p();
                        i12 = 0;
                    }
                    i4 = i12 + 1;
                    cArrM62838m[i12] = cM62419f4;
                    if (this.f69559t >= this.f69560u && !m62428t3()) {
                        i6 = i16;
                        z3 = true;
                        break;
                    }
                    char[] cArr6 = this.f69757U;
                    int i17 = this.f69559t;
                    this.f69559t = i17 + 1;
                    cM62419f4 = cArr6[i17];
                    i12 = i4;
                } else {
                    i6 = i16;
                    i4 = i12;
                    break;
                }
            }
            if (i6 == 0) {
                m62167x2(cM62419f4, "Exponent indicator not followed by a digit");
            }
        }
        if (!z3) {
            this.f69559t--;
            if (this.f69540B.m62063h()) {
                m62400d4(cM62419f4);
            }
        }
        this.f69542D.m62827E(i4);
        return m62136e3(z2, i8, i5, i6);
    }

    /* JADX INFO: renamed from: N3 */
    private final int m62386N3() throws JsonParseException {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                throw m62005b("Unexpected end-of-input within/between " + this.f69540B.m62065j() + " entries");
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            char c3 = cArr[i3];
            if (c3 > ' ') {
                if (c3 == '/') {
                    m62391T3();
                } else if (c3 != '#' || !m62395Y3()) {
                    return c3;
                }
            } else if (c3 < ' ') {
                if (c3 == '\n') {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (c3 == '\r') {
                    m62416P3();
                } else if (c3 != '\t') {
                    m62158o2(c3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O3 */
    private void m62387O3() {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                break;
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            char c3 = cArr[i3];
            if (c3 <= '*') {
                if (c3 == '*') {
                    if (i4 >= this.f69560u && !m62428t3()) {
                        break;
                    }
                    char[] cArr2 = this.f69757U;
                    int i5 = this.f69559t;
                    if (cArr2[i5] == '/') {
                        this.f69559t = i5 + 1;
                        return;
                    }
                } else if (c3 < ' ') {
                    if (c3 == '\n') {
                        this.f69562w++;
                        this.f69563x = i4;
                    } else if (c3 == '\r') {
                        m62416P3();
                    } else if (c3 != '\t') {
                        m62158o2(c3);
                    }
                }
            }
        }
        m62153j2(" in a comment", null);
    }

    /* JADX INFO: renamed from: Q3 */
    private final int m62388Q3() {
        int i3 = this.f69559t;
        if (i3 + 4 >= this.f69560u) {
            return m62389R3(false);
        }
        char[] cArr = this.f69757U;
        char c3 = cArr[i3];
        if (c3 == ':') {
            int i4 = i3 + 1;
            this.f69559t = i4;
            char c4 = cArr[i4];
            if (c4 > ' ') {
                if (c4 == '/' || c4 == '#') {
                    return m62389R3(true);
                }
                this.f69559t = i3 + 2;
                return c4;
            }
            if (c4 == ' ' || c4 == '\t') {
                int i5 = i3 + 2;
                this.f69559t = i5;
                char c5 = cArr[i5];
                if (c5 > ' ') {
                    if (c5 == '/' || c5 == '#') {
                        return m62389R3(true);
                    }
                    this.f69559t = i3 + 3;
                    return c5;
                }
            }
            return m62389R3(true);
        }
        if (c3 == ' ' || c3 == '\t') {
            int i6 = i3 + 1;
            this.f69559t = i6;
            c3 = cArr[i6];
        }
        if (c3 != ':') {
            return m62389R3(false);
        }
        int i7 = this.f69559t;
        int i8 = i7 + 1;
        this.f69559t = i8;
        char c6 = cArr[i8];
        if (c6 > ' ') {
            if (c6 == '/' || c6 == '#') {
                return m62389R3(true);
            }
            this.f69559t = i7 + 2;
            return c6;
        }
        if (c6 == ' ' || c6 == '\t') {
            int i9 = i7 + 2;
            this.f69559t = i9;
            char c7 = cArr[i9];
            if (c7 > ' ') {
                if (c7 == '/' || c7 == '#') {
                    return m62389R3(true);
                }
                this.f69559t = i7 + 3;
                return c7;
            }
        }
        return m62389R3(true);
    }

    /* JADX INFO: renamed from: R3 */
    private final int m62389R3(boolean z2) {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                m62153j2(" within/between " + this.f69540B.m62065j() + " entries", null);
                return -1;
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            char c3 = cArr[i3];
            if (c3 > ' ') {
                if (c3 == '/') {
                    m62391T3();
                } else if (c3 != '#' || !m62395Y3()) {
                    if (z2) {
                        return c3;
                    }
                    if (c3 != ':') {
                        m62156m2(c3, "was expecting a colon to separate field name and value");
                    }
                    z2 = true;
                }
            } else if (c3 < ' ') {
                if (c3 == '\n') {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (c3 == '\r') {
                    m62416P3();
                } else if (c3 != '\t') {
                    m62158o2(c3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S3 */
    private final int m62390S3(int i3) {
        if (i3 != 44) {
            m62156m2(i3, "was expecting comma to separate " + this.f69540B.m62065j() + " entries");
        }
        while (true) {
            int i4 = this.f69559t;
            if (i4 >= this.f69560u) {
                return m62386N3();
            }
            char[] cArr = this.f69757U;
            int i5 = i4 + 1;
            this.f69559t = i5;
            char c3 = cArr[i4];
            if (c3 > ' ') {
                if (c3 != '/' && c3 != '#') {
                    return c3;
                }
                this.f69559t = i4;
                return m62386N3();
            }
            if (c3 < ' ') {
                if (c3 == '\n') {
                    this.f69562w++;
                    this.f69563x = i5;
                } else if (c3 == '\r') {
                    m62416P3();
                } else if (c3 != '\t') {
                    m62158o2(c3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: T3 */
    private void m62391T3() {
        if ((this.f69429b & f69753j0) == 0) {
            m62156m2(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f69559t >= this.f69560u && !m62428t3()) {
            m62153j2(" in a comment", null);
        }
        char[] cArr = this.f69757U;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        char c3 = cArr[i3];
        if (c3 == '/') {
            m62392U3();
        } else if (c3 == '*') {
            m62387O3();
        } else {
            m62156m2(c3, "was expecting either '*' or '/' for a comment");
        }
    }

    /* JADX INFO: renamed from: U3 */
    private void m62392U3() {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                return;
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            char c3 = cArr[i3];
            if (c3 < ' ') {
                if (c3 == '\n') {
                    this.f69562w++;
                    this.f69563x = i4;
                    return;
                } else if (c3 == '\r') {
                    m62416P3();
                    return;
                } else if (c3 != '\t') {
                    m62158o2(c3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: W3 */
    private final int m62393W3() {
        if (this.f69559t >= this.f69560u && !m62428t3()) {
            return m62112E2();
        }
        char[] cArr = this.f69757U;
        int i3 = this.f69559t;
        int i4 = i3 + 1;
        this.f69559t = i4;
        char c3 = cArr[i3];
        if (c3 > ' ') {
            if (c3 != '/' && c3 != '#') {
                return c3;
            }
            this.f69559t = i3;
            return m62394X3();
        }
        if (c3 != ' ') {
            if (c3 == '\n') {
                this.f69562w++;
                this.f69563x = i4;
            } else if (c3 == '\r') {
                m62416P3();
            } else if (c3 != '\t') {
                m62158o2(c3);
            }
        }
        while (true) {
            int i5 = this.f69559t;
            if (i5 >= this.f69560u) {
                return m62394X3();
            }
            char[] cArr2 = this.f69757U;
            int i6 = i5 + 1;
            this.f69559t = i6;
            char c4 = cArr2[i5];
            if (c4 > ' ') {
                if (c4 != '/' && c4 != '#') {
                    return c4;
                }
                this.f69559t = i5;
                return m62394X3();
            }
            if (c4 != ' ') {
                if (c4 == '\n') {
                    this.f69562w++;
                    this.f69563x = i6;
                } else if (c4 == '\r') {
                    m62416P3();
                } else if (c4 != '\t') {
                    m62158o2(c4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: X3 */
    private int m62394X3() {
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                return m62112E2();
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            int i4 = i3 + 1;
            this.f69559t = i4;
            char c3 = cArr[i3];
            if (c3 > ' ') {
                if (c3 == '/') {
                    m62391T3();
                } else if (c3 != '#' || !m62395Y3()) {
                    return c3;
                }
            } else if (c3 != ' ') {
                if (c3 == '\n') {
                    this.f69562w++;
                    this.f69563x = i4;
                } else if (c3 == '\r') {
                    m62416P3();
                } else if (c3 != '\t') {
                    m62158o2(c3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y3 */
    private boolean m62395Y3() {
        if ((this.f69429b & f69754k0) == 0) {
            return false;
        }
        m62392U3();
        return true;
    }

    /* JADX INFO: renamed from: Z3 */
    private final void m62396Z3() {
        int i3 = this.f69559t;
        this.f69564y = this.f69561v + ((long) i3);
        this.f69565z = this.f69562w;
        this.f69539A = i3 - this.f69563x;
    }

    /* JADX INFO: renamed from: a4 */
    private final void m62397a4() {
        int i3 = this.f69559t;
        this.f69763a0 = i3;
        this.f69764b0 = this.f69562w;
        this.f69765c0 = i3 - this.f69563x;
    }

    /* JADX INFO: renamed from: b4 */
    private char m62398b4() {
        char c3;
        if ((this.f69559t >= this.f69560u && !m62428t3()) || (c3 = this.f69757U[this.f69559t]) < '0' || c3 > '9') {
            return '0';
        }
        if ((this.f69429b & f69748e0) == 0) {
            m62160q2("Leading zeroes not allowed");
        }
        this.f69559t++;
        if (c3 == '0') {
            do {
                if (this.f69559t >= this.f69560u && !m62428t3()) {
                    break;
                }
                char[] cArr = this.f69757U;
                int i3 = this.f69559t;
                c3 = cArr[i3];
                if (c3 < '0' || c3 > '9') {
                    return '0';
                }
                this.f69559t = i3 + 1;
            } while (c3 == '0');
        }
        return c3;
    }

    /* JADX INFO: renamed from: c4 */
    private final char m62399c4() {
        char c3;
        int i3 = this.f69559t;
        if (i3 >= this.f69560u || ((c3 = this.f69757U[i3]) >= '0' && c3 <= '9')) {
            return m62398b4();
        }
        return '0';
    }

    /* JADX INFO: renamed from: d4 */
    private final void m62400d4(int i3) {
        int i4 = this.f69559t + 1;
        this.f69559t = i4;
        if (i3 != 9) {
            if (i3 == 10) {
                this.f69562w++;
                this.f69563x = i4;
            } else if (i3 == 13) {
                m62416P3();
            } else if (i3 != 32) {
                m62155l2(i3);
            }
        }
    }

    /* JADX INFO: renamed from: i3 */
    private final void m62401i3(String str, int i3, int i4) {
        if (Character.isJavaIdentifierPart((char) i4)) {
            m62414L3(str.substring(0, i3));
        }
    }

    /* JADX INFO: renamed from: j3 */
    private void m62402j3(int i3) {
        if (i3 == 93) {
            m62396Z3();
            if (!this.f69540B.m62061f()) {
                m62119N2(i3, '}');
            }
            this.f69540B = this.f69540B.m62356l();
            this.f69576f = JsonToken.END_ARRAY;
        }
        if (i3 == 125) {
            m62396Z3();
            if (!this.f69540B.m62062g()) {
                m62119N2(i3, ']');
            }
            this.f69540B = this.f69540B.m62356l();
            this.f69576f = JsonToken.END_OBJECT;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[SYNTHETIC] */
    /* JADX INFO: renamed from: r3 */
    private String m62403r3(int i3, int i4, int[] iArr) {
        int i5;
        this.f69542D.m62824A(this.f69757U, i3, this.f69559t - i3);
        char[] cArrM62842s = this.f69542D.m62842s();
        int iM62843t = this.f69542D.m62843t();
        int length = iArr.length;
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                break;
            }
            char c3 = this.f69757U[this.f69559t];
            if (c3 < length) {
                if (iArr[c3] != 0) {
                    break;
                }
                this.f69559t++;
                i4 = (i4 * 33) + c3;
                i5 = iM62843t + 1;
                cArrM62842s[iM62843t] = c3;
                if (i5 >= cArrM62842s.length) {
                    cArrM62842s = this.f69542D.m62840p();
                    iM62843t = 0;
                } else {
                    iM62843t = i5;
                }
            } else {
                if (!Character.isJavaIdentifierPart(c3)) {
                    break;
                }
                this.f69559t++;
                i4 = (i4 * 33) + c3;
                i5 = iM62843t + 1;
                cArrM62842s[iM62843t] = c3;
                if (i5 >= cArrM62842s.length) {
                    cArrM62842s = this.f69542D.m62840p();
                    iM62843t = 0;
                } else {
                    iM62843t = i5;
                }
            }
        }
        this.f69542D.m62827E(iM62843t);
        TextBuffer textBuffer = this.f69542D;
        return this.f69760X.m62764l(textBuffer.m62844u(), textBuffer.m62845v(), textBuffer.m62828F(), i4);
    }

    /* JADX INFO: renamed from: v3 */
    private final void m62404v3() {
        int i3;
        char c3;
        int i4 = this.f69559t;
        if (i4 + 4 < this.f69560u) {
            char[] cArr = this.f69757U;
            if (cArr[i4] == 'a' && cArr[i4 + 1] == 'l' && cArr[i4 + 2] == 's' && cArr[i4 + 3] == 'e' && ((c3 = cArr[(i3 = i4 + 4)]) < '0' || c3 == ']' || c3 == '}')) {
                this.f69559t = i3;
                return;
            }
        }
        m62430x3("false", 1);
    }

    /* JADX INFO: renamed from: w3 */
    private final void m62405w3() {
        int i3;
        char c3;
        int i4 = this.f69559t;
        if (i4 + 3 < this.f69560u) {
            char[] cArr = this.f69757U;
            if (cArr[i4] == 'u' && cArr[i4 + 1] == 'l' && cArr[i4 + 2] == 'l' && ((c3 = cArr[(i3 = i4 + 3)]) < '0' || c3 == ']' || c3 == '}')) {
                this.f69559t = i3;
                return;
            }
        }
        m62430x3("null", 1);
    }

    /* JADX INFO: renamed from: y3 */
    private final void m62406y3(String str, int i3) {
        int i4;
        char c3;
        int length = str.length();
        do {
            if ((this.f69559t >= this.f69560u && !m62428t3()) || this.f69757U[this.f69559t] != str.charAt(i3)) {
                m62414L3(str.substring(0, i3));
            }
            i4 = this.f69559t + 1;
            this.f69559t = i4;
            i3++;
        } while (i3 < length);
        if ((i4 < this.f69560u || m62428t3()) && (c3 = this.f69757U[this.f69559t]) >= '0' && c3 != ']' && c3 != '}') {
            m62401i3(str, i3, c3);
        }
    }

    /* JADX INFO: renamed from: z3 */
    private final void m62407z3() {
        int i3;
        char c3;
        int i4 = this.f69559t;
        if (i4 + 3 < this.f69560u) {
            char[] cArr = this.f69757U;
            if (cArr[i4] == 'r' && cArr[i4 + 1] == 'u' && cArr[i4 + 2] == 'e' && ((c3 = cArr[(i3 = i4 + 3)]) < '0' || c3 == ']' || c3 == '}')) {
                this.f69559t = i3;
                return;
            }
        }
        m62430x3(C13781a.f101796g, 1);
    }

    /* JADX INFO: renamed from: C3 */
    protected String m62408C3() {
        int i3 = this.f69559t;
        int i4 = this.f69761Y;
        int i5 = this.f69560u;
        if (i3 < i5) {
            int[] iArr = f69755l0;
            int length = iArr.length;
            do {
                char[] cArr = this.f69757U;
                char c3 = cArr[i3];
                if (c3 != '\'') {
                    if (c3 < length && iArr[c3] != 0) {
                        break;
                    }
                    i4 = (i4 * 33) + c3;
                    i3++;
                } else {
                    int i6 = this.f69559t;
                    this.f69559t = i3 + 1;
                    return this.f69760X.m62764l(cArr, i6, i3 - i6, i4);
                }
            } while (i3 < i5);
        }
        int i7 = this.f69559t;
        this.f69559t = i3;
        return m62384G3(i7, i4, 39);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: D2 */
    protected char mo62111D2() {
        if (this.f69559t >= this.f69560u && !m62428t3()) {
            m62153j2(" in character escape sequence", JsonToken.VALUE_STRING);
        }
        char[] cArr = this.f69757U;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        char c3 = cArr[i3];
        if (c3 == '\"' || c3 == '/' || c3 == '\\') {
            return c3;
        }
        if (c3 == 'b') {
            return '\b';
        }
        if (c3 == 'f') {
            return '\f';
        }
        if (c3 == 'n') {
            return '\n';
        }
        if (c3 == 'r') {
            return '\r';
        }
        if (c3 == 't') {
            return '\t';
        }
        if (c3 != 'u') {
            return m62115H2(c3);
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 4; i5++) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                m62153j2(" in character escape sequence", JsonToken.VALUE_STRING);
            }
            char[] cArr2 = this.f69757U;
            int i6 = this.f69559t;
            this.f69559t = i6 + 1;
            char c4 = cArr2[i6];
            int iM62223b = CharTypes.m62223b(c4);
            if (iM62223b < 0) {
                m62156m2(c4, "expected a hex-digit for character escape sequence");
            }
            i4 = (i4 << 4) | iM62223b;
        }
        return (char) i4;
    }

    /* JADX INFO: renamed from: E3 */
    protected final JsonToken m62409E3() {
        if (!m61996U0(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.m62366c())) {
            return m62427s3(46);
        }
        int i3 = this.f69559t;
        return m62383D3(46, i3 - 1, i3, false, 0);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public final String mo61987F0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(null);
        }
        if (this.f69762Z) {
            this.f69762Z = false;
            m62421l3();
        }
        return this.f69542D.m62837l();
    }

    /* JADX INFO: renamed from: F3 */
    protected final String m62410F3() {
        int i3 = this.f69559t;
        int i4 = this.f69761Y;
        int[] iArr = f69755l0;
        while (i3 < this.f69560u) {
            char[] cArr = this.f69757U;
            char c3 = cArr[i3];
            if (c3 < iArr.length && iArr[c3] != 0) {
                if (c3 != '\"') {
                    break;
                }
                int i5 = this.f69559t;
                this.f69559t = i3 + 1;
                return this.f69760X.m62764l(cArr, i5, i3 - i5, i4);
            }
            i4 = (i4 * 33) + c3;
            i3++;
        }
        int i6 = this.f69559t;
        this.f69559t = i3;
        return m62384G3(i6, i4, 34);
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public final String mo61988G0(String str) {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? mo62031r() : super.mo61988G0(str);
        }
        if (this.f69762Z) {
            this.f69762Z = false;
            m62421l3();
        }
        return this.f69542D.m62837l();
    }

    /* JADX INFO: renamed from: H3 */
    protected final JsonToken m62411H3() {
        int i3 = this.f69559t;
        int i4 = i3 - 1;
        int i5 = this.f69560u;
        if (i3 >= i5) {
            return m62385I3(true, i4);
        }
        int i6 = i3 + 1;
        char c3 = this.f69757U[i3];
        if (c3 > '9' || c3 < '0') {
            this.f69559t = i6;
            return m62425p3(c3, true);
        }
        if (c3 == '0') {
            return m62385I3(true, i4);
        }
        int i7 = 1;
        while (i6 < i5) {
            int i8 = i6 + 1;
            char c4 = this.f69757U[i6];
            if (c4 < '0' || c4 > '9') {
                if (c4 == '.' || c4 == 'e' || c4 == 'E') {
                    this.f69559t = i8;
                    return m62383D3(c4, i4, i8, true, i7);
                }
                this.f69559t = i6;
                if (this.f69540B.m62063h()) {
                    m62400d4(c4);
                }
                this.f69542D.m62824A(this.f69757U, i4, i6 - i4);
                return m62139h3(true, i7);
            }
            i7++;
            i6 = i8;
        }
        return m62385I3(true, i4);
    }

    /* JADX INFO: renamed from: J3 */
    protected final JsonToken m62412J3(int i3) {
        int i4 = this.f69559t;
        int i5 = i4 - 1;
        int i6 = this.f69560u;
        if (i3 == 48) {
            return m62385I3(false, i5);
        }
        int i7 = 1;
        while (i4 < i6) {
            int i8 = i4 + 1;
            char c3 = this.f69757U[i4];
            if (c3 < '0' || c3 > '9') {
                if (c3 == '.' || c3 == 'e' || c3 == 'E') {
                    this.f69559t = i8;
                    return m62383D3(c3, i5, i8, false, i7);
                }
                this.f69559t = i4;
                if (this.f69540B.m62063h()) {
                    m62400d4(c3);
                }
                this.f69542D.m62824A(this.f69757U, i5, i4 - i5);
                return m62139h3(false, i7);
            }
            i7++;
            i4 = i8;
        }
        this.f69559t = i5;
        return m62385I3(false, i5);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a A[DONT_INVERT, PHI: r10
      0x003a: PHI (r10v4 int) = (r10v3 int), (r10v22 int) binds: [B:9:0x002b, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x011b A[EDGE_INSN: B:56:0x011b->B:57:0x0123 BREAK  A[LOOP:0: B:3:0x000e->B:77:0x000e]] */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0108 A[SYNTHETIC] */
    /* JADX INFO: renamed from: K3 */
    protected int m62413K3(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        char c3;
        int iM61847g;
        int i3;
        char c4;
        int iM61847g2;
        int i4;
        char c5;
        int iM61847g3;
        char c6;
        int i5 = 3;
        int length = bArr.length - 3;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (this.f69559t >= this.f69560u) {
                m62429u3();
            }
            char[] cArr = this.f69757U;
            int i8 = this.f69559t;
            this.f69559t = i8 + 1;
            char c7 = cArr[i8];
            if (c7 > ' ') {
                int iM61847g4 = base64Variant.m61847g(c7);
                if (iM61847g4 < 0) {
                    if (c7 == '\"') {
                        break;
                    }
                    iM61847g4 = m62109B2(base64Variant, c7, 0);
                    if (iM61847g4 >= 0) {
                        if (i6 > length) {
                            i7 += i6;
                            outputStream.write(bArr, 0, i6);
                            i6 = 0;
                        }
                        if (this.f69559t >= this.f69560u) {
                            m62429u3();
                        }
                        char[] cArr2 = this.f69757U;
                        int i9 = this.f69559t;
                        this.f69559t = i9 + 1;
                        c3 = cArr2[i9];
                        iM61847g = base64Variant.m61847g(c3);
                        if (iM61847g < 0) {
                            iM61847g = m62109B2(base64Variant, c3, 1);
                        }
                        i3 = (iM61847g4 << 6) | iM61847g;
                        if (this.f69559t >= this.f69560u) {
                            m62429u3();
                        }
                        char[] cArr3 = this.f69757U;
                        int i10 = this.f69559t;
                        this.f69559t = i10 + 1;
                        c4 = cArr3[i10];
                        iM61847g2 = base64Variant.m61847g(c4);
                        if (iM61847g2 >= 0) {
                            if (iM61847g2 != -2) {
                                if (c4 == '\"') {
                                    int i11 = i6 + 1;
                                    bArr[i6] = (byte) (i3 >> 4);
                                    if (base64Variant.m61862x()) {
                                        this.f69559t--;
                                        m62114G2(base64Variant);
                                    }
                                    i6 = i11;
                                    break;
                                }
                                iM61847g2 = m62109B2(base64Variant, c4, 2);
                            }
                            if (iM61847g2 == -2) {
                                if (this.f69559t >= this.f69560u) {
                                    m62429u3();
                                }
                                char[] cArr4 = this.f69757U;
                                int i12 = this.f69559t;
                                this.f69559t = i12 + 1;
                                c6 = cArr4[i12];
                                if (base64Variant.m61863y(c6)) {
                                }
                                bArr[i6] = (byte) (i3 >> 4);
                                i6++;
                            }
                        }
                        i4 = (i3 << 6) | iM61847g2;
                        if (this.f69559t >= this.f69560u) {
                            m62429u3();
                        }
                        char[] cArr5 = this.f69757U;
                        int i13 = this.f69559t;
                        this.f69559t = i13 + 1;
                        c5 = cArr5[i13];
                        iM61847g3 = base64Variant.m61847g(c5);
                        if (iM61847g3 >= 0) {
                            if (iM61847g3 == -2) {
                                if (c5 == '\"') {
                                    int i14 = i6 + 1;
                                    bArr[i6] = (byte) (i4 >> 10);
                                    i6 += 2;
                                    bArr[i14] = (byte) (i4 >> 2);
                                    if (base64Variant.m61862x()) {
                                        break;
                                    }
                                    this.f69559t--;
                                    m62114G2(base64Variant);
                                    break;
                                }
                                iM61847g3 = m62109B2(base64Variant, c5, 3);
                            }
                            if (iM61847g3 == -2) {
                                int i15 = i6 + 1;
                                bArr[i6] = (byte) (i4 >> 10);
                                i6 += 2;
                                bArr[i15] = (byte) (i4 >> 2);
                            }
                            i5 = 3;
                        }
                        int i16 = (i4 << 6) | iM61847g3;
                        bArr[i6] = (byte) (i16 >> 16);
                        int i17 = i6 + 2;
                        bArr[i6 + 1] = (byte) (i16 >> 8);
                        i6 += 3;
                        bArr[i17] = (byte) i16;
                        i5 = 3;
                    }
                } else {
                    if (i6 > length) {
                        i7 += i6;
                        outputStream.write(bArr, 0, i6);
                        i6 = 0;
                    }
                    if (this.f69559t >= this.f69560u) {
                        m62429u3();
                    }
                    char[] cArr6 = this.f69757U;
                    int i18 = this.f69559t;
                    this.f69559t = i18 + 1;
                    c3 = cArr6[i18];
                    iM61847g = base64Variant.m61847g(c3);
                    if (iM61847g < 0) {
                        iM61847g = m62109B2(base64Variant, c3, 1);
                    }
                    i3 = (iM61847g4 << 6) | iM61847g;
                    if (this.f69559t >= this.f69560u) {
                        m62429u3();
                    }
                    char[] cArr7 = this.f69757U;
                    int i19 = this.f69559t;
                    this.f69559t = i19 + 1;
                    c4 = cArr7[i19];
                    iM61847g2 = base64Variant.m61847g(c4);
                    if (iM61847g2 >= 0) {
                        if (iM61847g2 != -2) {
                            if (c4 == '\"') {
                                int i110 = i6 + 1;
                                bArr[i6] = (byte) (i3 >> 4);
                                if (base64Variant.m61862x()) {
                                    this.f69559t--;
                                    m62114G2(base64Variant);
                                }
                                i6 = i110;
                                break;
                            }
                            iM61847g2 = m62109B2(base64Variant, c4, 2);
                        }
                        if (iM61847g2 == -2) {
                            if (this.f69559t >= this.f69560u) {
                                m62429u3();
                            }
                            char[] cArr8 = this.f69757U;
                            int i111 = this.f69559t;
                            this.f69559t = i111 + 1;
                            c6 = cArr8[i111];
                            if (base64Variant.m61863y(c6) && m62109B2(base64Variant, c6, i5) != -2) {
                                throw m62135d3(base64Variant, c6, i5, "expected padding character '" + base64Variant.m61858t() + "'");
                            }
                            bArr[i6] = (byte) (i3 >> 4);
                            i6++;
                        }
                    }
                    i4 = (i3 << 6) | iM61847g2;
                    if (this.f69559t >= this.f69560u) {
                        m62429u3();
                    }
                    char[] cArr9 = this.f69757U;
                    int i112 = this.f69559t;
                    this.f69559t = i112 + 1;
                    c5 = cArr9[i112];
                    iM61847g3 = base64Variant.m61847g(c5);
                    if (iM61847g3 >= 0) {
                        if (iM61847g3 == -2) {
                            if (c5 == '\"') {
                                int i113 = i6 + 1;
                                bArr[i6] = (byte) (i4 >> 10);
                                i6 += 2;
                                bArr[i113] = (byte) (i4 >> 2);
                                if (base64Variant.m61862x()) {
                                    break;
                                }
                                this.f69559t--;
                                m62114G2(base64Variant);
                                break;
                            }
                            iM61847g3 = m62109B2(base64Variant, c5, 3);
                        }
                        if (iM61847g3 == -2) {
                            int i114 = i6 + 1;
                            bArr[i6] = (byte) (i4 >> 10);
                            i6 += 2;
                            bArr[i114] = (byte) (i4 >> 2);
                        }
                        i5 = 3;
                    }
                    int i115 = (i4 << 6) | iM61847g3;
                    bArr[i6] = (byte) (i115 >> 16);
                    int i116 = i6 + 2;
                    bArr[i6 + 1] = (byte) (i115 >> 8);
                    i6 += 3;
                    bArr[i116] = (byte) i115;
                    i5 = 3;
                }
            }
            i5 = 3;
        }
        this.f69762Z = false;
        if (i6 <= 0) {
            return i7;
        }
        int i20 = i7 + i6;
        outputStream.write(bArr, 0, i6);
        return i20;
    }

    /* JADX INFO: renamed from: L3 */
    protected void m62414L3(String str) {
        m62415M3(str, m62123Q2());
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: M2 */
    protected void mo62118M2() {
        char[] cArr;
        super.mo62118M2();
        this.f69760X.m62768r();
        if (!this.f69758V || (cArr = this.f69757U) == null) {
            return;
        }
        this.f69757U = null;
        this.f69557r.m62272s(cArr);
    }

    /* JADX INFO: renamed from: M3 */
    protected void m62415M3(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        do {
            if (this.f69559t < this.f69560u || m62428t3()) {
                char c3 = this.f69757U[this.f69559t];
                if (Character.isJavaIdentifierPart(c3)) {
                    this.f69559t++;
                    sb.append(c3);
                }
            }
            m62150f2("Unrecognized token '%s': was expecting %s", sb, str2);
        } while (sb.length() < 256);
        sb.append("...");
        m62150f2("Unrecognized token '%s': was expecting %s", sb, str2);
    }

    /* JADX INFO: renamed from: P3 */
    protected final void m62416P3() {
        if (this.f69559t < this.f69560u || m62428t3()) {
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            if (cArr[i3] == '\n') {
                this.f69559t = i3 + 1;
            }
        }
        this.f69562w++;
        this.f69563x = this.f69559t;
    }

    /* JADX INFO: renamed from: V3 */
    protected final void m62417V3() {
        this.f69762Z = false;
        int i3 = this.f69559t;
        int i4 = this.f69560u;
        char[] cArr = this.f69757U;
        while (true) {
            if (i3 >= i4) {
                this.f69559t = i3;
                if (!m62428t3()) {
                    m62153j2(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
                }
                i3 = this.f69559t;
                i4 = this.f69560u;
            }
            int i5 = i3 + 1;
            char c3 = cArr[i3];
            if (c3 <= '\\') {
                if (c3 == '\\') {
                    this.f69559t = i5;
                    mo62111D2();
                    i3 = this.f69559t;
                    i4 = this.f69560u;
                } else if (c3 <= '\"') {
                    if (c3 == '\"') {
                        this.f69559t = i5;
                        return;
                    } else if (c3 < ' ') {
                        this.f69559t = i5;
                        m62122P2(c3, "string value");
                    }
                }
            }
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: e4 */
    protected char m62418e4(String str) {
        return m62419f4(str, null);
    }

    /* JADX INFO: renamed from: f4 */
    protected char m62419f4(String str, JsonToken jsonToken) {
        if (this.f69559t >= this.f69560u && !m62428t3()) {
            m62153j2(str, jsonToken);
        }
        char[] cArr = this.f69757U;
        int i3 = this.f69559t;
        this.f69559t = i3 + 1;
        return cArr[i3];
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h0 */
    public JacksonFeatureSet mo62012h0() {
        return ParserBase.f69538S;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h1 */
    public String mo62013h1() throws JsonParseException {
        JsonToken jsonTokenM62411H3;
        this.f69547I = 0;
        JsonToken jsonToken = this.f69576f;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            m62381A3();
            return null;
        }
        if (this.f69762Z) {
            m62417V3();
        }
        int iM62393W3 = m62393W3();
        if (iM62393W3 < 0) {
            close();
            this.f69576f = null;
            return null;
        }
        this.f69546H = null;
        if (iM62393W3 == 93 || iM62393W3 == 125) {
            m62402j3(iM62393W3);
            return null;
        }
        if (this.f69540B.m62359p()) {
            iM62393W3 = m62390S3(iM62393W3);
            if ((this.f69429b & f69747d0) != 0 && (iM62393W3 == 93 || iM62393W3 == 125)) {
                m62402j3(iM62393W3);
                return null;
            }
        }
        if (!this.f69540B.m62062g()) {
            m62396Z3();
            m62382B3(iM62393W3);
            return null;
        }
        m62397a4();
        String strM62410F3 = iM62393W3 == 34 ? m62410F3() : m62426q3(iM62393W3);
        this.f69540B.m62363t(strM62410F3);
        this.f69576f = jsonToken2;
        int iM62388Q3 = m62388Q3();
        m62396Z3();
        if (iM62388Q3 == 34) {
            this.f69762Z = true;
            this.f69541C = JsonToken.VALUE_STRING;
            return strM62410F3;
        }
        if (iM62388Q3 == 45) {
            jsonTokenM62411H3 = m62411H3();
        } else if (iM62388Q3 == 46) {
            jsonTokenM62411H3 = m62409E3();
        } else if (iM62388Q3 == 91) {
            jsonTokenM62411H3 = JsonToken.START_ARRAY;
        } else if (iM62388Q3 == 102) {
            m62404v3();
            jsonTokenM62411H3 = JsonToken.VALUE_FALSE;
        } else if (iM62388Q3 == 110) {
            m62405w3();
            jsonTokenM62411H3 = JsonToken.VALUE_NULL;
        } else if (iM62388Q3 == 116) {
            m62407z3();
            jsonTokenM62411H3 = JsonToken.VALUE_TRUE;
        } else if (iM62388Q3 != 123) {
            switch (iM62388Q3) {
                case 48:
                case 49:
                case 50:
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    jsonTokenM62411H3 = m62412J3(iM62388Q3);
                    break;
                default:
                    jsonTokenM62411H3 = m62427s3(iM62388Q3);
                    break;
            }
        } else {
            jsonTokenM62411H3 = JsonToken.START_OBJECT;
        }
        this.f69541C = jsonTokenM62411H3;
        return strM62410F3;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i1 */
    public final String mo62016i1() {
        if (this.f69576f != JsonToken.FIELD_NAME) {
            if (mo62019j1() == JsonToken.VALUE_STRING) {
                return mo62018j0();
            }
            return null;
        }
        this.f69544F = false;
        JsonToken jsonToken = this.f69541C;
        this.f69541C = null;
        this.f69576f = jsonToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.f69762Z) {
                this.f69762Z = false;
                m62421l3();
            }
            return this.f69542D.m62837l();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public final String mo62018j0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return m62423n3(jsonToken);
        }
        if (this.f69762Z) {
            this.f69762Z = false;
            m62421l3();
        }
        return this.f69542D.m62837l();
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public final JsonToken mo62019j1() throws JsonParseException {
        JsonToken jsonTokenM62411H3;
        JsonToken jsonToken = this.f69576f;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return m62381A3();
        }
        this.f69547I = 0;
        if (this.f69762Z) {
            m62417V3();
        }
        int iM62393W3 = m62393W3();
        if (iM62393W3 < 0) {
            close();
            this.f69576f = null;
            return null;
        }
        this.f69546H = null;
        if (iM62393W3 == 93 || iM62393W3 == 125) {
            m62402j3(iM62393W3);
            return this.f69576f;
        }
        if (this.f69540B.m62359p()) {
            iM62393W3 = m62390S3(iM62393W3);
            if ((this.f69429b & f69747d0) != 0 && (iM62393W3 == 93 || iM62393W3 == 125)) {
                m62402j3(iM62393W3);
                return this.f69576f;
            }
        }
        boolean zM62062g = this.f69540B.m62062g();
        if (zM62062g) {
            m62397a4();
            this.f69540B.m62363t(iM62393W3 == 34 ? m62410F3() : m62426q3(iM62393W3));
            this.f69576f = jsonToken2;
            iM62393W3 = m62388Q3();
        }
        m62396Z3();
        if (iM62393W3 == 34) {
            this.f69762Z = true;
            jsonTokenM62411H3 = JsonToken.VALUE_STRING;
        } else if (iM62393W3 == 91) {
            if (!zM62062g) {
                this.f69540B = this.f69540B.m62357m(this.f69565z, this.f69539A);
            }
            jsonTokenM62411H3 = JsonToken.START_ARRAY;
        } else if (iM62393W3 == 102) {
            m62404v3();
            jsonTokenM62411H3 = JsonToken.VALUE_FALSE;
        } else if (iM62393W3 == 110) {
            m62405w3();
            jsonTokenM62411H3 = JsonToken.VALUE_NULL;
        } else if (iM62393W3 == 116) {
            m62407z3();
            jsonTokenM62411H3 = JsonToken.VALUE_TRUE;
        } else if (iM62393W3 == 123) {
            if (!zM62062g) {
                this.f69540B = this.f69540B.m62358n(this.f69565z, this.f69539A);
            }
            jsonTokenM62411H3 = JsonToken.START_OBJECT;
        } else if (iM62393W3 == 125) {
            m62156m2(iM62393W3, "expected a value");
            m62407z3();
            jsonTokenM62411H3 = JsonToken.VALUE_TRUE;
        } else if (iM62393W3 == 45) {
            jsonTokenM62411H3 = m62411H3();
        } else if (iM62393W3 != 46) {
            switch (iM62393W3) {
                case 48:
                case 49:
                case 50:
                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                case IronSourceConstants.SET_USER_ID /* 52 */:
                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    jsonTokenM62411H3 = m62412J3(iM62393W3);
                    break;
                default:
                    jsonTokenM62411H3 = m62427s3(iM62393W3);
                    break;
            }
        } else {
            jsonTokenM62411H3 = m62409E3();
        }
        if (zM62062g) {
            this.f69541C = jsonTokenM62411H3;
            return this.f69576f;
        }
        this.f69576f = jsonTokenM62411H3;
        return jsonTokenM62411H3;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k0 */
    public final char[] mo62021k0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return null;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c != 5) {
            if (iM62068c != 6) {
                if (iM62068c != 7 && iM62068c != 8) {
                    return this.f69576f.m62066a();
                }
            } else if (this.f69762Z) {
                this.f69762Z = false;
                m62421l3();
            }
            return this.f69542D.m62844u();
        }
        if (!this.f69544F) {
            String strMo62057b = this.f69540B.mo62057b();
            int length = strMo62057b.length();
            char[] cArr = this.f69543E;
            if (cArr == null) {
                this.f69543E = this.f69557r.m62259f(length);
            } else if (cArr.length < length) {
                this.f69543E = new char[length];
            }
            strMo62057b.getChars(0, length, this.f69543E, 0);
            this.f69544F = true;
        }
        return this.f69543E;
    }

    /* JADX INFO: renamed from: k3 */
    protected byte[] m62420k3(Base64Variant base64Variant) {
        ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
        while (true) {
            if (this.f69559t >= this.f69560u) {
                m62429u3();
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            this.f69559t = i3 + 1;
            char c3 = cArr[i3];
            if (c3 > ' ') {
                int iM61847g = base64Variant.m61847g(c3);
                if (iM61847g < 0) {
                    if (c3 == '\"') {
                        return byteArrayBuilderM62113F2.m62800n();
                    }
                    iM61847g = m62109B2(base64Variant, c3, 0);
                    if (iM61847g < 0) {
                        continue;
                    }
                }
                if (this.f69559t >= this.f69560u) {
                    m62429u3();
                }
                char[] cArr2 = this.f69757U;
                int i4 = this.f69559t;
                this.f69559t = i4 + 1;
                char c4 = cArr2[i4];
                int iM61847g2 = base64Variant.m61847g(c4);
                if (iM61847g2 < 0) {
                    iM61847g2 = m62109B2(base64Variant, c4, 1);
                }
                int i5 = (iM61847g << 6) | iM61847g2;
                if (this.f69559t >= this.f69560u) {
                    m62429u3();
                }
                char[] cArr3 = this.f69757U;
                int i6 = this.f69559t;
                this.f69559t = i6 + 1;
                char c5 = cArr3[i6];
                int iM61847g3 = base64Variant.m61847g(c5);
                if (iM61847g3 < 0) {
                    if (iM61847g3 != -2) {
                        if (c5 == '\"') {
                            byteArrayBuilderM62113F2.m62790b(i5 >> 4);
                            if (base64Variant.m61862x()) {
                                this.f69559t--;
                                m62114G2(base64Variant);
                            }
                            return byteArrayBuilderM62113F2.m62800n();
                        }
                        iM61847g3 = m62109B2(base64Variant, c5, 2);
                    }
                    if (iM61847g3 == -2) {
                        if (this.f69559t >= this.f69560u) {
                            m62429u3();
                        }
                        char[] cArr4 = this.f69757U;
                        int i7 = this.f69559t;
                        this.f69559t = i7 + 1;
                        char c6 = cArr4[i7];
                        if (!base64Variant.m61863y(c6) && m62109B2(base64Variant, c6, 3) != -2) {
                            throw m62135d3(base64Variant, c6, 3, "expected padding character '" + base64Variant.m61858t() + "'");
                        }
                        byteArrayBuilderM62113F2.m62790b(i5 >> 4);
                    }
                }
                int i8 = (i5 << 6) | iM61847g3;
                if (this.f69559t >= this.f69560u) {
                    m62429u3();
                }
                char[] cArr5 = this.f69757U;
                int i9 = this.f69559t;
                this.f69559t = i9 + 1;
                char c7 = cArr5[i9];
                int iM61847g4 = base64Variant.m61847g(c7);
                if (iM61847g4 < 0) {
                    if (iM61847g4 != -2) {
                        if (c7 == '\"') {
                            byteArrayBuilderM62113F2.m62792d(i8 >> 2);
                            if (base64Variant.m61862x()) {
                                this.f69559t--;
                                m62114G2(base64Variant);
                            }
                            return byteArrayBuilderM62113F2.m62800n();
                        }
                        iM61847g4 = m62109B2(base64Variant, c7, 3);
                    }
                    if (iM61847g4 == -2) {
                        byteArrayBuilderM62113F2.m62792d(i8 >> 2);
                    }
                }
                byteArrayBuilderM62113F2.m62791c((i8 << 6) | iM61847g4);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public final int mo62024l0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == null) {
            return 0;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c == 5) {
            return this.f69540B.mo62057b().length();
        }
        if (iM62068c != 6) {
            if (iM62068c != 7 && iM62068c != 8) {
                return this.f69576f.m62066a().length;
            }
        } else if (this.f69762Z) {
            this.f69762Z = false;
            m62421l3();
        }
        return this.f69542D.m62828F();
    }

    /* JADX INFO: renamed from: l3 */
    protected final void m62421l3() {
        int i3 = this.f69559t;
        int i4 = this.f69560u;
        if (i3 < i4) {
            int[] iArr = f69755l0;
            int length = iArr.length;
            do {
                char[] cArr = this.f69757U;
                char c3 = cArr[i3];
                if (c3 < length && iArr[c3] != 0) {
                    if (c3 != '\"') {
                        break;
                    }
                    TextBuffer textBuffer = this.f69542D;
                    int i5 = this.f69559t;
                    textBuffer.m62824A(cArr, i5, i3 - i5);
                    this.f69559t = i3 + 1;
                    return;
                }
                i3++;
            } while (i3 < i4);
        }
        TextBuffer textBuffer2 = this.f69542D;
        char[] cArr2 = this.f69757U;
        int i6 = this.f69559t;
        textBuffer2.m62849z(cArr2, i6, i3 - i6);
        this.f69559t = i3;
        m62422m3();
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) throws JsonParseException {
        byte[] bArr;
        JsonToken jsonToken = this.f69576f;
        if (jsonToken == JsonToken.VALUE_EMBEDDED_OBJECT && (bArr = this.f69546H) != null) {
            return bArr;
        }
        if (jsonToken != JsonToken.VALUE_STRING) {
            m62148a2("Current token (" + this.f69576f + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f69762Z) {
            try {
                this.f69546H = m62420k3(base64Variant);
                this.f69762Z = false;
            } catch (IllegalArgumentException e3) {
                throw m62005b("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e3.getMessage());
            }
        } else if (this.f69546H == null) {
            ByteArrayBuilder byteArrayBuilderM62113F2 = m62113F2();
            m62144H1(mo62018j0(), byteArrayBuilderM62113F2, base64Variant);
            this.f69546H = byteArrayBuilderM62113F2.m62800n();
        }
        return this.f69546H;
    }

    /* JADX INFO: renamed from: m3 */
    protected void m62422m3() {
        char[] cArrM62842s = this.f69542D.m62842s();
        int iM62843t = this.f69542D.m62843t();
        int[] iArr = f69755l0;
        int length = iArr.length;
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                m62153j2(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            this.f69559t = i3 + 1;
            char cMo62111D2 = cArr[i3];
            if (cMo62111D2 < length && iArr[cMo62111D2] != 0) {
                if (cMo62111D2 == '\"') {
                    this.f69542D.m62827E(iM62843t);
                    return;
                } else if (cMo62111D2 == '\\') {
                    cMo62111D2 = mo62111D2();
                } else if (cMo62111D2 < ' ') {
                    m62122P2(cMo62111D2, "string value");
                }
            }
            if (iM62843t >= cArrM62842s.length) {
                cArrM62842s = this.f69542D.m62840p();
                iM62843t = 0;
            }
            cArrM62842s[iM62843t] = cMo62111D2;
            iM62843t++;
        }
    }

    /* JADX INFO: renamed from: n3 */
    protected final String m62423n3(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int iM62068c = jsonToken.m62068c();
        if (iM62068c != 5) {
            return (iM62068c == 6 || iM62068c == 7 || iM62068c == 8) ? this.f69542D.m62837l() : jsonToken.m62067b();
        }
        return this.f69540B.mo62057b();
    }

    /* JADX INFO: renamed from: o3 */
    protected JsonToken m62424o3() {
        char[] cArrM62838m = this.f69542D.m62838m();
        int iM62843t = this.f69542D.m62843t();
        while (true) {
            if (this.f69559t >= this.f69560u && !m62428t3()) {
                m62153j2(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
            }
            char[] cArr = this.f69757U;
            int i3 = this.f69559t;
            this.f69559t = i3 + 1;
            char cMo62111D2 = cArr[i3];
            if (cMo62111D2 <= '\\') {
                if (cMo62111D2 == '\\') {
                    cMo62111D2 = mo62111D2();
                } else if (cMo62111D2 <= '\'') {
                    if (cMo62111D2 == '\'') {
                        this.f69542D.m62827E(iM62843t);
                        return JsonToken.VALUE_STRING;
                    }
                    if (cMo62111D2 < ' ') {
                        m62122P2(cMo62111D2, "string value");
                    }
                }
            }
            if (iM62843t >= cArrM62838m.length) {
                cArrM62838m = this.f69542D.m62840p();
                iM62843t = 0;
            }
            cArrM62838m[iM62843t] = cMo62111D2;
            iM62843t++;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: p */
    public ObjectCodec mo62029p() {
        return this.f69759W;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* JADX INFO: renamed from: p3 */
    protected com.fasterxml.jackson.core.JsonToken m62425p3(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        int i3 = (this.f69559t - this.f69563x) + 1;
        return new JsonLocation(m62108A2(), -1L, ((long) this.f69559t) + this.f69561v, this.f69562w, i3);
    }

    /* JADX INFO: renamed from: q3 */
    protected String m62426q3(int i3) {
        boolean zIsJavaIdentifierPart;
        if (i3 == 39 && (this.f69429b & f69751h0) != 0) {
            return m62408C3();
        }
        if ((this.f69429b & f69752i0) == 0) {
            m62156m2(i3, "was expecting double-quote to start field name");
        }
        int[] iArrM62230i = CharTypes.m62230i();
        int length = iArrM62230i.length;
        if (i3 < length) {
            zIsJavaIdentifierPart = iArrM62230i[i3] == 0;
        } else {
            zIsJavaIdentifierPart = Character.isJavaIdentifierPart((char) i3);
        }
        if (!zIsJavaIdentifierPart) {
            m62156m2(i3, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i4 = this.f69559t;
        int i5 = this.f69761Y;
        int i6 = this.f69560u;
        if (i4 < i6) {
            do {
                char[] cArr = this.f69757U;
                char c3 = cArr[i4];
                if (c3 < length) {
                    if (iArrM62230i[c3] != 0) {
                        int i7 = this.f69559t - 1;
                        this.f69559t = i4;
                        return this.f69760X.m62764l(cArr, i7, i4 - i7, i5);
                    }
                } else if (!Character.isJavaIdentifierPart(c3)) {
                    int i8 = this.f69559t - 1;
                    this.f69559t = i4;
                    return this.f69760X.m62764l(this.f69757U, i8, i4 - i8, i5);
                }
                i5 = (i5 * 33) + c3;
                i4++;
            } while (i4 < i6);
        }
        int i9 = this.f69559t - 1;
        this.f69559t = i4;
        return m62403r3(i9, i5, iArrM62230i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo62032r0() {
        JsonToken jsonToken = this.f69576f;
        if (jsonToken != null) {
            int iM62068c = jsonToken.m62068c();
            if (iM62068c != 6) {
                if (iM62068c != 7) {
                }
            } else if (this.f69762Z) {
                this.f69762Z = false;
                m62421l3();
            }
            return this.f69542D.m62845v();
        }
        return 0;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this.f69762Z || this.f69576f != JsonToken.VALUE_STRING) {
            byte[] bArrMo62025m = mo62025m(base64Variant);
            outputStream.write(bArrMo62025m);
            return bArrMo62025m.length;
        }
        byte[] bArrM62257d = this.f69557r.m62257d();
        try {
            return m62413K3(base64Variant, outputStream, bArrM62257d);
        } finally {
            this.f69557r.m62268o(bArrM62257d);
        }
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        if (this.f69576f != JsonToken.FIELD_NAME) {
            return new JsonLocation(m62108A2(), -1L, this.f69564y - 1, this.f69565z, this.f69539A);
        }
        return new JsonLocation(m62108A2(), -1L, this.f69561v + (this.f69763a0 - 1), this.f69764b0, this.f69765c0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX INFO: renamed from: s3 */
    protected JsonToken m62427s3(int i3) {
        if (i3 != 39) {
            if (i3 == 73) {
                m62430x3("Infinity", 1);
                if ((this.f69429b & f69749f0) != 0) {
                    return m62137f3("Infinity", Double.POSITIVE_INFINITY);
                }
                m62148a2("Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            } else if (i3 == 78) {
                m62430x3("NaN", 1);
                if ((this.f69429b & f69749f0) != 0) {
                    return m62137f3("NaN", Double.NaN);
                }
                m62148a2("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
            } else if (i3 != 93) {
                if (i3 == 43) {
                    if (this.f69559t >= this.f69560u && !m62428t3()) {
                        m62154k2(JsonToken.VALUE_NUMBER_INT);
                    }
                    char[] cArr = this.f69757U;
                    int i4 = this.f69559t;
                    this.f69559t = i4 + 1;
                    return m62425p3(cArr[i4], false);
                }
                if (i3 == 44) {
                    if (!this.f69540B.m62063h() && (this.f69429b & f69750g0) != 0) {
                        this.f69559t--;
                        return JsonToken.VALUE_NULL;
                    }
                }
            } else if (this.f69540B.m62061f()) {
                if (!this.f69540B.m62063h()) {
                    this.f69559t--;
                    return JsonToken.VALUE_NULL;
                }
            }
        } else if ((this.f69429b & f69751h0) != 0) {
            return m62424o3();
        }
        if (Character.isJavaIdentifierStart(i3)) {
            m62415M3("" + ((char) i3), m62123Q2());
        }
        m62156m2(i3, "expected a valid value " + m62124R2());
        return null;
    }

    /* JADX INFO: renamed from: t3 */
    protected boolean m62428t3() throws IOException {
        Reader reader = this.f69756T;
        if (reader != null) {
            char[] cArr = this.f69757U;
            int i3 = reader.read(cArr, 0, cArr.length);
            if (i3 > 0) {
                int i4 = this.f69560u;
                long j3 = i4;
                this.f69561v += j3;
                this.f69563x -= i4;
                this.f69763a0 -= j3;
                this.f69559t = 0;
                this.f69560u = i3;
                return true;
            }
            mo62141z2();
            if (i3 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f69560u);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u3 */
    protected void m62429u3() {
        if (m62428t3()) {
            return;
        }
        m62152i2();
    }

    /* JADX INFO: renamed from: x3 */
    protected final void m62430x3(String str, int i3) {
        int i4;
        int length = str.length();
        if (this.f69559t + length >= this.f69560u) {
            m62406y3(str, i3);
            return;
        }
        do {
            if (this.f69757U[this.f69559t] != str.charAt(i3)) {
                m62414L3(str.substring(0, i3));
            }
            i4 = this.f69559t + 1;
            this.f69559t = i4;
            i3++;
        } while (i3 < length);
        char c3 = this.f69757U[i4];
        if (c3 < '0' || c3 == ']' || c3 == '}') {
            return;
        }
        m62401i3(str, i3, c3);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    /* JADX INFO: renamed from: z2 */
    protected void mo62141z2() throws IOException {
        if (this.f69756T != null) {
            if (this.f69557r.m62267n() || m61996U0(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this.f69756T.close();
            }
            this.f69756T = null;
        }
    }
}
