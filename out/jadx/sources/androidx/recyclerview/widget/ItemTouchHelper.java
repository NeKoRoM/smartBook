package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.C3291R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class ItemTouchHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {

    /* JADX INFO: renamed from: A */
    private Rect f46647A;

    /* JADX INFO: renamed from: B */
    private long f46648B;

    /* JADX INFO: renamed from: a */
    final List f46649a;

    /* JADX INFO: renamed from: b */
    private final float[] f46650b;

    /* JADX INFO: renamed from: c */
    RecyclerView.ViewHolder f46651c;

    /* JADX INFO: renamed from: d */
    float f46652d;

    /* JADX INFO: renamed from: e */
    float f46653e;

    /* JADX INFO: renamed from: f */
    private float f46654f;

    /* JADX INFO: renamed from: g */
    private float f46655g;

    /* JADX INFO: renamed from: h */
    float f46656h;

    /* JADX INFO: renamed from: i */
    float f46657i;

    /* JADX INFO: renamed from: j */
    private float f46658j;

    /* JADX INFO: renamed from: k */
    private float f46659k;

    /* JADX INFO: renamed from: l */
    int f46660l;

    /* JADX INFO: renamed from: m */
    Callback f46661m;

    /* JADX INFO: renamed from: n */
    private int f46662n;

    /* JADX INFO: renamed from: o */
    int f46663o;

    /* JADX INFO: renamed from: p */
    List f46664p;

    /* JADX INFO: renamed from: q */
    private int f46665q;

    /* JADX INFO: renamed from: r */
    RecyclerView f46666r;

    /* JADX INFO: renamed from: s */
    final Runnable f46667s;

    /* JADX INFO: renamed from: t */
    VelocityTracker f46668t;

    /* JADX INFO: renamed from: u */
    private List f46669u;

    /* JADX INFO: renamed from: v */
    private List f46670v;

    /* JADX INFO: renamed from: w */
    private RecyclerView.ChildDrawingOrderCallback f46671w;

    /* JADX INFO: renamed from: x */
    View f46672x;

    /* JADX INFO: renamed from: y */
    int f46673y;

    /* JADX INFO: renamed from: z */
    GestureDetectorCompat f46674z;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class RunnableC33071 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ItemTouchHelper f46675b;

        @Override // java.lang.Runnable
        public void run() {
            ItemTouchHelper itemTouchHelper = this.f46675b;
            if (itemTouchHelper.f46651c == null || !itemTouchHelper.m39850r()) {
                return;
            }
            ItemTouchHelper itemTouchHelper2 = this.f46675b;
            RecyclerView.ViewHolder viewHolder = itemTouchHelper2.f46651c;
            if (viewHolder != null) {
                itemTouchHelper2.m39846m(viewHolder);
            }
            ItemTouchHelper itemTouchHelper3 = this.f46675b;
            itemTouchHelper3.f46666r.removeCallbacks(itemTouchHelper3.f46667s);
            ViewCompat.m27940n0(this.f46675b.f46666r, this);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$2 */
    /* JADX INFO: loaded from: classes12.dex */
    class C33082 implements RecyclerView.OnItemTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ItemTouchHelper f46676a;

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            RecoverAnimation recoverAnimationM39843f;
            this.f46676a.f46674z.m27750a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f46676a.f46660l = motionEvent.getPointerId(0);
                this.f46676a.f46652d = motionEvent.getX();
                this.f46676a.f46653e = motionEvent.getY();
                this.f46676a.m39847n();
                ItemTouchHelper itemTouchHelper = this.f46676a;
                if (itemTouchHelper.f46651c == null && (recoverAnimationM39843f = itemTouchHelper.m39843f(motionEvent)) != null) {
                    ItemTouchHelper itemTouchHelper2 = this.f46676a;
                    itemTouchHelper2.f46652d -= recoverAnimationM39843f.f46698j;
                    itemTouchHelper2.f46653e -= recoverAnimationM39843f.f46699k;
                    itemTouchHelper2.m39842e(recoverAnimationM39843f.f46693e, true);
                    if (this.f46676a.f46649a.remove(recoverAnimationM39843f.f46693e.itemView)) {
                        ItemTouchHelper itemTouchHelper3 = this.f46676a;
                        itemTouchHelper3.f46661m.m39862c(itemTouchHelper3.f46666r, recoverAnimationM39843f.f46693e);
                    }
                    this.f46676a.m39851s(recoverAnimationM39843f.f46693e, recoverAnimationM39843f.f46694f);
                    ItemTouchHelper itemTouchHelper4 = this.f46676a;
                    itemTouchHelper4.m39852u(motionEvent, itemTouchHelper4.f46663o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper itemTouchHelper5 = this.f46676a;
                itemTouchHelper5.f46660l = -1;
                itemTouchHelper5.m39851s(null, 0);
            } else {
                int i3 = this.f46676a.f46660l;
                if (i3 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i3)) >= 0) {
                    this.f46676a.m39841c(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = this.f46676a.f46668t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return this.f46676a.f46651c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z2) {
            if (z2) {
                this.f46676a.m39851s(null, 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            this.f46676a.f46674z.m27750a(motionEvent);
            VelocityTracker velocityTracker = this.f46676a.f46668t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (this.f46676a.f46660l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f46676a.f46660l);
            if (iFindPointerIndex >= 0) {
                this.f46676a.m39841c(actionMasked, motionEvent, iFindPointerIndex);
            }
            ItemTouchHelper itemTouchHelper = this.f46676a;
            RecyclerView.ViewHolder viewHolder = itemTouchHelper.f46651c;
            if (viewHolder == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        itemTouchHelper.m39852u(motionEvent, itemTouchHelper.f46663o, iFindPointerIndex);
                        this.f46676a.m39846m(viewHolder);
                        ItemTouchHelper itemTouchHelper2 = this.f46676a;
                        itemTouchHelper2.f46666r.removeCallbacks(itemTouchHelper2.f46667s);
                        this.f46676a.f46667s.run();
                        this.f46676a.f46666r.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    ItemTouchHelper itemTouchHelper3 = this.f46676a;
                    if (pointerId == itemTouchHelper3.f46660l) {
                        itemTouchHelper3.f46660l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        ItemTouchHelper itemTouchHelper4 = this.f46676a;
                        itemTouchHelper4.m39852u(motionEvent, itemTouchHelper4.f46663o, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = itemTouchHelper.f46668t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            this.f46676a.m39851s(null, 0);
            this.f46676a.f46660l = -1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$5 */
    /* JADX INFO: loaded from: classes.dex */
    class C33115 implements RecyclerView.ChildDrawingOrderCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ItemTouchHelper f46683a;

        @Override // androidx.recyclerview.widget.RecyclerView.ChildDrawingOrderCallback
        /* JADX INFO: renamed from: a */
        public int mo39853a(int i3, int i4) {
            ItemTouchHelper itemTouchHelper = this.f46683a;
            View view = itemTouchHelper.f46672x;
            if (view == null) {
                return i4;
            }
            int iIndexOfChild = itemTouchHelper.f46673y;
            if (iIndexOfChild == -1) {
                iIndexOfChild = itemTouchHelper.f46666r.indexOfChild(view);
                this.f46683a.f46673y = iIndexOfChild;
            }
            if (i4 == i3 - 1) {
                return iIndexOfChild;
            }
            return i4 < iIndexOfChild ? i4 : i4 + 1;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class Callback {

        /* JADX INFO: renamed from: b */
        private static final Interpolator f46684b = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f3) {
                return f3 * f3 * f3 * f3 * f3;
            }
        };

        /* JADX INFO: renamed from: c */
        private static final Interpolator f46685c = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f3) {
                float f4 = f3 - 1.0f;
                return (f4 * f4 * f4 * f4 * f4) + 1.0f;
            }
        };

        /* JADX INFO: renamed from: a */
        private int f46686a;

        /* JADX INFO: renamed from: e */
        public static int m39854e(int i3, int i4) {
            int i5;
            int i6 = i3 & 789516;
            if (i6 == 0) {
                return i3;
            }
            int i7 = i3 & (~i6);
            if (i4 == 0) {
                i5 = i6 << 2;
            } else {
                int i8 = i6 << 1;
                i7 |= (-789517) & i8;
                i5 = (i8 & 789516) << 2;
            }
            return i7 | i5;
        }

        /* JADX INFO: renamed from: i */
        private int m39855i(RecyclerView recyclerView) {
            if (this.f46686a == -1) {
                this.f46686a = recyclerView.getResources().getDimensionPixelSize(C3291R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f46686a;
        }

        /* JADX INFO: renamed from: s */
        public static int m39856s(int i3, int i4) {
            return i4 << (i3 * 8);
        }

        /* JADX INFO: renamed from: t */
        public static int m39857t(int i3, int i4) {
            return m39856s(2, i3) | m39856s(1, i4) | m39856s(0, i4 | i3);
        }

        /* JADX INFO: renamed from: A */
        public void m39858A(RecyclerView.ViewHolder viewHolder, int i3) {
            if (viewHolder != null) {
                ItemTouchUIUtilImpl.f46706a.mo39889a(viewHolder.itemView);
            }
        }

        /* JADX INFO: renamed from: B */
        public abstract void m39859B(RecyclerView.ViewHolder viewHolder, int i3);

        /* JADX INFO: renamed from: a */
        public boolean m39860a(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            return true;
        }

        /* JADX INFO: renamed from: b */
        public RecyclerView.ViewHolder m39861b(RecyclerView.ViewHolder viewHolder, List list, int i3, int i4) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = i3 + viewHolder.itemView.getWidth();
            int height = i4 + viewHolder.itemView.getHeight();
            int left2 = i3 - viewHolder.itemView.getLeft();
            int top2 = i4 - viewHolder.itemView.getTop();
            int size = list.size();
            RecyclerView.ViewHolder viewHolder2 = null;
            int i5 = -1;
            for (int i6 = 0; i6 < size; i6++) {
                RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) list.get(i6);
                if (left2 > 0 && (right = viewHolder3.itemView.getRight() - width) < 0 && viewHolder3.itemView.getRight() > viewHolder.itemView.getRight() && (iAbs4 = Math.abs(right)) > i5) {
                    viewHolder2 = viewHolder3;
                    i5 = iAbs4;
                }
                if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i3) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i5) {
                    viewHolder2 = viewHolder3;
                    i5 = iAbs3;
                }
                if (top2 < 0 && (top = viewHolder3.itemView.getTop() - i4) > 0 && viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (iAbs2 = Math.abs(top)) > i5) {
                    viewHolder2 = viewHolder3;
                    i5 = iAbs2;
                }
                if (top2 > 0 && (bottom = viewHolder3.itemView.getBottom() - height) < 0 && viewHolder3.itemView.getBottom() > viewHolder.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i5) {
                    viewHolder2 = viewHolder3;
                    i5 = iAbs;
                }
            }
            return viewHolder2;
        }

        /* JADX INFO: renamed from: c */
        public void m39862c(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            ItemTouchUIUtilImpl.f46706a.mo39891c(viewHolder.itemView);
        }

        /* JADX INFO: renamed from: d */
        public int m39863d(int i3, int i4) {
            int i5;
            int i6 = i3 & 3158064;
            if (i6 == 0) {
                return i3;
            }
            int i7 = i3 & (~i6);
            if (i4 == 0) {
                i5 = i6 >> 2;
            } else {
                int i8 = i6 >> 1;
                i7 |= (-3158065) & i8;
                i5 = (i8 & 3158064) >> 2;
            }
            return i7 | i5;
        }

        /* JADX INFO: renamed from: f */
        final int m39864f(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return m39863d(mo39868k(recyclerView, viewHolder), ViewCompat.m27870F(recyclerView));
        }

        /* JADX INFO: renamed from: g */
        public long m39865g(RecyclerView recyclerView, int i3, float f3, float f4) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i3 == 8 ? 200L : 250L;
            }
            return i3 == 8 ? itemAnimator.m40015n() : itemAnimator.m40016o();
        }

        /* JADX INFO: renamed from: h */
        public int m39866h() {
            return 0;
        }

        /* JADX INFO: renamed from: j */
        public float m39867j(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        /* JADX INFO: renamed from: k */
        public abstract int mo39868k(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

        /* JADX INFO: renamed from: l */
        public float m39869l(float f3) {
            return f3;
        }

        /* JADX INFO: renamed from: m */
        public float m39870m(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        /* JADX INFO: renamed from: n */
        public float m39871n(float f3) {
            return f3;
        }

        /* JADX INFO: renamed from: o */
        boolean m39872o(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return (m39864f(recyclerView, viewHolder) & 16711680) != 0;
        }

        /* JADX INFO: renamed from: p */
        public int m39873p(RecyclerView recyclerView, int i3, int i4, int i5, long j3) {
            int iSignum = (int) (((int) (((int) Math.signum(i4)) * m39855i(recyclerView) * f46685c.getInterpolation(Math.min(1.0f, (Math.abs(i4) * 1.0f) / i3)))) * f46684b.getInterpolation(j3 <= 2000 ? j3 / 2000.0f : 1.0f));
            if (iSignum == 0) {
                return i4 > 0 ? 1 : -1;
            }
            return iSignum;
        }

        /* JADX INFO: renamed from: q */
        public boolean m39874q() {
            return true;
        }

        /* JADX INFO: renamed from: r */
        public boolean m39875r() {
            return true;
        }

        /* JADX INFO: renamed from: u */
        public void m39876u(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f3, float f4, int i3, boolean z2) {
            ItemTouchUIUtilImpl.f46706a.mo39890b(canvas, recyclerView, viewHolder.itemView, f3, f4, i3, z2);
        }

        /* JADX INFO: renamed from: v */
        public void m39877v(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f3, float f4, int i3, boolean z2) {
            ItemTouchUIUtilImpl.f46706a.mo39892d(canvas, recyclerView, viewHolder.itemView, f3, f4, i3, z2);
        }

        /* JADX INFO: renamed from: w */
        void m39878w(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List list, int i3, float f3, float f4) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                RecoverAnimation recoverAnimation = (RecoverAnimation) list.get(i4);
                recoverAnimation.m39886e();
                int iSave = canvas.save();
                m39876u(canvas, recyclerView, recoverAnimation.f46693e, recoverAnimation.f46698j, recoverAnimation.f46699k, recoverAnimation.f46694f, false);
                canvas.restoreToCount(iSave);
            }
            if (viewHolder != null) {
                int iSave2 = canvas.save();
                m39876u(canvas, recyclerView, viewHolder, f3, f4, i3, true);
                canvas.restoreToCount(iSave2);
            }
        }

        /* JADX INFO: renamed from: x */
        void m39879x(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List list, int i3, float f3, float f4) {
            int size = list.size();
            boolean z2 = false;
            for (int i4 = 0; i4 < size; i4++) {
                RecoverAnimation recoverAnimation = (RecoverAnimation) list.get(i4);
                int iSave = canvas.save();
                m39877v(canvas, recyclerView, recoverAnimation.f46693e, recoverAnimation.f46698j, recoverAnimation.f46699k, recoverAnimation.f46694f, false);
                canvas.restoreToCount(iSave);
            }
            if (viewHolder != null) {
                int iSave2 = canvas.save();
                m39877v(canvas, recyclerView, viewHolder, f3, f4, i3, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i5 = size - 1; i5 >= 0; i5--) {
                RecoverAnimation recoverAnimation2 = (RecoverAnimation) list.get(i5);
                boolean z3 = recoverAnimation2.f46701m;
                if (z3 && !recoverAnimation2.f46697i) {
                    list.remove(i5);
                } else if (!z3) {
                    z2 = true;
                }
            }
            if (z2) {
                recyclerView.invalidate();
            }
        }

        /* JADX INFO: renamed from: y */
        public abstract boolean m39880y(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2);

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: z */
        public void m39881z(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i3, RecyclerView.ViewHolder viewHolder2, int i4, int i5, int i6) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof ViewDropHandler) {
                ((ViewDropHandler) layoutManager).prepareForDrop(viewHolder.itemView, viewHolder2.itemView, i5, i6);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(viewHolder2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i4);
                }
                if (layoutManager.getDecoratedRight(viewHolder2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i4);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(viewHolder2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i4);
                }
                if (layoutManager.getDecoratedBottom(viewHolder2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i4);
                }
            }
        }
    }

    private class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: b */
        private boolean f46687b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ItemTouchHelper f46688c;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewM39844g;
            RecyclerView.ViewHolder childViewHolder;
            if (!this.f46687b || (viewM39844g = this.f46688c.m39844g(motionEvent)) == null || (childViewHolder = this.f46688c.f46666r.getChildViewHolder(viewM39844g)) == null) {
                return;
            }
            ItemTouchHelper itemTouchHelper = this.f46688c;
            if (itemTouchHelper.f46661m.m39872o(itemTouchHelper.f46666r, childViewHolder)) {
                int pointerId = motionEvent.getPointerId(0);
                int i3 = this.f46688c.f46660l;
                if (pointerId == i3) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    ItemTouchHelper itemTouchHelper2 = this.f46688c;
                    itemTouchHelper2.f46652d = x2;
                    itemTouchHelper2.f46653e = y2;
                    itemTouchHelper2.f46657i = 0.0f;
                    itemTouchHelper2.f46656h = 0.0f;
                    if (itemTouchHelper2.f46661m.m39875r()) {
                        this.f46688c.m39851s(childViewHolder, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @VisibleForTesting
    static class RecoverAnimation implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final float f46689a;

        /* JADX INFO: renamed from: b */
        final float f46690b;

        /* JADX INFO: renamed from: c */
        final float f46691c;

        /* JADX INFO: renamed from: d */
        final float f46692d;

        /* JADX INFO: renamed from: e */
        final RecyclerView.ViewHolder f46693e;

        /* JADX INFO: renamed from: f */
        final int f46694f;

        /* JADX INFO: renamed from: g */
        final ValueAnimator f46695g;

        /* JADX INFO: renamed from: h */
        final int f46696h;

        /* JADX INFO: renamed from: i */
        boolean f46697i;

        /* JADX INFO: renamed from: j */
        float f46698j;

        /* JADX INFO: renamed from: k */
        float f46699k;

        /* JADX INFO: renamed from: l */
        boolean f46700l = false;

        /* JADX INFO: renamed from: m */
        boolean f46701m = false;

        /* JADX INFO: renamed from: n */
        private float f46702n;

        RecoverAnimation(RecyclerView.ViewHolder viewHolder, int i3, int i4, float f3, float f4, float f5, float f6) {
            this.f46694f = i4;
            this.f46696h = i3;
            this.f46693e = viewHolder;
            this.f46689a = f3;
            this.f46690b = f4;
            this.f46691c = f5;
            this.f46692d = f6;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f46695g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RecoverAnimation.this.m39884c(valueAnimator.getAnimatedFraction());
                }
            });
            valueAnimatorOfFloat.setTarget(viewHolder.itemView);
            valueAnimatorOfFloat.addListener(this);
            m39884c(0.0f);
        }

        /* JADX INFO: renamed from: a */
        public void m39882a() {
            this.f46695g.cancel();
        }

        /* JADX INFO: renamed from: b */
        public void m39883b(long j3) {
            this.f46695g.setDuration(j3);
        }

        /* JADX INFO: renamed from: c */
        public void m39884c(float f3) {
            this.f46702n = f3;
        }

        /* JADX INFO: renamed from: d */
        public void m39885d() {
            this.f46693e.setIsRecyclable(false);
            this.f46695g.start();
        }

        /* JADX INFO: renamed from: e */
        public void m39886e() {
            float f3 = this.f46689a;
            float f4 = this.f46691c;
            if (f3 == f4) {
                this.f46698j = this.f46693e.itemView.getTranslationX();
            } else {
                this.f46698j = f3 + (this.f46702n * (f4 - f3));
            }
            float f5 = this.f46690b;
            float f6 = this.f46692d;
            if (f5 == f6) {
                this.f46699k = this.f46693e.itemView.getTranslationY();
            } else {
                this.f46699k = f5 + (this.f46702n * (f6 - f5));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m39884c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f46701m) {
                this.f46693e.setIsRecyclable(true);
            }
            this.f46701m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class SimpleCallback extends Callback {

        /* JADX INFO: renamed from: d */
        private int f46704d;

        /* JADX INFO: renamed from: e */
        private int f46705e;

        /* JADX INFO: renamed from: C */
        public int m39887C(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return this.f46705e;
        }

        /* JADX INFO: renamed from: D */
        public int m39888D(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return this.f46704d;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        /* JADX INFO: renamed from: k */
        public int mo39868k(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return Callback.m39857t(m39887C(recyclerView, viewHolder), m39888D(recyclerView, viewHolder));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface ViewDropHandler {
        void prepareForDrop(View view, View view2, int i3, int i4);
    }

    /* JADX INFO: renamed from: a */
    private void m39832a() {
    }

    /* JADX INFO: renamed from: b */
    private int m39833b(RecyclerView.ViewHolder viewHolder, int i3) {
        if ((i3 & 12) == 0) {
            return 0;
        }
        int i4 = this.f46656h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f46668t;
        if (velocityTracker != null && this.f46660l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f46661m.m39871n(this.f46655g));
            float xVelocity = this.f46668t.getXVelocity(this.f46660l);
            float yVelocity = this.f46668t.getYVelocity(this.f46660l);
            int i5 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i5 & i3) != 0 && i4 == i5 && fAbs >= this.f46661m.m39869l(this.f46654f) && fAbs > Math.abs(yVelocity)) {
                return i5;
            }
        }
        float width = this.f46666r.getWidth() * this.f46661m.m39870m(viewHolder);
        if ((i3 & i4) == 0 || Math.abs(this.f46656h) <= width) {
            return 0;
        }
        return i4;
    }

    /* JADX INFO: renamed from: d */
    private int m39834d(RecyclerView.ViewHolder viewHolder, int i3) {
        if ((i3 & 3) == 0) {
            return 0;
        }
        int i4 = this.f46657i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f46668t;
        if (velocityTracker != null && this.f46660l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f46661m.m39871n(this.f46655g));
            float xVelocity = this.f46668t.getXVelocity(this.f46660l);
            float yVelocity = this.f46668t.getYVelocity(this.f46660l);
            int i5 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i5 & i3) != 0 && i5 == i4 && fAbs >= this.f46661m.m39869l(this.f46654f) && fAbs > Math.abs(xVelocity)) {
                return i5;
            }
        }
        float height = this.f46666r.getHeight() * this.f46661m.m39870m(viewHolder);
        if ((i3 & i4) == 0 || Math.abs(this.f46657i) <= height) {
            return 0;
        }
        return i4;
    }

    /* JADX INFO: renamed from: h */
    private List m39835h(RecyclerView.ViewHolder viewHolder) {
        RecyclerView.ViewHolder viewHolder2 = viewHolder;
        List list = this.f46669u;
        if (list == null) {
            this.f46669u = new ArrayList();
            this.f46670v = new ArrayList();
        } else {
            list.clear();
            this.f46670v.clear();
        }
        int iM39866h = this.f46661m.m39866h();
        int iRound = Math.round(this.f46658j + this.f46656h) - iM39866h;
        int iRound2 = Math.round(this.f46659k + this.f46657i) - iM39866h;
        int i3 = iM39866h * 2;
        int width = viewHolder2.itemView.getWidth() + iRound + i3;
        int height = viewHolder2.itemView.getHeight() + iRound2 + i3;
        int i4 = (iRound + width) / 2;
        int i5 = (iRound2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = this.f46666r.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = layoutManager.getChildAt(i6);
            if (childAt != viewHolder2.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                RecyclerView.ViewHolder childViewHolder = this.f46666r.getChildViewHolder(childAt);
                if (this.f46661m.m39860a(this.f46666r, this.f46651c, childViewHolder)) {
                    int iAbs = Math.abs(i4 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int iAbs2 = Math.abs(i5 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i7 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                    int size = this.f46669u.size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size && i7 > ((Integer) this.f46670v.get(i9)).intValue(); i9++) {
                        i8++;
                    }
                    this.f46669u.add(i8, childViewHolder);
                    this.f46670v.add(i8, Integer.valueOf(i7));
                }
            }
            i6++;
            viewHolder2 = viewHolder;
        }
        return this.f46669u;
    }

    /* JADX INFO: renamed from: i */
    private RecyclerView.ViewHolder m39836i(MotionEvent motionEvent) {
        View viewM39844g;
        RecyclerView.LayoutManager layoutManager = this.f46666r.getLayoutManager();
        int i3 = this.f46660l;
        if (i3 == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i3);
        float x2 = motionEvent.getX(iFindPointerIndex) - this.f46652d;
        float y2 = motionEvent.getY(iFindPointerIndex) - this.f46653e;
        float fAbs = Math.abs(x2);
        float fAbs2 = Math.abs(y2);
        int i4 = this.f46665q;
        if (fAbs < i4 && fAbs2 < i4) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManager.canScrollVertically()) && (viewM39844g = m39844g(motionEvent)) != null) {
            return this.f46666r.getChildViewHolder(viewM39844g);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private void m39837j(float[] fArr) {
        if ((this.f46663o & 12) != 0) {
            fArr[0] = (this.f46658j + this.f46656h) - this.f46651c.itemView.getLeft();
        } else {
            fArr[0] = this.f46651c.itemView.getTranslationX();
        }
        if ((this.f46663o & 3) != 0) {
            fArr[1] = (this.f46659k + this.f46657i) - this.f46651c.itemView.getTop();
        } else {
            fArr[1] = this.f46651c.itemView.getTranslationY();
        }
    }

    /* JADX INFO: renamed from: l */
    private static boolean m39838l(View view, float f3, float f4, float f5, float f6) {
        return f3 >= f5 && f3 <= f5 + ((float) view.getWidth()) && f4 >= f6 && f4 <= f6 + ((float) view.getHeight());
    }

    /* JADX INFO: renamed from: p */
    private void m39839p() {
        VelocityTracker velocityTracker = this.f46668t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f46668t = null;
        }
    }

    /* JADX INFO: renamed from: t */
    private int m39840t(RecyclerView.ViewHolder viewHolder) {
        if (this.f46662n == 2) {
            return 0;
        }
        int iMo39868k = this.f46661m.mo39868k(this.f46666r, viewHolder);
        int iM39863d = (this.f46661m.m39863d(iMo39868k, ViewCompat.m27870F(this.f46666r)) & 65280) >> 8;
        if (iM39863d == 0) {
            return 0;
        }
        int i3 = (iMo39868k & 65280) >> 8;
        if (Math.abs(this.f46656h) > Math.abs(this.f46657i)) {
            int iM39833b = m39833b(viewHolder, iM39863d);
            if (iM39833b > 0) {
                return (i3 & iM39833b) == 0 ? Callback.m39854e(iM39833b, ViewCompat.m27870F(this.f46666r)) : iM39833b;
            }
            int iM39834d = m39834d(viewHolder, iM39863d);
            if (iM39834d > 0) {
                return iM39834d;
            }
        } else {
            int iM39834d2 = m39834d(viewHolder, iM39863d);
            if (iM39834d2 > 0) {
                return iM39834d2;
            }
            int iM39833b2 = m39833b(viewHolder, iM39863d);
            if (iM39833b2 > 0) {
                return (i3 & iM39833b2) == 0 ? Callback.m39854e(iM39833b2, ViewCompat.m27870F(this.f46666r)) : iM39833b2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    void m39841c(int i3, MotionEvent motionEvent, int i4) {
        RecyclerView.ViewHolder viewHolderM39836i;
        int iM39864f;
        if (this.f46651c != null || i3 != 2 || this.f46662n == 2 || !this.f46661m.m39874q() || this.f46666r.getScrollState() == 1 || (viewHolderM39836i = m39836i(motionEvent)) == null || (iM39864f = (this.f46661m.m39864f(this.f46666r, viewHolderM39836i) & 65280) >> 8) == 0) {
            return;
        }
        float x2 = motionEvent.getX(i4);
        float y2 = motionEvent.getY(i4);
        float f3 = x2 - this.f46652d;
        float f4 = y2 - this.f46653e;
        float fAbs = Math.abs(f3);
        float fAbs2 = Math.abs(f4);
        int i5 = this.f46665q;
        if (fAbs >= i5 || fAbs2 >= i5) {
            if (fAbs > fAbs2) {
                if (f3 < 0.0f && (iM39864f & 4) == 0) {
                    return;
                }
                if (f3 > 0.0f && (iM39864f & 8) == 0) {
                    return;
                }
            } else {
                if (f4 < 0.0f && (iM39864f & 1) == 0) {
                    return;
                }
                if (f4 > 0.0f && (iM39864f & 2) == 0) {
                    return;
                }
            }
            this.f46657i = 0.0f;
            this.f46656h = 0.0f;
            this.f46660l = motionEvent.getPointerId(0);
            m39851s(viewHolderM39836i, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    void m39842e(RecyclerView.ViewHolder viewHolder, boolean z2) {
        for (int size = this.f46664p.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) this.f46664p.get(size);
            if (recoverAnimation.f46693e == viewHolder) {
                recoverAnimation.f46700l |= z2;
                if (!recoverAnimation.f46701m) {
                    recoverAnimation.m39882a();
                }
                this.f46664p.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    RecoverAnimation m39843f(MotionEvent motionEvent) {
        if (this.f46664p.isEmpty()) {
            return null;
        }
        View viewM39844g = m39844g(motionEvent);
        for (int size = this.f46664p.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) this.f46664p.get(size);
            if (recoverAnimation.f46693e.itemView == viewM39844g) {
                return recoverAnimation;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    View m39844g(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        RecyclerView.ViewHolder viewHolder = this.f46651c;
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (m39838l(view, x2, y2, this.f46658j + this.f46656h, this.f46659k + this.f46657i)) {
                return view;
            }
        }
        for (int size = this.f46664p.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) this.f46664p.get(size);
            View view2 = recoverAnimation.f46693e.itemView;
            if (m39838l(view2, x2, y2, recoverAnimation.f46698j, recoverAnimation.f46699k)) {
                return view2;
            }
        }
        return this.f46666r.findChildViewUnder(x2, y2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
    }

    /* JADX INFO: renamed from: k */
    boolean m39845k() {
        int size = this.f46664p.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!((RecoverAnimation) this.f46664p.get(i3)).f46701m) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    void m39846m(RecyclerView.ViewHolder viewHolder) {
        if (!this.f46666r.isLayoutRequested() && this.f46662n == 2) {
            float fM39867j = this.f46661m.m39867j(viewHolder);
            int i3 = (int) (this.f46658j + this.f46656h);
            int i4 = (int) (this.f46659k + this.f46657i);
            if (Math.abs(i4 - viewHolder.itemView.getTop()) >= viewHolder.itemView.getHeight() * fM39867j || Math.abs(i3 - viewHolder.itemView.getLeft()) >= viewHolder.itemView.getWidth() * fM39867j) {
                List listM39835h = m39835h(viewHolder);
                if (listM39835h.size() == 0) {
                    return;
                }
                RecyclerView.ViewHolder viewHolderM39861b = this.f46661m.m39861b(viewHolder, listM39835h, i3, i4);
                if (viewHolderM39861b == null) {
                    this.f46669u.clear();
                    this.f46670v.clear();
                    return;
                }
                int absoluteAdapterPosition = viewHolderM39861b.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = viewHolder.getAbsoluteAdapterPosition();
                if (this.f46661m.m39880y(this.f46666r, viewHolder, viewHolderM39861b)) {
                    this.f46661m.m39881z(this.f46666r, viewHolder, absoluteAdapterPosition2, viewHolderM39861b, absoluteAdapterPosition, i3, i4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    void m39847n() {
        VelocityTracker velocityTracker = this.f46668t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f46668t = VelocityTracker.obtain();
    }

    /* JADX INFO: renamed from: o */
    void m39848o(final RecoverAnimation recoverAnimation, final int i3) {
        this.f46666r.post(new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.4
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = ItemTouchHelper.this.f46666r;
                if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                RecoverAnimation recoverAnimation2 = recoverAnimation;
                if (recoverAnimation2.f46700l || recoverAnimation2.f46693e.getAbsoluteAdapterPosition() == -1) {
                    return;
                }
                RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.f46666r.getItemAnimator();
                if ((itemAnimator == null || !itemAnimator.m40017q(null)) && !ItemTouchHelper.this.m39845k()) {
                    ItemTouchHelper.this.f46661m.m39859B(recoverAnimation.f46693e, i3);
                } else {
                    ItemTouchHelper.this.f46666r.post(this);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewAttachedToWindow(View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewDetachedFromWindow(View view) {
        m39849q(view);
        RecyclerView.ViewHolder childViewHolder = this.f46666r.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolder = this.f46651c;
        if (viewHolder != null && childViewHolder == viewHolder) {
            m39851s(null, 0);
            return;
        }
        m39842e(childViewHolder, false);
        if (this.f46649a.remove(childViewHolder.itemView)) {
            this.f46661m.m39862c(this.f46666r, childViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f3;
        float f4;
        this.f46673y = -1;
        if (this.f46651c != null) {
            m39837j(this.f46650b);
            float[] fArr = this.f46650b;
            float f5 = fArr[0];
            f4 = fArr[1];
            f3 = f5;
        } else {
            f3 = 0.0f;
            f4 = 0.0f;
        }
        this.f46661m.m39878w(canvas, recyclerView, this.f46651c, this.f46664p, this.f46662n, f3, f4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f3;
        float f4;
        if (this.f46651c != null) {
            m39837j(this.f46650b);
            float[] fArr = this.f46650b;
            float f5 = fArr[0];
            f4 = fArr[1];
            f3 = f5;
        } else {
            f3 = 0.0f;
            f4 = 0.0f;
        }
        this.f46661m.m39879x(canvas, recyclerView, this.f46651c, this.f46664p, this.f46662n, f3, f4);
    }

    /* JADX INFO: renamed from: q */
    void m39849q(View view) {
        if (view == this.f46672x) {
            this.f46672x = null;
            if (this.f46671w != null) {
                this.f46666r.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX INFO: renamed from: r */
    boolean m39850r() {
        int iM39873p;
        int iM39873p2;
        int i3;
        int width;
        if (this.f46651c == null) {
            this.f46648B = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = this.f46648B;
        long j4 = j3 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j3;
        RecyclerView.LayoutManager layoutManager = this.f46666r.getLayoutManager();
        if (this.f46647A == null) {
            this.f46647A = new Rect();
        }
        layoutManager.calculateItemDecorationsForChild(this.f46651c.itemView, this.f46647A);
        if (layoutManager.canScrollHorizontally()) {
            int i4 = (int) (this.f46658j + this.f46656h);
            int paddingLeft = (i4 - this.f46647A.left) - this.f46666r.getPaddingLeft();
            float f3 = this.f46656h;
            if (f3 < 0.0f && paddingLeft < 0) {
                iM39873p = paddingLeft;
            } else if (f3 <= 0.0f || (width = ((i4 + this.f46651c.itemView.getWidth()) + this.f46647A.right) - (this.f46666r.getWidth() - this.f46666r.getPaddingRight())) <= 0) {
                iM39873p = 0;
            } else {
                iM39873p = width;
            }
        } else {
            iM39873p = 0;
        }
        if (layoutManager.canScrollVertically()) {
            int i5 = (int) (this.f46659k + this.f46657i);
            int paddingTop = (i5 - this.f46647A.top) - this.f46666r.getPaddingTop();
            float f4 = this.f46657i;
            if (f4 < 0.0f && paddingTop < 0) {
                iM39873p2 = paddingTop;
            } else if (f4 <= 0.0f || (iM39873p2 = ((i5 + this.f46651c.itemView.getHeight()) + this.f46647A.bottom) - (this.f46666r.getHeight() - this.f46666r.getPaddingBottom())) <= 0) {
                iM39873p2 = 0;
            }
        } else {
            iM39873p2 = 0;
        }
        if (iM39873p != 0) {
            iM39873p = this.f46661m.m39873p(this.f46666r, this.f46651c.itemView.getWidth(), iM39873p, this.f46666r.getWidth(), j4);
        }
        int i6 = iM39873p;
        if (iM39873p2 != 0) {
            i3 = i6;
            iM39873p2 = this.f46661m.m39873p(this.f46666r, this.f46651c.itemView.getHeight(), iM39873p2, this.f46666r.getHeight(), j4);
        } else {
            i3 = i6;
        }
        if (i3 == 0 && iM39873p2 == 0) {
            this.f46648B = Long.MIN_VALUE;
            return false;
        }
        if (this.f46648B == Long.MIN_VALUE) {
            this.f46648B = jCurrentTimeMillis;
        }
        this.f46666r.scrollBy(i3, iM39873p2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    /* JADX INFO: renamed from: s */
    void m39851s(RecyclerView.ViewHolder viewHolder, int i3) {
        boolean z2;
        float fSignum;
        float fSignum2;
        int i4;
        if (viewHolder == this.f46651c && i3 == this.f46662n) {
            return;
        }
        this.f46648B = Long.MIN_VALUE;
        int i5 = this.f46662n;
        m39842e(viewHolder, true);
        this.f46662n = i3;
        if (i3 == 2) {
            if (viewHolder == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f46672x = viewHolder.itemView;
            m39832a();
        }
        int i6 = (1 << ((i3 * 8) + 8)) - 1;
        final RecyclerView.ViewHolder viewHolder2 = this.f46651c;
        if (viewHolder2 != null) {
            if (viewHolder2.itemView.getParent() != null) {
                int iM39840t = i5 == 2 ? 0 : m39840t(viewHolder2);
                m39839p();
                if (iM39840t == 1 || iM39840t == 2) {
                    fSignum = Math.signum(this.f46657i) * this.f46666r.getHeight();
                    fSignum2 = 0.0f;
                } else {
                    fSignum2 = (iM39840t == 4 || iM39840t == 8 || iM39840t == 16 || iM39840t == 32) ? Math.signum(this.f46656h) * this.f46666r.getWidth() : 0.0f;
                    fSignum = 0.0f;
                }
                if (i5 == 2) {
                    i4 = 8;
                } else {
                    i4 = iM39840t > 0 ? 2 : 4;
                }
                m39837j(this.f46650b);
                float[] fArr = this.f46650b;
                float f3 = fArr[0];
                float f4 = fArr[1];
                final int i7 = iM39840t;
                RecoverAnimation recoverAnimation = new RecoverAnimation(viewHolder2, i4, i5, f3, f4, fSignum2, fSignum) { // from class: androidx.recyclerview.widget.ItemTouchHelper.3
                    @Override // androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (this.f46700l) {
                            return;
                        }
                        if (i7 <= 0) {
                            ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                            itemTouchHelper.f46661m.m39862c(itemTouchHelper.f46666r, viewHolder2);
                        } else {
                            ItemTouchHelper.this.f46649a.add(viewHolder2.itemView);
                            this.f46697i = true;
                            int i8 = i7;
                            if (i8 > 0) {
                                ItemTouchHelper.this.m39848o(this, i8);
                            }
                        }
                        ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                        View view = itemTouchHelper2.f46672x;
                        View view2 = viewHolder2.itemView;
                        if (view == view2) {
                            itemTouchHelper2.m39849q(view2);
                        }
                    }
                };
                recoverAnimation.m39883b(this.f46661m.m39865g(this.f46666r, i4, fSignum2 - f3, fSignum - f4));
                this.f46664p.add(recoverAnimation);
                recoverAnimation.m39885d();
                z2 = true;
            } else {
                m39849q(viewHolder2.itemView);
                this.f46661m.m39862c(this.f46666r, viewHolder2);
                z2 = false;
            }
            this.f46651c = null;
        } else {
            z2 = false;
        }
        if (viewHolder != null) {
            this.f46663o = (this.f46661m.m39864f(this.f46666r, viewHolder) & i6) >> (this.f46662n * 8);
            this.f46658j = viewHolder.itemView.getLeft();
            this.f46659k = viewHolder.itemView.getTop();
            this.f46651c = viewHolder;
            if (i3 == 2) {
                viewHolder.itemView.performHapticFeedback(0);
            }
        }
        ViewParent parent = this.f46666r.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(this.f46651c != null);
        }
        if (!z2) {
            this.f46666r.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        this.f46661m.m39858A(this.f46651c, this.f46662n);
        this.f46666r.invalidate();
    }

    /* JADX INFO: renamed from: u */
    void m39852u(MotionEvent motionEvent, int i3, int i4) {
        float x2 = motionEvent.getX(i4);
        float y2 = motionEvent.getY(i4);
        float f3 = x2 - this.f46652d;
        this.f46656h = f3;
        this.f46657i = y2 - this.f46653e;
        if ((i3 & 4) == 0) {
            this.f46656h = Math.max(0.0f, f3);
        }
        if ((i3 & 8) == 0) {
            this.f46656h = Math.min(0.0f, this.f46656h);
        }
        if ((i3 & 1) == 0) {
            this.f46657i = Math.max(0.0f, this.f46657i);
        }
        if ((i3 & 2) == 0) {
            this.f46657i = Math.min(0.0f, this.f46657i);
        }
    }
}
