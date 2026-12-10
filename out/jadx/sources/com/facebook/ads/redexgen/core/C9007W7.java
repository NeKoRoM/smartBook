package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.AdSettings;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.InterfaceC7041Ad;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.W7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9007W7 implements InterfaceC7041Ad, NativeAdBaseApi, Repairable, InterfaceC8239Jc {
    public static C74786f A0k;
    public static byte[] A0l;
    public static String[] A0m = {"0QrYY16WpsBKaBkyPEA33iBIoR05UhVT", "YnnsFrkLVth43aFbA8XanJ7Af1ELV", "Oxqa2FUUnPLQ7GUfsty3Y0efzjvyqNtk", "SIKP4BEcnF1kam64buW5uj4ZKlEjFxDR", "vEVPI6RQ4lovzpZyrpWOxFDddvUHwWNp", "NGWOmnzpb", "djSS0JJWnZq1rlBsvyeXY9GnDKzed", "NhvbMWoFDj5W6o0bWnGe4dztWB8buZER"};
    public static final String A0n;
    public static final WeakHashMap<View, WeakReference<C9007W7>> A0o;
    public long A00;
    public Drawable A01;
    public View.OnTouchListener A02;
    public View A03;
    public View A04;
    public View A05;
    public View A06;
    public NativeAdLayout A07;
    public EnumC713312 A08;
    public C9385cJ A09;
    public C8000Fh A0A;
    public C9354bo A0B;
    public C74846l A0C;
    public C75818X A0D;
    public EnumC8227JQ A0E;
    public ViewOnClickListenerC9009W9 A0F;
    public InterfaceC9006W6 A0G;
    public C8233JW A0H;
    public EnumC8234JX A0I;
    public EnumC8246Jl A0J;
    public C8452N8 A0K;
    public C8512O6 A0L;
    public C8605Pb A0M;
    public C8658QS A0N;
    public AbstractC8737Rj A0O;
    public AbstractC8737Rj A0P;
    public C8738Rk A0Q;
    public C8738Rk A0R;
    public String A0S;
    public String A0T;
    public WeakReference<C9283ac> A0U;
    public WeakReference<AbstractC8737Rj> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public C9396cU A0a;
    public final C74786f A0b;
    public final C9237Zs A0c;
    public final InterfaceC8230JT A0d;
    public final C8241Je A0e;
    public final C8377Lv A0f;
    public final String A0g;
    public final String A0h;
    public final List<View> A0i;
    public volatile boolean A0j;

    public static String A0W(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0l, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 112);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0d() {
        A0l = new byte[]{-32, Ascii.SUB, 38, Ascii.f52492US, Ascii.f52488RS, -18, -12, -12, -12, -13, 34, 33, 33, -25, Ascii.SUB, -19, -20, -23, -21, Ascii.ETB, -23, -74, -77, -28, -74, -25, -27, -29, -77, 38, 73, 5, 83, 84, 89, 5, 81, 84, 70, 73, 74, 73, -25, 10, -6, Ascii.f52493VT, 19, Ascii.SYN, Ascii.DC2, 7, Ascii.SUB, Ascii.f52493VT, -58, -51, -53, Ascii.f52481EM, -51, -58, Ascii.f52489SI, Ascii.f52481EM, -58, Ascii.DC4, Ascii.NAK, Ascii.SUB, -58, 7, -58, Ascii.DC4, 7, Ascii.SUB, Ascii.f52489SI, Ascii.f52483FS, Ascii.f52493VT, -58, 7, 10, -33, -37, -38, Ascii.f52490SO, -3, 2, -2, 7, -4, -2, -25, -2, Ascii.f52480CR, Ascii.DLE, 8, Ascii.f52493VT, 4, -27, 0, 8, Ascii.f52493VT, 4, 3, -65, 19, Ascii.f52490SO, -65, Ascii.f52493VT, Ascii.f52490SO, 0, 3, -65, -20, 4, 3, 8, 0, -51, -16, Ascii.f52493VT, 19, Ascii.SYN, Ascii.f52489SI, Ascii.f52490SO, -54, Ascii.f52488RS, Ascii.f52481EM, -54, Ascii.f52481EM, Ascii.f52482FF, Ascii.f52488RS, Ascii.f52493VT, 19, Ascii.CAN, -54, Ascii.f52488RS, Ascii.f52489SI, Ascii.ETB, Ascii.SUB, Ascii.SYN, Ascii.f52493VT, Ascii.f52488RS, Ascii.f52489SI, -54, -13, -18, -54, Ascii.DLE, Ascii.f52483FS, Ascii.f52481EM, Ascii.ETB, -54, Ascii.f52482FF, 19, Ascii.f52490SO, -54, Ascii.SUB, Ascii.f52493VT, 35, Ascii.SYN, Ascii.f52481EM, Ascii.f52493VT, Ascii.f52490SO, -54, -47, -49, Ascii.f52484GS, -47, -23, Ascii.f52490SO, Ascii.DC4, 5, Ascii.DC2, Ascii.f52490SO, 1, Ascii.f52482FF, -64, 5, Ascii.DC2, Ascii.DC2, Ascii.f52489SI, Ascii.DC2, -50, -86, Ascii.f52488RS, 67, 75, 54, 65, 62, 57, -11, 72, 58, 73, -11, 68, 59, -11, 56, 65, 62, 56, 64, 54, 55, 65, 58, -11, 75, 62, 58, 76, 72, 0, Ascii.CAN, Ascii.ETB, Ascii.f52483FS, Ascii.DC4, 9, Ascii.f52483FS, Ascii.CAN, 42, -45, Ascii.f52481EM, 34, 37, -45, Ascii.f52483FS, Ascii.SYN, 34, 33, -45, Ascii.f52483FS, 38, -45, Ascii.f52483FS, 38, -45, 32, Ascii.f52483FS, 38, 38, Ascii.f52483FS, 33, Ascii.SUB, -31, Ascii.f52484GS, 53, 52, 57, 49, 38, 57, 53, 71, -16, 57, 67, -16, 61, 57, 67, 67, 57, 62, 55, -2, 51, 91, 89, 90, 6, 86, 88, 85, 92, 79, 74, 75, 6, 71, 6, 60, 79, 75, 93, 35, 54, 73, 62, 75, 58, -11, Ascii.SYN, 57, -11, 76, 54, 72, -11, 54, 65, 71, 58, 54, 57, 78, -11, 71, 58, 60, 62, 72, 73, 58, 71, 58, 57, -11, 76, 62, 73, 61, -11, 54, -11, 43, 62, 58, 76, 3, -11, Ascii.SYN, 74, 73, 68, -11, 74, 67, 71, 58, 60, 62, 72, 73, 58, 71, 62, 67, 60, -11, 54, 67, 57, -11, 69, 71, 68, 56, 58, 58, 57, 62, 67, 60, 3, -55, -36, -17, -28, -15, -32, -101, -36, -33, -101, -33, -32, -18, -17, -19, -22, -12, -32, -33, -39, -20, -1, -12, 1, -16, -85, -20, -17, -85, -9, -6, -20, -17, -85, -3, -16, -4, 0, -16, -2, -1, -16, -17, -22, -3, -7, Ascii.f52493VT, -76, -11, 0, 6, -7, -11, -8, Ascii.f52480CR, -76, 6, -7, -5, -3, 7, 8, -7, 6, -7, -8, -76, Ascii.f52493VT, -3, 8, -4, -76, -11, -76, -30, -11, 8, -3, 10, -7, -43, -8, -62, -76, -43, 9, 8, 3, -76, 9, 2, 6, -7, -5, -3, 7, 8, -7, 6, -3, 2, -5, -76, -11, 2, -8, -76, 4, 6, 3, -9, -7, -7, -8, -3, 2, -5, -62, -1, Ascii.DC2, Ascii.f52490SO, 32, -55, Ascii.ETB, Ascii.CAN, Ascii.f52484GS, -55, Ascii.ESC, Ascii.f52490SO, Ascii.DLE, Ascii.DC2, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52490SO, Ascii.ESC, Ascii.f52490SO, Ascii.f52480CR, -55, 32, Ascii.DC2, Ascii.f52484GS, 17, -55, Ascii.f52484GS, 17, Ascii.DC2, Ascii.f52483FS, -55, -9, 10, Ascii.f52484GS, Ascii.DC2, Ascii.f52492US, Ascii.f52490SO, -22, Ascii.f52480CR, 46, 49, -19, 58, 50, 49, 54, 46, -19, 65, 70, 61, 50, -19, 54, 64, -19, 59, 60, 65, -19, 64, 66, 61, 61, 60, Utf8.REPLACEMENT_BYTE, 65, 50, 49, -5, 54, 69, 62, 51, 52, 66, 67, 65, 62, 72, 81, 84, 70, 73, 38, 73, 69, 72, 58, 61, Ascii.SUB, 61, 1, 2, -7, 60, 58, 69, 69, 62, 61, -7, 70, 72, 75, 62, -7, 77, 65, 58, 71, -7, 72, 71, 60, 62, -27, -40, -21, -32, -19, -36};
        String[] strArr = A0m;
        if (strArr[6].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0m[3] = "WbNUBB1XQVUYjPuN5kyqwH0pcEyoS9gz";
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0332 A[LOOP:0: B:109:0x032c->B:111:0x0332, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x035f  */
    /* JADX WARN: Code duplicated, block: B:123:0x036f  */
    /* JADX WARN: Code duplicated, block: B:125:0x037f  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:132:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:134:0x0415  */
    /* JADX WARN: Code duplicated, block: B:147:0x0488  */
    /* JADX WARN: Code duplicated, block: B:150:0x0499  */
    /* JADX WARN: Code duplicated, block: B:151:0x049d  */
    /* JADX WARN: Code duplicated, block: B:156:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:159:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:170:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0224  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0f(View view, View view2, List<View> list, boolean z2) {
        Iterator it;
        ViewOverlay overlay;
        C8512O6 c8512o6;
        C8502Nw c8502Nw;
        String[] strArr;
        String strA1B;
        if (!A0q()) {
            this.A0c.A0E().AEx();
        }
        if (view == null) {
            String strA0W = A0W(264, 19, 118);
            if (!A0q()) {
                this.A0c.A0E().AEw(strA0W);
            }
            throw new IllegalArgumentException(strA0W);
        }
        if (list == null || list.size() == 0) {
            String strA0W2 = A0W(180, 30, 101);
            if (!A0q()) {
                this.A0c.A0E().AEw(strA0W2);
            }
            throw new IllegalArgumentException(strA0W2);
        }
        C9396cU c9396cUA0C = A0C();
        if (c9396cUA0C == null) {
            String strA0W3 = A0W(29, 13, 117);
            if (!A0q()) {
                this.A0c.A0E().AEw(strA0W3);
            }
            Log.e(A0n, strA0W3);
            C8242Jg c8242Jg = new C8242Jg(AdErrorType.NATIVE_AD_IS_NOT_LOADED, strA0W3);
            A11().A0E().A38(C8376Lu.A01(this.A00), c8242Jg.A03().getErrorCode(), c8242Jg.A04());
            if (!C8187Im.A2a(this.A0c) || this.A0G == null) {
                return;
            }
            this.A0G.ABs(c8242Jg);
            return;
        }
        String str = this.A0T;
        if ((view instanceof FrameLayout) && str != null) {
            A0g((FrameLayout) view, str);
        }
        if (this.A07 != null) {
            ((C9266aL) this.A07.getNativeAdLayoutApi()).A02();
        }
        C9283ac c9283ac = this.A0U.get();
        if (c9283ac != null && c9396cUA0C.A08() == 1) {
            c9283ac.A03(EnumC8393MB.AN_INFO_ICON);
        }
        if (view2 != null) {
            boolean z3 = (view2 instanceof AdNativeComponentView) && ((AdNativeComponentView) view2).getAdContentsView() != null;
            boolean z4 = z2 && (view2 instanceof ImageView);
            if (!z3 && !z4) {
                if (this.A0G != null) {
                    C8242Jg c8242Jg2 = new C8242Jg(AdErrorType.UNSUPPORTED_AD_ASSET_NATIVEAD, A0W(519, 31, 93));
                    A11().A0E().A38(C8376Lu.A01(this.A00), c8242Jg2.A03().getErrorCode(), c8242Jg2.A04());
                    this.A0G.ABs(c8242Jg2);
                    return;
                }
                return;
            }
            View view3 = this.A04;
            if (A0m[3].charAt(5) != 'B') {
                String[] strArr2 = A0m;
                strArr2[6] = "BCYbWK19bS9ET6nCyqUucyCTxntwC";
                strArr2[1] = "hUEQWKvNS0BeeCCeuSbrKV1BB6cqb";
                if (view3 != null) {
                    Log.w(A0n, A0W(283, 80, 101));
                    unregisterView();
                }
            } else {
                A0m[3] = "VFOGhBJepBYKNQ0g15YaI4y2lFqguygQ";
                if (view3 != null) {
                    Log.w(A0n, A0W(283, 80, 101));
                    unregisterView();
                }
            }
            boolean zContainsKey = A0o.containsKey(view);
            String[] strArr3 = A0m;
            if (strArr3[6].length() != strArr3[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0m;
            strArr4[0] = "r1dCEV0W05obqeylsxysUOCLLtyqbDkO";
            strArr4[4] = "jsU6g8E1kSPqSuKqGJQzSRDrUMjHNr5E";
            if (zContainsKey && A0o.get(view).get() != null) {
                Log.w(A0n, A0W(406, 75, 36));
                A0o.get(view).get().unregisterView();
            }
            this.A0F = new ViewOnClickListenerC9009W9(this, this.A0c, null);
            this.A04 = view;
            this.A06 = view2;
            if (view instanceof ViewGroup) {
                this.A0K = new C8452N8(this.A0c, new C9013WD(this));
                ((ViewGroup) view).addView(this.A0K);
            }
            if (c9396cUA0C.A0S()) {
                this.A0O = new C9012WC(this);
                this.A0Q = new C8738Rk(view, 1, new WeakReference(this.A0O), this.A0c);
                this.A0Q.A0Y(false);
                this.A0Q.A0X(c9396cUA0C.A09());
                this.A0Q.A0U();
                this.A0c.A0E().AAt();
            }
            ArrayList arrayList = new ArrayList(list);
            if (this.A05 != null) {
                View view4 = this.A05;
                String[] strArr5 = A0m;
                if (strArr5[2].charAt(3) != strArr5[7].charAt(3)) {
                    String[] strArr6 = A0m;
                    strArr6[0] = "7BxfhPTBtrovnc2SNqJYjum2f5qDPcpL";
                    strArr6[4] = "Q5pxYg7VFdMmLRDnYTITcnTwa1eIsVWj";
                    arrayList.add(view4);
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        A1K((View) it.next());
                    }
                    AbstractC9379cD abstractC9379cDA0z = A0z();
                    if (z2 && abstractC9379cDA0z != null && abstractC9379cDA0z.A18()) {
                        A1K(view);
                        arrayList.add(view);
                    }
                    int iA00 = A00();
                    this.A0P = new C9011WB(this, view2, z4, c9396cUA0C);
                    if (view2 instanceof AdNativeComponentView) {
                        this.A03 = ((AdNativeComponentView) view2).getAdContentsView();
                    } else {
                        this.A03 = view2;
                    }
                    if (C8187Im.A1p(this.A0c)) {
                        strA1B = A1B();
                        InterfaceC8220JJ interfaceC8220JJA0A = A11().A0A();
                        View view5 = this.A03;
                        if (strA1B == null) {
                            strA1B = A0W(0, 0, 121);
                        }
                        interfaceC8220JJA0A.AHP(view5, strA1B, this.A03 instanceof C8681Qp, true);
                    }
                    this.A0R = new C8738Rk(this.A03, iA00, A03(), true, new WeakReference(this.A0P), this.A0c);
                    this.A0R.A0Y(!A0q());
                    this.A0R.A0W(A01());
                    this.A0R.A0X(A02());
                    if (this.A03 instanceof C8502Nw) {
                        this.A09 = new C9385cJ(this.A0c, new C9008W8(this, null), this.A0R, this.A0a);
                        this.A09.A0D(arrayList);
                        A0o.put(view, new WeakReference<>(this));
                        if (Build.VERSION.SDK_INT >= 18) {
                            return;
                        } else {
                            return;
                        }
                    }
                    c8502Nw = (C8502Nw) this.A03;
                    strArr = A0m;
                    if (strArr[0].charAt(21) != strArr[4].charAt(21)) {
                        A0m[3] = "9jWMkBrIWAaQq3BshIoiK9kOFApm7Mnb";
                        c8502Nw.A06(this.A0R);
                        this.A09 = new C9385cJ(this.A0c, new C9008W8(this, null), this.A0R, this.A0a);
                        this.A09.A0D(arrayList);
                        A0o.put(view, new WeakReference<>(this));
                        if (Build.VERSION.SDK_INT >= 18 || !C8187Im.A16(this.A0c)) {
                            return;
                        }
                        this.A0L = new C8512O6();
                        this.A0L.A0C(this.A0g);
                        this.A0L.A0B(this.A0c.getPackageName());
                        this.A0L.A0A(this.A0R);
                        if (this.A0a == null || this.A0a.A0E().A03() <= 0) {
                            if (this.A0D != null) {
                                c8512o6 = this.A0L;
                                if (A0m[3].charAt(5) == 'B') {
                                    String[] strArr7 = A0m;
                                    strArr7[0] = "0NneDoUmBBax1k2al7sn5wGz6YlJvYnm";
                                    strArr7[4] = "TUOAUmE75XZKXYZI7fK9pdpTcTx58G4M";
                                    c8512o6.A09(this.A0D.A0C());
                                }
                            } else if (this.A0A != null && this.A0A.A0I() != null) {
                                this.A0L.A09(this.A0A.A0I().A0C());
                            }
                            overlay = this.A04.getOverlay();
                            if (A0m[3].charAt(5) != 'B') {
                                A0m[3] = "phIEPBH6I0ughovInGkhz8ZisPRzHBk3";
                                overlay.add(this.A0L);
                                return;
                            } else {
                                String[] strArr8 = A0m;
                                strArr8[2] = "gnfKTnhAP88IqIDCyFwPWRuvnh0aHtXe";
                                strArr8[7] = "JILhdROEHVygs9M2n2U0jFxigvp1iBje";
                                overlay.add(this.A0L);
                                return;
                            }
                        }
                        C9384cI c9384cIA0E = this.A0a.A0E();
                        String[] strArr9 = A0m;
                        if (strArr9[6].length() == strArr9[1].length()) {
                            String[] strArr10 = A0m;
                            strArr10[0] = "InlaPqSCsodlo1snRpIwz8DPt1ADYzZZ";
                            strArr10[4] = "FtfMBLderHMiZZFXfgJZWbC0srgJcpuD";
                            this.A0L.A08(c9384cIA0E.A03(), c9384cIA0E.A04());
                            if (this.A0D != null) {
                                c8512o6 = this.A0L;
                                if (A0m[3].charAt(5) == 'B') {
                                    String[] strArr11 = A0m;
                                    strArr11[0] = "0NneDoUmBBax1k2al7sn5wGz6YlJvYnm";
                                    strArr11[4] = "TUOAUmE75XZKXYZI7fK9pdpTcTx58G4M";
                                    c8512o6.A09(this.A0D.A0C());
                                }
                            } else if (this.A0A != null) {
                                this.A0L.A09(this.A0A.A0I().A0C());
                            }
                            overlay = this.A04.getOverlay();
                            if (A0m[3].charAt(5) != 'B') {
                                A0m[3] = "phIEPBH6I0ughovInGkhz8ZisPRzHBk3";
                                overlay.add(this.A0L);
                                return;
                            } else {
                                String[] strArr12 = A0m;
                                strArr12[2] = "gnfKTnhAP88IqIDCyFwPWRuvnh0aHtXe";
                                strArr12[7] = "JILhdROEHVygs9M2n2U0jFxigvp1iBje";
                                overlay.add(this.A0L);
                                return;
                            }
                        }
                    }
                }
            } else {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    A1K((View) it.next());
                }
                AbstractC9379cD abstractC9379cDA0z2 = A0z();
                if (z2) {
                    A1K(view);
                    arrayList.add(view);
                }
                int iA01 = A00();
                this.A0P = new C9011WB(this, view2, z4, c9396cUA0C);
                if (view2 instanceof AdNativeComponentView) {
                    this.A03 = ((AdNativeComponentView) view2).getAdContentsView();
                } else {
                    this.A03 = view2;
                }
                if (C8187Im.A1p(this.A0c)) {
                    strA1B = A1B();
                    InterfaceC8220JJ interfaceC8220JJA0A2 = A11().A0A();
                    View view6 = this.A03;
                    if (strA1B == null) {
                        strA1B = A0W(0, 0, 121);
                    }
                    interfaceC8220JJA0A2.AHP(view6, strA1B, this.A03 instanceof C8681Qp, true);
                }
                this.A0R = new C8738Rk(this.A03, iA01, A03(), true, new WeakReference(this.A0P), this.A0c);
                this.A0R.A0Y(!A0q());
                this.A0R.A0W(A01());
                this.A0R.A0X(A02());
                if (this.A03 instanceof C8502Nw) {
                    this.A09 = new C9385cJ(this.A0c, new C9008W8(this, null), this.A0R, this.A0a);
                    this.A09.A0D(arrayList);
                    A0o.put(view, new WeakReference<>(this));
                    if (Build.VERSION.SDK_INT >= 18) {
                        return;
                    } else {
                        return;
                    }
                }
                c8502Nw = (C8502Nw) this.A03;
                strArr = A0m;
                if (strArr[0].charAt(21) != strArr[4].charAt(21)) {
                    A0m[3] = "9jWMkBrIWAaQq3BshIoiK9kOFApm7Mnb";
                    c8502Nw.A06(this.A0R);
                    this.A09 = new C9385cJ(this.A0c, new C9008W8(this, null), this.A0R, this.A0a);
                    this.A09.A0D(arrayList);
                    A0o.put(view, new WeakReference<>(this));
                    if (Build.VERSION.SDK_INT >= 18) {
                        return;
                    } else {
                        return;
                    }
                }
            }
        } else {
            if (this.A0J != EnumC8246Jl.A06) {
                AdErrorType adErrorType = AdErrorType.NO_MEDIAVIEW_IN_NATIVEBANNERAD;
                String strA0W4 = A0W(210, 33, 67);
                C8242Jg c8242Jg3 = new C8242Jg(adErrorType, strA0W4);
                A11().A0E().A38(C8376Lu.A01(this.A00), c8242Jg3.A03().getErrorCode(), c8242Jg3.A04());
                if (this.A0G != null) {
                    this.A0G.ABs(c8242Jg3);
                }
                if (AdInternalSettings.isDebugBuild()) {
                    String str2 = A0n;
                    if (A0m[3].charAt(5) == 'B') {
                        A0m[3] = "KISMvB3VNIc1t4pH9OUWIwxPU7abTBQu";
                        Log.e(str2, strA0W4);
                        return;
                    } else {
                        String[] strArr13 = A0m;
                        strArr13[2] = "I0o2CociGt9PfWtihtc1uzdPzn26Oc3b";
                        strArr13[7] = "DL9r7FwT46CQ5uSYOng5HfHjynm8xWWf";
                        Log.e(str2, strA0W4);
                        return;
                    }
                }
                return;
            }
            AdErrorType adErrorType2 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEAD;
            String strA0W5 = A0W(243, 21, 96);
            C8242Jg c8242Jg4 = new C8242Jg(adErrorType2, strA0W5);
            A11().A0E().A38(C8376Lu.A01(this.A00), c8242Jg4.A03().getErrorCode(), c8242Jg4.A04());
            if (this.A0G != null) {
                this.A0G.ABs(c8242Jg4);
            }
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            String str3 = A0n;
            if (A0m[5].length() != 3) {
                String[] strArr14 = A0m;
                strArr14[0] = "ymh7ZtbYw7oyMwS2HukMuI2t1Xj3fY7y";
                strArr14[4] = "GGURsKjIWyfUU1Vu9BOr0pf9u6pcVKo4";
                Log.e(str3, strA0W5);
                return;
            }
        }
        throw new RuntimeException();
    }

    static {
        A0d();
        A0n = C9007W7.class.getSimpleName();
        A0o = new WeakHashMap<>();
    }

    public C9007W7(Context context, String str, InterfaceC8230JT interfaceC8230JT, boolean z2) {
        this.A0h = UUID.randomUUID().toString();
        this.A0J = EnumC8246Jl.A06;
        this.A0E = EnumC8227JQ.A04;
        this.A08 = EnumC713312.A03;
        this.A0U = new WeakReference<>(null);
        this.A0i = new ArrayList();
        this.A0f = new C8377Lv();
        this.A0Z = false;
        this.A0Y = false;
        this.A00 = -1L;
        if (context instanceof C9237Zs) {
            this.A0c = (C9237Zs) context;
        } else if (!z2) {
            this.A0c = C74135b.A04(context);
        } else {
            this.A0c = C74135b.A03(context);
        }
        this.A0c.A0N(this);
        this.A0g = str;
        this.A0d = interfaceC8230JT;
        if (A0k != null) {
            this.A0b = A0k;
        } else {
            this.A0b = new C74786f(this.A0c);
        }
        this.A05 = new View(context);
        this.A0e = new C8241Je(this.A0c, this);
    }

    public C9007W7(C9007W7 c9007w7) {
        this((Context) c9007w7.A0c, (String) null, c9007w7.A0d, true);
        this.A0D = c9007w7.A0D;
        this.A0a = c9007w7.A0a;
        this.A0B = c9007w7.A0B;
        this.A0j = true;
        this.A05 = new View(this.A0c);
    }

    public C9007W7(C9237Zs c9237Zs, C9396cU c9396cU, C75818X c75818x, InterfaceC8230JT interfaceC8230JT) {
        this((Context) c9237Zs, (String) null, interfaceC8230JT, true);
        this.A0a = c9396cU;
        this.A0D = c75818x;
        this.A0j = true;
        this.A05 = new View(c9237Zs);
    }

    public C9007W7(C9237Zs c9237Zs, C9396cU c9396cU, C75818X c75818x, InterfaceC8230JT interfaceC8230JT, C9354bo c9354bo) {
        this(c9237Zs, c9396cU, c75818x, interfaceC8230JT);
        this.A0B = c9354bo;
    }

    private int A00() {
        if (this.A0D != null) {
            return this.A0D.A04();
        }
        if (this.A0A == null || this.A0A.A0I() == null) {
            return 1;
        }
        C75818X c75818xA0I = this.A0A.A0I();
        String[] strArr = A0m;
        String str = strArr[6];
        String str2 = strArr[1];
        int length = str.length();
        int viewabilityThreshold = str2.length();
        if (length != viewabilityThreshold) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[2] = "P5kYLn6xwAUrjDfDuw88TuaVt88D3vtD";
        strArr2[7] = "ZJzVQNISDO4cH7XUZ38T2d7bCdM1k8uN";
        return c75818xA0I.A04();
    }

    private int A01() {
        if (this.A0D != null) {
            return this.A0D.A07();
        }
        if (this.A0a != null) {
            return this.A0a.A0C();
        }
        if (this.A0A != null && this.A0A.A0I() != null) {
            return this.A0A.A0I().A07();
        }
        return 0;
    }

    private int A02() {
        if (this.A0D != null) {
            return this.A0D.A08();
        }
        if (this.A0a != null) {
            return this.A0a.A0D();
        }
        if (this.A0A != null && this.A0A.A0I() != null) {
            return this.A0A.A0I().A08();
        }
        return 1000;
    }

    private int A03() {
        if (this.A0D != null) {
            return this.A0D.A09();
        }
        C8000Fh c8000Fh = this.A0A;
        if (A0m[3].charAt(5) != 'B') {
            throw new RuntimeException();
        }
        A0m[5] = "Xt";
        if (c8000Fh == null || this.A0A.A0I() == null) {
            return 0;
        }
        return this.A0A.A0I().A09();
    }

    public static Drawable A05(C9237Zs c9237Zs, Bitmap bitmap, boolean z2, String str) {
        BitmapDrawable bitmapDrawableA00;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c9237Zs.getResources(), bitmap);
        if (z2 && (bitmapDrawableA00 = AbstractC8657QR.A00(c9237Zs, str)) != null) {
            Drawable iconViewDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawableA00});
            return iconViewDrawable;
        }
        return bitmapDrawable;
    }

    public static NativeAdBase A0A(Context context, String str, String str2) throws C8243Jh {
        EnumC8246Jl enumC8246JlA00 = C8251Jq.A00(str2);
        if (enumC8246JlA00 != null) {
            EnumC8246Jl template = EnumC8246Jl.A05;
            if (enumC8246JlA00 == template) {
                return new NativeBannerAd(context, str);
            }
            EnumC8246Jl template2 = EnumC8246Jl.A06;
            if (enumC8246JlA00 == template2) {
                return new NativeAd(context, str);
            }
            throw new C8243Jh(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(42, 34, 54), enumC8246JlA00));
        }
        throw new C8243Jh(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(IronSourceConstants.FIRST_INSTANCE_RESULT, 50, 58), str2));
    }

    private final C9396cU A0C() {
        C9396cU c9396cU = this.A0a;
        if (c9396cU != null && c9396cU.A0R()) {
            return c9396cU;
        }
        return null;
    }

    private C9384cI A0F() {
        return A0G(false);
    }

    private C9384cI A0G(boolean z2) {
        if (this.A0a != null) {
            C9396cU c9396cU = this.A0a;
            if (A0m[3].charAt(5) == 'B') {
                String[] strArr = A0m;
                strArr[0] = "rkQiEYXoMEhriwkmxTS9YqbekXjRctvV";
                strArr[4] = "aQIgqL6bCxVEsMgFZvYj1f08oAvgjHgO";
                if (c9396cU.A0R()) {
                    if (z2) {
                        C9396cU c9396cU2 = this.A0a;
                        if (A0m[3].charAt(5) == 'B') {
                            A0m[3] = "EWl26Bqfon8mX0lHHC6z05409Pwx5AXq";
                            c9396cU2.A0I();
                        }
                    }
                    return this.A0a.A0E();
                }
            }
            throw new RuntimeException();
        }
        return new C9384cI();
    }

    public static C9010WA A0K() {
        return new C9010WA();
    }

    public static C9007W7 A0L(NativeAdBaseApi nativeAdBaseApi) {
        if (nativeAdBaseApi instanceof Proxy) {
            return (C9007W7) ((C73975L) Proxy.getInvocationHandler(nativeAdBaseApi)).A04();
        }
        return (C9007W7) nativeAdBaseApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* JADX INFO: renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public final C8231JU getAdChoicesIcon() {
        return A0F().A0D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* JADX INFO: renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public final C8232JV getAdStarRating() {
        return A0F().A0G();
    }

    private AdPlacementType A0R() {
        if (this.A0J == EnumC8246Jl.A06) {
            return AdPlacementType.NATIVE;
        }
        return AdPlacementType.NATIVE_BANNER;
    }

    private void A0Z() {
        for (View view : this.A0i) {
            view.setOnClickListener(null);
            if (A0m[3].charAt(5) != 'B') {
                throw new RuntimeException();
            }
            A0m[3] = "reBfvBMaH6BqwlxZ2WqAQZq3knZpIvyz";
            view.setOnTouchListener(null);
            view.setOnLongClickListener(null);
        }
        this.A0i.clear();
    }

    private void A0a() {
        if (!TextUtils.isEmpty(getAdChoicesLinkUrl())) {
            C8322L2.A0M(new C8322L2(), this.A0c, AbstractC8325L5.A00(getAdChoicesLinkUrl()), A1B());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0b() {
        this.A0f.A05();
        this.A0e.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0c() {
        if (this.A0Q != null) {
            this.A0Q.A0V();
            this.A0c.A0E().AAu();
            this.A0Q = null;
        }
    }

    public static void A0e(Drawable drawable, ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (A0m[3].charAt(5) != 'B') {
            throw new RuntimeException();
        }
        String[] strArr = A0m;
        strArr[6] = "LXDT52DRzEPuIKBbeK5QN38hLQjcy";
        strArr[1] = "Z1aNossC2MxjaxQyIIrn4vHalGw3J";
        if (i3 >= 16) {
            imageView.setBackground(null);
        } else {
            imageView.setBackgroundDrawable(null);
        }
    }

    private void A0g(FrameLayout frameLayout, String str) {
        if (this.A0N != null) {
            frameLayout.removeView(this.A0N);
        }
        this.A0N = AbstractC8657QR.A01(C74135b.A03(this.A0c), str);
        if (this.A0N != null) {
            frameLayout.addView(this.A0N, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(this.A0N);
        }
    }

    private void A0h(C9396cU c9396cU, boolean z2) {
        if (c9396cU == null) {
            return;
        }
        boolean zEquals = this.A0E.equals(EnumC8227JQ.A04);
        String strA0W = A0W(596, 6, 7);
        if (zEquals) {
            C9384cI c9384cIA0E = c9396cU.A0E();
            String clientToken = c9396cU.A6r();
            if (!TextUtils.isEmpty(clientToken)) {
                this.A0b.A0d(new C8216JF(clientToken, this.A0c.A09()));
            }
            C8231JU c8231juA0F = c9384cIA0E.A0F();
            String[] strArr = A0m;
            if (strArr[2].charAt(3) == strArr[7].charAt(3)) {
                throw new RuntimeException();
            }
            A0m[3] = "olK6BBrMvSH2F6L4J2jXYHYWLLMocGr7";
            if (c8231juA0F != null) {
                C74766d c74766d = new C74766d(c9384cIA0E.A0F().getUrl(), c9384cIA0E.A0F().getHeight(), c9384cIA0E.A0F().getWidth(), c9396cU.A0G(), A0W(596, 6, 7));
                c74766d.A00 = this.A0C;
                this.A0b.A0V();
                this.A0b.A0b(c74766d);
            }
            if (!this.A0J.equals(EnumC8246Jl.A05)) {
                if (c9384cIA0E.A0E() != null) {
                    this.A0b.A0b(new C74766d(c9384cIA0E.A0E().getUrl(), c9384cIA0E.A0E().getHeight(), c9384cIA0E.A0E().getWidth(), c9396cU.A0G(), A0W(596, 6, 7)));
                }
                if (c9396cU.A0H() != null) {
                    for (C9007W7 c9007w7 : c9396cU.A0H()) {
                        if (c9007w7.getAdCoverImage() != null) {
                            this.A0b.A0b(new C74766d(c9007w7.getAdCoverImage().getUrl(), c9007w7.getAdCoverImage().getHeight(), c9007w7.getAdCoverImage().getWidth(), c9396cU.A0G(), A0W(596, 6, 7)));
                        }
                    }
                }
                String strA0b = c9384cIA0E.A0b();
                if (!TextUtils.isEmpty(strA0b)) {
                    this.A0b.A0a(new C74746b(strA0b, c9396cU.A0G(), A0W(596, 6, 7), c9384cIA0E.A0A()));
                }
            }
            AbstractC9379cD abstractC9379cDA0C = c9384cIA0E.A0C();
            if (abstractC9379cDA0C != null && abstractC9379cDA0C.A19()) {
                C74746b c74746b = new C74746b(abstractC9379cDA0C.A0Z(), abstractC9379cDA0C.A0l(), strA0W);
                c74746b.A04 = true;
                c74746b.A03 = A0W(0, 5, 66);
                this.A0b.A0X(c74746b);
            }
        }
        this.A0b.A0W(new C9014WE(this, c9396cU, z2), new C74716Y(c9396cU.A0G(), strA0W));
    }

    private void A0i(InterfaceC713514 interfaceC713514) {
        if (this.A0a == null) {
            return;
        }
        this.A0a.A0K(interfaceC713514);
    }

    public static void A0j(NativeAdImageApi nativeAdImageApi, ImageView imageView, C9237Zs c9237Zs) {
        if (nativeAdImageApi != null && imageView != null) {
            new AsyncTaskC8926Un(imageView, c9237Zs).A05(nativeAdImageApi.getHeight(), nativeAdImageApi.getWidth()).A07(nativeAdImageApi.getUrl());
        }
    }

    private final void A0m(InterfaceC9006W6 interfaceC9006W6) {
        this.A0G = interfaceC9006W6;
    }

    private final void A0n(String str) {
        this.A0S = str;
    }

    private void A0o(List<View> list, View view) {
        if (this.A0d != null && this.A0d.AGk(view)) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                A0o(list, viewGroup.getChildAt(i3));
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0p() {
        return A18() == EnumC8236JZ.A05 || A18() == EnumC8236JZ.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0q() {
        return A0F().A0e();
    }

    public final long A0x() {
        return this.A00;
    }

    public final C9396cU A0y() {
        return this.A0a;
    }

    public final AbstractC9379cD A0z() {
        return A0F().A0C();
    }

    public final C74786f A10() {
        return this.A0b;
    }

    public final C9237Zs A11() {
        return this.A0c;
    }

    public final ViewOnClickListenerC9009W9 A12() {
        return this.A0F;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* JADX INFO: renamed from: A13, reason: merged with bridge method [inline-methods] */
    public final C8231JU getAdCoverImage() {
        return A0F().A0E();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* JADX INFO: renamed from: A14, reason: merged with bridge method [inline-methods] */
    public final C8231JU getAdIcon() {
        return A0F().A0F();
    }

    public final InterfaceC9006W6 A15() {
        return this.A0G;
    }

    public final C8233JW A16() {
        return this.A0H;
    }

    public final EnumC8234JX A17() {
        return this.A0I;
    }

    public final EnumC8236JZ A18() {
        return A0F().A0H();
    }

    public final C8377Lv A19() {
        return this.A0f;
    }

    public final C8738Rk A1A() {
        return this.A0R;
    }

    public final String A1B() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A6r();
    }

    public final String A1C() {
        return this.A0T;
    }

    public final String A1D() {
        return A0G(true).A0N();
    }

    public final String A1E() {
        return A0G(true).A0O();
    }

    public final String A1F() {
        return A0F().A0a();
    }

    public final String A1G() {
        if (this.A0a == null || TextUtils.isEmpty(this.A0a.A0E().A0b())) {
            return null;
        }
        return this.A0b.A0S(this.A0a.A0E().A0b());
    }

    public final List<C9007W7> A1H() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A0H();
    }

    public final void A1I() {
        if (!AbstractC72222T.A00(this.A0c.A01()).A0O(this.A0c, false)) {
            A0a();
            if (A0m[5].length() == 3) {
                throw new RuntimeException();
            }
            A0m[3] = "yREZ0BSYt8CSunaR9f1myx0zIAs3a5bO";
            return;
        }
        AbstractC8458NE abstractC8458NEA01 = AbstractC8459NF.A01(this.A0c, this.A0c.A09(), A1B(), this.A07);
        if (abstractC8458NEA01 == null) {
            A0a();
        } else {
            ((C9266aL) this.A07.getNativeAdLayoutApi()).A03(abstractC8458NEA01);
            abstractC8458NEA01.A0K();
        }
    }

    public final void A1J(Drawable drawable) {
        this.A01 = drawable;
        A1e(drawable != null, true);
    }

    public final void A1K(View view) {
        this.A0i.add(view);
        view.setOnClickListener(this.A0F);
        view.setOnTouchListener(this.A0F);
        if (Build.VERSION.SDK_INT >= 18 && C8187Im.A16(view.getContext())) {
            view.setOnLongClickListener(this.A0F);
        }
    }

    public final void A1L(View view, ImageView imageView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, imageView, arrayList, true);
    }

    public final void A1M(View view, ImageView imageView, List<View> clickableViews) {
        A0f(view, imageView, clickableViews, true);
    }

    public final void A1N(View view, AdNativeComponentView adNativeComponentView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, adNativeComponentView, arrayList, false);
    }

    public final void A1O(View view, AdNativeComponentView adNativeComponentView, List<View> clickableViews) {
        A0f(view, adNativeComponentView, clickableViews, false);
    }

    public final void A1P(View view, AdNativeComponentView adNativeComponentView, List<View> clickableViews, boolean z2) {
        A0f(view, adNativeComponentView, clickableViews, z2);
    }

    public final void A1Q(View view, AdNativeComponentView adNativeComponentView, boolean z2) {
        List<View> clickableViews = new ArrayList<>();
        A0o(clickableViews, view);
        A0f(view, adNativeComponentView, clickableViews, z2);
    }

    public final void A1R(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Y = true;
        }
    }

    public final void A1S(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Z = true;
        }
    }

    public final void A1T(NativeAdBase nativeAdBase, NativeAdListener nativeAdListener) {
        if (nativeAdListener == null) {
            return;
        }
        A0m(new C7815CN(nativeAdListener, nativeAdBase));
    }

    public final void A1U(NativeAdLayout nativeAdLayout) {
        this.A07 = nativeAdLayout;
    }

    public final void A1V(C9396cU c9396cU) {
        A0h(c9396cU, true);
        if (this.A0G != null && c9396cU.A0H() != null) {
            C9016WG c9016wg = new C9016WG(this);
            for (C9007W7 c9007w7 : c9396cU.A0H()) {
                if (A0m[3].charAt(5) != 'B') {
                    throw new RuntimeException();
                }
                String[] strArr = A0m;
                strArr[0] = "7JUEXy8BV6wMe69mvRG8Hisl1h58kfsH";
                strArr[4] = "Ag7M0cktqfZPxcWhbEyn8XCMGlxm5ALn";
                c9007w7.A0i(c9016wg);
            }
        }
    }

    public final void A1W(C9283ac c9283ac) {
        this.A0U = new WeakReference<>(c9283ac);
    }

    public final void A1X(EnumC8227JQ enumC8227JQ, String str, C74846l c74846l) {
        if (str == null) {
            this.A0c.A0E().A3B();
        } else {
            this.A0c.A0E().A3A();
        }
        this.A00 = System.currentTimeMillis();
        boolean z2 = this.A0j;
        String[] strArr = A0m;
        if (strArr[0].charAt(21) != strArr[4].charAt(21)) {
            String[] strArr2 = A0m;
            strArr2[0] = "knecuAJjZigTf7VsFCGhTGCW7dxKplKn";
            strArr2[4] = "uRrNlLGUJL1gxvEKewtOLFu1Ztix0dl1";
            if (z2) {
                AdSettings.IntegrationErrorMode integrationErrorModeA00 = AbstractC71891w.A00(this.A0c);
                String strA0W = A0W(566, 30, 105);
                AdSettings.IntegrationErrorMode integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
                if (!integrationErrorMode.equals(integrationErrorModeA00)) {
                    C8242Jg c8242Jg = new C8242Jg(AdErrorType.LOAD_AD_CALLED_MORE_THAN_ONCE, A0W(566, 30, 105));
                    A11().A0E().A38(C8376Lu.A01(this.A00), c8242Jg.A03().getErrorCode(), c8242Jg.A04());
                    if (this.A0G != null) {
                        this.A0G.ABs(c8242Jg);
                    } else {
                        Log.e(A0W(76, 17, 41), strA0W);
                    }
                    C75638F c75638f = new C75638F(strA0W);
                    A11().A07().AA0(A0W(550, 3, 101), AbstractC75628E.A0c, c75638f);
                } else {
                    throw new C719421(strA0W);
                }
            }
            this.A0j = true;
            this.A0E = enumC8227JQ;
            if (enumC8227JQ.equals(EnumC8227JQ.A05)) {
                EnumC713312 enumC713312 = EnumC713312.A05;
                if (A0m[3].charAt(5) == 'B') {
                    A0m[3] = "N11XMBa1eBkGGouoRChlRsXEwEtHvHDZ";
                    this.A08 = enumC713312;
                }
            }
            this.A0C = c74846l;
            C71861t c71861t = new C71861t(this.A0g, this.A0J, A0R(), null, 1, new C9347bh());
            c71861t.A05(enumC8227JQ);
            c71861t.A06(this.A0S);
            c71861t.A07(this.A0T);
            this.A0A = new C8000Fh(this.A0c, c71861t);
            this.A0A.A0R(new C9017WH(this));
            this.A0A.A0V(str);
            return;
        }
        throw new RuntimeException();
    }

    public final void A1Y(C8233JW c8233jw) {
        this.A0H = c8233jw;
    }

    public final void A1Z(EnumC8234JX enumC8234JX) {
        this.A0I = enumC8234JX;
    }

    public final void A1a(EnumC8246Jl enumC8246Jl) {
        if (!A0q()) {
            if (EnumC8246Jl.A05.equals(enumC8246Jl)) {
                this.A0c.A0E().A3E(AdPlacementType.NATIVE_BANNER.toString(), this.A0g);
            } else {
                this.A0c.A0E().A3E(AdPlacementType.NATIVE.toString(), this.A0g);
            }
        }
        this.A0J = enumC8246Jl;
    }

    public final void A1b(AbstractC8737Rj abstractC8737Rj) {
        this.A0V = new WeakReference<>(abstractC8737Rj);
    }

    public final void A1c(boolean z2) {
        this.A0W = z2;
    }

    public final void A1d(boolean z2) {
        this.A0X = z2;
    }

    public final void A1e(boolean z2, boolean z3) {
        String strA0W;
        if (z2) {
            if (this.A0E.equals(EnumC8227JQ.A05)) {
                boolean zA0q = A0q();
                if (A0m[3].charAt(5) != 'B') {
                    throw new RuntimeException();
                }
                String[] strArr = A0m;
                strArr[6] = "maLBxQjysuwmJ75m3YPaJDHU5JlBu";
                strArr[1] = "hXXEi4DazsshJWFEyRiAh7tUxgC1d";
                if (!zA0q && this.A0G != null) {
                    this.A0G.ACg();
                }
            }
            if (this.A0R != null) {
                this.A0R.A0U();
                this.A0e.A09();
                return;
            }
            return;
        }
        if (this.A0R != null) {
            C9396cU adapter = A0y();
            if (adapter != null) {
                strA0W = adapter.A0G();
            } else if (A0m[5].length() != 3) {
                String[] strArr2 = A0m;
                strArr2[2] = "2ETmOz1YodPf8MKRGGB9YcIoy7FDTpAq";
                strArr2[7] = "k5VZ8yDbY0Zqj8FxkeEerY08JJe7M6tR";
                strA0W = A0W(0, 0, 121);
            } else {
                String[] strArr3 = A0m;
                strArr3[0] = "JjUCnZOckAfeDcKZajvIf0dyi7sruRRg";
                strArr3[4] = "GlO3j5qd4HFQ8L5mPWBpkp3onxgG8Q98";
                strA0W = A0W(0, 0, 121);
            }
            this.A0e.A0C(this.A0c, strA0W);
            this.A0R.A0V();
        }
        if (this.A0G != null && z3) {
            C8242Jg c8242JgA01 = C8242Jg.A01(AdErrorType.BROKEN_MEDIA_ERROR, A0W(93, 21, 47));
            A11().A0E().A38(C8376Lu.A01(this.A00), c8242JgA01.A03().getErrorCode(), c8242JgA01.A04());
            this.A0G.ABs(c8242JgA01);
        }
    }

    public final boolean A1f() {
        return this.A07 == null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8239Jc
    public final int A70() {
        View view = this.A06;
        if (view instanceof AdNativeComponentView) {
            View videoView = ((AdNativeComponentView) view).getAdContentsView();
            if (videoView instanceof C8681Qp) {
                return ((C8681Qp) videoView).getCurrentPosition();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final NativeAdBase.NativeAdLoadConfigBuilder buildLoadAdConfig(NativeAdBase nativeAdBase) {
        return new C8237Ja(this, nativeAdBase);
    }

    @Override // com.facebook.ads.InterfaceC7041Ad
    public final void destroy() {
        AbstractC8255Ju.A05(A0W(553, 7, 95), A0W(363, 19, 11), A0W(13, 8, 68));
        if (C8187Im.A1p(this.A0c)) {
            A11().A0A().AHC(this.A03);
        }
        if (!A0q()) {
            this.A0c.A0E().A3F();
        }
        if (this.A0A != null) {
            this.A0A.A0X(true);
            this.A0A.A0J();
            this.A0A = null;
        }
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void downloadMedia() {
        if (this.A0E.equals(EnumC8227JQ.A05)) {
            this.A08 = EnumC713312.A04;
        }
        this.A0E = EnumC8227JQ.A04;
        A0h(this.A0a, false);
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdBodyText() {
        return A0G(true).A0I();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdCallToAction() {
        return A0G(true).A0W();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesImageUrl() {
        if (getAdChoicesIcon() == null) {
            return null;
        }
        return getAdChoicesIcon().getUrl();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesLinkUrl() {
        return A0F().A0J();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesText() {
        return A0F().A0K();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdHeadline() {
        return A0G(true).A0L();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdLinkDescription() {
        return A0G(true).A0M();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdSocialContext() {
        return A0G(true).A0Q();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdTranslation() {
        return A0G(true).A0T();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdUntrimmedBodyText() {
        return A0G(true).A0U();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdvertiserName() {
        return A0G(true).A0V();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final float getAspectRatio() {
        C8231JU nativeAdImage;
        if (this.A0a == null || (nativeAdImage = this.A0a.A0E().A0E()) == null) {
            return 0.0f;
        }
        int width = nativeAdImage.getWidth();
        int height = nativeAdImage.getHeight();
        if (height <= 0) {
            return 0.0f;
        }
        float f3 = width;
        float f4 = height;
        String[] strArr = A0m;
        if (strArr[0].charAt(21) == strArr[4].charAt(21)) {
            throw new RuntimeException();
        }
        A0m[3] = "OUTl4BjdLTzCi4kmpI6eA9pKBM08eKMp";
        return f3 / f4;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getId() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0h;
    }

    @Override // com.facebook.ads.InterfaceC7041Ad
    public final String getPlacementId() {
        return this.A0g;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final Drawable getPreloadedIconViewDrawable() {
        C8231JU c8231juA0F;
        Bitmap bitmapA0M;
        C9396cU adapter = this.A0a;
        if (adapter != null && (c8231juA0F = A0F().A0F()) != null && (bitmapA0M = this.A0b.A0M(c8231juA0F.getUrl())) != null) {
            return A05(A11(), bitmapA0M, A1f(), A1C());
        }
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getPromotedTranslation() {
        return A0G(true).A0P();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getSponsoredTranslation() {
        return A0G(true).A0R();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean hasCallToAction() {
        return this.A0a != null && this.A0a.A0Q();
    }

    @Override // com.facebook.ads.InterfaceC7041Ad
    public final boolean isAdInvalidated() {
        boolean zA0A = true;
        if (this.A0A != null) {
            C8000Fh c8000Fh = this.A0A;
            String[] strArr = A0m;
            if (strArr[6].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[2] = "gqyuy6F7WThaJUOfAsIyr4sziGGBhw0f";
            strArr2[7] = "L6lbko7Rv34huPFym8TvMBezY1vQkdWf";
            zA0A = c8000Fh.A0Y();
        } else if (this.A0B != null) {
            zA0A = this.A0B.A0A();
        }
        this.A0c.A0E().A5E(zA0A);
        return zA0A;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean isAdLoaded() {
        return this.A0a != null && this.A0a.A0R();
    }

    @Override // com.facebook.ads.InterfaceC7041Ad
    public final void loadAd() {
        AbstractC8255Ju.A05(A0W(560, 6, 117), A0W(382, 24, 27), A0W(5, 8, 76));
        A1X(EnumC8227JQ.A00(NativeAdBase.MediaCacheFlag.ALL), null, new C74846l(false, -1, -1));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void loadAd(NativeAdBase.NativeLoadAdConfig nativeLoadAdConfig) {
        AbstractC8255Ju.A05(A0W(560, 6, 117), A0W(382, 24, 27), A0W(21, 8, 17));
        ((C8237Ja) nativeLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void onCtaBroadcast() {
        if (this.A05 != null) {
            this.A05.performClick();
        }
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        if (this.A04 != null) {
            this.A04.post(new C9018WI(this));
        }
        String str = A0W(164, 16, 48) + AbstractC8367Ll.A03(this.A0c, th);
        A11().A0E().A38(C8376Lu.A01(this.A00), 2001, str);
        if (this.A0G != null) {
            this.A0G.ABs(new C8242Jg(2001, str));
        }
    }

    @Override // com.facebook.ads.InterfaceC7041Ad
    public final void setExtraHints(ExtraHints extraHints) {
        if (extraHints == null) {
            return;
        }
        A0n(extraHints.getHints());
        this.A0T = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void unregisterView() {
        C8658QS c8658qs = this.A0N;
        if (c8658qs != null) {
            ViewParent parent = c8658qs.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c8658qs);
            }
            this.A0N = null;
        }
        if (this.A04 == null || this.A06 == null) {
            return;
        }
        if (!A0q()) {
            InterfaceC70980S interfaceC70980SA0E = this.A0c.A0E();
            String[] strArr = A0m;
            if (strArr[0].charAt(21) != strArr[4].charAt(21)) {
                A0m[3] = "w9n8TBisrss8zAM8EiwpgeUnlq2PaQ6F";
                interfaceC70980SA0E.unregisterView();
                if (C8187Im.A1p(this.A0c)) {
                    A11().A0A().AHC(this.A03);
                }
                if (!A0o.containsKey(this.A04) && A0o.get(this.A04).get() == this) {
                    View view = this.A04;
                    String[] strArr2 = A0m;
                    if (strArr2[2].charAt(3) != strArr2[7].charAt(3)) {
                        String[] strArr3 = A0m;
                        strArr3[6] = "1kkuB6xtwDeF3EtU3aavEsH64nQcK";
                        strArr3[1] = "rb6NM7K87kMKFcLdVL5rugEXgDuZd";
                        if ((view instanceof ViewGroup) && this.A0K != null) {
                            ((ViewGroup) this.A04).removeView(this.A0K);
                            this.A0K = null;
                        }
                        if (this.A0a != null) {
                            this.A0a.A0J();
                        }
                        if (Build.VERSION.SDK_INT >= 18 && this.A0L != null) {
                            C9237Zs c9237Zs = this.A0c;
                            String[] strArr4 = A0m;
                            if (strArr4[6].length() == strArr4[1].length()) {
                                String[] strArr5 = A0m;
                                strArr5[0] = "4gE9LeNlQroHqEeWf1EzJsbNX9PRfDme";
                                strArr5[4] = "TBDkrxJbHtSaZ13hkNs0RNY8SzE0jpKy";
                                if (C8187Im.A16(c9237Zs)) {
                                    this.A0L.A07();
                                    this.A04.getOverlay().remove(this.A0L);
                                }
                            }
                        }
                        A0o.remove(this.A04);
                        A0Z();
                        this.A04 = null;
                        this.A06 = null;
                        if (this.A0R != null) {
                            this.A0R.A0V();
                            this.A0R = null;
                        }
                        A0c();
                        this.A09 = null;
                        return;
                    }
                } else {
                    throw new IllegalStateException(A0W(481, 38, 57));
                }
            }
        } else {
            if (C8187Im.A1p(this.A0c)) {
                A11().A0A().AHC(this.A03);
            }
            if (!A0o.containsKey(this.A04)) {
            }
            throw new IllegalStateException(A0W(481, 38, 57));
        }
        throw new RuntimeException();
    }
}
