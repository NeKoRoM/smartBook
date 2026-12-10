package org.jose4j.jwt.consumer;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class InvalidJwtException extends Exception {

    /* JADX INFO: renamed from: b */
    private List f186447b;

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        if (!this.f186447b.isEmpty()) {
            sb.append(" Additional details: ");
            sb.append(this.f186447b);
        }
        return sb.toString();
    }
}
