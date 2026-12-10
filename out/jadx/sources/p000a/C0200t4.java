package p000a;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: renamed from: a.t4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0200t4 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f1057a;

    /* JADX INFO: renamed from: b */
    public final AppCompatImageView f1058b;

    /* JADX INFO: renamed from: c */
    public final ShapeableImageView f1059c;

    /* JADX INFO: renamed from: d */
    public final AppCompatTextView f1060d;

    public C0200t4(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, ShapeableImageView shapeableImageView, AppCompatTextView appCompatTextView) {
        this.f1057a = constraintLayout;
        this.f1058b = appCompatImageView;
        this.f1059c = shapeableImageView;
        this.f1060d = appCompatTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f1057a;
    }
}
