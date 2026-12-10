package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24311n8 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C24311n8[] f165393d;

    /* JADX INFO: renamed from: a */
    public byte[] f165394a;

    /* JADX INFO: renamed from: b */
    public byte[] f165395b;

    /* JADX INFO: renamed from: c */
    public C24337o8 f165396c;

    public C24311n8() {
        m145566a();
    }

    /* JADX INFO: renamed from: a */
    public static C24311n8 m145563a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24311n8) MessageNano.mergeFrom(new C24311n8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24311n8 m145564b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24311n8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24311n8[] m145565b() {
        if (f165393d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165393d == null) {
                        f165393d = new C24311n8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165393d;
    }

    /* JADX INFO: renamed from: a */
    public final C24311n8 m145566a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f165394a = bArr;
        this.f165395b = bArr;
        this.f165396c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24311n8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165394a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f165395b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.f165396c == null) {
                    this.f165396c = new C24337o8();
                }
                codedInputByteBufferNano.readMessage(this.f165396c);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f165394a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f165394a);
        }
        if (!Arrays.equals(this.f165395b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f165395b);
        }
        C24337o8 c24337o8 = this.f165396c;
        return c24337o8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, c24337o8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f165394a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165394a);
        }
        if (!Arrays.equals(this.f165395b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f165395b);
        }
        C24337o8 c24337o8 = this.f165396c;
        if (c24337o8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c24337o8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
