package io.appmetrica.analytics.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23938Z5 extends MessageNano {

    /* JADX INFO: renamed from: k */
    public static final int f164243k = 0;

    /* JADX INFO: renamed from: l */
    public static final int f164244l = 1;

    /* JADX INFO: renamed from: m */
    public static volatile C23938Z5[] f164245m;

    /* JADX INFO: renamed from: n */
    public static byte[] f164246n;

    /* JADX INFO: renamed from: o */
    public static volatile boolean f164247o;

    /* JADX INFO: renamed from: a */
    public C24097f6 f164248a;

    /* JADX INFO: renamed from: b */
    public C23842V5 f164249b;

    /* JADX INFO: renamed from: c */
    public String f164250c;

    /* JADX INFO: renamed from: d */
    public int f164251d;

    /* JADX INFO: renamed from: e */
    public C24044d6[] f164252e;

    /* JADX INFO: renamed from: f */
    public int f164253f;

    /* JADX INFO: renamed from: g */
    public C23914Y5 f164254g;

    /* JADX INFO: renamed from: h */
    public byte[] f164255h;

    /* JADX INFO: renamed from: i */
    public byte[] f164256i;

    /* JADX INFO: renamed from: j */
    public C23890X5[] f164257j;

    public C23938Z5() {
        if (!f164247o) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f164247o) {
                        f164246n = InternalNano.bytesDefaultValue("JVM");
                        f164247o = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m144813a();
    }

    /* JADX INFO: renamed from: a */
    public static C23938Z5 m144810a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23938Z5) MessageNano.mergeFrom(new C23938Z5(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23938Z5 m144811b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23938Z5().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23938Z5[] m144812b() {
        if (f164245m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164245m == null) {
                        f164245m = new C23938Z5[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164245m;
    }

    /* JADX INFO: renamed from: a */
    public final C23938Z5 m144813a() {
        this.f164248a = null;
        this.f164249b = null;
        this.f164250c = "";
        this.f164251d = -1;
        this.f164252e = C24044d6.m145017b();
        this.f164253f = 0;
        this.f164254g = null;
        this.f164255h = (byte[]) f164246n.clone();
        this.f164256i = WireFormatNano.EMPTY_BYTES;
        this.f164257j = C23890X5.m144717b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23938Z5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 10:
                    if (this.f164248a == null) {
                        this.f164248a = new C24097f6();
                    }
                    codedInputByteBufferNano.readMessage(this.f164248a);
                    break;
                case 18:
                    if (this.f164249b == null) {
                        this.f164249b = new C23842V5();
                    }
                    codedInputByteBufferNano.readMessage(this.f164249b);
                    break;
                case 26:
                    this.f164250c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == -1 || int32 == 0 || int32 == 1) {
                        this.f164251d = int32;
                    }
                    break;
                case 42:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    C24044d6[] c24044d6Arr = this.f164252e;
                    int length = c24044d6Arr == null ? 0 : c24044d6Arr.length;
                    int i3 = repeatedFieldArrayLength + length;
                    C24044d6[] c24044d6Arr2 = new C24044d6[i3];
                    if (length != 0) {
                        System.arraycopy(c24044d6Arr, 0, c24044d6Arr2, 0, length);
                    }
                    while (length < i3 - 1) {
                        C24044d6 c24044d6 = new C24044d6();
                        c24044d6Arr2[length] = c24044d6;
                        codedInputByteBufferNano.readMessage(c24044d6);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C24044d6 c24044d7 = new C24044d6();
                    c24044d6Arr2[length] = c24044d7;
                    codedInputByteBufferNano.readMessage(c24044d7);
                    this.f164252e = c24044d6Arr2;
                    break;
                case 48:
                    int int33 = codedInputByteBufferNano.readInt32();
                    if (int33 == 0 || int33 == 1) {
                        this.f164253f = int33;
                    }
                    break;
                case 58:
                    if (this.f164254g == null) {
                        this.f164254g = new C23914Y5();
                    }
                    codedInputByteBufferNano.readMessage(this.f164254g);
                    break;
                case 66:
                    this.f164255h = codedInputByteBufferNano.readBytes();
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    this.f164256i = codedInputByteBufferNano.readBytes();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 82);
                    C23890X5[] c23890x5Arr = this.f164257j;
                    int length2 = c23890x5Arr == null ? 0 : c23890x5Arr.length;
                    int i4 = repeatedFieldArrayLength2 + length2;
                    C23890X5[] c23890x5Arr2 = new C23890X5[i4];
                    if (length2 != 0) {
                        System.arraycopy(c23890x5Arr, 0, c23890x5Arr2, 0, length2);
                    }
                    while (length2 < i4 - 1) {
                        C23890X5 c23890x5 = new C23890X5();
                        c23890x5Arr2[length2] = c23890x5;
                        codedInputByteBufferNano.readMessage(c23890x5);
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    C23890X5 c23890x6 = new C23890X5();
                    c23890x5Arr2[length2] = c23890x6;
                    codedInputByteBufferNano.readMessage(c23890x6);
                    this.f164257j = c23890x5Arr2;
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
        C24097f6 c24097f6 = this.f164248a;
        if (c24097f6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24097f6);
        }
        C23842V5 c23842v5 = this.f164249b;
        if (c23842v5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c23842v5);
        }
        if (!this.f164250c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f164250c);
        }
        int i3 = this.f164251d;
        if (i3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i3);
        }
        C24044d6[] c24044d6Arr = this.f164252e;
        int i4 = 0;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164252e;
                if (i5 >= c24044d6Arr2.length) {
                    break;
                }
                C24044d6 c24044d6 = c24044d6Arr2[i5];
                if (c24044d6 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(5, c24044d6) + iComputeSerializedSize;
                }
                i5++;
            }
        }
        int i6 = this.f164253f;
        if (i6 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i6);
        }
        C23914Y5 c23914y5 = this.f164254g;
        if (c23914y5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, c23914y5);
        }
        if (!Arrays.equals(this.f164255h, f164246n)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(8, this.f164255h);
        }
        if (!Arrays.equals(this.f164256i, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f164256i);
        }
        C23890X5[] c23890x5Arr = this.f164257j;
        if (c23890x5Arr != null && c23890x5Arr.length > 0) {
            while (true) {
                C23890X5[] c23890x5Arr2 = this.f164257j;
                if (i4 >= c23890x5Arr2.length) {
                    break;
                }
                C23890X5 c23890x5 = c23890x5Arr2[i4];
                if (c23890x5 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(10, c23890x5) + iComputeSerializedSize;
                }
                i4++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24097f6 c24097f6 = this.f164248a;
        if (c24097f6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24097f6);
        }
        C23842V5 c23842v5 = this.f164249b;
        if (c23842v5 != null) {
            codedOutputByteBufferNano.writeMessage(2, c23842v5);
        }
        if (!this.f164250c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f164250c);
        }
        int i3 = this.f164251d;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i3);
        }
        C24044d6[] c24044d6Arr = this.f164252e;
        int i4 = 0;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164252e;
                if (i5 >= c24044d6Arr2.length) {
                    break;
                }
                C24044d6 c24044d6 = c24044d6Arr2[i5];
                if (c24044d6 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c24044d6);
                }
                i5++;
            }
        }
        int i6 = this.f164253f;
        if (i6 != 0) {
            codedOutputByteBufferNano.writeInt32(6, i6);
        }
        C23914Y5 c23914y5 = this.f164254g;
        if (c23914y5 != null) {
            codedOutputByteBufferNano.writeMessage(7, c23914y5);
        }
        if (!Arrays.equals(this.f164255h, f164246n)) {
            codedOutputByteBufferNano.writeBytes(8, this.f164255h);
        }
        if (!Arrays.equals(this.f164256i, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(9, this.f164256i);
        }
        C23890X5[] c23890x5Arr = this.f164257j;
        if (c23890x5Arr != null && c23890x5Arr.length > 0) {
            while (true) {
                C23890X5[] c23890x5Arr2 = this.f164257j;
                if (i4 >= c23890x5Arr2.length) {
                    break;
                }
                C23890X5 c23890x5 = c23890x5Arr2[i4];
                if (c23890x5 != null) {
                    codedOutputByteBufferNano.writeMessage(10, c23890x5);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
