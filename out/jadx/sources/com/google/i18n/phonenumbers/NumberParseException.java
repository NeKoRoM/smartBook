package com.google.i18n.phonenumbers;

/* JADX INFO: loaded from: classes4.dex */
public class NumberParseException extends Exception {

    /* JADX INFO: renamed from: b */
    private ErrorType f93003b;

    /* JADX INFO: renamed from: c */
    private String f93004c;

    /* JADX INFO: loaded from: classes13.dex */
    public enum ErrorType {
        INVALID_COUNTRY_CODE,
        NOT_A_NUMBER,
        TOO_SHORT_AFTER_IDD,
        TOO_SHORT_NSN,
        TOO_LONG
    }

    public NumberParseException(ErrorType errorType, String str) {
        super(str);
        this.f93004c = str;
        this.f93003b = errorType;
    }

    /* JADX INFO: renamed from: a */
    public ErrorType m87491a() {
        return this.f93003b;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String strValueOf = String.valueOf(this.f93003b);
        String str = this.f93004c;
        StringBuilder sb = new StringBuilder(strValueOf.length() + 14 + String.valueOf(str).length());
        sb.append("Error type: ");
        sb.append(strValueOf);
        sb.append(". ");
        sb.append(str);
        return sb.toString();
    }
}
