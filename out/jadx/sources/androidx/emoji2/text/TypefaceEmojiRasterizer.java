package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.AnyThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
@AnyThread
@RequiresApi
public class TypefaceEmojiRasterizer {

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f37416d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    private final int f37417a;

    /* JADX INFO: renamed from: b */
    private final MetadataRepo f37418b;

    /* JADX INFO: renamed from: c */
    private volatile int f37419c = 0;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface HasGlyph {
    }

    TypefaceEmojiRasterizer(MetadataRepo metadataRepo, int i3) {
        this.f37418b = metadataRepo;
        this.f37417a = i3;
    }

    /* JADX INFO: renamed from: g */
    private MetadataItem m30530g() {
        ThreadLocal threadLocal = f37416d;
        MetadataItem metadataItem = (MetadataItem) threadLocal.get();
        if (metadataItem == null) {
            metadataItem = new MetadataItem();
            threadLocal.set(metadataItem);
        }
        this.f37418b.m30510d().m30615k(metadataItem, this.f37417a);
        return metadataItem;
    }

    /* JADX INFO: renamed from: a */
    public void m30531a(Canvas canvas, float f3, float f4, Paint paint) {
        Typeface typefaceM30513g = this.f37418b.m30513g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM30513g);
        canvas.drawText(this.f37418b.m30509c(), this.f37417a * 2, 2, f3, f4, paint);
        paint.setTypeface(typeface);
    }

    /* JADX INFO: renamed from: b */
    public int m30532b(int i3) {
        return m30530g().m30604i(i3);
    }

    /* JADX INFO: renamed from: c */
    public int m30533c() {
        return m30530g().m30605j();
    }

    /* JADX INFO: renamed from: d */
    public int m30534d() {
        return this.f37419c & 3;
    }

    /* JADX INFO: renamed from: e */
    public int m30535e() {
        return m30530g().m30607l();
    }

    /* JADX INFO: renamed from: f */
    public int m30536f() {
        return m30530g().m30608m();
    }

    /* JADX INFO: renamed from: h */
    public short m30537h() {
        return m30530g().m30609n();
    }

    /* JADX INFO: renamed from: i */
    public int m30538i() {
        return m30530g().m30610o();
    }

    /* JADX INFO: renamed from: j */
    public boolean m30539j() {
        return m30530g().m30606k();
    }

    /* JADX INFO: renamed from: k */
    public boolean m30540k() {
        return (this.f37419c & 4) > 0;
    }

    /* JADX INFO: renamed from: l */
    public void m30541l(boolean z2) {
        int iM30534d = m30534d();
        if (z2) {
            this.f37419c = iM30534d | 4;
        } else {
            this.f37419c = iM30534d;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m30542m(boolean z2) {
        int i3 = this.f37419c & 4;
        this.f37419c = z2 ? i3 | 2 : i3 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(m30536f()));
        sb.append(", codepoints:");
        int iM30533c = m30533c();
        for (int i3 = 0; i3 < iM30533c; i3++) {
            sb.append(Integer.toHexString(m30532b(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
