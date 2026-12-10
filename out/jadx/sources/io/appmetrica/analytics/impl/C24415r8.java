package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r8 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24415r8 extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24415r8[] f165637b;

    /* JADX INFO: renamed from: a */
    public C24337o8 f165638a;

    public C24415r8() {
        m145767a();
    }

    /* JADX INFO: renamed from: a */
    public static C24415r8 m145764a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24415r8) MessageNano.mergeFrom(new C24415r8(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24415r8 m145765b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24415r8().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24415r8[] m145766b() {
        if (f165637b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165637b == null) {
                        f165637b = new C24415r8[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165637b;
    }

    /* JADX INFO: renamed from: a */
    public final C24415r8 m145767a() {
        this.f165638a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24415r8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                if (this.f165638a == null) {
                    this.f165638a = new C24337o8();
                }
                codedInputByteBufferNano.readMessage(this.f165638a);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C24337o8 c24337o8 = this.f165638a;
        return c24337o8 != null ? iComputeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c24337o8) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C24337o8 c24337o8 = this.f165638a;
        if (c24337o8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c24337o8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
