package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Mp4WebvttParser implements SubtitleParser {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45160a = new ParsableByteArray();

    /* JADX INFO: renamed from: d */
    private static Cue m38168d(ParsableByteArray parsableByteArray, int i3) {
        CharSequence charSequenceM38227q = null;
        Cue.Builder builderM38225o = null;
        while (i3 > 0) {
            Assertions.m32641b(i3 >= 8, "Incomplete vtt cue box header found.");
            int iM32867q = parsableByteArray.m32867q();
            int iM32867q2 = parsableByteArray.m32867q();
            int i4 = iM32867q - 8;
            String strM32931E = Util.m32931E(parsableByteArray.m32857e(), parsableByteArray.m32858f(), i4);
            parsableByteArray.m32853V(i4);
            i3 = (i3 - 8) - i4;
            if (iM32867q2 == 1937011815) {
                builderM38225o = WebvttCueParser.m38225o(strM32931E);
            } else if (iM32867q2 == 1885436268) {
                charSequenceM38227q = WebvttCueParser.m38227q(null, strM32931E.trim(), Collections.emptyList());
            }
        }
        if (charSequenceM38227q == null) {
            charSequenceM38227q = "";
        }
        return builderM38225o != null ? builderM38225o.m32631o(charSequenceM38227q).m32617a() : WebvttCueParser.m38222l(charSequenceM38227q);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        this.f45160a.m32850S(bArr, i4 + i3);
        this.f45160a.m32852U(i3);
        ArrayList arrayList = new ArrayList();
        while (this.f45160a.m32854a() > 0) {
            Assertions.m32641b(this.f45160a.m32854a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM32867q = this.f45160a.m32867q();
            if (this.f45160a.m32867q() == 1987343459) {
                arrayList.add(m38168d(this.f45160a, iM32867q - 8));
            } else {
                this.f45160a.m32853V(iM32867q - 8);
            }
        }
        consumer.accept(new CuesWithTiming(arrayList, C16907C.TIME_UNSET, C16907C.TIME_UNSET));
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo37917b(byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        AbstractC3139d.m38022a(this, bArr, outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: c */
    public /* synthetic */ Subtitle mo37918c(byte[] bArr, int i3, int i4) {
        return AbstractC3139d.m38023b(this, bArr, i3, i4);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        AbstractC3139d.m38024c(this);
    }
}
