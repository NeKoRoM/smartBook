package com.applovin.impl;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* JADX INFO: renamed from: com.applovin.impl.ng */
/* JADX INFO: loaded from: classes12.dex */
public class C4758ng {

    /* JADX INFO: renamed from: a */
    private final View f56936a;

    /* JADX INFO: renamed from: b */
    private final FriendlyObstructionPurpose f56937b;

    /* JADX INFO: renamed from: c */
    private final String f56938c;

    public C4758ng(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f56936a = view;
        this.f56937b = friendlyObstructionPurpose;
        this.f56938c = str;
    }

    /* JADX INFO: renamed from: a */
    public String m50268a() {
        return this.f56938c;
    }

    /* JADX INFO: renamed from: b */
    public FriendlyObstructionPurpose m50269b() {
        return this.f56937b;
    }

    /* JADX INFO: renamed from: c */
    public View m50270c() {
        return this.f56936a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4758ng c4758ng = (C4758ng) obj;
        View view = this.f56936a;
        if (view == null ? c4758ng.f56936a != null : !view.equals(c4758ng.f56936a)) {
            return false;
        }
        if (this.f56937b != c4758ng.f56937b) {
            return false;
        }
        String str = this.f56938c;
        String str2 = c4758ng.f56938c;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        View view = this.f56936a;
        int iHashCode = (view != null ? view.hashCode() : 0) * 31;
        FriendlyObstructionPurpose friendlyObstructionPurpose = this.f56937b;
        int iHashCode2 = (iHashCode + (friendlyObstructionPurpose != null ? friendlyObstructionPurpose.hashCode() : 0)) * 31;
        String str = this.f56938c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
