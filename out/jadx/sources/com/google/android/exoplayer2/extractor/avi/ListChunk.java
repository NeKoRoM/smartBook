package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class ListChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final ImmutableList f75417a;

    /* JADX INFO: renamed from: b */
    private final int f75418b;

    private ListChunk(int i3, ImmutableList immutableList) {
        this.f75418b = i3;
        this.f75417a = immutableList;
    }

    /* JADX INFO: renamed from: a */
    private static AviChunk m69448a(int i3, int i4, ParsableByteArray parsableByteArray) {
        switch (i3) {
            case 1718776947:
                return StreamFormatChunk.m69454d(i4, parsableByteArray);
            case 1751742049:
                return AviMainHeaderChunk.m69428b(parsableByteArray);
            case 1752331379:
                return AviStreamHeaderChunk.m69430c(parsableByteArray);
            case 1852994675:
                return StreamNameChunk.m69456a(parsableByteArray);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ListChunk m69449c(int i3, ParsableByteArray parsableByteArray) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int iM73860g = parsableByteArray.m73860g();
        int iM69432b = -2;
        while (parsableByteArray.m73855a() > 8) {
            int iM73872u = parsableByteArray.m73872u();
            int iM73859f = parsableByteArray.m73859f() + parsableByteArray.m73872u();
            parsableByteArray.m73852T(iM73859f);
            AviChunk aviChunkM69449c = iM73872u == 1414744396 ? m69449c(parsableByteArray.m73872u(), parsableByteArray) : m69448a(iM73872u, iM69432b, parsableByteArray);
            if (aviChunkM69449c != null) {
                if (aviChunkM69449c.getType() == 1752331379) {
                    iM69432b = ((AviStreamHeaderChunk) aviChunkM69449c).m69432b();
                }
                builder.mo80186a(aviChunkM69449c);
            }
            parsableByteArray.m73853U(iM73859f);
            parsableByteArray.m73852T(iM73860g);
        }
        return new ListChunk(i3, builder.m80218m());
    }

    /* JADX INFO: renamed from: b */
    public AviChunk m69450b(Class cls) {
        UnmodifiableIterator it = this.f75417a.iterator();
        while (it.hasNext()) {
            AviChunk aviChunk = (AviChunk) it.next();
            if (aviChunk.getClass() == cls) {
                return aviChunk;
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.extractor.avi.AviChunk
    public int getType() {
        return this.f75418b;
    }
}
