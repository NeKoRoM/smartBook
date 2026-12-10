package com.google.firebase.remoteconfig.internal;

import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;

/* JADX INFO: loaded from: classes11.dex */
public class FirebaseRemoteConfigValueImpl implements FirebaseRemoteConfigValue {

    /* JADX INFO: renamed from: a */
    private final String f92012a;

    /* JADX INFO: renamed from: b */
    private final int f92013b;

    FirebaseRemoteConfigValueImpl(String str, int i3) {
        this.f92012a = str;
        this.f92013b = i3;
    }

    /* JADX INFO: renamed from: e */
    private String m86629e() {
        return mo86428c().trim();
    }

    /* JADX INFO: renamed from: g */
    private void m86630g() {
        if (this.f92012a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    /* JADX INFO: renamed from: a */
    public long mo86426a() {
        if (this.f92013b == 0) {
            return 0L;
        }
        String strM86629e = m86629e();
        try {
            return Long.valueOf(strM86629e).longValue();
        } catch (NumberFormatException e3) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM86629e, "long"), e3);
        }
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    /* JADX INFO: renamed from: b */
    public double mo86427b() {
        if (this.f92013b == 0) {
            return 0.0d;
        }
        String strM86629e = m86629e();
        try {
            return Double.valueOf(strM86629e).doubleValue();
        } catch (NumberFormatException e3) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM86629e, "double"), e3);
        }
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    /* JADX INFO: renamed from: c */
    public String mo86428c() {
        if (this.f92013b == 0) {
            return "";
        }
        m86630g();
        return this.f92012a;
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    /* JADX INFO: renamed from: d */
    public boolean mo86429d() {
        if (this.f92013b == 0) {
            return false;
        }
        String strM86629e = m86629e();
        if (ConfigGetParameterHandler.f91955f.matcher(strM86629e).matches()) {
            return true;
        }
        if (ConfigGetParameterHandler.f91956g.matcher(strM86629e).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM86629e, "boolean"));
    }

    @Override // com.google.firebase.remoteconfig.FirebaseRemoteConfigValue
    /* JADX INFO: renamed from: f */
    public int mo86430f() {
        return this.f92013b;
    }
}
