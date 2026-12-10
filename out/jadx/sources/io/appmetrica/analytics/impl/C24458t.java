package io.appmetrica.analytics.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t */
/* JADX INFO: loaded from: classes12.dex */
public final class C24458t extends MessageNano {

    /* JADX INFO: renamed from: l */
    public static final int f165725l = 0;

    /* JADX INFO: renamed from: m */
    public static final int f165726m = 1;

    /* JADX INFO: renamed from: n */
    public static final int f165727n = 2;

    /* JADX INFO: renamed from: o */
    public static final int f165728o = 3;

    /* JADX INFO: renamed from: p */
    public static final int f165729p = 4;

    /* JADX INFO: renamed from: q */
    public static final int f165730q = 5;

    /* JADX INFO: renamed from: r */
    public static final int f165731r = 6;

    /* JADX INFO: renamed from: s */
    public static volatile C24458t[] f165732s;

    /* JADX INFO: renamed from: t */
    public static byte[] f165733t;

    /* JADX INFO: renamed from: u */
    public static volatile boolean f165734u;

    /* JADX INFO: renamed from: a */
    public byte[] f165735a;

    /* JADX INFO: renamed from: b */
    public C24432s f165736b;

    /* JADX INFO: renamed from: c */
    public byte[] f165737c;

    /* JADX INFO: renamed from: d */
    public int f165738d;

    /* JADX INFO: renamed from: e */
    public byte[] f165739e;

    /* JADX INFO: renamed from: f */
    public byte[] f165740f;

    /* JADX INFO: renamed from: g */
    public byte[] f165741g;

    /* JADX INFO: renamed from: h */
    public byte[] f165742h;

    /* JADX INFO: renamed from: i */
    public byte[] f165743i;

    /* JADX INFO: renamed from: j */
    public byte[] f165744j;

    /* JADX INFO: renamed from: k */
    public byte[] f165745k;

    public C24458t() {
        if (!f165734u) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f165734u) {
                        f165733t = InternalNano.bytesDefaultValue("manual");
                        f165734u = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m145822a();
    }

    /* JADX INFO: renamed from: a */
    public static C24458t m145819a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C24458t) MessageNano.mergeFrom(new C24458t(), bArr);
    }

    /* JADX INFO: renamed from: b */
    public static C24458t m145820b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C24458t().mergeFrom(codedInputByteBufferNano);
    }

    /* JADX INFO: renamed from: b */
    public static C24458t[] m145821b() {
        if (f165732s == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f165732s == null) {
                        f165732s = new C24458t[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165732s;
    }

    /* JADX INFO: renamed from: a */
    public final C24458t m145822a() {
        this.f165735a = (byte[]) f165733t.clone();
        this.f165736b = null;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f165737c = bArr;
        this.f165738d = 0;
        this.f165739e = bArr;
        this.f165740f = bArr;
        this.f165741g = bArr;
        this.f165742h = bArr;
        this.f165743i = bArr;
        this.f165744j = bArr;
        this.f165745k = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24458t mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    return this;
                case 10:
                    this.f165735a = codedInputByteBufferNano.readBytes();
                    break;
                case 18:
                    if (this.f165736b == null) {
                        this.f165736b = new C24432s();
                    }
                    codedInputByteBufferNano.readMessage(this.f165736b);
                    break;
                case 26:
                    this.f165737c = codedInputByteBufferNano.readBytes();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    switch (int32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f165738d = int32;
                            break;
                    }
                    break;
                case 42:
                    this.f165739e = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    this.f165740f = codedInputByteBufferNano.readBytes();
                    break;
                case 58:
                    this.f165741g = codedInputByteBufferNano.readBytes();
                    break;
                case 66:
                    this.f165742h = codedInputByteBufferNano.readBytes();
                    break;
                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                    this.f165743i = codedInputByteBufferNano.readBytes();
                    break;
                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                    this.f165744j = codedInputByteBufferNano.readBytes();
                    break;
                case 90:
                    this.f165745k = codedInputByteBufferNano.readBytes();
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
        if (!Arrays.equals(this.f165735a, f165733t)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f165735a);
        }
        C24432s c24432s = this.f165736b;
        if (c24432s != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c24432s);
        }
        byte[] bArr = this.f165737c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f165737c);
        }
        int i3 = this.f165738d;
        if (i3 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i3);
        }
        if (!Arrays.equals(this.f165739e, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f165739e);
        }
        if (!Arrays.equals(this.f165740f, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(6, this.f165740f);
        }
        if (!Arrays.equals(this.f165741g, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(7, this.f165741g);
        }
        if (!Arrays.equals(this.f165742h, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(8, this.f165742h);
        }
        if (!Arrays.equals(this.f165743i, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f165743i);
        }
        if (!Arrays.equals(this.f165744j, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.f165744j);
        }
        return !Arrays.equals(this.f165745k, bArr2) ? iComputeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(11, this.f165745k) : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f165735a, f165733t)) {
            codedOutputByteBufferNano.writeBytes(1, this.f165735a);
        }
        C24432s c24432s = this.f165736b;
        if (c24432s != null) {
            codedOutputByteBufferNano.writeMessage(2, c24432s);
        }
        byte[] bArr = this.f165737c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f165737c);
        }
        int i3 = this.f165738d;
        if (i3 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i3);
        }
        if (!Arrays.equals(this.f165739e, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f165739e);
        }
        if (!Arrays.equals(this.f165740f, bArr2)) {
            codedOutputByteBufferNano.writeBytes(6, this.f165740f);
        }
        if (!Arrays.equals(this.f165741g, bArr2)) {
            codedOutputByteBufferNano.writeBytes(7, this.f165741g);
        }
        if (!Arrays.equals(this.f165742h, bArr2)) {
            codedOutputByteBufferNano.writeBytes(8, this.f165742h);
        }
        if (!Arrays.equals(this.f165743i, bArr2)) {
            codedOutputByteBufferNano.writeBytes(9, this.f165743i);
        }
        if (!Arrays.equals(this.f165744j, bArr2)) {
            codedOutputByteBufferNano.writeBytes(10, this.f165744j);
        }
        if (!Arrays.equals(this.f165745k, bArr2)) {
            codedOutputByteBufferNano.writeBytes(11, this.f165745k);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
