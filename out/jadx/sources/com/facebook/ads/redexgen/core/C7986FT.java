package com.facebook.ads.redexgen.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7986FT extends AbstractC9286af {
    public static TimeInterpolator A0B;
    public static String[] A0C = {CampaignEx.CLICKMODE_ON, "w4FteHoxEZNBcBknXysU1QdwgOlgu", "XTfmSewcFvVIPqcU8HiF2JwhBroc2", "gTOT0dcLAsFp3JXaujmr6eSvv", "MioH3rC6822UBFONR3LUPujrkCbYq", "9Rk7JcSITmrZ17kamSQ7i6v9RKdnt", "plmSW6Ql", "PR6dCqey"};
    public ArrayList<AbstractC738256> A0A = new ArrayList<>();
    public ArrayList<AbstractC738256> A07 = new ArrayList<>();
    public ArrayList<C73374M> A09 = new ArrayList<>();
    public ArrayList<C73364L> A08 = new ArrayList<>();
    public ArrayList<ArrayList<AbstractC738256>> A01 = new ArrayList<>();
    public ArrayList<ArrayList<C73374M>> A05 = new ArrayList<>();
    public ArrayList<ArrayList<C73364L>> A03 = new ArrayList<>();
    public ArrayList<AbstractC738256> A00 = new ArrayList<>();
    public ArrayList<AbstractC738256> A04 = new ArrayList<>();
    public ArrayList<AbstractC738256> A06 = new ArrayList<>();
    public ArrayList<AbstractC738256> A02 = new ArrayList<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final void A0I() {
        int size;
        for (int size2 = this.A09.size() - 1; size2 >= 0; size2--) {
            C73374M c73374m = this.A09.get(size2);
            View view = c73374m.A04.A0H;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0O(c73374m.A04);
            this.A09.remove(size2);
        }
        for (int size3 = this.A0A.size() - 1; size3 >= 0; size3--) {
            A0P(this.A0A.get(size3));
            this.A0A.remove(size3);
        }
        for (int size4 = this.A07.size() - 1; size4 >= 0; size4--) {
            AbstractC738256 abstractC738256 = this.A07.get(size4);
            abstractC738256.A0H.setAlpha(1.0f);
            A0N(abstractC738256);
            this.A07.remove(size4);
        }
        for (int size5 = this.A08.size() - 1; size5 >= 0; size5--) {
            ArrayList<C73364L> arrayList = this.A08;
            String[] strArr = A0C;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "IUveBZzBDFrSzC13ImzzVKkvQDdr2";
            strArr2[5] = "sCoWws78k8eiD0jPt8s7ggXNZv987";
            A01(arrayList.get(size5));
        }
        this.A08.clear();
        if (A0L()) {
            for (int size6 = this.A05.size() - 1; size6 >= 0; size6--) {
                ArrayList<C73374M> arrayList2 = this.A05.get(size6);
                for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                    C73374M c73374m2 = arrayList2.get(size7);
                    View view2 = c73374m2.A04.A0H;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0O(c73374m2.A04);
                    arrayList2.remove(size7);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(arrayList2);
                    }
                }
            }
            for (int size8 = this.A01.size() - 1; size8 >= 0; size8--) {
                ArrayList<AbstractC738256> arrayList3 = this.A01.get(size8);
                for (int size9 = arrayList3.size() - 1; size9 >= 0; size9--) {
                    AbstractC738256 abstractC738257 = arrayList3.get(size9);
                    abstractC738257.A0H.setAlpha(1.0f);
                    A0N(abstractC738257);
                    arrayList3.remove(size9);
                    if (arrayList3.isEmpty()) {
                        ArrayList<ArrayList<AbstractC738256>> arrayList4 = this.A01;
                        String[] strArr3 = A0C;
                        if (strArr3[0].length() != strArr3[3].length()) {
                            String[] strArr4 = A0C;
                            strArr4[7] = "VBPMrKBD";
                            strArr4[6] = "WZFlfD4M";
                            arrayList4.remove(arrayList3);
                        } else {
                            arrayList4.remove(arrayList3);
                        }
                    }
                }
            }
            ArrayList<ArrayList<C73364L>> arrayList5 = this.A03;
            String[] strArr5 = A0C;
            if (strArr5[7].length() != strArr5[6].length()) {
                size = arrayList5.size() - 1;
            } else {
                String[] strArr6 = A0C;
                strArr6[2] = "1rfkrkAxI3SWkdgenr27gUX73o6p1";
                strArr6[1] = "SSeA7srmTqf1oxxrlzMYS1BTDHSjo";
                size = arrayList5.size() - 1;
            }
            while (size >= 0) {
                ArrayList<C73364L> arrayList6 = this.A03.get(size);
                for (int size10 = arrayList6.size() - 1; size10 >= 0; size10--) {
                    A01(arrayList6.get(size10));
                    if (arrayList6.isEmpty()) {
                        this.A03.remove(arrayList6);
                    }
                }
                size--;
            }
            A05(this.A06);
            A05(this.A04);
            A05(this.A00);
            A05(this.A02);
            A0A();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.AbstractC9286af
    public final boolean A0T(AbstractC738256 abstractC738256, int i3, int i4, int i5, int i6) {
        View view = abstractC738256.A0H;
        int translationX = i3 + ((int) abstractC738256.A0H.getTranslationX());
        int translationY = i4 + ((int) abstractC738256.A0H.getTranslationY());
        A04(abstractC738256);
        int i7 = i5 - translationX;
        int i8 = i6 - translationY;
        if (i7 == 0 && i8 == 0) {
            A0O(abstractC738256);
            return false;
        }
        if (i7 != 0) {
            view.setTranslationX(-i7);
        }
        if (i8 != 0) {
            view.setTranslationY(-i8);
        }
        this.A09.add(new C73374M(abstractC738256, translationX, translationY, i5, i6));
        return true;
    }

    private void A01(C73364L c73364l) {
        if (c73364l.A05 != null) {
            A07(c73364l, c73364l.A05);
        }
        if (c73364l.A04 != null) {
            A07(c73364l, c73364l.A04);
        }
    }

    private void A03(final AbstractC738256 abstractC738256) {
        final View view = abstractC738256.A0H;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A06.add(abstractC738256);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.setDuration(A07());
        animation.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.4G
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                this.A02.A0P(abstractC738256);
                this.A02.A06.remove(abstractC738256);
                this.A02.A0V();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    private void A04(AbstractC738256 abstractC738256) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        abstractC738256.A0H.animate().setInterpolator(A0B);
        A0K(abstractC738256);
    }

    private final void A05(List<AbstractC738256> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).A0H.animate().cancel();
        }
    }

    private void A06(List<C73364L> list, AbstractC738256 abstractC738256) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C73364L changeInfo = list.get(size);
            if (A07(changeInfo, abstractC738256) && changeInfo.A05 == null && changeInfo.A04 == null) {
                list.remove(changeInfo);
            }
        }
    }

    private boolean A07(C73364L c73364l, AbstractC738256 abstractC738256) {
        boolean z2 = false;
        if (c73364l.A04 == abstractC738256) {
            c73364l.A04 = null;
        } else {
            AbstractC738256 abstractC738257 = c73364l.A05;
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "F";
            strArr2[3] = "q2hYYatvKRTsdUwOPBYP5pb4s";
            if (abstractC738257 == abstractC738256) {
                c73364l.A05 = null;
                z2 = true;
            } else {
                return false;
            }
        }
        abstractC738256.A0H.setAlpha(1.0f);
        abstractC738256.A0H.setTranslationX(0.0f);
        abstractC738256.A0H.setTranslationY(0.0f);
        A0Q(abstractC738256, z2);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final void A0J() {
        boolean z2 = !this.A0A.isEmpty();
        boolean removalsPending = this.A09.isEmpty();
        boolean z3 = !removalsPending;
        boolean removalsPending2 = this.A08.isEmpty();
        boolean z4 = !removalsPending2;
        boolean removalsPending3 = this.A07.isEmpty();
        boolean z5 = !removalsPending3;
        if (!z2 && !z3 && !z5 && !z4) {
            return;
        }
        Iterator<AbstractC738256> it = this.A0A.iterator();
        while (removalsPending) {
            A03(it.next());
        }
        this.A0A.clear();
        if (z3) {
            final ArrayList<C73374M> arrayList = new ArrayList<>();
            arrayList.addAll(this.A09);
            this.A05.add(arrayList);
            this.A09.clear();
            Runnable runnable = new Runnable() { // from class: com.facebook.ads.redexgen.X.4D
                @Override // java.lang.Runnable
                public final void run() {
                    for (C73374M c73374m : arrayList) {
                        this.A00.A0Y(c73374m.A04, c73374m.A00, c73374m.A01, c73374m.A02, c73374m.A03);
                    }
                    arrayList.clear();
                    this.A00.A05.remove(arrayList);
                }
            };
            if (z2) {
                AbstractC72833T.A0E(arrayList.get(0).A04.A0H, runnable, A07());
            } else {
                runnable.run();
            }
        }
        if (z4) {
            final ArrayList<C73364L> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.A08);
            this.A03.add(arrayList2);
            this.A08.clear();
            Runnable runnable2 = new Runnable() { // from class: com.facebook.ads.redexgen.X.4E
                @Override // java.lang.Runnable
                public final void run() {
                    for (C73364L change : arrayList2) {
                        this.A00.A0W(change);
                    }
                    arrayList2.clear();
                    this.A00.A03.remove(arrayList2);
                }
            };
            if (z2) {
                AbstractC72833T.A0E(arrayList2.get(0).A05.A0H, runnable2, A07());
            } else {
                runnable2.run();
            }
        }
        if (z5) {
            final ArrayList<AbstractC738256> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.A07);
            this.A01.add(arrayList3);
            this.A07.clear();
            Runnable runnable3 = new Runnable() { // from class: com.facebook.ads.redexgen.X.4F
                @Override // java.lang.Runnable
                public final void run() {
                    for (AbstractC738256 holder : arrayList3) {
                        this.A00.A0X(holder);
                    }
                    arrayList3.clear();
                    this.A00.A01.remove(arrayList3);
                }
            };
            if (z2 || z3 || z4) {
                AbstractC72833T.A0E(arrayList3.get(0).A0H, runnable3, Math.max(z3 ? A06() : 0L, z4 ? A05() : 0L) + (z2 ? A07() : 0L));
            } else {
                runnable3.run();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final void A0K(AbstractC738256 abstractC738256) {
        View view = abstractC738256.A0H;
        view.animate().cancel();
        for (int i3 = this.A09.size() - 1; i3 >= 0; i3--) {
            if (this.A09.get(i3).A04 == abstractC738256) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0O(abstractC738256);
                this.A09.remove(i3);
            }
        }
        A06(this.A08, abstractC738256);
        if (this.A0A.remove(abstractC738256)) {
            view.setAlpha(1.0f);
            A0P(abstractC738256);
        }
        if (this.A07.remove(abstractC738256)) {
            view.setAlpha(1.0f);
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "yxRUaByjpu2evyevZXzo5CX3I8dRP";
            strArr2[5] = "IuT2zeZcrCaCkdpAEhiSgQgKuQzMH";
            A0N(abstractC738256);
        }
        for (int i4 = this.A03.size() - 1; i4 >= 0; i4--) {
            ArrayList<C73364L> arrayList = this.A03.get(i4);
            A06(arrayList, abstractC738256);
            if (arrayList.isEmpty()) {
                this.A03.remove(i4);
            }
        }
        for (int size = this.A05.size() - 1; size >= 0; size--) {
            ArrayList<C73374M> arrayList2 = this.A05.get(size);
            for (int i5 = arrayList2.size() - 1; i5 >= 0; i5--) {
                if (arrayList2.get(i5).A04 == abstractC738256) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    A0O(abstractC738256);
                    arrayList2.remove(i5);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.A05.remove(size);
                    break;
                }
            }
        }
        for (int size2 = this.A01.size() - 1; size2 >= 0; size2--) {
            ArrayList<AbstractC738256> arrayList3 = this.A01.get(size2);
            if (arrayList3.remove(abstractC738256)) {
                view.setAlpha(1.0f);
                A0N(abstractC738256);
                if (arrayList3.isEmpty()) {
                    this.A01.remove(size2);
                }
            }
        }
        this.A06.remove(abstractC738256);
        this.A00.remove(abstractC738256);
        this.A02.remove(abstractC738256);
        this.A04.remove(abstractC738256);
        A0V();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0L() {
        return (this.A07.isEmpty() && this.A08.isEmpty() && this.A09.isEmpty() && this.A0A.isEmpty() && this.A04.isEmpty() && this.A06.isEmpty() && this.A00.isEmpty() && this.A02.isEmpty() && this.A05.isEmpty() && this.A01.isEmpty() && this.A03.isEmpty()) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0M(AbstractC738256 abstractC738256, List<Object> payloads) {
        return !payloads.isEmpty() || super.A0M(abstractC738256, payloads);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9286af
    public final boolean A0R(AbstractC738256 abstractC738256) {
        A04(abstractC738256);
        abstractC738256.A0H.setAlpha(0.0f);
        this.A07.add(abstractC738256);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9286af
    public final boolean A0S(AbstractC738256 abstractC738256) {
        A04(abstractC738256);
        this.A0A.add(abstractC738256);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9286af
    public final boolean A0U(AbstractC738256 abstractC738256, AbstractC738256 abstractC738257, int i3, int i4, int i5, int i6) {
        if (abstractC738256 == abstractC738257) {
            return A0T(abstractC738256, i3, i4, i5, i6);
        }
        float translationX = abstractC738256.A0H.getTranslationX();
        float translationY = abstractC738256.A0H.getTranslationY();
        float prevTranslationY = abstractC738256.A0H.getAlpha();
        A04(abstractC738256);
        float prevTranslationX = i5 - i3;
        int deltaY = (int) (prevTranslationX - translationX);
        float prevTranslationX2 = i6 - i4;
        int deltaX = (int) (prevTranslationX2 - translationY);
        abstractC738256.A0H.setTranslationX(translationX);
        abstractC738256.A0H.setTranslationY(translationY);
        abstractC738256.A0H.setAlpha(prevTranslationY);
        if (abstractC738257 != null) {
            A04(abstractC738257);
            float prevTranslationX3 = -deltaY;
            abstractC738257.A0H.setTranslationX(prevTranslationX3);
            float prevTranslationX4 = -deltaX;
            abstractC738257.A0H.setTranslationY(prevTranslationX4);
            abstractC738257.A0H.setAlpha(0.0f);
        }
        this.A08.add(new C73364L(abstractC738256, abstractC738257, i3, i4, i5, i6));
        return true;
    }

    public final void A0V() {
        if (!A0L()) {
            A0A();
        }
    }

    public final void A0W(final C73364L c73364l) {
        final View view;
        AbstractC738256 holder = c73364l.A05;
        if (holder == null) {
            view = null;
        } else {
            view = holder.A0H;
        }
        AbstractC738256 holder2 = c73364l.A04;
        final View view2 = holder2 != null ? holder2.A0H : null;
        if (view != null) {
            final ViewPropertyAnimator oldViewAnim = view.animate().setDuration(A05());
            this.A02.add(c73364l.A05);
            oldViewAnim.translationX(c73364l.A02 - c73364l.A00);
            oldViewAnim.translationY(c73364l.A03 - c73364l.A01);
            oldViewAnim.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.4J
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    oldViewAnim.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    this.A03.A0Q(c73364l.A05, true);
                    this.A03.A02.remove(c73364l.A05);
                    this.A03.A0V();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.A02.add(c73364l.A04);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(A05()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.4K
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    this.A03.A0Q(c73364l.A04, false);
                    this.A03.A02.remove(c73364l.A04);
                    this.A03.A0V();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            }).start();
        }
    }

    public final void A0X(final AbstractC738256 abstractC738256) {
        final View view = abstractC738256.A0H;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A00.add(abstractC738256);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(A04());
        animation.setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.4H
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                this.A02.A0N(abstractC738256);
                this.A02.A00.remove(abstractC738256);
                this.A02.A0V();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    public final void A0Y(final AbstractC738256 abstractC738256, int i3, int i4, int i5, int i6) {
        final View view = abstractC738256.A0H;
        final int i7 = i5 - i3;
        final int i8 = i6 - i4;
        if (i7 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i8 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A04.add(abstractC738256);
        viewPropertyAnimatorAnimate.setDuration(A06()).setListener(new AnimatorListenerAdapter() { // from class: com.facebook.ads.redexgen.X.4I
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (i7 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i8 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                this.A04.A0O(abstractC738256);
                this.A04.A04.remove(abstractC738256);
                this.A04.A0V();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }
}
