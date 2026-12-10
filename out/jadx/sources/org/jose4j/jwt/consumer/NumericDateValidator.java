package org.jose4j.jwt.consumer;

/* JADX INFO: loaded from: classes3.dex */
public class NumericDateValidator implements ErrorCodeValidator {

    /* JADX INFO: renamed from: a */
    private static final ErrorCodeValidator.Error f186449a = new ErrorCodeValidator.Error(2, "No Expiration Time (exp) claim present.");

    /* JADX INFO: renamed from: b */
    private static final ErrorCodeValidator.Error f186450b = new ErrorCodeValidator.Error(3, "No Issued At (iat) claim present.");

    /* JADX INFO: renamed from: c */
    private static final ErrorCodeValidator.Error f186451c = new ErrorCodeValidator.Error(4, "No Not Before (nbf) claim present.");
}
