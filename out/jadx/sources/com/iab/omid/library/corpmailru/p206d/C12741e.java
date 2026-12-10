package com.iab.omid.library.corpmailru.p206d;

import android.text.TextUtils;
import com.iab.omid.library.corpmailru.Omid;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.adsession.CreativeType;
import com.iab.omid.library.corpmailru.adsession.ImpressionType;
import com.iab.omid.library.corpmailru.adsession.Owner;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.d.e */
/* JADX INFO: loaded from: classes13.dex */
public class C12741e {
    /* JADX INFO: renamed from: a */
    public static void m89793a() {
        if (!Omid.isActive()) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89794a(Owner owner, CreativeType creativeType, ImpressionType impressionType) {
        if (owner == Owner.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (creativeType == CreativeType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (impressionType == ImpressionType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89795a(C12724a c12724a) {
        if (c12724a.m89700f()) {
            throw new IllegalStateException("AdSession is started");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89796a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89797a(String str, int i3, String str2) {
        if (str.length() > i3) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89798a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m89799b(C12724a c12724a) {
        if (c12724a.m89701g()) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m89800c(C12724a c12724a) {
        m89805h(c12724a);
        m89799b(c12724a);
    }

    /* JADX INFO: renamed from: d */
    public static void m89801d(C12724a c12724a) {
        if (c12724a.getAdSessionStatePublisher().m89827c() != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m89802e(C12724a c12724a) {
        if (c12724a.getAdSessionStatePublisher().m89828d() != null) {
            throw new IllegalStateException("MediaEvents already exists for AdSession");
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m89803f(C12724a c12724a) {
        if (!c12724a.m89702h()) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m89804g(C12724a c12724a) {
        if (!c12724a.m89703i()) {
            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m89805h(C12724a c12724a) {
        if (!c12724a.m89700f()) {
            throw new IllegalStateException("AdSession is not started");
        }
    }
}
