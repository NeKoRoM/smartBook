package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class TransitionManager {

    /* JADX INFO: renamed from: a */
    private static Transition f47860a = new AutoTransition();

    /* JADX INFO: renamed from: b */
    private static ThreadLocal f47861b = new ThreadLocal();

    /* JADX INFO: renamed from: c */
    static ArrayList f47862c = new ArrayList();

    /* JADX INFO: loaded from: classes9.dex */
    private static class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b */
        Transition f47863b;

        /* JADX INFO: renamed from: c */
        ViewGroup f47864c;

        MultiListener(Transition transition, ViewGroup viewGroup) {
            this.f47863b = transition;
            this.f47864c = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        private void m41048a() {
            this.f47864c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f47864c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m41048a();
            if (!TransitionManager.f47862c.remove(this.f47864c)) {
                return true;
            }
            final ArrayMap arrayMapM41044e = TransitionManager.m41044e();
            ArrayList arrayList = (ArrayList) arrayMapM41044e.get(this.f47864c);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                arrayMapM41044e.put(this.f47864c, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f47863b);
            this.f47863b.mo40998a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                /* JADX INFO: renamed from: f */
                public void mo40867f(Transition transition) {
                    ((ArrayList) arrayMapM41044e.get(MultiListener.this.f47864c)).remove(transition);
                    transition.mo41004d0(this);
                }
            });
            this.f47863b.m41015n(this.f47864c, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo41007f0(this.f47864c);
                }
            }
            this.f47863b.m41001b0(this.f47864c);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m41048a();
            TransitionManager.f47862c.remove(this.f47864c);
            ArrayList arrayList = (ArrayList) TransitionManager.m41044e().get(this.f47864c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo41007f0(this.f47864c);
                }
            }
            this.f47863b.m41017o(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41040a(ViewGroup viewGroup) {
        m41041b(viewGroup, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m41041b(ViewGroup viewGroup, Transition transition) {
        if (f47862c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f47862c.add(viewGroup);
        if (transition == null) {
            transition = f47860a;
        }
        Transition transitionClone = transition.clone();
        m41047h(viewGroup, transitionClone);
        Scene.m40957f(viewGroup, null);
        m41046g(viewGroup, transitionClone);
    }

    /* JADX INFO: renamed from: c */
    private static void m41042c(Scene scene, Transition transition) {
        ViewGroup viewGroupM40960d = scene.m40960d();
        if (f47862c.contains(viewGroupM40960d)) {
            return;
        }
        Scene sceneM40956c = Scene.m40956c(viewGroupM40960d);
        if (transition == null) {
            if (sceneM40956c != null) {
                sceneM40956c.m40959b();
            }
            scene.m40958a();
            return;
        }
        f47862c.add(viewGroupM40960d);
        Transition transitionClone = transition.clone();
        if (sceneM40956c != null && sceneM40956c.m40961e()) {
            transitionClone.mo41009i0(true);
        }
        m41047h(viewGroupM40960d, transitionClone);
        scene.m40958a();
        m41046g(viewGroupM40960d, transitionClone);
    }

    /* JADX INFO: renamed from: d */
    public static void m41043d(ViewGroup viewGroup) {
        f47862c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) m41044e().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((Transition) arrayList2.get(size)).mo41027w(viewGroup);
        }
    }

    /* JADX INFO: renamed from: e */
    static ArrayMap m41044e() {
        ArrayMap arrayMap;
        WeakReference weakReference = (WeakReference) f47861b.get();
        if (weakReference != null && (arrayMap = (ArrayMap) weakReference.get()) != null) {
            return arrayMap;
        }
        ArrayMap arrayMap2 = new ArrayMap();
        f47861b.set(new WeakReference(arrayMap2));
        return arrayMap2;
    }

    /* JADX INFO: renamed from: f */
    public static void m41045f(Scene scene, Transition transition) {
        m41042c(scene, transition);
    }

    /* JADX INFO: renamed from: g */
    private static void m41046g(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null) {
            return;
        }
        MultiListener multiListener = new MultiListener(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(multiListener);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
    }

    /* JADX INFO: renamed from: h */
    private static void m41047h(ViewGroup viewGroup, Transition transition) {
        ArrayList arrayList = (ArrayList) m41044e().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).mo40999a0(viewGroup);
            }
        }
        if (transition != null) {
            transition.m41015n(viewGroup, true);
        }
        Scene sceneM40956c = Scene.m40956c(viewGroup);
        if (sceneM40956c != null) {
            sceneM40956c.m40959b();
        }
    }
}
