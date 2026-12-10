package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cn */
/* JADX INFO: loaded from: classes14.dex */
public final class C24034cn extends MessageNano {

    /* JADX INFO: renamed from: c */
    public static volatile C24034cn[] f164559c;

    /* JADX INFO: renamed from: a */
    public boolean f164560a;

    /* JADX INFO: renamed from: b */
    public boolean f164561b;

    public C24034cn() {
        m145013a();
    }

    /* JADX INFO: renamed from: a */
    public static C24034cn m145010a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24034cn) MessageNano.mergeFrom(new C24034cn(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24034cn m145011b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24034cn().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24034cn[] m145012b() {
        if (f164559c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f164559c == null) {
                        f164559c = new C24034cn[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164559c;
    }

    /* JADX INFO: renamed from: a */
    public final C24034cn m145013a() {
        this.f164560a = false;
        this.f164561b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24034cn mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f164560a = codedInputByteBufferNano.readBool();
            } else if (tag == 16) {
                this.f164561b = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        boolean z2 = this.f164560a;
        if (z2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z2);
        }
        boolean z3 = this.f164561b;
        return z3 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(2, z3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        boolean z2 = this.f164560a;
        if (z2) {
            codedOutputByteBufferNano.writeBool(1, z2);
        }
        boolean z3 = this.f164561b;
        if (z3) {
            codedOutputByteBufferNano.writeBool(2, z3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
