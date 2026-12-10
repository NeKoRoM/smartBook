package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class ProgramInformation {

    /* JADX INFO: renamed from: a */
    public final String f77717a;

    /* JADX INFO: renamed from: b */
    public final String f77718b;

    /* JADX INFO: renamed from: c */
    public final String f77719c;

    /* JADX INFO: renamed from: d */
    public final String f77720d;

    /* JADX INFO: renamed from: e */
    public final String f77721e;

    public ProgramInformation(String str, String str2, String str3, String str4, String str5) {
        this.f77717a = str;
        this.f77718b = str2;
        this.f77719c = str3;
        this.f77720d = str4;
        this.f77721e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramInformation)) {
            return false;
        }
        ProgramInformation programInformation = (ProgramInformation) obj;
        return Util.m74015c(this.f77717a, programInformation.f77717a) && Util.m74015c(this.f77718b, programInformation.f77718b) && Util.m74015c(this.f77719c, programInformation.f77719c) && Util.m74015c(this.f77720d, programInformation.f77720d) && Util.m74015c(this.f77721e, programInformation.f77721e);
    }

    public int hashCode() {
        String str = this.f77717a;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f77718b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f77719c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f77720d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f77721e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
