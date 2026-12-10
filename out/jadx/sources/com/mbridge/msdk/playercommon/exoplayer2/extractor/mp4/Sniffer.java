package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = {Util.getIntegerCodeForString("isom"), Util.getIntegerCodeForString("iso2"), Util.getIntegerCodeForString("iso3"), Util.getIntegerCodeForString("iso4"), Util.getIntegerCodeForString("iso5"), Util.getIntegerCodeForString("iso6"), Util.getIntegerCodeForString("avc1"), Util.getIntegerCodeForString("hvc1"), Util.getIntegerCodeForString("hev1"), Util.getIntegerCodeForString("mp41"), Util.getIntegerCodeForString("mp42"), Util.getIntegerCodeForString("3g2a"), Util.getIntegerCodeForString("3g2b"), Util.getIntegerCodeForString("3gr6"), Util.getIntegerCodeForString("3gs6"), Util.getIntegerCodeForString("3ge6"), Util.getIntegerCodeForString("3gg6"), Util.getIntegerCodeForString("M4V "), Util.getIntegerCodeForString("M4A "), Util.getIntegerCodeForString("f4v "), Util.getIntegerCodeForString("kddi"), Util.getIntegerCodeForString("M4VP"), Util.getIntegerCodeForString("qt  "), Util.getIntegerCodeForString("MSNV")};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i3) {
        if ((i3 >>> 8) == Util.getIntegerCodeForString("3gp")) {
            return true;
        }
        for (int i4 : COMPATIBLE_BRANDS) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, true);
    }

    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z2) throws InterruptedException, IOException {
        boolean z3;
        int i3;
        long length = extractorInput.getLength();
        long j3 = -1;
        if (length == -1 || length > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            length = 4096;
        }
        int i4 = (int) length;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i5 = 0;
        boolean z4 = false;
        while (true) {
            if (i5 < i4) {
                parsableByteArray.reset(8);
                extractorInput.peekFully(parsableByteArray.data, 0, 8);
                long unsignedInt = parsableByteArray.readUnsignedInt();
                int i6 = parsableByteArray.readInt();
                if (unsignedInt == 1) {
                    extractorInput.peekFully(parsableByteArray.data, 8, 8);
                    parsableByteArray.setLimit(16);
                    unsignedInt = parsableByteArray.readUnsignedLongToLong();
                    i3 = 16;
                } else {
                    if (unsignedInt == 0) {
                        long length2 = extractorInput.getLength();
                        if (length2 != j3) {
                            unsignedInt = ((long) 8) + (length2 - extractorInput.getPosition());
                        }
                    }
                    i3 = 8;
                }
                long j4 = i3;
                if (unsignedInt < j4) {
                    return false;
                }
                i5 += i3;
                if (i6 != Atom.TYPE_moov) {
                    if (i6 == Atom.TYPE_moof || i6 == Atom.TYPE_mvex) {
                        z3 = true;
                        return z4 && z2 == z3;
                    }
                    if ((((long) i5) + unsignedInt) - j4 < i4) {
                        int i7 = (int) (unsignedInt - j4);
                        i5 += i7;
                        if (i6 == Atom.TYPE_ftyp) {
                            if (i7 < 8) {
                                return false;
                            }
                            parsableByteArray.reset(i7);
                            extractorInput.peekFully(parsableByteArray.data, 0, i7);
                            int i8 = i7 / 4;
                            for (int i9 = 0; i9 < i8; i9++) {
                                if (i9 != 1) {
                                    if (isCompatibleBrand(parsableByteArray.readInt())) {
                                        z4 = true;
                                        break;
                                    }
                                } else {
                                    parsableByteArray.skipBytes(4);
                                }
                            }
                            if (!z4) {
                                return false;
                            }
                        } else if (i7 != 0) {
                            extractorInput.advancePeekPosition(i7);
                        }
                        j3 = -1;
                    }
                }
            }
            z3 = false;
            if (z4) {
                return false;
            }
        }
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, false);
    }
}
