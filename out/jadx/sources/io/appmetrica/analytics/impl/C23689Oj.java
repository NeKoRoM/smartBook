package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Oj */
/* JADX INFO: loaded from: classes9.dex */
public final class C23689Oj extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23689Oj[] f163682c;

    /* JADX INFO: renamed from: a */
    public byte[] f163683a;

    /* JADX INFO: renamed from: b */
    public byte[] f163684b;

    public C23689Oj() {
        m144452a();
    }

    /* JADX INFO: renamed from: a */
    public static C23689Oj m144449a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23689Oj) MessageNano.mergeFrom(new C23689Oj(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23689Oj m144450b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23689Oj().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23689Oj[] m144451b() {
        if (f163682c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163682c == null) {
                        f163682c = new C23689Oj[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163682c;
    }

    /* JADX INFO: renamed from: a */
    public final C23689Oj m144452a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f163683a = bArr;
        this.f163684b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23689Oj mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f163683a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f163684b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f163683a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f163683a);
        }
        return !Arrays.equals(this.f163684b, bArr2) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f163684b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f163683a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f163683a);
        }
        if (!Arrays.equals(this.f163684b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f163684b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
