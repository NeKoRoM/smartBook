package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.X5 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23890X5 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23890X5[] f164109c;

    /* JADX INFO: renamed from: a */
    public byte[] f164110a;

    /* JADX INFO: renamed from: b */
    public byte[] f164111b;

    public C23890X5() {
        m144718a();
    }

    /* JADX INFO: renamed from: a */
    public static C23890X5 m144715a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23890X5) MessageNano.mergeFrom(new C23890X5(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23890X5 m144716b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23890X5().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23890X5[] m144717b() {
        if (f164109c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164109c == null) {
                        f164109c = new C23890X5[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164109c;
    }

    /* JADX INFO: renamed from: a */
    public final C23890X5 m144718a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164110a = bArr;
        this.f164111b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23890X5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164110a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f164111b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f164110a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164110a);
        }
        return !Arrays.equals(this.f164111b, bArr2) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f164111b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f164110a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164110a);
        }
        if (!Arrays.equals(this.f164111b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f164111b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
