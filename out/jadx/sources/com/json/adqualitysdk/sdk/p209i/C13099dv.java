package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dv */
/* JADX INFO: loaded from: classes5.dex */
public class C13099dv extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﱡ */
    private static int f97991 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f97992 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static char f97993 = 50287;

    /* JADX INFO: renamed from: ﻐ */
    private static char f97994 = 48901;

    /* JADX INFO: renamed from: ﻛ */
    private static char f97995 = 48610;

    /* JADX INFO: renamed from: ﾇ */
    private static char f97996 = 4290;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13103dz[] f97997;

    /* JADX INFO: renamed from: ﾒ */
    private String f97998;

    public C13099dv(String str, List<AbstractC13103dz> list, C13090dm c13090dm) {
        super(c13090dm);
        this.f97998 = C13096ds.m92512(str);
        AbstractC13103dz[] abstractC13103dzArr = new AbstractC13103dz[list.size()];
        this.f97997 = abstractC13103dzArr;
        list.toArray(abstractC13103dzArr);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92539(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f97996)) ^ ((c4 >>> 5) + f97993)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f97995) ^ ((c5 + i5) ^ ((c5 << 4) + f97994))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public boolean equals(Object obj) {
        int i3 = f97992;
        f97991 = (i3 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        if (this == obj) {
            f97991 = (i3 + 87) % 128;
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C13099dv c13099dv = (C13099dv) obj;
        if (!this.f97998.equals(c13099dv.f97998)) {
            return false;
        }
        boolean zEquals = Arrays.equals(this.f97997, c13099dv.f97997);
        int i4 = f97991 + 43;
        f97992 = i4 % 128;
        if (i4 % 2 != 0) {
            return zEquals;
        }
        throw null;
    }

    public int hashCode() {
        int iHashCode;
        int i3 = f97992;
        f97991 = (i3 + 67) % 128;
        String str = this.f97998;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            f97991 = (i3 + 85) % 128;
            iHashCode = 0;
        }
        return (iHashCode * 31) + Arrays.hashCode(this.f97997);
    }

    public String toString() {
        String strMo92542;
        int i3 = f97992 + 119;
        f97991 = i3 % 128;
        if (i3 % 2 != 0) {
            strMo92542 = mo92542(this.f97997);
            int i4 = 6 / 0;
        } else {
            strMo92542 = mo92542(this.f97997);
        }
        int i5 = f97992 + 3;
        f97991 = i5 % 128;
        if (i5 % 2 == 0) {
            return strMo92542;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    final List<Object> m92540(C13094dq c13094dq, C13059ci c13059ci) {
        ArrayList arrayList = new ArrayList();
        AbstractC13103dz[] abstractC13103dzArr = this.f97997;
        int length = abstractC13103dzArr.length;
        f97992 = (f97991 + 3) % 128;
        int i3 = 0;
        while (i3 < length) {
            arrayList.add(abstractC13103dzArr[i3].m92552(c13094dq, c13059ci).m92538());
            i3++;
            f97991 = (f97992 + 13) % 128;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻐ */
    final AbstractC13103dz[] m92541() {
        int i3 = (f97991 + 55) % 128;
        f97992 = i3;
        AbstractC13103dz[] abstractC13103dzArr = this.f97997;
        f97991 = (i3 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        return abstractC13103dzArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x008c, code lost:
    
        return new com.json.adqualitysdk.sdk.p209i.C13098du(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a0, code lost:
    
        return new com.json.adqualitysdk.sdk.p209i.C13098du(((com.json.adqualitysdk.sdk.p209i.C13093dp) r7.m92507(m92543())).m92502(r7, r8, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ae, code lost:
    
        if (r8.m92060().m92704(m92543()) != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c4, code lost:
    
        return r8.m92060().m92704(m92543()).m92502(r7, r8, r0).m92536(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c5, code lost:
    
        r2 = r8.m92053();
        r3 = m92543();
        r8.m92052();
        r1 = new com.json.adqualitysdk.sdk.p209i.C13098du(r2.mo92002(r8, r3, r0, r7));
        com.json.adqualitysdk.sdk.p209i.C13099dv.f97992 = (com.json.adqualitysdk.sdk.p209i.C13099dv.f97991 + 45) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e1, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002d, code lost:
    
        if (m92543().equals(m92539("鎑헅ի麤", 4 << ((android.os.Process.getThreadPriority(1) >>> 81) - 1)).intern()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004e, code lost:
    
        if (m92543().equals(m92539("鎑헅ի麤", ((android.os.Process.getThreadPriority(0) + 20) >> 6) + 3).intern()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
    
        r7 = new java.lang.StringBuilder();
        r7.append(m92539("흳ᜉ嘯\ude45", 3 - android.graphics.ImageFormat.getBitsPerPixel(0)).intern());
        r7.append(r8.m92050());
        r7 = r7.toString();
        r8 = new java.lang.StringBuilder();
        r8.append(r0.get(0));
        com.json.adqualitysdk.sdk.p209i.C13270l.m93301(r7, r8.toString());
     */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        List<Object> listM92540;
        int i3 = f97992 + 47;
        f97991 = i3 % 128;
        if (i3 % 2 != 0) {
            listM92540 = m92540(c13094dq, c13059ci);
        } else {
            listM92540 = m92540(c13094dq, c13059ci);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    String mo92542(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f97998);
        sb.append(m92539("꾨ທ", 1 - Drawable.resolveOpacity(0, 0)).intern());
        sb.append(AbstractC13103dz.m92549(objArr));
        sb.append(m92539("䲰\u19cc", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1).intern());
        String string = sb.toString();
        int i3 = f97991 + 89;
        f97992 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    final String m92543() {
        int i3 = f97991;
        String str = this.f97998;
        int i4 = i3 + 97;
        f97992 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
