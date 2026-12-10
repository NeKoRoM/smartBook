package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.drm.DrmInitData;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import okio.Segment;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes14.dex */
public final class vp0 implements g40 {

    /* JADX INFO: renamed from: c0 */
    private static final byte[] f160033c0;

    /* JADX INFO: renamed from: d0 */
    private static final byte[] f160034d0;

    /* JADX INFO: renamed from: e0 */
    private static final byte[] f160035e0;

    /* JADX INFO: renamed from: f0 */
    private static final byte[] f160036f0;

    /* JADX INFO: renamed from: g0 */
    private static final UUID f160037g0;

    /* JADX INFO: renamed from: h0 */
    private static final Map<String, Integer> f160038h0;

    /* JADX INFO: renamed from: A */
    private long f160039A;

    /* JADX INFO: renamed from: B */
    private long f160040B;

    /* JADX INFO: renamed from: C */
    @Nullable
    private qo0 f160041C;

    /* JADX INFO: renamed from: D */
    @Nullable
    private qo0 f160042D;

    /* JADX INFO: renamed from: E */
    private boolean f160043E;

    /* JADX INFO: renamed from: F */
    private boolean f160044F;

    /* JADX INFO: renamed from: G */
    private int f160045G;

    /* JADX INFO: renamed from: H */
    private long f160046H;

    /* JADX INFO: renamed from: I */
    private long f160047I;

    /* JADX INFO: renamed from: J */
    private int f160048J;

    /* JADX INFO: renamed from: K */
    private int f160049K;

    /* JADX INFO: renamed from: L */
    private int[] f160050L;

    /* JADX INFO: renamed from: M */
    private int f160051M;

    /* JADX INFO: renamed from: N */
    private int f160052N;

    /* JADX INFO: renamed from: O */
    private int f160053O;

    /* JADX INFO: renamed from: P */
    private int f160054P;

    /* JADX INFO: renamed from: Q */
    private boolean f160055Q;

    /* JADX INFO: renamed from: R */
    private long f160056R;

    /* JADX INFO: renamed from: S */
    private int f160057S;

    /* JADX INFO: renamed from: T */
    private int f160058T;

    /* JADX INFO: renamed from: U */
    private int f160059U;

    /* JADX INFO: renamed from: V */
    private boolean f160060V;

    /* JADX INFO: renamed from: W */
    private boolean f160061W;

    /* JADX INFO: renamed from: X */
    private boolean f160062X;

    /* JADX INFO: renamed from: Y */
    private int f160063Y;

    /* JADX INFO: renamed from: Z */
    private byte f160064Z;

    /* JADX INFO: renamed from: a */
    private final o10 f160065a;

    /* JADX INFO: renamed from: a0 */
    private boolean f160066a0;

    /* JADX INFO: renamed from: b */
    private final d22 f160067b;

    /* JADX INFO: renamed from: b0 */
    private i40 f160068b0;

    /* JADX INFO: renamed from: c */
    private final SparseArray<C22644b> f160069c;

    /* JADX INFO: renamed from: d */
    private final boolean f160070d;

    /* JADX INFO: renamed from: e */
    private final ca1 f160071e;

    /* JADX INFO: renamed from: f */
    private final ca1 f160072f;

    /* JADX INFO: renamed from: g */
    private final ca1 f160073g;

    /* JADX INFO: renamed from: h */
    private final ca1 f160074h;

    /* JADX INFO: renamed from: i */
    private final ca1 f160075i;

    /* JADX INFO: renamed from: j */
    private final ca1 f160076j;

    /* JADX INFO: renamed from: k */
    private final ca1 f160077k;

    /* JADX INFO: renamed from: l */
    private final ca1 f160078l;

    /* JADX INFO: renamed from: m */
    private final ca1 f160079m;

    /* JADX INFO: renamed from: n */
    private final ca1 f160080n;

    /* JADX INFO: renamed from: o */
    private ByteBuffer f160081o;

    /* JADX INFO: renamed from: p */
    private long f160082p;

    /* JADX INFO: renamed from: q */
    private long f160083q;

    /* JADX INFO: renamed from: r */
    private long f160084r;

    /* JADX INFO: renamed from: s */
    private long f160085s;

    /* JADX INFO: renamed from: t */
    private long f160086t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private C22644b f160087u;

    /* JADX INFO: renamed from: v */
    private boolean f160088v;

    /* JADX INFO: renamed from: w */
    private int f160089w;

    /* JADX INFO: renamed from: x */
    private long f160090x;

    /* JADX INFO: renamed from: y */
    private boolean f160091y;

    /* JADX INFO: renamed from: z */
    private long f160092z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vp0$a */
    final class C22643a implements n10 {
        private C22643a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m142171a(int i3, double d3) throws ga1 {
            vp0 vp0Var = vp0.this;
            if (i3 == 181) {
                vp0Var.m142133a(i3);
                vp0Var.f160087u.f160110Q = (int) d3;
            }
            if (i3 == 17545) {
                vp0Var.f160085s = (long) d3;
                return;
            }
            switch (i3) {
                case 21969:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160097D = (float) d3;
                    break;
                case 21970:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160098E = (float) d3;
                    break;
                case 21971:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160099F = (float) d3;
                    break;
                case 21972:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160100G = (float) d3;
                    break;
                case 21973:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160101H = (float) d3;
                    break;
                case 21974:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160102I = (float) d3;
                    break;
                case 21975:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160103J = (float) d3;
                    break;
                case 21976:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160104K = (float) d3;
                    break;
                case 21977:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160105L = (float) d3;
                    break;
                case 21978:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160106M = (float) d3;
                    break;
                default:
                    switch (i3) {
                        case 30323:
                            vp0Var.m142133a(i3);
                            vp0Var.f160087u.f160137s = (float) d3;
                            break;
                        case 30324:
                            vp0Var.m142133a(i3);
                            vp0Var.f160087u.f160138t = (float) d3;
                            break;
                        case 30325:
                            vp0Var.m142133a(i3);
                            vp0Var.f160087u.f160139u = (float) d3;
                            break;
                        default:
                            vp0Var.getClass();
                            break;
                    }
                    break;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142172a(int i3, int i4, C21435cx c21435cx) throws IOException {
            long j3;
            int i5;
            int i6;
            int i7;
            vp0 vp0Var = vp0.this;
            vp0Var.getClass();
            int i8 = 4;
            int i9 = 1;
            int i10 = 0;
            if (i3 != 161 && i3 != 163) {
                if (i3 == 165) {
                    if (vp0Var.f160045G != 2) {
                        return;
                    }
                    C22644b c22644b = (C22644b) vp0Var.f160069c.get(vp0Var.f160051M);
                    if (vp0Var.f160054P != 4 || !"V_VP9".equals(c22644b.f160120b)) {
                        c21435cx.mo135098a(i4);
                        return;
                    } else {
                        vp0Var.f160080n.m134761c(i4);
                        c21435cx.mo135101a(vp0Var.f160080n.m134762c(), 0, i4, false);
                        return;
                    }
                }
                if (i3 == 16877) {
                    vp0Var.m142133a(i3);
                    C22644b c22644b2 = vp0Var.f160087u;
                    int i11 = c22644b2.f160125g;
                    if (i11 != 1685485123 && i11 != 1685480259) {
                        c21435cx.mo135098a(i4);
                        return;
                    }
                    byte[] bArr = new byte[i4];
                    c22644b2.f160107N = bArr;
                    c21435cx.mo135101a(bArr, 0, i4, false);
                    return;
                }
                if (i3 == 16981) {
                    vp0Var.m142133a(i3);
                    byte[] bArr2 = new byte[i4];
                    vp0Var.f160087u.f160127i = bArr2;
                    c21435cx.mo135101a(bArr2, 0, i4, false);
                    return;
                }
                if (i3 == 18402) {
                    byte[] bArr3 = new byte[i4];
                    c21435cx.mo135101a(bArr3, 0, i4, false);
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160128j = new ty1.C22530a(1, 0, 0, bArr3);
                    return;
                }
                if (i3 == 21419) {
                    Arrays.fill(vp0Var.f160075i.m134762c(), (byte) 0);
                    c21435cx.mo135101a(vp0Var.f160075i.m134762c(), 4 - i4, i4, false);
                    vp0Var.f160075i.m134766e(0);
                    vp0Var.f160089w = (int) vp0Var.f160075i.m134784v();
                    return;
                }
                if (i3 == 25506) {
                    vp0Var.m142133a(i3);
                    byte[] bArr4 = new byte[i4];
                    vp0Var.f160087u.f160129k = bArr4;
                    c21435cx.mo135101a(bArr4, 0, i4, false);
                    return;
                }
                if (i3 != 30322) {
                    throw ga1.m136630a("Unexpected id: " + i3, (Exception) null);
                }
                vp0Var.m142133a(i3);
                byte[] bArr5 = new byte[i4];
                vp0Var.f160087u.f160140v = bArr5;
                c21435cx.mo135101a(bArr5, 0, i4, false);
                return;
            }
            if (vp0Var.f160045G == 0) {
                vp0Var.f160051M = (int) vp0Var.f160067b.m135207a(c21435cx, false, true, 8);
                vp0Var.f160052N = vp0Var.f160067b.m135206a();
                vp0Var.f160047I = C16907C.TIME_UNSET;
                vp0Var.f160045G = 1;
                vp0Var.f160073g.m134761c(0);
            }
            C22644b c22644b3 = (C22644b) vp0Var.f160069c.get(vp0Var.f160051M);
            if (c22644b3 == null) {
                c21435cx.mo135098a(i4 - vp0Var.f160052N);
                vp0Var.f160045G = 0;
                return;
            }
            c22644b3.f160117X.getClass();
            if (vp0Var.f160045G == 1) {
                vp0Var.m142134a(c21435cx, 3);
                int i12 = (vp0Var.f160073g.m134762c()[2] & 6) >> 1;
                if (i12 == 0) {
                    vp0Var.f160049K = 1;
                    int[] iArr = vp0Var.f160050L;
                    if (iArr == null) {
                        iArr = new int[1];
                    } else if (iArr.length < 1) {
                        iArr = new int[Math.max(iArr.length * 2, 1)];
                    }
                    vp0Var.f160050L = iArr;
                    iArr[0] = (i4 - vp0Var.f160052N) - 3;
                } else {
                    vp0Var.m142134a(c21435cx, 4);
                    int i13 = (vp0Var.f160073g.m134762c()[3] & 255) + 1;
                    vp0Var.f160049K = i13;
                    int[] iArr2 = vp0Var.f160050L;
                    if (iArr2 == null) {
                        iArr2 = new int[i13];
                    } else if (iArr2.length < i13) {
                        iArr2 = new int[Math.max(iArr2.length * 2, i13)];
                    }
                    vp0Var.f160050L = iArr2;
                    if (i12 == 2) {
                        int i14 = (i4 - vp0Var.f160052N) - 4;
                        int i15 = vp0Var.f160049K;
                        Arrays.fill(iArr2, 0, i15, i14 / i15);
                    } else if (i12 == 1) {
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            i5 = vp0Var.f160049K - 1;
                            if (i16 >= i5) {
                                break;
                            }
                            vp0Var.f160050L[i16] = 0;
                            while (true) {
                                i6 = i8 + 1;
                                vp0Var.m142134a(c21435cx, i6);
                                int i18 = vp0Var.f160073g.m134762c()[i8] & 255;
                                int[] iArr3 = vp0Var.f160050L;
                                i7 = iArr3[i16] + i18;
                                iArr3[i16] = i7;
                                if (i18 != 255) {
                                    break;
                                } else {
                                    i8 = i6;
                                }
                            }
                            i17 += i7;
                            i16++;
                            i8 = i6;
                        }
                        vp0Var.f160050L[i5] = ((i4 - vp0Var.f160052N) - i8) - i17;
                    } else {
                        if (i12 != 3) {
                            throw ga1.m136630a("Unexpected lacing value: " + i12, (Exception) null);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        while (true) {
                            int i21 = vp0Var.f160049K - i9;
                            if (i19 >= i21) {
                                vp0Var.f160050L[i21] = ((i4 - vp0Var.f160052N) - i8) - i20;
                                break;
                            }
                            vp0Var.f160050L[i19] = i10;
                            int i22 = i8 + 1;
                            vp0Var.m142134a(c21435cx, i22);
                            if (vp0Var.f160073g.m134762c()[i8] == 0) {
                                throw ga1.m136630a("No valid varint length mask found", (Exception) null);
                            }
                            int i23 = 8;
                            int i24 = 0;
                            while (true) {
                                if (i24 >= i23) {
                                    j3 = 0;
                                    i8 = i22;
                                    break;
                                }
                                int i25 = i9 << (7 - i24);
                                if ((vp0Var.f160073g.m134762c()[i8] & i25) != 0) {
                                    int i26 = i22 + i24;
                                    vp0Var.m142134a(c21435cx, i26);
                                    j3 = vp0Var.f160073g.m134762c()[i8] & 255 & (~i25);
                                    while (i22 < i26) {
                                        j3 = (j3 << 8) | ((long) (vp0Var.f160073g.m134762c()[i22] & 255));
                                        i22++;
                                    }
                                    if (i19 > 0) {
                                        j3 -= (1 << ((i24 * 7) + 6)) - 1;
                                    }
                                    i8 = i26;
                                    break;
                                }
                                i24++;
                                i23 = 8;
                                i9 = 1;
                            }
                            if (j3 < -2147483648L || j3 > 2147483647L) {
                                throw ga1.m136630a("EBML lacing sample size out of range.", (Exception) null);
                            }
                            int i27 = (int) j3;
                            int[] iArr4 = vp0Var.f160050L;
                            if (i19 != 0) {
                                i27 += iArr4[i19 - 1];
                            }
                            iArr4[i19] = i27;
                            i20 += i27;
                            i19++;
                            i9 = 1;
                            i10 = 0;
                        }
                    }
                }
                vp0Var.f160046H = vp0Var.f160040B + vp0Var.m142132a((vp0Var.f160073g.m134762c()[0] << 8) | (vp0Var.f160073g.m134762c()[1] & 255));
                vp0Var.f160053O = (c22644b3.f160122d == 2 || (i3 == 163 && (vp0Var.f160073g.m134762c()[2] & 128) == 128)) ? 1 : 0;
                vp0Var.f160045G = 2;
                vp0Var.f160048J = 0;
            }
            if (i3 == 163) {
                while (true) {
                    int i28 = vp0Var.f160048J;
                    if (i28 >= vp0Var.f160049K) {
                        vp0Var.f160045G = 0;
                        return;
                    } else {
                        vp0Var.m142136a(c22644b3, vp0Var.f160046H + ((long) ((vp0Var.f160048J * c22644b3.f160123e) / 1000)), vp0Var.f160053O, vp0Var.m142131a(c21435cx, c22644b3, vp0Var.f160050L[i28], false), 0);
                        vp0Var.f160048J++;
                    }
                }
            } else {
                while (true) {
                    int i29 = vp0Var.f160048J;
                    if (i29 >= vp0Var.f160049K) {
                        return;
                    }
                    int[] iArr5 = vp0Var.f160050L;
                    iArr5[i29] = vp0Var.m142131a(c21435cx, c22644b3, iArr5[i29], true);
                    vp0Var.f160048J++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142173a(int i3, long j3) throws ga1 {
            qo0 qo0Var;
            vp0 vp0Var = vp0.this;
            vp0Var.getClass();
            if (i3 == 20529) {
                if (j3 == 0) {
                    return;
                }
                throw ga1.m136630a("ContentEncodingOrder " + j3 + " not supported", (Exception) null);
            }
            if (i3 == 20530) {
                if (j3 == 1) {
                    return;
                }
                throw ga1.m136630a("ContentEncodingScope " + j3 + " not supported", (Exception) null);
            }
            int i4 = 3;
            int i5 = 2;
            switch (i3) {
                case 131:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160122d = (int) j3;
                    return;
                case 136:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160115V = j3 == 1;
                    return;
                case 155:
                    vp0Var.f160047I = vp0Var.m142132a(j3);
                    return;
                case 159:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160108O = (int) j3;
                    return;
                case 176:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160131m = (int) j3;
                    return;
                case 179:
                    qo0 qo0Var2 = vp0Var.f160041C;
                    if (qo0Var2 != null && vp0Var.f160042D != null) {
                        qo0Var2.m140106a(vp0Var.m142132a(j3));
                        return;
                    }
                    throw ga1.m136630a("Element " + i3 + " must be in a Cues", (Exception) null);
                case 186:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160132n = (int) j3;
                    return;
                case 215:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160121c = (int) j3;
                    return;
                case 231:
                    vp0Var.f160040B = vp0Var.m142132a(j3);
                    return;
                case 238:
                    vp0Var.f160054P = (int) j3;
                    return;
                case 241:
                    if (vp0Var.f160043E) {
                        return;
                    }
                    if (vp0Var.f160041C != null && (qo0Var = vp0Var.f160042D) != null) {
                        qo0Var.m140106a(j3);
                        vp0Var.f160043E = true;
                        return;
                    } else {
                        throw ga1.m136630a("Element " + i3 + " must be in a Cues", (Exception) null);
                    }
                case 251:
                    vp0Var.f160055Q = true;
                    return;
                case 16871:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160125g = (int) j3;
                    return;
                case 16980:
                    if (j3 == 3) {
                        return;
                    }
                    throw ga1.m136630a("ContentCompAlgo " + j3 + " not supported", (Exception) null);
                case 17029:
                    if (j3 < 1 || j3 > 2) {
                        throw ga1.m136630a("DocTypeReadVersion " + j3 + " not supported", (Exception) null);
                    }
                    return;
                case 17143:
                    if (j3 == 1) {
                        return;
                    }
                    throw ga1.m136630a("EBMLReadVersion " + j3 + " not supported", (Exception) null);
                case 18401:
                    if (j3 == 5) {
                        return;
                    }
                    throw ga1.m136630a("ContentEncAlgo " + j3 + " not supported", (Exception) null);
                case 18408:
                    if (j3 == 1) {
                        return;
                    }
                    throw ga1.m136630a("AESSettingsCipherMode " + j3 + " not supported", (Exception) null);
                case 21420:
                    vp0Var.f160090x = j3 + vp0Var.f160083q;
                    return;
                case 21432:
                    int i6 = (int) j3;
                    vp0Var.m142133a(i3);
                    if (i6 == 0) {
                        vp0Var.f160087u.f160141w = 0;
                        return;
                    }
                    if (i6 == 1) {
                        vp0Var.f160087u.f160141w = 2;
                        return;
                    } else if (i6 == 3) {
                        vp0Var.f160087u.f160141w = 1;
                        return;
                    } else {
                        if (i6 != 15) {
                            return;
                        }
                        vp0Var.f160087u.f160141w = 3;
                        return;
                    }
                case 21680:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160133o = (int) j3;
                    return;
                case 21682:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160135q = (int) j3;
                    return;
                case 21690:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160134p = (int) j3;
                    return;
                case 21930:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160114U = j3 == 1;
                    return;
                case 21998:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160124f = (int) j3;
                    return;
                case 22186:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160111R = j3;
                    return;
                case 22203:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160112S = j3;
                    return;
                case 25188:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160109P = (int) j3;
                    return;
                case 30114:
                    vp0Var.f160056R = j3;
                    return;
                case 30321:
                    vp0Var.m142133a(i3);
                    int i7 = (int) j3;
                    if (i7 == 0) {
                        vp0Var.f160087u.f160136r = 0;
                        return;
                    }
                    if (i7 == 1) {
                        vp0Var.f160087u.f160136r = 1;
                        return;
                    } else if (i7 == 2) {
                        vp0Var.f160087u.f160136r = 2;
                        return;
                    } else {
                        if (i7 != 3) {
                            return;
                        }
                        vp0Var.f160087u.f160136r = 3;
                        return;
                    }
                case 2352003:
                    vp0Var.m142133a(i3);
                    vp0Var.f160087u.f160123e = (int) j3;
                    return;
                case 2807729:
                    vp0Var.f160084r = j3;
                    return;
                default:
                    switch (i3) {
                        case 21945:
                            vp0Var.m142133a(i3);
                            int i8 = (int) j3;
                            if (i8 == 1) {
                                vp0Var.f160087u.f160094A = 2;
                                return;
                            } else {
                                if (i8 != 2) {
                                    return;
                                }
                                vp0Var.f160087u.f160094A = 1;
                                return;
                            }
                        case 21946:
                            vp0Var.m142133a(i3);
                            int i9 = (int) j3;
                            InterfaceC21614fk.a<C21744ho> aVar = C21744ho.f153268g;
                            if (i9 != 1) {
                                if (i9 == 16) {
                                    i4 = 6;
                                } else if (i9 == 18) {
                                    i4 = 7;
                                } else if (i9 != 6 && i9 != 7) {
                                    i4 = -1;
                                }
                            }
                            if (i4 != -1) {
                                vp0Var.f160087u.f160144z = i4;
                                return;
                            }
                            return;
                        case 21947:
                            vp0Var.m142133a(i3);
                            C22644b c22644b = vp0Var.f160087u;
                            c22644b.f160142x = true;
                            int i10 = (int) j3;
                            InterfaceC21614fk.a<C21744ho> aVar2 = C21744ho.f153268g;
                            if (i10 == 1) {
                                i5 = 1;
                            } else if (i10 == 9) {
                                i5 = 6;
                            } else if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
                                i5 = -1;
                            }
                            if (i5 != -1) {
                                c22644b.f160143y = i5;
                                return;
                            }
                            return;
                        case 21948:
                            vp0Var.m142133a(i3);
                            vp0Var.f160087u.f160095B = (int) j3;
                            return;
                        case 21949:
                            vp0Var.m142133a(i3);
                            vp0Var.f160087u.f160096C = (int) j3;
                            return;
                        default:
                            return;
                    }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142174a(int i3, long j3, long j4) throws ga1 {
            vp0 vp0Var = vp0.this;
            i40 i40Var = vp0Var.f160068b0;
            if (i40Var == null) {
                throw new IllegalStateException();
            }
            if (i3 == 160) {
                vp0Var.f160055Q = false;
                vp0Var.f160056R = 0L;
                return;
            }
            if (i3 == 174) {
                vp0Var.f160087u = new C22644b();
                return;
            }
            if (i3 == 187) {
                vp0Var.f160043E = false;
                return;
            }
            if (i3 == 19899) {
                vp0Var.f160089w = -1;
                vp0Var.f160090x = -1L;
                return;
            }
            if (i3 == 20533) {
                vp0Var.m142133a(i3);
                vp0Var.f160087u.f160126h = true;
                return;
            }
            if (i3 == 21968) {
                vp0Var.m142133a(i3);
                vp0Var.f160087u.f160142x = true;
                return;
            }
            if (i3 == 408125543) {
                long j5 = vp0Var.f160083q;
                if (j5 != -1 && j5 != j3) {
                    throw ga1.m136630a("Multiple Segment elements not supported", (Exception) null);
                }
                vp0Var.f160083q = j3;
                vp0Var.f160082p = j4;
                return;
            }
            if (i3 == 475249515) {
                vp0Var.f160041C = new qo0(0);
                vp0Var.f160042D = new qo0(0);
            } else if (i3 == 524531317 && !vp0Var.f160088v) {
                if (vp0Var.f160070d && vp0Var.f160092z != -1) {
                    vp0Var.f160091y = true;
                } else {
                    i40Var.mo135629a(new lq1.C22017b(vp0Var.f160086t, 0L));
                    vp0Var.f160088v = true;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142175a(int i3, String str) throws ga1 {
            vp0 vp0Var = vp0.this;
            vp0Var.getClass();
            if (i3 == 134) {
                vp0Var.m142133a(i3);
                vp0Var.f160087u.f160120b = str;
                return;
            }
            if (i3 == 17026) {
                if ("webm".equals(str) || "matroska".equals(str)) {
                    return;
                }
                throw ga1.m136630a("DocType " + str + " not supported", (Exception) null);
            }
            if (i3 == 21358) {
                vp0Var.m142133a(i3);
                vp0Var.f160087u.f160119a = str;
            } else {
                if (i3 != 2274716) {
                    return;
                }
                vp0Var.m142133a(i3);
                vp0Var.f160087u.f160116W = str;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vp0$b */
    /* JADX INFO: loaded from: classes7.dex */
    protected static final class C22644b {

        /* JADX INFO: renamed from: N */
        public byte[] f160107N;

        /* JADX INFO: renamed from: T */
        public zz1 f160113T;

        /* JADX INFO: renamed from: U */
        public boolean f160114U;

        /* JADX INFO: renamed from: X */
        public ty1 f160117X;

        /* JADX INFO: renamed from: Y */
        public int f160118Y;

        /* JADX INFO: renamed from: a */
        public String f160119a;

        /* JADX INFO: renamed from: b */
        public String f160120b;

        /* JADX INFO: renamed from: c */
        public int f160121c;

        /* JADX INFO: renamed from: d */
        public int f160122d;

        /* JADX INFO: renamed from: e */
        public int f160123e;

        /* JADX INFO: renamed from: f */
        public int f160124f;

        /* JADX INFO: renamed from: g */
        private int f160125g;

        /* JADX INFO: renamed from: h */
        public boolean f160126h;

        /* JADX INFO: renamed from: i */
        public byte[] f160127i;

        /* JADX INFO: renamed from: j */
        public ty1.C22530a f160128j;

        /* JADX INFO: renamed from: k */
        public byte[] f160129k;

        /* JADX INFO: renamed from: l */
        public DrmInitData f160130l;

        /* JADX INFO: renamed from: m */
        public int f160131m = -1;

        /* JADX INFO: renamed from: n */
        public int f160132n = -1;

        /* JADX INFO: renamed from: o */
        public int f160133o = -1;

        /* JADX INFO: renamed from: p */
        public int f160134p = -1;

        /* JADX INFO: renamed from: q */
        public int f160135q = 0;

        /* JADX INFO: renamed from: r */
        public int f160136r = -1;

        /* JADX INFO: renamed from: s */
        public float f160137s = 0.0f;

        /* JADX INFO: renamed from: t */
        public float f160138t = 0.0f;

        /* JADX INFO: renamed from: u */
        public float f160139u = 0.0f;

        /* JADX INFO: renamed from: v */
        public byte[] f160140v = null;

        /* JADX INFO: renamed from: w */
        public int f160141w = -1;

        /* JADX INFO: renamed from: x */
        public boolean f160142x = false;

        /* JADX INFO: renamed from: y */
        public int f160143y = -1;

        /* JADX INFO: renamed from: z */
        public int f160144z = -1;

        /* JADX INFO: renamed from: A */
        public int f160094A = -1;

        /* JADX INFO: renamed from: B */
        public int f160095B = 1000;

        /* JADX INFO: renamed from: C */
        public int f160096C = 200;

        /* JADX INFO: renamed from: D */
        public float f160097D = -1.0f;

        /* JADX INFO: renamed from: E */
        public float f160098E = -1.0f;

        /* JADX INFO: renamed from: F */
        public float f160099F = -1.0f;

        /* JADX INFO: renamed from: G */
        public float f160100G = -1.0f;

        /* JADX INFO: renamed from: H */
        public float f160101H = -1.0f;

        /* JADX INFO: renamed from: I */
        public float f160102I = -1.0f;

        /* JADX INFO: renamed from: J */
        public float f160103J = -1.0f;

        /* JADX INFO: renamed from: K */
        public float f160104K = -1.0f;

        /* JADX INFO: renamed from: L */
        public float f160105L = -1.0f;

        /* JADX INFO: renamed from: M */
        public float f160106M = -1.0f;

        /* JADX INFO: renamed from: O */
        public int f160108O = 1;

        /* JADX INFO: renamed from: P */
        public int f160109P = -1;

        /* JADX INFO: renamed from: Q */
        public int f160110Q = 8000;

        /* JADX INFO: renamed from: R */
        public long f160111R = 0;

        /* JADX INFO: renamed from: S */
        public long f160112S = 0;

        /* JADX INFO: renamed from: V */
        public boolean f160115V = true;

        /* JADX INFO: renamed from: W */
        private String f160116W = "eng";

        protected C22644b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @EnsuresNonNull
        /* JADX INFO: renamed from: a */
        public byte[] m142177a(String str) throws ga1 {
            byte[] bArr = this.f160129k;
            if (bArr != null) {
                return bArr;
            }
            throw ga1.m136630a("Missing CodecPrivate for codec " + str, (Exception) null);
        }
    }

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.ov2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return vp0.m142138a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
        f160033c0 = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        f160034d0 = u12.m141318c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
        f160035e0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f160036f0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f160037g0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        up0.m141640a(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        up0.m141640a(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f160038h0 = Collections.unmodifiableMap(map);
    }

    public vp0() {
        this(new C21298ax());
    }

    vp0(C21298ax c21298ax) {
        this.f160083q = -1L;
        this.f160084r = C16907C.TIME_UNSET;
        this.f160085s = C16907C.TIME_UNSET;
        this.f160086t = C16907C.TIME_UNSET;
        this.f160092z = -1L;
        this.f160039A = -1L;
        this.f160040B = C16907C.TIME_UNSET;
        this.f160065a = c21298ax;
        c21298ax.m134106a(new C22643a());
        this.f160070d = true;
        this.f160067b = new d22();
        this.f160069c = new SparseArray<>();
        this.f160073g = new ca1(4);
        this.f160074h = new ca1(ByteBuffer.allocate(4).putInt(-1).array());
        this.f160075i = new ca1(4);
        this.f160071e = new ca1(dz0.f151738a);
        this.f160072f = new ca1(4);
        this.f160076j = new ca1();
        this.f160077k = new ca1();
        this.f160078l = new ca1(8);
        this.f160079m = new ca1();
        this.f160080n = new ca1();
        this.f160050L = new int[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    public int m142131a(C21435cx c21435cx, C22644b c22644b, int i3, boolean z2) throws IOException {
        int iMo136067b;
        int iMo136067b2;
        int i4;
        if ("S_TEXT/UTF8".equals(c22644b.f160120b)) {
            m142135a(c21435cx, f160033c0, i3);
            int i5 = this.f160058T;
            m142140b();
            return i5;
        }
        if ("S_TEXT/ASS".equals(c22644b.f160120b)) {
            m142135a(c21435cx, f160035e0, i3);
            int i6 = this.f160058T;
            m142140b();
            return i6;
        }
        if ("S_TEXT/WEBVTT".equals(c22644b.f160120b)) {
            m142135a(c21435cx, f160036f0, i3);
            int i7 = this.f160058T;
            m142140b();
            return i7;
        }
        ty1 ty1Var = c22644b.f160117X;
        if (!this.f160060V) {
            if (c22644b.f160126h) {
                this.f160053O &= -1073741825;
                if (!this.f160061W) {
                    c21435cx.mo135101a(this.f160073g.m134762c(), 0, 1, false);
                    this.f160057S++;
                    if ((this.f160073g.m134762c()[0] & 128) == 128) {
                        throw ga1.m136630a("Extension bit is set in signal byte", (Exception) null);
                    }
                    this.f160064Z = this.f160073g.m134762c()[0];
                    this.f160061W = true;
                }
                byte b3 = this.f160064Z;
                if ((b3 & 1) == 1) {
                    boolean z3 = (b3 & 2) == 2;
                    this.f160053O |= 1073741824;
                    if (!this.f160066a0) {
                        c21435cx.mo135101a(this.f160078l.m134762c(), 0, 8, false);
                        this.f160057S += 8;
                        this.f160066a0 = true;
                        this.f160073g.m134762c()[0] = (byte) ((z3 ? 128 : 0) | 8);
                        this.f160073g.m134766e(0);
                        ty1Var.mo136068b(1, this.f160073g);
                        this.f160058T++;
                        this.f160078l.m134766e(0);
                        ty1Var.mo136068b(8, this.f160078l);
                        this.f160058T += 8;
                    }
                    if (z3) {
                        if (!this.f160062X) {
                            c21435cx.mo135101a(this.f160073g.m134762c(), 0, 1, false);
                            this.f160057S++;
                            this.f160073g.m134766e(0);
                            this.f160063Y = this.f160073g.m134782t();
                            this.f160062X = true;
                        }
                        int i8 = this.f160063Y * 4;
                        this.f160073g.m134761c(i8);
                        c21435cx.mo135101a(this.f160073g.m134762c(), 0, i8, false);
                        this.f160057S += i8;
                        short s2 = (short) ((this.f160063Y / 2) + 1);
                        int i9 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.f160081o;
                        if (byteBuffer == null || byteBuffer.capacity() < i9) {
                            this.f160081o = ByteBuffer.allocate(i9);
                        }
                        this.f160081o.position(0);
                        this.f160081o.putShort(s2);
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            i4 = this.f160063Y;
                            if (i10 >= i4) {
                                break;
                            }
                            int iM134786x = this.f160073g.m134786x();
                            if (i10 % 2 == 0) {
                                this.f160081o.putShort((short) (iM134786x - i11));
                            } else {
                                this.f160081o.putInt(iM134786x - i11);
                            }
                            i10++;
                            i11 = iM134786x;
                        }
                        int i12 = (i3 - this.f160057S) - i11;
                        if (i4 % 2 == 1) {
                            this.f160081o.putInt(i12);
                        } else {
                            this.f160081o.putShort((short) i12);
                            this.f160081o.putInt(0);
                        }
                        this.f160079m.m134756a(i9, this.f160081o.array());
                        ty1Var.mo136068b(i9, this.f160079m);
                        this.f160058T += i9;
                    }
                }
            } else {
                byte[] bArr = c22644b.f160127i;
                if (bArr != null) {
                    this.f160076j.m134756a(bArr.length, bArr);
                }
            }
            if (!"A_OPUS".equals(c22644b.f160120b) ? c22644b.f160124f > 0 : z2) {
                this.f160053O |= DriveFile.MODE_READ_ONLY;
                this.f160080n.m134761c(0);
                int iM134765e = (this.f160076j.m134765e() + i3) - this.f160057S;
                this.f160073g.m134761c(4);
                this.f160073g.m134762c()[0] = (byte) ((iM134765e >> 24) & 255);
                this.f160073g.m134762c()[1] = (byte) ((iM134765e >> 16) & 255);
                this.f160073g.m134762c()[2] = (byte) ((iM134765e >> 8) & 255);
                this.f160073g.m134762c()[3] = (byte) (iM134765e & 255);
                ty1Var.mo136068b(4, this.f160073g);
                this.f160058T += 4;
            }
            this.f160060V = true;
        }
        int iM134765e2 = this.f160076j.m134765e() + i3;
        if (!"V_MPEG4/ISO/AVC".equals(c22644b.f160120b) && !"V_MPEGH/ISO/HEVC".equals(c22644b.f160120b)) {
            if (c22644b.f160113T != null) {
                if (this.f160076j.m134765e() != 0) {
                    throw new IllegalStateException();
                }
                c22644b.f160113T.m143649a(c21435cx);
            }
            while (true) {
                int i13 = this.f160057S;
                if (i13 >= iM134765e2) {
                    break;
                }
                int i14 = iM134765e2 - i13;
                int iM134753a = this.f160076j.m134753a();
                if (iM134753a > 0) {
                    iMo136067b2 = Math.min(i14, iM134753a);
                    ty1Var.mo136064a(iMo136067b2, this.f160076j);
                } else {
                    iMo136067b2 = ty1Var.mo136067b(c21435cx, i14, false);
                }
                this.f160057S += iMo136067b2;
                this.f160058T += iMo136067b2;
            }
        } else {
            byte[] bArrM134762c = this.f160072f.m134762c();
            bArrM134762c[0] = 0;
            bArrM134762c[1] = 0;
            bArrM134762c[2] = 0;
            int i15 = c22644b.f160118Y;
            int i16 = 4 - i15;
            while (this.f160057S < iM134765e2) {
                int i17 = this.f160059U;
                if (i17 == 0) {
                    int iMin = Math.min(i15, this.f160076j.m134753a());
                    c21435cx.mo135101a(bArrM134762c, i16 + iMin, i15 - iMin, false);
                    if (iMin > 0) {
                        this.f160076j.m134758a(bArrM134762c, i16, iMin);
                    }
                    this.f160057S += i15;
                    this.f160072f.m134766e(0);
                    this.f160059U = this.f160072f.m134786x();
                    this.f160071e.m134766e(0);
                    ty1Var.mo136064a(4, this.f160071e);
                    this.f160058T += 4;
                } else {
                    int iM134753a2 = this.f160076j.m134753a();
                    if (iM134753a2 > 0) {
                        iMo136067b = Math.min(i17, iM134753a2);
                        ty1Var.mo136064a(iMo136067b, this.f160076j);
                    } else {
                        iMo136067b = ty1Var.mo136067b(c21435cx, i17, false);
                    }
                    this.f160057S += iMo136067b;
                    this.f160058T += iMo136067b;
                    this.f160059U -= iMo136067b;
                }
            }
        }
        if ("A_VORBIS".equals(c22644b.f160120b)) {
            this.f160074h.m134766e(0);
            ty1Var.mo136064a(4, this.f160074h);
            this.f160058T += 4;
        }
        int i18 = this.f160058T;
        m142140b();
        return i18;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public long m142132a(long j3) throws ga1 {
        long j4 = this.f160084r;
        if (j4 != C16907C.TIME_UNSET) {
            return u12.m141287a(j3, j4, 1000L);
        }
        throw ga1.m136630a("Can't scale timecode prior to timecodeScale being set.", (Exception) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @EnsuresNonNull
    /* JADX INFO: renamed from: a */
    public void m142133a(int i3) throws ga1 {
        if (this.f160087u != null) {
            return;
        }
        throw ga1.m136630a("Element " + i3 + " must be in a TrackEntry", (Exception) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142134a(C21435cx c21435cx, int i3) throws IOException {
        if (this.f160073g.m134765e() >= i3) {
            return;
        }
        if (this.f160073g.m134759b() < i3) {
            ca1 ca1Var = this.f160073g;
            ca1Var.m134755a(Math.max(ca1Var.m134759b() * 2, i3));
        }
        c21435cx.mo135101a(this.f160073g.m134762c(), this.f160073g.m134765e(), i3 - this.f160073g.m134765e(), false);
        this.f160073g.m134764d(i3);
    }

    /* JADX INFO: renamed from: a */
    private void m142135a(C21435cx c21435cx, byte[] bArr, int i3) throws IOException {
        int length = bArr.length + i3;
        if (this.f160077k.m134759b() < length) {
            this.f160077k.m134757a(Arrays.copyOf(bArr, length + i3));
        } else {
            System.arraycopy(bArr, 0, this.f160077k.m134762c(), 0, bArr.length);
        }
        c21435cx.mo135101a(this.f160077k.m134762c(), bArr.length, i3, false);
        this.f160077k.m134766e(0);
        this.f160077k.m134764d(length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull
    /* JADX INFO: renamed from: a */
    public void m142136a(C22644b c22644b, long j3, int i3, int i4, int i5) {
        byte[] bArrM142137a;
        int i6;
        int iM134765e;
        zz1 zz1Var = c22644b.f160113T;
        if (zz1Var != null) {
            zz1Var.m143650a(c22644b.f160117X, j3, i3, i4, i5, c22644b.f160128j);
        } else {
            if ("S_TEXT/UTF8".equals(c22644b.f160120b) || "S_TEXT/ASS".equals(c22644b.f160120b) || "S_TEXT/WEBVTT".equals(c22644b.f160120b)) {
                if (this.f160049K > 1) {
                    oo0.m139506d("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.f160047I;
                    if (j4 == C16907C.TIME_UNSET) {
                        oo0.m139506d("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = c22644b.f160120b;
                        byte[] bArrM134762c = this.f160077k.m134762c();
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                bArrM142137a = m142137a("%01d:%02d:%02d:%02d", j4, 10000L);
                                i6 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrM142137a = m142137a("%02d:%02d:%02d.%03d", j4, 1000L);
                                i6 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrM142137a = m142137a("%02d:%02d:%02d,%03d", j4, 1000L);
                                i6 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(bArrM142137a, 0, bArrM134762c, i6, bArrM142137a.length);
                        for (int iM134763d = this.f160077k.m134763d(); iM134763d < this.f160077k.m134765e(); iM134763d++) {
                            if (this.f160077k.m134762c()[iM134763d] == 0) {
                                this.f160077k.m134764d(iM134763d);
                                ty1 ty1Var = c22644b.f160117X;
                                ca1 ca1Var = this.f160077k;
                                ty1Var.mo136064a(ca1Var.m134765e(), ca1Var);
                                iM134765e = this.f160077k.m134765e() + i4;
                            }
                        }
                        ty1 ty1Var2 = c22644b.f160117X;
                        ca1 ca1Var2 = this.f160077k;
                        ty1Var2.mo136064a(ca1Var2.m134765e(), ca1Var2);
                        iM134765e = this.f160077k.m134765e() + i4;
                    }
                }
                iM134765e = i4;
            } else {
                iM134765e = i4;
            }
            if ((i3 & DriveFile.MODE_READ_ONLY) != 0) {
                if (this.f160049K > 1) {
                    this.f160080n.m134761c(0);
                } else {
                    int iM134765e2 = this.f160080n.m134765e();
                    c22644b.f160117X.mo136068b(iM134765e2, this.f160080n);
                    iM134765e += iM134765e2;
                }
            }
            c22644b.f160117X.mo136065a(j3, i3, iM134765e, i5, c22644b.f160128j);
        }
        this.f160044F = true;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m142137a(String str, long j3, long j4) {
        if (j3 == C16907C.TIME_UNSET) {
            throw new IllegalArgumentException();
        }
        int i3 = (int) (j3 / 3600000000L);
        long j5 = j3 - (((long) i3) * 3600000000L);
        int i4 = (int) (j5 / 60000000);
        long j6 = j5 - (((long) i4) * 60000000);
        int i5 = (int) (j6 / 1000000);
        return u12.m141318c(String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j6 - (((long) i5) * 1000000)) / j4))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static g40[] m142138a() {
        return new g40[]{new vp0(new C21298ax())};
    }

    /* JADX INFO: renamed from: b */
    private void m142140b() {
        this.f160057S = 0;
        this.f160058T = 0;
        this.f160059U = 0;
        this.f160060V = false;
        this.f160061W = false;
        this.f160062X = false;
        this.f160063Y = 0;
        this.f160064Z = (byte) 0;
        this.f160066a0 = false;
        this.f160076j.m134761c(0);
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        this.f160044F = false;
        boolean zM134107a = true;
        while (zM134107a && !this.f160044F) {
            C21435cx c21435cx = (C21435cx) h40Var;
            zM134107a = ((C21298ax) this.f160065a).m134107a(c21435cx);
            if (zM134107a) {
                long jMo135097a = c21435cx.mo135097a();
                if (this.f160091y) {
                    this.f160039A = jMo135097a;
                    od1Var.f156251a = this.f160092z;
                    this.f160091y = false;
                } else if (this.f160088v) {
                    long j3 = this.f160039A;
                    if (j3 != -1) {
                        od1Var.f156251a = j3;
                        this.f160039A = -1L;
                    }
                } else {
                    continue;
                }
                return 1;
            }
        }
        if (zM134107a) {
            return 0;
        }
        for (int i3 = 0; i3 < this.f160069c.size(); i3++) {
            C22644b c22644bValueAt = this.f160069c.valueAt(i3);
            c22644bValueAt.f160117X.getClass();
            zz1 zz1Var = c22644bValueAt.f160113T;
            if (zz1Var != null) {
                zz1Var.m143651a(c22644bValueAt.f160117X, c22644bValueAt.f160128j);
            }
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    @CallSuper
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f160040B = C16907C.TIME_UNSET;
        this.f160045G = 0;
        ((C21298ax) this.f160065a).m134105a();
        this.f160067b.m135208b();
        m142140b();
        for (int i3 = 0; i3 < this.f160069c.size(); i3++) {
            zz1 zz1Var = this.f160069c.valueAt(i3).f160113T;
            if (zz1Var != null) {
                zz1Var.m143648a();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f160068b0 = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        return new zt1().m143622b((C21435cx) h40Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:223:0x035a  */
    /* JADX WARN: Code duplicated, block: B:507:0x0839  */
    /* JADX WARN: Code duplicated, block: B:512:0x0850  */
    /* JADX WARN: Code duplicated, block: B:513:0x0852  */
    /* JADX WARN: Code duplicated, block: B:516:0x085f  */
    /* JADX WARN: Code duplicated, block: B:517:0x0871  */
    /* JADX WARN: Code duplicated, block: B:519:0x0877  */
    /* JADX WARN: Code duplicated, block: B:521:0x087b  */
    /* JADX WARN: Code duplicated, block: B:523:0x0880  */
    /* JADX WARN: Code duplicated, block: B:526:0x0888  */
    /* JADX WARN: Code duplicated, block: B:528:0x088d  */
    /* JADX WARN: Code duplicated, block: B:531:0x0894  */
    /* JADX WARN: Code duplicated, block: B:534:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:537:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:539:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:559:0x0976  */
    /* JADX WARN: Code duplicated, block: B:561:0x0984  */
    /* JADX WARN: Code duplicated, block: B:564:0x0989  */
    /* JADX WARN: Code duplicated, block: B:566:0x0991  */
    /* JADX WARN: Code duplicated, block: B:567:0x099e  */
    /* JADX WARN: Code duplicated, block: B:570:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:589:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:591:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:593:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:609:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:86:0x019e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.yandex.mobile.ads.impl.vp0$b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @CallSuper
    /* JADX INFO: renamed from: b */
    protected final void m142170b(int i3) throws ga1 {
        byte b3;
        int i4;
        List<byte[]> list;
        int i5;
        String str;
        List<byte[]> list2;
        List<byte[]> list3;
        ?? r15;
        Pair pair;
        String str2;
        List<byte[]> listM143217a;
        List<byte[]> listSingletonList;
        String str3;
        List<byte[]> list4;
        List<byte[]> list5;
        List<byte[]> list6;
        List<byte[]> list7;
        byte[] bArr;
        String str4;
        int i6;
        k80.C21912a c21912a;
        int i7;
        int i8;
        int i9;
        float f3;
        C21744ho c21744ho;
        String str5;
        int iIntValue;
        int i10;
        Map<String, Integer> map;
        byte[] bArr2;
        int i11;
        int i12;
        int i13;
        String str6;
        t00 t00VarM140916a;
        List<byte[]> list8;
        lq1 c22017b;
        int i14;
        i40 i40Var = this.f160068b0;
        if (i40Var == null) {
            throw new IllegalStateException();
        }
        if (i3 == 160) {
            if (this.f160045G != 2) {
                return;
            }
            C22644b c22644b = this.f160069c.get(this.f160051M);
            c22644b.f160117X.getClass();
            if (this.f160056R > 0 && "A_OPUS".equals(c22644b.f160120b)) {
                this.f160080n.m134757a(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f160056R).array());
            }
            int i15 = 0;
            for (int i16 = 0; i16 < this.f160049K; i16++) {
                i15 += this.f160050L[i16];
            }
            int i17 = 0;
            while (i17 < this.f160049K) {
                long j3 = this.f160046H + ((long) ((c22644b.f160123e * i17) / 1000));
                int i18 = this.f160053O;
                if (i17 == 0 && !this.f160055Q) {
                    i18 |= 1;
                }
                int i19 = this.f160050L[i17];
                int i20 = i15 - i19;
                m142136a(c22644b, j3, i18, i19, i20);
                i17++;
                i15 = i20;
            }
            this.f160045G = 0;
            return;
        }
        if (i3 != 174) {
            if (i3 == 19899) {
                int i21 = this.f160089w;
                if (i21 != -1) {
                    long j4 = this.f160090x;
                    if (j4 != -1) {
                        if (i21 == 475249515) {
                            this.f160092z = j4;
                            return;
                        }
                        return;
                    }
                }
                throw ga1.m136630a("Mandatory element SeekID or SeekPosition not found", (Exception) null);
            }
            if (i3 == 25152) {
                m142133a(i3);
                C22644b c22644b2 = this.f160087u;
                if (c22644b2.f160126h) {
                    ty1.C22530a c22530a = c22644b2.f160128j;
                    if (c22530a == null) {
                        throw ga1.m136630a("Encrypted Track found but ContentEncKeyID was not found", (Exception) null);
                    }
                    c22644b2.f160130l = new DrmInitData(new DrmInitData.SchemeData(C22074mk.f155557a, null, "video/webm", c22530a.f159027b));
                    return;
                }
                return;
            }
            if (i3 == 28032) {
                m142133a(i3);
                C22644b c22644b3 = this.f160087u;
                if (c22644b3.f160126h && c22644b3.f160127i != null) {
                    throw ga1.m136630a("Combining encryption and compression is not supported", (Exception) null);
                }
                return;
            }
            if (i3 == 357149030) {
                if (this.f160084r == C16907C.TIME_UNSET) {
                    this.f160084r = 1000000L;
                }
                long j5 = this.f160085s;
                if (j5 != C16907C.TIME_UNSET) {
                    this.f160086t = m142132a(j5);
                    return;
                }
                return;
            }
            if (i3 == 374648427) {
                if (this.f160069c.size() == 0) {
                    throw ga1.m136630a("No valid tracks were found", (Exception) null);
                }
                this.f160068b0.mo135628a();
                return;
            }
            if (i3 != 475249515) {
                return;
            }
            if (!this.f160088v) {
                qo0 qo0Var = this.f160041C;
                qo0 qo0Var2 = this.f160042D;
                if (this.f160083q == -1 || this.f160086t == C16907C.TIME_UNSET || qo0Var == null || qo0Var.m140104a() == 0 || qo0Var2 == null || qo0Var2.m140104a() != qo0Var.m140104a()) {
                    c22017b = new lq1.C22017b(this.f160086t, 0L);
                } else {
                    int iM140104a = qo0Var.m140104a();
                    int[] iArrCopyOf = new int[iM140104a];
                    long[] jArrCopyOf = new long[iM140104a];
                    long[] jArrCopyOf2 = new long[iM140104a];
                    long[] jArrCopyOf3 = new long[iM140104a];
                    for (int i22 = 0; i22 < iM140104a; i22++) {
                        jArrCopyOf3[i22] = qo0Var.m140105a(i22);
                        jArrCopyOf[i22] = qo0Var2.m140105a(i22) + this.f160083q;
                    }
                    int i23 = 0;
                    while (true) {
                        i14 = iM140104a - 1;
                        if (i23 >= i14) {
                            break;
                        }
                        int i24 = i23 + 1;
                        iArrCopyOf[i23] = (int) (jArrCopyOf[i24] - jArrCopyOf[i23]);
                        jArrCopyOf2[i23] = jArrCopyOf3[i24] - jArrCopyOf3[i23];
                        i23 = i24;
                    }
                    iArrCopyOf[i14] = (int) ((this.f160083q + this.f160082p) - jArrCopyOf[i14]);
                    long j6 = this.f160086t - jArrCopyOf3[i14];
                    jArrCopyOf2[i14] = j6;
                    if (j6 <= 0) {
                        oo0.m139506d("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j6);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i14);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i14);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i14);
                    }
                    c22017b = new C21619fm(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                i40Var.mo135629a(c22017b);
                this.f160088v = true;
            }
            this.f160041C = null;
            this.f160042D = null;
            return;
        }
        ?? r2 = this.f160087u;
        if (r2 == 0) {
            throw new IllegalStateException();
        }
        String str7 = r2.f160120b;
        if (str7 == null) {
            throw ga1.m136630a("CodecId is missing in TrackEntry element", (Exception) null);
        }
        switch (str7.hashCode()) {
            case -2095576542:
                if (str7.equals("V_MPEG4/ISO/AP")) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                break;
            case -2095575984:
                if (str7.equals("V_MPEG4/ISO/SP")) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                break;
            case -1985379776:
                if (str7.equals("A_MS/ACM")) {
                    b3 = 2;
                } else {
                    b3 = -1;
                }
                break;
            case -1784763192:
                if (str7.equals("A_TRUEHD")) {
                    b3 = 3;
                } else {
                    b3 = -1;
                }
                break;
            case -1730367663:
                if (str7.equals("A_VORBIS")) {
                    b3 = 4;
                } else {
                    b3 = -1;
                }
                break;
            case -1482641358:
                if (str7.equals("A_MPEG/L2")) {
                    b3 = 5;
                } else {
                    b3 = -1;
                }
                break;
            case -1482641357:
                if (str7.equals("A_MPEG/L3")) {
                    b3 = 6;
                } else {
                    b3 = -1;
                }
                break;
            case -1373388978:
                if (str7.equals("V_MS/VFW/FOURCC")) {
                    b3 = 7;
                } else {
                    b3 = -1;
                }
                break;
            case -933872740:
                if (str7.equals("S_DVBSUB")) {
                    b3 = 8;
                } else {
                    b3 = -1;
                }
                break;
            case -538363189:
                if (str7.equals("V_MPEG4/ISO/ASP")) {
                    b3 = 9;
                } else {
                    b3 = -1;
                }
                break;
            case -538363109:
                if (str7.equals("V_MPEG4/ISO/AVC")) {
                    b3 = 10;
                } else {
                    b3 = -1;
                }
                break;
            case -425012669:
                if (str7.equals("S_VOBSUB")) {
                    b3 = Ascii.f52493VT;
                } else {
                    b3 = -1;
                }
                break;
            case -356037306:
                if (str7.equals("A_DTS/LOSSLESS")) {
                    b3 = Ascii.f52482FF;
                } else {
                    b3 = -1;
                }
                break;
            case 62923557:
                if (str7.equals("A_AAC")) {
                    b3 = Ascii.f52480CR;
                } else {
                    b3 = -1;
                }
                break;
            case 62923603:
                if (str7.equals("A_AC3")) {
                    b3 = Ascii.f52490SO;
                } else {
                    b3 = -1;
                }
                break;
            case 62927045:
                if (str7.equals("A_DTS")) {
                    b3 = Ascii.f52489SI;
                } else {
                    b3 = -1;
                }
                break;
            case 82318131:
                if (str7.equals("V_AV1")) {
                    b3 = Ascii.DLE;
                } else {
                    b3 = -1;
                }
                break;
            case 82338133:
                if (str7.equals("V_VP8")) {
                    b3 = 17;
                } else {
                    b3 = -1;
                }
                break;
            case 82338134:
                if (str7.equals("V_VP9")) {
                    b3 = Ascii.DC2;
                } else {
                    b3 = -1;
                }
                break;
            case 99146302:
                if (str7.equals("S_HDMV/PGS")) {
                    b3 = 19;
                } else {
                    b3 = -1;
                }
                break;
            case 444813526:
                if (str7.equals("V_THEORA")) {
                    b3 = Ascii.DC4;
                } else {
                    b3 = -1;
                }
                break;
            case 542569478:
                if (str7.equals("A_DTS/EXPRESS")) {
                    b3 = Ascii.NAK;
                } else {
                    b3 = -1;
                }
                break;
            case 635596514:
                if (str7.equals("A_PCM/FLOAT/IEEE")) {
                    b3 = Ascii.SYN;
                } else {
                    b3 = -1;
                }
                break;
            case 725948237:
                if (str7.equals("A_PCM/INT/BIG")) {
                    b3 = Ascii.ETB;
                } else {
                    b3 = -1;
                }
                break;
            case 725957860:
                if (str7.equals("A_PCM/INT/LIT")) {
                    b3 = Ascii.CAN;
                } else {
                    b3 = -1;
                }
                break;
            case 738597099:
                if (str7.equals("S_TEXT/ASS")) {
                    b3 = Ascii.f52481EM;
                } else {
                    b3 = -1;
                }
                break;
            case 855502857:
                if (str7.equals("V_MPEGH/ISO/HEVC")) {
                    b3 = Ascii.SUB;
                } else {
                    b3 = -1;
                }
                break;
            case 1045209816:
                if (str7.equals("S_TEXT/WEBVTT")) {
                    b3 = Ascii.ESC;
                } else {
                    b3 = -1;
                }
                break;
            case 1422270023:
                if (str7.equals("S_TEXT/UTF8")) {
                    b3 = Ascii.f52483FS;
                } else {
                    b3 = -1;
                }
                break;
            case 1809237540:
                if (str7.equals("V_MPEG2")) {
                    b3 = Ascii.f52484GS;
                } else {
                    b3 = -1;
                }
                break;
            case 1950749482:
                if (str7.equals("A_EAC3")) {
                    b3 = Ascii.f52488RS;
                } else {
                    b3 = -1;
                }
                break;
            case 1950789798:
                if (str7.equals("A_FLAC")) {
                    b3 = Ascii.f52492US;
                } else {
                    b3 = -1;
                }
                break;
            case 1951062397:
                if (str7.equals("A_OPUS")) {
                    b3 = 32;
                } else {
                    b3 = -1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
                int i25 = r2.f160121c;
                String str8 = MimeTypes.AUDIO_RAW;
                switch (str7) {
                    case "V_MPEG4/ISO/AP":
                    case "V_MPEG4/ISO/SP":
                    case "V_MPEG4/ISO/ASP":
                        byte[] bArr3 = r2.f160129k;
                        str8 = MimeTypes.VIDEO_MP4V;
                        List<byte[]> listSingletonList2 = bArr3 == null ? null : Collections.singletonList(bArr3);
                        i5 = -1;
                        list2 = listSingletonList2;
                        i4 = -1;
                        list = list2;
                        str = null;
                        list7 = list;
                        bArr = r2.f160107N;
                        if (bArr != null && (t00VarM140916a = t00.m140916a(new ca1(bArr))) != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r9 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i26 = r9 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        } else if (xv0.m142846f(str4)) {
                            if (r2.f160135q == 0) {
                                i12 = r2.f160133o;
                                i8 = -1;
                                if (i12 == -1) {
                                    i12 = r2.f160131m;
                                }
                                r2.f160133o = i12;
                                i13 = r2.f160134p;
                                if (i13 == -1) {
                                    i13 = r2.f160132n;
                                }
                                r2.f160134p = i13;
                            } else {
                                i8 = -1;
                            }
                            i9 = r2.f160133o;
                            if (i9 != i8 || (i11 = r2.f160134p) == i8) {
                                f3 = -1.0f;
                            } else {
                                f3 = (r2.f160132n * i9) / (r2.f160131m * i11);
                            }
                            if (r2.f160142x) {
                                if (r2.f160097D != -1.0f || r2.f160098E == -1.0f || r2.f160099F == -1.0f || r2.f160100G == -1.0f || r2.f160101H == -1.0f || r2.f160102I == -1.0f || r2.f160103J == -1.0f || r2.f160104K == -1.0f || r2.f160105L == -1.0f || r2.f160106M == -1.0f) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = new byte[25];
                                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                    byteBufferOrder.put((byte) 0);
                                    byteBufferOrder.putShort((short) ((r2.f160097D * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160098E * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160099F * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160100G * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160101H * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160102I * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160103J * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) ((r2.f160104K * 50000.0f) + 0.5f));
                                    byteBufferOrder.putShort((short) (r2.f160105L + 0.5f));
                                    byteBufferOrder.putShort((short) (r2.f160106M + 0.5f));
                                    byteBufferOrder.putShort((short) r2.f160095B);
                                    byteBufferOrder.putShort((short) r2.f160096C);
                                }
                                c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                            } else {
                                c21744ho = null;
                            }
                            str5 = r2.f160119a;
                            if (str5 != null) {
                                map = f160038h0;
                                if (map.containsKey(str5)) {
                                    iIntValue = map.get(r2.f160119a).intValue();
                                } else {
                                    iIntValue = -1;
                                }
                            } else {
                                iIntValue = -1;
                            }
                            if (r2.f160136r == 0 || Float.compare(r2.f160137s, 0.0f) != 0 || Float.compare(r2.f160138t, 0.0f) != 0) {
                                i10 = iIntValue;
                            } else if (Float.compare(r2.f160139u, 0.0f) == 0) {
                                i10 = 0;
                            } else if (Float.compare(r2.f160138t, 90.0f) == 0) {
                                i10 = 90;
                            } else if (Float.compare(r2.f160138t, -180.0f) == 0 || Float.compare(r2.f160138t, 180.0f) == 0) {
                                i10 = 180;
                            } else if (Float.compare(r2.f160138t, -90.0f) == 0) {
                                i10 = 270;
                            } else {
                                i10 = iIntValue;
                            }
                            c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4) && !MimeTypes.TEXT_SSA.equals(str4) && !MimeTypes.TEXT_VTT.equals(str4) && !MimeTypes.APPLICATION_VOBSUB.equals(str4) && !MimeTypes.APPLICATION_PGS.equals(str4) && !MimeTypes.APPLICATION_DVBSUBS.equals(str4)) {
                                throw ga1.m136630a("Unexpected MIME type.", (Exception) null);
                            }
                            i7 = 3;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null && !f160038h0.containsKey(str6)) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i26).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a;
                        ty1VarMo135627a.mo136066a(k80VarM138026a);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_MS/ACM":
                        ca1 ca1Var = new ca1(r2.m142177a(str7));
                        try {
                            int iM134777o = ca1Var.m134777o();
                            if (iM134777o != 1) {
                                if (iM134777o == 65534) {
                                    ca1Var.m134766e(24);
                                    long jM134778p = ca1Var.m134778p();
                                    UUID uuid = f160037g0;
                                    if (jM134778p != uuid.getMostSignificantBits() || ca1Var.m134778p() != uuid.getLeastSignificantBits()) {
                                    }
                                    str8 = MimeTypes.AUDIO_UNKNOWN;
                                    i5 = -1;
                                    list2 = listSingletonList2;
                                    i4 = -1;
                                    list = list2;
                                    str = null;
                                    list7 = list;
                                    bArr = r2.f160107N;
                                    if (bArr != null) {
                                        str = t00VarM140916a.f158548a;
                                        str8 = "video/dolby-vision";
                                    }
                                    str4 = str8;
                                    ?? r10 = r2.f160115V;
                                    if (r2.f160114U) {
                                        i6 = 2;
                                    } else {
                                        i6 = 0;
                                    }
                                    int i27 = r10 | i6;
                                    c21912a = new k80.C21912a();
                                    if (xv0.m142844d(str4)) {
                                        if (xv0.m142846f(str4)) {
                                            if (r2.f160135q == 0) {
                                                i12 = r2.f160133o;
                                                i8 = -1;
                                                if (i12 == -1) {
                                                    i12 = r2.f160131m;
                                                }
                                                r2.f160133o = i12;
                                                i13 = r2.f160134p;
                                                if (i13 == -1) {
                                                    i13 = r2.f160132n;
                                                }
                                                r2.f160134p = i13;
                                            } else {
                                                i8 = -1;
                                            }
                                            i9 = r2.f160133o;
                                            if (i9 != i8) {
                                                f3 = -1.0f;
                                            } else {
                                                f3 = -1.0f;
                                            }
                                            if (r2.f160142x) {
                                                if (r2.f160097D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                            } else {
                                                c21744ho = null;
                                            }
                                            str5 = r2.f160119a;
                                            if (str5 != null) {
                                                map = f160038h0;
                                                if (map.containsKey(str5)) {
                                                    iIntValue = map.get(r2.f160119a).intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r2.f160136r == 0) {
                                                i10 = iIntValue;
                                            } else {
                                                i10 = iIntValue;
                                            }
                                            c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                            i7 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                            }
                                            i7 = 3;
                                        }
                                        break;
                                    } else {
                                        c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                                        i7 = 1;
                                    }
                                    str6 = r2.f160119a;
                                    if (str6 != null) {
                                        c21912a.m138033c(r2.f160119a);
                                    }
                                    k80 k80VarM138026a2 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i27).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                                    ty1 ty1VarMo135627a2 = i40Var.mo135627a(r2.f160121c, i7);
                                    r2.f160117X = ty1VarMo135627a2;
                                    ty1VarMo135627a2.mo136066a(k80VarM138026a2);
                                    this.f160069c.put(r2.f160121c, (C22644b) r2);
                                    break;
                                }
                                oo0.m139506d("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                str8 = MimeTypes.AUDIO_UNKNOWN;
                                i5 = -1;
                                list2 = listSingletonList2;
                                i4 = -1;
                                list = list2;
                                str = null;
                                list7 = list;
                                bArr = r2.f160107N;
                                if (bArr != null) {
                                    str = t00VarM140916a.f158548a;
                                    str8 = "video/dolby-vision";
                                }
                                str4 = str8;
                                ?? r11 = r2.f160115V;
                                if (r2.f160114U) {
                                    i6 = 2;
                                } else {
                                    i6 = 0;
                                }
                                int i28 = r11 | i6;
                                c21912a = new k80.C21912a();
                                if (xv0.m142844d(str4)) {
                                    if (xv0.m142846f(str4)) {
                                        if (r2.f160135q == 0) {
                                            i12 = r2.f160133o;
                                            i8 = -1;
                                            if (i12 == -1) {
                                                i12 = r2.f160131m;
                                            }
                                            r2.f160133o = i12;
                                            i13 = r2.f160134p;
                                            if (i13 == -1) {
                                                i13 = r2.f160132n;
                                            }
                                            r2.f160134p = i13;
                                        } else {
                                            i8 = -1;
                                        }
                                        i9 = r2.f160133o;
                                        if (i9 != i8) {
                                            f3 = -1.0f;
                                        } else {
                                            f3 = -1.0f;
                                        }
                                        if (r2.f160142x) {
                                            if (r2.f160097D != -1.0f) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = null;
                                            }
                                            c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                        } else {
                                            c21744ho = null;
                                        }
                                        str5 = r2.f160119a;
                                        if (str5 != null) {
                                            map = f160038h0;
                                            if (map.containsKey(str5)) {
                                                iIntValue = map.get(r2.f160119a).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (r2.f160136r == 0) {
                                            i10 = iIntValue;
                                        } else {
                                            i10 = iIntValue;
                                        }
                                        c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                        i7 = 2;
                                    } else {
                                        if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                        }
                                        i7 = 3;
                                    }
                                    break;
                                } else {
                                    c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                                    i7 = 1;
                                }
                                str6 = r2.f160119a;
                                if (str6 != null) {
                                    c21912a.m138033c(r2.f160119a);
                                }
                                k80 k80VarM138026a3 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i28).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                                ty1 ty1VarMo135627a3 = i40Var.mo135627a(r2.f160121c, i7);
                                r2.f160117X = ty1VarMo135627a3;
                                ty1VarMo135627a3.mo136066a(k80VarM138026a3);
                                this.f160069c.put(r2.f160121c, (C22644b) r2);
                                break;
                            }
                            int iM141306b = u12.m141306b(r2.f160109P);
                            if (iM141306b == 0) {
                                oo0.m139506d("MatroskaExtractor", "Unsupported PCM bit depth: " + r2.f160109P + ". Setting mimeType to audio/x-unknown");
                                str8 = MimeTypes.AUDIO_UNKNOWN;
                                i5 = -1;
                                list2 = listSingletonList2;
                                i4 = -1;
                                list = list2;
                            } else {
                                i4 = iM141306b;
                                list = null;
                                i5 = -1;
                            }
                            str = null;
                            list7 = list;
                            bArr = r2.f160107N;
                            if (bArr != null) {
                                str = t00VarM140916a.f158548a;
                                str8 = "video/dolby-vision";
                            }
                            str4 = str8;
                            ?? r12 = r2.f160115V;
                            if (r2.f160114U) {
                                i6 = 2;
                            } else {
                                i6 = 0;
                            }
                            int i29 = r12 | i6;
                            c21912a = new k80.C21912a();
                            if (xv0.m142844d(str4)) {
                                if (xv0.m142846f(str4)) {
                                    if (r2.f160135q == 0) {
                                        i12 = r2.f160133o;
                                        i8 = -1;
                                        if (i12 == -1) {
                                            i12 = r2.f160131m;
                                        }
                                        r2.f160133o = i12;
                                        i13 = r2.f160134p;
                                        if (i13 == -1) {
                                            i13 = r2.f160132n;
                                        }
                                        r2.f160134p = i13;
                                    } else {
                                        i8 = -1;
                                    }
                                    i9 = r2.f160133o;
                                    if (i9 != i8) {
                                        f3 = -1.0f;
                                    } else {
                                        f3 = -1.0f;
                                    }
                                    if (r2.f160142x) {
                                        if (r2.f160097D != -1.0f) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = null;
                                        }
                                        c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                    } else {
                                        c21744ho = null;
                                    }
                                    str5 = r2.f160119a;
                                    if (str5 != null) {
                                        map = f160038h0;
                                        if (map.containsKey(str5)) {
                                            iIntValue = map.get(r2.f160119a).intValue();
                                        } else {
                                            iIntValue = -1;
                                        }
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (r2.f160136r == 0) {
                                        i10 = iIntValue;
                                    } else {
                                        i10 = iIntValue;
                                    }
                                    c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                    i7 = 2;
                                } else {
                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                    }
                                    i7 = 3;
                                }
                                break;
                            } else {
                                c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                                i7 = 1;
                            }
                            str6 = r2.f160119a;
                            if (str6 != null) {
                                c21912a.m138033c(r2.f160119a);
                            }
                            k80 k80VarM138026a4 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i29).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                            ty1 ty1VarMo135627a4 = i40Var.mo135627a(r2.f160121c, i7);
                            r2.f160117X = ty1VarMo135627a4;
                            ty1VarMo135627a4.mo136066a(k80VarM138026a4);
                            this.f160069c.put(r2.f160121c, (C22644b) r2);
                            break;
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            throw ga1.m136630a("Error parsing MS/ACM codec private", (Exception) null);
                        }
                        break;
                    case "A_TRUEHD":
                        r2.f160113T = new zz1();
                        str8 = MimeTypes.AUDIO_TRUEHD;
                        i5 = -1;
                        list2 = listSingletonList2;
                        i4 = -1;
                        list = list2;
                        str = null;
                        list7 = list;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r13 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i210 = r13 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a5 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i210).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a5 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a5;
                        ty1VarMo135627a5.mo136066a(k80VarM138026a5);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_VORBIS":
                        byte[] bArrM142177a = r2.m142177a(str7);
                        try {
                            try {
                                if (bArrM142177a[0] != 2) {
                                    throw ga1.m136630a("Error parsing vorbis codec private", (Exception) null);
                                }
                                int i30 = 0;
                                int i31 = 1;
                                while (true) {
                                    int i32 = bArrM142177a[i31] & 255;
                                    if (i32 != 255) {
                                        int i33 = i31 + 1;
                                        int i34 = i30 + i32;
                                        int i35 = 0;
                                        while (true) {
                                            int i36 = bArrM142177a[i33] & 255;
                                            if (i36 != 255) {
                                                int i37 = i33 + 1;
                                                int i38 = i35 + i36;
                                                if (bArrM142177a[i37] != 1) {
                                                    throw ga1.m136630a("Error parsing vorbis codec private", (Exception) null);
                                                }
                                                byte[] bArr4 = new byte[i34];
                                                System.arraycopy(bArrM142177a, i37, bArr4, 0, i34);
                                                int i39 = i37 + i34;
                                                if (bArrM142177a[i39] != 3) {
                                                    throw ga1.m136630a("Error parsing vorbis codec private", (Exception) null);
                                                }
                                                int i40 = i39 + i38;
                                                if (bArrM142177a[i40] != 5) {
                                                    throw ga1.m136630a("Error parsing vorbis codec private", (Exception) null);
                                                }
                                                byte[] bArr5 = new byte[bArrM142177a.length - i40];
                                                System.arraycopy(bArrM142177a, i40, bArr5, 0, bArrM142177a.length - i40);
                                                ArrayList arrayList = new ArrayList(2);
                                                arrayList.add(bArr4);
                                                arrayList.add(bArr5);
                                                str8 = MimeTypes.AUDIO_VORBIS;
                                                i5 = Segment.SIZE;
                                                list2 = arrayList;
                                                i4 = -1;
                                                list = list2;
                                                str = null;
                                                list7 = list;
                                                bArr = r2.f160107N;
                                                if (bArr != null) {
                                                    str = t00VarM140916a.f158548a;
                                                    str8 = "video/dolby-vision";
                                                }
                                                str4 = str8;
                                                ?? r14 = r2.f160115V;
                                                if (r2.f160114U) {
                                                    i6 = 2;
                                                } else {
                                                    i6 = 0;
                                                }
                                                int i211 = r14 | i6;
                                                c21912a = new k80.C21912a();
                                                if (xv0.m142844d(str4)) {
                                                    c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                                                    i7 = 1;
                                                } else if (xv0.m142846f(str4)) {
                                                    if (r2.f160135q == 0) {
                                                        i12 = r2.f160133o;
                                                        i8 = -1;
                                                        if (i12 == -1) {
                                                            i12 = r2.f160131m;
                                                        }
                                                        r2.f160133o = i12;
                                                        i13 = r2.f160134p;
                                                        if (i13 == -1) {
                                                            i13 = r2.f160132n;
                                                        }
                                                        r2.f160134p = i13;
                                                    } else {
                                                        i8 = -1;
                                                    }
                                                    i9 = r2.f160133o;
                                                    if (i9 != i8) {
                                                        f3 = -1.0f;
                                                    } else {
                                                        f3 = -1.0f;
                                                    }
                                                    if (r2.f160142x) {
                                                        if (r2.f160097D != -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = null;
                                                        }
                                                        c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                                    } else {
                                                        c21744ho = null;
                                                    }
                                                    str5 = r2.f160119a;
                                                    if (str5 != null) {
                                                        map = f160038h0;
                                                        if (map.containsKey(str5)) {
                                                            iIntValue = map.get(r2.f160119a).intValue();
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (r2.f160136r == 0) {
                                                        i10 = iIntValue;
                                                    } else {
                                                        i10 = iIntValue;
                                                    }
                                                    c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                                    i7 = 2;
                                                } else {
                                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                                    }
                                                    i7 = 3;
                                                }
                                                str6 = r2.f160119a;
                                                if (str6 != null) {
                                                    c21912a.m138033c(r2.f160119a);
                                                }
                                                k80 k80VarM138026a6 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i211).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                                                ty1 ty1VarMo135627a6 = i40Var.mo135627a(r2.f160121c, i7);
                                                r2.f160117X = ty1VarMo135627a6;
                                                ty1VarMo135627a6.mo136066a(k80VarM138026a6);
                                                this.f160069c.put(r2.f160121c, (C22644b) r2);
                                            } else {
                                                i35 += 255;
                                                i33++;
                                            }
                                        }
                                    } else {
                                        i30 += 255;
                                        i31++;
                                    }
                                    break;
                                }
                            } catch (ArrayIndexOutOfBoundsException unused2) {
                            }
                        } catch (ArrayIndexOutOfBoundsException unused3) {
                            r2 = 0;
                        }
                        throw ga1.m136630a("Error parsing vorbis codec private", (Exception) r2);
                    case "A_MPEG/L2":
                        str8 = MimeTypes.AUDIO_MPEG_L2;
                        list3 = null;
                        i5 = 4096;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r16 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i212 = r16 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a7 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i212).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a7 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a7;
                        ty1VarMo135627a7.mo136066a(k80VarM138026a7);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_MPEG/L3":
                        str8 = MimeTypes.AUDIO_MPEG;
                        list3 = null;
                        i5 = 4096;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r17 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i213 = r17 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a8 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i213).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a8 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a8;
                        ty1VarMo135627a8.mo136066a(k80VarM138026a8);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_MS/VFW/FOURCC":
                        ca1 ca1Var2 = new ca1(r2.m142177a(str7));
                        try {
                            ca1Var2.m134768f(16);
                            long jM134776n = ca1Var2.m134776n();
                            try {
                                if (jM134776n != 1482049860) {
                                    if (jM134776n != 859189832) {
                                        if (jM134776n == 826496599) {
                                            int iM134763d = ca1Var2.m134763d() + 20;
                                            byte[] bArrM134762c = ca1Var2.m134762c();
                                            while (true) {
                                                if (iM134763d >= bArrM134762c.length - 4) {
                                                    throw ga1.m136630a("Failed to find FourCC VC1 initialization data", (Exception) null);
                                                }
                                                if (bArrM134762c[iM134763d] == 0 && bArrM134762c[iM134763d + 1] == 0 && bArrM134762c[iM134763d + 2] == 1) {
                                                    if (bArrM134762c[iM134763d + 3] == 15) {
                                                        pair = new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArrM134762c, iM134763d, bArrM134762c.length)));
                                                    }
                                                }
                                                iM134763d++;
                                            }
                                        } else {
                                            oo0.m139506d("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                            str2 = null;
                                            pair = new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                                        }
                                        str8 = (String) pair.first;
                                        str = str2;
                                        list5 = (List) pair.second;
                                        i5 = -1;
                                        i4 = -1;
                                        list8 = list5;
                                        list7 = list8;
                                        bArr = r2.f160107N;
                                        if (bArr != null) {
                                            str = t00VarM140916a.f158548a;
                                            str8 = "video/dolby-vision";
                                        }
                                        str4 = str8;
                                        ?? r18 = r2.f160115V;
                                        if (r2.f160114U) {
                                            i6 = 2;
                                        } else {
                                            i6 = 0;
                                        }
                                        int i214 = r18 | i6;
                                        c21912a = new k80.C21912a();
                                        if (xv0.m142844d(str4)) {
                                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                                            i7 = 1;
                                        } else if (xv0.m142846f(str4)) {
                                            if (r2.f160135q == 0) {
                                                i12 = r2.f160133o;
                                                i8 = -1;
                                                if (i12 == -1) {
                                                    i12 = r2.f160131m;
                                                }
                                                r2.f160133o = i12;
                                                i13 = r2.f160134p;
                                                if (i13 == -1) {
                                                    i13 = r2.f160132n;
                                                }
                                                r2.f160134p = i13;
                                            } else {
                                                i8 = -1;
                                            }
                                            i9 = r2.f160133o;
                                            if (i9 != i8) {
                                                f3 = -1.0f;
                                            } else {
                                                f3 = -1.0f;
                                            }
                                            if (r2.f160142x) {
                                                if (r2.f160097D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                            } else {
                                                c21744ho = null;
                                            }
                                            str5 = r2.f160119a;
                                            if (str5 != null) {
                                                map = f160038h0;
                                                if (map.containsKey(str5)) {
                                                    iIntValue = map.get(r2.f160119a).intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (r2.f160136r == 0) {
                                                i10 = iIntValue;
                                            } else {
                                                i10 = iIntValue;
                                            }
                                            c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                            i7 = 2;
                                        } else {
                                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                            }
                                            i7 = 3;
                                        }
                                        str6 = r2.f160119a;
                                        if (str6 != null) {
                                            c21912a.m138033c(r2.f160119a);
                                        }
                                        k80 k80VarM138026a9 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i214).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                                        ty1 ty1VarMo135627a9 = i40Var.mo135627a(r2.f160121c, i7);
                                        r2.f160117X = ty1VarMo135627a9;
                                        ty1VarMo135627a9.mo136066a(k80VarM138026a9);
                                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                                        break;
                                    } else {
                                        try {
                                            pair = new Pair(MimeTypes.VIDEO_H263, null);
                                        } catch (ArrayIndexOutOfBoundsException unused4) {
                                            r15 = 0;
                                            throw ga1.m136630a("Error parsing FourCC private data", (Exception) r15);
                                        }
                                    }
                                    break;
                                } else {
                                    pair = new Pair("video/divx", null);
                                }
                                str2 = null;
                                str8 = (String) pair.first;
                                str = str2;
                                list5 = (List) pair.second;
                                i5 = -1;
                                i4 = -1;
                                list8 = list5;
                                list7 = list8;
                                bArr = r2.f160107N;
                                if (bArr != null) {
                                    str = t00VarM140916a.f158548a;
                                    str8 = "video/dolby-vision";
                                }
                                str4 = str8;
                                ?? r19 = r2.f160115V;
                                if (r2.f160114U) {
                                    i6 = 2;
                                } else {
                                    i6 = 0;
                                }
                                int i215 = r19 | i6;
                                c21912a = new k80.C21912a();
                                if (xv0.m142844d(str4)) {
                                    if (xv0.m142846f(str4)) {
                                        if (r2.f160135q == 0) {
                                            i12 = r2.f160133o;
                                            i8 = -1;
                                            if (i12 == -1) {
                                                i12 = r2.f160131m;
                                            }
                                            r2.f160133o = i12;
                                            i13 = r2.f160134p;
                                            if (i13 == -1) {
                                                i13 = r2.f160132n;
                                            }
                                            r2.f160134p = i13;
                                        } else {
                                            i8 = -1;
                                        }
                                        i9 = r2.f160133o;
                                        if (i9 != i8) {
                                            f3 = -1.0f;
                                        } else {
                                            f3 = -1.0f;
                                        }
                                        if (r2.f160142x) {
                                            if (r2.f160097D != -1.0f) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = null;
                                            }
                                            c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                        } else {
                                            c21744ho = null;
                                        }
                                        str5 = r2.f160119a;
                                        if (str5 != null) {
                                            map = f160038h0;
                                            if (map.containsKey(str5)) {
                                                iIntValue = map.get(r2.f160119a).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (r2.f160136r == 0) {
                                            i10 = iIntValue;
                                        } else {
                                            i10 = iIntValue;
                                        }
                                        c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                        i7 = 2;
                                    } else {
                                        if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                        }
                                        i7 = 3;
                                    }
                                    break;
                                } else {
                                    c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                                    i7 = 1;
                                }
                                str6 = r2.f160119a;
                                if (str6 != null) {
                                    c21912a.m138033c(r2.f160119a);
                                }
                                k80 k80VarM138026a10 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i215).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                                ty1 ty1VarMo135627a10 = i40Var.mo135627a(r2.f160121c, i7);
                                r2.f160117X = ty1VarMo135627a10;
                                ty1VarMo135627a10.mo136066a(k80VarM138026a10);
                                this.f160069c.put(r2.f160121c, (C22644b) r2);
                                break;
                            } catch (ArrayIndexOutOfBoundsException unused5) {
                            }
                        } catch (ArrayIndexOutOfBoundsException unused6) {
                            r15 = 0;
                        }
                        break;
                    case "S_DVBSUB":
                        byte[] bArr6 = new byte[4];
                        System.arraycopy(r2.m142177a(str7), 0, bArr6, 0, 4);
                        listM143217a = yf0.m143217a(bArr6);
                        str8 = MimeTypes.APPLICATION_DVBSUBS;
                        list6 = listM143217a;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r110 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i216 = r110 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a11 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i216).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a11 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a11;
                        ty1VarMo135627a11.mo136066a(k80VarM138026a11);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_MPEG4/ISO/AVC":
                        C22244pg c22244pgM139790a = C22244pg.m139790a(new ca1(r2.m142177a(str7)));
                        listSingletonList = c22244pgM139790a.f156708a;
                        r2.f160118Y = c22244pgM139790a.f156709b;
                        str3 = c22244pgM139790a.f156713f;
                        str8 = "video/avc";
                        str = str3;
                        list5 = listSingletonList;
                        i5 = -1;
                        i4 = -1;
                        list8 = list5;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r111 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i217 = r111 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a12 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i217).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a12 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a12;
                        ty1VarMo135627a12.mo136066a(k80VarM138026a12);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "S_VOBSUB":
                        listM143217a = yf0.m143217a(r2.m142177a(str7));
                        str8 = MimeTypes.APPLICATION_VOBSUB;
                        list6 = listM143217a;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r112 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i218 = r112 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a13 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i218).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a13 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a13;
                        ty1VarMo135627a13.mo136066a(k80VarM138026a13);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_DTS/LOSSLESS":
                        str8 = MimeTypes.AUDIO_DTS_HD;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r113 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i219 = r113 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a14 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i219).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a14 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a14;
                        ty1VarMo135627a14.mo136066a(k80VarM138026a14);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_AAC":
                        listSingletonList = Collections.singletonList(r2.m142177a(str7));
                        byte[] bArr7 = r2.f160129k;
                        C21512e.a aVarM135620a = C21512e.m135620a(new ba1(bArr7.length, bArr7), false);
                        r2.f160110Q = aVarM135620a.f151769a;
                        r2.f160108O = aVarM135620a.f151770b;
                        str3 = aVarM135620a.f151771c;
                        str8 = MimeTypes.AUDIO_AAC;
                        str = str3;
                        list5 = listSingletonList;
                        i5 = -1;
                        i4 = -1;
                        list8 = list5;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r114 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2110 = r114 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a15 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2110).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a15 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a15;
                        ty1VarMo135627a15.mo136066a(k80VarM138026a15);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_AC3":
                        str8 = MimeTypes.AUDIO_AC3;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r115 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2111 = r115 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a16 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2111).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a16 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a16;
                        ty1VarMo135627a16.mo136066a(k80VarM138026a16);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_DTS":
                    case "A_DTS/EXPRESS":
                        str8 = MimeTypes.AUDIO_DTS;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r116 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2112 = r116 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a17 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2112).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a17 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a17;
                        ty1VarMo135627a17.mo136066a(k80VarM138026a17);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_AV1":
                        str8 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r117 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2113 = r117 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a18 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2113).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a18 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a18;
                        ty1VarMo135627a18.mo136066a(k80VarM138026a18);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_VP8":
                        str8 = MimeTypes.VIDEO_VP8;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r118 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2114 = r118 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a19 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2114).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a19 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a19;
                        ty1VarMo135627a19.mo136066a(k80VarM138026a19);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_VP9":
                        str8 = MimeTypes.VIDEO_VP9;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r119 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2115 = r119 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a110 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2115).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a110 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a110;
                        ty1VarMo135627a110.mo136066a(k80VarM138026a110);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "S_HDMV/PGS":
                        str8 = MimeTypes.APPLICATION_PGS;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1110 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2116 = r1110 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a111 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2116).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a111 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a111;
                        ty1VarMo135627a111.mo136066a(k80VarM138026a111);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_THEORA":
                        str8 = MimeTypes.VIDEO_UNKNOWN;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1111 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2117 = r1111 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a112 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2117).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a112 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a112;
                        ty1VarMo135627a112.mo136066a(k80VarM138026a112);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_PCM/FLOAT/IEEE":
                        if (r2.f160109P == 32) {
                            list4 = null;
                            i5 = -1;
                            i4 = 4;
                        } else {
                            oo0.m139506d("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + r2.f160109P + ". Setting mimeType to audio/x-unknown");
                            str8 = MimeTypes.AUDIO_UNKNOWN;
                            list6 = null;
                            i5 = -1;
                            list3 = list6;
                            i4 = -1;
                            list4 = list3;
                        }
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1112 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2118 = r1112 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a113 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2118).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a113 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a113;
                        ty1VarMo135627a113.mo136066a(k80VarM138026a113);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_PCM/INT/BIG":
                        int i41 = r2.f160109P;
                        if (i41 == 8) {
                            list4 = null;
                            i5 = -1;
                            i4 = 3;
                        } else if (i41 == 16) {
                            list4 = null;
                            i5 = -1;
                            i4 = DriveFile.MODE_READ_ONLY;
                        } else {
                            oo0.m139506d("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + r2.f160109P + ". Setting mimeType to audio/x-unknown");
                            str8 = MimeTypes.AUDIO_UNKNOWN;
                            list6 = null;
                            i5 = -1;
                            list3 = list6;
                            i4 = -1;
                            list4 = list3;
                        }
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1113 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i2119 = r1113 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a114 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i2119).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a114 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a114;
                        ty1VarMo135627a114.mo136066a(k80VarM138026a114);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_PCM/INT/LIT":
                        int iM141306b2 = u12.m141306b(r2.f160109P);
                        if (iM141306b2 == 0) {
                            oo0.m139506d("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + r2.f160109P + ". Setting mimeType to audio/x-unknown");
                            str8 = MimeTypes.AUDIO_UNKNOWN;
                            list6 = null;
                            i5 = -1;
                            list3 = list6;
                            i4 = -1;
                            list4 = list3;
                        } else {
                            i4 = iM141306b2;
                            list4 = null;
                            i5 = -1;
                        }
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1114 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21110 = r1114 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a115 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21110).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a115 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a115;
                        ty1VarMo135627a115.mo136066a(k80VarM138026a115);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "S_TEXT/ASS":
                        listM143217a = yf0.m143218a(f160034d0, r2.m142177a(str7));
                        str8 = MimeTypes.TEXT_SSA;
                        list6 = listM143217a;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1115 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21111 = r1115 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a116 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21111).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a116 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a116;
                        ty1VarMo135627a116.mo136066a(k80VarM138026a116);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_MPEGH/ISO/HEVC":
                        qb0 qb0VarM140018a = qb0.m140018a(new ca1(r2.m142177a(str7)));
                        listSingletonList = qb0VarM140018a.f157233a;
                        r2.f160118Y = qb0VarM140018a.f157234b;
                        str3 = qb0VarM140018a.f157236d;
                        str8 = "video/hevc";
                        str = str3;
                        list5 = listSingletonList;
                        i5 = -1;
                        i4 = -1;
                        list8 = list5;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1116 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21112 = r1116 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a117 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21112).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a117 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a117;
                        ty1VarMo135627a117.mo136066a(k80VarM138026a117);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "S_TEXT/WEBVTT":
                        str8 = MimeTypes.TEXT_VTT;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1117 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21113 = r1117 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a118 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21113).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a118 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a118;
                        ty1VarMo135627a118.mo136066a(k80VarM138026a118);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "S_TEXT/UTF8":
                        str8 = MimeTypes.APPLICATION_SUBRIP;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1118 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21114 = r1118 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a119 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21114).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a119 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a119;
                        ty1VarMo135627a119.mo136066a(k80VarM138026a119);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "V_MPEG2":
                        str8 = MimeTypes.VIDEO_MPEG2;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r1119 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21115 = r1119 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a1110 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21115).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a1110 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a1110;
                        ty1VarMo135627a1110.mo136066a(k80VarM138026a1110);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_EAC3":
                        str8 = MimeTypes.AUDIO_E_AC3;
                        list6 = null;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r11110 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21116 = r11110 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a1111 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21116).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a1111 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a1111;
                        ty1VarMo135627a1111.mo136066a(k80VarM138026a1111);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_FLAC":
                        listM143217a = Collections.singletonList(r2.m142177a(str7));
                        str8 = MimeTypes.AUDIO_FLAC;
                        list6 = listM143217a;
                        i5 = -1;
                        list3 = list6;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r11111 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21117 = r11111 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a1112 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21117).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a1112 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a1112;
                        ty1VarMo135627a1112.mo136066a(k80VarM138026a1112);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    case "A_OPUS":
                        ArrayList arrayList2 = new ArrayList(3);
                        arrayList2.add(r2.m142177a(r2.f160120b));
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        arrayList2.add(byteBufferAllocate.order(byteOrder).putLong(r2.f160111R).array());
                        arrayList2.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r2.f160112S).array());
                        str8 = MimeTypes.AUDIO_OPUS;
                        i5 = 5760;
                        list3 = arrayList2;
                        i4 = -1;
                        list4 = list3;
                        str = null;
                        list8 = list4;
                        list7 = list8;
                        bArr = r2.f160107N;
                        if (bArr != null) {
                            str = t00VarM140916a.f158548a;
                            str8 = "video/dolby-vision";
                        }
                        str4 = str8;
                        ?? r11112 = r2.f160115V;
                        if (r2.f160114U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i21118 = r11112 | i6;
                        c21912a = new k80.C21912a();
                        if (xv0.m142844d(str4)) {
                            if (xv0.m142846f(str4)) {
                                if (r2.f160135q == 0) {
                                    i12 = r2.f160133o;
                                    i8 = -1;
                                    if (i12 == -1) {
                                        i12 = r2.f160131m;
                                    }
                                    r2.f160133o = i12;
                                    i13 = r2.f160134p;
                                    if (i13 == -1) {
                                        i13 = r2.f160132n;
                                    }
                                    r2.f160134p = i13;
                                } else {
                                    i8 = -1;
                                }
                                i9 = r2.f160133o;
                                if (i9 != i8) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (r2.f160142x) {
                                    if (r2.f160097D != -1.0f) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = null;
                                    }
                                    c21744ho = new C21744ho(r2.f160143y, r2.f160094A, r2.f160144z, bArr2);
                                } else {
                                    c21744ho = null;
                                }
                                str5 = r2.f160119a;
                                if (str5 != null) {
                                    map = f160038h0;
                                    if (map.containsKey(str5)) {
                                        iIntValue = map.get(r2.f160119a).intValue();
                                    } else {
                                        iIntValue = -1;
                                    }
                                } else {
                                    iIntValue = -1;
                                }
                                if (r2.f160136r == 0) {
                                    i10 = iIntValue;
                                } else {
                                    i10 = iIntValue;
                                }
                                c21912a.m138047o(r2.f160131m).m138038f(r2.f160132n).m138029b(f3).m138043k(i10).m138025a(r2.f160140v).m138046n(r2.f160141w).m138022a(c21744ho);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            c21912a.m138032c(r2.f160108O).m138044l(r2.f160110Q).m138041i(i4);
                            i7 = 1;
                        }
                        str6 = r2.f160119a;
                        if (str6 != null) {
                            c21912a.m138033c(r2.f160119a);
                        }
                        k80 k80VarM138026a1113 = c21912a.m138039g(i25).m138037e(str4).m138040h(i5).m138035d(((C22644b) r2).f160116W).m138045m(i21118).m138024a(list7).m138023a(str).m138020a(r2.f160130l).m138026a();
                        ty1 ty1VarMo135627a1113 = i40Var.mo135627a(r2.f160121c, i7);
                        r2.f160117X = ty1VarMo135627a1113;
                        ty1VarMo135627a1113.mo136066a(k80VarM138026a1113);
                        this.f160069c.put(r2.f160121c, (C22644b) r2);
                        break;
                    default:
                        throw ga1.m136630a("Unrecognized codec identifier.", (Exception) null);
                }
                break;
        }
        this.f160087u = null;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
