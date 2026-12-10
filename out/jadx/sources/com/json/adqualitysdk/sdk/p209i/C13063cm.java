package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.view.KeyEvent;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cm */
/* JADX INFO: loaded from: classes11.dex */
public final class C13063cm extends C13078da {

    /* JADX INFO: renamed from: ﻛ */
    private static int f97600 = 174;

    /* JADX INFO: renamed from: ｋ */
    private static int f97601 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f97602 = 1;

    /* JADX INFO: renamed from: ﻐ */
    public static Object m92145(C13059ci c13059ci, List<Object> list) {
        JSONObject jSONObject;
        boolean zBooleanValue;
        String str = (String) C13078da.m92277(list, 0, String.class);
        StringBuilder sb = new StringBuilder();
        sb.append(c13059ci.m92050());
        sb.append(m92146(true, "\u0000", 233 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 1 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1 - KeyEvent.keyCodeFromString("")).intern());
        sb.append(Integer.toHexString(str.hashCode()));
        String string = sb.toString();
        Throwable th = (Throwable) C13078da.m92277(list, 1, Throwable.class);
        if (list.size() > 2) {
            if (C13078da.m92280(list, 2, JSONObject.class)) {
                f97602 = (f97601 + 101) % 128;
                JSONObject jSONObject2 = (JSONObject) C13078da.m92277(list, 2, JSONObject.class);
                if (list.size() > 3) {
                    int i3 = f97602 + 59;
                    f97601 = i3 % 128;
                    if (i3 % 2 == 0 ? !(!C13078da.m92280(list, 3, Boolean.class)) : C13078da.m92280(list, 2, Boolean.class)) {
                        jSONObject = jSONObject2;
                        zBooleanValue = ((Boolean) C13078da.m92277(list, 3, Boolean.class)).booleanValue();
                    }
                }
                jSONObject = jSONObject2;
                zBooleanValue = false;
            } else if (C13078da.m92280(list, 2, Boolean.class)) {
                f97601 = (f97602 + 85) % 128;
                zBooleanValue = ((Boolean) C13078da.m92277(list, 2, Boolean.class)).booleanValue();
                jSONObject = null;
            } else {
                jSONObject = null;
                zBooleanValue = false;
            }
            C13262jw.m93193(c13059ci.m92050(), str, string, th, jSONObject, zBooleanValue);
            f97602 = (f97601 + 51) % 128;
        } else {
            C13262jw.m93193(c13059ci.m92050(), str, string, th, (JSONObject) null, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92146(boolean z2, String str, int i3, int i4, int i5) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C12995a.f96254) {
            try {
                char[] cArr2 = new char[i4];
                C12995a.f96253 = 0;
                while (true) {
                    int i6 = C12995a.f96253;
                    if (i6 >= i4) {
                        break;
                    }
                    C12995a.f96251 = cArr[i6];
                    cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                    int i7 = C12995a.f96253;
                    cArr2[i7] = (char) (cArr2[i7] - f97600);
                    C12995a.f96253 = i7 + 1;
                }
                if (i5 > 0) {
                    C12995a.f96252 = i5;
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr2, 0, cArr3, 0, i4);
                    int i8 = C12995a.f96252;
                    System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                    int i9 = C12995a.f96252;
                    System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i10 = C12995a.f96253;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr4[i10] = cArr2[(i4 - i10) - 1];
                        C12995a.f96253 = i10 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
