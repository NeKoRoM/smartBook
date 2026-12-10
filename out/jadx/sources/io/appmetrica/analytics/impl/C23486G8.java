package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.G8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23486G8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C23486G8[] f163261c;

    /* JADX INFO: renamed from: a */
    public String f163262a;

    /* JADX INFO: renamed from: b */
    public byte[] f163263b;

    public C23486G8() {
        m144185a();
    }

    /* JADX INFO: renamed from: a */
    public static C23486G8 m144182a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23486G8) MessageNano.mergeFrom(new C23486G8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23486G8 m144183b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23486G8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23486G8[] m144184b() {
        if (f163261c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163261c == null) {
                        f163261c = new C23486G8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163261c;
    }

    /* JADX INFO: renamed from: a */
    public final C23486G8 m144185a() {
        this.f163262a = "";
        this.f163263b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23486G8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f163262a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f163263b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f163262a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f163262a);
        }
        return !Arrays.equals(this.f163263b, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f163263b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f163262a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f163262a);
        }
        if (!Arrays.equals(this.f163263b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f163263b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
