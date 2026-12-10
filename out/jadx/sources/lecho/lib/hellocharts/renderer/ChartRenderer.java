package lecho.lib.hellocharts.renderer;

import android.graphics.Canvas;
import lecho.lib.hellocharts.model.SelectedValue;
import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes9.dex */
public interface ChartRenderer {
    /* JADX INFO: renamed from: a */
    void mo161043a();

    /* JADX INFO: renamed from: b */
    boolean mo161085b(float f3, float f4);

    /* JADX INFO: renamed from: c */
    void mo161044c();

    /* JADX INFO: renamed from: d */
    Viewport mo161045d();

    /* JADX INFO: renamed from: e */
    boolean mo161046e();

    /* JADX INFO: renamed from: f */
    void mo161086f();

    /* JADX INFO: renamed from: g */
    void mo161047g(Viewport viewport);

    /* JADX INFO: renamed from: h */
    SelectedValue mo161048h();

    /* JADX INFO: renamed from: i */
    void mo161087i(Canvas canvas);

    /* JADX INFO: renamed from: j */
    void mo161088j(Canvas canvas);

    /* JADX INFO: renamed from: k */
    void mo161089k();

    /* JADX INFO: renamed from: l */
    void mo161049l();

    /* JADX INFO: renamed from: m */
    void mo161050m(boolean z2);

    /* JADX INFO: renamed from: n */
    Viewport mo161051n();

    void setCurrentViewport(Viewport viewport);
}
