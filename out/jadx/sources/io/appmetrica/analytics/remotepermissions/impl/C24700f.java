package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.remotepermissions.impl.f */
/* JADX INFO: loaded from: classes12.dex */
public final class C24700f extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24700f[] f166335b;

    /* JADX INFO: renamed from: a */
    public byte[][] f166336a;

    public C24700f() {
        m146064a();
    }

    /* JADX INFO: renamed from: a */
    public static C24700f m146061a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24700f) MessageNano.mergeFrom(new C24700f(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24700f m146062b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24700f().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24700f[] m146063b() {
        if (f166335b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f166335b == null) {
                        f166335b = new C24700f[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f166335b;
    }

    /* JADX INFO: renamed from: a */
    public final C24700f m146064a() {
        this.f166336a = WireFormatNano.EMPTY_BYTES_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24700f mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                byte[][] bArr = this.f166336a;
                int length = bArr == null ? 0 : bArr.length;
                int i3 = repeatedFieldArrayLength + length;
                byte[][] bArr2 = new byte[i3][];
                if (length != 0) {
                    System.arraycopy(bArr, 0, bArr2, 0, length);
                }
                while (length < i3 - 1) {
                    bArr2[length] = codedInputByteBufferNano.readBytes();
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                bArr2[length] = codedInputByteBufferNano.readBytes();
                this.f166336a = bArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[][] bArr = this.f166336a;
        if (bArr == null || bArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int i3 = 0;
        int iComputeBytesSizeNoTag = 0;
        int i4 = 0;
        while (true) {
            byte[][] bArr2 = this.f166336a;
            if (i3 >= bArr2.length) {
                return iComputeSerializedSize + iComputeBytesSizeNoTag + i4;
            }
            byte[] bArr3 = bArr2[i3];
            if (bArr3 != null) {
                i4++;
                iComputeBytesSizeNoTag = CodedOutputByteBufferNano.computeBytesSizeNoTag(bArr3) + iComputeBytesSizeNoTag;
            }
            i3++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[][] bArr = this.f166336a;
        if (bArr != null && bArr.length > 0) {
            int i3 = 0;
            while (true) {
                byte[][] bArr2 = this.f166336a;
                if (i3 >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i3];
                if (bArr3 != null) {
                    codedOutputByteBufferNano.writeBytes(1, bArr3);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
