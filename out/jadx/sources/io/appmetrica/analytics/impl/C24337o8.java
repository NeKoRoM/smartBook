package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24337o8 extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C24337o8[] f165462e;

    /* JADX INFO: renamed from: a */
    public byte[] f165463a;

    /* JADX INFO: renamed from: b */
    public C24046d8 f165464b;

    /* JADX INFO: renamed from: c */
    public byte[] f165465c;

    /* JADX INFO: renamed from: d */
    public C24207j8 f165466d;

    public C24337o8() {
        m145611a();
    }

    /* JADX INFO: renamed from: a */
    public static C24337o8 m145608a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24337o8) MessageNano.mergeFrom(new C24337o8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24337o8 m145609b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24337o8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24337o8[] m145610b() {
        if (f165462e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165462e == null) {
                        f165462e = new C24337o8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165462e;
    }

    /* JADX INFO: renamed from: a */
    public final C24337o8 m145611a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f165463a = bArr;
        this.f165464b = null;
        this.f165465c = bArr;
        this.f165466d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24337o8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165463a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                if (this.f165464b == null) {
                    this.f165464b = new C24046d8();
                }
                codedInputByteBufferNano.readMessage(this.f165464b);
            } else if (tag == 26) {
                this.f165465c = codedInputByteBufferNano.readBytes();
            } else if (tag == 34) {
                if (this.f165466d == null) {
                    this.f165466d = new C24207j8();
                }
                codedInputByteBufferNano.readMessage(this.f165466d);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f165463a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f165463a);
        }
        C24046d8 c24046d8 = this.f165464b;
        if (c24046d8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c24046d8);
        }
        if (!Arrays.equals(this.f165465c, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f165465c);
        }
        C24207j8 c24207j8 = this.f165466d;
        return c24207j8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, c24207j8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f165463a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165463a);
        }
        C24046d8 c24046d8 = this.f165464b;
        if (c24046d8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c24046d8);
        }
        if (!Arrays.equals(this.f165465c, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f165465c);
        }
        C24207j8 c24207j8 = this.f165466d;
        if (c24207j8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c24207j8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
