package androidx.media3.extractor.p008ts;

import android.util.SparseArray;
import androidx.media3.common.Format;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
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

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {

    /* JADX INFO: renamed from: a */
    private final int f45283a;

    /* JADX INFO: renamed from: b */
    private final List f45284b;

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory(int i3) {
        this(i3, ImmutableList.m80208z());
    }

    public DefaultTsPayloadReaderFactory(int i3, List list) {
        this.f45283a = i3;
        this.f45284b = list;
    }

    /* JADX INFO: renamed from: b */
    private SeiReader m38297b(TsPayloadReader.EsInfo esInfo) {
        return new SeiReader(m38299d(esInfo));
    }

    /* JADX INFO: renamed from: c */
    private UserDataReader m38298c(TsPayloadReader.EsInfo esInfo) {
        return new UserDataReader(m38299d(esInfo));
    }

    /* JADX INFO: renamed from: d */
    private List m38299d(TsPayloadReader.EsInfo esInfo) {
        String str;
        int i3;
        if (m38300e(32)) {
            return this.f45284b;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.f45570d);
        List arrayList = this.f45284b;
        while (parsableByteArray.m32854a() > 0) {
            int iM32839H = parsableByteArray.m32839H();
            int iM32858f = parsableByteArray.m32858f() + parsableByteArray.m32839H();
            if (iM32839H == 134) {
                arrayList = new ArrayList();
                int iM32839H2 = parsableByteArray.m32839H() & 31;
                for (int i4 = 0; i4 < iM32839H2; i4++) {
                    String strM32836E = parsableByteArray.m32836E(3);
                    int iM32839H3 = parsableByteArray.m32839H();
                    boolean z2 = (iM32839H3 & 128) != 0;
                    if (z2) {
                        i3 = iM32839H3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i3 = 1;
                    }
                    byte bM32839H = (byte) parsableByteArray.m32839H();
                    parsableByteArray.m32853V(1);
                    arrayList.add(new Format.Builder().m31909i0(str).m31900Z(strM32836E).m31883I(i3).m31898X(z2 ? CodecSpecificDataUtil.m32672b((bM32839H & 64) != 0) : null).m31882H());
                }
            }
            parsableByteArray.m32852U(iM32858f);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private boolean m38300e(int i3) {
        return (i3 & this.f45283a) != 0;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader.Factory
    /* JADX INFO: renamed from: a */
    public TsPayloadReader mo38301a(int i3, TsPayloadReader.EsInfo esInfo) {
        if (i3 != 2) {
            if (i3 == 3 || i3 == 4) {
                return new PesReader(new MpegAudioReader(esInfo.f45568b));
            }
            if (i3 == 21) {
                return new PesReader(new Id3Reader());
            }
            if (i3 == 27) {
                if (m38300e(4)) {
                    return null;
                }
                return new PesReader(new H264Reader(m38297b(esInfo), m38300e(1), m38300e(8)));
            }
            if (i3 == 36) {
                return new PesReader(new H265Reader(m38297b(esInfo)));
            }
            if (i3 == 89) {
                return new PesReader(new DvbSubtitleReader(esInfo.f45569c));
            }
            if (i3 != 138) {
                if (i3 == 172) {
                    return new PesReader(new Ac4Reader(esInfo.f45568b));
                }
                if (i3 == 257) {
                    return new SectionReader(new PassthroughSectionPayloadReader("application/vnd.dvb.ait"));
                }
                if (i3 == 134) {
                    if (m38300e(16)) {
                        return null;
                    }
                    return new SectionReader(new PassthroughSectionPayloadReader(MimeTypes.APPLICATION_SCTE35));
                }
                if (i3 != 135) {
                    switch (i3) {
                        case 15:
                            if (m38300e(2)) {
                                return null;
                            }
                            return new PesReader(new AdtsReader(false, esInfo.f45568b));
                        case 16:
                            return new PesReader(new H263Reader(m38298c(esInfo)));
                        case 17:
                            if (m38300e(2)) {
                                return null;
                            }
                            return new PesReader(new LatmReader(esInfo.f45568b));
                        default:
                            switch (i3) {
                                case 128:
                                    break;
                                case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                    break;
                                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                    if (!m38300e(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new PesReader(new Ac3Reader(esInfo.f45568b));
            }
            return new PesReader(new DtsReader(esInfo.f45568b));
        }
        return new PesReader(new H262Reader(m38298c(esInfo)));
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader.Factory
    public SparseArray createInitialPayloadReaders() {
        return new SparseArray();
    }
}
