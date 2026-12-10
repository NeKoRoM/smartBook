package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24046d8 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24046d8[] f164582b;

    /* JADX INFO: renamed from: a */
    public byte[][] f164583a;

    public C24046d8() {
        m145025a();
    }

    /* JADX INFO: renamed from: a */
    public static C24046d8 m145022a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24046d8) MessageNano.mergeFrom(new C24046d8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24046d8 m145023b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24046d8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24046d8[] m145024b() {
        if (f164582b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164582b == null) {
                        f164582b = new C24046d8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164582b;
    }

    /* JADX INFO: renamed from: a */
    public final C24046d8 m145025a() {
        this.f164583a = WireFormatNano.EMPTY_BYTES_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24046d8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                byte[][] bArr = this.f164583a;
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
                this.f164583a = bArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[][] bArr = this.f164583a;
        if (bArr == null || bArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int i3 = 0;
        int iComputeBytesSizeNoTag = 0;
        int i4 = 0;
        while (true) {
            byte[][] bArr2 = this.f164583a;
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
        byte[][] bArr = this.f164583a;
        if (bArr != null && bArr.length > 0) {
            int i3 = 0;
            while (true) {
                byte[][] bArr2 = this.f164583a;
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
