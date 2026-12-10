package androidx.emoji2.viewsintegration;

import android.text.Editable;
import androidx.emoji2.text.SpannableBuilder;

/* JADX INFO: loaded from: classes8.dex */
final class EmojiEditableFactory extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    private static final Object f37474a = new Object();

    /* JADX INFO: renamed from: b */
    private static volatile Editable.Factory f37475b;

    /* JADX INFO: renamed from: c */
    private static Class f37476c;

    private EmojiEditableFactory() {
        try {
            f37476c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, EmojiEditableFactory.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f37475b == null) {
            synchronized (f37474a) {
                try {
                    if (f37475b == null) {
                        f37475b = new EmojiEditableFactory();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f37475b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f37476c;
        return cls != null ? SpannableBuilder.m30519c(cls, charSequence) : super.newEditable(charSequence);
    }
}
