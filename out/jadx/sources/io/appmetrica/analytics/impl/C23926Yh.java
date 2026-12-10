package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yh */
/* JADX INFO: loaded from: classes9.dex */
public final class C23926Yh extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C23926Yh[] f164217e;

    /* JADX INFO: renamed from: a */
    public long f164218a;

    /* JADX INFO: renamed from: b */
    public C23950Zh f164219b;

    /* JADX INFO: renamed from: c */
    public int f164220c;

    /* JADX INFO: renamed from: d */
    public byte[] f164221d;

    public C23926Yh() {
        m144795a();
    }

    /* JADX INFO: renamed from: a */
    public static C23926Yh m144792a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23926Yh) MessageNano.mergeFrom(new C23926Yh(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23926Yh m144793b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23926Yh().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23926Yh[] m144794b() {
        if (f164217e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164217e == null) {
                        f164217e = new C23926Yh[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164217e;
    }

    /* JADX INFO: renamed from: a */
    public final C23926Yh m144795a() {
        this.f164218a = 0L;
        this.f164219b = null;
        this.f164220c = 0;
        this.f164221d = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23926Yh mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164218a = codedInputByteBufferNano.readInt64();
            } else if (tag == 18) {
                if (this.f164219b == null) {
                    this.f164219b = new C23950Zh();
                }
                codedInputByteBufferNano.readMessage(this.f164219b);
            } else if (tag == 24) {
                this.f164220c = codedInputByteBufferNano.readUInt32();
            } else if (tag == 34) {
                this.f164221d = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j3 = this.f164218a;
        if (j3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j3);
        }
        C23950Zh c23950Zh = this.f164219b;
        if (c23950Zh != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c23950Zh);
        }
        int i3 = this.f164220c;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(3, i3);
        }
        return !Arrays.equals(this.f164221d, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(4, this.f164221d) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j3 = this.f164218a;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j3);
        }
        C23950Zh c23950Zh = this.f164219b;
        if (c23950Zh != null) {
            codedOutputByteBufferNano.writeMessage(2, c23950Zh);
        }
        int i3 = this.f164220c;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(3, i3);
        }
        if (!Arrays.equals(this.f164221d, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(4, this.f164221d);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
