package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23965a8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23965a8[] f164345c;

    /* JADX INFO: renamed from: a */
    public byte[] f164346a;

    /* JADX INFO: renamed from: b */
    public C24072e8 f164347b;

    public C23965a8() {
        m144862a();
    }

    /* JADX INFO: renamed from: a */
    public static C23965a8 m144859a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23965a8) MessageNano.mergeFrom(new C23965a8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23965a8 m144860b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23965a8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23965a8[] m144861b() {
        if (f164345c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164345c == null) {
                        f164345c = new C23965a8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164345c;
    }

    /* JADX INFO: renamed from: a */
    public final C23965a8 m144862a() {
        this.f164346a = WireFormatNano.EMPTY_BYTES;
        this.f164347b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23965a8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164346a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                if (this.f164347b == null) {
                    this.f164347b = new C24072e8();
                }
                codedInputByteBufferNano.readMessage(this.f164347b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f164346a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164346a);
        }
        C24072e8 c24072e8 = this.f164347b;
        return c24072e8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c24072e8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f164346a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164346a);
        }
        C24072e8 c24072e8 = this.f164347b;
        if (c24072e8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24072e8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
