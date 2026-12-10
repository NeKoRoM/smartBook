package com.google.android.exoplayer2.extractor.p197ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {

    /* JADX INFO: renamed from: a */
    private final int f75984a;

    /* JADX INFO: renamed from: b */
    private final List f75985b;

    /* JADX INFO: loaded from: classes13.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory(int i3) {
        this(i3, ImmutableList.m80208z());
    }

    public DefaultTsPayloadReaderFactory(int i3, List list) {
        this.f75984a = i3;
        this.f75985b = list;
    }

    /* JADX INFO: renamed from: b */
    private SeiReader m69861b(TsPayloadReader.EsInfo esInfo) {
        return new SeiReader(m69863d(esInfo));
    }

    /* JADX INFO: renamed from: c */
    private UserDataReader m69862c(TsPayloadReader.EsInfo esInfo) {
        return new UserDataReader(m69863d(esInfo));
    }

    /* JADX INFO: renamed from: d */
    private List m69863d(TsPayloadReader.EsInfo esInfo) {
        String str;
        int i3;
        if (m69864e(32)) {
            return this.f75985b;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.f76270d);
        List arrayList = this.f75985b;
        while (parsableByteArray.m73855a() > 0) {
            int iM73840H = parsableByteArray.m73840H();
            int iM73859f = parsableByteArray.m73859f() + parsableByteArray.m73840H();
            if (iM73840H == 134) {
                arrayList = new ArrayList();
                int iM73840H2 = parsableByteArray.m73840H() & 31;
                for (int i4 = 0; i4 < iM73840H2; i4++) {
                    String strM73837E = parsableByteArray.m73837E(3);
                    int iM73840H3 = parsableByteArray.m73840H();
                    boolean z2 = (iM73840H3 & 128) != 0;
                    if (z2) {
                        i3 = iM73840H3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i3 = 1;
                    }
                    byte bM73840H = (byte) parsableByteArray.m73840H();
                    parsableByteArray.m73854V(1);
                    arrayList.add(new Format.Builder().m67634g0(str).m67625X(strM73837E).m67609H(i3).m67623V(z2 ? CodecSpecificDataUtil.m73614b((bM73840H & 64) != 0) : null).m67608G());
                }
            }
            parsableByteArray.m73853U(iM73859f);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private boolean m69864e(int i3) {
        return (i3 & this.f75984a) != 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory
    /* JADX INFO: renamed from: a */
    public TsPayloadReader mo69865a(int i3, TsPayloadReader.EsInfo esInfo) {
        if (i3 != 2) {
            if (i3 == 3 || i3 == 4) {
                return new PesReader(new MpegAudioReader(esInfo.f76268b));
            }
            if (i3 == 21) {
                return new PesReader(new Id3Reader());
            }
            if (i3 == 27) {
                if (m69864e(4)) {
                    return null;
                }
                return new PesReader(new H264Reader(m69861b(esInfo), m69864e(1), m69864e(8)));
            }
            if (i3 == 36) {
                return new PesReader(new H265Reader(m69861b(esInfo)));
            }
            if (i3 == 89) {
                return new PesReader(new DvbSubtitleReader(esInfo.f76269c));
            }
            if (i3 != 138) {
                if (i3 == 172) {
                    return new PesReader(new Ac4Reader(esInfo.f76268b));
                }
                if (i3 == 257) {
                    return new SectionReader(new PassthroughSectionPayloadReader("application/vnd.dvb.ait"));
                }
                if (i3 == 134) {
                    if (m69864e(16)) {
                        return null;
                    }
                    return new SectionReader(new PassthroughSectionPayloadReader(MimeTypes.APPLICATION_SCTE35));
                }
                if (i3 != 135) {
                    switch (i3) {
                        case 15:
                            if (m69864e(2)) {
                                return null;
                            }
                            return new PesReader(new AdtsReader(false, esInfo.f76268b));
                        case 16:
                            return new PesReader(new H263Reader(m69862c(esInfo)));
                        case 17:
                            if (m69864e(2)) {
                                return null;
                            }
                            return new PesReader(new LatmReader(esInfo.f76268b));
                        default:
                            switch (i3) {
                                case 128:
                                    break;
                                case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                    break;
                                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                    if (!m69864e(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new PesReader(new Ac3Reader(esInfo.f76268b));
            }
            return new PesReader(new DtsReader(esInfo.f76268b));
        }
        return new PesReader(new H262Reader(m69862c(esInfo)));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory
    public SparseArray createInitialPayloadReaders() {
        return new SparseArray();
    }
}
