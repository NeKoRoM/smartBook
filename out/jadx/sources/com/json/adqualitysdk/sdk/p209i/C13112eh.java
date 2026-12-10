package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.eh */
/* JADX INFO: loaded from: classes12.dex */
public final class C13112eh extends AbstractC13107ec {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98061 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98062 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98063 = {'E', 'r', 'o', ' ', 'e', 'v', 'a', 'l', 'u', 't', 'i', 'n', 'g', 's', 'b', 'c', 'p', 'x', ':', 'y', '[', ']', 'd', 'j', C13832nb.f102278T};

    /* JADX INFO: renamed from: ﾒ */
    private static char f98064 = 5;

    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13103dz f98065;

    public C13112eh(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, AbstractC13103dz abstractC13103dz3, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
        this.f98065 = abstractC13103dz3;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92570(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98063;
                char c3 = f98064;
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

    /* JADX INFO: renamed from: ﾒ */
    private AbstractC13103dz m92571() {
        AbstractC13103dz abstractC13103dz;
        int i3 = f98061 + 41;
        int i4 = i3 % 128;
        f98062 = i4;
        if (i3 % 2 == 0) {
            abstractC13103dz = this.f98065;
            int i5 = 61 / 0;
        } else {
            abstractC13103dz = this.f98065;
        }
        f98061 = (i4 + 47) % 128;
        return abstractC13103dz;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13112eh.f98061 = (r1 + 59) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (com.json.adqualitysdk.sdk.p209i.C13112eh.class == r5.getClass()) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (super.equals(r5) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        r5 = com.json.adqualitysdk.sdk.p209i.C13112eh.f98062 + 1;
        com.json.adqualitysdk.sdk.p209i.C13112eh.f98061 = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if ((r5 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r5 = (com.json.adqualitysdk.sdk.p209i.C13112eh) r5;
        r0 = r4.f98065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r1 = com.json.adqualitysdk.sdk.p209i.C13112eh.f98061 + 35;
        com.json.adqualitysdk.sdk.p209i.C13112eh.f98062 = r1 % 128;
        r1 = r1 % 2;
        r5 = r5.f98065;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if (r1 == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        return r0.equals(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        r0.equals(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r5.f98065 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r5 == null) goto L31;
     */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13107ec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        int i3 = f98061 + 47;
        int i4 = i3 % 128;
        f98062 = i4;
        if (i3 % 2 == 0) {
            int i5 = 29 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13107ec
    public final int hashCode() {
        int iHashCode;
        f98061 = (f98062 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        int iHashCode2 = super.hashCode() * 31;
        AbstractC13103dz abstractC13103dz = this.f98065;
        if (abstractC13103dz != null) {
            iHashCode = abstractC13103dz.hashCode();
        } else {
            f98061 = (f98062 + 123) % 128;
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13107ec
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(m92570(KeyEvent.keyCodeFromString("") + 3, (byte) (68 - TextUtils.indexOf("", "", 0)), "\u0004\u0017d").intern());
        sb.append(m92571().toString());
        String string = sb.toString();
        int i3 = f98061 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f98062 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098duM92552 = m92560().m92552(c13094dq, c13059ci);
        C13098du c13098duM92553 = m92571().m92552(c13094dq, c13059ci);
        try {
            Object objM92538 = m92561().m92552(c13094dq, c13059ci).m92538();
            if (objM92538 instanceof JSONObject) {
                int i3 = f98062 + 9;
                f98061 = i3 % 128;
                if (i3 % 2 != 0) {
                    ((JSONObject) objM92538).put((String) c13098duM92552.m92538(), c13098duM92553.m92538());
                    throw null;
                }
                ((JSONObject) objM92538).put((String) c13098duM92552.m92538(), c13098duM92553.m92538());
            } else if (objM92538 instanceof JSONArray) {
                int i4 = f98062 + 97;
                f98061 = i4 % 128;
                if (i4 % 2 != 0) {
                    ((JSONArray) objM92538).put(c13098duM92552.m92533().intValue(), c13098duM92553.m92538());
                    throw null;
                }
                ((JSONArray) objM92538).put(c13098duM92552.m92533().intValue(), c13098duM92553.m92538());
            } else if (objM92538 instanceof Map) {
                f98061 = (f98062 + 63) % 128;
                ((Map) objM92538).put(c13098duM92552.m92538(), c13098duM92553.m92538());
            } else if (objM92538 instanceof List) {
                ((List) objM92538).set(c13098duM92552.m92533().intValue(), c13098duM92553.m92538());
            } else if (objM92538.getClass().isArray()) {
                ((Object[]) objM92538)[c13098duM92552.m92533().intValue()] = c13098duM92553.m92538();
            } else {
                String strM92050 = c13059ci.m92050();
                StringBuilder sb = new StringBuilder();
                sb.append(m92570(View.resolveSize(0, 0) + 42, (byte) (61 - Gravity.getAbsoluteGravity(0, 0)), "\u0001\u0002\u0002\u0003\u0002\u0004\u0000\t\u0007\b\t\u0007\u0005\u000e\f\r\b\u0012\t\r\n\u0012\u0000\u000b\u0013\u0006\u0001\u0012\t\u0005\u0004\u0000\u0012\u0011\u0002\u0000°°\f\u0000\r\u0001").intern());
                sb.append(this);
                sb.append(m92550());
                sb.append(m92570(TextUtils.getOffsetBefore("", 0) + 41, (byte) (KeyEvent.keyCodeFromString("") + 34), "\u0017\b\u0006\u0004\u000f\u000e\f\r\u0004\b\u0003\u0004\r\u0012\u0000\u0004\u0015\u0016\u0004\u0003\r\u0001\u0006\r\u0012\r\u0092\u0092\u0003\u0002\u000e\t\u0017\u0002\u0004\f\u0018\u0003\u0013\u0005B").intern());
                sb.append(objM92538);
                C13066cp.m92184(strM92050, sb.toString(), null);
            }
        } catch (Exception e3) {
            String strM92051 = c13059ci.m92050();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m92570(ExpandableListView.getPackedPositionGroup(0L) + 42, (byte) (61 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0001\u0002\u0002\u0003\u0002\u0004\u0000\t\u0007\b\t\u0007\u0005\u000e\f\r\b\u0012\t\r\n\u0012\u0000\u000b\u0013\u0006\u0001\u0012\t\u0005\u0004\u0000\u0012\u0011\u0002\u0000°°\f\u0000\r\u0001").intern());
            sb2.append(this);
            sb2.append(m92550());
            C13066cp.m92184(strM92051, sb2.toString(), e3);
        }
        return c13098duM92553;
    }
}
