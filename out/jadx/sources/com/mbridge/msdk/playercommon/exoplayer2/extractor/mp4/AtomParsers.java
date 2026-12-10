package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 3;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_vide = Util.getIntegerCodeForString("vide");
    private static final int TYPE_soun = Util.getIntegerCodeForString("soun");
    private static final int TYPE_text = Util.getIntegerCodeForString("text");
    private static final int TYPE_sbtl = Util.getIntegerCodeForString("sbtl");
    private static final int TYPE_subt = Util.getIntegerCodeForString("subt");
    private static final int TYPE_clcp = Util.getIntegerCodeForString("clcp");
    private static final int TYPE_meta = Util.getIntegerCodeForString("meta");

    private static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z2) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z2;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public final boolean moveNext() {
            int i3 = this.index + 1;
            this.index = i3;
            if (i3 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i4 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i4;
                this.nextSamplesPerChunkChangeIndex = i4 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i3) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i3];
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public final int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public final boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public final int readNextSampleSize() {
            int i3 = this.fixedSampleSize;
            return i3 == 0 ? this.data.readUnsignedIntToInt() : i3;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public final int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public final boolean isFixedSampleSize() {
            return false;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public final int readNextSampleSize() {
            int i3 = this.fieldSize;
            if (i3 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i3 == 16) {
                return this.data.readUnsignedShort();
            }
            int i4 = this.sampleIndex;
            this.sampleIndex = i4 + 1;
            if (i4 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class TkhdData {
        private final long duration;

        /* JADX INFO: renamed from: id */
        private final int f124974id;
        private final int rotationDegrees;

        public TkhdData(int i3, long j3, int i4) {
            this.f124974id = i3;
            this.duration = j3;
            this.rotationDegrees = i4;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class UnhandledEditListException extends ParserException {
    }

    private AtomParsers() {
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j3, long j4, long j5) {
        int length = jArr.length - 1;
        return jArr[0] <= j4 && j4 < jArr[Util.constrainValue(3, 0, length)] && jArr[Util.constrainValue(jArr.length - 3, 0, length)] < j5 && j5 <= j3;
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i3, int i4) {
        int position = parsableByteArray.getPosition();
        while (position - i3 < i4) {
            parsableByteArray.setPosition(position);
            int i5 = parsableByteArray.readInt();
            Assertions.checkArgument(i5 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_esds) {
                return position;
            }
            position += i5;
        }
        return -1;
    }

    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, String str, boolean z2, DrmInitData drmInitData, StsdData stsdData, int i7) throws ParserException {
        int unsignedShort;
        int iRound;
        int unsignedIntToInt;
        String str2;
        String str3;
        String str4;
        DrmInitData drmInitData2;
        int i8;
        int i9 = i4;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i9 + 16);
        if (z2) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            int unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            iRound = unsignedFixedPoint1616;
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            iRound = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i3;
        if (iIntValue == Atom.TYPE_enca) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i9, i5);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i7] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        int i10 = Atom.TYPE_ac_3;
        String str5 = MimeTypes.AUDIO_RAW;
        if (iIntValue == i10) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == Atom.TYPE_ec_3) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == Atom.TYPE_dtsc) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == Atom.TYPE_dtsh || iIntValue == Atom.TYPE_dtsl) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == Atom.TYPE_dtse) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == Atom.TYPE_samr) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else if (iIntValue == Atom.TYPE_sawb) {
            str2 = MimeTypes.AUDIO_AMR_WB;
        } else if (iIntValue == Atom.TYPE_lpcm || iIntValue == Atom.TYPE_sowt) {
            str2 = MimeTypes.AUDIO_RAW;
        } else if (iIntValue == Atom.TYPE__mp3) {
            str2 = MimeTypes.AUDIO_MPEG;
        } else {
            str2 = iIntValue == Atom.TYPE_alac ? MimeTypes.AUDIO_ALAC : null;
        }
        String str6 = str2;
        int iIntValue2 = unsignedIntToInt;
        int iIntValue3 = iRound;
        int i11 = position;
        byte[] bArr = null;
        while (i11 - i9 < i5) {
            parsableByteArray.setPosition(i11);
            int i12 = parsableByteArray.readInt();
            Assertions.checkArgument(i12 > 0, "childAtomSize should be positive");
            int i13 = parsableByteArray.readInt();
            int i14 = Atom.TYPE_esds;
            if (i13 == i14 || (z2 && i13 == Atom.TYPE_wave)) {
                str3 = str6;
                str4 = str5;
                drmInitData2 = drmInitData3;
                int iFindEsdsPosition = i13 == i14 ? i11 : findEsdsPosition(parsableByteArray, i11, i12);
                if (iFindEsdsPosition != -1) {
                    Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                    str6 = (String) esdsFromParent.first;
                    bArr = (byte[]) esdsFromParent.second;
                    if (MimeTypes.AUDIO_AAC.equals(str6)) {
                        Pair<Integer, Integer> aacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                        iIntValue3 = ((Integer) aacAudioSpecificConfig.first).intValue();
                        iIntValue2 = ((Integer) aacAudioSpecificConfig.second).intValue();
                    }
                }
                i11 += i12;
                i9 = i4;
                drmInitData3 = drmInitData2;
                str5 = str4;
            } else {
                if (i13 == Atom.TYPE_dac3) {
                    parsableByteArray.setPosition(i11 + 8);
                    stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i6), str, drmInitData3);
                } else if (i13 == Atom.TYPE_dec3) {
                    parsableByteArray.setPosition(i11 + 8);
                    stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i6), str, drmInitData3);
                } else {
                    if (i13 == Atom.TYPE_ddts) {
                        i8 = i11;
                        str3 = str6;
                        str4 = str5;
                        drmInitData2 = drmInitData3;
                        stsdData.format = Format.createAudioSampleFormat(Integer.toString(i6), str6, null, -1, -1, iIntValue2, iIntValue3, null, drmInitData2, 0, str);
                        i12 = i12;
                    } else {
                        i8 = i11;
                        str3 = str6;
                        str4 = str5;
                        drmInitData2 = drmInitData3;
                        if (i13 == Atom.TYPE_alac) {
                            byte[] bArr2 = new byte[i12];
                            i11 = i8;
                            parsableByteArray.setPosition(i11);
                            parsableByteArray.readBytes(bArr2, 0, i12);
                            bArr = bArr2;
                        }
                    }
                    i11 = i8;
                }
                str3 = str6;
                str4 = str5;
                drmInitData2 = drmInitData3;
            }
            str6 = str3;
            i11 += i12;
            i9 = i4;
            drmInitData3 = drmInitData2;
            str5 = str4;
        }
        String str7 = str6;
        String str8 = str5;
        DrmInitData drmInitData4 = drmInitData3;
        if (stsdData.format != null || str7 == null) {
            return;
        }
        stsdData.format = Format.createAudioSampleFormat(Integer.toString(i6), str7, null, -1, -1, iIntValue2, iIntValue3, str8.equals(str7) ? 2 : -1, bArr != null ? Collections.singletonList(bArr) : null, drmInitData4, 0, str);
    }

    static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i3, int i4) {
        int i5 = i3 + 8;
        String string = null;
        Integer numValueOf = null;
        int i6 = -1;
        int i7 = 0;
        while (i5 - i3 < i4) {
            parsableByteArray.setPosition(i5);
            int i8 = parsableByteArray.readInt();
            int i9 = parsableByteArray.readInt();
            if (i9 == Atom.TYPE_frma) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i9 == Atom.TYPE_schm) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i9 == Atom.TYPE_schi) {
                i6 = i5;
                i7 = i8;
            }
            i5 += i8;
        }
        if (!C16907C.CENC_TYPE_cenc.equals(string) && !C16907C.CENC_TYPE_cbc1.equals(string) && !C16907C.CENC_TYPE_cens.equals(string) && !C16907C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        Assertions.checkArgument(numValueOf != null, "frma atom is mandatory");
        Assertions.checkArgument(i6 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i6, i7, string);
        Assertions.checkArgument(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, schiFromParent);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i3 = 0; i3 < unsignedIntToInt; i3++) {
            jArr[i3] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i3] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.setPosition(i3 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i3 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i3 = (i3 << 7) | (unsignedByte & 127);
        }
        return i3;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        int i3 = parsableByteArray.readInt();
        if (i3 == TYPE_soun) {
            return 1;
        }
        if (i3 == TYPE_vide) {
            return 2;
        }
        if (i3 == TYPE_text || i3 == TYPE_sbtl || i3 == TYPE_subt || i3 == TYPE_clcp) {
            return 3;
        }
        return i3 == TYPE_meta ? 4 : -1;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i3) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static Metadata parseMetaAtom(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i3) {
            int position = parsableByteArray.getPosition();
            int i4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_ilst) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i4);
            }
            parsableByteArray.skipBytes(i4 - 8);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.setPosition(i3 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i3, int i4) {
        int i5 = i3 + 8;
        while (i5 - i3 < i4) {
            parsableByteArray.setPosition(i5);
            int i6 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_proj) {
                return Arrays.copyOfRange(parsableByteArray.data, i5, i6 + i5);
            }
            i5 += i6;
        }
        return null;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i3, int i4) {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i3 < i4) {
            parsableByteArray.setPosition(position);
            int i5 = parsableByteArray.readInt();
            Assertions.checkArgument(i5 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_sinf && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i5)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i5;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i3, int i4, String str) {
        int i5;
        int i6;
        int i7 = i3 + 8;
        while (true) {
            byte[] bArr = null;
            if (i7 - i3 >= i4) {
                return null;
            }
            parsableByteArray.setPosition(i7);
            int i8 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_tenc) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i6 = 0;
                    i5 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i5 = unsignedByte & 15;
                    i6 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z2 = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z2 && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z2, str, unsignedByte2, bArr2, i6, i5, bArr);
            }
            i7 += i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0343  */
    /* JADX WARN: Code duplicated, block: B:137:0x0345  */
    /* JADX WARN: Code duplicated, block: B:141:0x0351  */
    /* JADX WARN: Code duplicated, block: B:143:0x035c  */
    /* JADX WARN: Code duplicated, block: B:145:0x037a  */
    /* JADX WARN: Code duplicated, block: B:146:0x037c  */
    /* JADX WARN: Code duplicated, block: B:151:0x038a  */
    /* JADX WARN: Code duplicated, block: B:152:0x038c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0390  */
    /* JADX WARN: Code duplicated, block: B:156:0x0393  */
    /* JADX WARN: Code duplicated, block: B:158:0x0396  */
    /* JADX WARN: Code duplicated, block: B:159:0x0399  */
    /* JADX WARN: Code duplicated, block: B:161:0x039d  */
    /* JADX WARN: Code duplicated, block: B:163:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:164:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03af  */
    /* JADX WARN: Code duplicated, block: B:170:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:183:0x0414  */
    /* JADX WARN: Code duplicated, block: B:190:0x0451  */
    /* JADX WARN: Code duplicated, block: B:209:0x0385 A[EDGE_INSN: B:209:0x0385->B:149:0x0385 BREAK  A[LOOP:5: B:139:0x034a->B:148:0x037f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x037f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0470 A[SYNTHETIC] */
    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z2;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        Track track2;
        String str;
        long[] jArr;
        int[] iArr;
        int i3;
        long[] jArr2;
        int[] iArr2;
        long j3;
        String str2;
        int i4;
        long[] jArr3;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7;
        long[] jArr4;
        long j4;
        long[] jArr5;
        int[] iArr3;
        boolean z5;
        boolean z6;
        long[] jArr6;
        int[] iArr4;
        int[] iArr5;
        long[] jArr7;
        int i8;
        int i9;
        long[] jArr8;
        int[] iArr6;
        long[] jArr9;
        long j5;
        long j6;
        String str3;
        int[] iArr7;
        int[] iArr8;
        int iBinarySearchCeil;
        int iBinarySearchCeil2;
        long j7;
        int iBinarySearchCeil3;
        boolean z7;
        int i10;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], C16907C.TIME_UNSET);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_co64);
            z2 = true;
        } else {
            z2 = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stsc).data;
        ParsableByteArray parsableByteArray3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stts).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = null;
        ParsableByteArray parsableByteArray5 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray6 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z2);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt3 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt4 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray6 != null) {
            parsableByteArray6.setPosition(12);
            unsignedIntToInt = parsableByteArray6.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        int unsignedIntToInt6 = -1;
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt2 = parsableByteArray5.readUnsignedIntToInt();
            if (unsignedIntToInt2 > 0) {
                unsignedIntToInt6 = parsableByteArray5.readUnsignedIntToInt() - 1;
                parsableByteArray4 = parsableByteArray5;
            }
        } else {
            parsableByteArray4 = parsableByteArray5;
            unsignedIntToInt2 = 0;
        }
        long j8 = 0;
        if (stz2SampleSizeBox.isFixedSampleSize() && MimeTypes.AUDIO_RAW.equals(track.format.sampleMimeType) && unsignedIntToInt3 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0) {
            track2 = track;
            str = TAG;
            int i11 = chunkIterator.length;
            long[] jArr10 = new long[i11];
            int[] iArr9 = new int[i11];
            while (chunkIterator.moveNext()) {
                int i12 = chunkIterator.index;
                jArr10[i12] = chunkIterator.offset;
                iArr9[i12] = chunkIterator.numSamples;
            }
            Format format = track2.format;
            FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format.pcmEncoding, format.channelCount), jArr10, iArr9, unsignedIntToInt5);
            jArr = resultsRechunk.offsets;
            iArr = resultsRechunk.sizes;
            i3 = resultsRechunk.maximumSize;
            jArr2 = resultsRechunk.timestamps;
            iArr2 = resultsRechunk.flags;
            j3 = resultsRechunk.duration;
        } else {
            long[] jArr11 = new long[sampleCount];
            int[] iArr10 = new int[sampleCount];
            int i13 = unsignedIntToInt2;
            long[] jArr12 = new long[sampleCount];
            int[] iArr11 = new int[sampleCount];
            int i14 = unsignedIntToInt5;
            long j9 = 0;
            long j10 = 0;
            int i15 = unsignedIntToInt3;
            int i16 = 0;
            int i17 = 0;
            int unsignedIntToInt7 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = i13;
            int unsignedIntToInt8 = unsignedIntToInt6;
            int i21 = unsignedIntToInt;
            int i22 = unsignedIntToInt4;
            while (i16 < sampleCount) {
                while (i19 == 0) {
                    Assertions.checkState(chunkIterator.moveNext());
                    j10 = chunkIterator.offset;
                    i19 = chunkIterator.numSamples;
                    i15 = i15;
                    i22 = i22;
                }
                int i23 = i15;
                int i24 = i22;
                if (parsableByteArray6 != null) {
                    while (unsignedIntToInt7 == 0 && i21 > 0) {
                        unsignedIntToInt7 = parsableByteArray6.readUnsignedIntToInt();
                        i18 = parsableByteArray6.readInt();
                        i21--;
                    }
                    unsignedIntToInt7--;
                }
                int i25 = i18;
                jArr11[i16] = j10;
                int nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                iArr10[i16] = nextSampleSize;
                if (nextSampleSize > i17) {
                    i17 = nextSampleSize;
                }
                jArr12[i16] = j9 + ((long) i25);
                iArr11[i16] = parsableByteArray4 == null ? 1 : 0;
                if (i16 == unsignedIntToInt8) {
                    iArr11[i16] = 1;
                    i20--;
                    if (i20 > 0) {
                        unsignedIntToInt8 = parsableByteArray4.readUnsignedIntToInt() - 1;
                    }
                }
                j9 += (long) i14;
                int unsignedIntToInt9 = i24 - 1;
                if (unsignedIntToInt9 == 0 && i23 > 0) {
                    i23--;
                    unsignedIntToInt9 = parsableByteArray3.readUnsignedIntToInt();
                    i14 = parsableByteArray3.readInt();
                }
                int i26 = unsignedIntToInt9;
                j10 += (long) iArr10[i16];
                i19--;
                i16++;
                stz2SampleSizeBox = stz2SampleSizeBox;
                jArr11 = jArr11;
                i22 = i26;
                i18 = i25;
                i15 = i23;
            }
            int i27 = i15;
            int i28 = i22;
            int i29 = i18;
            long[] jArr13 = jArr11;
            j3 = j9 + ((long) i29);
            Assertions.checkArgument(unsignedIntToInt7 == 0);
            while (i21 > 0) {
                Assertions.checkArgument(parsableByteArray6.readUnsignedIntToInt() == 0);
                parsableByteArray6.readInt();
                i21--;
            }
            if (i20 == 0 && i28 == 0) {
                i10 = i19;
                if (i10 == 0 && i27 == 0) {
                    track2 = track;
                    str = TAG;
                }
                jArr2 = jArr12;
                iArr = iArr10;
                iArr2 = iArr11;
                i3 = i17;
                jArr = jArr13;
            } else {
                i10 = i19;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            track2 = track;
            sb.append(track2.f124975id);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i20);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i28);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i10);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i27);
            String string = sb.toString();
            str = TAG;
            Log.w(str, string);
            jArr2 = jArr12;
            iArr = iArr10;
            iArr2 = iArr11;
            i3 = i17;
            jArr = jArr13;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j3, 1000000L, track2.timescale);
        if (track2.editListDurations == null || gaplessInfoHolder.hasGaplessInfo()) {
            long[] jArr14 = jArr;
            int[] iArr12 = iArr;
            int i30 = i3;
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
            return new TrackSampleTable(track, jArr14, iArr12, i30, jArr2, iArr2, jScaleLargeTimestamp);
        }
        long[] jArr15 = track2.editListDurations;
        if (jArr15.length == 1 && track2.type == 1 && jArr2.length >= 2) {
            long j11 = track2.editListMediaTimes[0];
            long jScaleLargeTimestamp2 = j11 + Util.scaleLargeTimestamp(jArr15[0], track2.timescale, track2.movieTimescale);
            str2 = str;
            if (canApplyEditWithGaplessInfo(jArr2, j3, j11, jScaleLargeTimestamp2)) {
                long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j11 - jArr2[0], track2.format.sampleRate, track2.timescale);
                i4 = i3;
                long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j3 - jScaleLargeTimestamp2, track2.format.sampleRate, track2.timescale);
                if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                    return new TrackSampleTable(track, jArr, iArr, i4, jArr2, iArr2, jScaleLargeTimestamp);
                }
            }
            jArr3 = track2.editListDurations;
            if (jArr3.length != 1 && jArr3[0] == 0) {
                long j12 = track2.editListMediaTimes[0];
                for (int i31 = 0; i31 < jArr2.length; i31++) {
                    jArr2[i31] = Util.scaleLargeTimestamp(jArr2[i31] - j12, 1000000L, track2.timescale);
                }
                return new TrackSampleTable(track, jArr, iArr, i4, jArr2, iArr2, Util.scaleLargeTimestamp(j3 - j12, 1000000L, track2.timescale));
            }
            if (track2.type == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            while (true) {
                jArr4 = track2.editListDurations;
                j4 = -1;
                if (i7 < jArr4.length) {
                    break;
                }
                long[] jArr16 = jArr;
                int[] iArr13 = iArr;
                j7 = track2.editListMediaTimes[i7];
                if (j7 != -1) {
                    long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr4[i7], track2.timescale, track2.movieTimescale);
                    iBinarySearchCeil3 = Util.binarySearchCeil(jArr2, j7, true, true);
                    int iBinarySearchCeil4 = Util.binarySearchCeil(jArr2, j7 + jScaleLargeTimestamp5, z3, false);
                    i5 += iBinarySearchCeil4 - iBinarySearchCeil3;
                    if (i6 != iBinarySearchCeil3) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z4 |= z7;
                    i6 = iBinarySearchCeil4;
                }
                i7++;
                jArr = jArr16;
                iArr = iArr13;
            }
            jArr5 = jArr;
            iArr3 = iArr;
            if (i5 != sampleCount) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z4 | z5;
            if (z6) {
                jArr6 = new long[i5];
            } else {
                jArr6 = jArr5;
            }
            if (z6) {
                iArr4 = new int[i5];
            } else {
                iArr4 = iArr3;
            }
            if (z6) {
                i4 = 0;
            }
            if (z6) {
                iArr5 = new int[i5];
            } else {
                iArr5 = iArr2;
            }
            jArr7 = new long[i5];
            i8 = 0;
            i9 = 0;
            while (true) {
                jArr8 = track2.editListDurations;
                if (i9 < jArr8.length) {
                    return new TrackSampleTable(track, jArr6, iArr4, i4, jArr7, iArr5, Util.scaleLargeTimestamp(j8, 1000000L, track2.timescale));
                }
                iArr6 = iArr4;
                jArr9 = jArr7;
                j5 = track2.editListMediaTimes[i9];
                j6 = jArr8[i9];
                if (j5 != j4) {
                    long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(j6, track2.timescale, track2.movieTimescale) + j5;
                    iBinarySearchCeil = Util.binarySearchCeil(jArr2, j5, true, true);
                    iBinarySearchCeil2 = Util.binarySearchCeil(jArr2, jScaleLargeTimestamp6, z3, false);
                    if (z6) {
                        int i32 = iBinarySearchCeil2 - iBinarySearchCeil;
                        System.arraycopy(jArr5, iBinarySearchCeil, jArr6, i8, i32);
                        iArr7 = iArr3;
                        iArr8 = iArr6;
                        System.arraycopy(iArr7, iBinarySearchCeil, iArr8, i8, i32);
                        System.arraycopy(iArr2, iBinarySearchCeil, iArr5, i8, i32);
                    } else {
                        iArr7 = iArr3;
                        iArr8 = iArr6;
                    }
                    if (iBinarySearchCeil >= iBinarySearchCeil2 && (iArr5[i8] & 1) == 0) {
                        Log.w(str2, "Ignoring edit list: edit does not start with a sync sample.");
                        throw new UnhandledEditListException();
                    }
                    int i33 = i4;
                    while (iBinarySearchCeil < iBinarySearchCeil2) {
                        int i34 = iBinarySearchCeil2;
                        String str4 = str2;
                        long j13 = j5;
                        jArr9[i8] = Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(jArr2[iBinarySearchCeil] - j5, 1000000L, track2.timescale);
                        if (!z6 && iArr8[i8] > i33) {
                            i33 = iArr7[iBinarySearchCeil];
                        }
                        i8++;
                        iBinarySearchCeil++;
                        iBinarySearchCeil2 = i34;
                        str2 = str4;
                        j5 = j13;
                    }
                    str3 = str2;
                    i4 = i33;
                } else {
                    str3 = str2;
                    iArr7 = iArr3;
                    jArr5 = jArr5;
                    iArr8 = iArr6;
                }
                j8 += j6;
                i9++;
                str2 = str3;
                iArr4 = iArr8;
                z3 = z3;
                jArr7 = jArr9;
                jArr5 = jArr5;
                iArr3 = iArr7;
                j4 = -1;
            }
        } else {
            str2 = str;
        }
        i4 = i3;
        jArr3 = track2.editListDurations;
        if (jArr3.length != 1) {
        }
        if (track2.type == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        z4 = false;
        i5 = 0;
        i6 = 0;
        i7 = 0;
        while (true) {
            jArr4 = track2.editListDurations;
            j4 = -1;
            if (i7 < jArr4.length) {
                break;
                break;
            }
            long[] jArr17 = jArr;
            int[] iArr14 = iArr;
            j7 = track2.editListMediaTimes[i7];
            if (j7 != -1) {
                long jScaleLargeTimestamp7 = Util.scaleLargeTimestamp(jArr4[i7], track2.timescale, track2.movieTimescale);
                iBinarySearchCeil3 = Util.binarySearchCeil(jArr2, j7, true, true);
                int iBinarySearchCeil5 = Util.binarySearchCeil(jArr2, j7 + jScaleLargeTimestamp7, z3, false);
                i5 += iBinarySearchCeil5 - iBinarySearchCeil3;
                if (i6 != iBinarySearchCeil3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z4 |= z7;
                i6 = iBinarySearchCeil5;
            }
            i7++;
            jArr = jArr17;
            iArr = iArr14;
        }
        jArr5 = jArr;
        iArr3 = iArr;
        if (i5 != sampleCount) {
            z5 = true;
        } else {
            z5 = false;
        }
        z6 = z4 | z5;
        if (z6) {
            jArr6 = new long[i5];
        } else {
            jArr6 = jArr5;
        }
        if (z6) {
            iArr4 = new int[i5];
        } else {
            iArr4 = iArr3;
        }
        if (z6) {
            i4 = 0;
        }
        if (z6) {
            iArr5 = new int[i5];
        } else {
            iArr5 = iArr2;
        }
        jArr7 = new long[i5];
        i8 = 0;
        i9 = 0;
        while (true) {
            jArr8 = track2.editListDurations;
            if (i9 < jArr8.length) {
                return new TrackSampleTable(track, jArr6, iArr4, i4, jArr7, iArr5, Util.scaleLargeTimestamp(j8, 1000000L, track2.timescale));
            }
            iArr6 = iArr4;
            jArr9 = jArr7;
            j5 = track2.editListMediaTimes[i9];
            j6 = jArr8[i9];
            if (j5 != j4) {
                long jScaleLargeTimestamp8 = Util.scaleLargeTimestamp(j6, track2.timescale, track2.movieTimescale) + j5;
                iBinarySearchCeil = Util.binarySearchCeil(jArr2, j5, true, true);
                iBinarySearchCeil2 = Util.binarySearchCeil(jArr2, jScaleLargeTimestamp8, z3, false);
                if (z6) {
                    int i35 = iBinarySearchCeil2 - iBinarySearchCeil;
                    System.arraycopy(jArr5, iBinarySearchCeil, jArr6, i8, i35);
                    iArr7 = iArr3;
                    iArr8 = iArr6;
                    System.arraycopy(iArr7, iBinarySearchCeil, iArr8, i8, i35);
                    System.arraycopy(iArr2, iBinarySearchCeil, iArr5, i8, i35);
                } else {
                    iArr7 = iArr3;
                    iArr8 = iArr6;
                }
                if (iBinarySearchCeil >= iBinarySearchCeil2) {
                }
                int i36 = i4;
                while (iBinarySearchCeil < iBinarySearchCeil2) {
                    int i37 = iBinarySearchCeil2;
                    String str5 = str2;
                    long j14 = j5;
                    jArr9[i8] = Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(jArr2[iBinarySearchCeil] - j5, 1000000L, track2.timescale);
                    if (!z6) {
                    }
                    i8++;
                    iBinarySearchCeil++;
                    iBinarySearchCeil2 = i37;
                    str2 = str5;
                    j5 = j14;
                }
                str3 = str2;
                i4 = i36;
            } else {
                str3 = str2;
                iArr7 = iArr3;
                jArr5 = jArr5;
                iArr8 = iArr6;
            }
            j8 += j6;
            i9++;
            str2 = str3;
            iArr4 = iArr8;
            z3 = z3;
            jArr7 = jArr9;
            jArr5 = jArr5;
            iArr3 = iArr7;
            j4 = -1;
        }
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i3, int i4, String str, DrmInitData drmInitData, boolean z2) throws ParserException {
        parsableByteArray.setPosition(12);
        int i5 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            int position = parsableByteArray.getPosition();
            int i7 = parsableByteArray.readInt();
            Assertions.checkArgument(i7 > 0, "childAtomSize should be positive");
            int i8 = parsableByteArray.readInt();
            if (i8 == Atom.TYPE_avc1 || i8 == Atom.TYPE_avc3 || i8 == Atom.TYPE_encv || i8 == Atom.TYPE_mp4v || i8 == Atom.TYPE_hvc1 || i8 == Atom.TYPE_hev1 || i8 == Atom.TYPE_s263 || i8 == Atom.TYPE_vp08 || i8 == Atom.TYPE_vp09) {
                parseVideoSampleEntry(parsableByteArray, i8, position, i7, i3, i4, drmInitData, stsdData, i6);
            } else if (i8 == Atom.TYPE_mp4a || i8 == Atom.TYPE_enca || i8 == Atom.TYPE_ac_3 || i8 == Atom.TYPE_ec_3 || i8 == Atom.TYPE_dtsc || i8 == Atom.TYPE_dtse || i8 == Atom.TYPE_dtsh || i8 == Atom.TYPE_dtsl || i8 == Atom.TYPE_samr || i8 == Atom.TYPE_sawb || i8 == Atom.TYPE_lpcm || i8 == Atom.TYPE_sowt || i8 == Atom.TYPE__mp3 || i8 == Atom.TYPE_alac) {
                parseAudioSampleEntry(parsableByteArray, i8, position, i7, i3, str, z2, drmInitData, stsdData, i6);
            } else if (i8 == Atom.TYPE_TTML || i8 == Atom.TYPE_tx3g || i8 == Atom.TYPE_wvtt || i8 == Atom.TYPE_stpp || i8 == Atom.TYPE_c608) {
                parseTextSampleEntry(parsableByteArray, i8, position, i7, i3, str, stsdData);
            } else if (i8 == Atom.TYPE_camm) {
                stsdData.format = Format.createSampleFormat(Integer.toString(i3), MimeTypes.APPLICATION_CAMERA_MOTION, null, -1, null);
            }
            parsableByteArray.setPosition(position + i7);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, String str, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(i4 + 16);
        int i7 = Atom.TYPE_TTML;
        String str2 = MimeTypes.APPLICATION_TTML;
        List listSingletonList = null;
        long j3 = Long.MAX_VALUE;
        if (i3 != i7) {
            if (i3 == Atom.TYPE_tx3g) {
                int i8 = i5 - 16;
                byte[] bArr = new byte[i8];
                parsableByteArray.readBytes(bArr, 0, i8);
                listSingletonList = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i3 == Atom.TYPE_wvtt) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i3 == Atom.TYPE_stpp) {
                j3 = 0;
            } else {
                if (i3 != Atom.TYPE_c608) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = Format.createTextSampleFormat(Integer.toString(i6), str2, null, -1, 0, str, -1, null, j3, listSingletonList);
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j3;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i3 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i4 = fullAtomVersion == 0 ? 4 : 8;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            j3 = C16907C.TIME_UNSET;
            if (i6 >= i4) {
                parsableByteArray.skipBytes(i4);
                break;
            }
            if (parsableByteArray.data[position + i6] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt == 0) {
                    break;
                }
                j3 = unsignedInt;
                break;
            }
            i6++;
        }
        parsableByteArray.skipBytes(16);
        int i7 = parsableByteArray.readInt();
        int i8 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i9 = parsableByteArray.readInt();
        int i10 = parsableByteArray.readInt();
        if (i7 == 0 && i8 == 65536 && i9 == -65536 && i10 == 0) {
            i5 = 90;
        } else if (i7 == 0 && i8 == -65536 && i9 == 65536 && i10 == 0) {
            i5 = 270;
        } else if (i7 == -65536 && i8 == 0 && i9 == 0 && i10 == -65536) {
            i5 = 180;
        }
        return new TkhdData(i3, j3, i5);
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j3, DrmInitData drmInitData, boolean z2, boolean z3) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int hdlr = parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data);
        if (hdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        long jScaleLargeTimestamp = C16907C.TIME_UNSET;
        long j4 = j3 == C16907C.TIME_UNSET ? tkhd.duration : j3;
        long mvhd = parseMvhd(leafAtom.data);
        if (j4 != C16907C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j4, 1000000L, mvhd);
        }
        long j5 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> mdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        StsdData stsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, tkhd.f124974id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z3);
        if (z2) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> edts = parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.f124974id, hdlr, ((Long) mdhd.first).longValue(), mvhd, j5, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean z2) {
        if (z2) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i3 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_meta) {
                parsableByteArray.setPosition(position);
                return parseMetaAtom(parsableByteArray, position + i3);
            }
            parsableByteArray.skipBytes(i3 - 8);
        }
        return null;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, int i7, DrmInitData drmInitData, StsdData stsdData, int i8) throws ParserException {
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i4 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        String str = null;
        int iIntValue = i3;
        if (iIntValue == Atom.TYPE_encv) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i4, i5);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i8] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        List<byte[]> listSingletonList = null;
        byte[] projFromParent = null;
        boolean z2 = false;
        float paspFromParent = 1.0f;
        int i9 = -1;
        while (position - i4 < i5) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i10 = parsableByteArray.readInt();
            if (i10 == 0 && parsableByteArray.getPosition() - i4 == i5) {
                break;
            }
            Assertions.checkArgument(i10 > 0, "childAtomSize should be positive");
            int i11 = parsableByteArray.readInt();
            if (i11 == Atom.TYPE_avcC) {
                Assertions.checkState(str == null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listSingletonList = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z2) {
                    paspFromParent = avcConfig.pixelWidthAspectRatio;
                }
                str = "video/avc";
            } else if (i11 == Atom.TYPE_hvcC) {
                Assertions.checkState(str == null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listSingletonList = hevcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                str = "video/hevc";
            } else if (i11 == Atom.TYPE_vpcC) {
                Assertions.checkState(str == null);
                str = iIntValue == Atom.TYPE_vp08 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
            } else if (i11 == Atom.TYPE_d263) {
                Assertions.checkState(str == null);
                str = MimeTypes.VIDEO_H263;
            } else if (i11 == Atom.TYPE_esds) {
                Assertions.checkState(str == null);
                Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                str = (String) esdsFromParent.first;
                listSingletonList = Collections.singletonList(esdsFromParent.second);
            } else if (i11 == Atom.TYPE_pasp) {
                paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                z2 = true;
            } else if (i11 == Atom.TYPE_sv3d) {
                projFromParent = parseProjFromParent(parsableByteArray, position2, i10);
            } else if (i11 == Atom.TYPE_st3d) {
                int unsignedByte = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(3);
                if (unsignedByte == 0) {
                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (unsignedByte2 == 0) {
                        i9 = 0;
                    } else if (unsignedByte2 == 1) {
                        i9 = 1;
                    } else if (unsignedByte2 == 2) {
                        i9 = 2;
                    } else if (unsignedByte2 == 3) {
                        i9 = 3;
                    }
                }
            }
            position += i10;
        }
        if (str == null) {
            return;
        }
        stsdData.format = Format.createVideoSampleFormat(Integer.toString(i6), str, null, -1, -1, unsignedShort, unsignedShort2, -1.0f, listSingletonList, i7, paspFromParent, projFromParent, i9, null, drmInitData2);
    }
}
