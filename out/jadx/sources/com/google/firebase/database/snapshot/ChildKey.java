package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class ChildKey implements Comparable<ChildKey> {

    /* JADX INFO: renamed from: c */
    private static final ChildKey f90805c = new ChildKey("[MIN_NAME]");

    /* JADX INFO: renamed from: d */
    private static final ChildKey f90806d = new ChildKey("[MAX_KEY]");

    /* JADX INFO: renamed from: f */
    private static final ChildKey f90807f = new ChildKey(".priority");

    /* JADX INFO: renamed from: g */
    private static final ChildKey f90808g = new ChildKey(".info");

    /* JADX INFO: renamed from: b */
    private final String f90809b;

    /* JADX INFO: loaded from: classes11.dex */
    private static class IntegerChildKey extends ChildKey {

        /* JADX INFO: renamed from: h */
        private final int f90810h;

        IntegerChildKey(String str, int i3) {
            super(str);
            this.f90810h = i3;
        }

        @Override // com.google.firebase.database.snapshot.ChildKey, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(ChildKey childKey) {
            return super.compareTo(childKey);
        }

        @Override // com.google.firebase.database.snapshot.ChildKey
        /* JADX INFO: renamed from: i */
        protected int mo84781i() {
            return this.f90810h;
        }

        @Override // com.google.firebase.database.snapshot.ChildKey
        /* JADX INFO: renamed from: j */
        protected boolean mo84782j() {
            return true;
        }

        @Override // com.google.firebase.database.snapshot.ChildKey
        public String toString() {
            return "IntegerChildName(\"" + ((ChildKey) this).f90809b + "\")";
        }
    }

    private ChildKey(String str) {
        this.f90809b = str;
    }

    /* JADX INFO: renamed from: d */
    public static ChildKey m84775d(String str) {
        Integer numM84592k = Utilities.m84592k(str);
        if (numM84592k != null) {
            return new IntegerChildKey(str, numM84592k.intValue());
        }
        if (str.equals(".priority")) {
            return f90807f;
        }
        Utilities.m84587f(!str.contains(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH));
        return new ChildKey(str);
    }

    /* JADX INFO: renamed from: e */
    public static ChildKey m84776e() {
        return f90806d;
    }

    /* JADX INFO: renamed from: g */
    public static ChildKey m84777g() {
        return f90805c;
    }

    /* JADX INFO: renamed from: h */
    public static ChildKey m84778h() {
        return f90807f;
    }

    /* JADX INFO: renamed from: b */
    public String m84779b() {
        return this.f90809b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(ChildKey childKey) {
        if (this == childKey) {
            return 0;
        }
        if (this.f90809b.equals("[MIN_NAME]") || childKey.f90809b.equals("[MAX_KEY]")) {
            return -1;
        }
        if (childKey.f90809b.equals("[MIN_NAME]") || this.f90809b.equals("[MAX_KEY]")) {
            return 1;
        }
        if (!mo84782j()) {
            if (childKey.mo84782j()) {
                return 1;
            }
            return this.f90809b.compareTo(childKey.f90809b);
        }
        if (!childKey.mo84782j()) {
            return -1;
        }
        int iM84582a = Utilities.m84582a(mo84781i(), childKey.mo84781i());
        return iM84582a == 0 ? Utilities.m84582a(this.f90809b.length(), childKey.f90809b.length()) : iM84582a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ChildKey)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f90809b.equals(((ChildKey) obj).f90809b);
    }

    public int hashCode() {
        return this.f90809b.hashCode();
    }

    /* JADX INFO: renamed from: i */
    protected int mo84781i() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    protected boolean mo84782j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m84783k() {
        return equals(f90807f);
    }

    public String toString() {
        return "ChildKey(\"" + this.f90809b + "\")";
    }
}
