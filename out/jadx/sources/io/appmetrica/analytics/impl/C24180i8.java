package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24180i8 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24180i8[] f165035c;

    /* JADX INFO: renamed from: a */
    public byte[] f165036a;

    /* JADX INFO: renamed from: b */
    public byte[] f165037b;

    public C24180i8() {
        m145323a();
    }

    /* JADX INFO: renamed from: a */
    public static C24180i8 m145320a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24180i8) MessageNano.mergeFrom(new C24180i8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24180i8 m145321b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24180i8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24180i8[] m145322b() {
        if (f165035c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165035c == null) {
                        f165035c = new C24180i8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165035c;
    }

    /* JADX INFO: renamed from: a */
    public final C24180i8 m145323a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f165036a = bArr;
        this.f165037b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24180i8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165036a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f165037b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f165036a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f165036a);
        }
        return !Arrays.equals(this.f165037b, bArr2) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f165037b) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f165036a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165036a);
        }
        if (!Arrays.equals(this.f165037b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f165037b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
