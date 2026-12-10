package com.json.adqualitysdk.sdk.p209i;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ExpandableListView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bg */
/* JADX INFO: loaded from: classes7.dex */
public final class C13030bg extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96955 = 36;

    /* JADX INFO: renamed from: ﾇ */
    private static int f96956 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96957 = 1;

    public C13030bg(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m91342(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f96955);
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﺙ */
    public final boolean mo91185() {
        int i3 = f96957 + 53;
        f96956 = i3 % 128;
        if (i3 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻏ */
    public final boolean mo91208() {
        f96956 = (f96957 + 43) % 128;
        return true;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        int i3 = f96957 + 55;
        f96956 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
        return map;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int i3 = f96956 + 23;
        int i4 = i3 % 128;
        f96957 = i4;
        if (i3 % 2 == 0) {
            int i5 = 24 / 0;
        }
        int i6 = i4 + 65;
        f96956 = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        f96957 = (f96956 + 33) % 128;
        String strIntern = m91342(false, "\uffff\b\ufffb￼\u0006\uffff\ufffe", 106 - View.MeasureSpec.getSize(0), 6 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 7 - KeyEvent.getDeadChar(0, 0)).intern();
        int i3 = f96956 + 35;
        f96957 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }
}
