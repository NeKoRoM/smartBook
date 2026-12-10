package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.en */
/* JADX INFO: loaded from: classes14.dex */
public final class C24087en extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24087en[] f164756b;

    /* JADX INFO: renamed from: a */
    public C24007bn[] f164757a;

    public C24087en() {
        m145108a();
    }

    /* JADX INFO: renamed from: a */
    public static C24087en m145105a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24087en) MessageNano.mergeFrom(new C24087en(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24087en m145106b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24087en().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24087en[] m145107b() {
        if (f164756b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164756b == null) {
                        f164756b = new C24087en[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164756b;
    }

    /* JADX INFO: renamed from: a */
    public final C24087en m145108a() {
        this.f164757a = C24007bn.m144956b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24087en mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C24007bn[] c24007bnArr = this.f164757a;
                int length = c24007bnArr == null ? 0 : c24007bnArr.length;
                int i3 = repeatedFieldArrayLength + length;
                C24007bn[] c24007bnArr2 = new C24007bn[i3];
                if (length != 0) {
                    System.arraycopy(c24007bnArr, 0, c24007bnArr2, 0, length);
                }
                while (length < i3 - 1) {
                    C24007bn c24007bn = new C24007bn();
                    c24007bnArr2[length] = c24007bn;
                    codedInputByteBufferNano.readMessage(c24007bn);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C24007bn c24007bn2 = new C24007bn();
                c24007bnArr2[length] = c24007bn2;
                codedInputByteBufferNano.readMessage(c24007bn2);
                this.f164757a = c24007bnArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24007bn[] c24007bnArr = this.f164757a;
        if (c24007bnArr != null && c24007bnArr.length > 0) {
            int i3 = 0;
            while (true) {
                C24007bn[] c24007bnArr2 = this.f164757a;
                if (i3 >= c24007bnArr2.length) {
                    break;
                }
                C24007bn c24007bn = c24007bnArr2[i3];
                if (c24007bn != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c24007bn) + iComputeSerializedSize;
                }
                i3++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24007bn[] c24007bnArr = this.f164757a;
        if (c24007bnArr != null && c24007bnArr.length > 0) {
            int i3 = 0;
            while (true) {
                C24007bn[] c24007bnArr2 = this.f164757a;
                if (i3 >= c24007bnArr2.length) {
                    break;
                }
                C24007bn c24007bn = c24007bnArr2[i3];
                if (c24007bn != null) {
                    codedOutputByteBufferNano.writeMessage(1, c24007bn);
                }
                i3++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
