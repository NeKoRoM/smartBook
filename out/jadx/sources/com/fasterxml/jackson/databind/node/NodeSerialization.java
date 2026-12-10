package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
class NodeSerialization implements Serializable, Externalizable {

    /* JADX INFO: renamed from: b */
    public byte[] f71166b;

    /* JADX INFO: renamed from: a */
    private byte[] m64909a(ObjectInput objectInput, int i3) throws IOException {
        if (i3 <= 100000) {
            byte[] bArr = new byte[i3];
            objectInput.readFully(bArr, 0, i3);
            return bArr;
        }
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder(DefaultOggSeeker.MATCH_BYTE_RANGE);
        try {
            byte[] bArrM62798l = byteArrayBuilder.m62798l();
            while (true) {
                int i4 = 0;
                do {
                    int iMin = Math.min(bArrM62798l.length - i4, i3);
                    objectInput.readFully(bArrM62798l, 0, iMin);
                    i3 -= iMin;
                    i4 += iMin;
                    if (i3 == 0) {
                        byte[] bArrM62793e = byteArrayBuilder.m62793e(i4);
                        byteArrayBuilder.close();
                        return bArrM62793e;
                    }
                } while (i4 != bArrM62798l.length);
                bArrM62798l = byteArrayBuilder.m62794g();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    byteArrayBuilder.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        this.f71166b = m64909a(objectInput, objectInput.readInt());
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeInt(this.f71166b.length);
        objectOutput.write(this.f71166b);
    }
}
