package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ub */
/* JADX INFO: loaded from: classes3.dex */
public final class C24496ub extends MessageNano {

    /* JADX INFO: renamed from: f */
    public static volatile C24496ub[] f165821f;

    /* JADX INFO: renamed from: a */
    public String f165822a;

    /* JADX INFO: renamed from: b */
    public String f165823b;

    /* JADX INFO: renamed from: c */
    public boolean f165824c;

    /* JADX INFO: renamed from: d */
    public String f165825d;

    /* JADX INFO: renamed from: e */
    public String f165826e;

    public C24496ub() {
        m145881a();
    }

    /* JADX INFO: renamed from: a */
    public static C24496ub m145878a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24496ub) MessageNano.mergeFrom(new C24496ub(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24496ub m145879b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24496ub().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24496ub[] m145880b() {
        if (f165821f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165821f == null) {
                        f165821f = new C24496ub[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165821f;
    }

    /* JADX INFO: renamed from: a */
    public final C24496ub m145881a() {
        this.f165822a = "";
        this.f165823b = "";
        this.f165824c = false;
        this.f165825d = "";
        this.f165826e = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24496ub mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                return this;
            }
            if (tag == 10) {
                this.f165822a = codedInputByteBufferNano.readString();
            } else if (tag == 154) {
                this.f165823b = codedInputByteBufferNano.readString();
            } else if (tag == 176) {
                this.f165824c = codedInputByteBufferNano.readBool();
            } else if (tag == 202) {
                this.f165825d = codedInputByteBufferNano.readString();
            } else if (tag == 210) {
                this.f165826e = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f165822a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f165822a);
        }
        if (!this.f165823b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.f165823b);
        }
        boolean z2 = this.f165824c;
        if (z2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(22, z2);
        }
        if (!this.f165825d.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(25, this.f165825d);
        }
        return !this.f165826e.equals("") ? iComputeSerializedSize + CodedOutputByteBufferNano.computeStringSize(26, this.f165826e) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f165822a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f165822a);
        }
        if (!this.f165823b.equals("")) {
            codedOutputByteBufferNano.writeString(19, this.f165823b);
        }
        boolean z2 = this.f165824c;
        if (z2) {
            codedOutputByteBufferNano.writeBool(22, z2);
        }
        if (!this.f165825d.equals("")) {
            codedOutputByteBufferNano.writeString(25, this.f165825d);
        }
        if (!this.f165826e.equals("")) {
            codedOutputByteBufferNano.writeString(26, this.f165826e);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
