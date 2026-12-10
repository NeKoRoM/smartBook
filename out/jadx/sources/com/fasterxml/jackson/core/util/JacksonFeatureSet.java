package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.util.JacksonFeature;

/* JADX INFO: loaded from: classes9.dex */
public final class JacksonFeatureSet<F extends JacksonFeature> {

    /* JADX INFO: renamed from: a */
    protected int f69944a;

    protected JacksonFeatureSet(int i3) {
        this.f69944a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static JacksonFeatureSet m62806a(JacksonFeature[] jacksonFeatureArr) {
        if (jacksonFeatureArr.length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", jacksonFeatureArr[0].getClass().getName(), Integer.valueOf(jacksonFeatureArr.length)));
        }
        int iMo61898a = 0;
        for (JacksonFeature jacksonFeature : jacksonFeatureArr) {
            if (jacksonFeature.mo61899b()) {
                iMo61898a |= jacksonFeature.mo61898a();
            }
        }
        return new JacksonFeatureSet(iMo61898a);
    }

    /* JADX INFO: renamed from: b */
    public boolean m62807b(JacksonFeature jacksonFeature) {
        return (jacksonFeature.mo61898a() & this.f69944a) != 0;
    }

    /* JADX INFO: renamed from: c */
    public JacksonFeatureSet m62808c(JacksonFeature jacksonFeature) {
        int iMo61898a = jacksonFeature.mo61898a() | this.f69944a;
        return iMo61898a == this.f69944a ? this : new JacksonFeatureSet(iMo61898a);
    }
}
