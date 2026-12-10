package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class FlacMetadataReader {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class FlacStreamMetadataHolder {

        /* JADX INFO: renamed from: a */
        public FlacStreamMetadata f75289a;

        public FlacStreamMetadataHolder(FlacStreamMetadata flacStreamMetadata) {
            this.f75289a = flacStreamMetadata;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m69353a(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.peekFully(parsableByteArray.m73858e(), 0, 4);
        return parsableByteArray.m73842J() == 1716281667;
    }

    /* JADX INFO: renamed from: b */
    public static int m69354b(ExtractorInput extractorInput) throws ParserException {
        extractorInput.resetPeekPosition();
        ParsableByteArray parsableByteArray = new ParsableByteArray(2);
        extractorInput.peekFully(parsableByteArray.m73858e(), 0, 2);
        int iM73846N = parsableByteArray.m73846N();
        if ((iM73846N >> 2) == 16382) {
            extractorInput.resetPeekPosition();
            return iM73846N;
        }
        extractorInput.resetPeekPosition();
        throw ParserException.m67974a("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: c */
    public static Metadata m69355c(ExtractorInput extractorInput, boolean z2) {
        Metadata metadataM69378a = new Id3Peeker().m69378a(extractorInput, z2 ? null : Id3Decoder.f76615b);
        if (metadataM69378a == null || metadataM69378a.m70272e() == 0) {
            return null;
        }
        return metadataM69378a;
    }

    /* JADX INFO: renamed from: d */
    public static Metadata m69356d(ExtractorInput extractorInput, boolean z2) {
        extractorInput.resetPeekPosition();
        long peekPosition = extractorInput.getPeekPosition();
        Metadata metadataM69355c = m69355c(extractorInput, z2);
        extractorInput.skipFully((int) (extractorInput.getPeekPosition() - peekPosition));
        return metadataM69355c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m69357e(ExtractorInput extractorInput, FlacStreamMetadataHolder flacStreamMetadataHolder) {
        extractorInput.resetPeekPosition();
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[4]);
        extractorInput.peekFully(parsableBitArray.f80562a, 0, 4);
        boolean zM73816g = parsableBitArray.m73816g();
        int iM73817h = parsableBitArray.m73817h(7);
        int iM73817h2 = parsableBitArray.m73817h(24) + 4;
        if (iM73817h == 0) {
            flacStreamMetadataHolder.f75289a = m69360h(extractorInput);
        } else {
            FlacStreamMetadata flacStreamMetadata = flacStreamMetadataHolder.f75289a;
            if (flacStreamMetadata == null) {
                throw new IllegalArgumentException();
            }
            if (iM73817h == 3) {
                flacStreamMetadataHolder.f75289a = flacStreamMetadata.m69367b(m69358f(extractorInput, iM73817h2));
            } else if (iM73817h == 4) {
                flacStreamMetadataHolder.f75289a = flacStreamMetadata.m69368c(m69362j(extractorInput, iM73817h2));
            } else if (iM73817h == 6) {
                ParsableByteArray parsableByteArray = new ParsableByteArray(iM73817h2);
                extractorInput.readFully(parsableByteArray.m73858e(), 0, iM73817h2);
                parsableByteArray.m73854V(4);
                flacStreamMetadataHolder.f75289a = flacStreamMetadata.m69366a(ImmutableList.m80194A(PictureFrame.m70296a(parsableByteArray)));
            } else {
                extractorInput.skipFully(iM73817h2);
            }
        }
        return zM73816g;
    }

    /* JADX INFO: renamed from: f */
    private static FlacStreamMetadata.SeekTable m69358f(ExtractorInput extractorInput, int i3) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        extractorInput.readFully(parsableByteArray.m73858e(), 0, i3);
        return m69359g(parsableByteArray);
    }

    /* JADX INFO: renamed from: g */
    public static FlacStreamMetadata.SeekTable m69359g(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73854V(1);
        int iM73843K = parsableByteArray.m73843K();
        long jM73859f = ((long) parsableByteArray.m73859f()) + ((long) iM73843K);
        int i3 = iM73843K / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            long jM73833A = parsableByteArray.m73833A();
            if (jM73833A == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                break;
            }
            jArrCopyOf[i4] = jM73833A;
            jArrCopyOf2[i4] = parsableByteArray.m73833A();
            parsableByteArray.m73854V(2);
        }
        parsableByteArray.m73854V((int) (jM73859f - ((long) parsableByteArray.m73859f())));
        return new FlacStreamMetadata.SeekTable(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: h */
    private static FlacStreamMetadata m69360h(ExtractorInput extractorInput) {
        byte[] bArr = new byte[38];
        extractorInput.readFully(bArr, 0, 38);
        return new FlacStreamMetadata(bArr, 4);
    }

    /* JADX INFO: renamed from: i */
    public static void m69361i(ExtractorInput extractorInput) throws ParserException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.readFully(parsableByteArray.m73858e(), 0, 4);
        if (parsableByteArray.m73842J() != 1716281667) {
            throw ParserException.m67974a("Failed to read FLAC stream marker.", null);
        }
    }

    /* JADX INFO: renamed from: j */
    private static List m69362j(ExtractorInput extractorInput, int i3) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i3);
        extractorInput.readFully(parsableByteArray.m73858e(), 0, i3);
        parsableByteArray.m73854V(4);
        return Arrays.asList(VorbisUtil.m69396i(parsableByteArray, false, false).f75339b);
    }
}
