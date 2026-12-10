package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l9 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24260l9 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24260l9[] f165269b;

    /* JADX INFO: renamed from: a */
    public byte[] f165270a;

    public C24260l9() {
        m145442a();
    }

    /* JADX INFO: renamed from: a */
    public static C24260l9 m145439a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24260l9) MessageNano.mergeFrom(new C24260l9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24260l9 m145440b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24260l9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24260l9[] m145441b() {
        if (f165269b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165269b == null) {
                        f165269b = new C24260l9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165269b;
    }

    /* JADX INFO: renamed from: a */
    public final C24260l9 m145442a() {
        this.f165270a = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24260l9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165270a = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        return !Arrays.equals(this.f165270a, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(1, this.f165270a) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f165270a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165270a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
