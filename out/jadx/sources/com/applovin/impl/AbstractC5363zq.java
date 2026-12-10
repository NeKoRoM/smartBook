package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.applovin.impl.zq */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5363zq {

    /* JADX INFO: renamed from: com.applovin.impl.zq$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f60951a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Runnable f60952b;

        a(View view, Runnable runnable) {
            this.f60951a = view;
            this.f60952b = runnable;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Runnable runnable = this.f60952b;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f60951a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.zq$b */
    /* JADX INFO: loaded from: classes9.dex */
    class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f60953a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Runnable f60954b;

        b(View view, Runnable runnable) {
            this.f60953a = view;
            this.f60954b = runnable;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f60953a.setVisibility(4);
            Runnable runnable = this.f60954b;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f60953a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Activity m54533a(View view, C5018j c5018j) {
        if (view == null) {
            return null;
        }
        for (int i3 = 0; i3 < 1000; i3++) {
            try {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } catch (Throwable th) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("ViewUtils", "Encountered error while retrieving activity from view", th);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m54534a(int i3) {
        if (i3 == 0) {
            return "VISIBLE";
        }
        if (i3 == 4) {
            return "INVISIBLE";
        }
        return i3 == 8 ? "GONE" : String.valueOf(i3);
    }

    /* JADX INFO: renamed from: a */
    public static String m54535a(View view) {
        return view.getClass().getName() + '@' + Integer.toHexString(view.hashCode());
    }

    /* JADX INFO: renamed from: a */
    public static void m54536a(View view, long j3) {
        m54537a(view, j3, (Runnable) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m54537a(View view, long j3, Runnable runnable) {
        view.setVisibility(4);
        view.bringToFront();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(j3);
        alphaAnimation.setAnimationListener(new a(view, runnable));
        view.startAnimation(alphaAnimation);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54538a(int i3, int i4) {
        return m54544b(i3) != m54544b(i4);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54539a(View view, Activity activity) {
        if (activity != null && view != null) {
            Window window = activity.getWindow();
            if (window != null) {
                return m54540a(view, window.getDecorView());
            }
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById != null) {
                return m54540a(view, viewFindViewById.getRootView());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m54540a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                if (m54540a(view, viewGroup.getChildAt(i3))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX INFO: renamed from: a */
    public static int[] m54541a(int i3, int i4, int i5) {
        if (i3 == 0) {
            return new int[]{i4, i5};
        }
        if ((i3 & 119) == 119) {
            return new int[]{13};
        }
        if ((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 112) {
            i4 = 15;
        } else if ((i3 & 48) == 48) {
            i4 = 10;
        } else if ((i3 & 80) == 80) {
            i4 = 12;
        } else if ((i3 & 16) == 16) {
            i4 = 15;
        }
        if ((i3 & 7) == 7) {
            i5 = 14;
        } else if (AbstractC5340z3.m54350d() && (i3 & 8388611) == 8388611) {
            i5 = 20;
        } else if ((i3 & 3) == 3) {
            i5 = 9;
        } else if (AbstractC5340z3.m54350d() && (i3 & 8388613) == 8388613) {
            i5 = 21;
        } else if ((i3 & 5) == 5) {
            i5 = 11;
        } else if ((i3 & 1) == 1) {
            i5 = 14;
        }
        return new int[]{i5, i4};
    }

    /* JADX INFO: renamed from: b */
    public static View m54542b(View view) {
        View rootView;
        if (view == null || (rootView = view.getRootView()) == null) {
            return null;
        }
        View viewFindViewById = rootView.findViewById(R.id.content);
        return viewFindViewById != null ? viewFindViewById : rootView;
    }

    /* JADX INFO: renamed from: b */
    public static void m54543b(View view, long j3, Runnable runnable) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(j3);
        alphaAnimation.setAnimationListener(new b(view, runnable));
        view.startAnimation(alphaAnimation);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m54544b(int i3) {
        return i3 == 0;
    }

    /* JADX INFO: renamed from: c */
    public static void m54545c(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }
}
