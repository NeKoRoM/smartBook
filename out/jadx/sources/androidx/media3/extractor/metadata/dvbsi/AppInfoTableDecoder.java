package androidx.media3.extractor.metadata.dvbsi;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
    /* JADX INFO: renamed from: c */
    private static Metadata m37470c(ParsableBitArray parsableBitArray) {
        parsableBitArray.m32826r(12);
        int iM32812d = (parsableBitArray.m32812d() + parsableBitArray.m32816h(12)) - 4;
        parsableBitArray.m32826r(44);
        parsableBitArray.m32827s(parsableBitArray.m32816h(12));
        parsableBitArray.m32826r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM32820l = null;
            if (parsableBitArray.m32812d() >= iM32812d) {
                break;
            }
            parsableBitArray.m32826r(48);
            int iM32816h = parsableBitArray.m32816h(8);
            parsableBitArray.m32826r(4);
            int iM32812d2 = parsableBitArray.m32812d() + parsableBitArray.m32816h(12);
            String strM32820l2 = null;
            while (parsableBitArray.m32812d() < iM32812d2) {
                int iM32816h2 = parsableBitArray.m32816h(8);
                int iM32816h3 = parsableBitArray.m32816h(8);
                int iM32812d3 = parsableBitArray.m32812d() + iM32816h3;
                if (iM32816h2 == 2) {
                    int iM32816h4 = parsableBitArray.m32816h(16);
                    parsableBitArray.m32826r(8);
                    if (iM32816h4 == 3) {
                        while (parsableBitArray.m32812d() < iM32812d3) {
                            strM32820l = parsableBitArray.m32820l(parsableBitArray.m32816h(8), Charsets.f85966a);
                            int iM32816h5 = parsableBitArray.m32816h(8);
                            for (int i3 = 0; i3 < iM32816h5; i3++) {
                                parsableBitArray.m32827s(parsableBitArray.m32816h(8));
                            }
                        }
                    }
                } else if (iM32816h2 == 21) {
                    strM32820l2 = parsableBitArray.m32820l(iM32816h3, Charsets.f85966a);
                }
                parsableBitArray.m32824p(iM32812d3 * 8);
            }
            parsableBitArray.m32824p(iM32812d2 * 8);
            if (strM32820l != null && strM32820l2 != null) {
                arrayList.add(new AppInfoTable(iM32816h, strM32820l + strM32820l2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: b */
    protected Metadata mo37467b(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m37470c(new ParsableBitArray(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
