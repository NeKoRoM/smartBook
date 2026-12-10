package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.FileTypes;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.p008ts.Ac3Extractor;
import androidx.media3.extractor.p008ts.Ac4Extractor;
import androidx.media3.extractor.p008ts.AdtsExtractor;
import androidx.media3.extractor.p008ts.DefaultTsPayloadReaderFactory;
import androidx.media3.extractor.p008ts.TsExtractor;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* JADX INFO: renamed from: d */
    private static final int[] f41692d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b */
    private final int f41693b;

    /* JADX INFO: renamed from: c */
    private final boolean f41694c;

    public DefaultHlsExtractorFactory() {
        this(0, true);
    }

    public DefaultHlsExtractorFactory(int i3, boolean z2) {
        this.f41693b = i3;
        this.f41694c = z2;
    }

    /* JADX INFO: renamed from: b */
    private static void m35059b(int i3, List list) {
        if (Ints.m81715i(f41692d, i3) == -1 || list.contains(Integer.valueOf(i3))) {
            return;
        }
        list.add(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: d */
    private Extractor m35060d(int i3, Format format, List list, TimestampAdjuster timestampAdjuster) {
        if (i3 == 0) {
            return new Ac3Extractor();
        }
        if (i3 == 1) {
            return new Ac4Extractor();
        }
        if (i3 == 2) {
            return new AdtsExtractor();
        }
        if (i3 == 7) {
            return new Mp3Extractor(0, 0L);
        }
        if (i3 == 8) {
            return m35061e(timestampAdjuster, format, list);
        }
        if (i3 == 11) {
            return m35062f(this.f41693b, this.f41694c, format, list, timestampAdjuster);
        }
        if (i3 != 13) {
            return null;
        }
        return new WebvttExtractor(format.f38938d, timestampAdjuster);
    }

    /* JADX INFO: renamed from: e */
    private static FragmentedMp4Extractor m35061e(TimestampAdjuster timestampAdjuster, Format format, List list) {
        int i3 = m35063g(format) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new FragmentedMp4Extractor(i3, timestampAdjuster, null, list);
    }

    /* JADX INFO: renamed from: f */
    private static TsExtractor m35062f(int i3, boolean z2, Format format, List list, TimestampAdjuster timestampAdjuster) {
        int i4 = i3 | 16;
        if (list != null) {
            i4 = i3 | 48;
        } else {
            list = z2 ? Collections.singletonList(new Format.Builder().m31909i0(MimeTypes.APPLICATION_CEA608).m31882H()) : Collections.emptyList();
        }
        String str = format.f38944k;
        if (!TextUtils.isEmpty(str)) {
            if (!androidx.media3.common.MimeTypes.m32114b(str, MimeTypes.AUDIO_AAC)) {
                i4 |= 2;
            }
            if (!androidx.media3.common.MimeTypes.m32114b(str, "video/avc")) {
                i4 |= 4;
            }
        }
        return new TsExtractor(2, timestampAdjuster, new DefaultTsPayloadReaderFactory(i4, list));
    }

    /* JADX INFO: renamed from: g */
    private static boolean m35063g(Format format) {
        Metadata metadata = format.f38945l;
        if (metadata == null) {
            return false;
        }
        for (int i3 = 0; i3 < metadata.m32107e(); i3++) {
            Metadata.Entry entryM32106d = metadata.m32106d(i3);
            if (entryM32106d instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) entryM32106d).f41887d.isEmpty();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m35064h(Extractor extractor, ExtractorInput extractorInput) {
        try {
            return extractor.mo35244d(extractorInput);
        } catch (EOFException unused) {
            return false;
        } finally {
            extractorInput.resetPeekPosition();
        }
    }

    @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BundledHlsMediaChunkExtractor mo35065a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
        int iM31827a = FileTypes.m31827a(format.f38947n);
        int iM31828b = FileTypes.m31828b(map);
        int iM31829c = FileTypes.m31829c(uri);
        int[] iArr = f41692d;
        ArrayList arrayList = new ArrayList(iArr.length);
        m35059b(iM31827a, arrayList);
        m35059b(iM31828b, arrayList);
        m35059b(iM31829c, arrayList);
        for (int i3 : iArr) {
            m35059b(i3, arrayList);
        }
        extractorInput.resetPeekPosition();
        Extractor extractor = null;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int iIntValue = ((Integer) arrayList.get(i4)).intValue();
            Extractor extractor2 = (Extractor) Assertions.m32644e(m35060d(iIntValue, format, list, timestampAdjuster));
            if (m35064h(extractor2, extractorInput)) {
                return new BundledHlsMediaChunkExtractor(extractor2, format, timestampAdjuster);
            }
            if (extractor == null && (iIntValue == iM31827a || iIntValue == iM31828b || iIntValue == iM31829c || iIntValue == 11)) {
                extractor = extractor2;
            }
        }
        return new BundledHlsMediaChunkExtractor((Extractor) Assertions.m32644e(extractor), format, timestampAdjuster);
    }
}
