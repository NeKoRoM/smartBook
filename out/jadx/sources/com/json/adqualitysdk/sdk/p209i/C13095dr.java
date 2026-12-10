package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dr */
/* JADX INFO: loaded from: classes3.dex */
public final class C13095dr extends AbstractC13103dz {

    /* JADX INFO: renamed from: ｋ */
    private static int f97958 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97959 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static long f97960 = 2121770131662100731L;

    /* JADX INFO: renamed from: ﻛ */
    private AbstractC13103dz[] f97961;

    public C13095dr(List<AbstractC13103dz> list, C13090dm c13090dm) {
        super(c13090dm);
        AbstractC13103dz[] abstractC13103dzArr = new AbstractC13103dz[list.size()];
        this.f97961 = abstractC13103dzArr;
        list.toArray(abstractC13103dzArr);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92510(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f97960);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f97959 = (f97958 + 13) % 128;
            return true;
        }
        if (obj == null) {
            return false;
        }
        int i3 = f97958 + 27;
        f97959 = i3 % 128;
        if (i3 % 2 == 0) {
            obj.getClass();
            throw null;
        }
        if (C13095dr.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f97961, ((C13095dr) obj).f97961);
    }

    public final int hashCode() {
        f97958 = (f97959 + 51) % 128;
        int iHashCode = Arrays.hashCode(this.f97961);
        int i3 = f97959 + 113;
        f97958 = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92510("\ud8a0", Color.rgb(0, 0, 0) + 16798529).intern());
        sb.append(AbstractC13103dz.m92549(this.f97961));
        sb.append(m92510("\ud8a6", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 44971).intern());
        String string = sb.toString();
        f97959 = (f97958 + 81) % 128;
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        ArrayList arrayList = new ArrayList();
        AbstractC13103dz[] abstractC13103dzArr = this.f97961;
        int length = abstractC13103dzArr.length;
        int i3 = 0;
        while (i3 < length) {
            arrayList.add(abstractC13103dzArr[i3].m92552(c13094dq, c13059ci).m92538());
            i3++;
            f97959 = (f97958 + 73) % 128;
        }
        C13098du c13098du = new C13098du(arrayList);
        int i4 = f97958 + 7;
        f97959 = i4 % 128;
        if (i4 % 2 != 0) {
            return c13098du;
        }
        throw null;
    }
}
