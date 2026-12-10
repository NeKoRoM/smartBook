package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ee */
/* JADX INFO: loaded from: classes12.dex */
public final class C23444Ee extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static final int f163166c = 0;

    /* JADX INFO: renamed from: d */
    public static final int f163167d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f163168e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f163169f = 3;

    /* JADX INFO: renamed from: g */
    public static volatile C23444Ee[] f163170g;

    /* JADX INFO: renamed from: a */
    public C23394Ce f163171a;

    /* JADX INFO: renamed from: b */
    public C23419De[] f163172b;

    public C23444Ee() {
        m144106a();
    }

    /* JADX INFO: renamed from: a */
    public static C23444Ee m144103a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23444Ee) MessageNano.mergeFrom(new C23444Ee(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23444Ee m144104b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23444Ee().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23444Ee[] m144105b() {
        if (f163170g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163170g == null) {
                        f163170g = new C23444Ee[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163170g;
    }

    /* JADX INFO: renamed from: a */
    public final C23444Ee m144106a() {
        this.f163171a = null;
        this.f163172b = C23419De.m144078b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23444Ee mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f163171a == null) {
                    this.f163171a = new C23394Ce();
                }
                codedInputByteBufferNano.readMessage(this.f163171a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C23419De[] c23419DeArr = this.f163172b;
                int length = c23419DeArr == null ? 0 : c23419DeArr.length;
                int i3 = repeatedFieldArrayLength + length;
                C23419De[] c23419DeArr2 = new C23419De[i3];
                if (length != 0) {
                    System.arraycopy(c23419DeArr, 0, c23419DeArr2, 0, length);
                }
                while (length < i3 - 1) {
                    C23419De c23419De = new C23419De();
                    c23419DeArr2[length] = c23419De;
                    codedInputByteBufferNano.readMessage(c23419De);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C23419De c23419De2 = new C23419De();
                c23419DeArr2[length] = c23419De2;
                codedInputByteBufferNano.readMessage(c23419De2);
                this.f163172b = c23419DeArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C23394Ce c23394Ce = this.f163171a;
        if (c23394Ce != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c23394Ce);
        }
        C23419De[] c23419DeArr = this.f163172b;
        if (c23419DeArr != null && c23419DeArr.length > 0) {
            int i3 = 0;
            while (true) {
                C23419De[] c23419DeArr2 = this.f163172b;
                if (i3 >= c23419DeArr2.length) {
                    break;
                }
                C23419De c23419De = c23419DeArr2[i3];
                if (c23419De != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c23419De) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C23394Ce c23394Ce = this.f163171a;
        if (c23394Ce != null) {
            codedOutputByteBufferNano.writeMessage(1, c23394Ce);
        }
        C23419De[] c23419DeArr = this.f163172b;
        if (c23419DeArr != null && c23419DeArr.length > 0) {
            int i3 = 0;
            while (true) {
                C23419De[] c23419DeArr2 = this.f163172b;
                if (i3 >= c23419DeArr2.length) {
                    break;
                }
                C23419De c23419De = c23419DeArr2[i3];
                if (c23419De != null) {
                    codedOutputByteBufferNano.writeMessage(2, c23419De);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
