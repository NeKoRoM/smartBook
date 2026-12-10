package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;

/* JADX INFO: loaded from: classes4.dex */
public class DataFormatDetector {

    /* JADX INFO: renamed from: a */
    protected final JsonFactory[] f69609a;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        JsonFactory[] jsonFactoryArr = this.f69609a;
        int length = jsonFactoryArr.length;
        if (length > 0) {
            sb.append(jsonFactoryArr[0].mo61894x());
            for (int i3 = 1; i3 < length; i3++) {
                sb.append(", ");
                sb.append(this.f69609a[i3].mo61894x());
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
