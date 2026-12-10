package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes14.dex */
final class StreamNameChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final String f44198a;

    private StreamNameChunk(String str) {
        this.f44198a = str;
    }

    /* JADX INFO: renamed from: a */
    public static StreamNameChunk m37405a(ParsableByteArray parsableByteArray) {
        return new StreamNameChunk(parsableByteArray.m32836E(parsableByteArray.m32854a()));
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1852994675;
    }
}
