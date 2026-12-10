package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23862W1 extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static final int f163977c = 0;

    /* JADX INFO: renamed from: d */
    public static final int f163978d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f163979e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f163980f = 3;

    /* JADX INFO: renamed from: g */
    public static final int f163981g = 4;

    /* JADX INFO: renamed from: h */
    public static final int f163982h = 5;

    /* JADX INFO: renamed from: i */
    public static final int f163983i = -1;

    /* JADX INFO: renamed from: j */
    public static final int f163984j = 0;

    /* JADX INFO: renamed from: k */
    public static final int f163985k = 1;

    /* JADX INFO: renamed from: l */
    public static volatile C23862W1[] f163986l;

    /* JADX INFO: renamed from: a */
    public int f163987a;

    /* JADX INFO: renamed from: b */
    public int f163988b;

    public C23862W1() {
        m144677a();
    }

    /* JADX INFO: renamed from: a */
    public static C23862W1 m144674a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C23862W1) MessageNano.mergeFrom(new C23862W1(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C23862W1 m144675b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C23862W1().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C23862W1[] m144676b() {
        if (f163986l == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f163986l == null) {
                        f163986l = new C23862W1[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f163986l;
    }

    /* JADX INFO: renamed from: a */
    public final C23862W1 m144677a() {
        this.f163987a = 0;
        this.f163988b = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23862W1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3 || int32 == 4 || int32 == 5) {
                    this.f163987a = int32;
                }
            } else if (tag == 24) {
                int int33 = codedInputByteBufferNano.readInt32();
                if (int33 == -1 || int33 == 0 || int33 == 1) {
                    this.f163988b = int33;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt32Size(3, this.f163988b) + CodedOutputByteBufferNano.computeInt32Size(2, this.f163987a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt32(2, this.f163987a);
        codedOutputByteBufferNano.writeInt32(3, this.f163988b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
