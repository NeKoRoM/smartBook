package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class ParserException extends IOException {

    /* JADX INFO: renamed from: b */
    public final boolean f39282b;

    /* JADX INFO: renamed from: c */
    public final int f39283c;

    protected ParserException(String str, Throwable th, boolean z2, int i3) {
        super(str, th);
        this.f39282b = z2;
        this.f39283c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static ParserException m32133a(String str, Throwable th) {
        return new ParserException(str, th, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static ParserException m32134b(String str, Throwable th) {
        return new ParserException(str, th, true, 0);
    }

    /* JADX INFO: renamed from: c */
    public static ParserException m32135c(String str, Throwable th) {
        return new ParserException(str, th, true, 4);
    }

    /* JADX INFO: renamed from: d */
    public static ParserException m32136d(String str) {
        return new ParserException(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f39282b + ", dataType=" + this.f39283c + "}";
    }
}
