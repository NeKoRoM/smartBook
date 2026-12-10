package io.appmetrica.analytics.impl;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n7 */
/* JADX INFO: loaded from: classes9.dex */
public final class C24310n7 extends MessageNano {

    /* JADX INFO: renamed from: s */
    public static volatile C24310n7[] f165374s;

    /* JADX INFO: renamed from: a */
    public int f165375a;

    /* JADX INFO: renamed from: b */
    public String f165376b;

    /* JADX INFO: renamed from: c */
    public String f165377c;

    /* JADX INFO: renamed from: d */
    public long f165378d;

    /* JADX INFO: renamed from: e */
    public C24336o7 f165379e;

    /* JADX INFO: renamed from: f */
    public String f165380f;

    /* JADX INFO: renamed from: g */
    public String f165381g;

    /* JADX INFO: renamed from: h */
    public long f165382h;

    /* JADX INFO: renamed from: i */
    public int f165383i;

    /* JADX INFO: renamed from: j */
    public int f165384j;

    /* JADX INFO: renamed from: k */
    public String f165385k;

    /* JADX INFO: renamed from: l */
    public int f165386l;

    /* JADX INFO: renamed from: m */
    public String f165387m;

    /* JADX INFO: renamed from: n */
    public int f165388n;

    /* JADX INFO: renamed from: o */
    public int f165389o;

    /* JADX INFO: renamed from: p */
    public int f165390p;

    /* JADX INFO: renamed from: q */
    public int f165391q;

    /* JADX INFO: renamed from: r */
    public byte[] f165392r;

    public C24310n7() {
        m145561a();
    }

    /* JADX INFO: renamed from: a */
    public static C24310n7 m145558a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24310n7) MessageNano.mergeFrom(new C24310n7(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24310n7 m145559b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24310n7().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24310n7[] m145560b() {
        if (f165374s == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165374s == null) {
                        f165374s = new C24310n7[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165374s;
    }

    /* JADX INFO: renamed from: a */
    public final C24310n7 m145561a() {
        this.f165375a = -1;
        this.f165376b = "";
        this.f165377c = "";
        this.f165378d = -1L;
        this.f165379e = null;
        this.f165380f = "";
        this.f165381g = "";
        this.f165382h = -1L;
        this.f165383i = -1;
        this.f165384j = -1;
        this.f165385k = "";
        this.f165386l = -1;
        this.f165387m = "";
        this.f165388n = -1;
        this.f165389o = -1;
        this.f165390p = -1;
        this.f165391q = -1;
        this.f165392r = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24310n7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 8:
                    this.f165375a = codedInputByteBufferNano.readInt32();
                    break;
                case 18:
                    this.f165376b = codedInputByteBufferNano.readString();
                    break;
                case 26:
                    this.f165377c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    this.f165378d = codedInputByteBufferNano.readInt64();
                    break;
                case 42:
                    if (this.f165379e == null) {
                        this.f165379e = new C24336o7();
                    }
                    codedInputByteBufferNano.readMessage(this.f165379e);
                    break;
                case 50:
                    this.f165380f = codedInputByteBufferNano.readString();
                    break;
                case 58:
                    this.f165381g = codedInputByteBufferNano.readString();
                    break;
                case 64:
                    this.f165382h = codedInputByteBufferNano.readInt64();
                    break;
                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                    this.f165383i = codedInputByteBufferNano.readInt32();
                    break;
                case 80:
                    this.f165384j = codedInputByteBufferNano.readInt32();
                    break;
                case 90:
                    this.f165385k = codedInputByteBufferNano.readString();
                    break;
                case 96:
                    this.f165386l = codedInputByteBufferNano.readInt32();
                    break;
                case 106:
                    this.f165387m = codedInputByteBufferNano.readString();
                    break;
                case InterfaceC13347c3.d.b.f99519j /* 112 */:
                    this.f165388n = codedInputByteBufferNano.readInt32();
                    break;
                case 120:
                    this.f165389o = codedInputByteBufferNano.readInt32();
                    break;
                case 128:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 == -1 || int32 == 0 || int32 == 1) {
                        this.f165390p = int32;
                    }
                    break;
                case 136:
                    this.f165391q = codedInputByteBufferNano.readInt32();
                    break;
                case 146:
                    this.f165392r = codedInputByteBufferNano.readBytes();
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i3 = this.f165375a;
        if (i3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i3);
        }
        if (!this.f165376b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f165376b);
        }
        if (!this.f165377c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f165377c);
        }
        long j3 = this.f165378d;
        if (j3 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j3);
        }
        C24336o7 c24336o7 = this.f165379e;
        if (c24336o7 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c24336o7);
        }
        if (!this.f165380f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f165380f);
        }
        if (!this.f165381g.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.f165381g);
        }
        long j4 = this.f165382h;
        if (j4 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j4);
        }
        int i4 = this.f165383i;
        if (i4 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i4);
        }
        int i5 = this.f165384j;
        if (i5 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i5);
        }
        if (!this.f165385k.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, this.f165385k);
        }
        int i6 = this.f165386l;
        if (i6 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i6);
        }
        if (!this.f165387m.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(13, this.f165387m);
        }
        int i7 = this.f165388n;
        if (i7 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i7);
        }
        int i8 = this.f165389o;
        if (i8 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i8);
        }
        int i9 = this.f165390p;
        if (i9 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, i9);
        }
        int i10 = this.f165391q;
        if (i10 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, i10);
        }
        return !Arrays.equals(this.f165392r, WireFormatNano.EMPTY_BYTES) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(18, this.f165392r) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i3 = this.f165375a;
        if (i3 != -1) {
            codedOutputByteBufferNano.writeInt32(1, i3);
        }
        if (!this.f165376b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f165376b);
        }
        if (!this.f165377c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f165377c);
        }
        long j3 = this.f165378d;
        if (j3 != -1) {
            codedOutputByteBufferNano.writeInt64(4, j3);
        }
        C24336o7 c24336o7 = this.f165379e;
        if (c24336o7 != null) {
            codedOutputByteBufferNano.writeMessage(5, c24336o7);
        }
        if (!this.f165380f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f165380f);
        }
        if (!this.f165381g.equals("")) {
            codedOutputByteBufferNano.writeString(7, this.f165381g);
        }
        long j4 = this.f165382h;
        if (j4 != -1) {
            codedOutputByteBufferNano.writeInt64(8, j4);
        }
        int i4 = this.f165383i;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(9, i4);
        }
        int i5 = this.f165384j;
        if (i5 != -1) {
            codedOutputByteBufferNano.writeInt32(10, i5);
        }
        if (!this.f165385k.equals("")) {
            codedOutputByteBufferNano.writeString(11, this.f165385k);
        }
        int i6 = this.f165386l;
        if (i6 != -1) {
            codedOutputByteBufferNano.writeInt32(12, i6);
        }
        if (!this.f165387m.equals("")) {
            codedOutputByteBufferNano.writeString(13, this.f165387m);
        }
        int i7 = this.f165388n;
        if (i7 != -1) {
            codedOutputByteBufferNano.writeInt32(14, i7);
        }
        int i8 = this.f165389o;
        if (i8 != -1) {
            codedOutputByteBufferNano.writeInt32(15, i8);
        }
        int i9 = this.f165390p;
        if (i9 != -1) {
            codedOutputByteBufferNano.writeInt32(16, i9);
        }
        int i10 = this.f165391q;
        if (i10 != -1) {
            codedOutputByteBufferNano.writeInt32(17, i10);
        }
        if (!Arrays.equals(this.f165392r, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(18, this.f165392r);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
