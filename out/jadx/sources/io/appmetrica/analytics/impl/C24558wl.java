package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wl */
/* JADX INFO: loaded from: classes12.dex */
public final class C24558wl extends MessageNano {

    /* JADX INFO: renamed from: b */
    public static volatile C24558wl[] f165919b;

    /* JADX INFO: renamed from: a */
    public int f165920a;

    public C24558wl() {
        m145941a();
    }

    /* JADX INFO: renamed from: a */
    public static C24558wl m145938a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24558wl) MessageNano.mergeFrom(new C24558wl(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24558wl m145939b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24558wl().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24558wl[] m145940b() {
        if (f165919b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165919b == null) {
                        f165919b = new C24558wl[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165919b;
    }

    /* JADX INFO: renamed from: a */
    public final C24558wl m145941a() {
        this.f165920a = 86400;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24558wl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 8) {
                this.f165920a = codedInputByteBufferNano.readUInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f165920a;
        return i3 != 86400 ? iComputeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(1, i3) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f165920a;
        if (i3 != 86400) {
            codedOutputByteBufferNano.writeUInt32(1, i3);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
