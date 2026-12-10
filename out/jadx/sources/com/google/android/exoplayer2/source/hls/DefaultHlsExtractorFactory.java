package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.p197ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.p197ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.p197ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.p197ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.p197ts.TsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {

    /* JADX INFO: renamed from: d */
    private static final int[] f77790d = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: b */
    private final int f77791b;

    /* JADX INFO: renamed from: c */
    private final boolean f77792c;

    public DefaultHlsExtractorFactory() {
        this(0, true);
    }

    public DefaultHlsExtractorFactory(int i3, boolean z2) {
        this.f77791b = i3;
        this.f77792c = z2;
    }

    /* JADX INFO: renamed from: b */
    private static void m71507b(int i3, List list) {
        if (Ints.m81715i(f77790d, i3) == -1 || list.contains(Integer.valueOf(i3))) {
            return;
        }
        list.add(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: d */
    private Extractor m71508d(int i3, Format format, List list, TimestampAdjuster timestampAdjuster) {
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
            return m71509e(timestampAdjuster, format, list);
        }
        if (i3 == 11) {
            return m71510f(this.f77791b, this.f77792c, format, list, timestampAdjuster);
        }
        if (i3 != 13) {
            return null;
        }
        return new WebvttExtractor(format.f73588d, timestampAdjuster);
    }

    /* JADX INFO: renamed from: e */
    private static FragmentedMp4Extractor m71509e(TimestampAdjuster timestampAdjuster, Format format, List list) {
        int i3 = m71511g(format) ? 4 : 0;
        if (list == null) {
            list = Collections.emptyList();
        }
        return new FragmentedMp4Extractor(i3, timestampAdjuster, null, list);
    }

    /* JADX INFO: renamed from: f */
    private static TsExtractor m71510f(int i3, boolean z2, Format format, List list, TimestampAdjuster timestampAdjuster) {
        int i4 = i3 | 16;
        if (list != null) {
            i4 = i3 | 48;
        } else {
            list = z2 ? Collections.singletonList(new Format.Builder().m67634g0(MimeTypes.APPLICATION_CEA608).m67608G()) : Collections.emptyList();
        }
        String str = format.f73594k;
        if (!TextUtils.isEmpty(str)) {
            if (!com.google.android.exoplayer2.util.MimeTypes.m73765b(str, MimeTypes.AUDIO_AAC)) {
                i4 |= 2;
            }
            if (!com.google.android.exoplayer2.util.MimeTypes.m73765b(str, "video/avc")) {
                i4 |= 4;
            }
        }
        return new TsExtractor(2, timestampAdjuster, new DefaultTsPayloadReaderFactory(i4, list));
    }

    /* JADX INFO: renamed from: g */
    private static boolean m71511g(Format format) {
        Metadata metadata = format.f73595l;
        if (metadata == null) {
            return false;
        }
        for (int i3 = 0; i3 < metadata.m70272e(); i3++) {
            Metadata.Entry entryM70271d = metadata.m70271d(i3);
            if (entryM70271d instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) entryM70271d).f77985d.isEmpty();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m71512h(Extractor extractor, ExtractorInput extractorInput) {
        try {
            return extractor.mo69336d(extractorInput);
        } catch (EOFException unused) {
            return false;
        } finally {
            extractorInput.resetPeekPosition();
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BundledHlsMediaChunkExtractor mo71513a(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
        int iM73674a = FileTypes.m73674a(format.f73597n);
        int iM73675b = FileTypes.m73675b(map);
        int iM73676c = FileTypes.m73676c(uri);
        int[] iArr = f77790d;
        ArrayList arrayList = new ArrayList(iArr.length);
        m71507b(iM73674a, arrayList);
        m71507b(iM73675b, arrayList);
        m71507b(iM73676c, arrayList);
        for (int i3 : iArr) {
            m71507b(i3, arrayList);
        }
        extractorInput.resetPeekPosition();
        Extractor extractor = null;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            int iIntValue = ((Integer) arrayList.get(i4)).intValue();
            Extractor extractor2 = (Extractor) Assertions.m73586e(m71508d(iIntValue, format, list, timestampAdjuster));
            if (m71512h(extractor2, extractorInput)) {
                return new BundledHlsMediaChunkExtractor(extractor2, format, timestampAdjuster);
            }
            if (extractor == null && (iIntValue == iM73674a || iIntValue == iM73675b || iIntValue == iM73676c || iIntValue == 11)) {
                extractor = extractor2;
            }
        }
        return new BundledHlsMediaChunkExtractor((Extractor) Assertions.m73586e(extractor), format, timestampAdjuster);
    }
}
