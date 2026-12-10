package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes13.dex */
public class FragmentController {

    /* JADX INFO: renamed from: a */
    private final FragmentHostCallback f37704a;

    private FragmentController(FragmentHostCallback fragmentHostCallback) {
        this.f37704a = fragmentHostCallback;
    }

    /* JADX INFO: renamed from: b */
    public static FragmentController m30853b(FragmentHostCallback fragmentHostCallback) {
        return new FragmentController((FragmentHostCallback) Preconditions.m27671i(fragmentHostCallback, "callbacks == null"));
    }

    /* JADX INFO: renamed from: a */
    public void m30854a(Fragment fragment) {
        FragmentHostCallback fragmentHostCallback = this.f37704a;
        fragmentHostCallback.f37709g.m31021o(fragmentHostCallback, fragmentHostCallback, fragment);
    }

    /* JADX INFO: renamed from: c */
    public void m30855c() {
        this.f37704a.f37709g.m30942B();
    }

    /* JADX INFO: renamed from: d */
    public boolean m30856d(MenuItem menuItem) {
        return this.f37704a.f37709g.m30951E(menuItem);
    }

    /* JADX INFO: renamed from: e */
    public void m30857e() {
        this.f37704a.f37709g.m30954F();
    }

    /* JADX INFO: renamed from: f */
    public void m30858f() {
        this.f37704a.f37709g.m30960H();
    }

    /* JADX INFO: renamed from: g */
    public void m30859g() {
        this.f37704a.f37709g.m30981Q();
    }

    /* JADX INFO: renamed from: h */
    public void m30860h() {
        this.f37704a.f37709g.m30987U();
    }

    /* JADX INFO: renamed from: i */
    public void m30861i() {
        this.f37704a.f37709g.m30989V();
    }

    /* JADX INFO: renamed from: j */
    public void m30862j() {
        this.f37704a.f37709g.m30992X();
    }

    /* JADX INFO: renamed from: k */
    public boolean m30863k() {
        return this.f37704a.f37709g.m30998e0(true);
    }

    /* JADX INFO: renamed from: l */
    public FragmentManager m30864l() {
        return this.f37704a.f37709g;
    }

    /* JADX INFO: renamed from: m */
    public void m30865m() {
        this.f37704a.f37709g.m31002g1();
    }

    /* JADX INFO: renamed from: n */
    public View m30866n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f37704a.f37709g.m30949D0().onCreateView(view, str, context, attributeSet);
    }
}
