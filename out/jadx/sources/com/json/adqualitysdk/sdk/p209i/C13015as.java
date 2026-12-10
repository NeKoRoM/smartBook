package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.UUID;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.as */
/* JADX INFO: loaded from: classes5.dex */
public final class C13015as extends AbstractC13011ao.AnonymousClass1 {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96560 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f96561 = {'s', '-', 'j', 'i', 'n', 't', 'u', 'v', 'w'};

    /* JADX INFO: renamed from: ｋ */
    private static char f96562 = 3;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96563;

    /* JADX INFO: renamed from: ﾇ */
    private final String f96564;

    public C13015as(C13012ap c13012ap) {
        StringBuilder sb = new StringBuilder();
        sb.append(m91046((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (byte) (ExpandableListView.getPackedPositionChild(0L) + 91), "Í").intern());
        sb.append(UUID.randomUUID().toString().replace(m91046((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, (byte) (126 - ((Process.getThreadPriority(0) + 20) >> 6)), "«").intern(), ""));
        this.f96564 = sb.toString();
        m90992(c13012ap);
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91046(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f96561;
                char c3 = f96562;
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

    /* JADX INFO: renamed from: ｋ */
    public final String m91047() {
        f96563 = (f96560 + 41) % 128;
        String strOptString = m90990().optString(m91046(TextUtils.getTrimmedLength("") + 3, (byte) (86 - TextUtils.indexOf("", "")), "\u0000\u0005Ä").intern(), this.f96564);
        f96560 = (f96563 + 119) % 128;
        return strOptString;
    }
}
