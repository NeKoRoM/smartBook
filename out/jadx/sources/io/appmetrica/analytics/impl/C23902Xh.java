package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xh */
/* JADX INFO: loaded from: classes9.dex */
public final class C23902Xh extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23902Xh[] f164147c;

    /* JADX INFO: renamed from: a */
    public byte[] f164148a;

    /* JADX INFO: renamed from: b */
    public byte[] f164149b;

    public C23902Xh() {
        m144732a();
    }

    /* JADX INFO: renamed from: a */
    public static C23902Xh m144729a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23902Xh) MessageNano.mergeFrom(new C23902Xh(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23902Xh m144730b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23902Xh().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23902Xh[] m144731b() {
        if (f164147c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164147c == null) {
                        f164147c = new C23902Xh[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164147c;
    }

    /* JADX INFO: renamed from: a */
    public final C23902Xh m144732a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164148a = bArr;
        this.f164149b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23902Xh mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164148a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f164149b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f164148a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164148a);
        }
        return !Arrays.equals(this.f164149b, bArr2) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f164149b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f164148a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164148a);
        }
        if (!Arrays.equals(this.f164149b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f164149b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
