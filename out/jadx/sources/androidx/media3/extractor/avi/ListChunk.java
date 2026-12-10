package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;

/* JADX INFO: loaded from: classes7.dex */
final class ListChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final ImmutableList f44195a;

    /* JADX INFO: renamed from: b */
    private final int f44196b;

    private ListChunk(int i3, ImmutableList immutableList) {
        this.f44196b = i3;
        this.f44195a = immutableList;
    }

    /* JADX INFO: renamed from: a */
    private static AviChunk m37397a(int i3, int i4, ParsableByteArray parsableByteArray) {
        switch (i3) {
            case 1718776947:
                return StreamFormatChunk.m37403d(i4, parsableByteArray);
            case 1751742049:
                return AviMainHeaderChunk.m37377b(parsableByteArray);
            case 1752331379:
                return AviStreamHeaderChunk.m37379c(parsableByteArray);
            case 1852994675:
                return StreamNameChunk.m37405a(parsableByteArray);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ListChunk m37398c(int i3, ParsableByteArray parsableByteArray) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int iM32859g = parsableByteArray.m32859g();
        int iM37381b = -2;
        while (parsableByteArray.m32854a() > 8) {
            int iM32871u = parsableByteArray.m32871u();
            int iM32858f = parsableByteArray.m32858f() + parsableByteArray.m32871u();
            parsableByteArray.m32851T(iM32858f);
            AviChunk aviChunkM37398c = iM32871u == 1414744396 ? m37398c(parsableByteArray.m32871u(), parsableByteArray) : m37397a(iM32871u, iM37381b, parsableByteArray);
            if (aviChunkM37398c != null) {
                if (aviChunkM37398c.getType() == 1752331379) {
                    iM37381b = ((AviStreamHeaderChunk) aviChunkM37398c).m37381b();
                }
                builder.mo80186a(aviChunkM37398c);
            }
            parsableByteArray.m32852U(iM32858f);
            parsableByteArray.m32851T(iM32859g);
        }
        return new ListChunk(i3, builder.m80218m());
    }

    /* JADX INFO: renamed from: b */
    public AviChunk m37399b(Class cls) {
        UnmodifiableIterator it = this.f44195a.iterator();
        while (it.hasNext()) {
            AviChunk aviChunk = (AviChunk) it.next();
            if (aviChunk.getClass() == cls) {
                return aviChunk;
            }
        }
        return null;
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return this.f44196b;
    }
}
