package io.appmetrica.analytics.identifiers.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C23310c {

    /* JADX INFO: renamed from: a */
    public final IdentifierStatus f162911a;

    /* JADX INFO: renamed from: b */
    public final C23308a f162912b;

    /* JADX INFO: renamed from: c */
    public final String f162913c;

    public C23310c(IdentifierStatus identifierStatus, C23308a c23308a, String str) {
        this.f162911a = identifierStatus;
        this.f162912b = c23308a;
        this.f162913c = str;
    }

    public /* synthetic */ C23310c(IdentifierStatus identifierStatus, C23308a c23308a, String str, int i3) {
        this(identifierStatus, (i3 & 2) != 0 ? null : c23308a, (i3 & 4) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23310c)) {
            return false;
        }
        C23310c c23310c = (C23310c) obj;
        return this.f162911a == c23310c.f162911a && Intrinsics.m151739e(this.f162912b, c23310c.f162912b) && Intrinsics.m151739e(this.f162913c, c23310c.f162913c);
    }

    public final int hashCode() {
        int iHashCode = this.f162911a.hashCode() * 31;
        C23308a c23308a = this.f162912b;
        int iHashCode2 = (iHashCode + (c23308a == null ? 0 : c23308a.hashCode())) * 31;
        String str = this.f162913c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AdvIdResult(status=" + this.f162911a + ", advIdInfo=" + this.f162912b + ", errorExplanation=" + this.f162913c + ')';
    }
}
