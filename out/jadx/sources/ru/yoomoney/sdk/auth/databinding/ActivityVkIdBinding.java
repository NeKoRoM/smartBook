package ru.yoomoney.sdk.auth.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.p464ui.ProgressBar;
import ru.yoomoney.sdk.auth.p464ui.TopBarDefault;
import ru.yoomoney.sdk.gui.widget.StateFlipViewGroup;

/* JADX INFO: loaded from: classes13.dex */
public final class ActivityVkIdBinding implements ViewBinding {

    @NonNull
    public final ProgressBar progressContainer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final StateFlipViewGroup stateFlipper;

    @NonNull
    public final TopBarDefault topBar;

    private ActivityVkIdBinding(@NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull StateFlipViewGroup stateFlipViewGroup, @NonNull TopBarDefault topBarDefault) {
        this.rootView = linearLayout;
        this.progressContainer = progressBar;
        this.stateFlipper = stateFlipViewGroup;
        this.topBar = topBarDefault;
    }

    @NonNull
    public static ActivityVkIdBinding bind(@NonNull View view) {
        int i3 = C26106R.id.progress_container;
        ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
        if (progressBar != null) {
            i3 = C26106R.id.state_flipper;
            StateFlipViewGroup stateFlipViewGroup = (StateFlipViewGroup) ViewBindings.m41259a(view, i3);
            if (stateFlipViewGroup != null) {
                i3 = C26106R.id.top_bar;
                TopBarDefault topBarDefault = (TopBarDefault) ViewBindings.m41259a(view, i3);
                if (topBarDefault != null) {
                    return new ActivityVkIdBinding((LinearLayout) view, progressBar, stateFlipViewGroup, topBarDefault);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @NonNull
    public static ActivityVkIdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityVkIdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(C26106R.layout.activity_vk_id, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
