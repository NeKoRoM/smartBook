package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24154h9 extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static final int f164963f = -1;

    /* JADX INFO: renamed from: g */
    public static final int f164964g = 0;

    /* JADX INFO: renamed from: h */
    public static final int f164965h = 1;

    /* JADX INFO: renamed from: i */
    public static volatile C24154h9[] f164966i;

    /* JADX INFO: renamed from: a */
    public C24073e9[] f164967a;

    /* JADX INFO: renamed from: b */
    public C23941Z8 f164968b;

    /* JADX INFO: renamed from: c */
    public C23869W8[] f164969c;

    /* JADX INFO: renamed from: d */
    public C24100f9[] f164970d;

    /* JADX INFO: renamed from: e */
    public String[] f164971e;

    public C24154h9() {
        m145248a();
    }

    /* JADX INFO: renamed from: a */
    public static C24154h9 m145245a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24154h9) MessageNano.mergeFrom(new C24154h9(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24154h9 m145246b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24154h9().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24154h9[] m145247b() {
        if (f164966i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164966i == null) {
                        f164966i = new C24154h9[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164966i;
    }

    /* JADX INFO: renamed from: a */
    public final C24154h9 m145248a() {
        this.f164967a = C24073e9.m145083b();
        this.f164968b = null;
        this.f164969c = C23869W8.m144692b();
        this.f164970d = C24100f9.m145130b();
        this.f164971e = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24154h9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C24073e9[] c24073e9Arr = this.f164967a;
                int length = c24073e9Arr == null ? 0 : c24073e9Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24073e9[] c24073e9Arr2 = new C24073e9[i3];
                if (length != 0) {
                    System.arraycopy(c24073e9Arr, 0, c24073e9Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24073e9 c24073e9 = new C24073e9();
                    c24073e9Arr2[length] = c24073e9;
                    codedInputByteBufferNano.readMessage(c24073e9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24073e9 c24073e10 = new C24073e9();
                c24073e9Arr2[length] = c24073e10;
                codedInputByteBufferNano.readMessage(c24073e10);
                this.f164967a = c24073e9Arr2;
            } else if (tag == 34) {
                if (this.f164968b == null) {
                    this.f164968b = new C23941Z8();
                }
                codedInputByteBufferNano.readMessage(this.f164968b);
            } else if (tag == 58) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C23869W8[] c23869w8Arr = this.f164969c;
                int length2 = c23869w8Arr == null ? 0 : c23869w8Arr.length;
                int i4 = repeatedFieldArrayLength2 + length2;
                C23869W8[] c23869w8Arr2 = new C23869W8[i4];
                if (length2 != 0) {
                    System.arraycopy(c23869w8Arr, 0, c23869w8Arr2, 0, length2);
                }
                while (length2 < i4 - 1) {
                    C23869W8 c23869w8 = new C23869W8();
                    c23869w8Arr2[length2] = c23869w8;
                    codedInputByteBufferNano.readMessage(c23869w8);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                C23869W8 c23869w9 = new C23869W8();
                c23869w8Arr2[length2] = c23869w9;
                codedInputByteBufferNano.readMessage(c23869w9);
                this.f164969c = c23869w8Arr2;
            } else if (tag == 82) {
                int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 82);
                C24100f9[] c24100f9Arr = this.f164970d;
                int length3 = c24100f9Arr == null ? 0 : c24100f9Arr.length;
                int i5 = repeatedFieldArrayLength3 + length3;
                C24100f9[] c24100f9Arr2 = new C24100f9[i5];
                if (length3 != 0) {
                    System.arraycopy(c24100f9Arr, 0, c24100f9Arr2, 0, length3);
                }
                while (length3 < i5 - 1) {
                    C24100f9 c24100f9 = new C24100f9();
                    c24100f9Arr2[length3] = c24100f9;
                    codedInputByteBufferNano.readMessage(c24100f9);
                    codedInputByteBufferNano.readTag();
                    length3++;
                }
                C24100f9 c24100f10 = new C24100f9();
                c24100f9Arr2[length3] = c24100f10;
                codedInputByteBufferNano.readMessage(c24100f10);
                this.f164970d = c24100f9Arr2;
            } else if (tag == 90) {
                int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                String[] strArr = this.f164971e;
                int length4 = strArr == null ? 0 : strArr.length;
                int i6 = repeatedFieldArrayLength4 + length4;
                String[] strArr2 = new String[i6];
                if (length4 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length4);
                }
                while (length4 < i6 - 1) {
                    strArr2[length4] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length4++;
                }
                strArr2[length4] = codedInputByteBufferNano.readString();
                this.f164971e = strArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24073e9[] c24073e9Arr = this.f164967a;
        int i3 = 0;
        if (c24073e9Arr != null && c24073e9Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C24073e9[] c24073e9Arr2 = this.f164967a;
                if (i4 >= c24073e9Arr2.length) {
                    break;
                }
                C24073e9 c24073e9 = c24073e9Arr2[i4];
                if (c24073e9 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(3, c24073e9) + iComputeSerializedSize;
                }
                i4++;
            }
        }
        C23941Z8 c23941z8 = this.f164968b;
        if (c23941z8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c23941z8);
        }
        C23869W8[] c23869w8Arr = this.f164969c;
        if (c23869w8Arr != null && c23869w8Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C23869W8[] c23869w8Arr2 = this.f164969c;
                if (i5 >= c23869w8Arr2.length) {
                    break;
                }
                C23869W8 c23869w8 = c23869w8Arr2[i5];
                if (c23869w8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, c23869w8) + iComputeSerializedSize;
                }
                i5++;
            }
        }
        C24100f9[] c24100f9Arr = this.f164970d;
        if (c24100f9Arr != null && c24100f9Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C24100f9[] c24100f9Arr2 = this.f164970d;
                if (i6 >= c24100f9Arr2.length) {
                    break;
                }
                C24100f9 c24100f9 = c24100f9Arr2[i6];
                if (c24100f9 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(10, c24100f9) + iComputeSerializedSize;
                }
                i6++;
            }
        }
        String[] strArr = this.f164971e;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int iComputeStringSizeNoTag = 0;
        int i7 = 0;
        while (true) {
            String[] strArr2 = this.f164971e;
            if (i3 >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i7;
            }
            String str = strArr2[i3];
            if (str != null) {
                i7++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i3++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24073e9[] c24073e9Arr = this.f164967a;
        int i3 = 0;
        if (c24073e9Arr != null && c24073e9Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C24073e9[] c24073e9Arr2 = this.f164967a;
                if (i4 >= c24073e9Arr2.length) {
                    break;
                }
                C24073e9 c24073e9 = c24073e9Arr2[i4];
                if (c24073e9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c24073e9);
                }
                i4++;
            }
        }
        C23941Z8 c23941z8 = this.f164968b;
        if (c23941z8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c23941z8);
        }
        C23869W8[] c23869w8Arr = this.f164969c;
        if (c23869w8Arr != null && c23869w8Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C23869W8[] c23869w8Arr2 = this.f164969c;
                if (i5 >= c23869w8Arr2.length) {
                    break;
                }
                C23869W8 c23869w8 = c23869w8Arr2[i5];
                if (c23869w8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c23869w8);
                }
                i5++;
            }
        }
        C24100f9[] c24100f9Arr = this.f164970d;
        if (c24100f9Arr != null && c24100f9Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C24100f9[] c24100f9Arr2 = this.f164970d;
                if (i6 >= c24100f9Arr2.length) {
                    break;
                }
                C24100f9 c24100f9 = c24100f9Arr2[i6];
                if (c24100f9 != null) {
                    codedOutputByteBufferNano.writeMessage(10, c24100f9);
                }
                i6++;
            }
        }
        String[] strArr = this.f164971e;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f164971e;
                if (i3 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i3];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(11, str);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
