package androidx.media3.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes.dex */
final class Sniffer {

    /* JADX INFO: renamed from: a */
    private static final int[] f44713a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    private static boolean m37826a(int i3, boolean z2) {
        if ((i3 >>> 8) == 3368816) {
            return true;
        }
        if (i3 == 1751476579 && z2) {
            return true;
        }
        for (int i4 : f44713a) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m37827b(ExtractorInput extractorInput) {
        return m37828c(extractorInput, true, false);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m37828c(ExtractorInput extractorInput, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        long length = extractorInput.getLength();
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j4 = -1;
        int i4 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i4 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = length;
        }
        int i5 = (int) j3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z7 = false;
        int i6 = 0;
        boolean z8 = false;
        while (true) {
            if (i6 < i5) {
                parsableByteArray.m32848Q(8);
                if (extractorInput.peekFully(parsableByteArray.m32857e(), z7 ? 1 : 0, 8, true)) {
                    long jM32841J = parsableByteArray.m32841J();
                    int iM32867q = parsableByteArray.m32867q();
                    if (jM32841J == 1) {
                        extractorInput.peekFully(parsableByteArray.m32857e(), 8, 8);
                        parsableByteArray.m32851T(16);
                        jM32841J = parsableByteArray.m32832A();
                        i3 = 16;
                    } else {
                        if (jM32841J == 0) {
                            long length2 = extractorInput.getLength();
                            if (length2 != j4) {
                                jM32841J = (length2 - extractorInput.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i3 = 8;
                    }
                    long j5 = i3;
                    if (jM32841J < j5) {
                        return z7;
                    }
                    i6 += i3;
                    if (iM32867q == 1836019574) {
                        i5 += (int) jM32841J;
                        if (i4 != 0 && i5 > length) {
                            i5 = (int) length;
                        }
                        j4 = -1;
                    } else if (iM32867q == 1836019558 || iM32867q == 1836475768) {
                        z4 = true;
                        z5 = true;
                    } else {
                        if (iM32867q == 1835295092) {
                            z8 = true;
                        }
                        if ((((long) i6) + jM32841J) - j5 >= i5) {
                            z5 = false;
                            z4 = true;
                        } else {
                            int i7 = (int) (jM32841J - j5);
                            i6 += i7;
                            if (iM32867q == 1718909296) {
                                if (i7 < 8) {
                                    return false;
                                }
                                parsableByteArray.m32848Q(i7);
                                extractorInput.peekFully(parsableByteArray.m32857e(), 0, i7);
                                int i8 = i7 / 4;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= i8) {
                                        z6 = z8;
                                        break;
                                    }
                                    if (i9 == 1) {
                                        parsableByteArray.m32853V(4);
                                    } else if (m37826a(parsableByteArray.m32867q(), z3)) {
                                        z6 = true;
                                        break;
                                    }
                                    i9++;
                                }
                                if (!z6) {
                                    return false;
                                }
                                z8 = z6;
                            } else if (i7 != 0) {
                                extractorInput.advancePeekPosition(i7);
                            }
                            i4 = i4;
                            j4 = -1;
                            z7 = false;
                        }
                    }
                }
                if (z8 || z2 != z5) {
                    return false;
                }
                return z4;
            }
            z4 = true;
            z5 = false;
            if (z8) {
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m37829d(ExtractorInput extractorInput, boolean z2) {
        return m37828c(extractorInput, false, z2);
    }
}
