package androidx.viewpager2.widget;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class WindowInsetsApplier implements OnApplyWindowInsetsListener {
    /* JADX INFO: renamed from: b */
    private WindowInsetsCompat m41434b(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = WindowInsetsCompat.f36055b;
        return windowInsetsCompat2.m28207x() != null ? windowInsetsCompat2 : windowInsetsCompat.m28187c().m28186b();
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    /* JADX INFO: renamed from: a */
    public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
        ViewPager2 viewPager2 = (ViewPager2) view;
        WindowInsetsCompat windowInsetsCompatM27928h0 = ViewCompat.m27928h0(viewPager2, windowInsetsCompat);
        if (windowInsetsCompatM27928h0.m28200q()) {
            return windowInsetsCompatM27928h0;
        }
        RecyclerView recyclerView = viewPager2.f48264l;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ViewCompat.m27931j(recyclerView.getChildAt(i3), new WindowInsetsCompat(windowInsetsCompatM27928h0));
        }
        return m41434b(windowInsetsCompatM27928h0);
    }
}
