package androidx.transition;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes7.dex */
public class Scene {

    /* JADX INFO: renamed from: a */
    private Context f47767a;

    /* JADX INFO: renamed from: b */
    private int f47768b = -1;

    /* JADX INFO: renamed from: c */
    private ViewGroup f47769c;

    /* JADX INFO: renamed from: d */
    private View f47770d;

    /* JADX INFO: renamed from: e */
    private Runnable f47771e;

    /* JADX INFO: renamed from: f */
    private Runnable f47772f;

    public Scene(ViewGroup viewGroup, View view) {
        this.f47769c = viewGroup;
        this.f47770d = view;
    }

    /* JADX INFO: renamed from: c */
    public static Scene m40956c(ViewGroup viewGroup) {
        return (Scene) viewGroup.getTag(R.id.f47761f);
    }

    /* JADX INFO: renamed from: f */
    static void m40957f(ViewGroup viewGroup, Scene scene) {
        viewGroup.setTag(R.id.f47761f, scene);
    }

    /* JADX INFO: renamed from: a */
    public void m40958a() {
        if (this.f47768b > 0 || this.f47770d != null) {
            m40960d().removeAllViews();
            if (this.f47768b > 0) {
                LayoutInflater.from(this.f47767a).inflate(this.f47768b, this.f47769c);
            } else {
                this.f47769c.addView(this.f47770d);
            }
        }
        Runnable runnable = this.f47771e;
        if (runnable != null) {
            runnable.run();
        }
        m40957f(this.f47769c, this);
    }

    /* JADX INFO: renamed from: b */
    public void m40959b() {
        Runnable runnable;
        if (m40956c(this.f47769c) != this || (runnable = this.f47772f) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: d */
    public ViewGroup m40960d() {
        return this.f47769c;
    }

    /* JADX INFO: renamed from: e */
    boolean m40961e() {
        return this.f47768b > 0;
    }

    /* JADX INFO: renamed from: g */
    public void m40962g(Runnable runnable) {
        this.f47772f = runnable;
    }
}
