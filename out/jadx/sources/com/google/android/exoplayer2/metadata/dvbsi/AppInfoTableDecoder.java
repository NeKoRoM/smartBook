package com.google.android.exoplayer2.metadata.dvbsi;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
    /* JADX INFO: renamed from: c */
    private static Metadata m70290c(ParsableBitArray parsableBitArray) {
        parsableBitArray.m73827r(12);
        int iM73813d = (parsableBitArray.m73813d() + parsableBitArray.m73817h(12)) - 4;
        parsableBitArray.m73827r(44);
        parsableBitArray.m73828s(parsableBitArray.m73817h(12));
        parsableBitArray.m73827r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM73821l = null;
            if (parsableBitArray.m73813d() >= iM73813d) {
                break;
            }
            parsableBitArray.m73827r(48);
            int iM73817h = parsableBitArray.m73817h(8);
            parsableBitArray.m73827r(4);
            int iM73813d2 = parsableBitArray.m73813d() + parsableBitArray.m73817h(12);
            String strM73821l2 = null;
            while (parsableBitArray.m73813d() < iM73813d2) {
                int iM73817h2 = parsableBitArray.m73817h(8);
                int iM73817h3 = parsableBitArray.m73817h(8);
                int iM73813d3 = parsableBitArray.m73813d() + iM73817h3;
                if (iM73817h2 == 2) {
                    int iM73817h4 = parsableBitArray.m73817h(16);
                    parsableBitArray.m73827r(8);
                    if (iM73817h4 == 3) {
                        while (parsableBitArray.m73813d() < iM73813d3) {
                            strM73821l = parsableBitArray.m73821l(parsableBitArray.m73817h(8), Charsets.f85966a);
                            int iM73817h5 = parsableBitArray.m73817h(8);
                            for (int i3 = 0; i3 < iM73817h5; i3++) {
                                parsableBitArray.m73828s(parsableBitArray.m73817h(8));
                            }
                        }
                    }
                } else if (iM73817h2 == 21) {
                    strM73821l2 = parsableBitArray.m73821l(iM73817h3, Charsets.f85966a);
                }
                parsableBitArray.m73825p(iM73813d3 * 8);
            }
            parsableBitArray.m73825p(iM73813d2 * 8);
            if (strM73821l != null && strM73821l2 != null) {
                arrayList.add(new AppInfoTable(iM73817h, strM73821l + strM73821l2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // com.google.android.exoplayer2.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo70284b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m70290c(new ParsableBitArray(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
