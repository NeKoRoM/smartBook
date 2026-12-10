package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransitionImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class FragmentTransitionSupport extends FragmentTransitionImpl {
    /* JADX INFO: renamed from: w */
    private static boolean m40915w(Transition transition) {
        return (FragmentTransitionImpl.m31170i(transition.m40988I()) && FragmentTransitionImpl.m31170i(transition.m40989J()) && FragmentTransitionImpl.m31170i(transition.m40990K())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m40916x(Runnable runnable, Transition transition, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            transition.cancel();
            runnable2.run();
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: a */
    public void mo31152a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).mo41002c(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: b */
    public void mo31153b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i3 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iM41065y0 = transitionSet.m41065y0();
            while (i3 < iM41065y0) {
                mo31153b(transitionSet.m41064x0(i3), arrayList);
                i3++;
            }
            return;
        }
        if (m40915w(transition) || !FragmentTransitionImpl.m31170i(transition.m40991L())) {
            return;
        }
        int size = arrayList.size();
        while (i3 < size) {
            transition.mo41002c((View) arrayList.get(i3));
            i3++;
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: c */
    public void mo31154c(ViewGroup viewGroup, Object obj) {
        TransitionManager.m41041b(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: e */
    public boolean mo31155e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: f */
    public Object mo31156f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: j */
    public Object mo31157j(Object obj, Object obj2, Object obj3) {
        Transition transitionM41058E0 = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (transitionM41058E0 != null && transition != null) {
            transitionM41058E0 = new TransitionSet().m41063v0(transitionM41058E0).m41063v0(transition).m41058E0(1);
        } else if (transitionM41058E0 == null) {
            transitionM41058E0 = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return transitionM41058E0;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transitionM41058E0 != null) {
            transitionSet.m41063v0(transitionM41058E0);
        }
        transitionSet.m41063v0(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: k */
    public Object mo31158k(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.m41063v0((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.m41063v0((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.m41063v0((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: m */
    public void mo31159m(Object obj, final View view, final ArrayList arrayList) {
        ((Transition) obj).mo40998a(new Transition.TransitionListener() { // from class: androidx.transition.FragmentTransitionSupport.2
            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: a */
            public void mo40863a(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: c */
            public void mo40864c(Transition transition) {
                transition.mo41004d0(this);
                transition.mo40998a(this);
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: d */
            public void mo40865d(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: e */
            public /* synthetic */ void mo40866e(Transition transition, boolean z2) {
                AbstractC3455d.m41123a(this, transition, z2);
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition) {
                transition.mo41004d0(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((View) arrayList.get(i3)).setVisibility(0);
                }
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: g */
            public void mo40868g(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: h */
            public /* synthetic */ void mo40869h(Transition transition, boolean z2) {
                AbstractC3455d.m41124b(this, transition, z2);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: n */
    public void mo31160n(Object obj, final Object obj2, final ArrayList arrayList, final Object obj3, final ArrayList arrayList2, final Object obj4, final ArrayList arrayList3) {
        ((Transition) obj).mo40998a(new TransitionListenerAdapter() { // from class: androidx.transition.FragmentTransitionSupport.3
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: c */
            public void mo40864c(Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.m40917y(obj5, arrayList, null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.m40917y(obj6, arrayList2, null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.m40917y(obj7, arrayList3, null);
                }
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition) {
                transition.mo41004d0(this);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: o */
    public void mo31161o(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).mo41013l0(new Transition.EpicenterCallback() { // from class: androidx.transition.FragmentTransitionSupport.5
                @Override // androidx.transition.Transition.EpicenterCallback
                /* JADX INFO: renamed from: a */
                public Rect mo40919a(Transition transition) {
                    Rect rect2 = rect;
                    if (rect2 == null || rect2.isEmpty()) {
                        return null;
                    }
                    return rect;
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: p */
    public void mo31162p(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            m31171h(view, rect);
            ((Transition) obj).mo41013l0(new Transition.EpicenterCallback() { // from class: androidx.transition.FragmentTransitionSupport.1
                @Override // androidx.transition.Transition.EpicenterCallback
                /* JADX INFO: renamed from: a */
                public Rect mo40919a(Transition transition) {
                    return rect;
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: q */
    public void mo31163q(Fragment fragment, Object obj, CancellationSignal cancellationSignal, Runnable runnable) {
        m40918z(fragment, obj, cancellationSignal, null, runnable);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: s */
    public void mo31164s(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List listM40991L = transitionSet.m40991L();
        listM40991L.clear();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            FragmentTransitionImpl.m31168d(listM40991L, (View) arrayList.get(i3));
        }
        listM40991L.add(view);
        arrayList.add(view);
        mo31153b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: t */
    public void mo31165t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.m40991L().clear();
            transitionSet.m40991L().addAll(arrayList2);
            m40917y(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    /* JADX INFO: renamed from: u */
    public Object mo31166u(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m41063v0((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: y */
    public void m40917y(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i3 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int iM41065y0 = transitionSet.m41065y0();
            while (i3 < iM41065y0) {
                m40917y(transitionSet.m41064x0(i3), arrayList, arrayList2);
                i3++;
            }
            return;
        }
        if (m40915w(transition)) {
            return;
        }
        List listM40991L = transition.m40991L();
        if (listM40991L.size() == arrayList.size() && listM40991L.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i3 < size) {
                transition.mo41002c((View) arrayList2.get(i3));
                i3++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.mo41005e0((View) arrayList.get(size2));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m40918z(Fragment fragment, Object obj, CancellationSignal cancellationSignal, final Runnable runnable, final Runnable runnable2) {
        final Transition transition = (Transition) obj;
        cancellationSignal.m27426c(new CancellationSignal.OnCancelListener() { // from class: androidx.transition.a
            @Override // androidx.core.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                FragmentTransitionSupport.m40916x(runnable, transition, runnable2);
            }
        });
        transition.mo40998a(new Transition.TransitionListener() { // from class: androidx.transition.FragmentTransitionSupport.4
            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: a */
            public void mo40863a(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: c */
            public void mo40864c(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: d */
            public void mo40865d(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: e */
            public /* synthetic */ void mo40866e(Transition transition2, boolean z2) {
                AbstractC3455d.m41123a(this, transition2, z2);
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: f */
            public void mo40867f(Transition transition2) {
                runnable2.run();
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: g */
            public void mo40868g(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: h */
            public /* synthetic */ void mo40869h(Transition transition2, boolean z2) {
                AbstractC3455d.m41124b(this, transition2, z2);
            }
        });
    }
}
