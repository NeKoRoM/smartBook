package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24073e9 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static final int f164671d = 0;

    /* JADX INFO: renamed from: e */
    public static final int f164672e = 1;

    /* JADX INFO: renamed from: f */
    public static final int f164673f = 2;

    /* JADX INFO: renamed from: g */
    public static final int f164674g = 3;

    /* JADX INFO: renamed from: h */
    public static final int f164675h = 4;

    /* JADX INFO: renamed from: i */
    public static final int f164676i = 5;

    /* JADX INFO: renamed from: j */
    public static final int f164677j = 6;

    /* JADX INFO: renamed from: k */
    public static final int f164678k = 7;

    /* JADX INFO: renamed from: l */
    public static final int f164679l = 8;

    /* JADX INFO: renamed from: m */
    public static final int f164680m = 9;

    /* JADX INFO: renamed from: n */
    public static final int f164681n = 10;

    /* JADX INFO: renamed from: o */
    public static final int f164682o = 11;

    /* JADX INFO: renamed from: p */
    public static final int f164683p = 12;

    /* JADX INFO: renamed from: q */
    public static volatile C24073e9[] f164684q;

    /* JADX INFO: renamed from: a */
    public long f164685a;

    /* JADX INFO: renamed from: b */
    public C24047d9 f164686b;

    /* JADX INFO: renamed from: c */
    public C24020c9[] f164687c;

    public C24073e9() {
        m145084a();
    }

    /* JADX INFO: renamed from: a */
    public static C24073e9 m145081a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24073e9) MessageNano.mergeFrom(new C24073e9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24073e9 m145082b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24073e9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24073e9[] m145083b() {
        if (f164684q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164684q == null) {
                        f164684q = new C24073e9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164684q;
    }

    /* JADX INFO: renamed from: a */
    public final C24073e9 m145084a() {
        this.f164685a = 0L;
        this.f164686b = null;
        this.f164687c = C24020c9.m144981b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24073e9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164685a = codedInputByteBufferNano.readUInt64();
            } else if (tag == 18) {
                if (this.f164686b == null) {
                    this.f164686b = new C24047d9();
                }
                codedInputByteBufferNano.readMessage(this.f164686b);
            } else if (tag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C24020c9[] c24020c9Arr = this.f164687c;
                int length = c24020c9Arr == null ? 0 : c24020c9Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24020c9[] c24020c9Arr2 = new C24020c9[i3];
                if (length != 0) {
                    System.arraycopy(c24020c9Arr, 0, c24020c9Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24020c9 c24020c9 = new C24020c9();
                    c24020c9Arr2[length] = c24020c9;
                    codedInputByteBufferNano.readMessage(c24020c9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24020c9 c24020c10 = new C24020c9();
                c24020c9Arr2[length] = c24020c10;
                codedInputByteBufferNano.readMessage(c24020c10);
                this.f164687c = c24020c9Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeUInt64Size = CodedOutputByteBufferNano.computeUInt64Size(1, this.f164685a) + super.computeSerializedSize();
        C24047d9 c24047d9 = this.f164686b;
        if (c24047d9 != null) {
            iComputeUInt64Size += CodedOutputByteBufferNano.computeMessageSize(2, c24047d9);
        }
        C24020c9[] c24020c9Arr = this.f164687c;
        if (c24020c9Arr != null && c24020c9Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24020c9[] c24020c9Arr2 = this.f164687c;
                if (i3 >= c24020c9Arr2.length) {
                    break;
                }
                C24020c9 c24020c9 = c24020c9Arr2[i3];
                if (c24020c9 != null) {
                    iComputeUInt64Size = CodedOutputByteBufferNano.computeMessageSize(3, c24020c9) + iComputeUInt64Size;
                }
                i3++;
            }
        }
        return iComputeUInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.f164685a);
        C24047d9 c24047d9 = this.f164686b;
        if (c24047d9 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24047d9);
        }
        C24020c9[] c24020c9Arr = this.f164687c;
        if (c24020c9Arr != null && c24020c9Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24020c9[] c24020c9Arr2 = this.f164687c;
                if (i3 >= c24020c9Arr2.length) {
                    break;
                }
                C24020c9 c24020c9 = c24020c9Arr2[i3];
                if (c24020c9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c24020c9);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
