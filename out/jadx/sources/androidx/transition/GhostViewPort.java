package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
class GhostViewPort extends ViewGroup implements GhostView {

    /* JADX INFO: renamed from: b */
    ViewGroup f47738b;

    /* JADX INFO: renamed from: c */
    View f47739c;

    /* JADX INFO: renamed from: d */
    final View f47740d;

    /* JADX INFO: renamed from: f */
    int f47741f;

    /* JADX INFO: renamed from: g */
    private Matrix f47742g;

    /* JADX INFO: renamed from: h */
    private final ViewTreeObserver.OnPreDrawListener f47743h;

    GhostViewPort(View view) {
        super(view.getContext());
        this.f47743h = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.transition.GhostViewPort.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                View view2;
                GhostViewPort.this.postInvalidateOnAnimation();
                GhostViewPort ghostViewPort = GhostViewPort.this;
                ViewGroup viewGroup = ghostViewPort.f47738b;
                if (viewGroup == null || (view2 = ghostViewPort.f47739c) == null) {
                    return true;
                }
                viewGroup.endViewTransition(view2);
                GhostViewPort.this.f47738b.postInvalidateOnAnimation();
                GhostViewPort ghostViewPort2 = GhostViewPort.this;
                ghostViewPort2.f47738b = null;
                ghostViewPort2.f47739c = null;
                return true;
            }
        };
        this.f47740d = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    /* JADX INFO: renamed from: b */
    static GhostViewPort m40934b(View view, ViewGroup viewGroup, Matrix matrix) {
        int i3;
        GhostViewHolder ghostViewHolder;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        GhostViewHolder ghostViewHolderM40921b = GhostViewHolder.m40921b(viewGroup);
        GhostViewPort ghostViewPortM40937e = m40937e(view);
        if (ghostViewPortM40937e == null || (ghostViewHolder = (GhostViewHolder) ghostViewPortM40937e.getParent()) == ghostViewHolderM40921b) {
            i3 = 0;
        } else {
            i3 = ghostViewPortM40937e.f47741f;
            ghostViewHolder.removeView(ghostViewPortM40937e);
            ghostViewPortM40937e = null;
        }
        if (ghostViewPortM40937e == null) {
            if (matrix == null) {
                matrix = new Matrix();
                m40935c(view, viewGroup, matrix);
            }
            ghostViewPortM40937e = new GhostViewPort(view);
            ghostViewPortM40937e.m40940h(matrix);
            if (ghostViewHolderM40921b == null) {
                ghostViewHolderM40921b = new GhostViewHolder(viewGroup);
            } else {
                ghostViewHolderM40921b.m40927g();
            }
            m40936d(viewGroup, ghostViewHolderM40921b);
            m40936d(viewGroup, ghostViewPortM40937e);
            ghostViewHolderM40921b.m40926a(ghostViewPortM40937e);
            ghostViewPortM40937e.f47741f = i3;
        } else if (matrix != null) {
            ghostViewPortM40937e.m40940h(matrix);
        }
        ghostViewPortM40937e.f47741f++;
        return ghostViewPortM40937e;
    }

    /* JADX INFO: renamed from: c */
    static void m40935c(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        ViewUtils.m41085h(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        ViewUtils.m41086i(viewGroup, matrix);
    }

    /* JADX INFO: renamed from: d */
    static void m40936d(View view, View view2) {
        ViewUtils.m41082e(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    /* JADX INFO: renamed from: e */
    static GhostViewPort m40937e(View view) {
        return (GhostViewPort) view.getTag(R.id.f47756a);
    }

    /* JADX INFO: renamed from: f */
    static void m40938f(View view) {
        GhostViewPort ghostViewPortM40937e = m40937e(view);
        if (ghostViewPortM40937e != null) {
            int i3 = ghostViewPortM40937e.f47741f - 1;
            ghostViewPortM40937e.f47741f = i3;
            if (i3 <= 0) {
                ((GhostViewHolder) ghostViewPortM40937e.getParent()).removeView(ghostViewPortM40937e);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    static void m40939g(View view, GhostViewPort ghostViewPort) {
        view.setTag(R.id.f47756a, ghostViewPort);
    }

    @Override // androidx.transition.GhostView
    /* JADX INFO: renamed from: a */
    public void mo40920a(ViewGroup viewGroup, View view) {
        this.f47738b = viewGroup;
        this.f47739c = view;
    }

    /* JADX INFO: renamed from: h */
    void m40940h(Matrix matrix) {
        this.f47742g = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m40939g(this.f47740d, this);
        this.f47740d.getViewTreeObserver().addOnPreDrawListener(this.f47743h);
        ViewUtils.m41084g(this.f47740d, 4);
        if (this.f47740d.getParent() != null) {
            ((View) this.f47740d.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f47740d.getViewTreeObserver().removeOnPreDrawListener(this.f47743h);
        ViewUtils.m41084g(this.f47740d, 0);
        m40939g(this.f47740d, null);
        if (this.f47740d.getParent() != null) {
            ((View) this.f47740d.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        CanvasUtils.m40845a(canvas, true);
        canvas.setMatrix(this.f47742g);
        ViewUtils.m41084g(this.f47740d, 0);
        this.f47740d.invalidate();
        ViewUtils.m41084g(this.f47740d, 4);
        drawChild(canvas, this.f47740d, getDrawingTime());
        CanvasUtils.m40845a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
    }

    @Override // android.view.View, androidx.transition.GhostView
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (m40937e(this.f47740d) == this) {
            ViewUtils.m41084g(this.f47740d, i3 == 0 ? 4 : 0);
        }
    }
}
