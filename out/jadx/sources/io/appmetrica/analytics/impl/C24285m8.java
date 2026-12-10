package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24285m8 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24285m8[] f165315b;

    /* JADX INFO: renamed from: a */
    public byte[] f165316a;

    public C24285m8() {
        m145457a();
    }

    /* JADX INFO: renamed from: a */
    public static C24285m8 m145454a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24285m8) MessageNano.mergeFrom(new C24285m8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24285m8 m145455b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24285m8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24285m8[] m145456b() {
        if (f165315b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165315b == null) {
                        f165315b = new C24285m8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165315b;
    }

    /* JADX INFO: renamed from: a */
    public final C24285m8 m145457a() {
        this.f165316a = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24285m8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165316a = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        return !Arrays.equals(this.f165316a, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(1, this.f165316a) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f165316a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165316a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
