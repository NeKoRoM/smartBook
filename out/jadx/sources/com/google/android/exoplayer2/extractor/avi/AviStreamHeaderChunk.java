package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class AviStreamHeaderChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final int f75399a;

    /* JADX INFO: renamed from: b */
    public final int f75400b;

    /* JADX INFO: renamed from: c */
    public final int f75401c;

    /* JADX INFO: renamed from: d */
    public final int f75402d;

    /* JADX INFO: renamed from: e */
    public final int f75403e;

    /* JADX INFO: renamed from: f */
    public final int f75404f;

    private AviStreamHeaderChunk(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f75399a = i3;
        this.f75400b = i4;
        this.f75401c = i5;
        this.f75402d = i6;
        this.f75403e = i7;
        this.f75404f = i8;
    }

    /* JADX INFO: renamed from: c */
    public static AviStreamHeaderChunk m69430c(ParsableByteArray parsableByteArray) {
        int iM73872u = parsableByteArray.m73872u();
        parsableByteArray.m73854V(12);
        int iM73872u2 = parsableByteArray.m73872u();
        int iM73872u3 = parsableByteArray.m73872u();
        int iM73872u4 = parsableByteArray.m73872u();
        parsableByteArray.m73854V(4);
        int iM73872u5 = parsableByteArray.m73872u();
        int iM73872u6 = parsableByteArray.m73872u();
        parsableByteArray.m73854V(8);
        return new AviStreamHeaderChunk(iM73872u, iM73872u2, iM73872u3, iM73872u4, iM73872u5, iM73872u6);
    }

    /* JADX INFO: renamed from: a */
    public long m69431a() {
        return Util.m73986O0(this.f75403e, ((long) this.f75401c) * 1000000, this.f75402d);
    }

    /* JADX INFO: renamed from: b */
    public int m69432b() {
        int i3 = this.f75399a;
        if (i3 == 1935960438) {
            return 2;
        }
        if (i3 == 1935963489) {
            return 1;
        }
        if (i3 == 1937012852) {
            return 3;
        }
        Log.m73742i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f75399a));
        return -1;
    }

    @Override // com.google.android.exoplayer2.extractor.avi.AviChunk
    public int getType() {
        return 1752331379;
    }
}
