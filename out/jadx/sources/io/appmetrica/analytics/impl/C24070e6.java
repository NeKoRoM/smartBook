package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24070e6 extends MessageNano {

    /* JADX INFO: renamed from: g */
    public static volatile C24070e6[] f164643g;

    /* JADX INFO: renamed from: a */
    public String f164644a;

    /* JADX INFO: renamed from: b */
    public int f164645b;

    /* JADX INFO: renamed from: c */
    public long f164646c;

    /* JADX INFO: renamed from: d */
    public String f164647d;

    /* JADX INFO: renamed from: e */
    public int f164648e;

    /* JADX INFO: renamed from: f */
    public C24044d6[] f164649f;

    public C24070e6() {
        m145058a();
    }

    /* JADX INFO: renamed from: a */
    public static C24070e6 m145055a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24070e6) MessageNano.mergeFrom(new C24070e6(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24070e6 m145056b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24070e6().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24070e6[] m145057b() {
        if (f164643g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164643g == null) {
                        f164643g = new C24070e6[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164643g;
    }

    /* JADX INFO: renamed from: a */
    public final C24070e6 m145058a() {
        this.f164644a = "";
        this.f164645b = 0;
        this.f164646c = 0L;
        this.f164647d = "";
        this.f164648e = 0;
        this.f164649f = C24044d6.m145017b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24070e6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f164644a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.f164645b = codedInputByteBufferNano.readSInt32();
            } else if (tag == 24) {
                this.f164646c = codedInputByteBufferNano.readSInt64();
            } else if (tag == 34) {
                this.f164647d = codedInputByteBufferNano.readString();
            } else if (tag == 40) {
                this.f164648e = codedInputByteBufferNano.readUInt32();
            } else if (tag == 50) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                C24044d6[] c24044d6Arr = this.f164649f;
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
                this.f164649f = c24044d6Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSInt64Size = CodedOutputByteBufferNano.computeSInt64Size(3, this.f164646c) + CodedOutputByteBufferNano.computeSInt32Size(2, this.f164645b) + CodedOutputByteBufferNano.computeStringSize(1, this.f164644a) + super.computeSerializedSize();
        if (!this.f164647d.equals("")) {
            iComputeSInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.f164647d);
        }
        int i3 = this.f164648e;
        if (i3 != 0) {
            iComputeSInt64Size += CodedOutputByteBufferNano.computeUInt32Size(5, i3);
        }
        C24044d6[] c24044d6Arr = this.f164649f;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164649f;
                if (i4 >= c24044d6Arr2.length) {
                    break;
                }
                C24044d6 c24044d6 = c24044d6Arr2[i4];
                if (c24044d6 != null) {
                    iComputeSInt64Size = CodedOutputByteBufferNano.computeMessageSize(6, c24044d6) + iComputeSInt64Size;
                }
                i4++;
            }
        }
        return iComputeSInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f164644a);
        codedOutputByteBufferNano.writeSInt32(2, this.f164645b);
        codedOutputByteBufferNano.writeSInt64(3, this.f164646c);
        if (!this.f164647d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f164647d);
        }
        int i3 = this.f164648e;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i3);
        }
        C24044d6[] c24044d6Arr = this.f164649f;
        if (c24044d6Arr != null && c24044d6Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C24044d6[] c24044d6Arr2 = this.f164649f;
                if (i4 >= c24044d6Arr2.length) {
                    break;
                }
                C24044d6 c24044d6 = c24044d6Arr2[i4];
                if (c24044d6 != null) {
                    codedOutputByteBufferNano.writeMessage(6, c24044d6);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
