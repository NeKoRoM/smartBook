package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24099f8 extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static volatile C24099f8[] f164781f;

    /* JADX INFO: renamed from: a */
    public byte[] f164782a;

    /* JADX INFO: renamed from: b */
    public byte[] f164783b;

    /* JADX INFO: renamed from: c */
    public C24207j8 f164784c;

    /* JADX INFO: renamed from: d */
    public C24126g8[] f164785d;

    /* JADX INFO: renamed from: e */
    public int f164786e;

    public C24099f8() {
        m145126a();
    }

    /* JADX INFO: renamed from: a */
    public static C24099f8 m145123a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24099f8) MessageNano.mergeFrom(new C24099f8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24099f8 m145124b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24099f8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24099f8[] m145125b() {
        if (f164781f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164781f == null) {
                        f164781f = new C24099f8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164781f;
    }

    /* JADX INFO: renamed from: a */
    public final C24099f8 m145126a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f164782a = bArr;
        this.f164783b = bArr;
        this.f164784c = null;
        this.f164785d = C24126g8.m145194b();
        this.f164786e = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24099f8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164782a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f164783b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.f164784c == null) {
                    this.f164784c = new C24207j8();
                }
                codedInputByteBufferNano.readMessage(this.f164784c);
            } else if (tag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 34);
                C24126g8[] c24126g8Arr = this.f164785d;
                int length = c24126g8Arr == null ? 0 : c24126g8Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24126g8[] c24126g8Arr2 = new C24126g8[i3];
                if (length != 0) {
                    System.arraycopy(c24126g8Arr, 0, c24126g8Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24126g8 c24126g8 = new C24126g8();
                    c24126g8Arr2[length] = c24126g8;
                    codedInputByteBufferNano.readMessage(c24126g8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24126g8 c24126g9 = new C24126g8();
                c24126g8Arr2[length] = c24126g9;
                codedInputByteBufferNano.readMessage(c24126g9);
                this.f164785d = c24126g8Arr2;
            } else if (tag == 40) {
                this.f164786e = codedInputByteBufferNano.readUInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f164782a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f164782a);
        }
        if (!Arrays.equals(this.f164783b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f164783b);
        }
        C24207j8 c24207j8 = this.f164784c;
        if (c24207j8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c24207j8);
        }
        C24126g8[] c24126g8Arr = this.f164785d;
        if (c24126g8Arr != null && c24126g8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24126g8[] c24126g8Arr2 = this.f164785d;
                if (i3 >= c24126g8Arr2.length) {
                    break;
                }
                C24126g8 c24126g8 = c24126g8Arr2[i3];
                if (c24126g8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(4, c24126g8) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        int i4 = this.f164786e;
        return i4 != 0 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(5, i4) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f164782a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f164782a);
        }
        if (!Arrays.equals(this.f164783b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f164783b);
        }
        C24207j8 c24207j8 = this.f164784c;
        if (c24207j8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c24207j8);
        }
        C24126g8[] c24126g8Arr = this.f164785d;
        if (c24126g8Arr != null && c24126g8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24126g8[] c24126g8Arr2 = this.f164785d;
                if (i3 >= c24126g8Arr2.length) {
                    break;
                }
                C24126g8 c24126g8 = c24126g8Arr2[i3];
                if (c24126g8 != null) {
                    codedOutputByteBufferNano.writeMessage(4, c24126g8);
                }
                i3++;
            }
        }
        int i4 = this.f164786e;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
