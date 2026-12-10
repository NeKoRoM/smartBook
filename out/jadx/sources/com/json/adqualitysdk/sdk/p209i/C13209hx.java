package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hx */
/* JADX INFO: loaded from: classes2.dex */
public final class C13209hx {

    /* JADX INFO: renamed from: ﾇ */
    private static int f98500 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98501 = 1;

    /* JADX INFO: renamed from: ｋ */
    private Map<C13206hu.b, C13201hp> f98502;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98499 = {'2', 'd', 'k', '`', 'X', 'f', 'g', 'd', 'k', ']', 'W', 'k', '3', 'j', 'r', 'q', 'i', 'B', 'D', 'k', 'G', 16, 'F', 'p', 'O', 'K', 172, 195, 193, 193, 154, 148, 183, 189, 197, 191, 188, 187, 148, 136, 169, 183, 184, 181, 188, 174, 168, 184, 185, 185, 147, 148, 189, 193, 191, 151, 153, 185, 187, 191, 29, '-', 22, '&', 'K', 'k', 'f', 'p', 'm', 'B'};

    /* JADX INFO: renamed from: ﻐ */
    private static int[] f98498 = {-2110087076, 756542501, -965953444, -675849688, 388778037, -1365059226, -981830626, -102113408, 2110041909, 1640043249, -1729248196, -2066657016, -1334004443, -1449061249, -605513858, -191970009, -2086620050, 940864720};

    public C13209hx() {
        m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
        this.f98502 = new HashMap();
    }

    /* JADX INFO: renamed from: ﻐ */
    private InterfaceC13204hs m92831(InterfaceC13204hs interfaceC13204hs, C13208hw c13208hw, int i3) {
        Object obj;
        Object objMo92760 = interfaceC13204hs.mo92760();
        if (!(!c13208hw.m92826().contains(objMo92760)) || c13208hw.m92823().contains(objMo92760)) {
            return null;
        }
        if (c13208hw.m92827().m92785(i3)) {
            int i4 = f98501 + 89;
            f98500 = i4 % 128;
            if (i4 % 2 != 0) {
                m92834(c13208hw.m92827().m92778(), interfaceC13204hs);
                throw null;
            }
            if (m92834(c13208hw.m92827().m92778(), interfaceC13204hs)) {
                f98500 = (f98501 + 7) % 128;
                if (c13208hw.m92830()) {
                    c13208hw.m92825(interfaceC13204hs);
                    c13208hw.m92828(objMo92760);
                    f98501 = (f98500 + 27) % 128;
                }
                return interfaceC13204hs;
            }
        }
        if (objMo92760 instanceof WeakReference) {
            WeakReference weakReference = (WeakReference) objMo92760;
            if (weakReference.get() != null) {
                f98500 = (f98501 + 43) % 128;
                if (c13208hw.m92827().m92776(i3)) {
                    f98501 = (f98500 + 71) % 128;
                    if (m92843(weakReference.get(), c13208hw.m92827().m92775())) {
                        int i5 = f98501 + 11;
                        f98500 = i5 % 128;
                        if (i5 % 2 != 0) {
                            obj = weakReference.get();
                        } else {
                            obj = weakReference.get();
                            i3++;
                        }
                        return m92832(obj, c13208hw, i3, interfaceC13204hs);
                    }
                }
            }
        }
        if (m92843(objMo92760, c13208hw.m92827().m92775())) {
            int i6 = f98500 + 19;
            f98501 = i6 % 128;
            return m92832(objMo92760, c13208hw, i6 % 2 == 0 ? i3 << 1 : i3 + 1, interfaceC13204hs);
        }
        if (c13208hw.m92827().m92779() && objMo92760 != null) {
            f98501 = (f98500 + 59) % 128;
            c13208hw.m92826().add(objMo92760);
        }
        List listM92836 = m92836(objMo92760, c13208hw.m92827(), i3);
        C13201hp c13201hpM92824 = c13208hw.m92824();
        if (listM92836 == null) {
            return null;
        }
        f98500 = (f98501 + InterfaceC13347c3.d.b.f99518i) % 128;
        Iterator it = listM92836.iterator();
        InterfaceC13204hs interfaceC13204hsM92831 = null;
        while (it.hasNext()) {
            InterfaceC13204hs interfaceC13204hsM92838 = m92838(objMo92760, it.next(), interfaceC13204hs);
            c13201hpM92824.m92750();
            interfaceC13204hsM92831 = m92831(interfaceC13204hsM92838, c13208hw, i3);
            if (interfaceC13204hsM92831 != null) {
                int i7 = f98501 + 19;
                f98500 = i7 % 128;
                if (i7 % 2 != 0) {
                    c13208hw.m92830();
                    throw null;
                }
                if (!c13208hw.m92830()) {
                    return interfaceC13204hsM92831;
                }
            }
            c13201hpM92824.m92751();
        }
        return interfaceC13204hsM92831;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:14:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0061, B:26:0x006b, B:31:0x0092, B:35:0x00a2, B:37:0x00b4, B:41:0x00bc, B:30:0x0082), top: B:50:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: all -> 0x0080, TRY_ENTER, TryCatch #0 {all -> 0x0080, blocks: (B:24:0x0061, B:26:0x006b, B:31:0x0092, B:35:0x00a2, B:37:0x00b4, B:41:0x00bc, B:30:0x0082), top: B:50:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if ((r11 instanceof android.app.Activity) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if ((r11 instanceof android.app.Activity) != false) goto L46;
     */
    /* JADX INFO: renamed from: ﻐ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> InterfaceC13204hs<T> m92832(Object obj, C13208hw<T> c13208hw, int i3, InterfaceC13204hs interfaceC13204hs) {
        int i4;
        int i5;
        Field[] fieldArrM92850;
        C13201hp c13201hpM92824;
        int length;
        int i6;
        InterfaceC13204hs<T> interfaceC13204hsM92831;
        int i7;
        if (i3 != c13208hw.m92827().m92784() && obj != null) {
            int i8 = f98500 + 69;
            f98501 = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 94 / 0;
                if (!c13208hw.m92826().contains(obj)) {
                    i4 = f98501 + 33;
                    i5 = i4 % 128;
                    f98500 = i5;
                    if (i4 % 2 == 0) {
                        throw null;
                    }
                    if (i3 > 0) {
                        i7 = i5 + 19;
                        f98501 = i7 % 128;
                        if (i7 % 2 == 0) {
                            int i10 = 27 / 0;
                        }
                    }
                    c13208hw.m92826().add(obj);
                    try {
                        if (c13208hw.m92827().m92781() != null) {
                            fieldArrM92850 = c13208hw.m92827().m92781().mo92754(obj);
                            f98500 = (f98501 + 41) % 128;
                        } else {
                            fieldArrM92850 = m92850(obj.getClass(), c13208hw.m92827().m92777(i3));
                        }
                        c13201hpM92824 = c13208hw.m92824();
                        length = fieldArrM92850.length;
                        i6 = 0;
                        while (i6 < length) {
                            f98501 = (f98500 + InterfaceC13347c3.d.b.f99513d) % 128;
                            Field field = fieldArrM92850[i6];
                            field.setAccessible(true);
                            c13201hpM92824.m92752(field);
                            interfaceC13204hsM92831 = m92831(m92846(field, obj, interfaceC13204hs), c13208hw, i3);
                            if (interfaceC13204hsM92831 != null && !c13208hw.m92830()) {
                                return interfaceC13204hsM92831;
                            }
                            c13201hpM92824.m92749(field);
                            i6++;
                            f98501 = (f98500 + 11) % 128;
                        }
                    } catch (Throwable th) {
                        C13270l.m93303(m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern(), m92849(new int[]{-189641054, -836168629, -708279083, -1566036752, -1148420446, -701732188, -866698901, -746166436, 1031564344, -11344981, -733189400, -480173360, 1188274891, 52502568}, 25 - View.resolveSizeAndState(0, 0, 0)).intern(), th);
                    }
                    return null;
                }
            } else if (!c13208hw.m92826().contains(obj)) {
                i4 = f98501 + 33;
                i5 = i4 % 128;
                f98500 = i5;
                if (i4 % 2 == 0) {
                    throw null;
                }
                if (i3 > 0) {
                    i7 = i5 + 19;
                    f98501 = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i11 = 27 / 0;
                    }
                }
                c13208hw.m92826().add(obj);
                if (c13208hw.m92827().m92781() != null) {
                    fieldArrM92850 = c13208hw.m92827().m92781().mo92754(obj);
                    f98500 = (f98501 + 41) % 128;
                } else {
                    fieldArrM92850 = m92850(obj.getClass(), c13208hw.m92827().m92777(i3));
                }
                c13201hpM92824 = c13208hw.m92824();
                length = fieldArrM92850.length;
                i6 = 0;
                while (i6 < length) {
                    f98501 = (f98500 + InterfaceC13347c3.d.b.f99513d) % 128;
                    Field field2 = fieldArrM92850[i6];
                    field2.setAccessible(true);
                    c13201hpM92824.m92752(field2);
                    interfaceC13204hsM92831 = m92831(m92846(field2, obj, interfaceC13204hs), c13208hw, i3);
                    if (interfaceC13204hsM92831 != null) {
                        return interfaceC13204hsM92831;
                    }
                    c13201hpM92824.m92749(field2);
                    i6++;
                    f98501 = (f98500 + 11) % 128;
                }
                return null;
            }
        }
        int i12 = f98501 + 29;
        f98500 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 24 / 0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static List m92833(Object obj, boolean z2, boolean z3) {
        if (obj instanceof Collection) {
            int i3 = f98501 + 37;
            f98500 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (z2) {
                return new ArrayList((Collection) obj);
            }
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        f98501 = (f98500 + 117) % 128;
        if (!z3) {
            return null;
        }
        Map map = (Map) obj;
        ArrayList arrayList = new ArrayList(map.values());
        arrayList.addAll(map.keySet());
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m92834(InterfaceC13207hv interfaceC13207hv, InterfaceC13204hs interfaceC13204hs) {
        int i3 = f98501 + InterfaceC13347c3.d.b.f99513d;
        f98500 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                return interfaceC13207hv.mo92272(interfaceC13204hs);
            }
            interfaceC13207hv.mo92272(interfaceC13204hs);
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static <T> T m92835(Class cls, Object obj, C13195hj c13195hj, T t2) {
        f98501 = (f98500 + 59) % 128;
        try {
            Field fieldM92744 = C13203hr.m92755().m92758().m92744(cls, c13195hj);
            if (fieldM92744 == null) {
                return t2;
            }
            f98500 = (f98501 + 87) % 128;
            T t3 = (T) fieldM92744.get(obj);
            f98501 = (f98500 + 5) % 128;
            return t3;
        } catch (Throwable unused) {
            String strIntern = m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m92849(new int[]{-189641054, -836168629, -708279083, -1566036752, -1148420446, -701732188, 1848431615, -1746798253}, 14 - TextUtils.getOffsetBefore("", 0)).intern());
            sb.append(c13195hj.m92675());
            sb.append(m92849(new int[]{-1588529074, 2068394321, -746924788, -828081985, -1194061464, -1457993524}, 11 - TextUtils.indexOf("", "", 0)).intern());
            sb.append(cls);
            sb.append(m92849(new int[]{154363441, -1265260813, -1104616471, 1561163544}, 6 - KeyEvent.keyCodeFromString("")).intern());
            C13270l.m93301(strIntern, sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static List m92836(Object obj, C13206hu c13206hu, int i3) {
        int i4 = f98501 + 77;
        f98500 = i4 % 128;
        if (i4 % 2 != 0) {
            m92833(obj, c13206hu.m92783(i3), c13206hu.m92780(i3));
            throw null;
        }
        List listM92833 = m92833(obj, c13206hu.m92783(i3), c13206hu.m92780(i3));
        int i5 = f98501 + 77;
        f98500 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return listM92833;
    }

    /* JADX INFO: renamed from: ｋ */
    private <T> InterfaceC13204hs<T> m92837(Object obj, C13201hp c13201hp) {
        f98500 = (f98501 + 91) % 128;
        try {
            InterfaceC13204hs<T> interfaceC13204hsM92841 = m92841(m92845(obj, c13201hp.m92753().get(0), (InterfaceC13204hs) null), c13201hp, 1);
            f98501 = (f98500 + 25) % 128;
            return interfaceC13204hsM92841;
        } catch (Exception e3) {
            C13270l.m93303(m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern(), m92848("\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000", false, new int[]{25, 35, 81, 0}).intern(), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static <T> InterfaceC13204hs<T> m92838(Object obj, Object obj2, InterfaceC13204hs interfaceC13204hs) {
        if (obj instanceof Collection) {
            C13205ht c13205ht = new C13205ht((Collection) obj, obj2, interfaceC13204hs);
            f98500 = (f98501 + 15) % 128;
            return c13205ht;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        C13205ht c13205ht2 = new C13205ht((Map) obj, obj2, interfaceC13204hs);
        int i3 = f98501 + 21;
        f98500 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13205ht2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private static List m92839(Object obj) {
        int i3 = f98501 + 49;
        f98500 = i3 % 128;
        List listM92833 = i3 % 2 != 0 ? m92833(obj, false, true) : m92833(obj, true, true);
        f98501 = (f98500 + 107) % 128;
        return listM92833;
    }

    /* JADX INFO: renamed from: ｋ */
    private static void m92840(InterfaceC13204hs interfaceC13204hs, Object obj, String str) {
        int i3 = f98500 + 1;
        f98501 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (interfaceC13204hs != null) {
            String strIntern = m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(obj);
            sb.append(m92848("\u0000\u0000", false, new int[]{60, 2, 0, 2}).intern());
            sb.append(str);
            sb.append(m92848("\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001", false, new int[]{62, 8, 0, 0}).intern());
            sb.append(interfaceC13204hs.mo92760());
            C13270l.m93292(strIntern, sb.toString());
            return;
        }
        String strIntern2 = m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj);
        sb2.append(m92848("\u0000\u0000", false, new int[]{60, 2, 0, 2}).intern());
        sb2.append(str);
        C13270l.m93292(strIntern2, sb2.toString());
        int i4 = f98500 + 21;
        f98501 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private <T> InterfaceC13204hs<T> m92841(InterfaceC13204hs interfaceC13204hs, C13201hp c13201hp, int i3) {
        if (i3 >= c13201hp.m92753().size()) {
            return interfaceC13204hs;
        }
        f98500 = (f98501 + 119) % 128;
        List<Field> list = c13201hp.m92753().get(i3);
        Object objMo92760 = interfaceC13204hs.mo92760();
        List listM92839 = m92839(objMo92760);
        if (listM92839 == null) {
            String strIntern = m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m92849(new int[]{129193958, 426307705, 1845651853, -574936750, 1428848250, 767117842, -2020483864, 1475206290, 105305979, 716133676, 838291064, -1201318556, 1846841860, -986959005, 1407432768, 932646882, -601452532, -1502991382, -2000371694, -375519844}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 36).intern());
            sb.append(objMo92760.getClass());
            C13270l.m93301(strIntern, sb.toString());
            int i4 = f98501 + 25;
            f98500 = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        }
        for (Object obj : listM92839) {
            f98500 = (f98501 + 53) % 128;
            try {
                InterfaceC13204hs interfaceC13204hsM92845 = m92845(obj, list, m92838(objMo92760, obj, interfaceC13204hs));
                if (interfaceC13204hsM92845 != null) {
                    int i5 = f98500 + 119;
                    f98501 = i5 % 128;
                    return i5 % 2 == 0 ? m92841(interfaceC13204hsM92845, c13201hp, i3 >>> 1) : m92841(interfaceC13204hsM92845, c13201hp, i3 + 1);
                }
            } catch (Exception unused) {
            }
        }
        f98500 = (f98501 + 19) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static List<Object> m92842(Class cls, Object obj, C13195hj c13195hj) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<Field> it = C13203hr.m92755().m92758().m92743(cls, c13195hj).iterator();
            f98500 = (f98501 + InterfaceC13347c3.d.b.f99518i) % 128;
            while (!(!it.hasNext())) {
                f98500 = (f98501 + 69) % 128;
                arrayList.add(it.next().get(obj));
            }
        } catch (Throwable unused) {
            String strIntern = m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m92849(new int[]{-189641054, -836168629, -708279083, -1566036752, -1148420446, -701732188, 1848431615, -1746798253}, (Process.myTid() >> 22) + 14).intern());
            sb.append(c13195hj.m92675());
            sb.append(m92849(new int[]{-1588529074, 2068394321, -746924788, -828081985, -1194061464, -1457993524}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 11).intern());
            sb.append(cls);
            sb.append(m92849(new int[]{154363441, -1265260813, -1104616471, 1561163544}, 6 - TextUtils.getCapsMode("", 0, 0)).intern());
            C13270l.m93301(strIntern, sb.toString());
        }
        f98500 = (f98501 + 21) % 128;
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13209hx.f98500 = (r1 + 113) % 128;
        r3 = com.json.adqualitysdk.sdk.p209i.C13266ka.m93235(r3.getClass(), r4);
        com.json.adqualitysdk.sdk.p209i.C13209hx.f98501 = (com.json.adqualitysdk.sdk.p209i.C13209hx.f98500 + com.json.InterfaceC13347c3.d.b.f99518i) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        return r3;
     */
    /* JADX INFO: renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m92843(Object obj, List<String> list) {
        int i3 = f98500 + 121;
        int i4 = i3 % 128;
        f98501 = i4;
        if (i3 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static Field[] m92844(Class cls) {
        ArrayList arrayList = new ArrayList();
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i3 = 0;
        while (i3 < length) {
            Field field = declaredFields[i3];
            if (field.getType().equals(String.class)) {
                f98501 = (f98500 + 49) % 128;
                arrayList.add(field);
            }
            i3++;
            f98501 = (f98500 + 71) % 128;
        }
        return (Field[]) arrayList.toArray(new Field[0]);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static <T> InterfaceC13204hs<T> m92845(Object obj, List<Field> list, InterfaceC13204hs interfaceC13204hs) throws IllegalAccessException {
        Object obj2;
        int i3 = f98501 + 101;
        f98500 = i3 % 128;
        if (i3 % 2 != 0) {
            list.iterator();
            throw null;
        }
        Iterator<Field> it = list.iterator();
        while (it.hasNext()) {
            int i4 = f98500 + 113;
            f98501 = i4 % 128;
            if (i4 % 2 == 0) {
                WeakReference.class.isAssignableFrom(it.next().getType());
                throw null;
            }
            Field next = it.next();
            if (WeakReference.class.isAssignableFrom(next.getType())) {
                obj2 = ((WeakReference) next.get(obj)).get();
            } else {
                obj2 = next.get(obj);
                f98500 = (f98501 + 5) % 128;
            }
            interfaceC13204hs = m92846(next, obj, interfaceC13204hs);
            obj = obj2;
        }
        f98500 = (f98501 + 31) % 128;
        return interfaceC13204hs;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static <T> InterfaceC13204hs<T> m92846(Field field, Object obj, InterfaceC13204hs interfaceC13204hs) {
        C13205ht c13205ht = new C13205ht(field, obj, interfaceC13204hs);
        f98500 = (f98501 + 29) % 128;
        return c13205ht;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[Catch: Exception -> 0x0061, PHI: r4
      0x0043: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v9 java.lang.String) binds: [B:16:0x0041, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:11:0x002d, B:17:0x0043, B:22:0x005e, B:15:0x003b), top: B:31:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0061 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ﾒ */
    private String m92847(Object obj, Class cls, String str) {
        String str2;
        int i3;
        while (cls != null && !cls.equals(Object.class)) {
            f98501 = (f98500 + 21) % 128;
            Field[] fieldArrM92844 = m92844(cls);
            int length = fieldArrM92844.length;
            for (int i4 = 0; i4 < length; i4++) {
                int i5 = f98501 + 57;
                f98500 = i5 % 128;
                if (i5 % 2 != 0) {
                    Field field = fieldArrM92844[i4];
                    field.setAccessible(true);
                    try {
                        str2 = (String) field.get(obj);
                        if (str2 == null) {
                            continue;
                        } else {
                            if (Pattern.compile(str).matcher(str2).matches()) {
                                i3 = f98501 + 47;
                                f98500 = i3 % 128;
                                if (i3 % 2 == 0) {
                                    return str2;
                                }
                                throw null;
                            }
                            continue;
                        }
                    } catch (Exception unused) {
                        continue;
                    }
                } else {
                    Field field2 = fieldArrM92844[i4];
                    field2.setAccessible(true);
                    str2 = (String) field2.get(obj);
                    if (str2 == null) {
                        continue;
                    } else {
                        if (Pattern.compile(str).matcher(str2).matches()) {
                            i3 = f98501 + 47;
                            f98500 = i3 % 128;
                            if (i3 % 2 == 0) {
                                return str2;
                            }
                            throw null;
                        }
                        continue;
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92848(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98499, i3, cArr, 0, i4);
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

    /* JADX INFO: renamed from: ﾒ */
    private static String m92849(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98498.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static Field[] m92850(Class cls, int i3) {
        f98500 = (f98501 + 113) % 128;
        Field[] declaredFields = cls.getDeclaredFields();
        int i4 = 0;
        while (cls != null && i4 != i3) {
            f98501 = (f98500 + 91) % 128;
            cls = cls.getSuperclass();
            if (cls != null) {
                declaredFields = C13266ka.m93239(declaredFields, cls.getDeclaredFields());
            }
            i4++;
            f98500 = (f98501 + 113) % 128;
        }
        return declaredFields;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m92851(Class cls, String str) {
        f98501 = (f98500 + 119) % 128;
        String strM92847 = m92847((Object) null, cls, str);
        f98501 = (f98500 + 35) % 128;
        return strM92847;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final List<InterfaceC13204hs> m92852(Object obj, C13206hu c13206hu) {
        C13208hw c13208hw = new C13208hw(c13206hu);
        c13208hw.m92829();
        m92832(obj, c13208hw, 0, null);
        ArrayList arrayList = new ArrayList(c13208hw.m92822());
        int i3 = f98501 + 61;
        f98500 = i3 % 128;
        if (i3 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final List<String> m92853(Object obj, List<String> list, int i3) {
        C13208hw c13208hw = new C13208hw(new C13206hu.d().m92810(true).m92814(true).m92818(-1).m92821(new InterfaceC13207hv() { // from class: com.ironsource.adqualitysdk.sdk.i.hx.1
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13207hv
            /* JADX INFO: renamed from: ｋ */
            public final boolean mo92272(InterfaceC13204hs interfaceC13204hs) {
                return interfaceC13204hs.mo92760() instanceof String;
            }
        }, list, i3));
        c13208hw.m92829();
        m92832(obj, c13208hw, 0, null);
        ArrayList arrayList = new ArrayList(c13208hw.m92823());
        int i4 = f98500 + 79;
        f98501 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0042 A[PHI: r3
      0x0042: PHI (r3v10 com.ironsource.adqualitysdk.sdk.i.hs<T>) = (r3v9 com.ironsource.adqualitysdk.sdk.i.hs<T>), (r3v19 com.ironsource.adqualitysdk.sdk.i.hs<T>) binds: [B:10:0x0040, B:7:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x004c  */
    /* JADX INFO: renamed from: ﾇ */
    public final <T> InterfaceC13204hs<T> m92854(Object obj, C13206hu c13206hu) {
        InterfaceC13204hs<T> interfaceC13204hsM92837;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C13206hu.b bVarM92782 = c13206hu.m92782(obj.getClass());
        C13201hp c13201hp = this.f98502.get(bVarM92782);
        if (c13201hp != null) {
            int i3 = f98500 + 35;
            f98501 = i3 % 128;
            if (i3 % 2 == 0) {
                interfaceC13204hsM92837 = m92837(obj, c13201hp);
                int i4 = 84 / 0;
                if (interfaceC13204hsM92837 != null) {
                    if (m92834(c13206hu.m92778(), interfaceC13204hsM92837)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(m92849(new int[]{-433182615, -1751739338, 1731106862, 491121628, -2040365900, -315372075, 1897793490, 1454436765, 291666984, -1484543948}, 19 - Drawable.resolveOpacity(0, 0)).intern());
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb.append(m92849(new int[]{-479702186, 1032791058}, 1 - ExpandableListView.getPackedPositionChild(0L)).intern());
                        m92840(interfaceC13204hsM92837, obj, sb.toString());
                        return interfaceC13204hsM92837;
                    }
                }
            } else {
                interfaceC13204hsM92837 = m92837(obj, c13201hp);
                if (interfaceC13204hsM92837 != null) {
                    if (m92834(c13206hu.m92778(), interfaceC13204hsM92837)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m92849(new int[]{-433182615, -1751739338, 1731106862, 491121628, -2040365900, -315372075, 1897793490, 1454436765, 291666984, -1484543948}, 19 - Drawable.resolveOpacity(0, 0)).intern());
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(m92849(new int[]{-479702186, 1032791058}, 1 - ExpandableListView.getPackedPositionChild(0L)).intern());
                        m92840(interfaceC13204hsM92837, obj, sb2.toString());
                        return interfaceC13204hsM92837;
                    }
                }
            }
            String strIntern = m92848("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 3}).intern();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(obj);
            sb3.append(m92849(new int[]{1727179648, 155535469, 349696016, 1260369073, 2085672263, -2146602560}, 10 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
            C13270l.m93301(strIntern, sb3.toString());
            this.f98502.remove(bVarM92782);
            f98500 = (f98501 + 59) % 128;
        }
        C13208hw<T> c13208hw = new C13208hw<>(c13206hu);
        InterfaceC13204hs<T> interfaceC13204hsM92832 = m92832(obj, c13208hw, 0, null);
        if (interfaceC13204hsM92832 == null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m92849(new int[]{-1512382272, 2093953165, -433182615, -1751739338, 111966144, -1604010183, -2000371694, -375519844}, ((Process.getThreadPriority(0) + 20) >> 6) + 13).intern());
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb4.append(m92848("\u0000\u0001\u0000\u0001", false, new int[]{21, 4, 0, 1}).intern());
            sb4.append(c13208hw.m92826().size());
            sb4.append(m92849(new int[]{-265349116, 1379569600, -1636967258, 1005184362, -1793150843, 1409297961, -955803560, 246000909}, 14 - Process.getGidForName("")).intern());
            m92840((InterfaceC13204hs) null, obj, sb4.toString());
            return null;
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(m92848("\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000", false, new int[]{12, 9, 0, 0}).intern());
        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb5.append(m92848("\u0000\u0001\u0000\u0001", false, new int[]{21, 4, 0, 1}).intern());
        sb5.append(c13208hw.m92826().size());
        sb5.append(m92849(new int[]{-265349116, 1379569600, -1636967258, 1005184362, -1793150843, 1409297961, -955803560, 246000909}, 16 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern());
        m92840(interfaceC13204hsM92832, obj, sb5.toString());
        this.f98502.put(bVarM92782, c13208hw.m92824());
        return interfaceC13204hsM92832;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final <T> InterfaceC13204hs<T> m92855(Object obj, InterfaceC13207hv interfaceC13207hv, InterfaceC13202hq interfaceC13202hq, List<String> list, int i3) {
        InterfaceC13204hs<T> interfaceC13204hsM92854 = m92854(obj, new C13206hu.d().m92817(true).m92815(interfaceC13207hv, interfaceC13202hq, list, i3));
        int i4 = f98500 + 59;
        f98501 = i4 % 128;
        if (i4 % 2 != 0) {
            return interfaceC13204hsM92854;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92856(Object obj, String str) {
        f98500 = (f98501 + 71) % 128;
        String strM92847 = m92847(obj, obj.getClass(), str);
        int i3 = f98501 + 67;
        f98500 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM92847;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92857(Object obj, JSONArray jSONArray) {
        int i3 = (f98501 + 9) % 128;
        f98500 = i3;
        if (jSONArray != null) {
            f98501 = (i3 + 33) % 128;
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                f98500 = (f98501 + 43) % 128;
                String strM92856 = m92856(obj, jSONArray.optString(i4));
                if (strM92856 != null) {
                    int i5 = f98501 + 85;
                    f98500 = i5 % 128;
                    if (i5 % 2 == 0) {
                        return strM92856;
                    }
                    throw null;
                }
            }
        }
        return null;
    }
}
