package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.iv */
/* JADX INFO: loaded from: classes.dex */
public final class C13234iv {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98681 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98682 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98683 = 148;

    /* JADX INFO: renamed from: ｋ */
    private String f98684;

    /* JADX INFO: renamed from: ﾒ */
    private JSONObject f98685;

    C13234iv(JSONObject jSONObject) {
        this(jSONObject, UUID.randomUUID().toString());
    }

    C13234iv(JSONObject jSONObject, String str) {
        this.f98685 = jSONObject;
        this.f98684 = str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92948(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98683);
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

    /* JADX INFO: renamed from: ﻐ */
    public final JSONObject m92949() {
        int i3 = f98682;
        JSONObject jSONObject = this.f98685;
        int i4 = i3 + 29;
        f98681 = i4 % 128;
        if (i4 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final JSONObject m92950() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m92948(false, "\ufff9\f\ufff9\b\u0007\u000b\fￜ", TextUtils.getTrimmedLength("") + 252, 7 - TextUtils.indexOf((CharSequence) "", '0'), Color.rgb(0, 0, 0) + 16777219).intern(), this.f98685);
        jSONObject.put(m92948(false, "\b￼\ufff7\b", 257 - View.MeasureSpec.getSize(0), TextUtils.indexOf((CharSequence) "", '0') + 5, 3 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), this.f98684);
        int i3 = f98681 + 31;
        f98682 = i3 % 128;
        if (i3 % 2 != 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92951() {
        int i3 = f98682;
        int i4 = i3 + 17;
        f98681 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        String str = this.f98684;
        int i5 = i3 + 91;
        f98681 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 59 / 0;
        }
        return str;
    }
}
