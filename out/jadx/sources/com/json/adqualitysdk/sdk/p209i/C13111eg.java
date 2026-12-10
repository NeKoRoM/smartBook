package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.eg */
/* JADX INFO: loaded from: classes2.dex */
public final class C13111eg extends AbstractC13107ec {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98058 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98059 = 126;

    /* JADX INFO: renamed from: ｋ */
    private static int f98060;

    public C13111eg(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92569(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98059);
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        int i3 = f98058 + 13;
        f98060 = i3 % 128;
        try {
            if (i3 % 2 != 0) {
                m92560().m92552(c13094dq, c13059ci);
                boolean z2 = m92561().m92552(c13094dq, c13059ci).m92538() instanceof JSONObject;
                throw null;
            }
            C13098du c13098duM92552 = m92560().m92552(c13094dq, c13059ci);
            Object objM92538 = m92561().m92552(c13094dq, c13059ci).m92538();
            if (objM92538 instanceof JSONObject) {
                return new C13098du(((JSONObject) objM92538).opt((String) c13098duM92552.m92538()));
            }
            if (objM92538 instanceof JSONArray) {
                return new C13098du(((JSONArray) objM92538).opt(c13098duM92552.m92533().intValue()));
            }
            if (objM92538 instanceof Map) {
                return new C13098du(((Map) objM92538).get(c13098duM92552.m92538()));
            }
            if (objM92538 instanceof List) {
                C13098du c13098du = new C13098du(((List) objM92538).get(c13098duM92552.m92533().intValue()));
                f98060 = (f98058 + 57) % 128;
                return c13098du;
            }
            if (objM92538.getClass().isArray()) {
                C13098du c13098du2 = new C13098du(((Object[]) objM92538)[c13098duM92552.m92533().intValue()]);
                int i4 = f98058 + 99;
                f98060 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 25 / 0;
                }
                return c13098du2;
            }
            String strM92050 = c13059ci.m92050();
            StringBuilder sb = new StringBuilder();
            sb.append(m92569(false, "\r\u000f\u0002\u0010\u0010\u0006\f\u000bﾽ￢\u000f\u000f\f\u000fﾽ\u0002\u0013\ufffe\t\u0012\ufffe\u0011\u0006\u000b\u0004ﾽ\u0010\u0012\uffff\u0010\u0000\u000f\u0006\r\u0011ﾽ\u0004\u0002\u0011ﾽ\u0002\u0015", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 226, 43 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 9 - Color.alpha(0)).intern());
            sb.append(this);
            sb.append(m92550());
            sb.append(m92569(false, "\u0019\u0017\tￄ\uffff\u0001ￄ\u0013\u0012ￄ\u0019\u0012\u0017\u0019\u0014\u0014\u0013\u0016\u0018\t\bￄ\u0013\u0006\u000e\t\u0007\u0018ￄ\uffdeￄ\u0018\u0016\u001d\r\u0012\u000bￄ\u0018\u0013ￄ", (ViewConfiguration.getFadingEdgeLength() >> 16) + 218, 41 - (ViewConfiguration.getEdgeSlop() >> 16), 30 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern());
            sb.append(objM92538);
            C13066cp.m92184(strM92050, sb.toString(), null);
            return new C13098du(null);
        } catch (Exception e3) {
            String strM92051 = c13059ci.m92050();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m92569(false, "\r\u000f\u0002\u0010\u0010\u0006\f\u000bﾽ￢\u000f\u000f\f\u000fﾽ\u0002\u0013\ufffe\t\u0012\ufffe\u0011\u0006\u000b\u0004ﾽ\u0010\u0012\uffff\u0010\u0000\u000f\u0006\r\u0011ﾽ\u0004\u0002\u0011ﾽ\u0002\u0015", ExpandableListView.getPackedPositionType(0L) + 225, 43 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 9 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
            sb2.append(this);
            sb2.append(m92550());
            C13066cp.m92184(strM92051, sb2.toString(), e3);
        }
    }
}
