package androidx.constraintlayout.core.parser;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes13.dex */
public class CLParser {

    /* JADX INFO: renamed from: d */
    static boolean f32590d;

    /* JADX INFO: renamed from: a */
    private String f32591a;

    /* JADX INFO: renamed from: b */
    private boolean f32592b = false;

    /* JADX INFO: renamed from: c */
    private int f32593c;

    /* JADX INFO: loaded from: classes2.dex */
    enum TYPE {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public CLParser(String str) {
        this.f32591a = str;
    }

    /* JADX INFO: renamed from: a */
    private CLElement m24797a(CLElement cLElement, int i3, TYPE type, boolean z2, char[] cArr) {
        CLElement cLElementM24794a0;
        if (f32590d) {
            System.out.println("CREATE " + type + " at " + cArr[i3]);
        }
        switch (type.ordinal()) {
            case 1:
                cLElementM24794a0 = CLObject.m24794a0(cArr);
                i3++;
                break;
            case 2:
                cLElementM24794a0 = CLArray.m24749a0(cArr);
                i3++;
                break;
            case 3:
                cLElementM24794a0 = CLNumber.m24793y(cArr);
                break;
            case 4:
                cLElementM24794a0 = CLString.m24803y(cArr);
                break;
            case 5:
                cLElementM24794a0 = CLKey.m24789c0(cArr);
                break;
            case 6:
                cLElementM24794a0 = CLToken.m24805y(cArr);
                break;
            default:
                cLElementM24794a0 = null;
                break;
        }
        if (cLElementM24794a0 == null) {
            return null;
        }
        cLElementM24794a0.m24786v(this.f32593c);
        if (z2) {
            cLElementM24794a0.m24787w(i3);
        }
        if (cLElement instanceof CLContainer) {
            cLElementM24794a0.m24784s((CLContainer) cLElement);
        }
        return cLElementM24794a0;
    }

    /* JADX INFO: renamed from: b */
    private CLElement m24798b(int i3, char c3, CLElement cLElement, char[] cArr) throws CLParsingException {
        if (c3 == '\t' || c3 == '\n' || c3 == '\r' || c3 == ' ') {
            return cLElement;
        }
        if (c3 == '\"' || c3 == '\'') {
            return cLElement instanceof CLObject ? m24797a(cLElement, i3, TYPE.KEY, true, cArr) : m24797a(cLElement, i3, TYPE.STRING, true, cArr);
        }
        if (c3 == '[') {
            return m24797a(cLElement, i3, TYPE.ARRAY, true, cArr);
        }
        if (c3 != ']') {
            if (c3 == '{') {
                return m24797a(cLElement, i3, TYPE.OBJECT, true, cArr);
            }
            if (c3 != '}') {
                switch (c3) {
                    case '+':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        return m24797a(cLElement, i3, TYPE.NUMBER, true, cArr);
                    case ',':
                    case ':':
                        return cLElement;
                    case '/':
                        int i4 = i3 + 1;
                        if (i4 >= cArr.length || cArr[i4] != '/') {
                            return cLElement;
                        }
                        this.f32592b = true;
                        return cLElement;
                    default:
                        if (!(cLElement instanceof CLContainer) || (cLElement instanceof CLObject)) {
                            return m24797a(cLElement, i3, TYPE.KEY, true, cArr);
                        }
                        CLElement cLElementM24797a = m24797a(cLElement, i3, TYPE.TOKEN, true, cArr);
                        CLToken cLToken = (CLToken) cLElementM24797a;
                        if (cLToken.m24806z(c3, i3)) {
                            return cLElementM24797a;
                        }
                        throw new CLParsingException("incorrect token <" + c3 + "> at line " + this.f32593c, cLToken);
                }
            }
        }
        cLElement.m24785u(i3 - 1);
        CLElement cLElementM24776e = cLElement.m24776e();
        cLElementM24776e.m24785u(i3);
        return cLElementM24776e;
    }

    /* JADX INFO: renamed from: d */
    public static CLObject m24799d(String str) {
        return new CLParser(str).m24800c();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x014c A[EDGE_INSN: B:106:0x014c->B:116:? BREAK  A[LOOP:1: B:14:0x0036->B:86:0x0146], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX INFO: renamed from: c */
    public CLObject m24800c() throws CLParsingException {
        boolean z2;
        long j3;
        char c3;
        long j4;
        CLToken cLToken;
        long j5;
        char[] charArray = this.f32591a.toCharArray();
        int length = charArray.length;
        int i3 = 1;
        this.f32593c = 1;
        boolean z3 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                i4 = -1;
                break;
            }
            char c4 = charArray[i4];
            if (c4 == '{') {
                break;
            }
            if (c4 == '\n') {
                this.f32593c++;
            }
            i4++;
        }
        if (i4 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        CLObject cLObjectM24794a0 = CLObject.m24794a0(charArray);
        cLObjectM24794a0.m24786v(this.f32593c);
        cLObjectM24794a0.m24787w(i4);
        int i5 = i4 + 1;
        CLElement cLElementM24776e = cLObjectM24794a0;
        while (i5 < length) {
            char c5 = charArray[i5];
            if (c5 == '\n') {
                this.f32593c += i3;
            }
            if (this.f32592b) {
                if (c5 == '\n') {
                    this.f32592b = z3;
                    if (cLElementM24776e == null) {
                        break;
                        break;
                    }
                    if (cLElementM24776e.m24783p()) {
                        cLElementM24776e = m24798b(i5, c5, cLElementM24776e, charArray);
                    } else if (cLElementM24776e instanceof CLObject) {
                        if (c5 == '}') {
                            cLElementM24776e.m24785u(i5 - 1);
                        } else {
                            cLElementM24776e = m24798b(i5, c5, cLElementM24776e, charArray);
                        }
                    } else if (cLElementM24776e instanceof CLArray) {
                        z2 = cLElementM24776e instanceof CLString;
                        if (z2) {
                            j5 = cLElementM24776e.f32582c;
                            if (charArray[(int) j5] == c5) {
                                cLElementM24776e.m24787w(j5 + 1);
                                cLElementM24776e.m24785u(i5 - 1);
                            }
                        } else {
                            if (cLElementM24776e instanceof CLToken) {
                                cLToken = (CLToken) cLElementM24776e;
                                if (!cLToken.m24806z(c5, i5)) {
                                    throw new CLParsingException("parsing incorrect token " + cLToken.m24775d() + " at line " + this.f32593c, cLToken);
                                }
                            }
                            if (cLElementM24776e instanceof CLKey) {
                                j3 = cLElementM24776e.f32582c;
                                c3 = charArray[(int) j3];
                                if (c3 != '\'') {
                                    cLElementM24776e.m24787w(j3 + 1);
                                    cLElementM24776e.m24785u(i5 - 1);
                                } else {
                                    cLElementM24776e.m24787w(j3 + 1);
                                    cLElementM24776e.m24785u(i5 - 1);
                                }
                            } else {
                                j3 = cLElementM24776e.f32582c;
                                c3 = charArray[(int) j3];
                                if (c3 != '\'') {
                                    cLElementM24776e.m24787w(j3 + 1);
                                    cLElementM24776e.m24785u(i5 - 1);
                                } else {
                                    cLElementM24776e.m24787w(j3 + 1);
                                    cLElementM24776e.m24785u(i5 - 1);
                                }
                            }
                            if (!cLElementM24776e.m24783p()) {
                                j4 = i5 - 1;
                                cLElementM24776e.m24785u(j4);
                                if (c5 != '}') {
                                    cLElementM24776e = cLElementM24776e.m24776e();
                                    cLElementM24776e.m24785u(j4);
                                    if (cLElementM24776e instanceof CLKey) {
                                        cLElementM24776e = cLElementM24776e.m24776e();
                                        cLElementM24776e.m24785u(j4);
                                    }
                                } else {
                                    cLElementM24776e = cLElementM24776e.m24776e();
                                    cLElementM24776e.m24785u(j4);
                                    if (cLElementM24776e instanceof CLKey) {
                                        cLElementM24776e = cLElementM24776e.m24776e();
                                        cLElementM24776e.m24785u(j4);
                                    }
                                }
                            }
                        }
                    } else if (c5 == ']') {
                        cLElementM24776e.m24785u(i5 - 1);
                    } else {
                        cLElementM24776e = m24798b(i5, c5, cLElementM24776e, charArray);
                    }
                    if (!cLElementM24776e.m24783p()) {
                    }
                } else {
                    continue;
                }
            } else {
                if (cLElementM24776e == null) {
                    break;
                }
                if (cLElementM24776e.m24783p()) {
                    cLElementM24776e = m24798b(i5, c5, cLElementM24776e, charArray);
                } else if (cLElementM24776e instanceof CLObject) {
                    if (c5 == '}') {
                        cLElementM24776e.m24785u(i5 - 1);
                    } else {
                        cLElementM24776e = m24798b(i5, c5, cLElementM24776e, charArray);
                    }
                } else if (cLElementM24776e instanceof CLArray) {
                    z2 = cLElementM24776e instanceof CLString;
                    if (z2) {
                        j5 = cLElementM24776e.f32582c;
                        if (charArray[(int) j5] == c5) {
                            cLElementM24776e.m24787w(j5 + 1);
                            cLElementM24776e.m24785u(i5 - 1);
                        }
                    } else {
                        if (cLElementM24776e instanceof CLToken) {
                            cLToken = (CLToken) cLElementM24776e;
                            if (!cLToken.m24806z(c5, i5)) {
                                throw new CLParsingException("parsing incorrect token " + cLToken.m24775d() + " at line " + this.f32593c, cLToken);
                            }
                        }
                        if ((cLElementM24776e instanceof CLKey) || z2) {
                            j3 = cLElementM24776e.f32582c;
                            c3 = charArray[(int) j3];
                            if ((c3 != '\'' || c3 == '\"') && c3 == c5) {
                                cLElementM24776e.m24787w(j3 + 1);
                                cLElementM24776e.m24785u(i5 - 1);
                            }
                        }
                        if (!cLElementM24776e.m24783p() && (c5 == '}' || c5 == ']' || c5 == ',' || c5 == ' ' || c5 == '\t' || c5 == '\r' || c5 == '\n' || c5 == ':')) {
                            j4 = i5 - 1;
                            cLElementM24776e.m24785u(j4);
                            if (c5 != '}' || c5 == ']') {
                                cLElementM24776e = cLElementM24776e.m24776e();
                                cLElementM24776e.m24785u(j4);
                                if (cLElementM24776e instanceof CLKey) {
                                    cLElementM24776e = cLElementM24776e.m24776e();
                                    cLElementM24776e.m24785u(j4);
                                }
                            }
                        }
                    }
                } else if (c5 == ']') {
                    cLElementM24776e.m24785u(i5 - 1);
                } else {
                    cLElementM24776e = m24798b(i5, c5, cLElementM24776e, charArray);
                }
                if (!cLElementM24776e.m24783p() && (!(cLElementM24776e instanceof CLKey) || ((CLKey) cLElementM24776e).f32580h.size() > 0)) {
                    cLElementM24776e = cLElementM24776e.m24776e();
                }
            }
            i5++;
            i3 = 1;
            z3 = false;
        }
        while (cLElementM24776e != null && !cLElementM24776e.m24783p()) {
            if (cLElementM24776e instanceof CLString) {
                cLElementM24776e.m24787w(((int) cLElementM24776e.f32582c) + 1);
            }
            cLElementM24776e.m24785u(length - 1);
            cLElementM24776e = cLElementM24776e.m24776e();
        }
        if (f32590d) {
            System.out.println("Root: " + cLObjectM24794a0.mo24750x());
        }
        return cLObjectM24794a0;
    }
}
