package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.animation.AnimatableView;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
class SearchBarAnimationHelper {

    /* JADX INFO: renamed from: a */
    private final Set f84146a;

    /* JADX INFO: renamed from: b */
    private Animator f84147b;

    /* JADX INFO: renamed from: c */
    private Animator f84148c;

    /* JADX INFO: renamed from: d */
    private boolean f84149d;

    /* JADX INFO: renamed from: e */
    private boolean f84150e;

    /* JADX INFO: renamed from: f */
    private boolean f84151f;

    /* JADX INFO: renamed from: g */
    private Animator f84152g;

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBarAnimationHelper$1 */
    class C107561 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SearchBarAnimationHelper f84153a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84153a.m77401e(new OnLoadAnimationInvocation() { // from class: com.google.android.material.search.b
                @Override // com.google.android.material.search.SearchBarAnimationHelper.OnLoadAnimationInvocation
                /* JADX INFO: renamed from: a */
                public final void mo77404a(SearchBar.OnLoadAnimationCallback onLoadAnimationCallback) {
                    onLoadAnimationCallback.m77392a();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBarAnimationHelper$2 */
    /* JADX INFO: loaded from: classes12.dex */
    class C107572 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f84154a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Animator f84155b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84154a.setVisibility(8);
            this.f84155b.start();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBarAnimationHelper$3 */
    /* JADX INFO: loaded from: classes12.dex */
    class C107583 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SearchBarAnimationHelper f84156a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84156a.f84152g = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBarAnimationHelper$4 */
    class C107594 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SearchBar f84157a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SearchBarAnimationHelper f84158b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84158b.f84149d = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f84157a.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBarAnimationHelper$5 */
    /* JADX INFO: loaded from: classes12.dex */
    class C107605 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SearchBarAnimationHelper f84159a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84159a.f84152g = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBarAnimationHelper$6 */
    /* JADX INFO: loaded from: classes11.dex */
    class C107616 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SearchBar f84160a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SearchBarAnimationHelper f84161b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f84160a.setVisibility(0);
            this.f84161b.f84150e = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f84160a.m77391c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    interface OnLoadAnimationInvocation {
        /* JADX INFO: renamed from: a */
        void mo77404a(SearchBar.OnLoadAnimationCallback onLoadAnimationCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m77401e(OnLoadAnimationInvocation onLoadAnimationInvocation) {
        Iterator it = this.f84146a.iterator();
        while (it.hasNext()) {
            onLoadAnimationInvocation.mo77404a((SearchBar.OnLoadAnimationCallback) it.next());
        }
    }

    /* JADX INFO: renamed from: f */
    void m77402f(boolean z2) {
        this.f84151f = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    void m77403g(SearchBar searchBar) {
        Animator animator = this.f84147b;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f84148c;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView instanceof AnimatableView) {
            ((AnimatableView) centerView).m74720a();
        }
        if (centerView != 0) {
            centerView.setAlpha(0.0f);
        }
    }
}
