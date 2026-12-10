package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes7.dex */
public interface Animatable2Compat extends Animatable {

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class AnimationCallback {

        /* JADX INFO: renamed from: a */
        Animatable2.AnimationCallback f47957a;

        /* JADX INFO: renamed from: a */
        Animatable2.AnimationCallback m41134a() {
            if (this.f47957a == null) {
                this.f47957a = new Animatable2.AnimationCallback() { // from class: androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback.1
                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationEnd(Drawable drawable) {
                        AnimationCallback.this.mo41135b(drawable);
                    }

                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationStart(Drawable drawable) {
                        AnimationCallback.this.mo41136c(drawable);
                    }
                };
            }
            return this.f47957a;
        }

        /* JADX INFO: renamed from: b */
        public void mo41135b(Drawable drawable) {
        }

        /* JADX INFO: renamed from: c */
        public void mo41136c(Drawable drawable) {
        }
    }
}
