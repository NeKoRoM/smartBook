package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class DocumentData {

    /* JADX INFO: renamed from: a */
    public String f51358a;

    /* JADX INFO: renamed from: b */
    public String f51359b;

    /* JADX INFO: renamed from: c */
    public float f51360c;

    /* JADX INFO: renamed from: d */
    public Justification f51361d;

    /* JADX INFO: renamed from: e */
    public int f51362e;

    /* JADX INFO: renamed from: f */
    public float f51363f;

    /* JADX INFO: renamed from: g */
    public float f51364g;

    /* JADX INFO: renamed from: h */
    public int f51365h;

    /* JADX INFO: renamed from: i */
    public int f51366i;

    /* JADX INFO: renamed from: j */
    public float f51367j;

    /* JADX INFO: renamed from: k */
    public boolean f51368k;

    /* JADX INFO: loaded from: classes3.dex */
    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData() {
    }

    public DocumentData(String str, String str2, float f3, Justification justification, int i3, float f4, float f5, int i4, int i5, float f6, boolean z2) {
        m43920a(str, str2, f3, justification, i3, f4, f5, i4, i5, f6, z2);
    }

    /* JADX INFO: renamed from: a */
    public void m43920a(String str, String str2, float f3, Justification justification, int i3, float f4, float f5, int i4, int i5, float f6, boolean z2) {
        this.f51358a = str;
        this.f51359b = str2;
        this.f51360c = f3;
        this.f51361d = justification;
        this.f51362e = i3;
        this.f51363f = f4;
        this.f51364g = f5;
        this.f51365h = i4;
        this.f51366i = i5;
        this.f51367j = f6;
        this.f51368k = z2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f51358a.hashCode() * 31) + this.f51359b.hashCode()) * 31) + this.f51360c)) * 31) + this.f51361d.ordinal()) * 31) + this.f51362e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f51363f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f51365h;
    }
}
