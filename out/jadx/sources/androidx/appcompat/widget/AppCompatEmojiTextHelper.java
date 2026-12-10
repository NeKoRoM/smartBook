package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;

/* JADX INFO: loaded from: classes5.dex */
class AppCompatEmojiTextHelper {

    /* JADX INFO: renamed from: a */
    private final TextView f3113a;

    /* JADX INFO: renamed from: b */
    private final EmojiTextViewHelper f3114b;

    AppCompatEmojiTextHelper(TextView textView) {
        this.f3113a = textView;
        this.f3114b = new EmojiTextViewHelper(textView, false);
    }

    /* JADX INFO: renamed from: a */
    InputFilter[] m1389a(InputFilter[] inputFilterArr) {
        return this.f3114b.m30656a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m1390b() {
        return this.f3114b.m30657b();
    }

    /* JADX INFO: renamed from: c */
    void m1391c(AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes = this.f3113a.getContext().obtainStyledAttributes(attributeSet, R.styleable.f2037i0, i3, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.f2107w0) ? typedArrayObtainStyledAttributes.getBoolean(R.styleable.f2107w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m1393e(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    void m1392d(boolean z2) {
        this.f3114b.m30658c(z2);
    }

    /* JADX INFO: renamed from: e */
    void m1393e(boolean z2) {
        this.f3114b.m30659d(z2);
    }

    /* JADX INFO: renamed from: f */
    public TransformationMethod m1394f(TransformationMethod transformationMethod) {
        return this.f3114b.m30660e(transformationMethod);
    }
}
