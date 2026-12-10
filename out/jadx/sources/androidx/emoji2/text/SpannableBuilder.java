package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public final class SpannableBuilder extends SpannableStringBuilder {

    /* JADX INFO: renamed from: b */
    private final Class f37412b;

    /* JADX INFO: renamed from: c */
    private final List f37413c;

    /* JADX INFO: loaded from: classes.dex */
    private static class WatcherWrapper implements TextWatcher, SpanWatcher {

        /* JADX INFO: renamed from: b */
        final Object f37414b;

        /* JADX INFO: renamed from: c */
        private final AtomicInteger f37415c = new AtomicInteger(0);

        WatcherWrapper(Object obj) {
            this.f37414b = obj;
        }

        /* JADX INFO: renamed from: d */
        private boolean m30527d(Object obj) {
            return obj instanceof EmojiSpan;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f37414b).afterTextChanged(editable);
        }

        /* JADX INFO: renamed from: b */
        final void m30528b() {
            this.f37415c.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            ((TextWatcher) this.f37414b).beforeTextChanged(charSequence, i3, i4, i5);
        }

        /* JADX INFO: renamed from: e */
        final void m30529e() {
            this.f37415c.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i3, int i4) {
            if (this.f37415c.get() <= 0 || !m30527d(obj)) {
                ((SpanWatcher) this.f37414b).onSpanAdded(spannable, obj, i3, i4);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001e A[PHI: r11
          0x001e: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0013, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i3, int i4, int i5, int i6) {
            int i7;
            int i8;
            if (this.f37415c.get() <= 0 || !m30527d(obj)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    i7 = i3;
                    i8 = i5;
                } else {
                    if (i3 > i4) {
                        i3 = 0;
                    }
                    if (i5 > i6) {
                        i7 = i3;
                        i8 = 0;
                    } else {
                        i7 = i3;
                        i8 = i5;
                    }
                }
                ((SpanWatcher) this.f37414b).onSpanChanged(spannable, obj, i7, i4, i8, i6);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i3, int i4) {
            if (this.f37415c.get() <= 0 || !m30527d(obj)) {
                ((SpanWatcher) this.f37414b).onSpanRemoved(spannable, obj, i3, i4);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            ((TextWatcher) this.f37414b).onTextChanged(charSequence, i3, i4, i5);
        }
    }

    SpannableBuilder(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f37413c = new ArrayList();
        Preconditions.m27671i(cls, "watcherClass cannot be null");
        this.f37412b = cls;
    }

    SpannableBuilder(Class cls, CharSequence charSequence, int i3, int i4) {
        super(charSequence, i3, i4);
        this.f37413c = new ArrayList();
        Preconditions.m27671i(cls, "watcherClass cannot be null");
        this.f37412b = cls;
    }

    /* JADX INFO: renamed from: b */
    private void m30518b() {
        for (int i3 = 0; i3 < this.f37413c.size(); i3++) {
            ((WatcherWrapper) this.f37413c.get(i3)).m30528b();
        }
    }

    /* JADX INFO: renamed from: c */
    public static SpannableBuilder m30519c(Class cls, CharSequence charSequence) {
        return new SpannableBuilder(cls, charSequence);
    }

    /* JADX INFO: renamed from: e */
    private void m30520e() {
        for (int i3 = 0; i3 < this.f37413c.size(); i3++) {
            ((WatcherWrapper) this.f37413c.get(i3)).onTextChanged(this, 0, length(), length());
        }
    }

    /* JADX INFO: renamed from: f */
    private WatcherWrapper m30521f(Object obj) {
        for (int i3 = 0; i3 < this.f37413c.size(); i3++) {
            WatcherWrapper watcherWrapper = (WatcherWrapper) this.f37413c.get(i3);
            if (watcherWrapper.f37414b == obj) {
                return watcherWrapper;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private boolean m30522g(Class cls) {
        return this.f37412b == cls;
    }

    /* JADX INFO: renamed from: h */
    private boolean m30523h(Object obj) {
        return obj != null && m30522g(obj.getClass());
    }

    /* JADX INFO: renamed from: i */
    private void m30524i() {
        for (int i3 = 0; i3 < this.f37413c.size(); i3++) {
            ((WatcherWrapper) this.f37413c.get(i3)).m30529e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m30525a() {
        m30518b();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c3) {
        super.append(c3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence, int i3, int i4) {
        super.append(charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i3) {
        super.append(charSequence, obj, i3);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m30526d() {
        m30524i();
        m30520e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder delete(int i3, int i4) {
        super.delete(i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        WatcherWrapper watcherWrapperM30521f;
        if (m30523h(obj) && (watcherWrapperM30521f = m30521f(obj)) != null) {
            obj = watcherWrapperM30521f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        WatcherWrapper watcherWrapperM30521f;
        if (m30523h(obj) && (watcherWrapperM30521f = m30521f(obj)) != null) {
            obj = watcherWrapperM30521f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        WatcherWrapper watcherWrapperM30521f;
        if (m30523h(obj) && (watcherWrapperM30521f = m30521f(obj)) != null) {
            obj = watcherWrapperM30521f;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public Object[] getSpans(int i3, int i4, Class cls) {
        if (!m30522g(cls)) {
            return super.getSpans(i3, i4, cls);
        }
        WatcherWrapper[] watcherWrapperArr = (WatcherWrapper[]) super.getSpans(i3, i4, WatcherWrapper.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, watcherWrapperArr.length);
        for (int i5 = 0; i5 < watcherWrapperArr.length; i5++) {
            objArr[i5] = watcherWrapperArr[i5].f37414b;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i3, CharSequence charSequence) {
        super.insert(i3, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i3, CharSequence charSequence, int i4, int i5) {
        super.insert(i3, charSequence, i4, i5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i3, int i4, Class cls) {
        if (cls == null || m30522g(cls)) {
            cls = WatcherWrapper.class;
        }
        return super.nextSpanTransition(i3, i4, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        WatcherWrapper watcherWrapperM30521f;
        if (m30523h(obj)) {
            watcherWrapperM30521f = m30521f(obj);
            if (watcherWrapperM30521f != null) {
                obj = watcherWrapperM30521f;
            }
        } else {
            watcherWrapperM30521f = null;
        }
        super.removeSpan(obj);
        if (watcherWrapperM30521f != null) {
            this.f37413c.remove(watcherWrapperM30521f);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i3, int i4, CharSequence charSequence) {
        m30518b();
        super.replace(i3, i4, charSequence);
        m30524i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i3, int i4, CharSequence charSequence, int i5, int i6) {
        m30518b();
        super.replace(i3, i4, charSequence, i5, i6);
        m30524i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i3, int i4, int i5) {
        if (m30523h(obj)) {
            WatcherWrapper watcherWrapper = new WatcherWrapper(obj);
            this.f37413c.add(watcherWrapper);
            obj = watcherWrapper;
        }
        super.setSpan(obj, i3, i4, i5);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public CharSequence subSequence(int i3, int i4) {
        return new SpannableBuilder(this.f37412b, this, i3, i4);
    }
}
