package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24390q9 extends MessageNano {

    /* JADX INFO: renamed from: e */
    public static volatile C24390q9[] f165572e;

    /* JADX INFO: renamed from: a */
    public boolean f165573a;

    /* JADX INFO: renamed from: b */
    public int f165574b;

    /* JADX INFO: renamed from: c */
    public int f165575c;

    /* JADX INFO: renamed from: d */
    public int[] f165576d;

    public C24390q9() {
        m145708a();
    }

    /* JADX INFO: renamed from: a */
    public static C24390q9 m145705a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24390q9) MessageNano.mergeFrom(new C24390q9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24390q9 m145706b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24390q9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24390q9[] m145707b() {
        if (f165572e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165572e == null) {
                        f165572e = new C24390q9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165572e;
    }

    /* JADX INFO: renamed from: a */
    public final C24390q9 m145708a() {
        this.f165573a = false;
        this.f165574b = 0;
        this.f165575c = 0;
        this.f165576d = WireFormatNano.EMPTY_INT_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24390q9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165573a = codedInputByteBufferNano.readBool();
            } else if (tag == 16) {
                this.f165574b = codedInputByteBufferNano.readUInt32();
            } else if (tag == 24) {
                this.f165575c = codedInputByteBufferNano.readUInt32();
            } else if (tag == 32) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 32);
                int[] iArr = this.f165576d;
                int length = iArr == null ? 0 : iArr.length;
                int i3 = repeatedFieldArrayLength + length;
                int[] iArr2 = new int[i3];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i3 - 1) {
                    iArr2[length] = codedInputByteBufferNano.readInt32();
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                iArr2[length] = codedInputByteBufferNano.readInt32();
                this.f165576d = iArr2;
            } else if (tag == 34) {
                int iPushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                int position = codedInputByteBufferNano.getPosition();
                int i4 = 0;
                while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                    codedInputByteBufferNano.readInt32();
                    i4++;
                }
                codedInputByteBufferNano.rewindToPosition(position);
                int[] iArr3 = this.f165576d;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i5 = i4 + length2;
                int[] iArr4 = new int[i5];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i5) {
                    iArr4[length2] = codedInputByteBufferNano.readInt32();
                    length2++;
                }
                this.f165576d = iArr4;
                codedInputByteBufferNano.popLimit(iPushLimit);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeUInt32Size = CodedOutputByteBufferNano.computeUInt32Size(3, this.f165575c) + CodedOutputByteBufferNano.computeUInt32Size(2, this.f165574b) + CodedOutputByteBufferNano.computeBoolSize(1, this.f165573a) + super.computeSerializedSize();
        int[] iArr = this.f165576d;
        if (iArr == null || iArr.length <= 0) {
            return iComputeUInt32Size;
        }
        int i3 = 0;
        int iComputeInt32SizeNoTag = 0;
        while (true) {
            int[] iArr2 = this.f165576d;
            if (i3 >= iArr2.length) {
                return iComputeUInt32Size + iComputeInt32SizeNoTag + iArr2.length;
            }
            iComputeInt32SizeNoTag += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr2[i3]);
            i3++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBool(1, this.f165573a);
        codedOutputByteBufferNano.writeUInt32(2, this.f165574b);
        codedOutputByteBufferNano.writeUInt32(3, this.f165575c);
        int[] iArr = this.f165576d;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.f165576d;
                if (i3 >= iArr2.length) {
                    break;
                }
                codedOutputByteBufferNano.writeInt32(4, iArr2[i3]);
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
