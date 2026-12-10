package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l8 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24259l8 extends MessageNano {

    /* JADX INFO: renamed from: h */
    public static volatile C24259l8[] f165261h;

    /* JADX INFO: renamed from: a */
    public byte[] f165262a;

    /* JADX INFO: renamed from: b */
    public byte[] f165263b;

    /* JADX INFO: renamed from: c */
    public C24046d8 f165264c;

    /* JADX INFO: renamed from: d */
    public C24207j8 f165265d;

    /* JADX INFO: renamed from: e */
    public C24233k8 f165266e;

    /* JADX INFO: renamed from: f */
    public C24233k8 f165267f;

    /* JADX INFO: renamed from: g */
    public C24285m8[] f165268g;

    public C24259l8() {
        m145437a();
    }

    /* JADX INFO: renamed from: a */
    public static C24259l8 m145434a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24259l8) MessageNano.mergeFrom(new C24259l8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24259l8 m145435b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24259l8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24259l8[] m145436b() {
        if (f165261h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165261h == null) {
                        f165261h = new C24259l8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165261h;
    }

    /* JADX INFO: renamed from: a */
    public final C24259l8 m145437a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f165262a = bArr;
        this.f165263b = bArr;
        this.f165264c = null;
        this.f165265d = null;
        this.f165266e = null;
        this.f165267f = null;
        this.f165268g = C24285m8.m145456b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24259l8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165262a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f165263b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.f165264c == null) {
                    this.f165264c = new C24046d8();
                }
                codedInputByteBufferNano.readMessage(this.f165264c);
            } else if (tag == 34) {
                if (this.f165265d == null) {
                    this.f165265d = new C24207j8();
                }
                codedInputByteBufferNano.readMessage(this.f165265d);
            } else if (tag == 42) {
                if (this.f165266e == null) {
                    this.f165266e = new C24233k8();
                }
                codedInputByteBufferNano.readMessage(this.f165266e);
            } else if (tag == 50) {
                if (this.f165267f == null) {
                    this.f165267f = new C24233k8();
                }
                codedInputByteBufferNano.readMessage(this.f165267f);
            } else if (tag == 58) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C24285m8[] c24285m8Arr = this.f165268g;
                int length = c24285m8Arr == null ? 0 : c24285m8Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24285m8[] c24285m8Arr2 = new C24285m8[i3];
                if (length != 0) {
                    System.arraycopy(c24285m8Arr, 0, c24285m8Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24285m8 c24285m8 = new C24285m8();
                    c24285m8Arr2[length] = c24285m8;
                    codedInputByteBufferNano.readMessage(c24285m8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24285m8 c24285m9 = new C24285m8();
                c24285m8Arr2[length] = c24285m9;
                codedInputByteBufferNano.readMessage(c24285m9);
                this.f165268g = c24285m8Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f165262a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f165262a);
        }
        if (!Arrays.equals(this.f165263b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f165263b);
        }
        C24046d8 c24046d8 = this.f165264c;
        if (c24046d8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c24046d8);
        }
        C24207j8 c24207j8 = this.f165265d;
        if (c24207j8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c24207j8);
        }
        C24233k8 c24233k8 = this.f165266e;
        if (c24233k8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c24233k8);
        }
        C24233k8 c24233k9 = this.f165267f;
        if (c24233k9 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, c24233k9);
        }
        C24285m8[] c24285m8Arr = this.f165268g;
        if (c24285m8Arr != null && c24285m8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24285m8[] c24285m8Arr2 = this.f165268g;
                if (i3 >= c24285m8Arr2.length) {
                    break;
                }
                C24285m8 c24285m8 = c24285m8Arr2[i3];
                if (c24285m8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, c24285m8) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f165262a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165262a);
        }
        if (!Arrays.equals(this.f165263b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f165263b);
        }
        C24046d8 c24046d8 = this.f165264c;
        if (c24046d8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c24046d8);
        }
        C24207j8 c24207j8 = this.f165265d;
        if (c24207j8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c24207j8);
        }
        C24233k8 c24233k8 = this.f165266e;
        if (c24233k8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c24233k8);
        }
        C24233k8 c24233k9 = this.f165267f;
        if (c24233k9 != null) {
            codedOutputByteBufferNano.writeMessage(6, c24233k9);
        }
        C24285m8[] c24285m8Arr = this.f165268g;
        if (c24285m8Arr != null && c24285m8Arr.length > 0) {
            int i3 = 0;
            while (true) {
                C24285m8[] c24285m8Arr2 = this.f165268g;
                if (i3 >= c24285m8Arr2.length) {
                    break;
                }
                C24285m8 c24285m8 = c24285m8Arr2[i3];
                if (c24285m8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c24285m8);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
