package com.p346my.tracker.personalize;

/* JADX INFO: loaded from: classes3.dex */
public final class PersonalizeResponse<T> {
    public final String error;
    public final String rawData;
    public final T result;

    PersonalizeResponse(T t2, String str, String str2) {
        this.result = t2;
        this.error = str;
        this.rawData = str2;
    }
}
