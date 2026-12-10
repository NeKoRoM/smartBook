package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ka */
/* JADX INFO: loaded from: classes13.dex */
public class C13266ka {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98997 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static Map<d, Method> f98998 = null;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98999 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static int f99000;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ka$d */
    /* JADX INFO: loaded from: classes9.dex */
    static class d {

        /* JADX INFO: renamed from: ﻏ */
        private static int f99001 = 1;

        /* JADX INFO: renamed from: ﻛ */
        private static char[] f99002 = {C13832nb.f102278T, 't', 'n', 'l', 'n', 'n', 'k', 'k', 'g', 'e', 'T', 'T', 'i', 'k', 'n', 'l', 'Y', '9', 's', 'X', 'U', '^', 'X', 'f', 'g', 'd', 'k', '[', 'W', 'f', 's', 236, 238, 214, 183, 174, 171, 203, 226, 222, 241, 243, 240, 238, 222, '9', 'X', '4', '&', 'F', 'W', 'Y', 'l', 'U', 'W', 'f', 'j', 's', 'l'};

        /* JADX INFO: renamed from: ｋ */
        private static int f99003;

        /* JADX INFO: renamed from: ﻐ */
        private Class f99004;

        /* JADX INFO: renamed from: ﾇ */
        private List<Class> f99005;

        /* JADX INFO: renamed from: ﾒ */
        private String f99006;

        public d(Object obj, String str, List<Class> list) {
            if (obj instanceof Class) {
                this.f99004 = (Class) obj;
            } else {
                this.f99004 = obj.getClass();
            }
            this.f99006 = str;
            this.f99005 = list;
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m93241(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (C13158g.f98230) {
                try {
                    int i3 = iArr[0];
                    int i4 = iArr[1];
                    int i5 = iArr[2];
                    int i6 = iArr[3];
                    char[] cArr = new char[i4];
                    System.arraycopy(f99002, i3, cArr, 0, i4);
                    if (bArr != null) {
                        char[] cArr2 = new char[i4];
                        C13158g.f98229 = 0;
                        char c3 = 0;
                        while (true) {
                            int i7 = C13158g.f98229;
                            if (i7 >= i4) {
                                break;
                            }
                            if (bArr[i7] == 1) {
                                cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                            } else {
                                cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                            }
                            c3 = cArr2[i7];
                            C13158g.f98229 = i7 + 1;
                        }
                        cArr = cArr2;
                    }
                    if (i6 > 0) {
                        char[] cArr3 = new char[i4];
                        System.arraycopy(cArr, 0, cArr3, 0, i4);
                        int i8 = i4 - i6;
                        System.arraycopy(cArr3, 0, cArr, i8, i6);
                        System.arraycopy(cArr3, i6, cArr, 0, i8);
                    }
                    if (z2) {
                        char[] cArr4 = new char[i4];
                        C13158g.f98229 = 0;
                        while (true) {
                            int i9 = C13158g.f98229;
                            if (i9 >= i4) {
                                break;
                            }
                            cArr4[i9] = cArr[(i4 - i9) - 1];
                            C13158g.f98229 = i9 + 1;
                        }
                        cArr = cArr4;
                    }
                    if (i5 > 0) {
                        C13158g.f98229 = 0;
                        while (true) {
                            int i10 = C13158g.f98229;
                            if (i10 >= i4) {
                                break;
                            }
                            cArr[i10] = (char) (cArr[i10] - iArr[2]);
                            C13158g.f98229 = i10 + 1;
                        }
                    }
                    str2 = new String(cArr);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                int i3 = f99001 + 33;
                f99003 = i3 % 128;
                return i3 % 2 == 0;
            }
            if (obj != null) {
                f99003 = (f99001 + 113) % 128;
                if (d.class == obj.getClass()) {
                    d dVar = (d) obj;
                    if (!this.f99004.equals(dVar.f99004)) {
                        f99001 = (f99003 + 75) % 128;
                        return false;
                    }
                    if (this.f99006.equals(dVar.f99006)) {
                        return this.f99005.equals(dVar.f99005);
                    }
                    int i4 = f99003 + 69;
                    f99001 = i4 % 128;
                    if (i4 % 2 != 0) {
                        return false;
                    }
                    throw null;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i3 = f99003 + 101;
            f99001 = i3 % 128;
            int iHashCode = (i3 % 2 == 0 ? ((this.f99004.hashCode() >>> 80) % this.f99006.hashCode()) / 11 : ((this.f99004.hashCode() * 31) + this.f99006.hashCode()) * 31) + this.f99005.hashCode();
            f99003 = (f99001 + 81) % 128;
            return iHashCode;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(m93241("\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000", true, new int[]{0, 17, 0, 0}).intern());
            sb.append(m93241("\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001", false, new int[]{17, 13, 0, 3}).intern());
            sb.append(this.f99004);
            sb.append(m93241("\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000", false, new int[]{30, 15, 133, 5}).intern());
            sb.append(this.f99006);
            sb.append('\'');
            sb.append(m93241("\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000", false, new int[]{45, 14, 0, 2}).intern());
            sb.append(this.f99005);
            sb.append('}');
            String string = sb.toString();
            int i3 = f99001 + 87;
            f99003 = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            throw null;
        }
    }

    static {
        m93231();
        f98998 = new ConcurrentHashMap();
        f99000 = (f98999 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static Constructor m93222(Class cls, List<Object> list) {
        Constructor<?>[] constructors = cls.getConstructors();
        int length = constructors.length;
        f98999 = (f99000 + 7) % 128;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = f98999 + 27;
            f99000 = i4 % 128;
            if (i4 % 2 != 0) {
                int length2 = constructors[i3].getParameterTypes().length;
                list.size();
                throw null;
            }
            Constructor<?> constructor = constructors[i3];
            if (constructor.getParameterTypes().length == list.size() && m93224(constructor, list)) {
                return constructor;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻐ */
    public static Method m93223(Object obj, String str, List<Object> list) {
        Method methodM93230;
        d dVar = new d(obj, str, m93227(list));
        Method method = f98998.get(dVar);
        if (method != null) {
            if (m93232(method.getParameterTypes(), list)) {
                int i3 = f98999 + 37;
                f99000 = i3 % 128;
                if (i3 % 2 == 0) {
                    return method;
                }
                throw null;
            }
            String strIntern = m93233(false, "￪�\ufffe\u0004�\ufffb\f\u0001\u0007\u0006￭\f\u0001\u0004\u000b", Color.argb(0, 0, 0, 0) + IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 14 - Process.getGidForName(""), Color.green(0) + 15).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93233(true, "ￂ\u0006\u0011\n\u0016\u0007\u000fￂ\u0006\u0007\n\u0005\u0003\u0005ￂ\t\u0010\u000b\u0016\u0016\u0007\tￂ\u0014\u0011\u0014\u0014\uffe7", 130 - (Process.myTid() >> 22), 29 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52484GS).intern());
            sb.append(dVar);
            C13066cp.m92184(strIntern, sb.toString(), null);
        }
        if (obj instanceof Class) {
            methodM93230 = m93237((Class) obj, str, list, true);
            if (methodM93230 == null) {
                f99000 = (f98999 + 93) % 128;
                methodM93230 = m93230(Class.class, str, list);
            }
        } else {
            methodM93230 = m93230(obj, str, list);
        }
        if (methodM93230 != null) {
            f98998.put(dVar, methodM93230);
            f99000 = (f98999 + 81) % 128;
        }
        return methodM93230;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m93224(Constructor constructor, List<Object> list) {
        boolean zM93232;
        int i3 = f98999 + 49;
        f99000 = i3 % 128;
        int i4 = i3 % 2;
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        if (i4 != 0) {
            zM93232 = m93232(parameterTypes, list);
            int i5 = 17 / 0;
        } else {
            zM93232 = m93232(parameterTypes, list);
        }
        int i6 = f98999 + 121;
        f99000 = i6 % 128;
        if (i6 % 2 == 0) {
            return zM93232;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m93225(Method method, List<Object> list) {
        f99000 = (f98999 + 57) % 128;
        boolean zM93232 = m93232(method.getParameterTypes(), list);
        int i3 = f99000 + 77;
        f98999 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 54 / 0;
        }
        return zM93232;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static Object m93226(Class cls, List<Object> list) throws Exception {
        f98999 = (f99000 + 33) % 128;
        Object objNewInstance = m93222(cls, list).newInstance(list.toArray());
        int i3 = f98999 + 87;
        f99000 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 61 / 0;
        }
        return objNewInstance;
    }

    /* JADX INFO: renamed from: ﻛ */
    private static List<Class> m93227(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                f98999 = (f99000 + 33) % 128;
                arrayList.add(obj.getClass());
            } else {
                arrayList.add(Object.class);
            }
        }
        f99000 = (f98999 + 9) % 128;
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0155  */
    /* JADX WARN: Code duplicated, block: B:103:0x015c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0162  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x0113  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:85:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0132  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138  */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0151  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Iterative traversal limit reached: limit: 575, visitor: jadx.core.dex.visitors.regions.IfRegionVisitor$RemoveRedundantElseVisitor, blocks count: 115
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:51)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:46)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: ﻛ */
    private static boolean m93228(java.lang.Class r10, java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.json.adqualitysdk.sdk.p209i.C13266ka.m93228(java.lang.Class, java.lang.Object):boolean");
    }

    /* JADX INFO: renamed from: ｋ */
    public static Class m93229(String str, boolean z2) {
        int i3 = f98999 + 53;
        f99000 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                return Class.forName(str);
            }
            Class.forName(str);
            throw null;
        } catch (Throwable th) {
            if (z2) {
                String strIntern = m93233(false, "￪�\ufffe\u0004�\ufffb\f\u0001\u0007\u0006￭\f\u0001\u0004\u000b", 140 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 15, 15 - Gravity.getAbsoluteGravity(0, 0)).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m93233(true, "\u001a\b\u0013￪ￇ\u001a", TextUtils.lastIndexOf("", '0', 0, 0) + WebSocketProtocol.PAYLOAD_SHORT, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 5, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 5).intern());
                sb.append(str);
                sb.append(m93233(false, "\u0011\u0016ￂ\b\u0011\u0017\u0010\u0006ￂ\u0010", View.combineMeasuredStates(0, 0) + TsExtractor.TS_STREAM_TYPE_HDMV_DTS, ExpandableListView.getPackedPositionChild(0L) + 11, 8 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern());
                C13066cp.m92184(strIntern, sb.toString(), th);
                f98999 = (f99000 + 79) % 128;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static Method m93230(Object obj, String str, List<Object> list) {
        f99000 = (f98999 + 23) % 128;
        Method methodM93237 = m93237(obj.getClass(), str, list, false);
        f99000 = (f98999 + 17) % 128;
        return methodM93237;
    }

    /* JADX INFO: renamed from: ｋ */
    static void m93231() {
        f98997 = 36;
    }

    /* JADX INFO: renamed from: ｋ */
    private static boolean m93232(Class[] clsArr, List<Object> list) {
        for (int i3 = 0; i3 < clsArr.length; i3++) {
            f98999 = (f99000 + InterfaceC13347c3.d.b.f99513d) % 128;
            Object obj = list.get(i3);
            if (obj != null || !(!Object.class.isAssignableFrom(clsArr[i3]))) {
                if (obj != null) {
                    int i4 = f98999 + 53;
                    f99000 = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 20 / 0;
                        if (!m93228(clsArr[i3], obj)) {
                        }
                    } else if (!m93228(clsArr[i3], obj)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93233(boolean z2, String str, int i3, int i4, int i5) {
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
                    cArr2[i7] = (char) (cArr2[i7] - f98997);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.reflect.Method] */
    /* JADX INFO: renamed from: ﾇ */
    public static Method m93234(Object obj, String str, List<Class> list) {
        f99000 = (f98999 + 117) % 128;
        try {
            Class<?>[] clsArrM93238 = m93238(list);
            if (!(obj instanceof Class)) {
                return obj.getClass().getMethod(str, clsArrM93238);
            }
            f98999 = (f99000 + 1) % 128;
            try {
                obj = ((Class) obj).getMethod(str, clsArrM93238);
                return obj;
            } catch (NoSuchMethodException unused) {
                return Class.class.getMethod(str, clsArrM93238);
            }
        } catch (NoSuchMethodException e3) {
            String strIntern = m93233(false, "￪�\ufffe\u0004�\ufffb\f\u0001\u0007\u0006￭\f\u0001\u0004\u000b", 140 - (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, 15 - Gravity.getAbsoluteGravity(0, 0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93233(false, "\r.\uffdf￦", TextUtils.getOffsetBefore("", 0) + 101, 4 - (Process.myPid() >> 22), (-16777212) - Color.rgb(0, 0, 0)).intern());
            sb.append(str);
            sb.append(m93233(true, "\uffc8\u001a\u0017\u000e\uffc8\f\u0016\u001d\u0017\u000e\uffc8\f\u0017\u0010\u001c\r\u0015\uffc8ￏ", (ViewConfiguration.getPressedStateDuration() >> 16) + MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 19, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19).intern());
            sb.append(obj);
            C13066cp.m92184(strIntern, sb.toString(), e3);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX INFO: renamed from: ﾇ */
    public static boolean m93235(Class cls, List<String> list) {
        int i3;
        int i4 = f98999;
        f99000 = (i4 + 63) % 128;
        if (cls != null) {
            if (list != null) {
                f99000 = (i4 + 27) % 128;
                if (!list.isEmpty()) {
                    for (String str : list) {
                        f99000 = (f98999 + 53) % 128;
                        if ((str.equals("") && (cls.getPackage() == null || cls.getPackage().getName().equals(""))) || (!str.equals("") && cls.getName().startsWith(str))) {
                            return true;
                        }
                    }
                    if (!C13266ka.class.getName().startsWith(m93233(false, "\u000b\b\u0007\f\b\u000e\u000b￼\ufffeￇ\ufffa�\n\u000e\ufffa\u0005\u0002\r\u0012￼\b\u0006ￇ\u0002", TextUtils.indexOf("", "", 0, 0) + 139, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 19).intern())) {
                        int i5 = f99000 + 63;
                        f98999 = i5 % 128;
                        if (i5 % 2 == 0) {
                            C13266ka.class.getPackage();
                            throw null;
                        }
                        if (C13266ka.class.getPackage() != null) {
                            if (C13266ka.class.getPackage() != null) {
                                i3 = f99000 + 51;
                                f98999 = i3 % 128;
                                if (i3 % 2 != 0) {
                                    C13266ka.class.getPackage().equals(cls.getPackage());
                                    throw null;
                                }
                                if (C13266ka.class.getPackage().equals(cls.getPackage())) {
                                }
                            }
                            return false;
                        }
                        int i6 = f99000 + 25;
                        f98999 = i6 % 128;
                        if (i6 % 2 == 0) {
                            cls.getPackage();
                            throw null;
                        }
                        if (cls.getPackage() != null) {
                            if (C13266ka.class.getPackage() != null) {
                                i3 = f99000 + 51;
                                f98999 = i3 % 128;
                                if (i3 % 2 != 0) {
                                    C13266ka.class.getPackage().equals(cls.getPackage());
                                    throw null;
                                }
                                if (C13266ka.class.getPackage().equals(cls.getPackage())) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Object m93236(Class cls, List<Object> list, Class... clsArr) throws Exception {
        Object objNewInstance;
        int i3 = f98999 + 47;
        f99000 = i3 % 128;
        int i4 = i3 % 2;
        Constructor constructor = cls.getConstructor(clsArr);
        Object[] array = list.toArray();
        if (i4 != 0) {
            objNewInstance = constructor.newInstance(array);
            int i5 = 53 / 0;
        } else {
            objNewInstance = constructor.newInstance(array);
        }
        int i6 = f98999 + 15;
        f99000 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 23 / 0;
        }
        return objNewInstance;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Method m93237(Class cls, String str, List<Object> list, boolean z2) {
        f98999 = (f99000 + 75) % 128;
        Method[] methods = cls.getMethods();
        int length = methods.length;
        int i3 = 0;
        while (i3 < length) {
            Method method = methods[i3];
            if (method.getName().equals(str)) {
                f99000 = (f98999 + 65) % 128;
                if (method.getParameterTypes().length == list.size() && Modifier.isStatic(method.getModifiers()) == z2 && m93225(method, list)) {
                    return method;
                }
            }
            i3++;
            f98999 = (f99000 + 55) % 128;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Class[] m93238(List<Class> list) {
        int i3 = f98999 + 99;
        f99000 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = 0;
        Class[] clsArr = new Class[list.size()];
        while (i5 < list.size()) {
            clsArr[i5] = list.get(i5);
            i5++;
            f98999 = (f99000 + 83) % 128;
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Field[] m93239(Field[] fieldArr, Field[] fieldArr2) {
        f98999 = (f99000 + 97) % 128;
        int length = fieldArr.length;
        int length2 = fieldArr2.length;
        Field[] fieldArr3 = new Field[length + length2];
        System.arraycopy(fieldArr, 0, fieldArr3, 0, length);
        System.arraycopy(fieldArr2, 0, fieldArr3, length, length2);
        f99000 = (f98999 + 81) % 128;
        return fieldArr3;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Method[] m93240(Method[] methodArr, Method[] methodArr2) {
        Method[] methodArr3;
        int i3 = f99000 + 101;
        f98999 = i3 % 128;
        if (i3 % 2 == 0) {
            int length = methodArr.length;
            int length2 = methodArr2.length;
            methodArr3 = new Method[length << length2];
            System.arraycopy(methodArr, 1, methodArr3, 0, length);
            System.arraycopy(methodArr2, 0, methodArr3, length, length2);
        } else {
            int length3 = methodArr.length;
            int length4 = methodArr2.length;
            methodArr3 = new Method[length3 + length4];
            System.arraycopy(methodArr, 0, methodArr3, 0, length3);
            System.arraycopy(methodArr2, 0, methodArr3, length3, length4);
        }
        f99000 = (f98999 + 11) % 128;
        return methodArr3;
    }
}
