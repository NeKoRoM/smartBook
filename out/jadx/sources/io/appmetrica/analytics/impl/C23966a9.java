package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a9 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23966a9 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23966a9[] f164348c;

    /* JADX INFO: renamed from: a */
    public byte[] f164349a;

    /* JADX INFO: renamed from: b */
    public byte[] f164350b;

    public C23966a9() {
        m144867a();
    }

    /* JADX INFO: renamed from: a */
    public static C23966a9 m144864a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23966a9) MessageNano.mergeFrom(new C23966a9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23966a9 m144865b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23966a9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23966a9[] m144866b() {
        if (f164348c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164348c == null) {
                        f164348c = new C23966a9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164348c;
    }

    /* JADX INFO: renamed from: a */
    public final C23966a9 m144867a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164349a = bArr;
        this.f164350b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23966a9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164349a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f164350b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f164349a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164349a);
        }
        return !Arrays.equals(this.f164350b, bArr2) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f164350b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f164349a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164349a);
        }
        if (!Arrays.equals(this.f164350b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f164350b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
