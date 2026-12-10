package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class WebMessageCompat {

    /* JADX INFO: renamed from: a */
    private final WebMessagePortCompat[] f48318a;

    /* JADX INFO: renamed from: b */
    private final String f48319b;

    /* JADX INFO: renamed from: c */
    private final byte[] f48320c;

    /* JADX INFO: renamed from: d */
    private final int f48321d;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Type {
    }

    public WebMessageCompat(String str, WebMessagePortCompat[] webMessagePortCompatArr) {
        this.f48319b = str;
        this.f48320c = null;
        this.f48318a = webMessagePortCompatArr;
        this.f48321d = 0;
    }

    public WebMessageCompat(byte[] bArr, WebMessagePortCompat[] webMessagePortCompatArr) {
        Objects.requireNonNull(bArr);
        this.f48320c = bArr;
        this.f48319b = null;
        this.f48318a = webMessagePortCompatArr;
        this.f48321d = 1;
    }

    /* JADX INFO: renamed from: a */
    private void m41441a(int i3) {
        if (i3 == this.f48321d) {
            return;
        }
        throw new IllegalStateException("Wrong data accessor type detected. " + m41442f(this.f48321d) + " expected, but got " + m41442f(i3));
    }

    /* JADX INFO: renamed from: f */
    private String m41442f(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    /* JADX INFO: renamed from: b */
    public byte[] m41443b() {
        m41441a(1);
        Objects.requireNonNull(this.f48320c);
        return this.f48320c;
    }

    /* JADX INFO: renamed from: c */
    public String m41444c() {
        m41441a(0);
        return this.f48319b;
    }

    /* JADX INFO: renamed from: d */
    public WebMessagePortCompat[] m41445d() {
        return this.f48318a;
    }

    /* JADX INFO: renamed from: e */
    public int m41446e() {
        return this.f48321d;
    }
}
