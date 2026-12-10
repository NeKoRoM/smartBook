package com.applovin.impl;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.rd */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC4909rd {
    /* JADX INFO: renamed from: a */
    public static void m51217a(MediaFormat mediaFormat, C4899r3 c4899r3) {
        if (c4899r3 != null) {
            m51219a(mediaFormat, "color-transfer", c4899r3.f57662c);
            m51219a(mediaFormat, "color-standard", c4899r3.f57660a);
            m51219a(mediaFormat, "color-range", c4899r3.f57661b);
            m51220a(mediaFormat, "hdr-static-info", c4899r3.f57663d);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m51218a(MediaFormat mediaFormat, String str, float f3) {
        if (f3 != -1.0f) {
            mediaFormat.setFloat(str, f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m51219a(MediaFormat mediaFormat, String str, int i3) {
        if (i3 != -1) {
            mediaFormat.setInteger(str, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m51220a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m51221a(MediaFormat mediaFormat, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            mediaFormat.setByteBuffer("csd-" + i3, ByteBuffer.wrap((byte[]) list.get(i3)));
        }
    }
}
