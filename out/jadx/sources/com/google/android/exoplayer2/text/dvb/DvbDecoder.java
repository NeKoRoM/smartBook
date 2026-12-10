package com.google.android.exoplayer2.text.dvb;

import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class DvbDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: o */
    private final DvbParser f78947o;

    public DvbDecoder(List list) {
        super("DvbDecoder");
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) list.get(0));
        this.f78947o = new DvbParser(parsableByteArray.m73846N(), parsableByteArray.m73846N());
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) {
        if (z2) {
            this.f78947o.m72374r();
        }
        return new DvbSubtitle(this.f78947o.m72373b(bArr, i3));
    }
}
