package io.appmetrica.analytics.impl;

import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yl */
/* JADX INFO: loaded from: classes9.dex */
public final class C24610yl extends MessageNano {

    /* JADX INFO: renamed from: E */
    public static final int f166005E = -1;

    /* JADX INFO: renamed from: F */
    public static final int f166006F = 0;

    /* JADX INFO: renamed from: G */
    public static final int f166007G = 1;

    /* JADX INFO: renamed from: H */
    public static volatile C24610yl[] f166008H;

    /* JADX INFO: renamed from: A */
    public C24350ol f166009A;

    /* JADX INFO: renamed from: B */
    public C24558wl f166010B;

    /* JADX INFO: renamed from: C */
    public C24506ul[] f166011C;

    /* JADX INFO: renamed from: D */
    public C24454sl f166012D;

    /* JADX INFO: renamed from: a */
    public String f166013a;

    /* JADX INFO: renamed from: b */
    public long f166014b;

    /* JADX INFO: renamed from: c */
    public String[] f166015c;

    /* JADX INFO: renamed from: d */
    public String f166016d;

    /* JADX INFO: renamed from: e */
    public String f166017e;

    /* JADX INFO: renamed from: f */
    public String[] f166018f;

    /* JADX INFO: renamed from: g */
    public String[] f166019g;

    /* JADX INFO: renamed from: h */
    public C24428rl[] f166020h;

    /* JADX INFO: renamed from: i */
    public C24480tl f166021i;

    /* JADX INFO: renamed from: j */
    public String f166022j;

    /* JADX INFO: renamed from: k */
    public String f166023k;

    /* JADX INFO: renamed from: l */
    public String f166024l;

    /* JADX INFO: renamed from: m */
    public boolean f166025m;

    /* JADX INFO: renamed from: n */
    public String f166026n;

    /* JADX INFO: renamed from: o */
    public String[] f166027o;

    /* JADX INFO: renamed from: p */
    public C24584xl f166028p;

    /* JADX INFO: renamed from: q */
    public boolean f166029q;

    /* JADX INFO: renamed from: r */
    public String f166030r;

    /* JADX INFO: renamed from: s */
    public long f166031s;

    /* JADX INFO: renamed from: t */
    public long f166032t;

    /* JADX INFO: renamed from: u */
    public boolean f166033u;

    /* JADX INFO: renamed from: v */
    public C24532vl f166034v;

    /* JADX INFO: renamed from: w */
    public int f166035w;

    /* JADX INFO: renamed from: x */
    public int f166036x;

    /* JADX INFO: renamed from: y */
    public C24402ql f166037y;

    /* JADX INFO: renamed from: z */
    public C24376pl f166038z;

    public C24610yl() {
        m145981a();
    }

    /* JADX INFO: renamed from: a */
    public static C24610yl m145978a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24610yl) MessageNano.mergeFrom(new C24610yl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24610yl m145979b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24610yl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24610yl[] m145980b() {
        if (f166008H == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f166008H == null) {
                        f166008H = new C24610yl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f166008H;
    }

    /* JADX INFO: renamed from: a */
    public final C24610yl m145981a() {
        this.f166013a = "";
        this.f166014b = 0L;
        String[] strArr = WireFormatNano.EMPTY_STRING_ARRAY;
        this.f166015c = strArr;
        this.f166016d = "";
        this.f166017e = "";
        this.f166018f = strArr;
        this.f166019g = strArr;
        this.f166020h = C24428rl.m145777b();
        this.f166021i = null;
        this.f166022j = "";
        this.f166023k = "";
        this.f166024l = "";
        this.f166025m = false;
        this.f166026n = "";
        this.f166027o = strArr;
        this.f166028p = null;
        this.f166029q = false;
        this.f166030r = "";
        this.f166031s = 0L;
        this.f166032t = 0L;
        this.f166033u = false;
        this.f166034v = null;
        this.f166035w = 600;
        this.f166036x = 1;
        this.f166037y = null;
        this.f166038z = null;
        this.f166009A = null;
        this.f166010B = null;
        this.f166011C = C24506ul.m145902b();
        this.f166012D = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24610yl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 10:
                    this.f166013a = codedInputByteBufferNano.readString();
                    break;
                case 16:
                    this.f166014b = codedInputByteBufferNano.readInt64();
                    break;
                case 26:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                    String[] strArr = this.f166015c;
                    int length = strArr == null ? 0 : strArr.length;
                    int i3 = repeatedFieldArrayLength + length;
                    String[] strArr2 = new String[i3];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        strArr2[length] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    strArr2[length] = codedInputByteBufferNano.readString();
                    this.f166015c = strArr2;
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    this.f166016d = codedInputByteBufferNano.readString();
                    break;
                case 42:
                    this.f166017e = codedInputByteBufferNano.readString();
                    break;
                case 50:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                    String[] strArr3 = this.f166018f;
                    int length2 = strArr3 == null ? 0 : strArr3.length;
                    int i4 = repeatedFieldArrayLength2 + length2;
                    String[] strArr4 = new String[i4];
                    if (length2 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length2);
                    }
                    while (length2 < i4 - 1) {
                        strArr4[length2] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    strArr4[length2] = codedInputByteBufferNano.readString();
                    this.f166018f = strArr4;
                    break;
                case 58:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                    String[] strArr5 = this.f166019g;
                    int length3 = strArr5 == null ? 0 : strArr5.length;
                    int i5 = repeatedFieldArrayLength3 + length3;
                    String[] strArr6 = new String[i5];
                    if (length3 != 0) {
                        System.arraycopy(strArr5, 0, strArr6, 0, length3);
                    }
                    while (length3 < i5 - 1) {
                        strArr6[length3] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length3++;
                    }
                    strArr6[length3] = codedInputByteBufferNano.readString();
                    this.f166019g = strArr6;
                    break;
                case 66:
                    int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 66);
                    C24428rl[] c24428rlArr = this.f166020h;
                    int length4 = c24428rlArr == null ? 0 : c24428rlArr.length;
                    int i6 = repeatedFieldArrayLength4 + length4;
                    C24428rl[] c24428rlArr2 = new C24428rl[i6];
                    if (length4 != 0) {
                        System.arraycopy(c24428rlArr, 0, c24428rlArr2, 0, length4);
                    }
                    while (length4 < i6 - 1) {
                        C24428rl c24428rl = new C24428rl();
                        c24428rlArr2[length4] = c24428rl;
                        codedInputByteBufferNano.readMessage(c24428rl);
                        codedInputByteBufferNano.readTag();
                        length4++;
                    }
                    C24428rl c24428rl2 = new C24428rl();
                    c24428rlArr2[length4] = c24428rl2;
                    codedInputByteBufferNano.readMessage(c24428rl2);
                    this.f166020h = c24428rlArr2;
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    if (this.f166021i == null) {
                        this.f166021i = new C24480tl();
                    }
                    codedInputByteBufferNano.readMessage(this.f166021i);
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    this.f166022j = codedInputByteBufferNano.readString();
                    break;
                case 90:
                    this.f166023k = codedInputByteBufferNano.readString();
                    break;
                case 98:
                    this.f166024l = codedInputByteBufferNano.readString();
                    break;
                case 104:
                    this.f166025m = codedInputByteBufferNano.readBool();
                    break;
                case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                    this.f166026n = codedInputByteBufferNano.readString();
                    break;
                case 122:
                    int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 122);
                    String[] strArr7 = this.f166027o;
                    int length5 = strArr7 == null ? 0 : strArr7.length;
                    int i7 = repeatedFieldArrayLength5 + length5;
                    String[] strArr8 = new String[i7];
                    if (length5 != 0) {
                        System.arraycopy(strArr7, 0, strArr8, 0, length5);
                    }
                    while (length5 < i7 - 1) {
                        strArr8[length5] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length5++;
                    }
                    strArr8[length5] = codedInputByteBufferNano.readString();
                    this.f166027o = strArr8;
                    break;
                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                    if (this.f166028p == null) {
                        this.f166028p = new C24584xl();
                    }
                    codedInputByteBufferNano.readMessage(this.f166028p);
                    break;
                case 136:
                    this.f166029q = codedInputByteBufferNano.readBool();
                    break;
                case 162:
                    this.f166030r = codedInputByteBufferNano.readString();
                    break;
                case 168:
                    this.f166031s = codedInputByteBufferNano.readInt64();
                    break;
                case 176:
                    this.f166032t = codedInputByteBufferNano.readInt64();
                    break;
                case 184:
                    this.f166033u = codedInputByteBufferNano.readBool();
                    break;
                case 194:
                    if (this.f166034v == null) {
                        this.f166034v = new C24532vl();
                    }
                    codedInputByteBufferNano.readMessage(this.f166034v);
                    break;
                case 200:
                    this.f166035w = codedInputByteBufferNano.readInt32();
                    break;
                case 208:
                    this.f166036x = codedInputByteBufferNano.readInt32();
                    break;
                case 218:
                    if (this.f166037y == null) {
                        this.f166037y = new C24402ql();
                    }
                    codedInputByteBufferNano.readMessage(this.f166037y);
                    break;
                case 226:
                    if (this.f166038z == null) {
                        this.f166038z = new C24376pl();
                    }
                    codedInputByteBufferNano.readMessage(this.f166038z);
                    break;
                case 234:
                    if (this.f166009A == null) {
                        this.f166009A = new C24350ol();
                    }
                    codedInputByteBufferNano.readMessage(this.f166009A);
                    break;
                case 242:
                    if (this.f166010B == null) {
                        this.f166010B = new C24558wl();
                    }
                    codedInputByteBufferNano.readMessage(this.f166010B);
                    break;
                case IronSourceConstants.INTERSTITIAL_DAILY_CAPPED /* 250 */:
                    int repeatedFieldArrayLength6 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                    C24506ul[] c24506ulArr = this.f166011C;
                    int length6 = c24506ulArr == null ? 0 : c24506ulArr.length;
                    int i8 = repeatedFieldArrayLength6 + length6;
                    C24506ul[] c24506ulArr2 = new C24506ul[i8];
                    if (length6 != 0) {
                        System.arraycopy(c24506ulArr, 0, c24506ulArr2, 0, length6);
                    }
                    while (length6 < i8 - 1) {
                        C24506ul c24506ul = new C24506ul();
                        c24506ulArr2[length6] = c24506ul;
                        codedInputByteBufferNano.readMessage(c24506ul);
                        codedInputByteBufferNano.readTag();
                        length6++;
                    }
                    C24506ul c24506ul2 = new C24506ul();
                    c24506ulArr2[length6] = c24506ul2;
                    codedInputByteBufferNano.readMessage(c24506ul2);
                    this.f166011C = c24506ulArr2;
                    break;
                case 258:
                    if (this.f166012D == null) {
                        this.f166012D = new C24454sl();
                    }
                    codedInputByteBufferNano.readMessage(this.f166012D);
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f166013a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f166013a);
        }
        int iComputeInt64Size = CodedOutputByteBufferNano.computeInt64Size(2, this.f166014b) + iComputeSerializedSize;
        String[] strArr = this.f166015c;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            int iComputeStringSizeNoTag = 0;
            int i5 = 0;
            while (true) {
                String[] strArr2 = this.f166015c;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    i5++;
                    iComputeStringSizeNoTag += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i4++;
            }
            iComputeInt64Size = iComputeInt64Size + iComputeStringSizeNoTag + i5;
        }
        if (!this.f166016d.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.f166016d);
        }
        if (!this.f166017e.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(5, this.f166017e);
        }
        String[] strArr3 = this.f166018f;
        if (strArr3 != null && strArr3.length > 0) {
            int i6 = 0;
            int iComputeStringSizeNoTag2 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr4 = this.f166018f;
                if (i6 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i6];
                if (str2 != null) {
                    i7++;
                    iComputeStringSizeNoTag2 += CodedOutputByteBufferNano.computeStringSizeNoTag(str2);
                }
                i6++;
            }
            iComputeInt64Size = iComputeInt64Size + iComputeStringSizeNoTag2 + i7;
        }
        String[] strArr5 = this.f166019g;
        if (strArr5 != null && strArr5.length > 0) {
            int i8 = 0;
            int iComputeStringSizeNoTag3 = 0;
            int i9 = 0;
            while (true) {
                String[] strArr6 = this.f166019g;
                if (i8 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i8];
                if (str3 != null) {
                    i9++;
                    iComputeStringSizeNoTag3 += CodedOutputByteBufferNano.computeStringSizeNoTag(str3);
                }
                i8++;
            }
            iComputeInt64Size = iComputeInt64Size + iComputeStringSizeNoTag3 + i9;
        }
        C24428rl[] c24428rlArr = this.f166020h;
        if (c24428rlArr != null && c24428rlArr.length > 0) {
            int i10 = 0;
            while (true) {
                C24428rl[] c24428rlArr2 = this.f166020h;
                if (i10 >= c24428rlArr2.length) {
                    break;
                }
                C24428rl c24428rl = c24428rlArr2[i10];
                if (c24428rl != null) {
                    iComputeInt64Size = CodedOutputByteBufferNano.computeMessageSize(8, c24428rl) + iComputeInt64Size;
                }
                i10++;
            }
        }
        C24480tl c24480tl = this.f166021i;
        if (c24480tl != null) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeMessageSize(9, c24480tl);
        }
        if (!this.f166022j.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(10, this.f166022j);
        }
        if (!this.f166023k.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(11, this.f166023k);
        }
        if (!this.f166024l.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(12, this.f166024l);
        }
        int iComputeBoolSize = CodedOutputByteBufferNano.computeBoolSize(13, this.f166025m) + iComputeInt64Size;
        if (!this.f166026n.equals("")) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeStringSize(14, this.f166026n);
        }
        String[] strArr7 = this.f166027o;
        if (strArr7 != null && strArr7.length > 0) {
            int i11 = 0;
            int iComputeStringSizeNoTag4 = 0;
            int i12 = 0;
            while (true) {
                String[] strArr8 = this.f166027o;
                if (i11 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i11];
                if (str4 != null) {
                    i12++;
                    iComputeStringSizeNoTag4 += CodedOutputByteBufferNano.computeStringSizeNoTag(str4);
                }
                i11++;
            }
            iComputeBoolSize = iComputeBoolSize + iComputeStringSizeNoTag4 + i12;
        }
        C24584xl c24584xl = this.f166028p;
        if (c24584xl != null) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeMessageSize(16, c24584xl);
        }
        boolean z2 = this.f166029q;
        if (z2) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeBoolSize(17, z2);
        }
        if (!this.f166030r.equals("")) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeStringSize(20, this.f166030r);
        }
        int iComputeInt64Size2 = CodedOutputByteBufferNano.computeInt64Size(22, this.f166032t) + CodedOutputByteBufferNano.computeInt64Size(21, this.f166031s) + iComputeBoolSize;
        boolean z3 = this.f166033u;
        if (z3) {
            iComputeInt64Size2 += CodedOutputByteBufferNano.computeBoolSize(23, z3);
        }
        C24532vl c24532vl = this.f166034v;
        if (c24532vl != null) {
            iComputeInt64Size2 += CodedOutputByteBufferNano.computeMessageSize(24, c24532vl);
        }
        int iComputeInt32Size = CodedOutputByteBufferNano.computeInt32Size(26, this.f166036x) + CodedOutputByteBufferNano.computeInt32Size(25, this.f166035w) + iComputeInt64Size2;
        C24402ql c24402ql = this.f166037y;
        if (c24402ql != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(27, c24402ql);
        }
        C24376pl c24376pl = this.f166038z;
        if (c24376pl != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(28, c24376pl);
        }
        C24350ol c24350ol = this.f166009A;
        if (c24350ol != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(29, c24350ol);
        }
        C24558wl c24558wl = this.f166010B;
        if (c24558wl != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(30, c24558wl);
        }
        C24506ul[] c24506ulArr = this.f166011C;
        if (c24506ulArr != null && c24506ulArr.length > 0) {
            while (true) {
                C24506ul[] c24506ulArr2 = this.f166011C;
                if (i3 >= c24506ulArr2.length) {
                    break;
                }
                C24506ul c24506ul = c24506ulArr2[i3];
                if (c24506ul != null) {
                    iComputeInt32Size = CodedOutputByteBufferNano.computeMessageSize(31, c24506ul) + iComputeInt32Size;
                }
                i3++;
            }
        }
        C24454sl c24454sl = this.f166012D;
        return c24454sl != null ? iComputeInt32Size + CodedOutputByteBufferNano.computeMessageSize(32, c24454sl) : iComputeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f166013a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f166013a);
        }
        codedOutputByteBufferNano.writeInt64(2, this.f166014b);
        String[] strArr = this.f166015c;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.f166015c;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i4++;
            }
        }
        if (!this.f166016d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f166016d);
        }
        if (!this.f166017e.equals("")) {
            codedOutputByteBufferNano.writeString(5, this.f166017e);
        }
        String[] strArr3 = this.f166018f;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            while (true) {
                String[] strArr4 = this.f166018f;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    codedOutputByteBufferNano.writeString(6, str2);
                }
                i5++;
            }
        }
        String[] strArr5 = this.f166019g;
        if (strArr5 != null && strArr5.length > 0) {
            int i6 = 0;
            while (true) {
                String[] strArr6 = this.f166019g;
                if (i6 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i6];
                if (str3 != null) {
                    codedOutputByteBufferNano.writeString(7, str3);
                }
                i6++;
            }
        }
        C24428rl[] c24428rlArr = this.f166020h;
        if (c24428rlArr != null && c24428rlArr.length > 0) {
            int i7 = 0;
            while (true) {
                C24428rl[] c24428rlArr2 = this.f166020h;
                if (i7 >= c24428rlArr2.length) {
                    break;
                }
                C24428rl c24428rl = c24428rlArr2[i7];
                if (c24428rl != null) {
                    codedOutputByteBufferNano.writeMessage(8, c24428rl);
                }
                i7++;
            }
        }
        C24480tl c24480tl = this.f166021i;
        if (c24480tl != null) {
            codedOutputByteBufferNano.writeMessage(9, c24480tl);
        }
        if (!this.f166022j.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f166022j);
        }
        if (!this.f166023k.equals("")) {
            codedOutputByteBufferNano.writeString(11, this.f166023k);
        }
        if (!this.f166024l.equals("")) {
            codedOutputByteBufferNano.writeString(12, this.f166024l);
        }
        codedOutputByteBufferNano.writeBool(13, this.f166025m);
        if (!this.f166026n.equals("")) {
            codedOutputByteBufferNano.writeString(14, this.f166026n);
        }
        String[] strArr7 = this.f166027o;
        if (strArr7 != null && strArr7.length > 0) {
            int i8 = 0;
            while (true) {
                String[] strArr8 = this.f166027o;
                if (i8 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i8];
                if (str4 != null) {
                    codedOutputByteBufferNano.writeString(15, str4);
                }
                i8++;
            }
        }
        C24584xl c24584xl = this.f166028p;
        if (c24584xl != null) {
            codedOutputByteBufferNano.writeMessage(16, c24584xl);
        }
        boolean z2 = this.f166029q;
        if (z2) {
            codedOutputByteBufferNano.writeBool(17, z2);
        }
        if (!this.f166030r.equals("")) {
            codedOutputByteBufferNano.writeString(20, this.f166030r);
        }
        codedOutputByteBufferNano.writeInt64(21, this.f166031s);
        codedOutputByteBufferNano.writeInt64(22, this.f166032t);
        boolean z3 = this.f166033u;
        if (z3) {
            codedOutputByteBufferNano.writeBool(23, z3);
        }
        C24532vl c24532vl = this.f166034v;
        if (c24532vl != null) {
            codedOutputByteBufferNano.writeMessage(24, c24532vl);
        }
        codedOutputByteBufferNano.writeInt32(25, this.f166035w);
        codedOutputByteBufferNano.writeInt32(26, this.f166036x);
        C24402ql c24402ql = this.f166037y;
        if (c24402ql != null) {
            codedOutputByteBufferNano.writeMessage(27, c24402ql);
        }
        C24376pl c24376pl = this.f166038z;
        if (c24376pl != null) {
            codedOutputByteBufferNano.writeMessage(28, c24376pl);
        }
        C24350ol c24350ol = this.f166009A;
        if (c24350ol != null) {
            codedOutputByteBufferNano.writeMessage(29, c24350ol);
        }
        C24558wl c24558wl = this.f166010B;
        if (c24558wl != null) {
            codedOutputByteBufferNano.writeMessage(30, c24558wl);
        }
        C24506ul[] c24506ulArr = this.f166011C;
        if (c24506ulArr != null && c24506ulArr.length > 0) {
            while (true) {
                C24506ul[] c24506ulArr2 = this.f166011C;
                if (i3 >= c24506ulArr2.length) {
                    break;
                }
                C24506ul c24506ul = c24506ulArr2[i3];
                if (c24506ul != null) {
                    codedOutputByteBufferNano.writeMessage(31, c24506ul);
                }
                i3++;
            }
        }
        C24454sl c24454sl = this.f166012D;
        if (c24454sl != null) {
            codedOutputByteBufferNano.writeMessage(32, c24454sl);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
