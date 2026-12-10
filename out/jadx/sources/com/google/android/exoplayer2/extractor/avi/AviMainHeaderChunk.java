package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class AviMainHeaderChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final int f75395a;

    /* JADX INFO: renamed from: b */
    public final int f75396b;

    /* JADX INFO: renamed from: c */
    public final int f75397c;

    /* JADX INFO: renamed from: d */
    public final int f75398d;

    private AviMainHeaderChunk(int i3, int i4, int i5, int i6) {
        this.f75395a = i3;
        this.f75396b = i4;
        this.f75397c = i5;
        this.f75398d = i6;
    }

    /* JADX INFO: renamed from: b */
    public static AviMainHeaderChunk m69428b(ParsableByteArray parsableByteArray) {
        int iM73872u = parsableByteArray.m73872u();
        parsableByteArray.m73854V(8);
        int iM73872u2 = parsableByteArray.m73872u();
        int iM73872u3 = parsableByteArray.m73872u();
        parsableByteArray.m73854V(4);
        int iM73872u4 = parsableByteArray.m73872u();
        parsableByteArray.m73854V(12);
        return new AviMainHeaderChunk(iM73872u, iM73872u2, iM73872u3, iM73872u4);
    }

    /* JADX INFO: renamed from: a */
    public boolean m69429a() {
        return (this.f75396b & 16) == 16;
    }

    @Override // com.google.android.exoplayer2.extractor.avi.AviChunk
    public int getType() {
        return 1751742049;
    }
}
