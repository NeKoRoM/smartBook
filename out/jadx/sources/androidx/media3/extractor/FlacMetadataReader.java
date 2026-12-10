package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class FlacMetadataReader {

    /* JADX INFO: loaded from: classes14.dex */
    public static final class FlacStreamMetadataHolder {

        /* JADX INFO: renamed from: a */
        public FlacStreamMetadata f44032a;

        public FlacStreamMetadataHolder(FlacStreamMetadata flacStreamMetadata) {
            this.f44032a = flacStreamMetadata;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37270a(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, 4);
        return parsableByteArray.m32841J() == 1716281667;
    }

    /* JADX INFO: renamed from: b */
    public static int m37271b(ExtractorInput extractorInput) throws ParserException {
        extractorInput.resetPeekPosition();
        ParsableByteArray parsableByteArray = new ParsableByteArray(2);
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, 2);
        int iM32845N = parsableByteArray.m32845N();
        if ((iM32845N >> 2) == 16382) {
            extractorInput.resetPeekPosition();
            return iM32845N;
        }
        extractorInput.resetPeekPosition();
        throw ParserException.m32133a("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: c */
    public static Metadata m37272c(ExtractorInput extractorInput, boolean z2) {
        Metadata metadataM37296a = new Id3Peeker().m37296a(extractorInput, z2 ? null : Id3Decoder.f44335b);
        if (metadataM37296a == null || metadataM37296a.m32107e() == 0) {
            return null;
        }
        return metadataM37296a;
    }

    /* JADX INFO: renamed from: d */
    public static Metadata m37273d(ExtractorInput extractorInput, boolean z2) {
        extractorInput.resetPeekPosition();
        long peekPosition = extractorInput.getPeekPosition();
        Metadata metadataM37272c = m37272c(extractorInput, z2);
        extractorInput.skipFully((int) (extractorInput.getPeekPosition() - peekPosition));
        return metadataM37272c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m37274e(ExtractorInput extractorInput, FlacStreamMetadataHolder flacStreamMetadataHolder) {
        extractorInput.resetPeekPosition();
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[4]);
        extractorInput.peekFully(parsableBitArray.f39910a, 0, 4);
        boolean zM32815g = parsableBitArray.m32815g();
        int iM32816h = parsableBitArray.m32816h(7);
        int iM32816h2 = parsableBitArray.m32816h(24) + 4;
        if (iM32816h == 0) {
            flacStreamMetadataHolder.f44032a = m37277h(extractorInput);
        } else {
            FlacStreamMetadata flacStreamMetadata = flacStreamMetadataHolder.f44032a;
            if (flacStreamMetadata == null) {
                throw new IllegalArgumentException();
            }
            if (iM32816h == 3) {
                flacStreamMetadataHolder.f44032a = flacStreamMetadata.m37284b(m37276g(extractorInput, iM32816h2));
            } else if (iM32816h == 4) {
                flacStreamMetadataHolder.f44032a = flacStreamMetadata.m37285c(m37279j(extractorInput, iM32816h2));
            } else if (iM32816h == 6) {
                ParsableByteArray parsableByteArray = new ParsableByteArray(iM32816h2);
                extractorInput.readFully(parsableByteArray.m32857e(), 0, iM32816h2);
                parsableByteArray.m32853V(4);
                flacStreamMetadataHolder.f44032a = flacStreamMetadata.m37283a(ImmutableList.m80194A(PictureFrame.m37476a(parsableByteArray)));
            } else {
                extractorInput.skipFully(iM32816h2);
            }
        }
        return zM32815g;
    }

    /* JADX INFO: renamed from: f */
    public static FlacStreamMetadata.SeekTable m37275f(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32853V(1);
        int iM32842K = parsableByteArray.m32842K();
        long jM32858f = ((long) parsableByteArray.m32858f()) + ((long) iM32842K);
        int i3 = iM32842K / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            long jM32832A = parsableByteArray.m32832A();
            if (jM32832A == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                break;
            }
            jArrCopyOf[i4] = jM32832A;
            jArrCopyOf2[i4] = parsableByteArray.m32832A();
            parsableByteArray.m32853V(2);
        }
        parsableByteArray.m32853V((int) (jM32858f - ((long) parsableByteArray.m32858f())));
        return new FlacStreamMetadata.SeekTable(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: g */
    private static FlacStreamMetadata.SeekTable m37276g(ExtractorInput extractorInput, int i3) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        extractorInput.readFully(parsableByteArray.m32857e(), 0, i3);
        return m37275f(parsableByteArray);
    }

    /* JADX INFO: renamed from: h */
    private static FlacStreamMetadata m37277h(ExtractorInput extractorInput) {
        byte[] bArr = new byte[38];
        extractorInput.readFully(bArr, 0, 38);
        return new FlacStreamMetadata(bArr, 4);
    }

    /* JADX INFO: renamed from: i */
    public static void m37278i(ExtractorInput extractorInput) throws ParserException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.readFully(parsableByteArray.m32857e(), 0, 4);
        if (parsableByteArray.m32841J() != 1716281667) {
            throw ParserException.m32133a("Failed to read FLAC stream marker.", null);
        }
    }

    /* JADX INFO: renamed from: j */
    private static List m37279j(ExtractorInput extractorInput, int i3) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        extractorInput.readFully(parsableByteArray.m32857e(), 0, i3);
        parsableByteArray.m32853V(4);
        return Arrays.asList(VorbisUtil.m37343k(parsableByteArray, false, false).f44117b);
    }
}
