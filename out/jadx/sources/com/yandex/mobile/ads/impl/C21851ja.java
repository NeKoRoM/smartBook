package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ja */
/* JADX INFO: loaded from: classes6.dex */
public final class C21851ja {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22171oa f154108a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jm0 f154109b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ja$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Dialog f154110a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final jm0 f154111b;

        public a(@NotNull Dialog dialog, @NotNull jm0 keyboardUtils) {
            Intrinsics.m151744j(dialog, "dialog");
            Intrinsics.m151744j(keyboardUtils, "keyboardUtils");
            this.f154110a = dialog;
            this.f154111b = keyboardUtils;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@NotNull View view) {
            Intrinsics.m151744j(view, "view");
            this.f154111b.getClass();
            jm0.m137796a(view);
            C22592uy.m141798a(this.f154110a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ja$b */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final View f154112a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final Dialog f154113b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final jm0 f154114c;

        /* JADX INFO: renamed from: d */
        private float f154115d;

        public b(@NotNull ViewGroup adTuneContainer, @NotNull Dialog dialog, @NotNull jm0 keyboardUtils) {
            Intrinsics.m151744j(adTuneContainer, "adTuneContainer");
            Intrinsics.m151744j(dialog, "dialog");
            Intrinsics.m151744j(keyboardUtils, "keyboardUtils");
            this.f154112a = adTuneContainer;
            this.f154113b = dialog;
            this.f154114c = keyboardUtils;
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(@NotNull View view, @NotNull MotionEvent event) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(event, "event");
            float rawY = event.getRawY();
            int action = event.getAction();
            if (action == 0) {
                this.f154115d = rawY;
                return true;
            }
            if (action == 1) {
                if (rawY <= this.f154115d) {
                    return true;
                }
                this.f154114c.getClass();
                jm0.m137796a(view);
                C22592uy.m141798a(this.f154113b);
                return true;
            }
            if (action != 2) {
                return false;
            }
            float f3 = this.f154115d;
            if (rawY <= f3) {
                this.f154112a.setTranslationY(0.0f);
                return true;
            }
            this.f154112a.setTranslationY(rawY - f3);
            return true;
        }
    }

    public /* synthetic */ C21851ja() {
        this(new C22171oa(), new jm0());
    }

    public C21851ja(@NotNull C22171oa adtuneViewProvider, @NotNull jm0 keyboardUtils) {
        Intrinsics.m151744j(adtuneViewProvider, "adtuneViewProvider");
        Intrinsics.m151744j(keyboardUtils, "keyboardUtils");
        this.f154108a = adtuneViewProvider;
        this.f154109b = keyboardUtils;
    }

    /* JADX INFO: renamed from: a */
    public final void m137717a(@NotNull ViewGroup adTuneContainer, @NotNull Dialog dialog) {
        Intrinsics.m151744j(adTuneContainer, "adTuneContainer");
        Intrinsics.m151744j(dialog, "dialog");
        this.f154108a.getClass();
        Intrinsics.m151744j(adTuneContainer, "adTuneContainer");
        View viewFindViewById = adTuneContainer.findViewById(C21220R.id.adtune_drag_view_container);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(new b(adTuneContainer, dialog, this.f154109b));
        }
        this.f154108a.getClass();
        Intrinsics.m151744j(adTuneContainer, "adTuneContainer");
        ViewGroup viewGroup = (ViewGroup) adTuneContainer.findViewById(C21220R.id.adtune_background_view);
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new a(dialog, this.f154109b));
        }
    }
}
