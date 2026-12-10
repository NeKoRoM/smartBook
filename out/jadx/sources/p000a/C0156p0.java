package p000a;

import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.p0 */
/* JADX INFO: loaded from: classes9.dex */
public final class C0156p0 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final NestedScrollView f853a;

    /* JADX INFO: renamed from: b */
    public final AppCompatTextView f854b;

    /* JADX INFO: renamed from: c */
    public final AppCompatTextView f855c;

    /* JADX INFO: renamed from: d */
    public final AppCompatTextView f856d;

    /* JADX INFO: renamed from: e */
    public final AppCompatTextView f857e;

    /* JADX INFO: renamed from: f */
    public final AppCompatTextView f858f;

    /* JADX INFO: renamed from: g */
    public final CheckBox f859g;

    /* JADX INFO: renamed from: h */
    public final CardView f860h;

    /* JADX INFO: renamed from: i */
    public final CardView f861i;

    /* JADX INFO: renamed from: j */
    public final RecyclerView f862j;

    public C0156p0(NestedScrollView nestedScrollView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5, CheckBox checkBox, CardView cardView, CardView cardView2, RecyclerView recyclerView) {
        this.f853a = nestedScrollView;
        this.f854b = appCompatTextView;
        this.f855c = appCompatTextView2;
        this.f856d = appCompatTextView3;
        this.f857e = appCompatTextView4;
        this.f858f = appCompatTextView5;
        this.f859g = checkBox;
        this.f860h = cardView;
        this.f861i = cardView2;
        this.f862j = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f853a;
    }
}
