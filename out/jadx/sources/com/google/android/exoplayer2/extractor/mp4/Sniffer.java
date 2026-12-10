package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class Sniffer {

    /* JADX INFO: renamed from: a */
    private static final int[] f75805a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    private static boolean m69761a(int i3, boolean z2) {
        if ((i3 >>> 8) == 3368816) {
            return true;
        }
        if (i3 == 1751476579 && z2) {
            return true;
        }
        for (int i4 : f75805a) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m69762b(ExtractorInput extractorInput) {
        return m69763c(extractorInput, true, false);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m69763c(ExtractorInput extractorInput, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        int i3;
        long length = extractorInput.getLength();
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j4 = -1;
        int i4 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i4 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = length;
        }
        int i5 = (int) j3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z6 = false;
        int i6 = 0;
        boolean z7 = false;
        while (true) {
            if (i6 < i5) {
                parsableByteArray.m73849Q(8);
                if (extractorInput.peekFully(parsableByteArray.m73858e(), z6 ? 1 : 0, 8, true)) {
                    long jM73842J = parsableByteArray.m73842J();
                    int iM73868q = parsableByteArray.m73868q();
                    if (jM73842J == 1) {
                        extractorInput.peekFully(parsableByteArray.m73858e(), 8, 8);
                        parsableByteArray.m73852T(16);
                        jM73842J = parsableByteArray.m73833A();
                        i3 = 16;
                    } else {
                        if (jM73842J == 0) {
                            long length2 = extractorInput.getLength();
                            if (length2 != j4) {
                                jM73842J = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i3 = 8;
                    }
                    long j5 = i3;
                    if (jM73842J < j5) {
                        return z6;
                    }
                    i6 += i3;
                    if (iM73868q == 1836019574) {
                        i5 += (int) jM73842J;
                        if (i4 != 0 && i5 > length) {
                            i5 = (int) length;
                        }
                        j4 = -1;
                    } else {
                        if (iM73868q == 1836019558 || iM73868q == 1836475768) {
                            z4 = true;
                            z5 = true;
                            if (z7 || z2 != z5) {
                                return false;
                            }
                            return z4;
                        }
                        int i7 = i4;
                        if ((((long) i6) + jM73842J) - j5 < i5) {
                            int i8 = (int) (jM73842J - j5);
                            i6 += i8;
                            if (iM73868q == 1718909296) {
                                if (i8 < 8) {
                                    return false;
                                }
                                parsableByteArray.m73849Q(i8);
                                extractorInput.peekFully(parsableByteArray.m73858e(), 0, i8);
                                int i9 = i8 / 4;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    if (i10 != 1) {
                                        if (m69761a(parsableByteArray.m73868q(), z3)) {
                                            z7 = true;
                                            break;
                                        }
                                    } else {
                                        parsableByteArray.m73854V(4);
                                    }
                                }
                                if (!z7) {
                                    return false;
                                }
                            } else if (i8 != 0) {
                                extractorInput.advancePeekPosition(i8);
                            }
                            i4 = i7;
                            j4 = -1;
                            z6 = false;
                        }
                    }
                }
            }
            z4 = true;
            z5 = false;
            if (z7) {
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m69764d(ExtractorInput extractorInput, boolean z2) {
        return m69763c(extractorInput, false, z2);
    }
}
