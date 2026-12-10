package io.appmetrica.analytics.impl;

import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24020c9 extends MessageNano {

    /* JADX INFO: renamed from: A */
    public static final int f164474A = 17;

    /* JADX INFO: renamed from: B */
    public static final int f164475B = 18;

    /* JADX INFO: renamed from: C */
    public static final int f164476C = 19;

    /* JADX INFO: renamed from: D */
    public static final int f164477D = 20;

    /* JADX INFO: renamed from: E */
    public static final int f164478E = 21;

    /* JADX INFO: renamed from: F */
    public static final int f164479F = 25;

    /* JADX INFO: renamed from: G */
    public static final int f164480G = 26;

    /* JADX INFO: renamed from: H */
    public static final int f164481H = 27;

    /* JADX INFO: renamed from: I */
    public static final int f164482I = 29;

    /* JADX INFO: renamed from: J */
    public static final int f164483J = 35;

    /* JADX INFO: renamed from: K */
    public static final int f164484K = 38;

    /* JADX INFO: renamed from: L */
    public static final int f164485L = 40;

    /* JADX INFO: renamed from: M */
    public static final int f164486M = 42;

    /* JADX INFO: renamed from: N */
    public static final int f164487N = 0;

    /* JADX INFO: renamed from: O */
    public static final int f164488O = 1;

    /* JADX INFO: renamed from: P */
    public static final int f164489P = 2;

    /* JADX INFO: renamed from: Q */
    public static final int f164490Q = 0;

    /* JADX INFO: renamed from: R */
    public static final int f164491R = 1;

    /* JADX INFO: renamed from: S */
    public static volatile C24020c9[] f164492S = null;

    /* JADX INFO: renamed from: t */
    public static final int f164493t = 1;

    /* JADX INFO: renamed from: u */
    public static final int f164494u = 2;

    /* JADX INFO: renamed from: v */
    public static final int f164495v = 4;

    /* JADX INFO: renamed from: w */
    public static final int f164496w = 5;

    /* JADX INFO: renamed from: x */
    public static final int f164497x = 7;

    /* JADX INFO: renamed from: y */
    public static final int f164498y = 13;

    /* JADX INFO: renamed from: z */
    public static final int f164499z = 16;

    /* JADX INFO: renamed from: a */
    public long f164500a;

    /* JADX INFO: renamed from: b */
    public long f164501b;

    /* JADX INFO: renamed from: c */
    public int f164502c;

    /* JADX INFO: renamed from: d */
    public String f164503d;

    /* JADX INFO: renamed from: e */
    public byte[] f164504e;

    /* JADX INFO: renamed from: f */
    public C23893X8 f164505f;

    /* JADX INFO: renamed from: g */
    public C23993b9 f164506g;

    /* JADX INFO: renamed from: h */
    public String f164507h;

    /* JADX INFO: renamed from: i */
    public int f164508i;

    /* JADX INFO: renamed from: j */
    public int f164509j;

    /* JADX INFO: renamed from: k */
    public int f164510k;

    /* JADX INFO: renamed from: l */
    public byte[] f164511l;

    /* JADX INFO: renamed from: m */
    public int f164512m;

    /* JADX INFO: renamed from: n */
    public long f164513n;

    /* JADX INFO: renamed from: o */
    public long f164514o;

    /* JADX INFO: renamed from: p */
    public int f164515p;

    /* JADX INFO: renamed from: q */
    public boolean f164516q;

    /* JADX INFO: renamed from: r */
    public long f164517r;

    /* JADX INFO: renamed from: s */
    public C23966a9[] f164518s;

    public C24020c9() {
        m144982a();
    }

    /* JADX INFO: renamed from: a */
    public static C24020c9 m144979a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24020c9) MessageNano.mergeFrom(new C24020c9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24020c9 m144980b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24020c9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24020c9[] m144981b() {
        if (f164492S == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164492S == null) {
                        f164492S = new C24020c9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164492S;
    }

    /* JADX INFO: renamed from: a */
    public final C24020c9 m144982a() {
        this.f164500a = 0L;
        this.f164501b = 0L;
        this.f164502c = 0;
        this.f164503d = "";
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164504e = bArr;
        this.f164505f = null;
        this.f164506g = null;
        this.f164507h = "";
        this.f164508i = 0;
        this.f164509j = 0;
        this.f164510k = -1;
        this.f164511l = bArr;
        this.f164512m = -1;
        this.f164513n = 0L;
        this.f164514o = 0L;
        this.f164515p = 0;
        this.f164516q = false;
        this.f164517r = 1L;
        this.f164518s = C23966a9.m144866b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24020c9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 8:
                    this.f164500a = codedInputByteBufferNano.readUInt64();
                    break;
                case 16:
                    this.f164501b = codedInputByteBufferNano.readUInt64();
                    break;
                case 24:
                    this.f164502c = codedInputByteBufferNano.readUInt32();
                    break;
                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                    this.f164503d = codedInputByteBufferNano.readString();
                    break;
                case 42:
                    this.f164504e = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    if (this.f164505f == null) {
                        this.f164505f = new C23893X8();
                    }
                    codedInputByteBufferNano.readMessage(this.f164505f);
                    break;
                case 58:
                    if (this.f164506g == null) {
                        this.f164506g = new C23993b9();
                    }
                    codedInputByteBufferNano.readMessage(this.f164506g);
                    break;
                case 66:
                    this.f164507h = codedInputByteBufferNano.readString();
                    break;
                case 80:
                    this.f164508i = codedInputByteBufferNano.readUInt32();
                    break;
                case 96:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == 0 || int32 == 1 || int32 == 2) {
                        this.f164509j = int32;
                    }
                    break;
                case 104:
                    int int33 = codedInputByteBufferNano.readInt32();
                    if (int33 == -1 || int33 == 0 || int33 == 1) {
                        this.f164510k = int33;
                    }
                    break;
                case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                    this.f164511l = codedInputByteBufferNano.readBytes();
                    break;
                case 120:
                    int int34 = codedInputByteBufferNano.readInt32();
                    if (int34 == -1 || int34 == 0 || int34 == 1) {
                        this.f164512m = int34;
                    }
                    break;
                case 128:
                    this.f164513n = codedInputByteBufferNano.readUInt64();
                    break;
                case 136:
                    this.f164514o = codedInputByteBufferNano.readUInt64();
                    break;
                case 176:
                    int int35 = codedInputByteBufferNano.readInt32();
                    if (int35 == 0 || int35 == 1) {
                        this.f164515p = int35;
                    }
                    break;
                case 184:
                    this.f164516q = codedInputByteBufferNano.readBool();
                    break;
                case PsExtractor.AUDIO_STREAM /* 192 */:
                    this.f164517r = codedInputByteBufferNano.readUInt64();
                    break;
                case InterfaceC13347c3.c.b.f99504c /* 202 */:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, InterfaceC13347c3.c.b.f99504c);
                    C23966a9[] c23966a9Arr = this.f164518s;
                    int length = c23966a9Arr == null ? 0 : c23966a9Arr.length;
                    int i3 = repeatedFieldArrayLength + length;
                    C23966a9[] c23966a9Arr2 = new C23966a9[i3];
                    if (length != 0) {
                        System.arraycopy(c23966a9Arr, 0, c23966a9Arr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        C23966a9 c23966a9 = new C23966a9();
                        c23966a9Arr2[length] = c23966a9;
                        codedInputByteBufferNano.readMessage(c23966a9);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C23966a9 c23966a10 = new C23966a9();
                    c23966a9Arr2[length] = c23966a10;
                    codedInputByteBufferNano.readMessage(c23966a10);
                    this.f164518s = c23966a9Arr2;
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
        int iComputeUInt32Size = CodedOutputByteBufferNano.computeUInt32Size(3, this.f164502c) + CodedOutputByteBufferNano.computeUInt64Size(2, this.f164501b) + CodedOutputByteBufferNano.computeUInt64Size(1, this.f164500a) + super.computeSerializedSize();
        if (!this.f164503d.equals("")) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeStringSize(4, this.f164503d);
        }
        byte[] bArr = this.f164504e;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeBytesSize(5, this.f164504e);
        }
        C23893X8 c23893x8 = this.f164505f;
        if (c23893x8 != null) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c23893x8);
        }
        C23993b9 c23993b9 = this.f164506g;
        if (c23993b9 != null) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeMessageSize(7, c23993b9);
        }
        if (!this.f164507h.equals("")) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeStringSize(8, this.f164507h);
        }
        int i3 = this.f164508i;
        if (i3 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt32Size(10, i3);
        }
        int i4 = this.f164509j;
        if (i4 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(12, i4);
        }
        int i5 = this.f164510k;
        if (i5 != -1) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(13, i5);
        }
        if (!Arrays.equals(this.f164511l, bArr2)) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeBytesSize(14, this.f164511l);
        }
        int i6 = this.f164512m;
        if (i6 != -1) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(15, i6);
        }
        long j3 = this.f164513n;
        if (j3 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(16, j3);
        }
        long j4 = this.f164514o;
        if (j4 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(17, j4);
        }
        int i7 = this.f164515p;
        if (i7 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(22, i7);
        }
        boolean z2 = this.f164516q;
        if (z2) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeBoolSize(23, z2);
        }
        long j5 = this.f164517r;
        if (j5 != 1) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(24, j5);
        }
        C23966a9[] c23966a9Arr = this.f164518s;
        if (c23966a9Arr != null && c23966a9Arr.length > 0) {
            int i8 = 0;
            while (true) {
                C23966a9[] c23966a9Arr2 = this.f164518s;
                if (i8 >= c23966a9Arr2.length) {
                    break;
                }
                C23966a9 c23966a9 = c23966a9Arr2[i8];
                if (c23966a9 != null) {
                    iComputeUInt32Size = CodedOutputByteBufferNano.computeMessageSize(25, c23966a9) + iComputeUInt32Size;
                }
                i8++;
            }
        }
        return iComputeUInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.f164500a);
        codedOutputByteBufferNano.writeUInt64(2, this.f164501b);
        codedOutputByteBufferNano.writeUInt32(3, this.f164502c);
        if (!this.f164503d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f164503d);
        }
        byte[] bArr = this.f164504e;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f164504e);
        }
        C23893X8 c23893x8 = this.f164505f;
        if (c23893x8 != null) {
            codedOutputByteBufferNano.writeMessage(6, c23893x8);
        }
        C23993b9 c23993b9 = this.f164506g;
        if (c23993b9 != null) {
            codedOutputByteBufferNano.writeMessage(7, c23993b9);
        }
        if (!this.f164507h.equals("")) {
            codedOutputByteBufferNano.writeString(8, this.f164507h);
        }
        int i3 = this.f164508i;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(10, i3);
        }
        int i4 = this.f164509j;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(12, i4);
        }
        int i5 = this.f164510k;
        if (i5 != -1) {
            codedOutputByteBufferNano.writeInt32(13, i5);
        }
        if (!Arrays.equals(this.f164511l, bArr2)) {
            codedOutputByteBufferNano.writeBytes(14, this.f164511l);
        }
        int i6 = this.f164512m;
        if (i6 != -1) {
            codedOutputByteBufferNano.writeInt32(15, i6);
        }
        long j3 = this.f164513n;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeUInt64(16, j3);
        }
        long j4 = this.f164514o;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(17, j4);
        }
        int i7 = this.f164515p;
        if (i7 != 0) {
            codedOutputByteBufferNano.writeInt32(22, i7);
        }
        boolean z2 = this.f164516q;
        if (z2) {
            codedOutputByteBufferNano.writeBool(23, z2);
        }
        long j5 = this.f164517r;
        if (j5 != 1) {
            codedOutputByteBufferNano.writeUInt64(24, j5);
        }
        C23966a9[] c23966a9Arr = this.f164518s;
        if (c23966a9Arr != null && c23966a9Arr.length > 0) {
            int i8 = 0;
            while (true) {
                C23966a9[] c23966a9Arr2 = this.f164518s;
                if (i8 >= c23966a9Arr2.length) {
                    break;
                }
                C23966a9 c23966a9 = c23966a9Arr2[i8];
                if (c23966a9 != null) {
                    codedOutputByteBufferNano.writeMessage(25, c23966a9);
                }
                i8++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
