package com.facebook.ads.redexgen.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2o */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C72432o {
    public static C72432o A05;
    public static byte[] A06;
    public static final Object A07;
    public final Context A00;
    public final Handler A01;
    public final HashMap<BroadcastReceiver, ArrayList<C72422n>> A04 = new HashMap<>();
    public final HashMap<String, ArrayList<C72422n>> A03 = new HashMap<>();
    public final ArrayList<C72412m> A02 = new ArrayList<>();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{Ascii.f52493VT, Ascii.f52493VT, 109, 66, 71, 95, 78, 89, Ascii.f52493VT, 79, 66, 79, Ascii.f52493VT, 69, 68, 95, Ascii.f52493VT, 70, 74, 95, 72, 67, 17, Ascii.f52493VT, 95, 95, 57, Ascii.SYN, 19, Ascii.f52493VT, Ascii.SUB, Ascii.f52480CR, 95, Ascii.DC2, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52483FS, Ascii.ETB, Ascii.SUB, Ascii.ESC, 94, 95, 95, Ascii.DC2, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52483FS, Ascii.ETB, 66, 79, 7, 42, 101, 108, 42, 99, 100, 126, 111, 100, 126, 42, 37, 118, 102, 109, 96, 104, 96, 37, 86, 116, 99, 126, 120, 121, 55, 123, 126, 100, 99, 45, 55, 84, 119, 123, 121, 116, 90, 106, 119, 121, 124, 123, 121, 107, 108, 85, 121, 118, 121, Ascii.DEL, 125, 106, Ascii.CAN, 52, 33, 54, 61, 60, 59, 50, 117, 52, 50, 52, 60, 59, 38, 33, 117, 51, 60, 57, 33, 48, 39, 117, Ascii.CAN, 47, 57, 37, 38, 60, 35, 36, 45, 106, 62, 51, 58, 47, 106, 56, 58, 45, 48, 54, 55, 78, 76, 89, 72, 74, 66, 95, 84, Ascii.f52482FF, 9, Ascii.f52483FS, 9, 72, 69, 76, 89, 91, 64, 69, 64, 65, 89, 64, Ascii.f52490SO, 92, 75, 79, 93, 65, 64};
    }

    static {
        A03();
        A07 = new Object();
    }

    public C72432o(Context context) {
        this.A00 = context;
        final Looper mainLooper = context.getMainLooper();
        this.A01 = new Handler(mainLooper) { // from class: com.facebook.ads.redexgen.X.2l
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        this.A00.A02();
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            }
        };
    }

    public static C72432o A00(Context context) {
        C72432o c72432o;
        synchronized (A07) {
            if (A05 == null) {
                A05 = new C72432o(context.getApplicationContext());
            }
            c72432o = A05;
        }
        return c72432o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        C72412m[] c72412mArr;
        while (true) {
            synchronized (this.A04) {
                int size = this.A02.size();
                if (size > 0) {
                    c72412mArr = new C72412m[size];
                    this.A02.toArray(c72412mArr);
                    this.A02.clear();
                } else {
                    return;
                }
            }
            for (C72412m c72412m : c72412mArr) {
                int j3 = c72412m.A01.size();
                for (int nbr = 0; nbr < j3; nbr++) {
                    C72422n c72422n = c72412m.A01.get(nbr);
                    if (!c72422n.A01) {
                        c72422n.A02.onReceive(this.A00, c72412m.A00);
                    }
                }
            }
        }
    }

    public final void A05(BroadcastReceiver broadcastReceiver) {
        synchronized (this.A04) {
            ArrayList<C72422n> arrayListRemove = this.A04.remove(broadcastReceiver);
            if (arrayListRemove == null) {
                return;
            }
            for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                C72422n c72422n = arrayListRemove.get(size);
                c72422n.A01 = true;
                for (int j3 = 0; j3 < c72422n.A03.countActions(); j3++) {
                    String action = c72422n.A03.getAction(j3);
                    ArrayList<C72422n> arrayList = this.A03.get(action);
                    if (arrayList != null) {
                        int i3 = arrayList.size();
                        for (int i4 = i3 - 1; i4 >= 0; i4--) {
                            C72422n c72422n2 = arrayList.get(i4);
                            if (c72422n2.A02 == broadcastReceiver) {
                                c72422n2.A01 = true;
                                arrayList.remove(i4);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.A03.remove(action);
                        }
                    }
                }
            }
        }
    }

    public final void A06(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.A04) {
            C72422n c72422n = new C72422n(intentFilter, broadcastReceiver);
            ArrayList<C72422n> arrayList = this.A04.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.A04.put(broadcastReceiver, arrayList);
            }
            arrayList.add(c72422n);
            for (int i3 = 0; i3 < intentFilter.countActions(); i3++) {
                String action = intentFilter.getAction(i3);
                ArrayList<C72422n> arrayList2 = this.A03.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.A03.put(action, arrayList2);
                }
                arrayList2.add(c72422n);
            }
        }
    }

    public final boolean A07(Intent intent) {
        String strA01;
        synchronized (this.A04) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.A00.getContentResolver());
            Uri data = intent.getData();
            String action2 = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean debug = (intent.getFlags() & 8) != 0;
            if (debug) {
                StringBuilder sb = new StringBuilder();
                String type = A01(128, 15, 117);
                StringBuilder sbAppend = sb.append(type).append(strResolveTypeIfNeeded);
                String type2 = A01(62, 8, 58);
                StringBuilder sbAppend2 = sbAppend.append(type2).append(action2);
                String type3 = A01(51, 11, 53);
                sbAppend2.append(type3).append(intent).toString();
            }
            HashMap<String, ArrayList<C72422n>> map = this.A03;
            String type4 = intent.getAction();
            ArrayList<C72422n> arrayList = map.get(type4);
            if (arrayList != null) {
                if (debug) {
                    StringBuilder sb2 = new StringBuilder();
                    String type5 = A01(70, 13, 40);
                    sb2.append(type5).append(arrayList).toString();
                }
                ArrayList arrayList2 = null;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    C72422n c72422n = arrayList.get(i3);
                    if (debug) {
                        StringBuilder sb3 = new StringBuilder();
                        String type6 = A01(104, 24, 106);
                        sb3.append(type6).append(c72422n.A03).toString();
                    }
                    if (!c72422n.A00) {
                        int iMatch = c72422n.A03.match(action, strResolveTypeIfNeeded, action2, data, categories, A01(83, 21, 39));
                        if (iMatch >= 0) {
                            if (debug) {
                                String str = A01(24, 27, 64) + Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c72422n);
                            c72422n.A00 = true;
                        } else if (debug) {
                            switch (iMatch) {
                                case C16907C.RESULT_BUFFER_READ /* -4 */:
                                    strA01 = A01(149, 8, 18);
                                    break;
                                case -3:
                                    strA01 = A01(143, 6, 102);
                                    break;
                                case -2:
                                    strA01 = A01(157, 4, 87);
                                    break;
                                case -1:
                                    strA01 = A01(161, 4, 3);
                                    break;
                                default:
                                    strA01 = A01(165, 14, 17);
                                    break;
                            }
                            String str2 = A01(0, 24, 20) + strA01;
                        }
                    }
                }
                if (arrayList2 != null) {
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        ((C72422n) arrayList2.get(i4)).A00 = false;
                    }
                    this.A02.add(new C72412m(intent, arrayList2));
                    if (!this.A01.hasMessages(1)) {
                        this.A01.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
