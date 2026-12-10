package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dw */
/* JADX INFO: loaded from: classes.dex */
public final class C13100dw extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻐ */
    private static int f97999 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98000 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static long f98001 = -2836569391585589330L;

    /* JADX INFO: renamed from: ﾇ */
    private Map<String, AbstractC13103dz> f98002;

    public C13100dw(Map<String, AbstractC13103dz> map, C13090dm c13090dm) {
        super(c13090dm);
        this.f98002 = new HashMap();
        for (String str : map.keySet()) {
            this.f98002.put(C13096ds.m92512(str), map.get(str));
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92544(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98001);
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
            return true;
        }
        if (obj != null && C13100dw.class == obj.getClass()) {
            Map<String, AbstractC13103dz> map = this.f98002;
            Map<String, AbstractC13103dz> map2 = ((C13100dw) obj).f98002;
            if (map != null) {
                return map.equals(map2);
            }
            if (map2 == null) {
                f98000 = (f97999 + 117) % 128;
                return true;
            }
            int i3 = f97999 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
            f98000 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 30 / 0;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = f98000 + 93;
        f97999 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Map<String, AbstractC13103dz> map = this.f98002;
        if (map == null) {
            return 0;
        }
        int iHashCode = map.hashCode();
        f97999 = (f98000 + 55) % 128;
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92544("蟕", 22669 - View.combineMeasuredStates(0, 0)).intern());
        f98000 = (f97999 + 43) % 128;
        boolean z2 = true;
        for (String str : this.f98002.keySet()) {
            if (!z2) {
                int i3 = f97999 + 125;
                f98000 = i3 % 128;
                sb.append(m92544("螂㥷", i3 % 2 == 0 ? 48890 << TextUtils.lastIndexOf("", '~', 0) : TextUtils.lastIndexOf("", '0', 0) + 48890).intern());
                f97999 = (f98000 + 31) % 128;
            }
            sb.append(m92544("螌", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35963).intern());
            sb.append(str);
            sb.append(m92544("螌̅躂ਯ", 33931 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern());
            sb.append(this.f98002.get(str));
            z2 = false;
        }
        sb.append(m92544("蟓", AndroidCharacter.getMirror('0') + 57791).intern());
        return sb.toString();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        JSONObject jSONObject = new JSONObject();
        Iterator<String> it = this.f98002.keySet().iterator();
        int i3 = f97999 + 97;
        while (true) {
            f98000 = i3 % 128;
            while (!(!it.hasNext())) {
                String next = it.next();
                try {
                    jSONObject.put(next, this.f98002.get(next).m92552(c13094dq, c13059ci).m92538());
                    i3 = f97999 + 59;
                } catch (JSONException e3) {
                    String strM92050 = c13059ci.m92050();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92544("蟫\ud943㫢鰜ﶠ底끧ᆒ猢푍㗱霕\ue8bd䦝ꭶಌ渱콏₠舕\ue3a3䓉꙱ނ奦", 24224 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
                    sb.append(m92550());
                    C13066cp.m92184(strM92050, sb.toString(), e3);
                }
            }
            return new C13098du(jSONObject);
        }
    }
}
