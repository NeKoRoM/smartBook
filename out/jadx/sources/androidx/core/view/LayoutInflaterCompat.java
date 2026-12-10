package androidx.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: loaded from: classes14.dex */
public final class LayoutInflaterCompat {

    /* JADX INFO: loaded from: classes9.dex */
    static class Factory2Wrapper implements LayoutInflater.Factory2 {

        /* JADX INFO: renamed from: b */
        final LayoutInflaterFactory f35943b;

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.f35943b.onCreateView(view, str, context, attributeSet);
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.f35943b.onCreateView(null, str, context, attributeSet);
        }

        public String toString() {
            return getClass().getName() + "{" + this.f35943b + "}";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27759a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
    }
}
