package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
final class yt1 {

    /* JADX INFO: renamed from: a */
    private static final int[] f161570a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    public static boolean m143344a(C21435cx c21435cx) throws IOException {
        return m143346a(c21435cx, true, false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m143345a(h40 h40Var, boolean z2) throws IOException {
        return m143346a(h40Var, false, z2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m143346a(h40 h40Var, boolean z2, boolean z3) throws IOException {
        boolean z4;
        boolean z5;
        int i3;
        long jMo135102b = h40Var.mo135102b();
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j4 = -1;
        int i4 = (jMo135102b > (-1L) ? 1 : (jMo135102b == (-1L) ? 0 : -1));
        if (i4 != 0 && jMo135102b <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jMo135102b;
        }
        int i5 = (int) j3;
        ca1 ca1Var = new ca1(64);
        boolean z6 = false;
        int i6 = 0;
        boolean z7 = false;
        while (true) {
            if (i6 < i5) {
                ca1Var.m134761c(8);
                if (h40Var.mo135105b(ca1Var.m134762c(), z6 ? 1 : 0, 8, true)) {
                    long jM134784v = ca1Var.m134784v();
                    int iM134770h = ca1Var.m134770h();
                    if (jM134784v == 1) {
                        h40Var.mo135099a(ca1Var.m134762c(), 8, 8);
                        ca1Var.m134764d(16);
                        jM134784v = ca1Var.m134778p();
                        i3 = 16;
                    } else {
                        if (jM134784v == 0) {
                            long jMo135102b2 = h40Var.mo135102b();
                            if (jMo135102b2 != j4) {
                                jM134784v = (jMo135102b2 - h40Var.mo135109d()) + ((long) 8);
                            }
                        }
                        i3 = 8;
                    }
                    long j5 = i3;
                    if (jM134784v < j5) {
                        return z6;
                    }
                    i6 += i3;
                    if (iM134770h == 1836019574) {
                        i5 += (int) jM134784v;
                        if (i4 != 0 && i5 > jMo135102b) {
                            i5 = (int) jMo135102b;
                        }
                        j4 = -1;
                    } else {
                        if (iM134770h == 1836019558 || iM134770h == 1836475768) {
                            z4 = true;
                            z5 = true;
                            if (z7 || z2 != z5) {
                                return false;
                            }
                            return z4;
                        }
                        int i7 = i4;
                        if ((((long) i6) + jM134784v) - j5 < i5) {
                            int i8 = (int) (jM134784v - j5);
                            i6 += i8;
                            if (iM134770h == 1718909296) {
                                if (i8 < 8) {
                                    return false;
                                }
                                ca1Var.m134761c(i8);
                                h40Var.mo135099a(ca1Var.m134762c(), 0, i8);
                                int i9 = i8 / 4;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    if (i10 != 1) {
                                        int iM134770h2 = ca1Var.m134770h();
                                        if ((iM134770h2 >>> 8) != 3368816 && (iM134770h2 != 1751476579 || !z3)) {
                                            int[] iArr = f161570a;
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 >= 29) {
                                                    continue;
                                                } else if (iArr[i11] != iM134770h2) {
                                                    i11++;
                                                }
                                            }
                                        }
                                        z7 = true;
                                        break;
                                    }
                                    ca1Var.m134768f(4);
                                }
                                if (!z7) {
                                    return false;
                                }
                            } else if (i8 != 0) {
                                h40Var.mo135103b(i8);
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
}
