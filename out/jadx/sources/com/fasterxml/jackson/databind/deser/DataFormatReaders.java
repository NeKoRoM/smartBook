package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.format.InputAccessor;
import com.fasterxml.jackson.core.format.MatchStrength;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectReader;

/* JADX INFO: loaded from: classes2.dex */
public class DataFormatReaders {

    /* JADX INFO: renamed from: a */
    protected final ObjectReader[] f70442a;

    /* JADX INFO: renamed from: b */
    protected final MatchStrength f70443b;

    /* JADX INFO: renamed from: c */
    protected final MatchStrength f70444c;

    /* JADX INFO: renamed from: d */
    protected final int f70445d;

    protected static class AccessorForReader extends InputAccessor.Std {
    }

    public static class Match {
    }

    private DataFormatReaders(ObjectReader[] objectReaderArr, MatchStrength matchStrength, MatchStrength matchStrength2, int i3) {
        this.f70442a = objectReaderArr;
        this.f70443b = matchStrength;
        this.f70444c = matchStrength2;
        this.f70445d = i3;
    }

    /* JADX INFO: renamed from: a */
    public DataFormatReaders m63780a(JavaType javaType) {
        int length = this.f70442a.length;
        ObjectReader[] objectReaderArr = new ObjectReader[length];
        for (int i3 = 0; i3 < length; i3++) {
            objectReaderArr[i3] = this.f70442a[i3].m63294v(javaType);
        }
        return new DataFormatReaders(objectReaderArr, this.f70443b, this.f70444c, this.f70445d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        ObjectReader[] objectReaderArr = this.f70442a;
        int length = objectReaderArr.length;
        if (length > 0) {
            sb.append(objectReaderArr[0].m63296x().mo61894x());
            for (int i3 = 1; i3 < length; i3++) {
                sb.append(", ");
                sb.append(this.f70442a[i3].m63296x().mo61894x());
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
