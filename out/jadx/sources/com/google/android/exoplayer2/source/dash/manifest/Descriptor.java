package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class Descriptor {

    /* JADX INFO: renamed from: a */
    public final String f77704a;

    /* JADX INFO: renamed from: b */
    public final String f77705b;

    /* JADX INFO: renamed from: c */
    public final String f77706c;

    public Descriptor(String str, String str2, String str3) {
        this.f77704a = str;
        this.f77705b = str2;
        this.f77706c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Descriptor.class != obj.getClass()) {
            return false;
        }
        Descriptor descriptor = (Descriptor) obj;
        return Util.m74015c(this.f77704a, descriptor.f77704a) && Util.m74015c(this.f77705b, descriptor.f77705b) && Util.m74015c(this.f77706c, descriptor.f77706c);
    }

    public int hashCode() {
        int iHashCode = this.f77704a.hashCode() * 31;
        String str = this.f77705b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f77706c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
