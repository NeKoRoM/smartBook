package com.dynatrace.android.callback;

/* JADX INFO: loaded from: classes8.dex */
abstract class WebReqStateParms {

    /* JADX INFO: renamed from: a */
    protected String f68983a;

    /* JADX INFO: renamed from: b */
    CbConstants.WrMethod f68984b;

    /* JADX INFO: renamed from: c */
    CbConstants.WrStates f68985c;

    /* JADX INFO: renamed from: a */
    abstract String mo61524a();

    /* JADX INFO: renamed from: b */
    protected String m61528b(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "NA";
    }

    /* JADX INFO: renamed from: c */
    abstract String mo61525c();

    public String toString() {
        return String.format("%s of %s.%s to %s", this.f68985c, mo61524a(), this.f68984b, mo61525c());
    }
}
