package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.bidmachine.BidMachine;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gb */
/* JADX INFO: loaded from: classes9.dex */
public final class C13160gb implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98238 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static int f98239 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f98240 = {'i', 'o', '.', 'b', 'd', 'm', 'a', 'c', 'h', 'n', 'e', 'B', 'M', 't', 'r', 's', '/', '7', '0', 'l', 'y', 'j', 'k', 'p', 'q'};

    /* JADX INFO: renamed from: ﾒ */
    private static char f98241 = 5;

    /* JADX INFO: renamed from: ﾇ */
    private static String m92623(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98240;
                char c3 = f98241;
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        int packedPositionGroup;
        int gidForName;
        int i3 = f98239 + 41;
        f98238 = i3 % 128;
        if (i3 % 2 == 0) {
            packedPositionGroup = 80 << ExpandableListView.getPackedPositionGroup(0L);
            gidForName = 4 >>> Process.getGidForName("");
        } else {
            packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 24;
            gidForName = Process.getGidForName("") + IronSourceConstants.FIRST_INSTANCE_RESULT;
        }
        return m92623(packedPositionGroup, (byte) gidForName, "\u0001\u0002\u0003\u0004\u0001\u0000\u0006\u0007\b\t\u0004\u0005\f\u0000\n\u0001\u0002\u000e\u0007\b\u0005\u0003\u0005\u000e").intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92623((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 20, (byte) (124 - Drawable.resolveOpacity(0, 0)), "\u0006\u0002êê\f\u0005\u000b\u0003\n\u0013\u0012\u0001\u0001\u0000\u0006\u0007\b\t\u0004\u0005á").intern(), m92623((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 3, (byte) (TextUtils.indexOf((CharSequence) "", '0') + 59), "\u0016\u0007j").intern());
        f98239 = (f98238 + 59) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        Class<BidMachine> cls;
        int i3 = f98239 + 15;
        int i4 = i3 % 128;
        f98238 = i4;
        if (i3 % 2 == 0) {
            cls = BidMachine.class;
            int i5 = 81 / 0;
        } else {
            cls = BidMachine.class;
        }
        f98239 = (i4 + 61) % 128;
        return cls;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98238 = (f98239 + 55) % 128;
        String strIntern = m92623(7 - TextUtils.lastIndexOf("", '0'), (byte) (119 - (Process.myTid() >> 22)), "\t\u0001\u0006\u0002\u0010\u0004\u0005\u0018").intern();
        f98239 = (f98238 + 29) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13033bj c13033bj = new C13033bj(m92623(((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52493VT, (byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 6), "\u0004\u0001\u0000\t\u0007\b\u0005\u0003\u0005\u000e").intern());
        f98238 = (f98239 + 79) % 128;
        return c13033bj;
    }
}
