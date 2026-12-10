package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.EmptyStateLargeView;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;

/* JADX INFO: loaded from: classes10.dex */
public final class ActivitySberIdBinding implements ViewBinding {

    @NonNull
    public final FrameLayout contentContainer;

    @NonNull
    public final View emptyContainer;

    @NonNull
    private final StateFlipViewGroup rootView;

    @NonNull
    public final StateFlipViewGroup stateFlipper;

    @NonNull
    public final TopBarDefault topBar;

    @NonNull
    public final EmptyStateLargeView waiting;

    private ActivitySberIdBinding(@NonNull StateFlipViewGroup stateFlipViewGroup, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull StateFlipViewGroup stateFlipViewGroup2, @NonNull TopBarDefault topBarDefault, @NonNull EmptyStateLargeView emptyStateLargeView) {
        this.rootView = stateFlipViewGroup;
        this.contentContainer = frameLayout;
        this.emptyContainer = view;
        this.stateFlipper = stateFlipViewGroup2;
        this.topBar = topBarDefault;
        this.waiting = emptyStateLargeView;
    }

    @NonNull
    public static ActivitySberIdBinding bind(@NonNull View view) {
        View viewM41259a;
        int i3 = C26106R.id.content_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
        if (frameLayout != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = C26106R.id.empty_container))) != null) {
            StateFlipViewGroup stateFlipViewGroup = (StateFlipViewGroup) view;
            i3 = C26106R.id.top_bar;
            TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
            if (topBarDefault != null) {
                i3 = C26106R.id.waiting;
                EmptyStateLargeView emptyStateLargeView = (EmptyStateLargeView) ViewBindings.m41259a(view, i3);
                if (emptyStateLargeView != null) {
                    return new ActivitySberIdBinding(stateFlipViewGroup, frameLayout, viewM41259a, stateFlipViewGroup, topBarDefault, emptyStateLargeView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static ActivitySberIdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivitySberIdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.activity_sber_id, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public StateFlipViewGroup getRoot() {
        return this.rootView;
    }
}
