package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24572x9 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static final int f165948c = 0;

    /* JADX INFO: renamed from: d */
    public static final int f165949d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f165950e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f165951f = 3;

    /* JADX INFO: renamed from: g */
    public static final int f165952g = 4;

    /* JADX INFO: renamed from: h */
    public static final int f165953h = 5;

    /* JADX INFO: renamed from: i */
    public static final int f165954i = 6;

    /* JADX INFO: renamed from: j */
    public static volatile C24572x9[] f165955j;

    /* JADX INFO: renamed from: a */
    public int f165956a;

    /* JADX INFO: renamed from: b */
    public byte[] f165957b;

    public C24572x9() {
        m145958a();
    }

    /* JADX INFO: renamed from: a */
    public static C24572x9 m145955a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24572x9) MessageNano.mergeFrom(new C24572x9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24572x9 m145956b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24572x9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24572x9[] m145957b() {
        if (f165955j == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165955j == null) {
                        f165955j = new C24572x9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165955j;
    }

    /* JADX INFO: renamed from: a */
    public final C24572x9 m145958a() {
        this.f165956a = 0;
        this.f165957b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24572x9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                switch (int32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        this.f165956a = int32;
                        break;
                }
            } else if (tag == 18) {
                this.f165957b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f165956a;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i3);
        }
        return !Arrays.equals(this.f165957b, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f165957b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f165956a;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i3);
        }
        if (!Arrays.equals(this.f165957b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f165957b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
