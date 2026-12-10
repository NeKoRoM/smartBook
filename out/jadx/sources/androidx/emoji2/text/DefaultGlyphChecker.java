package androidx.emoji2.text;

import android.os.Build;
import android.text.TextPaint;
import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.PaintCompat;

/* JADX INFO: loaded from: classes11.dex */
@AnyThread
@RestrictTo
class DefaultGlyphChecker implements EmojiCompat.GlyphChecker {

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f37318b = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    private final TextPaint f37319a;

    DefaultGlyphChecker() {
        TextPaint textPaint = new TextPaint();
        this.f37319a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* JADX INFO: renamed from: b */
    private static StringBuilder m30412b() {
        ThreadLocal threadLocal = f37318b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.EmojiCompat.GlyphChecker
    /* JADX INFO: renamed from: a */
    public boolean mo30413a(CharSequence charSequence, int i3, int i4, int i5) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23 && i5 > i6) {
            return false;
        }
        StringBuilder sbM30412b = m30412b();
        sbM30412b.setLength(0);
        while (i3 < i4) {
            sbM30412b.append(charSequence.charAt(i3));
            i3++;
        }
        return PaintCompat.m27096a(this.f37319a, sbM30412b.toString());
    }
}
