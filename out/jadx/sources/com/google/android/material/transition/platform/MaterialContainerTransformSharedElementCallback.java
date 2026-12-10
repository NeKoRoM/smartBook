package com.google.android.material.transition.platform;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
public class MaterialContainerTransformSharedElementCallback extends SharedElementCallback {

    /* JADX INFO: renamed from: f */
    private static WeakReference f85463f;

    /* JADX INFO: renamed from: a */
    private boolean f85464a;

    /* JADX INFO: renamed from: b */
    private boolean f85465b;

    /* JADX INFO: renamed from: c */
    private boolean f85466c;

    /* JADX INFO: renamed from: d */
    private Rect f85467d;

    /* JADX INFO: renamed from: e */
    private ShapeProvider f85468e;

    /* JADX INFO: loaded from: classes.dex */
    public interface ShapeProvider {
        /* JADX INFO: renamed from: a */
        ShapeAppearanceModel mo78864a(View view);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class ShapeableViewShapeProvider implements ShapeProvider {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.ShapeProvider
        /* JADX INFO: renamed from: a */
        public ShapeAppearanceModel mo78864a(View view) {
            if (view instanceof Shapeable) {
                return ((Shapeable) view).getShapeAppearanceModel();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static Drawable m78858e(Window window) {
        return window.getDecorView().getBackground();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static void m78859f(Window window) {
        Drawable drawableM78858e = m78858e(window);
        if (drawableM78858e == null) {
            return;
        }
        drawableM78858e.mutate().setColorFilter(BlendModeColorFilterCompat.m27069a(0, BlendModeCompat.CLEAR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m78860g(Window window) {
        Drawable drawableM78858e = m78858e(window);
        if (drawableM78858e == null) {
            return;
        }
        drawableM78858e.mutate().clearColorFilter();
    }

    /* JADX INFO: renamed from: h */
    private void m78861h(final Window window) {
        Transition sharedElementEnterTransition = window.getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof MaterialContainerTransform) {
            MaterialContainerTransform materialContainerTransform = (MaterialContainerTransform) sharedElementEnterTransition;
            if (!this.f85466c) {
                window.setSharedElementReenterTransition(null);
            }
            if (this.f85465b) {
                m78863j(window, materialContainerTransform);
                materialContainerTransform.addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.1
                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition) {
                        MaterialContainerTransformSharedElementCallback.m78860g(window);
                    }

                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionStart(Transition transition) {
                        MaterialContainerTransformSharedElementCallback.m78859f(window);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m78862i(final Activity activity, final Window window) {
        Transition sharedElementReturnTransition = window.getSharedElementReturnTransition();
        if (sharedElementReturnTransition instanceof MaterialContainerTransform) {
            MaterialContainerTransform materialContainerTransform = (MaterialContainerTransform) sharedElementReturnTransition;
            materialContainerTransform.m78829o(true);
            materialContainerTransform.addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.2
                @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                public void onTransitionEnd(Transition transition) {
                    View view;
                    if (MaterialContainerTransformSharedElementCallback.f85463f != null && (view = (View) MaterialContainerTransformSharedElementCallback.f85463f.get()) != null) {
                        view.setAlpha(1.0f);
                        WeakReference unused = MaterialContainerTransformSharedElementCallback.f85463f = null;
                    }
                    activity.finish();
                    activity.overridePendingTransition(0, 0);
                }
            });
            if (this.f85465b) {
                m78863j(window, materialContainerTransform);
                materialContainerTransform.addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback.3
                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionStart(Transition transition) {
                        MaterialContainerTransformSharedElementCallback.m78859f(window);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m78863j(Window window, MaterialContainerTransform materialContainerTransform) {
        if (materialContainerTransform.getDuration() >= 0) {
            window.setTransitionBackgroundFadeDuration(materialContainerTransform.getDuration());
        }
    }

    @Override // android.app.SharedElementCallback
    public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
        f85463f = new WeakReference(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // android.app.SharedElementCallback
    public View onCreateSnapshotView(Context context, Parcelable parcelable) {
        WeakReference weakReference;
        View view;
        ShapeAppearanceModel shapeAppearanceModelMo78864a;
        View viewOnCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (viewOnCreateSnapshotView != null && (weakReference = f85463f) != null && this.f85468e != null && (view = (View) weakReference.get()) != null && (shapeAppearanceModelMo78864a = this.f85468e.mo78864a(view)) != null) {
            viewOnCreateSnapshotView.setTag(R.id.f81413S, shapeAppearanceModelMo78864a);
        }
        return viewOnCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(List list, Map map) {
        View view;
        Activity activityM76877a;
        if (list.isEmpty() || map.isEmpty() || (view = (View) map.get(list.get(0))) == null || (activityM76877a = ContextUtils.m76877a(view.getContext())) == null) {
            return;
        }
        Window window = activityM76877a.getWindow();
        if (this.f85464a) {
            m78861h(window);
        } else {
            m78862i(activityM76877a, window);
        }
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(List list, List list2, List list3) {
        if (!list2.isEmpty() && (((View) list2.get(0)).getTag(R.id.f81413S) instanceof View)) {
            ((View) list2.get(0)).setTag(R.id.f81413S, null);
        }
        if (!this.f85464a && !list2.isEmpty()) {
            this.f85467d = TransitionUtils.m78887j((View) list2.get(0));
        }
        this.f85464a = false;
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(List list, List list2, List list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            ((View) list2.get(0)).setTag(R.id.f81413S, list3.get(0));
        }
        if (this.f85464a || list2.isEmpty() || this.f85467d == null) {
            return;
        }
        View view = (View) list2.get(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(this.f85467d.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f85467d.height(), 1073741824));
        Rect rect = this.f85467d;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
    }
}
