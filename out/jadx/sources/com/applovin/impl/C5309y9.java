package com.applovin.impl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.y9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C5309y9 {

    /* JADX INFO: renamed from: c */
    private static final Pattern f60638c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f60639a = -1;

    /* JADX INFO: renamed from: b */
    public int f60640b = -1;

    /* JADX INFO: renamed from: a */
    private boolean m54125a(String str) {
        Matcher matcher = f60638c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i3 = Integer.parseInt((String) AbstractC5288xp.m53932a((Object) matcher.group(1)), 16);
            int i4 = Integer.parseInt((String) AbstractC5288xp.m53932a((Object) matcher.group(2)), 16);
            if (i3 <= 0 && i4 <= 0) {
                return false;
            }
            this.f60639a = i3;
            this.f60640b = i4;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m54126a() {
        return (this.f60639a == -1 || this.f60640b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m54127a(int i3) {
        int i4 = i3 >> 12;
        int i5 = i3 & 4095;
        if (i4 <= 0 && i5 <= 0) {
            return false;
        }
        this.f60639a = i4;
        this.f60640b = i5;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m54128a(C4175af c4175af) {
        for (int i3 = 0; i3 < c4175af.m46061c(); i3++) {
            C4175af.b bVarM46058a = c4175af.m46058a(i3);
            if (bVarM46058a instanceof C5155u3) {
                C5155u3 c5155u3 = (C5155u3) bVarM46058a;
                if ("iTunSMPB".equals(c5155u3.f59388c) && m54125a(c5155u3.f59389d)) {
                    return true;
                }
            } else if (bVarM46058a instanceof C4907rb) {
                C4907rb c4907rb = (C4907rb) bVarM46058a;
                if ("com.apple.iTunes".equals(c4907rb.f57780b) && "iTunSMPB".equals(c4907rb.f57781c) && m54125a(c4907rb.f57782d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
