package com.json.adqualitysdk.sdk.p209i;

import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ea */
/* JADX INFO: loaded from: classes7.dex */
public final class C13105ea extends C13099dv {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98026 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98027 = 69;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98028;

    /* JADX INFO: renamed from: ﻛ */
    private AbstractC13103dz[] f98029;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz f98030;

    public C13105ea(AbstractC13103dz abstractC13103dz, String str, List<AbstractC13103dz> list, List<AbstractC13103dz> list2, C13090dm c13090dm) {
        super(str, list2, c13090dm);
        this.f98030 = abstractC13103dz;
        if (list != null) {
            AbstractC13103dz[] abstractC13103dzArr = new AbstractC13103dz[list.size()];
            this.f98029 = abstractC13103dzArr;
            list.toArray(abstractC13103dzArr);
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92555(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98027);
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
    private static List<Class> m92556(AbstractC13103dz[] abstractC13103dzArr, C13094dq c13094dq, C13059ci c13059ci) {
        ArrayList arrayList = new ArrayList();
        int length = abstractC13103dzArr.length;
        int i3 = 0;
        while (i3 < length) {
            f98026 = (f98028 + 47) % 128;
            arrayList.add((Class) abstractC13103dzArr[i3].m92552(c13094dq, c13059ci).m92538());
            i3++;
            f98026 = (f98028 + 49) % 128;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0076, code lost:
    
        if ((r1 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0078, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007b, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r8.f98029 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r8.f98029 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        r0 = new java.lang.StringBuilder();
        r0.append(m92555(false, "\u0000", android.view.View.MeasureSpec.getMode(0) + com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor.TS_STREAM_TYPE_AC3, 1 - android.text.TextUtils.indexOf("", "", 0, 0), android.view.View.resolveSizeAndState(0, 0, 0) + 1).intern());
        r0.append(com.json.adqualitysdk.sdk.p209i.AbstractC13103dz.m92549(r8.f98029));
        r0.append(m92555(true, "\u0000", 131 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16), 1 - (android.view.ViewConfiguration.getScrollBarSize() >> 8), 1 - android.text.TextUtils.indexOf("", "")).intern());
        r0 = r0.toString();
        r1 = com.json.adqualitysdk.sdk.p209i.C13105ea.f98026 + com.json.InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        com.json.adqualitysdk.sdk.p209i.C13105ea.f98028 = r1 % 128;
     */
    /* JADX INFO: renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m92557() {
        int i3 = f98028 + 97;
        f98026 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 6 / 0;
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13099dv
    public final boolean equals(Object obj) {
        if (this == obj) {
            int i3 = (f98026 + 87) % 128;
            f98028 = i3;
            int i4 = i3 + 83;
            f98026 = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (obj != null) {
            int i5 = f98026 + 73;
            f98028 = i5 % 128;
            if (i5 % 2 != 0) {
                obj.getClass();
                throw null;
            }
            if (C13105ea.class == obj.getClass()) {
                if (!super.equals(obj)) {
                    f98028 = (f98026 + 27) % 128;
                    return false;
                }
                C13105ea c13105ea = (C13105ea) obj;
                AbstractC13103dz abstractC13103dz = this.f98030;
                if (abstractC13103dz == null ? c13105ea.f98030 != null : !abstractC13103dz.equals(c13105ea.f98030)) {
                    return false;
                }
                AbstractC13103dz[] abstractC13103dzArr = this.f98029;
                AbstractC13103dz[] abstractC13103dzArr2 = c13105ea.f98029;
                if (abstractC13103dzArr != null) {
                    return abstractC13103dzArr.equals(abstractC13103dzArr2);
                }
                if (abstractC13103dzArr2 != null) {
                    return false;
                }
                f98028 = (f98026 + 5) % 128;
                return true;
            }
        }
        return false;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13099dv
    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = super.hashCode() * 31;
        AbstractC13103dz abstractC13103dz = this.f98030;
        int iHashCode3 = 0;
        if (abstractC13103dz != null) {
            f98028 = (f98026 + 39) % 128;
            iHashCode = abstractC13103dz.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (iHashCode2 + iHashCode) * 31;
        AbstractC13103dz[] abstractC13103dzArr = this.f98029;
        if (abstractC13103dzArr != null) {
            int i4 = f98026 + 95;
            f98028 = i4 % 128;
            if (i4 % 2 != 0) {
                abstractC13103dzArr.hashCode();
                throw null;
            }
            iHashCode3 = abstractC13103dzArr.hashCode();
        }
        return i3 + iHashCode3;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13099dv
    public final String toString() {
        f98028 = (f98026 + 119) % 128;
        String strMo92542 = mo92542(m92541());
        f98026 = (f98028 + 43) % 128;
        return strMo92542;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13099dv, com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        Method methodM93223;
        List<Object> listM92540 = m92540(c13094dq, c13059ci);
        AbstractC13103dz abstractC13103dz = this.f98030;
        if ((abstractC13103dz instanceof C13110ef) && ((C13110ef) abstractC13103dz).m92568().equals(m92555(false, "\u0003\u0004\u0006\u0001\ufff6", 180 - (ViewConfiguration.getLongPressTimeout() >> 16), (KeyEvent.getMaxKeyCode() >> 16) + 5, (Process.myTid() >> 22) + 1).intern())) {
            return c13059ci.m92060().m92707().m92704(m92543()).m92502(c13094dq, c13059ci, listM92540).m92536(false);
        }
        Object objM92538 = this.f98030.m92552(c13094dq, c13059ci).m92538();
        if (objM92538 instanceof InterfaceC13060cj) {
            return new C13098du(((InterfaceC13060cj) objM92538).mo91210(m92543(), listM92540, c13059ci.m92052()));
        }
        if (objM92538 instanceof InterfaceC13057cg) {
            String strM92543 = m92543();
            c13059ci.m92052();
            return new C13098du(((InterfaceC13057cg) objM92538).mo92002(c13059ci, strM92543, listM92540, c13094dq));
        }
        if (objM92538 instanceof C13059ci) {
            synchronized (objM92538) {
                try {
                    C13059ci c13059ci2 = (C13059ci) objM92538;
                    C13093dp c13093dpM92058 = c13059ci2.m92058(m92543());
                    if (c13093dpM92058 != null) {
                        return c13093dpM92058.m92502(c13059ci2.m92049(), c13059ci2, listM92540).m92536(false);
                    }
                    String strM92050 = c13059ci.m92050();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92555(true, "\r\b\u0013\u0014\u0002\u0004\u0017\u0004\uffbf\u0011\u000e\u0011\u0011￤\uffbf\u0003\u000e\u0007\u0013\u0004\f\uffbf\u0006", View.combineMeasuredStates(0, 0) + 166, 23 - (ViewConfiguration.getTapTimeout() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 13).intern());
                    sb.append(m92543());
                    C13066cp.m92184(strM92050, sb.toString(), new NoSuchMethodException());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            AbstractC13103dz[] abstractC13103dzArr = this.f98029;
            if (abstractC13103dzArr != null) {
                methodM93223 = C13266ka.m93234(objM92538, m92543(), m92556(abstractC13103dzArr, c13094dq, c13059ci));
            } else {
                methodM93223 = C13266ka.m93223(objM92538, m92543(), listM92540);
            }
            if (methodM93223 != null) {
                return new C13098du(methodM93223.invoke(objM92538, listM92540.toArray()));
            }
            listM92540.add(0, objM92538);
            C13075cy c13075cyM92053 = c13059ci.m92053();
            String strM92544 = m92543();
            c13059ci.m92052();
            return new C13098du(c13075cyM92053.mo92002(c13059ci, strM92544, listM92540, c13094dq));
        } catch (IllegalAccessException e3) {
            String strM92051 = c13059ci.m92050();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m92555(true, "\r\b\u0013\u0014\u0002\u0004\u0017\u0004\uffbf\u0011\u000e\u0011\u0011￤\uffbf\u0003\u000e\u0007\u0013\u0004\f\uffbf\u0006", ExpandableListView.getPackedPositionGroup(0L) + 166, ImageFormat.getBitsPerPixel(0) + 24, 14 - KeyEvent.keyCodeFromString("")).intern());
            sb2.append(this);
            C13066cp.m92184(strM92051, sb2.toString(), e3);
            return null;
        } catch (IllegalArgumentException e4) {
            String strM92052 = c13059ci.m92050();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m92555(true, "\r\b\u0013\u0014\u0002\u0004\u0017\u0004\uffbf\u0011\u000e\u0011\u0011￤\uffbf\u0003\u000e\u0007\u0013\u0004\f\uffbf\u0006", (ViewConfiguration.getPressedStateDuration() >> 16) + 166, ImageFormat.getBitsPerPixel(0) + 24, TextUtils.indexOf("", "", 0, 0) + 14).intern());
            sb3.append(this);
            C13066cp.m92184(strM92052, sb3.toString(), e4);
            return null;
        } catch (Exception e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13099dv
    /* JADX INFO: renamed from: ｋ */
    final String mo92542(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98030);
        sb.append(m92555(true, "\u0000", Gravity.getAbsoluteGravity(0, 0) + BuildConfig.API_LEVEL, (Process.myPid() >> 22) + 1, -TextUtils.lastIndexOf("", '0')).intern());
        sb.append(m92543());
        sb.append(m92557());
        sb.append(m92555(false, "\u0000", (ViewConfiguration.getWindowTouchSlop() >> 8) + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, View.combineMeasuredStates(0, 0) + 1, View.combineMeasuredStates(0, 0) + 1).intern());
        sb.append(AbstractC13103dz.m92549(objArr));
        sb.append(m92555(true, "\u0000", View.resolveSize(0, 0) + InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
        String string = sb.toString();
        f98028 = (f98026 + 35) % 128;
        return string;
    }
}
