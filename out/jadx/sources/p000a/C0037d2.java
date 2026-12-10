package p000a;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.d2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C0037d2 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final NestedScrollView f257a;

    /* JADX INFO: renamed from: b */
    public final AppCompatTextView f258b;

    public C0037d2(NestedScrollView nestedScrollView, AppCompatTextView appCompatTextView) {
        this.f257a = nestedScrollView;
        this.f258b = appCompatTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f257a;
    }
}
