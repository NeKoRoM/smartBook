package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes.dex */
public class JsonProcessingException extends JacksonException {

    /* JADX INFO: renamed from: b */
    protected JsonLocation f69461b;

    protected JsonProcessingException(String str) {
        super(str);
    }

    protected JsonProcessingException(String str, JsonLocation jsonLocation) {
        this(str, jsonLocation, null);
    }

    protected JsonProcessingException(String str, JsonLocation jsonLocation, Throwable th) {
        super(str, th);
        this.f69461b = jsonLocation;
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: a */
    public JsonLocation mo61867a() {
        return this.f69461b;
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: b */
    public String mo61868b() {
        return super.getMessage();
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: c */
    public Object mo61869c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    protected String mo62055d() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        JsonLocation jsonLocationMo61867a = mo61867a();
        String strMo62055d = mo62055d();
        if (jsonLocationMo61867a == null && strMo62055d == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(100);
        sb.append(message);
        if (strMo62055d != null) {
            sb.append(strMo62055d);
        }
        if (jsonLocationMo61867a != null) {
            sb.append('\n');
            sb.append(" at ");
            sb.append(jsonLocationMo61867a.toString());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
