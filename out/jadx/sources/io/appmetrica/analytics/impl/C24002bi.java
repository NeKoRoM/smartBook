package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bi */
/* JADX INFO: loaded from: classes3.dex */
public final class C24002bi extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static final int f164430f = 0;

    /* JADX INFO: renamed from: g */
    public static final int f164431g = 1;

    /* JADX INFO: renamed from: h */
    public static final int f164432h = 2;

    /* JADX INFO: renamed from: i */
    public static volatile C24002bi[] f164433i;

    /* JADX INFO: renamed from: a */
    public byte[] f164434a;

    /* JADX INFO: renamed from: b */
    public long f164435b;

    /* JADX INFO: renamed from: c */
    public int f164436c;

    /* JADX INFO: renamed from: d */
    public byte[] f164437d;

    /* JADX INFO: renamed from: e */
    public long f164438e;

    public C24002bi() {
        m144950a();
    }

    /* JADX INFO: renamed from: a */
    public static C24002bi m144947a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24002bi) MessageNano.mergeFrom(new C24002bi(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24002bi m144948b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24002bi().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24002bi[] m144949b() {
        if (f164433i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164433i == null) {
                        f164433i = new C24002bi[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164433i;
    }

    /* JADX INFO: renamed from: a */
    public final C24002bi m144950a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164434a = bArr;
        this.f164435b = 0L;
        this.f164436c = 0;
        this.f164437d = bArr;
        this.f164438e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24002bi mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164434a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                this.f164435b = codedInputByteBufferNano.readUInt64();
            } else if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f164436c = int32;
                }
            } else if (tag == 34) {
                this.f164437d = codedInputByteBufferNano.readBytes();
            } else if (tag == 40) {
                this.f164438e = codedInputByteBufferNano.readUInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f164434a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164434a);
        }
        long j3 = this.f164435b;
        if (j3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j3);
        }
        int i3 = this.f164436c;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i3);
        }
        if (!Arrays.equals(this.f164437d, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f164437d);
        }
        long j4 = this.f164438e;
        return j4 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt64Size(5, j4) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f164434a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164434a);
        }
        long j3 = this.f164435b;
        if (j3 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j3);
        }
        int i3 = this.f164436c;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(3, i3);
        }
        if (!Arrays.equals(this.f164437d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f164437d);
        }
        long j4 = this.f164438e;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(5, j4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
