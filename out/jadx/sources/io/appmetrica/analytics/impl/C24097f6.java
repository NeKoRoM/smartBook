package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24097f6 extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static volatile C24097f6[] f164768f;

    /* JADX INFO: renamed from: a */
    public String f164769a;

    /* JADX INFO: renamed from: b */
    public String f164770b;

    /* JADX INFO: renamed from: c */
    public C24044d6[] f164771c;

    /* JADX INFO: renamed from: d */
    public C24097f6 f164772d;

    /* JADX INFO: renamed from: e */
    public C24097f6[] f164773e;

    public C24097f6() {
        m145116a();
    }

    /* JADX INFO: renamed from: a */
    public static C24097f6 m145113a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24097f6) MessageNano.mergeFrom(new C24097f6(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24097f6 m145114b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24097f6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24097f6[] m145115b() {
        if (f164768f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164768f == null) {
                        f164768f = new C24097f6[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164768f;
    }

    /* JADX INFO: renamed from: a */
    public final C24097f6 m145116a() {
        this.f164769a = "";
        this.f164770b = "";
        this.f164771c = C24044d6.m145017b();
        this.f164772d = null;
        this.f164773e = m145115b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24097f6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164769a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f164770b = codedInputByteBufferNano.readString();
            } else if (tag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C24044d6[] c24044d6Arr = this.f164771c;
                int length = c24044d6Arr == null ? 0 : c24044d6Arr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24044d6[] c24044d6Arr2 = new C24044d6[i3];
                if (length != 0) {
                    System.arraycopy(c24044d6Arr, 0, c24044d6Arr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24044d6 c24044d6 = new C24044d6();
                    c24044d6Arr2[length] = c24044d6;
                    codedInputByteBufferNano.readMessage(c24044d6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24044d6 c24044d7 = new C24044d6();
                c24044d6Arr2[length] = c24044d7;
                codedInputByteBufferNano.readMessage(c24044d7);
                this.f164771c = c24044d6Arr2;
            } else if (tag == 34) {
                if (this.f164772d == null) {
                    this.f164772d = new C24097f6();
                }
                codedInputByteBufferNano.readMessage(this.f164772d);
            } else if (tag == 42) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                C24097f6[] c24097f6Arr = this.f164773e;
                int length2 = c24097f6Arr == null ? 0 : c24097f6Arr.length;
                int i4 = repeatedFieldArrayLength2 + length2;
                C24097f6[] c24097f6Arr2 = new C24097f6[i4];
                if (length2 != 0) {
                    System.arraycopy(c24097f6Arr, 0, c24097f6Arr2, 0, length2);
                }
                while (length2 < i4 - 1) {
                    C24097f6 c24097f6 = new C24097f6();
                    c24097f6Arr2[length2] = c24097f6;
                    codedInputByteBufferNano.readMessage(c24097f6);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                C24097f6 c24097f7 = new C24097f6();
                c24097f6Arr2[length2] = c24097f7;
                codedInputByteBufferNano.readMessage(c24097f7);
                this.f164773e = c24097f6Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeStringSize = CodedOutputByteBufferNano.computeStringSize(1, this.f164769a) + super.computeSerializedSize();
        if (!this.f164770b.equals("")) {
            iComputeStringSize += CodedOutputByteBufferNano.computeStringSize(2, this.f164770b);
        }
        C24044d6[] c24044d6Arr = this.f164771c;
        int i3 = 0;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164771c;
                if (i4 >= c24044d6Arr2.length) {
                    break;
                }
                C24044d6 c24044d6 = c24044d6Arr2[i4];
                if (c24044d6 != null) {
                    iComputeStringSize = CodedOutputByteBufferNano.computeMessageSize(3, c24044d6) + iComputeStringSize;
                }
                i4++;
            }
        }
        C24097f6 c24097f6 = this.f164772d;
        if (c24097f6 != null) {
            iComputeStringSize += CodedOutputByteBufferNano.computeMessageSize(4, c24097f6);
        }
        C24097f6[] c24097f6Arr = this.f164773e;
        if (c24097f6Arr != null && c24097f6Arr.length > 0) {
            while (true) {
                C24097f6[] c24097f6Arr2 = this.f164773e;
                if (i3 >= c24097f6Arr2.length) {
                    break;
                }
                C24097f6 c24097f7 = c24097f6Arr2[i3];
                if (c24097f7 != null) {
                    iComputeStringSize = CodedOutputByteBufferNano.computeMessageSize(5, c24097f7) + iComputeStringSize;
                }
                i3++;
            }
        }
        return iComputeStringSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f164769a);
        if (!this.f164770b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f164770b);
        }
        C24044d6[] c24044d6Arr = this.f164771c;
        int i3 = 0;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164771c;
                if (i4 >= c24044d6Arr2.length) {
                    break;
                }
                C24044d6 c24044d6 = c24044d6Arr2[i4];
                if (c24044d6 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c24044d6);
                }
                i4++;
            }
        }
        C24097f6 c24097f6 = this.f164772d;
        if (c24097f6 != null) {
            codedOutputByteBufferNano.writeMessage(4, c24097f6);
        }
        C24097f6[] c24097f6Arr = this.f164773e;
        if (c24097f6Arr != null && c24097f6Arr.length > 0) {
            while (true) {
                C24097f6[] c24097f6Arr2 = this.f164773e;
                if (i3 >= c24097f6Arr2.length) {
                    break;
                }
                C24097f6 c24097f7 = c24097f6Arr2[i3];
                if (c24097f7 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c24097f7);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
