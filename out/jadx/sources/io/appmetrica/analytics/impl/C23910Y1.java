package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23910Y1 extends MessageNano {

    /* JADX INFO: renamed from: d */
    public static volatile C23910Y1[] f164181d;

    /* JADX INFO: renamed from: a */
    public C23886X1[] f164182a;

    /* JADX INFO: renamed from: b */
    public C23862W1 f164183b;

    /* JADX INFO: renamed from: c */
    public String[] f164184c;

    public C23910Y1() {
        m144767a();
    }

    /* JADX INFO: renamed from: a */
    public static C23910Y1 m144764a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23910Y1) MessageNano.mergeFrom(new C23910Y1(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23910Y1 m144765b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23910Y1().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23910Y1[] m144766b() {
        if (f164181d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164181d == null) {
                        f164181d = new C23910Y1[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164181d;
    }

    /* JADX INFO: renamed from: a */
    public final C23910Y1 m144767a() {
        this.f164182a = C23886X1.m144708b();
        this.f164183b = null;
        this.f164184c = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23910Y1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C23886X1[] c23886x1Arr = this.f164182a;
                int length = c23886x1Arr == null ? 0 : c23886x1Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23886X1[] c23886x1Arr2 = new C23886X1[i3];
                if (length != 0) {
                    System.arraycopy(c23886x1Arr, 0, c23886x1Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23886X1 c23886x1 = new C23886X1();
                    c23886x1Arr2[length] = c23886x1;
                    codedInputByteBufferNano.readMessage(c23886x1);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23886X1 c23886x2 = new C23886X1();
                c23886x1Arr2[length] = c23886x2;
                codedInputByteBufferNano.readMessage(c23886x2);
                this.f164182a = c23886x1Arr2;
            } else if (tag == 18) {
                if (this.f164183b == null) {
                    this.f164183b = new C23862W1();
                }
                codedInputByteBufferNano.readMessage(this.f164183b);
            } else if (tag == 26) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                String[] strArr = this.f164184c;
                int length2 = strArr == null ? 0 : strArr.length;
                int i4 = repeatedFieldArrayLength2 + length2;
                String[] strArr2 = new String[i4];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i4 - 1) {
                    strArr2[length2] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                strArr2[length2] = codedInputByteBufferNano.readString();
                this.f164184c = strArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23886X1[] c23886x1Arr = this.f164182a;
        int i3 = 0;
        if (c23886x1Arr != null && c23886x1Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C23886X1[] c23886x1Arr2 = this.f164182a;
                if (i4 >= c23886x1Arr2.length) {
                    break;
                }
                C23886X1 c23886x1 = c23886x1Arr2[i4];
                if (c23886x1 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c23886x1) + iComputeSerializedSize;
                }
                i4++;
            }
        }
        C23862W1 c23862w1 = this.f164183b;
        if (c23862w1 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c23862w1);
        }
        String[] strArr = this.f164184c;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int iComputeStringSizeNoTag = 0;
        int i5 = 0;
        while (true) {
            String[] strArr2 = this.f164184c;
            if (i3 >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i5;
            }
            String str = strArr2[i3];
            if (str != null) {
                i5++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i3++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23886X1[] c23886x1Arr = this.f164182a;
        int i3 = 0;
        if (c23886x1Arr != null && c23886x1Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C23886X1[] c23886x1Arr2 = this.f164182a;
                if (i4 >= c23886x1Arr2.length) {
                    break;
                }
                C23886X1 c23886x1 = c23886x1Arr2[i4];
                if (c23886x1 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c23886x1);
                }
                i4++;
            }
        }
        C23862W1 c23862w1 = this.f164183b;
        if (c23862w1 != null) {
            codedOutputByteBufferNano.writeMessage(2, c23862w1);
        }
        String[] strArr = this.f164184c;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f164184c;
                if (i3 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i3];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
