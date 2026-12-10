package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class StreamNameChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final String f75420a;

    private StreamNameChunk(String str) {
        this.f75420a = str;
    }

    /* JADX INFO: renamed from: a */
    public static StreamNameChunk m69456a(ParsableByteArray parsableByteArray) {
        return new StreamNameChunk(parsableByteArray.m73837E(parsableByteArray.m73855a()));
    }

    @Override // com.google.android.exoplayer2.extractor.avi.AviChunk
    public int getType() {
        return 1852994675;
    }
}
