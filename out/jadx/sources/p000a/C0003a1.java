package p000a;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.a1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0003a1 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f50a;

    /* JADX INFO: renamed from: b */
    public final C0200t4 f51b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView f52c;

    public C0003a1(FrameLayout frameLayout, C0200t4 c0200t4, RecyclerView recyclerView) {
        this.f50a = frameLayout;
        this.f51b = c0200t4;
        this.f52c = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f50a;
    }
}
