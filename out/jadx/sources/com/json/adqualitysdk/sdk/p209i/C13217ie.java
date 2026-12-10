package com.json.adqualitysdk.sdk.p209i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ie */
/* JADX INFO: loaded from: classes4.dex */
public final class C13217ie {

    /* JADX INFO: renamed from: ףּ */
    private static int f98541 = 1;

    /* JADX INFO: renamed from: ﭖ */
    private static int f98542;

    /* JADX INFO: renamed from: ﭴ */
    private static short[] f98543;

    /* JADX INFO: renamed from: ﭸ */
    private static int f98544;

    /* JADX INFO: renamed from: ﮉ */
    private static int f98545;

    /* JADX INFO: renamed from: ﮌ */
    private static byte[] f98546;

    /* JADX INFO: renamed from: ﱟ */
    private static int f98547;

    /* JADX INFO: renamed from: ﱡ */
    private static final Object f98548;

    /* JADX INFO: renamed from: ﺙ */
    private static int[] f98549;

    /* JADX INFO: renamed from: ﻏ */
    private static C13217ie f98550;

    /* JADX INFO: renamed from: ﮐ */
    private final Handler f98551;

    /* JADX INFO: renamed from: ﾇ */
    private final Context f98555;

    /* JADX INFO: renamed from: ﾒ */
    private boolean f98556 = true;

    /* JADX INFO: renamed from: ｋ */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f98554 = new HashMap<>();

    /* JADX INFO: renamed from: ﻐ */
    private final HashMap<String, ArrayList<e>> f98552 = new HashMap<>();

    /* JADX INFO: renamed from: ﻛ */
    private final ArrayList<a> f98553 = new ArrayList<>();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ie$a */
    /* JADX INFO: loaded from: classes12.dex */
    static class a {

        /* JADX INFO: renamed from: ﻛ */
        final Intent f98558;

        /* JADX INFO: renamed from: ﾒ */
        final ArrayList<e> f98559;

        a(Intent intent, ArrayList<e> arrayList) {
            this.f98558 = intent;
            this.f98559 = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ie$e */
    /* JADX INFO: loaded from: classes.dex */
    static class e {

        /* JADX INFO: renamed from: ﱟ */
        private static int f98560 = 1;

        /* JADX INFO: renamed from: ﻏ */
        private static int f98561 = 0;

        /* JADX INFO: renamed from: ﻐ */
        private static char f98562 = 4;

        /* JADX INFO: renamed from: ﻛ */
        private static char[] f98563 = {'R', 'e', 'c', 'i', 'v', 'r', '{', ' ', 'f', 'l', 't', C13832nb.f102278T, '}', 'S', 'T', 'U'};

        /* JADX INFO: renamed from: ｋ */
        final BroadcastReceiver f98564;

        /* JADX INFO: renamed from: ﾇ */
        boolean f98565;

        /* JADX INFO: renamed from: ﾒ */
        final IntentFilter f98566;

        /* JADX INFO: renamed from: ﻛ */
        private static String m92904(int i3, byte b3, String str) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13185h.f98353) {
                try {
                    char[] cArr2 = f98563;
                    char c3 = f98562;
                    char[] cArr3 = new char[i3];
                    if (i3 % 2 != 0) {
                        i3--;
                        cArr3[i3] = (char) (cArr[i3] - b3);
                    }
                    if (i3 > 1) {
                        C13185h.f98356 = 0;
                        while (true) {
                            int i4 = C13185h.f98356;
                            if (i4 >= i3) {
                                break;
                            }
                            C13185h.f98355 = cArr[i4];
                            C13185h.f98358 = cArr[C13185h.f98356 + 1];
                            if (C13185h.f98355 == C13185h.f98358) {
                                cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                                cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                            } else {
                                C13185h.f98359 = C13185h.f98355 / c3;
                                C13185h.f98354 = C13185h.f98355 % c3;
                                C13185h.f98357 = C13185h.f98358 / c3;
                                C13185h.f98352 = C13185h.f98358 % c3;
                                if (C13185h.f98354 == C13185h.f98352) {
                                    C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                    C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                    int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                    int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                    int i7 = C13185h.f98356;
                                    cArr3[i7] = cArr2[i5];
                                    cArr3[i7 + 1] = cArr2[i6];
                                } else if (C13185h.f98359 == C13185h.f98357) {
                                    C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                    C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                    int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                    int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                    int i10 = C13185h.f98356;
                                    cArr3[i10] = cArr2[i8];
                                    cArr3[i10 + 1] = cArr2[i9];
                                } else {
                                    int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                    int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                    int i13 = C13185h.f98356;
                                    cArr3[i13] = cArr2[i11];
                                    cArr3[i13 + 1] = cArr2[i12];
                                }
                            }
                            C13185h.f98356 += 2;
                        }
                    }
                    str2 = new String(cArr3);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append(m92904(TextUtils.lastIndexOf("", '0', 0, 0) + 10, (byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 1), "\u0001\u0002\u0003\u0002\u0000\u0007\u0005\t|").intern());
            sb.append(this.f98564);
            sb.append(m92904((ViewConfiguration.getPressedStateDuration() >> 16) + 8, (byte) (79 - TextUtils.getCapsMode("", 0, 0)), "\u0004\u000b\u0001\u000b\t\u0002\u0007\t").intern());
            sb.append(this.f98566);
            sb.append(m92904(1 - TextUtils.indexOf("", "", 0, 0), (byte) (39 - (KeyEvent.getMaxKeyCode() >> 16)), "¤").intern());
            String string = sb.toString();
            int i3 = f98560 + 89;
            f98561 = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            throw null;
        }
    }

    static {
        m92895();
        f98548 = new Object();
        int i3 = f98544 + 9;
        f98541 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private C13217ie(Context context) {
        this.f98555 = context;
        this.f98551 = new Handler(context.getMainLooper()) { // from class: com.ironsource.adqualitysdk.sdk.i.ie.3
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    C13217ie.m92900(C13217ie.this);
                }
            }
        };
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92893() {
        synchronized (this.f98554) {
            try {
                Iterator it = new HashMap(this.f98554).keySet().iterator();
                while (it.hasNext()) {
                    m92896((BroadcastReceiver) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static C13217ie m92894(Context context) {
        C13217ie c13217ie;
        synchronized (f98548) {
            try {
                if (f98550 == null) {
                    f98550 = new C13217ie(context.getApplicationContext());
                }
                c13217ie = f98550;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c13217ie;
    }

    /* JADX INFO: renamed from: ｋ */
    static void m92895() {
        f98549 = new int[]{-710872471, 875936597, 1839323962, -1185361548, 1772151194, 2131402036, -725321125, -269356306, -1863786214, 121630261, -1158653216, 1950973269, -1135942593, -302613137, 1055634302, -561570940, 1134604163, 157951636};
        f98547 = 1279070416;
        f98545 = 121;
        f98542 = -1263703721;
        f98546 = new byte[]{-115, 46, -41, 36, -64, -45, -107, -26, -27, Ascii.f52493VT, -27, -22, 75, -85, -18, 17, Ascii.CAN, Ascii.SUB, -28, -32, -97, -59, -15, 38, -52, 48, -41, 110, -113, 38, 34, 109, -97, -40, 38, 103, -115, 46, -46, 43, 32, 0, 5, 35};
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92896(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f98554) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.f98554.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int i3 = 0; i3 < arrayListRemove.size(); i3++) {
                    IntentFilter intentFilter = arrayListRemove.get(i3);
                    for (int i4 = 0; i4 < intentFilter.countActions(); i4++) {
                        String action = intentFilter.getAction(i4);
                        ArrayList<e> arrayList = this.f98552.get(action);
                        if (arrayList != null) {
                            int i5 = 0;
                            while (i5 < arrayList.size()) {
                                if (arrayList.get(i5).f98564 == broadcastReceiver) {
                                    arrayList.remove(i5);
                                    i5--;
                                }
                                i5++;
                            }
                            if (arrayList.size() <= 0) {
                                this.f98552.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92897(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f98545;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f98546;
                    i7 = bArr != null ? (byte) (bArr[f98547 + i4] + i6) : (short) (f98543[f98547 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f98547 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f98542);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f98546;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f98543;
                            int i10 = C13271m.f99036;
                            C13271m.f99036 = i10 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                        }
                        sb.append(C13271m.f99033);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034++;
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92898(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98549.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92899() {
        int size;
        a[] aVarArr;
        while (true) {
            synchronized (this.f98554) {
                try {
                    size = this.f98553.size();
                    if (size <= 0) {
                        return;
                    }
                    aVarArr = new a[size];
                    this.f98553.toArray(aVarArr);
                    this.f98553.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i3 = 0; i3 < size; i3++) {
                a aVar = aVarArr[i3];
                for (int i4 = 0; i4 < aVar.f98559.size(); i4++) {
                    aVar.f98559.get(i4).f98564.onReceive(this.f98555, aVar.f98558);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m92900(C13217ie c13217ie) {
        int i3 = f98541 + 97;
        f98544 = i3 % 128;
        int i4 = i3 % 2;
        c13217ie.m92899();
        if (i4 != 0) {
            int i5 = 98 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public final synchronized void m92901() {
        try {
            int i3 = f98541 + 75;
            f98544 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f98556 = false;
            } else {
                this.f98556 = false;
            }
            m92893();
            int i4 = f98541 + 101;
            f98544 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 14 / 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final boolean m92902(Intent intent) {
        int i3;
        String str;
        String str2;
        String strIntern;
        int i4 = 16;
        int i5 = 12;
        String strIntern2 = m92898(new int[]{1506600129, -560612875, 1872324066, -736373328, 311381678, 140488495, 724938214, -219121993, -332735101, -351256106, 563336367, -60506695}, 21 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
        if (!this.f98556) {
            return false;
        }
        synchronized (this.f98554) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f98555.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z2 = (intent.getFlags() & 8) != 0;
                if (z2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92898(new int[]{-696931877, -1983504878, 760791566, 1398264656, -451856366, 876873215, 1901901246, 1383882590}, Process.getGidForName("") + 16).intern());
                    sb.append(strResolveTypeIfNeeded);
                    sb.append(m92898(new int[]{-938291258, -551456354, 720817630, -488012235}, Color.blue(0) + 8).intern());
                    sb.append(scheme);
                    sb.append(m92898(new int[]{-509142910, 1058737115, -1239690805, 886836291, 156717337, 780552601}, (ViewConfiguration.getWindowTouchSlop() >> 8) + 11).intern());
                    sb.append(intent);
                    Log.v(strIntern2, sb.toString());
                }
                ArrayList<e> arrayList = this.f98552.get(intent.getAction());
                if (arrayList != null) {
                    if (z2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m92898(new int[]{-900558593, -1490760710, -2031241474, 1909252252, 1903713740, -1307360496, -188895726, 921032043}, KeyEvent.keyCodeFromString("") + 13).intern());
                        sb2.append(arrayList);
                        Log.v(strIntern2, sb2.toString());
                    }
                    ArrayList arrayList2 = null;
                    int i6 = 0;
                    while (i6 < arrayList.size()) {
                        e eVar = arrayList.get(i6);
                        if (z2) {
                            StringBuilder sb3 = new StringBuilder();
                            int[] iArr = new int[i5];
                            // fill-array-data instruction
                            iArr[0] = 1544464856;
                            iArr[1] = 1025721853;
                            iArr[2] = -1724779268;
                            iArr[3] = 995289266;
                            iArr[4] = 977800796;
                            iArr[5] = 1014255420;
                            iArr[6] = -900893978;
                            iArr[7] = 1041360167;
                            iArr[8] = 1545801649;
                            iArr[9] = 810169910;
                            iArr[10] = -541003791;
                            iArr[11] = -1897622002;
                            sb3.append(m92898(iArr, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24).intern());
                            sb3.append(eVar.f98566);
                            Log.v(strIntern2, sb3.toString());
                        }
                        if (eVar.f98565) {
                            if (z2) {
                                int[] iArr2 = new int[i4];
                                // fill-array-data instruction
                                iArr2[0] = 1096232762;
                                iArr2[1] = 820515742;
                                iArr2[2] = 1468775265;
                                iArr2[3] = 2124236744;
                                iArr2[4] = -2012727035;
                                iArr2[5] = -1032738794;
                                iArr2[6] = -2076052959;
                                iArr2[7] = 531796571;
                                iArr2[8] = 1537481775;
                                iArr2[9] = -319028909;
                                iArr2[10] = -1083412836;
                                iArr2[11] = -476647126;
                                iArr2[12] = 1281692931;
                                iArr2[13] = 1490060870;
                                iArr2[14] = 518249836;
                                iArr2[15] = 1737797229;
                                Log.v(strIntern2, m92898(iArr2, (ViewConfiguration.getPressedStateDuration() >> i4) + 31).intern());
                            }
                            i3 = i6;
                            str = scheme;
                            str2 = strResolveTypeIfNeeded;
                        } else {
                            i3 = i6;
                            str = scheme;
                            str2 = strResolveTypeIfNeeded;
                            int iMatch = eVar.f98566.match(action, strResolveTypeIfNeeded, scheme, data, categories, strIntern2);
                            if (iMatch >= 0) {
                                if (z2) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(m92898(new int[]{1096232762, 820515742, 1468775265, 2124236744, 1039883511, 135731336, -1233598944, 641881813, 52676118, 405945912, 238496994, -179204920, 385535762, 1417841514}, 27 - (Process.myPid() >> 22)).intern());
                                    sb4.append(Integer.toHexString(iMatch));
                                    Log.v(strIntern2, sb4.toString());
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(eVar);
                                eVar.f98565 = true;
                            } else if (z2) {
                                if (iMatch == -4) {
                                    strIntern = m92898(new int[]{-1994474821, -1329811959, -1023554141, -532399429}, 7 - TextUtils.lastIndexOf("", '0', 0)).intern();
                                } else if (iMatch == -3) {
                                    strIntern = m92897(1263703819 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), MotionEvent.axisFromString("") - 1279070415, (-122) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (short) (Process.myTid() >> 22), (byte) ((-48) - TextUtils.lastIndexOf("", '0'))).intern();
                                } else if (iMatch != -2) {
                                    strIntern = iMatch != -1 ? m92897(1263703837 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), View.combineMeasuredStates(0, 0) - 1279070410, (-123) - TextUtils.indexOf((CharSequence) "", '0', 0), (short) (ViewConfiguration.getScrollDefaultDelay() >> i4), (byte) ('I' - AndroidCharacter.getMirror('0'))).intern() : m92898(new int[]{-2115036932, -1788647705}, TextUtils.indexOf("", "") + 4).intern();
                                } else {
                                    strIntern = m92898(new int[]{-604502973, -709508226}, 4 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern();
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(m92897(1263703753 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.lastIndexOf("", '0') - 1279070395, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 122, (short) TextUtils.getOffsetBefore("", 0), (byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34)).intern());
                                sb5.append(strIntern);
                                Log.v(strIntern2, sb5.toString());
                            }
                        }
                        i6 = i3 + 1;
                        scheme = str;
                        strResolveTypeIfNeeded = str2;
                        i4 = 16;
                        i5 = 12;
                    }
                    if (arrayList2 != null) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            ((e) arrayList2.get(i7)).f98565 = false;
                        }
                        this.f98553.add(new a(intent, arrayList2));
                        if (!this.f98551.hasMessages(1)) {
                            this.f98551.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final synchronized void m92903() {
        try {
            int i3 = f98544;
            int i4 = i3 + 29;
            f98541 = i4 % 128;
            int i5 = i4 % 2;
            this.f98556 = true;
            f98541 = (i3 + 17) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }
}
