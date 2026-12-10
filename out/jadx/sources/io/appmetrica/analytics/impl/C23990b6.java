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

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23990b6 extends MessageNano {

    /* JADX INFO: renamed from: l */
    public static final int f164394l = 0;

    /* JADX INFO: renamed from: m */
    public static final int f164395m = 1;

    /* JADX INFO: renamed from: n */
    public static volatile C23990b6[] f164396n;

    /* JADX INFO: renamed from: o */
    public static byte[] f164397o;

    /* JADX INFO: renamed from: p */
    public static volatile boolean f164398p;

    /* JADX INFO: renamed from: a */
    public C24097f6 f164399a;

    /* JADX INFO: renamed from: b */
    public C23842V5 f164400b;

    /* JADX INFO: renamed from: c */
    public String f164401c;

    /* JADX INFO: renamed from: d */
    public int f164402d;

    /* JADX INFO: renamed from: e */
    public C24044d6[] f164403e;

    /* JADX INFO: renamed from: f */
    public String f164404f;

    /* JADX INFO: renamed from: g */
    public int f164405g;

    /* JADX INFO: renamed from: h */
    public C23963a6 f164406h;

    /* JADX INFO: renamed from: i */
    public byte[] f164407i;

    /* JADX INFO: renamed from: j */
    public byte[] f164408j;

    /* JADX INFO: renamed from: k */
    public C23890X5[] f164409k;

    public C23990b6() {
        if (!f164398p) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f164398p) {
                        f164397o = InternalNano.bytesDefaultValue("JVM");
                        f164398p = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m144906a();
    }

    /* JADX INFO: renamed from: a */
    public static C23990b6 m144903a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23990b6) MessageNano.mergeFrom(new C23990b6(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23990b6 m144904b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23990b6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23990b6[] m144905b() {
        if (f164396n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164396n == null) {
                        f164396n = new C23990b6[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164396n;
    }

    /* JADX INFO: renamed from: a */
    public final C23990b6 m144906a() {
        this.f164399a = null;
        this.f164400b = null;
        this.f164401c = "";
        this.f164402d = -1;
        this.f164403e = C24044d6.m145017b();
        this.f164404f = "";
        this.f164405g = 0;
        this.f164406h = null;
        this.f164407i = (byte[]) f164397o.clone();
        this.f164408j = WireFormatNano.EMPTY_BYTES;
        this.f164409k = C23890X5.m144717b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23990b6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 10:
                    if (this.f164399a == null) {
                        this.f164399a = new C24097f6();
                    }
                    codedInputByteBufferNano.readMessage(this.f164399a);
                    break;
                case 18:
                    if (this.f164400b == null) {
                        this.f164400b = new C23842V5();
                    }
                    codedInputByteBufferNano.readMessage(this.f164400b);
                    break;
                case 26:
                    this.f164401c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == -1 || int32 == 0 || int32 == 1) {
                        this.f164402d = int32;
                    }
                    break;
                case 42:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    C24044d6[] c24044d6Arr = this.f164403e;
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
                    this.f164403e = c24044d6Arr2;
                    break;
                case 50:
                    this.f164404f = codedInputByteBufferNano.readString();
                    break;
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    int int33 = codedInputByteBufferNano.readInt32();
                    if (int33 == 0 || int33 == 1) {
                        this.f164405g = int33;
                    }
                    break;
                case 66:
                    if (this.f164406h == null) {
                        this.f164406h = new C23963a6();
                    }
                    codedInputByteBufferNano.readMessage(this.f164406h);
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    this.f164407i = codedInputByteBufferNano.readBytes();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    this.f164408j = codedInputByteBufferNano.readBytes();
                    break;
                case 90:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                    C23890X5[] c23890x5Arr = this.f164409k;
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
                    this.f164409k = c23890x5Arr2;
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
        C24097f6 c24097f6 = this.f164399a;
        if (c24097f6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c24097f6);
        }
        C23842V5 c23842v5 = this.f164400b;
        if (c23842v5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c23842v5);
        }
        if (!this.f164401c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f164401c);
        }
        int i3 = this.f164402d;
        if (i3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i3);
        }
        C24044d6[] c24044d6Arr = this.f164403e;
        int i4 = 0;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164403e;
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
        if (!this.f164404f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f164404f);
        }
        int i6 = this.f164405g;
        if (i6 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i6);
        }
        C23963a6 c23963a6 = this.f164406h;
        if (c23963a6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, c23963a6);
        }
        if (!Arrays.equals(this.f164407i, f164397o)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f164407i);
        }
        if (!Arrays.equals(this.f164408j, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.f164408j);
        }
        C23890X5[] c23890x5Arr = this.f164409k;
        if (c23890x5Arr != null && c23890x5Arr.length > 0) {
            while (true) {
                C23890X5[] c23890x5Arr2 = this.f164409k;
                if (i4 >= c23890x5Arr2.length) {
                    break;
                }
                C23890X5 c23890x5 = c23890x5Arr2[i4];
                if (c23890x5 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(11, c23890x5) + iComputeSerializedSize;
                }
                i4++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24097f6 c24097f6 = this.f164399a;
        if (c24097f6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24097f6);
        }
        C23842V5 c23842v5 = this.f164400b;
        if (c23842v5 != null) {
            codedOutputByteBufferNano.writeMessage(2, c23842v5);
        }
        if (!this.f164401c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f164401c);
        }
        int i3 = this.f164402d;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i3);
        }
        C24044d6[] c24044d6Arr = this.f164403e;
        int i4 = 0;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164403e;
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
        if (!this.f164404f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f164404f);
        }
        int i6 = this.f164405g;
        if (i6 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i6);
        }
        C23963a6 c23963a6 = this.f164406h;
        if (c23963a6 != null) {
            codedOutputByteBufferNano.writeMessage(8, c23963a6);
        }
        if (!Arrays.equals(this.f164407i, f164397o)) {
            codedOutputByteBufferNano.writeBytes(9, this.f164407i);
        }
        if (!Arrays.equals(this.f164408j, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(10, this.f164408j);
        }
        C23890X5[] c23890x5Arr = this.f164409k;
        if (c23890x5Arr != null && c23890x5Arr.length > 0) {
            while (true) {
                C23890X5[] c23890x5Arr2 = this.f164409k;
                if (i4 >= c23890x5Arr2.length) {
                    break;
                }
                C23890X5 c23890x5 = c23890x5Arr2[i4];
                if (c23890x5 != null) {
                    codedOutputByteBufferNano.writeMessage(11, c23890x5);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
